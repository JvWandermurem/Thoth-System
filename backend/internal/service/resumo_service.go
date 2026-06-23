package service

import (
	"fmt"
	"log"
	"time"

	"github.com/robfig/cron/v3"
)

type ResumoService struct {
	transacaoRepo ITransacaoRepository
	usuarioRepo   IUsuarioRepository
	telegram      ITelegramClient
}

func NewResumoService(
	transacaoRepo ITransacaoRepository,
	usuarioRepo IUsuarioRepository,
	telegram ITelegramClient,
) *ResumoService {
	return &ResumoService{
		transacaoRepo: transacaoRepo,
		usuarioRepo:   usuarioRepo,
		telegram:      telegram,
	}
}

func (s *ResumoService) IniciarCron() {
	c := cron.New()
	// Roda todo domingo às 20h
	c.AddFunc("0 20 * * 0", func() {
		log.Println("Iniciando envio de resumo semanal...")
		s.enviarResumoTodos()
	})
	c.Start()
	log.Println("Cron do resumo semanal iniciado")
}

func (s *ResumoService) enviarResumoTodos() {
	// Busca todos os usuários ativos com telegram configurado
	// Por enquanto envia pro usuário ID 1 como exemplo
	// TODO: buscar todos os usuários ativos
	resumo, err := s.GerarResumoSemanal(1)
	if err != nil {
		log.Println("Erro ao gerar resumo:", err)
		return
	}
	log.Println("Resumo gerado:", resumo)
}

func (s *ResumoService) GerarResumoSemanal(usuarioID uint) (string, error) {
	fim := time.Now()
	inicio := fim.AddDate(0, 0, -7)

	transacoes, err := s.transacaoRepo.BuscarPorPeriodo(usuarioID, inicio, fim)
	if err != nil {
		return "", err
	}

	var totalEntradas, totalSaidas float64
	gastosPorBanco := make(map[string]float64)

	for _, t := range transacoes {
		if t.IsInvestimento || t.TransferenciaParID != nil {
			continue
		}
		if t.Tipo == "ENTRADA" {
			totalEntradas += t.Valor
		} else {
			totalSaidas += t.Valor
			gastosPorBanco[t.Banco.Nome] += t.Valor
		}
	}

	resumo := fmt.Sprintf(
		"📊 *Resumo semanal Thoth*\n\n"+
			"📅 %s até %s\n\n"+
			"✅ Entradas: R$ %.2f\n"+
			"❌ Saídas: R$ %.2f\n"+
			"💰 Saldo do período: R$ %.2f\n\n"+
			"*Gastos por banco:*\n",
		inicio.Format("02/01"),
		fim.Format("02/01"),
		totalEntradas,
		totalSaidas,
		totalEntradas-totalSaidas,
	)

	for banco, valor := range gastosPorBanco {
		resumo += fmt.Sprintf("• %s: R$ %.2f\n", banco, valor)
	}

	return resumo, nil
}