package com.thoth.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class TransacaoDto(
    val id: Int = 0,
    @SerializedName("usuario_id")    val usuarioId: Int = 0,
    @SerializedName("banco_id")      val bancoId: Int = 0,
    val banco: BancoDto? = null,
    @SerializedName("categoria_id")  val categoriaId: Int = 0,
    val categoria: CategoriaDto? = null,
    @SerializedName("investimento_id") val investimentoId: Int? = null,
    @SerializedName("transferencia_par_id") val transferenciaParId: Int? = null,
    val valor: Double = 0.0,
    val tipo: String = "SAIDA",
    @SerializedName("is_investimento") val isInvestimento: Boolean = false,
    val data: String = "",
    @SerializedName("texto_original") val textoOriginal: String = ""
)

data class CategoriaDto(
    val id: Int,
    val nome: String,
    val codigo: String
)

data class ParseTransacaoRequest(val texto: String)

data class ParseTransacaoResponse(
    val transacoes: List<TransacaoDto>,
    val confirmado: Boolean
)

data class CriarTransacaoRequest(
    @SerializedName("banco_id")       val bancoId: Int,
    @SerializedName("categoria_id")   val categoriaId: Int,
    @SerializedName("investimento_id") val investimentoId: Int? = null,
    val valor: Double,
    val tipo: String,
    @SerializedName("is_investimento") val isInvestimento: Boolean,
    val data: String,
    @SerializedName("texto_original") val textoOriginal: String
)
