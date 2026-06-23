package com.thoth.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class UsuarioDto(
    val id: Int,
    val nome: String,
    val email: String,
    @SerializedName("telegram_chat_id") val telegramChatId: String = "",
    @SerializedName("dia_resumo") val diaResumo: Int = 0,
    @SerializedName("hora_resumo") val horaResumo: String = "20:00",
    val ativo: Boolean = true
)

data class AtualizarPerfilRequest(
    val nome: String = "",
    @SerializedName("telegram_chat_id") val telegramChatId: String = "",
    @SerializedName("dia_resumo") val diaResumo: Int? = null,
    @SerializedName("hora_resumo") val horaResumo: String = ""
)

data class BancoDto(
    val id: Int,
    val nome: String,
    val codigo: String
)
