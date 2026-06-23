package com.thoth.app.domain.model

data class Investimento(
    val id: Int,
    val usuarioId: Int,
    val bancoId: Int,
    val bancoNome: String,
    val nome: String,
    val percentualCdi: Double,
    val dataAplicacao: String,
    val ativo: Boolean
)
