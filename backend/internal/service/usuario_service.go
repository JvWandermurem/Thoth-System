package service

import (
	"github.com/JvWandermurem/thoth-api/internal/dto"
	"github.com/JvWandermurem/thoth-api/internal/model"
)

type UsuarioService struct {
	repo IUsuarioRepository
}

func NewUsuarioService(repo IUsuarioRepository) *UsuarioService {
	return &UsuarioService{repo: repo}
}

func (s *UsuarioService) BuscarPerfil(usuarioID uint) (*model.Usuario, error) {
	return s.repo.BuscarPorID(usuarioID)
}

func (s *UsuarioService) AtualizarPerfil(usuarioID uint, input dto.AtualizarPerfilInput) (*model.Usuario, error) {
	usuario, err := s.repo.BuscarPorID(usuarioID)
	if err != nil {
		return nil, err
	}

	if input.Nome != "" {
		usuario.Nome = input.Nome
	}
	if input.TelegramChatID != "" {
		usuario.TelegramChatID = input.TelegramChatID
	}
	if input.DiaResumo != nil {
		usuario.DiaResumo = *input.DiaResumo
	}
	if input.HoraResumo != "" {
		usuario.HoraResumo = input.HoraResumo
	}

	return usuario, s.repo.Atualizar(usuario)
}
