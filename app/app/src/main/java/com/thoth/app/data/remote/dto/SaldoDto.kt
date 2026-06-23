package com.thoth.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class SaldoAtualDto(
    @SerializedName("banco_id")   val bancoId: Int,
    @SerializedName("banco_nome") val bancoNome: String,
    val saldo: Double
)

data class SaldoTotalResponse(
    val saldos: List<SaldoAtualDto>,
    val total: Double
)

data class CriarSaldoRequest(
    @SerializedName("banco_id")  val bancoId: Int,
    val valor: Double,
    val referencia: String
)
