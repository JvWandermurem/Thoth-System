package com.thoth.app.domain.model

data class SaldoAtual(
    val bancoId: Int,
    val bancoNome: String,
    val saldo: Double
)

data class SaldoTotal(
    val saldos: List<SaldoAtual>,
    val total: Double
)
