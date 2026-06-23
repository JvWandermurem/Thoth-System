package repository

import (
	"github.com/JvWandermurem/thoth-api/internal/model"
	"gorm.io/gorm"
)

type BancoRepository struct {
	db *gorm.DB
}

func NewBancoRepository(db *gorm.DB) *BancoRepository {
	return &BancoRepository{db: db}
}

func (r *BancoRepository) BuscarTodos() ([]model.Banco, error) {
	var bancos []model.Banco
	err := r.db.Find(&bancos).Error
	return bancos, err
}

func (r *BancoRepository) BuscarPorID(id uint) (*model.Banco, error) {
	var banco model.Banco
	err := r.db.First(&banco, id).Error
	return &banco, err
}

func (r *BancoRepository) Criar(b *model.Banco) error {
	return r.db.Create(b).Error
}