package service

import (
	"encoding/json"
	"fmt"
	"time"

	"github.com/JvWandermurem/thoth-api/internal/dto"
	"github.com/JvWandermurem/thoth-api/internal/model"
)

type TransacaoService struct {
	repo          ITransacaoRepository
	bancoRepo     IBancoRepository
	categoriaRepo ICategoriaRepository
	gemini        IGeminiClient
}

func NewTransacaoService(
	repo ITransacaoRepository,
	bancoRepo IBancoRepository,
	categoriaRepo ICategoriaRepository,
	gemini IGeminiClient,
) *TransacaoService {
	return &TransacaoService{
		repo:          repo,
		bancoRepo:     bancoRepo,
		categoriaRepo: categoriaRepo,
		gemini:        gemini,
	}
}

type geminiParseResult struct {
	Valor          float64 `json:"valor"`
	Tipo           string  `json:"tipo"`
	Banco          string  `json:"banco"`
	Categoria      string  `json:"categoria"`
	IsInvestimento bool    `json:"is_investimento"`
	Data           string  `json:"data"`
	TextoOriginal  string  `json:"texto_original"`
}

func (s *TransacaoService) ParseTexto(texto string) (*dto.ParseTransacaoResponse, error) {
	jsonStr, err := s.gemini.ParseTransacao(texto)
	if err != nil {
		return nil, fmt.Errorf("erro ao chamar Gemini: %w", err)
	}

	var parsed []geminiParseResult
	if err := json.Unmarshal([]byte(jsonStr), &parsed); err != nil {
		return nil, fmt.Errorf("erro ao parsear resposta do Gemini: %w", err)
	}

	bancos, err := s.bancoRepo.BuscarTodos()
	if err != nil {
		return nil, err
	}
	bancoMap := make(map[string]model.Banco, len(bancos))
	for _, b := range bancos {
		bancoMap[b.Codigo] = b
	}

	categorias, err := s.categoriaRepo.BuscarTodos()
	if err != nil {
		return nil, err
	}
	categoriaMap := make(map[string]model.Categoria, len(categorias))
	for _, c := range categorias {
		categoriaMap[c.Codigo] = c
	}

	transacoes := make([]model.Transacao, 0, len(parsed))
	for _, p := range parsed {
		banco := bancoMap[p.Banco]
		categoria := categoriaMap[p.Categoria]

		data, _ := time.Parse(time.RFC3339, p.Data)
		if data.IsZero() {
			data = time.Now()
		}

		transacoes = append(transacoes, model.Transacao{
			BancoID:        banco.ID,
			Banco:          banco,
			CategoriaID:    categoria.ID,
			Categoria:      categoria,
			Valor:          p.Valor,
			Tipo:           p.Tipo,
			IsInvestimento: p.IsInvestimento,
			Data:           data,
			TextoOriginal:  p.TextoOriginal,
		})
	}

	return &dto.ParseTransacaoResponse{
		Transacoes: transacoes,
		Confirmado: false,
	}, nil
}

func (s *TransacaoService) Criar(usuarioID uint, input dto.CriarTransacaoInput) (*model.Transacao, error) {
	transacao := &model.Transacao{
		UsuarioID:      usuarioID,
		BancoID:        input.BancoID,
		CategoriaID:    input.CategoriaID,
		InvestimentoID: input.InvestimentoID,
		Valor:          input.Valor,
		Tipo:           input.Tipo,
		IsInvestimento: input.IsInvestimento,
		Data:           input.Data,
		TextoOriginal:  input.TextoOriginal,
	}
	return transacao, s.repo.Criar(transacao)
}

func (s *TransacaoService) BuscarPorPeriodo(usuarioID uint, inicio, fim time.Time) ([]model.Transacao, error) {
	return s.repo.BuscarPorPeriodo(usuarioID, inicio, fim)
}

func (s *TransacaoService) BuscarPorUsuario(usuarioID uint) ([]model.Transacao, error) {
	return s.repo.BuscarPorUsuario(usuarioID)
}

func (s *TransacaoService) Deletar(id uint) error {
	return s.repo.Deletar(id)
}