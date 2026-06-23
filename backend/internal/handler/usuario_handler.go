package handler

import (
	"net/http"

	"github.com/gin-gonic/gin"
	"github.com/JvWandermurem/thoth-api/internal/dto"
	"github.com/JvWandermurem/thoth-api/internal/service"
)

type UsuarioHandler struct {
	service *service.UsuarioService
}

func NewUsuarioHandler(s *service.UsuarioService) *UsuarioHandler {
	return &UsuarioHandler{service: s}
}

// @Summary      Buscar perfil do usuário logado
// @Tags         usuarios
// @Security     BearerAuth
// @Produce      json
// @Success      200  {object}  model.Usuario
// @Failure      500  {object}  map[string]string
// @Router       /usuarios/perfil [get]
func (h *UsuarioHandler) BuscarPerfil(c *gin.Context) {
	usuarioID := c.MustGet("usuario_id").(uint)

	usuario, err := h.service.BuscarPerfil(usuarioID)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	c.JSON(http.StatusOK, usuario)
}

// @Summary      Atualizar perfil do usuário logado
// @Tags         usuarios
// @Security     BearerAuth
// @Accept       json
// @Produce      json
// @Param        input  body      dto.AtualizarPerfilInput  true  "Campos a atualizar (apenas os preenchidos são modificados)"
// @Success      200    {object}  model.Usuario
// @Failure      400    {object}  map[string]string
// @Failure      500    {object}  map[string]string
// @Router       /usuarios/perfil [put]
func (h *UsuarioHandler) AtualizarPerfil(c *gin.Context) {
	usuarioID := c.MustGet("usuario_id").(uint)

	var input dto.AtualizarPerfilInput
	if err := c.ShouldBindJSON(&input); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}

	usuario, err := h.service.AtualizarPerfil(usuarioID, input)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	c.JSON(http.StatusOK, usuario)
}
