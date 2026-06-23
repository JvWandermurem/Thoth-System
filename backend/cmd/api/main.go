package main

import (
	"fmt"
	"log"
	"os"

	"github.com/gin-gonic/gin"
	"github.com/joho/godotenv"
	"gorm.io/driver/postgres"
	"gorm.io/gorm"

	"github.com/JvWandermurem/thoth-api/internal/client"
	"github.com/JvWandermurem/thoth-api/internal/handler"
	"github.com/JvWandermurem/thoth-api/internal/repository"
	"github.com/JvWandermurem/thoth-api/internal/router"
	"github.com/JvWandermurem/thoth-api/internal/service"

	_ "github.com/JvWandermurem/thoth-api/docs" // gerado pelo swag
	ginSwagger "github.com/swaggo/gin-swagger"
	swaggerFiles "github.com/swaggo/files"
)

// @title           Thoth API
// @version         1.0
// @description     API de organização financeira pessoal
// @host            localhost:8080
// @BasePath        /api/v1
// @securityDefinitions.apikey BearerAuth
// @in header
// @name Authorization
func main() {
	if err := godotenv.Load(); err != nil {
		log.Fatal("Erro ao carregar .env")
	}

	dsn := fmt.Sprintf(
		"host=%s port=%s user=%s password=%s dbname=%s sslmode=disable",
		os.Getenv("DB_HOST"),
		os.Getenv("DB_PORT"),
		os.Getenv("DB_USER"),
		os.Getenv("DB_PASSWORD"),
		os.Getenv("DB_NAME"),
	)

	db, err := gorm.Open(postgres.Open(dsn), &gorm.Config{})
	if err != nil {
		log.Fatal("Erro ao conectar ao banco: ", err)
	}
	log.Println("Banco de dados conectado")

	// Clients externos
	geminiClient := client.NewGeminiClient()
	telegramClient := client.NewTelegramClient()
	bcbClient := client.NewBCBClient()
	awesomeClient := client.NewAwesomeAPIClient()

	// Repositórios
	usuarioRepo := repository.NewUsuarioRepository(db)
	transacaoRepo := repository.NewTransacaoRepository(db)
	investimentoRepo := repository.NewInvestimentoRepository(db)
	bancoRepo := repository.NewBancoRepository(db)
	categoriaRepo := repository.NewCategoriaRepository(db)
	saldoRepo := repository.NewSaldoRepository(db)

	// Services
	authService := service.NewAuthService(usuarioRepo)
	usuarioService := service.NewUsuarioService(usuarioRepo)
	transacaoService := service.NewTransacaoService(transacaoRepo, bancoRepo, categoriaRepo, geminiClient)
	investimentoService := service.NewInvestimentoService(investimentoRepo)
	indicadorService := service.NewIndicadorService(bcbClient, awesomeClient)
	resumoService := service.NewResumoService(transacaoRepo, usuarioRepo, telegramClient)
	saldoService := service.NewSaldoService(saldoRepo, transacaoRepo)
	bancoService := service.NewBancoService(bancoRepo)
	categoriaService := service.NewCategoriaService(categoriaRepo)

	// Handlers
	authHandler := handler.NewAuthHandler(authService)
	usuarioHandler := handler.NewUsuarioHandler(usuarioService)
	transacaoHandler := handler.NewTransacaoHandler(transacaoService)
	investimentoHandler := handler.NewInvestimentoHandler(investimentoService)
	indicadorHandler := handler.NewIndicadorHandler(indicadorService)
	saldoHandler := handler.NewSaldoHandler(saldoService)
	bancoHandler := handler.NewBancoHandler(bancoService)
	categoriaHandler := handler.NewCategoriaHandler(categoriaService)
	resumoHandler := handler.NewResumoHandler(resumoService, usuarioService)

	// Inicia o cron do resumo semanal
	resumoService.IniciarCron()

	r := gin.Default()
	r.GET("/swagger/*any", ginSwagger.WrapHandler(swaggerFiles.Handler))
	router.Setup(r,
		authHandler,
		transacaoHandler,
		investimentoHandler,
		indicadorHandler,
		saldoHandler,
		bancoHandler,
		categoriaHandler,
		usuarioHandler,
		resumoHandler,
	)

	port := os.Getenv("PORT")
	log.Printf("Servidor rodando na porta %s", port)
	if err := r.Run(":" + port); err != nil {
		log.Fatal("Erro ao subir servidor: ", err)
	}
}
