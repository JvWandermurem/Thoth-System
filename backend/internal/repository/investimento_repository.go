package repository

import (
	"github.com/JvWandermurem/thoth-api/internal/model"
	"gorm.io/gorm"
)

type InvestimentoRepository struct {
	db *gorm.DB
}

func NewInvestimentoRepository(db *gorm.DB) *InvestimentoRepository {
	return &InvestimentoRepository{db: db}
}

func (r *InvestimentoRepository) Criar(i *model.Investimento) error {
	return r.db.Create(i).Error
}

func (r *InvestimentoRepository) BuscarPorID(id uint) (*model.Investimento, error) {
	var i model.Investimento
	err := r.db.Preload("Banco").First(&i, id).Error
	return &i, err
}

func (r *InvestimentoRepository) BuscarPorUsuario(usuarioID uint) ([]model.Investimento, error) {
	var investimentos []model.Investimento
	err := r.db.Preload("Banco").
		Where("usuario_id = ? AND ativo = true", usuarioID).
		Find(&investimentos).Error
	return investimentos, err
}

func (r *InvestimentoRepository) Atualizar(i *model.Investimento) error {
	return r.db.Save(i).Error
}