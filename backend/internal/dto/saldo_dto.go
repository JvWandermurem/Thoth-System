package dto

import (
	"fmt"
	"time"
)

func (i CriarSaldoInput) ParseReferencia() (time.Time, error) {
	t, err := time.Parse("2006-01-02", i.Referencia)
	if err != nil {
		t, err = time.Parse(time.RFC3339, i.Referencia)
	}
	if err != nil {
		return time.Time{}, fmt.Errorf("referencia inválida: use YYYY-MM-DD")
	}
	return t, nil
}

type CriarSaldoInput struct {
	BancoID    uint    `json:"banco_id" binding:"required"`
	Valor      float64 `json:"valor" binding:"required"`
	Referencia string  `json:"referencia" binding:"required"`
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