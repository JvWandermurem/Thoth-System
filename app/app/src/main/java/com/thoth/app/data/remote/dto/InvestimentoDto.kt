package com.thoth.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class InvestimentoDto(
    val id: Int,
    @SerializedName("usuario_id")     val usuarioId: Int,
    @SerializedName("banco_id")       val bancoId: Int,
    val banco: BancoDto? = null,
    val nome: String,
    @SerializedName("percentual_cdi") val percentualCdi: Double,
    @SerializedName("data_aplicacao") val dataAplicacao: String,
    val ativo: Boolean
)

data class CriarInvestimentoRequest(
    @SerializedName("banco_id")       val bancoId: Int,
    val nome: String,
    @SerializedName("percentual_cdi") val percentualCdi: Double,
    @SerializedName("data_aplicacao") val dataAplicacao: String
)

data class AtualizarCdiRequest(
    @SerializedName("percentual_cdi") val percentualCdi: Double
)
