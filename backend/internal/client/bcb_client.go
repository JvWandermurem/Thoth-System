package client

import (
	"encoding/json"
	"fmt"
	"io"
	"net/http"
	"strconv"

	"github.com/JvWandermurem/thoth-api/internal/dto"
)

type BCBClient struct {
	httpClient *http.Client
}

func NewBCBClient() *BCBClient {
	return &BCBClient{httpClient: &http.Client{}}
}

type BCBResponse struct {
	Value []struct {
		Valor string `json:"valor"`
		Data  string `json:"data"`
	} `json:"value"`
}

func (c *BCBClient) BuscarIndicadores() (*dto.IndicadoresBCB, error) {
	selic, err := c.buscarSerie(432)
	if err != nil {
		return nil, err
	}

	cdi, err := c.buscarSerie(12)
	if err != nil {
		return nil, err
	}

	return &dto.IndicadoresBCB{Selic: selic, CDI: cdi}, nil
}

func (c *BCBClient) buscarSerie(serie int) (float64, error) {
	url := fmt.Sprintf(
		"https://api.bcb.gov.br/dados/serie/bcdata.sgs.%d/dados/ultimos/1?formato=json",
		serie,
	)

	resp, err := c.httpClient.Get(url)
	if err != nil {
		return 0, err
	}
	defer resp.Body.Close()

	body, err := io.ReadAll(resp.Body)
	if err != nil {
		return 0, err
	}

	// BCB retorna array direto: [{"valor": "10.50", "data": "23/06/2026"}]
	var resultado []struct {
		Valor string `json:"valor"`
		Data  string `json:"data"`
	}
	if err := json.Unmarshal(body, &resultado); err != nil {
		return 0, err
	}

	if len(resultado) == 0 {
		return 0, fmt.Errorf("sem dados para série %d", serie)
	}

	return strconv.ParseFloat(resultado[0].Valor, 64)
}