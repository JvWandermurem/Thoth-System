package handler

import (
	"net/http"

	"github.com/gin-gonic/gin"
	"github.com/JvWandermurem/thoth-api/internal/service"
)

type ResumoHandler struct {
	resumoService  *service.ResumoService
	usuarioService *service.UsuarioService
}

func NewResumoHandler(resumo *service.ResumoService, usuario *service.UsuarioService) *ResumoHandler {
	return &ResumoHandler{resumoService: resumo, usuarioService: usuario}
}

// @Summary      Enviar resumo semanal manualmente via Telegram
// @Tags         resumo
// @Security     BearerAuth
// @Produce      json
// @Success      200  {object}  map[string]string
// @Failure      400  {object}  map[string]string
// @Failure      500  {object}  map[string]string
// @Router       /resumo/enviar [post]
func (h *ResumoHandler) Enviar(c *gin.Context) {
	usuarioID := c.MustGet("usuario_id").(uint)

	usuario, err := h.usuarioService.BuscarPerfil(usuarioID)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	if usuario.TelegramChatID == "" {
		c.JSON(http.StatusBadRequest, gin.H{"error": "telegram_chat_id não configurado no perfil"})
		return
	}

	if err := h.resumoService.EnviarResumoManual(usuarioID, usuario.TelegramChatID); err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}

	c.JSON(http.StatusOK, gin.H{"message": "resumo enviado com sucesso"})
}
