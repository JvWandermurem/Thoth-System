package service

import (
	"github.com/JvWandermurem/thoth-api/internal/dto"
	"github.com/JvWandermurem/thoth-api/internal/model"
)

type BancoService struct {
	repo IBancoRepository
}

func NewBancoService(repo IBancoRepository) *BancoService {
	return &BancoService{repo: repo}
}

func (s *BancoService) BuscarTodos() ([]model.Banco, error) {
	return s.repo.BuscarTodos()
}

func (s *BancoService) Criar(input dto.CriarBancoInput) (*model.Banco, error) {
	banco := &model.Banco{
		Nome:   input.Nome,
		Codigo: input.Codigo,
	}
	return banco, s.repo.Criar(banco)
}