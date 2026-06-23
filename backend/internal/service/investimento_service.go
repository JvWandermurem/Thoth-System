package service

import (
	"github.com/JvWandermurem/thoth-api/internal/dto"
	"github.com/JvWandermurem/thoth-api/internal/model"
)

type InvestimentoService struct {
	repo IInvestimentoRepository
}

func NewInvestimentoService(repo IInvestimentoRepository) *InvestimentoService {
	return &InvestimentoService{repo: repo}
}

func (s *InvestimentoService) Criar(usuarioID uint, input dto.CriarInvestimentoInput) (*model.Investimento, error) {
	investimento := &model.Investimento{
		UsuarioID:     usuarioID,
		BancoID:       input.BancoID,
		Nome:          input.Nome,
		PercentualCDI: input.PercentualCDI,
		DataAplicacao: input.DataAplicacao,
		Ativo:         true,
	}
	return investimento, s.repo.Criar(investimento)
}

func (s *InvestimentoService) BuscarPorUsuario(usuarioID uint) ([]model.Investimento, error) {
	return s.repo.BuscarPorUsuario(usuarioID)
}

func (s *InvestimentoService) AtualizarPercentualCDI(id uint, input dto.AtualizarInvestimentoInput) (*model.Investimento, error) {
	investimento, err := s.repo.BuscarPorID(id)
	if err != nil {
		return nil, err
	}
	investimento.PercentualCDI = input.PercentualCDI
	return investimento, s.repo.Atualizar(investimento)
}

func (s *InvestimentoService) Desativar(id uint) error {
	investimento, err := s.repo.BuscarPorID(id)
	if err != nil {
		return err
	}
	investimento.Ativo = false
	return s.repo.Atualizar(investimento)
}