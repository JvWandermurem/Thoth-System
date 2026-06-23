package repository

import (
	"github.com/JvWandermurem/thoth-api/internal/model"
	"gorm.io/gorm"
)

type UsuarioRepository struct {
	db *gorm.DB
}

func NewUsuarioRepository(db *gorm.DB) *UsuarioRepository {
	return &UsuarioRepository{db: db}
}

func (r *UsuarioRepository) Criar(usuario *model.Usuario) error {
	return r.db.Create(usuario).Error
}

func (r *UsuarioRepository) BuscarPorEmail(email string) (*model.Usuario, error) {
	var usuario model.Usuario
	err := r.db.Where("email = ?", email).First(&usuario).Error
	return &usuario, err
}

func (r *UsuarioRepository) BuscarPorID(id uint) (*model.Usuario, error) {
	var usuario model.Usuario
	err := r.db.First(&usuario, id).Error
	return &usuario, err
}

func (r *UsuarioRepository) BuscarTodosAtivos() ([]model.Usuario, error) {
	var usuarios []model.Usuario
	err := r.db.Where("ativo = true AND telegram_chat_id != ''").Find(&usuarios).Error
	return usuarios, err
}

func (r *UsuarioRepository) Atualizar(usuario *model.Usuario) error {
	return r.db.Save(usuario).Error
}