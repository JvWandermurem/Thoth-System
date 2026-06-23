package service

import (
	"github.com/JvWandermurem/thoth-api/internal/dto"
	"github.com/JvWandermurem/thoth-api/internal/model"
)

type CategoriaService struct {
	repo ICategoriaRepository
}

func NewCategoriaService(repo ICategoriaRepository) *CategoriaService {
	return &CategoriaService{repo: repo}
}

func (s *CategoriaService) BuscarTodos() ([]model.Categoria, error) {
	return s.repo.BuscarTodos()
}

func (s *CategoriaService) Criar(input dto.CriarCategoriaInput) (*model.Categoria, error) {
	categoria := &model.Categoria{
		Nome:   input.Nome,
		Codigo: input.Codigo,
	}
	return categoria, s.repo.Criar(categoria)
}