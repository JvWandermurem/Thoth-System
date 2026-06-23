package handler

import (
	"net/http"

	"github.com/gin-gonic/gin"
	"github.com/JvWandermurem/thoth-api/internal/service"
)

type IndicadorHandler struct {
	service *service.IndicadorService
}

func NewIndicadorHandler(service *service.IndicadorService) *IndicadorHandler {
	return &IndicadorHandler{service: service}
}

// @Summary      Buscar indicadores de mercado
// @Tags         indicadores
// @Produce      json
// @Success      200  {object}  dto.IndicadoresResponse
// @Failure      500  {object}  map[string]string
// @Router       /indicadores [get]
func (h *IndicadorHandler) Buscar(c *gin.Context) {
	indicadores, err := h.service.Buscar()
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, indicadores)
}