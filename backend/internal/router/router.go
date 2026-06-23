package router

import (
	"github.com/gin-gonic/gin"
	"github.com/JvWandermurem/thoth-api/internal/handler"
	"github.com/JvWandermurem/thoth-api/internal/middleware"
)

func Setup(
	r *gin.Engine,
	auth *handler.AuthHandler,
	transacao *handler.TransacaoHandler,
	investimento *handler.InvestimentoHandler,
	indicador *handler.IndicadorHandler,
	saldo *handler.SaldoHandler,
	banco *handler.BancoHandler,
	categoria *handler.CategoriaHandler,
	usuario *handler.UsuarioHandler,
	resumo *handler.ResumoHandler,
) {
	// Rotas públicas
	public := r.Group("/api/v1")
	{
		public.POST("/auth/cadastro", auth.Cadastrar)
		public.POST("/auth/login", auth.Login)
		public.GET("/bancos", banco.Listar)
		public.GET("/categorias", categoria.Listar)
		public.GET("/indicadores", indicador.Buscar)
	}

	// Rotas protegidas
	private := r.Group("/api/v1")
	private.Use(middleware.Auth())
	{
		// Transações
		private.POST("/transacoes", transacao.Criar)
		private.GET("/transacoes", transacao.Listar)
		private.DELETE("/transacoes/:id", transacao.Deletar)
		private.POST("/transacoes/parse", transacao.ParseTexto)

		// Investimentos
		private.POST("/investimentos", investimento.Criar)
		private.GET("/investimentos", investimento.Listar)
		private.PUT("/investimentos/:id/cdi", investimento.AtualizarPercentualCDI)
		private.DELETE("/investimentos/:id", investimento.Deletar)

		// Saldos
		private.POST("/saldos", saldo.Criar)
		private.GET("/saldos", saldo.BuscarAtual)

		// Bancos e Categorias (admin)
		private.POST("/bancos", banco.Criar)
		private.POST("/categorias", categoria.Criar)

		// Perfil do usuário
		private.GET("/usuarios/perfil", usuario.BuscarPerfil)
		private.PUT("/usuarios/perfil", usuario.AtualizarPerfil)

		// Resumo manual
		private.POST("/resumo/enviar", resumo.Enviar)
	}
}
