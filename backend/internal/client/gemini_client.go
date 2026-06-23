package client

import (
	"bytes"
	"encoding/json"
	"fmt"
	"io"
	"net/http"
	"os"
	"time"
)

type GeminiClient struct {
	apiKey     string
	httpClient *http.Client
}

func NewGeminiClient() *GeminiClient {
	return &GeminiClient{
		apiKey:     os.Getenv("GEMINI_API_KEY"),
		httpClient: &http.Client{},
	}
}

type geminiRequest struct {
	Contents []geminiContent `json:"contents"`
}

type geminiContent struct {
	Parts []geminiPart `json:"parts"`
}

type geminiPart struct {
	Text string `json:"text"`
}

type geminiResponse struct {
	Candidates []struct {
		Content geminiContent `json:"content"`
	} `json:"candidates"`
}

func (c *GeminiClient) ParseTransacao(texto string) (string, error) {
prompt := fmt.Sprintf(`Você é um assistente financeiro brasileiro. O usuário digitou: "%s"

A data e hora atual é: %s

Extraia TODAS as transações mencionadas e retorne APENAS um array JSON válido, sem markdown, sem explicações.

Formato de cada item:
{
  "valor": 0.0,
  "tipo": "SAIDA",
  "banco": "CAIXA",
  "categoria": "DELIVERY",
  "is_investimento": false,
  "data": "2026-06-23T02:00:00Z",
  "texto_original": "50 reais em pizza"
}

Regras CRÍTICAS:
- Retorne SEMPRE um array, mesmo com 1 item: [{...}]
- tipo: "ENTRADA" para recebimentos, salário, dinheiro encontrado, transferência recebida. "SAIDA" para gastos, compras, pagamentos
- banco: use APENAS um destes códigos: ITAU, SANTANDER, BRADESCO, XP, WIZE, IFOOD, CAIXA, BTG, NUBANK
- Se apenas UM banco for mencionado na frase, aplique ele a TODAS as transações
- Se NENHUM banco for mencionado, use "OUTRO" — NUNCA invente um banco
- categoria: ALIMENTACAO, TRANSPORTE, DELIVERY, LAZER, SAUDE, EDUCACAO, SALARIO, FREELA, INVESTIMENTO, TRANSFERENCIA, OUTRO
- data: use SEMPRE a data atual fornecida acima quando não mencionada explicitamente
- texto_original: apenas o trecho da frase referente àquela transação específica
- is_investimento: true apenas para aportes ou resgates de investimentos
- texto_original: um resumo curto e descritivo APENAS daquela transação, máximo 5 palavras. Exemplos:
  * "pizza" → "Pizza delivery"
  * "50 reais em compras de mercado" → "Compras de mercado"
  * "achei 10 reais no chão" → "Dinheiro encontrado"
  NÃO copie a frase original do usuário.`, 
    texto,
    time.Now().UTC().Format(time.RFC3339),
)
	body := geminiRequest{
		Contents: []geminiContent{
			{Parts: []geminiPart{{Text: prompt}}},
		},
	}

	bodyBytes, err := json.Marshal(body)
	if err != nil {
		return "", fmt.Errorf("erro ao serializar request Gemini: %w", err)
	}

	url := fmt.Sprintf(
		"https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=%s",
		c.apiKey,
	)

	resp, err := c.httpClient.Post(url, "application/json", bytes.NewBuffer(bodyBytes))
	if err != nil {
		return "", fmt.Errorf("erro na chamada Gemini: %w", err)
	}
	defer resp.Body.Close()

	respBytes, err := io.ReadAll(resp.Body)
	if err != nil {
		return "", fmt.Errorf("erro ao ler resposta Gemini: %w", err)
	}

	if resp.StatusCode != http.StatusOK {
		return "", fmt.Errorf("Gemini retornou status %d: %s", resp.StatusCode, string(respBytes))
	}

	var geminiResp geminiResponse
	if err := json.Unmarshal(respBytes, &geminiResp); err != nil {
		return "", fmt.Errorf("erro ao deserializar resposta Gemini: %w", err)
	}

	if len(geminiResp.Candidates) == 0 || len(geminiResp.Candidates[0].Content.Parts) == 0 {
		return "", fmt.Errorf("resposta vazia do Gemini")
	}

	return geminiResp.Candidates[0].Content.Parts[0].Text, nil
}
