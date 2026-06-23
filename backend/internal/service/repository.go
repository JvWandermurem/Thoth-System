package service

import (
	"time"
	"github.com/JvWandermurem/thoth-api/internal/model"
	"github.com/JvWandermurem/thoth-api/internal/dto"

)

type IUsuarioRepository interface {
	Criar(usuario *model.Usuario) error
	BuscarPorEmail(email string) (*model.Usuario, error)
	BuscarPorID(id uint) (*model.Usuario, error)
	BuscarTodosAtivos() ([]model.Usuario, error)
	Atualizar(usuario *model.Usuario) error
}

type ITransacaoRepository interface {
	Criar(t *model.Transacao) error
	BuscarPorID(id uint) (*model.Transacao, error)
	BuscarPorPeriodo(usuarioID uint, inicio, fim time.Time) ([]model.Transacao, error)
	BuscarPorUsuario(usuarioID uint) ([]model.Transacao, error)
	Atualizar(t *model.Transacao) error
	Deletar(id uint) error
}

type IInvestimentoRepository interface {
	Criar(i *model.Investimento) error
	BuscarPorID(id uint) (*model.Investimento, error)
	BuscarPorUsuario(usuarioID uint) ([]model.Investimento, error)
	Atualizar(i *model.Investimento) error
}

type IBancoRepository interface {
	BuscarTodos() ([]model.Banco, error)
	BuscarPorID(id uint) (*model.Banco, error)
	Criar(b *model.Banco) error
}

type ICategoriaRepository interface {
	BuscarTodos() ([]model.Categoria, error)
	BuscarPorID(id uint) (*model.Categoria, error)
	Criar(c *model.Categoria) error
}

type ISaldoRepository interface {
	Criar(s *model.SaldoInicial) error
	BuscarPorUsuarioBancoReferencia(usuarioID, bancoID uint, referencia time.Time) (*model.SaldoInicial, error)
	BuscarPorUsuarioReferencia(usuarioID uint, referencia time.Time) ([]model.SaldoInicial, error)
	Atualizar(s *model.SaldoInicial) error
}

type IGeminiClient interface {
	ParseTransacao(texto string) (string, error)
}

type ITelegramClient interface {
	EnviarMensagem(chatID, texto string) error
}

type IBCBClient interface {
	BuscarIndicadores() (*dto.IndicadoresBCB, error)
}

type IAwesomeAPIClient interface {
	BuscarCotacoes() (*dto.Cotacoes, error)
}