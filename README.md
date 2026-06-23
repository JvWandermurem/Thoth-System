# Thoth — Controle Financeiro Inteligente

Projeto desenvolvido como última ponderada do módulo 10 com foco em aplicar os conceitos de desenvolvimento mobile e integração com APIs externas.

Para este repositório o objetivo foi criar um aplicativo Android de controle financeiro pessoal onde o usuário descreve seus gastos em linguagem natural, e a IA cuida do resto.

A ideia surgiu de um problema meu e da minha namorada em controlar os gastos com planilhas, o que eu pessoalmente não consigo, e outros apps como o Pierre tem que pagar. O Thoth resolve isso com um chat você escreve "gastei 50 no mercado" ou tira uma foto do cupom, e o app já registra o tipo e o banco certo.

---

## Detalhamento de Desenvolvimento

O projeto foi dividido em dois blocos: o app Android em Kotlin com Jetpack Compose, e um backend em Go que processa tudo no servidor. Tentei garantir que cada camada tivesse uma responsabilidade bem definida dos dois lados e usei o clean code e clean architeture que foi ensinado esse módulo.

### App Android

Usei Jetpack Compose com arquitetura MVVM e Hilt para injeção de dependência. Cada tela tem seu próprio ViewModel, e a comunicação com o backend acontece toda via Retrofit.

**Autenticação (Login e Cadastro)**

Aqui é bem simples: o usuário entra com e-mail e senha, o backend valida e devolve um JWT. Eu armazeno esse token no DataStore (não no SharedPreferences, que é menos seguro para tokens) e passo ele em todas as requisições via interceptor do OkHttp.

<p align="center">
  <img src="./assets/tela_login.jpeg" width="280" alt="Tela de login"/>
  &nbsp;&nbsp;&nbsp;
  <img src="./assets/tela_cadasto.jpeg" width="280" alt="Tela de cadastro"/>
</p>

**Chat com IA**

Essa é a tela principal. O usuário digita um gasto ou manda uma foto de comprovante pela câmera, o texto vai para o backend que chama o Gemini, e a IA devolve as transações estruturadas em JSON (valor, tipo, categoria, banco, data). O ViewModel exibe essas transações para o usuário confirmar antes de salvar, evitando que o modelo cometa erros silenciosos.

Um problema que aconteceu Várias vezes foi que o Gemini,às vezes, retorna timestamps em UTC, mas o PostgreSQL armazena em `timestamp without timezone`. Isso criava um bug onde transações registradas às 15h apareciam como "futuras" e eram excluídas das consultas. Resolvi usando o fim do dia como limite superior em vez de `time.Now()`.

<p align="center">
  <img src="./assets/chat_Vazio.jpeg" width="280" alt="Chat vazio"/>
  &nbsp;&nbsp;&nbsp;
  <img src="./assets/chat_mernos50reais_bk_confirmacao.jpeg" width="280" alt="Confirmação da transação"/>
  &nbsp;&nbsp;&nbsp;
  <img src="./assets/chat_mernos50reais_bk.jpeg" width="280" alt="Chat com transação extraída"/>
</p>

**Gráficos**

A tela de gráficos usa a biblioteca Vico para mostrar barras de gastos por categoria e por banco. Ela também lista os investimentos com o rendimento calculado sobre o CDI personalizado.

Um problema que tive aqui foi uma race condition: o `init {}` do ViewModel e o `LifecycleEventEffect(ON_RESUME)` disparavam o carregamento ao mesmo tempo quando a tela abria pela primeira vez. Resolvi cancelando o job anterior com `loadJob?.cancel()` e usando `_uiState.update {}` para garantir atomicidade nas atualizações de estado. Aqui o claude code me ajudou muito pois passei um bom tempo sem conseguir resolver

<p align="center">
  <img src="./assets/grafico_inicial.jpeg" width="280" alt="Gráfico inicial"/>
  &nbsp;&nbsp;&nbsp;
  <img src="./assets/grafico_reduzido_bk.jpeg" width="280" alt="Gráfico após gasto no Bradesco"/>
  &nbsp;&nbsp;&nbsp;
  <img src="./assets/grafico_aumentado_500Caixa.jpeg" width="280" alt="Gráfico após depósito de R$500 no Caixa"/>
</p>

Esse aqui é o antes e depois real: o primeiro print é o saldo, depois eu registrei uma saída de R$50 no BTG e depois uma entrada de de R$500 na Caixa para ver se a integração estava funcionando.

<p align="center">
  <img src="./assets/aumento_500reais_caixa.jpeg" width="280" alt="Chat registrando entrada de R$500 no Caixa"/>
</p>

**Perfil e Configurações**

A tela de perfil deixa o usuário configurar o Telegram para receber o resumo semanal automático (dia da semana e horário), além de atualizar nome. Tem também um botão de compartilhamento que monta um texto com o resumo financeiro do mês e abre o `Intent.ACTION_SEND` nativo do Android.

<p align="center">
  <img src="./assets/tela_perfil_dadosPessoais.jpeg" width="280" alt="Tela de perfil com dados pessoais"/>
</p>

### Backend em Go

Dividi em camadas clássicas: `handler`, `service` , `repository`, com `model` e `dto` separados. Usei Gin como framework HTTP e GORM com PostgreSQL.

**Autenticação JWT**

O middleware extrai o token do header `Authorization`, valida a assinatura e coloca o `usuario_id` no contexto do Gin.

**Integração com o Gemini**

O fluxo vai: recebe o texto/imagem do app , monta o prompt com o contexto financeiro do usuário (bancos cadastrados, categorias disponíveis) , chama o Gemini, faz parse do JSON da resposta e devolve as transações estruturadas.

O prompt inclui os dados do usuário para que o modelo consiga associar "mercado" a "Alimentação" e "Nubank" ao banco correto.

**Cron do Resumo Semanal**

Aqui tive outro bug,  o cron estava hardcoded para `"0 20 * * 0"` (toda domingo às 20h), completamente ignorando o `dia_resumo` e `hora_resumo` que o usuário configurava no perfil. Mudei para rodar a cada minuto e comparar `time.Weekday()` e `time.Format("15:04")` com as preferências de cada usuário.

**APIs Externas**

Além do Gemini, o backend consulta o Banco Central para pegar SELIC e IPCA atualizados, a AwesomeAPI para cotações de moeda (USD, EUR, BTC), e o Telegram Bot API para enviar o resumo semanal formatado.

<p align="center">
  <img src="./assets/resumo_telegram.jpeg" width="400" alt="Resumo semanal recebido no Telegram"/>
</p>

### Banco de Dados

O schema tem 6 tabelas: `bancos`, `categorias`, `usuarios`, `transacoes`, `investimentos` e `saldos_iniciais`. As migrations estão versionadas em SQL puro na pasta `migrations/`.

Um ponto que me causou bastante dor de cabeça foi a coluna `referencia` da tabela `saldos_iniciais`, que é do tipo `date` no PostgreSQL. O GORM passava um `time.Time` com informação de timezone, e a comparação na query falhava silenciosamente — retornava zero resultados sem erro. Resolvi passando a data como string formatada (`referencia.Format("2006-01-02")`), que é agnóstico de timezone.

---

## Uso de IA Generativa

Usei IA tanto como ferramenta de desenvolvimento quanto como parte central do produto em si.

No desenvolvimento, usei principalmente para debugar os problemas de timezone entre Go e PostgreSQL, esse era um bug que envolvia o comportamento do driver pgx ao converter `time.Time` para `timestamp without time zone`.

Também usei para entender melhor o `StateFlow.update {}` do Kotlin e por que ele é preferível a atribuição direta quando há concorrência,essa foi a solução para a race condition dos gráficos.

Como produto, o Gemini é a principal parte do app: sem ele o registro por linguagem natural não existe. O desafio foi engenharia de prompt,  fazer o modelo devolver um JSON consistente com os dados do usuário, sem alucinar bancos ou categorias que não existem no sistema, ele ainda comete alguns erros.

---

## Notificações

O app tem dois tipos de notificação:

- **Push (FCM):** enviada pelo backend quando uma transação é confirmada
- **Local periódica:** usa `AlarmManager` para disparar um lembrete de registrar os gastos do dia. No código está configurado para 1 minuto (para teste), mas a intenção de produção é `INTERVAL_HALF_DAY`

---

## Vídeo Demonstrativo

<video src="./assets/videoDemonstrativo.mp4" controls width="700"></video>

> Se o vídeo não abrir inline: [assistir no Google Drive](https://drive.google.com/file/d/1kZKfMmyIShnO3Vv4enAYvw5pLaf--yWW/view?usp=sharing)

---

## Diagrama Entidade-Relacionamento

O arquivo [`assets/erd_thoth_final.html`](./assets/erd_thoth_final.html) contém o ERD completo do banco de dados. É um HTML auto-contido — basta abrir no navegador, sem instalar nada.

---

## Como Executar

### Pré-requisitos

- Docker e Docker Compose

- Go 1.21+

- Android Studio Hedgehog+ (ou `JAVA_HOME=/opt/android-studio/jbr`)

- Dispositivo/emulador Android API 26+

- Chave da [Google Gemini API](https://aistudio.google.com/)

- Token de bot do Telegram (opcional, para resumo semanal)

- Chave do Firebase (para FCM, opcional)

  

### 1. Banco de dados

  

```bash

docker run -d \

--name thoth-postgres \

-e POSTGRES_USER=thoth \

-e POSTGRES_PASSWORD=thoth123 \

-e POSTGRES_DB=thoth_db \

-p 5432:5432 \

postgres:15

```

### 2. Backend


```bash

cd backend

# Configure as variáveis de ambiente

export DATABASE_URL="host=localhost user=thoth password=thoth123 dbname=thoth_db sslmode=disable"

export JWT_SECRET="seu_segredo_jwt"

export GEMINI_API_KEY="sua_chave_gemini"

export TELEGRAM_BOT_TOKEN="seu_token_telegram" 


# Compile e execute

go build -o /tmp/thoth-api ./cmd/api/

/tmp/thoth-api

```

O backend sobe na porta `8080`. A documentação Swagger fica disponível em `http://localhost:8080/swagger/index.html`.



### 3. Aplicativo Android


```bash

cd app


# Conecte o dispositivo via USB e habilite depuração USB

# Redirecione a porta para o dispositivo acessar o backend local

adb reverse tcp:8080 tcp:8080


# Compile e instale

JAVA_HOME=/opt/android-studio/jbr ./gradlew installDebug

```

Ou abra o projeto em `app/` no Android Studio e execute normalmente.


### 4. .Env (resumo)

  
| Variável | Descrição | Obrigatório |
|---|---|---|
| `DATABASE_URL` | String de conexão PostgreSQL | Sim |
| `JWT_SECRET` | Segredo para assinar tokens JWT | Sim |
| `GEMINI_API_KEY` | Chave da API Google Gemini | Sim |
| `TELEGRAM_BOT_TOKEN` | Token do bot do Telegram | Opcional |
| `PORT` | Porta HTTP (padrão: 8080) | Opcional |


## Estrutura de pastas


```
Thoth-System/

├── app/ # App Android
│ └── app/src/main/java/com/thoth/app/
│ ├── data/ # Repositórios, DTOs, APIs Retrofit
│ ├── domain/ # Interfaces de repositório
│ ├── presentation/ # ViewModels + Composables (UI)
│ └── service/ # FCM, AlarmManager (notificações)
│
└── backend/ # API Go
├── cmd/api/main.go # Entry point
├── internal/
│ ├─ client/ # Clientes externos (Gemini, Telegram, BCB, AwesomeAPI)
│ ├── handler/ # Handlers HTTP (Gin)
│ ├── middleware/ # Auth JWT
│ ├── model/ # Modelos GORM
│ ├── repository/ # Acesso ao banco de dados
│ ├── router/ # Definição de rotas
│ └── service/ # Lógica de negócio
└── migrations/ # SQL de criação do schema

```

## APIs Externas


| API | Endpoint base | Dados obtidos |
|---|---|---|
| Google Gemini | `generativelanguage.googleapis.com` | Análise de texto/imagem das transações |
| BCB (Banco Central) | `olinda.bcb.gov.br` | SELIC, IPCA e outros indicadores |
| AwesomeAPI | `economia.awesomeapi.com.br` | Cotações: USD, EUR, BTC, ARS |
| Telegram Bot | `api.telegram.org` | Envio do resumo financeiro semanal |

  
