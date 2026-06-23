package com.thoth.app.data.remote.api

import com.thoth.app.data.remote.dto.CriarSaldoRequest
import com.thoth.app.data.remote.dto.SaldoTotalResponse
import retrofit2.http.*

interface SaldoApi {
    @POST("saldos")
    suspend fun criar(@Body request: CriarSaldoRequest)

    @GET("saldos")
    suspend fun buscarAtual(@Query("referencia") referencia: String): SaldoTotalResponse
}
