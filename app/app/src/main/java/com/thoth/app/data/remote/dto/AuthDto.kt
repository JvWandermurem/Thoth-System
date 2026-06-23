package com.thoth.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val email: String,
    val senha: String
)

data class CadastroRequest(
    val nome: String,
    val email: String,
    val senha: String,
    @SerializedName("telegram_chat_id") val telegramChatId: String = ""
)

data class AuthResponse(
    val token: String,
    val usuario: UsuarioDto
)
