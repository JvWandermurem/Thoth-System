package model

import "time"

type Banco struct {
	ID     uint   `gorm:"primaryKey;autoIncrement" json:"id"`
	Nome   string `gorm:"not null" json:"nome"`
	Codigo string `gorm:"uniqueIndex;not null" json:"codigo"`
}

type Categoria struct {
	ID     uint   `gorm:"primaryKey;autoIncrement" json:"id"`
	Nome   string `gorm:"not null" json:"nome"`
	Codigo string `gorm:"uniqueIndex;not null" json:"codigo"`
}

type Usuario struct {
	ID             uint      `gorm:"primaryKey;autoIncrement" json:"id"`
	Nome           string    `gorm:"not null" json:"nome"`
	Email          string    `gorm:"uniqueIndex;not null" json:"email"`
	SenhaHash      string    `gorm:"not null" json:"-"`
	TelegramChatID string    `json:"telegram_chat_id"`
	DiaResumo      int       `gorm:"default:0" json:"dia_resumo"`
	HoraResumo     string    `gorm:"default:'20:00'" json:"hora_resumo"`
	Ativo          bool      `gorm:"default:true" json:"ativo"`
	CriadoEm      time.Time `json:"criado_em"`
}

type Investimento struct {
	ID            uint      `gorm:"primaryKey;autoIncrement" json:"id"`
	UsuarioID     uint      `gorm:"not null;index" json:"usuario_id"`
	Usuario       Usuario   `gorm:"foreignKey:UsuarioID" json:"-"`
	BancoID       uint      `gorm:"not null" json:"banco_id"`
	Banco         Banco     `gorm:"foreignKey:BancoID" json:"banco,omitempty"`
	Nome          string    `gorm:"not null" json:"nome"`
	PercentualCDI float64   `gorm:"default:100" json:"percentual_cdi"`
	DataAplicacao time.Time `json:"data_aplicacao"`
	Ativo         bool      `gorm:"default:true" json:"ativo"`
	CriadoEm     time.Time `json:"criado_em"`
}

type Transacao struct {
	ID                  uint          `gorm:"primaryKey;autoIncrement" json:"id"`
	UsuarioID           uint          `gorm:"not null;index" json:"usuario_id"`
	Usuario             Usuario       `gorm:"foreignKey:UsuarioID" json:"-"`
	BancoID             uint          `gorm:"not null" json:"banco_id"`
	Banco               Banco         `gorm:"foreignKey:BancoID" json:"banco,omitempty"`
	CategoriaID         uint          `gorm:"not null" json:"categoria_id"`
	Categoria           Categoria     `gorm:"foreignKey:CategoriaID" json:"categoria,omitempty"`
	InvestimentoID      *uint         `json:"investimento_id"`
	Investimento        *Investimento `gorm:"foreignKey:InvestimentoID" json:"investimento,omitempty"`
	TransferenciaParID  *uint         `json:"transferencia_par_id"`
	Valor               float64       `gorm:"not null" json:"valor"`
	Tipo                string        `gorm:"not null" json:"tipo"`
	IsInvestimento      bool          `gorm:"default:false" json:"is_investimento"`
	Data                time.Time     `gorm:"not null" json:"data"`
	TextoOriginal       string        `json:"texto_original"`
	CriadoEm           time.Time     `json:"criado_em"`
}

type SaldoInicial struct {
	ID        uint      `gorm:"primaryKey;autoIncrement" json:"id"`
	UsuarioID uint      `gorm:"not null;index" json:"usuario_id"`
	Usuario   Usuario   `gorm:"foreignKey:UsuarioID" json:"-"`
	BancoID   uint      `gorm:"not null" json:"banco_id"`
	Banco     Banco     `gorm:"foreignKey:BancoID" json:"banco,omitempty"`
	Valor     float64   `gorm:"not null" json:"valor"`
	Referencia time.Time `gorm:"not null" json:"referencia"`
	CriadoEm  time.Time `json:"criado_em"`
}

type TipoEnum string

const (
	TipoEntrada TipoEnum = "ENTRADA"
	TipoSaida   TipoEnum = "SAIDA"
)

func (Categoria) TableName() string { return "categorias" }
func (Banco) TableName() string { return "bancos" }
func (Usuario) TableName() string { return "usuarios" }
func (Transacao) TableName() string { return "transacoes" }
func (Investimento) TableName() string { return "investimentos" }
func (SaldoInicial) TableName() string { return "saldos_iniciais" }