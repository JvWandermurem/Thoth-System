package dto

import "github.com/JvWandermurem/thoth-api/internal/model"

type CadastroInput struct {
	Nome           string `json:"nome" binding:"required"`
	Email          string `json:"email" binding:"required,email"`
	Senha          string `json:"senha" binding:"required,min=6"`
	TelegramChatID string `json:"telegram_chat_id"`
}

type LoginInput struct {
	Email string `json:"email" binding:"required,email"`
	Senha string `json:"senha" binding:"required"`
}

type AuthResponse struct {
	Token   string        `json:"token"`
	Usuario model.Usuario `json:"usuario"`
}