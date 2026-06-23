package handler

import (
	"net/http"
	"time"
	"fmt"

	"github.com/gin-gonic/gin"
	"github.com/JvWandermurem/thoth-api/internal/dto"
	"github.com/JvWandermurem/thoth-api/internal/service"
)

type TransacaoHandler struct {
	service *service.TransacaoService
}

func NewTransacaoHandler(service *service.TransacaoService) *TransacaoHandler {
	return &TransacaoHandler{service: service}
}

// @Summary      Criar transação
// @Tags         transacoes
// @Security     BearerAuth
// @Accept       json
// @Produce      json
// @Param        input  body      dto.CriarTransacaoInput  true  "Dados da transação"
// @Success      201    {object}  model.Transacao
// @Failure      400    {object}  map[string]string
// @Router       /transacoes [post]
func (h *TransacaoHandler) Criar(c *gin.Context) {
	usuarioID := c.MustGet("usuario_id").(uint)

	var input dto.CriarTransacaoInput
	if err := c.ShouldBindJSON(&input); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}

	transacao, err := h.service.Criar(usuarioID, input)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	c.JSON(http.StatusCreated, transacao)
}

// @Summary      Listar transações
// @Tags         transacoes
// @Security     BearerAuth
// @Produce      json
// @Param        inicio  query     string  false  "Data início (YYYY-MM-DD)"
// @Param        fim     query     string  false  "Data fim (YYYY-MM-DD)"
// @Success      200     {array}   model.Transacao
// @Failure      500     {object}  map[string]string
// @Router       /transacoes [get]
func (h *TransacaoHandler) Listar(c *gin.Context) {
	usuarioID := c.MustGet("usuario_id").(uint)

	inicioStr := c.Query("inicio")
	fimStr := c.Query("fim")

	if inicioStr != "" && fimStr != "" {
		inicio, err := time.Parse("2006-01-02", inicioStr)
		if err != nil {
			c.JSON(http.StatusBadRequest, gin.H{"error": "formato de data inválido, use YYYY-MM-DD"})
			return
		}
		fim, err := time.Parse("2006-01-02", fimStr)
		if err != nil {
			c.JSON(http.StatusBadRequest, gin.H{"error": "formato de data inválido, use YYYY-MM-DD"})
			return
		}
		// inclui o dia inteiro até 23:59:59
		fim = fim.Add(23*time.Hour + 59*time.Minute + 59*time.Second)

		transacoes, err := h.service.BuscarPorPeriodo(usuarioID, inicio, fim)
		if err != nil {
			c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
			return
		}
		c.JSON(http.StatusOK, transacoes)
		return
	}

	transacoes, err := h.service.BuscarPorUsuario(usuarioID)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, transacoes)
}

// @Summary      Deletar transação
// @Tags         transacoes
// @Security     BearerAuth
// @Param        id   path      int  true  "ID da transação"
// @Success      200  {object}  map[string]string
// @Failure      500  {object}  map[string]string
// @Router       /transacoes/{id} [delete]
func (h *TransacaoHandler) Deletar(c *gin.Context) {
	id := c.Param("id")
	var idUint uint
	if _, err := fmt.Sscanf(id, "%d", &idUint); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": "id inválido"})
		return
	}

	if err := h.service.Deletar(idUint); err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	c.JSON(http.StatusOK, gin.H{"message": "transação deletada"})
}

// @Summary      Parsear texto via IA (retorna array de transações)
// @Tags         transacoes
// @Security     BearerAuth
// @Accept       json
// @Produce      json
// @Param        input  body      dto.ParseTransacaoInput    true  "Texto do usuário"
// @Success      200    {object}  dto.ParseTransacaoResponse
// @Failure      400    {object}  map[string]string
// @Failure      500    {object}  map[string]string
// @Router       /transacoes/parse [post]
func (h *TransacaoHandler) ParseTexto(c *gin.Context) {
	var input dto.ParseTransacaoInput
	if err := c.ShouldBindJSON(&input); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}

	response, err := h.service.ParseTexto(input.Texto)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	c.JSON(http.StatusOK, response)
}