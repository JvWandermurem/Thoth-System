package handler

import (
	"net/http"

	"github.com/gin-gonic/gin"
	"github.com/JvWandermurem/thoth-api/internal/dto"
	"github.com/JvWandermurem/thoth-api/internal/service"
)

type BancoHandler struct {
	service *service.BancoService
}

func NewBancoHandler(service *service.BancoService) *BancoHandler {
	return &BancoHandler{service: service}
}

// @Summary      Listar bancos
// @Tags         bancos
// @Produce      json
// @Success      200  {array}   model.Banco
// @Failure      500  {object}  map[string]string
// @Router       /bancos [get]
func (h *BancoHandler) Listar(c *gin.Context) {
	bancos, err := h.service.BuscarTodos()
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, bancos)
}

// @Summary      Criar banco
// @Tags         bancos
// @Security     BearerAuth
// @Accept       json
// @Produce      json
// @Param        input  body      dto.CriarBancoInput  true  "Dados do banco"
// @Success      201    {object}  model.Banco
// @Failure      400    {object}  map[string]string
// @Router       /bancos [post]
func (h *BancoHandler) Criar(c *gin.Context) {
	var input dto.CriarBancoInput
	if err := c.ShouldBindJSON(&input); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}

	banco, err := h.service.Criar(input)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	c.JSON(http.StatusCreated, banco)
}