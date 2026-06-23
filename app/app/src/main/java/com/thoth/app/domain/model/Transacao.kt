package com.thoth.app.domain.model

data class Transacao(
    val id: Int,
    val usuarioId: Int,
    val bancoId: Int,
    val bancoNome: String,
    val categoriaId: Int,
    val categoriaNome: String,
    val valor: Double,
    val tipo: String,
    val isInvestimento: Boolean,
    val data: String,
    val textoOriginal: String,
    val fotoPath: String? = null
)
