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
		private.POST("/transacoes", transacao.Criar)
		private.GET("/transacoes", transacao.Listar)
		private.DELETE("/transacoes/:id", transacao.Deletar)
		private.POST("/transacoes/parse", transacao.ParseTexto)

		private.POST("/investimentos", investimento.Criar)
		private.GET("/investimentos", investimento.Listar)
		private.PUT("/investimentos/:id/cdi", investimento.AtualizarPercentualCDI)

		private.POST("/saldos", saldo.Criar)
		private.GET("/saldos", saldo.BuscarAtual)

		private.POST("/bancos", banco.Criar)
		private.POST("/categorias", categoria.Criar)

		
	}
}