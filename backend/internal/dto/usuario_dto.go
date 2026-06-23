package dto

type AtualizarPerfilInput struct {
	Nome           string `json:"nome"`
	TelegramChatID string `json:"telegram_chat_id"`
	DiaResumo      *int   `json:"dia_resumo"`
	HoraResumo     string `json:"hora_resumo"`
}
