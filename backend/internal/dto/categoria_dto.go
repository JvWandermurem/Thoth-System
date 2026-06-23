package dto

type CriarCategoriaInput struct {
	Nome   string `json:"nome" binding:"required"`
	Codigo string `json:"codigo" binding:"required"`
}