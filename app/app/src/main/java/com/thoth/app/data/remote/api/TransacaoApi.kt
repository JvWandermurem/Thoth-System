package com.thoth.app.data.remote.api

import com.thoth.app.data.remote.dto.CriarTransacaoRequest
import com.thoth.app.data.remote.dto.ParseTransacaoRequest
import com.thoth.app.data.remote.dto.ParseTransacaoResponse
import com.thoth.app.data.remote.dto.TransacaoDto
import retrofit2.http.*

interface TransacaoApi {
    @POST("transacoes/parse")
    suspend fun parseTexto(@Body request: ParseTransacaoRequest): ParseTransacaoResponse

    @POST("transacoes")
    suspend fun criar(@Body request: CriarTransacaoRequest): TransacaoDto

    @GET("transacoes")
    suspend fun listar(
        @Query("inicio") inicio: String? = null,
        @Query("fim") fim: String? = null
    ): List<TransacaoDto>

    @DELETE("transacoes/{id}")
    suspend fun deletar(@Path("id") id: Int)
}
