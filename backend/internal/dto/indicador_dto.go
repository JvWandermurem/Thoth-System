package dto

type IndicadoresBCB struct {
	Selic float64 `json:"selic"`
	CDI   float64 `json:"cdi"`
}

type Cotacoes struct {
	Dolar float64 `json:"dolar"`
	Euro  float64 `json:"euro"`
}

type IndicadoresResponse struct {
	Selic float64 `json:"selic"`
	CDI   float64 `json:"cdi"`
	Dolar float64 `json:"dolar"`
	Euro  float64 `json:"euro"`
}