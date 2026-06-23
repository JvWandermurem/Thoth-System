package handler

import (
	"fmt"
	"net/http"

	"github.com/gin-gonic/gin"
	"github.com/JvWandermurem/thoth-api/internal/dto"
	"github.com/JvWandermurem/thoth-api/internal/service"
)

type InvestimentoHandler struct {
	service *service.InvestimentoService
}

func NewInvestimentoHandler(service *service.InvestimentoService) *InvestimentoHandler {
	return &InvestimentoHandler{service: service}
}

// @Summary      Criar investimento
// @Tags         investimentos
// @Security     BearerAuth
// @Accept       json
// @Produce      json
// @Param        input  body      dto.CriarInvestimentoInput  true  "Dados do investimento"
// @Success      201    {object}  model.Investimento
// @Failure      400    {object}  map[string]string
// @Router       /investimentos [post]
func (h *InvestimentoHandler) Criar(c *gin.Context) {
	usuarioID := c.MustGet("usuario_id").(uint)

	var input dto.CriarInvestimentoInput
	if err := c.ShouldBindJSON(&input); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}

	investimento, err := h.service.Criar(usuarioID, input)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	c.JSON(http.StatusCreated, investimento)
}

// @Summary      Listar investimentos
// @Tags         investimentos
// @Security     BearerAuth
// @Produce      json
// @Success      200  {array}   model.Investimento
// @Failure      500  {object}  map[string]string
// @Router       /investimentos [get]
func (h *InvestimentoHandler) Listar(c *gin.Context) {
	usuarioID := c.MustGet("usuario_id").(uint)

	investimentos, err := h.service.BuscarPorUsuario(usuarioID)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	c.JSON(http.StatusOK, investimentos)
}

// @Summary      Desativar investimento (soft delete)
// @Tags         investimentos
// @Security     BearerAuth
// @Param        id   path      int  true  "ID do investimento"
// @Success      200  {object}  map[string]string
// @Failure      400  {object}  map[string]string
// @Failure      500  {object}  map[string]string
// @Router       /investimentos/{id} [delete]
func (h *InvestimentoHandler) Deletar(c *gin.Context) {
	var id uint
	if _, err := fmt.Sscanf(c.Param("id"), "%d", &id); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": "id inválido"})
		return
	}

	if err := h.service.Desativar(id); err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	c.JSON(http.StatusOK, gin.H{"message": "investimento desativado"})
}

// @Summary      Atualizar % CDI do investimento
// @Tags         investimentos
// @Security     BearerAuth
// @Accept       json
// @Produce      json
// @Param        id     path      int                           true  "ID do investimento"
// @Param        input  body      dto.AtualizarInvestimentoInput true  "Novo percentual CDI"
// @Success      200    {object}  model.Investimento
// @Failure      400    {object}  map[string]string
// @Router       /investimentos/{id}/cdi [put]
func (h *InvestimentoHandler) AtualizarPercentualCDI(c *gin.Context) {
	var id uint
	fmt.Sscanf(c.Param("id"), "%d", &id)

	var input dto.AtualizarInvestimentoInput
	if err := c.ShouldBindJSON(&input); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}

	investimento, err := h.service.AtualizarPercentualCDI(id, input)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	c.JSON(http.StatusOK, investimento)
}