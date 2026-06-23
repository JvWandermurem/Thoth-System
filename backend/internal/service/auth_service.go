package service

import (
	"errors"
	"os"
	"time"

	"github.com/JvWandermurem/thoth-api/internal/dto"
	"github.com/JvWandermurem/thoth-api/internal/model"
	"github.com/golang-jwt/jwt/v5"
	"golang.org/x/crypto/bcrypt"
)

type AuthService struct {
	repo IUsuarioRepository
}

func NewAuthService(repo IUsuarioRepository) *AuthService {
	return &AuthService{repo: repo}
}

func (s *AuthService) Cadastrar(input dto.CadastroInput) (*dto.AuthResponse, error) {
	hash, err := bcrypt.GenerateFromPassword([]byte(input.Senha), bcrypt.DefaultCost)
	if err != nil {
		return nil, err
	}

	usuario := &model.Usuario{
		Nome:           input.Nome,
		Email:          input.Email,
		SenhaHash:      string(hash),
		TelegramChatID: input.TelegramChatID,
		Ativo:          true,
	}

	if err := s.repo.Criar(usuario); err != nil {
		return nil, errors.New("email já cadastrado")
	}

	token, err := gerarToken(usuario.ID)
	if err != nil {
		return nil, err
	}

	return &dto.AuthResponse{Token: token, Usuario: *usuario}, nil
}

func (s *AuthService) Login(input dto.LoginInput) (*dto.AuthResponse, error) {
	usuario, err := s.repo.BuscarPorEmail(input.Email)
	if err != nil {
		return nil, errors.New("credenciais inválidas")
	}

	if err := bcrypt.CompareHashAndPassword([]byte(usuario.SenhaHash), []byte(input.Senha)); err != nil {
		return nil, errors.New("credenciais inválidas")
	}

	token, err := gerarToken(usuario.ID)
	if err != nil {
		return nil, err
	}

	return &dto.AuthResponse{Token: token, Usuario: *usuario}, nil
}

func gerarToken(usuarioID uint) (string, error) {
	claims := jwt.MapClaims{
		"usuario_id": usuarioID,
		"exp":        time.Now().Add(7 * 24 * time.Hour).Unix(),
	}
	token := jwt.NewWithClaims(jwt.SigningMethodHS256, claims)
	return token.SignedString([]byte(os.Getenv("JWT_SECRET")))
}