package client

import (
	"encoding/json"
	"fmt"
	"io"
	"net/http"

	"github.com/JvWandermurem/thoth-api/internal/dto"
)

type AwesomeAPIClient struct {
	httpClient *http.Client
}

func NewAwesomeAPIClient() *AwesomeAPIClient {
	return &AwesomeAPIClient{httpClient: &http.Client{}}
}

func (c *AwesomeAPIClient) BuscarCotacoes() (*dto.Cotacoes, error) {
	resp, err := c.httpClient.Get("https://economia.awesomeapi.com.br/json/last/USD-BRL,EUR-BRL")
	if err != nil {
		return nil, err
	}
	defer resp.Body.Close()

	body, err := io.ReadAll(resp.Body)
	if err != nil {
		return nil, err
	}

	var raw map[string]map[string]string
	if err := json.Unmarshal(body, &raw); err != nil {
		return nil, err
	}

	dolar := parseFloat(raw["USDBRL"]["bid"])
	euro := parseFloat(raw["EURBRL"]["bid"])

	return &dto.Cotacoes{Dolar: dolar, Euro: euro}, nil
}

func parseFloat(s string) float64 {
	var f float64
	fmt.Sscanf(s, "%f", &f)
	return f
}