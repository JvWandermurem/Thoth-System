package repository

import (
	"github.com/JvWandermurem/thoth-api/internal/model"
	"gorm.io/gorm"
)

type CategoriaRepository struct {
	db *gorm.DB
}

func NewCategoriaRepository(db *gorm.DB) *CategoriaRepository {
	return &CategoriaRepository{db: db}
}

func (r *CategoriaRepository) BuscarTodos() ([]model.Categoria, error) {
	var categorias []model.Categoria
	err := r.db.Find(&categorias).Error
	return categorias, err
}

func (r *CategoriaRepository) BuscarPorID(id uint) (*model.Categoria, error) {
	var categoria model.Categoria
	err := r.db.First(&categoria, id).Error
	return &categoria, err
}

func (r *CategoriaRepository) Criar(c *model.Categoria) error {
	return r.db.Create(c).Error
}