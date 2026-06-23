package repository

import (
	"time"

	"github.com/JvWandermurem/thoth-api/internal/model"
	"gorm.io/gorm"
)

type SaldoRepository struct {
	db *gorm.DB
}

func NewSaldoRepository(db *gorm.DB) *SaldoRepository {
	return &SaldoRepository{db: db}
}

func (r *SaldoRepository) Criar(s *model.SaldoInicial) error {
	return r.db.Create(s).Error
}

func (r *SaldoRepository) BuscarPorUsuarioBancoReferencia(usuarioID, bancoID uint, referencia time.Time) (*model.SaldoInicial, error) {
	var saldo model.SaldoInicial
	err := r.db.Preload("Banco").
		Where("usuario_id = ? AND banco_id = ? AND referencia = ?", usuarioID, bancoID, referencia).
		First(&saldo).Error
	return &saldo, err
}

func (r *SaldoRepository) BuscarPorUsuarioReferencia(usuarioID uint, referencia time.Time) ([]model.SaldoInicial, error) {
	var saldos []model.SaldoInicial
	err := r.db.Preload("Banco").
		Where("usuario_id = ? AND referencia = ?", usuarioID, referencia).
		Find(&saldos).Error
	return saldos, err
}

func (r *SaldoRepository) Atualizar(s *model.SaldoInicial) error {
	return r.db.Save(s).Error
}