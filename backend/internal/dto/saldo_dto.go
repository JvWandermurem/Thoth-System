package dto

import "time"

type CriarSaldoInput struct {
	BancoID    uint      `json:"banco_id" binding:"required"`
	Valor      float64   `json:"valor" binding:"required"`
	Referencia time.Time `json:"referencia" binding:"required"`
}

type SaldoAtualResponse struct {
	BancoID   uint    `json:"banco_id"`
	BancoNome string  `json:"banco_nome"`
	Saldo     float64 `json:"saldo"`
}

type SaldoTotalResponse struct {
	Saldos []SaldoAtualResponse `json:"saldos"`
	Total  float64              `json:"total"`
}