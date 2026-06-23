package repository

import (
	"time"

	"github.com/JvWandermurem/thoth-api/internal/model"
	"gorm.io/gorm"
)

type TransacaoRepository struct {
	db *gorm.DB
}

func NewTransacaoRepository(db *gorm.DB) *TransacaoRepository {
	return &TransacaoRepository{db: db}
}

func (r *TransacaoRepository) Criar(t *model.Transacao) error {
	return r.db.Create(t).Error
}

func (r *TransacaoRepository) BuscarPorID(id uint) (*model.Transacao, error) {
	var t model.Transacao
	err := r.db.Preload("Banco").Preload("Categoria").Preload("Investimento").
		First(&t, id).Error
	return &t, err
}

func (r *TransacaoRepository) BuscarPorPeriodo(usuarioID uint, inicio, fim time.Time) ([]model.Transacao, error) {
	var transacoes []model.Transacao
	err := r.db.Preload("Banco").Preload("Categoria").
		Where("usuario_id = ? AND data BETWEEN ? AND ?", usuarioID, inicio, fim).
		Order("data DESC").
		Find(&transacoes).Error
	return transacoes, err
}

func (r *TransacaoRepository) BuscarPorUsuario(usuarioID uint) ([]model.Transacao, error) {
	var transacoes []model.Transacao
	err := r.db.Preload("Banco").Preload("Categoria").
		Where("usuario_id = ?", usuarioID).
		Order("data DESC").
		Find(&transacoes).Error
	return transacoes, err
}

func (r *TransacaoRepository) Atualizar(t *model.Transacao) error {
	return r.db.Save(t).Error
}

func (r *TransacaoRepository) Deletar(id uint) error {
	return r.db.Delete(&model.Transacao{}, id).Error
}