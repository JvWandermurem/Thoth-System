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
	// Verifica a cada minuto quais usuários devem receber o resumo agora
	c.AddFunc("* * * * *", func() {
		agora := time.Now()
		diaAtual := int(agora.Weekday()) // 0=Dom, 1=Seg, ..., 6=Sáb (igual ao app)
		horaAtual := agora.Format("15:04")

		usuarios, err := s.usuarioRepo.BuscarTodosAtivos()
		if err != nil {
			log.Println("Cron: erro ao buscar usuários:", err)
			return
		}
		for _, u := range usuarios {
			if u.TelegramChatID == "" {
				continue
			}
			if u.DiaResumo == diaAtual && u.HoraResumo == horaAtual {
				log.Printf("Cron: enviando resumo para usuário %d (%s)\n", u.ID, u.Nome)
				if err := s.EnviarResumoManual(u.ID, u.TelegramChatID); err != nil {
					log.Printf("Cron: erro ao enviar para usuário %d: %v\n", u.ID, err)
				}
			}
		}
	})
	c.Start()
	log.Println("Cron do resumo semanal iniciado (verificação por minuto)")
}

func (s *ResumoService) EnviarResumoManual(usuarioID uint, chatID string) error {
	resumo, err := s.GerarResumoSemanal(usuarioID)
	if err != nil {
		return err
	}
	return s.telegram.EnviarMensagem(chatID, resumo)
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