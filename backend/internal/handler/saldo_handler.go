package handler

import (
	"net/http"
	"time"

	"github.com/gin-gonic/gin"
	"github.com/JvWandermurem/thoth-api/internal/dto"
	"github.com/JvWandermurem/thoth-api/internal/service"
)

type SaldoHandler struct {
	service *service.SaldoService
}

func NewSaldoHandler(service *service.SaldoService) *SaldoHandler {
	return &SaldoHandler{service: service}
}

// @Summary      Configurar saldo inicial
// @Tags         saldos
// @Security     BearerAuth
// @Accept       json
// @Produce      json
// @Param        input  body      dto.CriarSaldoInput  true  "Saldo inicial por banco"
// @Success      201    {object}  model.SaldoInicial
// @Failure      400    {object}  map[string]string
// @Router       /saldos [post]
func (h *SaldoHandler) Criar(c *gin.Context) {
	usuarioID := c.MustGet("usuario_id").(uint)

	var input dto.CriarSaldoInput
	if err := c.ShouldBindJSON(&input); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}

	saldo, err := h.service.Criar(usuarioID, input)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	c.JSON(http.StatusCreated, saldo)
}

// @Summary      Buscar saldo atual
// @Tags         saldos
// @Security     BearerAuth
// @Produce      json
// @Param        referencia  query     string  false  "Mês de referência (YYYY-MM-DD)"
// @Success      200         {object}  dto.SaldoTotalResponse
// @Failure      500         {object}  map[string]string
// @Router       /saldos [get]
func (h *SaldoHandler) BuscarAtual(c *gin.Context) {
	usuarioID := c.MustGet("usuario_id").(uint)

	referenciaStr := c.Query("referencia")
	referencia := time.Now()

	if referenciaStr != "" {
		var err error
		referencia, err = time.Parse("2006-01-02", referenciaStr)
		if err != nil {
			c.JSON(http.StatusBadRequest, gin.H{"error": "formato de data inválido, use YYYY-MM-DD"})
			return
		}
	}

	saldo, err := h.service.BuscarSaldoAtual(usuarioID, referencia)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	c.JSON(http.StatusOK, saldo)
}