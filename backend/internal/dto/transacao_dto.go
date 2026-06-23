package dto

import (
	"time"
	"github.com/JvWandermurem/thoth-api/internal/model"
)

type ParseTransacaoInput struct {
	Texto string `json:"texto" binding:"required"`
}

type ParseTransacaoResponse struct {
	Transacoes []model.Transacao `json:"transacoes"`
	Confirmado bool              `json:"confirmado"`
}

type CriarTransacaoInput struct {
	BancoID        uint      `json:"banco_id" binding:"required"`
	CategoriaID    uint      `json:"categoria_id" binding:"required"`
	InvestimentoID *uint     `json:"investimento_id"`
	Valor          float64   `json:"valor" binding:"required,gt=0"`
	Tipo           string    `json:"tipo" binding:"required,oneof=ENTRADA SAIDA"`
	IsInvestimento bool      `json:"is_investimento"`
	Data           time.Time `json:"data" binding:"required"`
	TextoOriginal  string    `json:"texto_original"`
}

type FiltroTransacaoInput struct {
	Inicio time.Time `form:"inicio"`
	Fim    time.Time `form:"fim"`
}