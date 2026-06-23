package service

import (
	"time"

	"github.com/JvWandermurem/thoth-api/internal/dto"
	"github.com/JvWandermurem/thoth-api/internal/model"
)

type SaldoService struct {
	saldoRepo    ISaldoRepository
	transacaoRepo ITransacaoRepository
}

func NewSaldoService(saldoRepo ISaldoRepository, transacaoRepo ITransacaoRepository) *SaldoService {
	return &SaldoService{saldoRepo: saldoRepo, transacaoRepo: transacaoRepo}
}

func (s *SaldoService) Criar(usuarioID uint, input dto.CriarSaldoInput) (*model.SaldoInicial, error) {
	ref, err := input.ParseReferencia()
	if err != nil {
		return nil, err
	}
	// Upsert: atualiza se já existir saldo para este banco/mês
	existing, err := s.saldoRepo.BuscarPorUsuarioBancoReferencia(usuarioID, input.BancoID, ref)
	if err == nil && existing.ID > 0 {
		existing.Valor = input.Valor
		return existing, s.saldoRepo.Atualizar(existing)
	}
	saldo := &model.SaldoInicial{
		UsuarioID:  usuarioID,
		BancoID:    input.BancoID,
		Valor:      input.Valor,
		Referencia: ref,
	}
	return saldo, s.saldoRepo.Criar(saldo)
}

func (s *SaldoService) BuscarSaldoAtual(usuarioID uint, referencia time.Time) (*dto.SaldoTotalResponse, error) {
	saldos, err := s.saldoRepo.BuscarPorUsuarioReferencia(usuarioID, referencia)
	if err != nil {
		return nil, err
	}

	// Usa fim do dia atual para incluir transações com timestamp ligeiramente no futuro
	agora := time.Now()
	fimDoDia := time.Date(agora.Year(), agora.Month(), agora.Day(), 23, 59, 59, 0, agora.Location())
	transacoes, err := s.transacaoRepo.BuscarPorPeriodo(usuarioID, referencia, fimDoDia)
	if err != nil {
		return nil, err
	}

	// Calcula saldo atual por banco
	movimentos := make(map[uint]float64)
	for _, t := range transacoes {
		if t.IsInvestimento || t.TransferenciaParID != nil {
			continue
		}
		if t.Tipo == string(model.TipoEntrada) {
			movimentos[t.BancoID] += t.Valor
		} else {
			movimentos[t.BancoID] -= t.Valor
		}
	}

	var response dto.SaldoTotalResponse
	for _, s := range saldos {
		saldoAtual := s.Valor + movimentos[s.BancoID]
		response.Saldos = append(response.Saldos, dto.SaldoAtualResponse{
			BancoID:   s.BancoID,
			BancoNome: s.Banco.Nome,
			Saldo:     saldoAtual,
		})
		response.Total += saldoAtual
	}

	return &response, nil
}