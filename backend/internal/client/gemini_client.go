package client

import (
	"bytes"
	"encoding/json"
	"fmt"
	"io"
	"log"
	"net/http"
	"os"
)

type GeminiClient struct {
	apiKey     string
	httpClient *http.Client
}

func NewGeminiClient() *GeminiClient {
	apiKey := os.Getenv("GEMINI_API_KEY")
	log.Printf("[Gemini] API key carregada: %s...%s", apiKey[:4], apiKey[len(apiKey)-4:])
	return &GeminiClient{
		apiKey:     apiKey,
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
	log.Printf("[Gemini] Iniciando parse do texto: %q", texto)

	prompt := fmt.Sprintf(`Você é um assistente financeiro. O usuário digitou: "%s"
	
Extraia as informações e retorne APENAS um JSON válido, sem markdown, sem explicações, no formato:
{
  "valor": 0.0,
  "tipo": "SAIDA",
  "banco": "ITAU",
  "categoria": "DELIVERY",
  "is_investimento": false,
  "data": "2006-01-02T15:04:05Z"
}

Regras:
- tipo: "ENTRADA" para recebimentos/salário, "SAIDA" para gastos
- banco: um dos valores (ITAU, SANTANDER, BRADESCO, XP, WIZE, IFOOD, CAIXA, BTG, NUBANK)
- categoria: um dos valores (ALIMENTACAO, TRANSPORTE, DELIVERY, LAZER, SAUDE, EDUCACAO, SALARIO, FREELA, INVESTIMENTO, TRANSFERENCIA, OUTRO)
- data: use a data atual se não mencionada
- is_investimento: true apenas se for aporte ou resgate de investimento`, texto)

	body := geminiRequest{
		Contents: []geminiContent{
			{Parts: []geminiPart{{Text: prompt}}},
		},
	}

	bodyBytes, err := json.Marshal(body)
	if err != nil {
		return "", fmt.Errorf("[Gemini] erro ao serializar request: %w", err)
	}

url := fmt.Sprintf(
    "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash-lite:generateContent?key=%s",
    c.apiKey,
)
	log.Printf("[Gemini] Chamando URL: %s", url[:80]+"...")

	resp, err := c.httpClient.Post(url, "application/json", bytes.NewBuffer(bodyBytes))
	if err != nil {
		return "", fmt.Errorf("[Gemini] erro na chamada HTTP: %w", err)
	}
	defer resp.Body.Close()

	log.Printf("[Gemini] Status da resposta: %d", resp.StatusCode)

	respBytes, err := io.ReadAll(resp.Body)
	if err != nil {
		return "", fmt.Errorf("[Gemini] erro ao ler resposta: %w", err)
	}

	log.Printf("[Gemini] Body da resposta: %s", string(respBytes))

	var geminiResp geminiResponse
	if err := json.Unmarshal(respBytes, &geminiResp); err != nil {
		return "", fmt.Errorf("[Gemini] erro ao deserializar resposta: %w", err)
	}

	log.Printf("[Gemini] Candidatos recebidos: %d", len(geminiResp.Candidates))

	if len(geminiResp.Candidates) == 0 {
		return "", fmt.Errorf("resposta vazia do Gemini")
	}

	result := geminiResp.Candidates[0].Content.Parts[0].Text
	log.Printf("[Gemini] Resultado: %s", result)

	return result, nil
}