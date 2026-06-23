package com.thoth.app.domain.model

data class Usuario(
    val id: Int,
    val nome: String,
    val email: String,
    val telegramChatId: String,
    val diaResumo: Int,
    val horaResumo: String
)
