package dto

import "time"

type CriarInvestimentoInput struct {
	BancoID       uint      `json:"banco_id" binding:"required"`
	Nome          string    `json:"nome" binding:"required"`
	PercentualCDI float64   `json:"percentual_cdi" binding:"required,gt=0"`
	DataAplicacao time.Time `json:"data_aplicacao" binding:"required"`
}

type AtualizarInvestimentoInput struct {
	PercentualCDI float64 `json:"percentual_cdi" binding:"required,gt=0"`
}