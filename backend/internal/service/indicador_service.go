package service

import (
	"github.com/JvWandermurem/thoth-api/internal/dto"
)

type IndicadorService struct {
	bcbClient     IBCBClient
	awesomeClient IAwesomeAPIClient
}

func NewIndicadorService(bcbClient IBCBClient, awesomeClient IAwesomeAPIClient) *IndicadorService {
	return &IndicadorService{bcbClient: bcbClient, awesomeClient: awesomeClient}
}

func (s *IndicadorService) Buscar() (*dto.IndicadoresResponse, error) {
	bcb, err := s.bcbClient.BuscarIndicadores()
	if err != nil {
		return nil, err
	}

	cotacoes, err := s.awesomeClient.BuscarCotacoes()
	if err != nil {
		return nil, err
	}

	return &dto.IndicadoresResponse{
		Selic: bcb.Selic,
		CDI:   bcb.CDI,
		Dolar: cotacoes.Dolar,
		Euro:  cotacoes.Euro,
	}, nil
}