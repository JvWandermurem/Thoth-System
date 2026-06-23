package handler

import (
	"net/http"

	"github.com/gin-gonic/gin"
	"github.com/JvWandermurem/thoth-api/internal/dto"
	"github.com/JvWandermurem/thoth-api/internal/service"
)

type CategoriaHandler struct {
	service *service.CategoriaService
}

func NewCategoriaHandler(service *service.CategoriaService) *CategoriaHandler {
	return &CategoriaHandler{service: service}
}

// @Summary      Listar categorias
// @Tags         categorias
// @Produce      json
// @Success      200  {array}   model.Categoria
// @Failure      500  {object}  map[string]string
// @Router       /categorias [get]
func (h *CategoriaHandler) Listar(c *gin.Context) {
	categorias, err := h.service.BuscarTodos()
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, categorias)
}

// @Summary      Criar categoria
// @Tags         categorias
// @Security     BearerAuth
// @Accept       json
// @Produce      json
// @Param        input  body      dto.CriarCategoriaInput  true  "Dados da categoria"
// @Success      201    {object}  model.Categoria
// @Failure      400    {object}  map[string]string
// @Router       /categorias [post]
func (h *CategoriaHandler) Criar(c *gin.Context) {
	var input dto.CriarCategoriaInput
	if err := c.ShouldBindJSON(&input); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}

	categoria, err := h.service.Criar(input)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	c.JSON(http.StatusCreated, categoria)
}