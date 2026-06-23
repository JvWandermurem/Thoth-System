package com.thoth.app.data.remote.api

import com.thoth.app.data.remote.dto.AtualizarCdiRequest
import com.thoth.app.data.remote.dto.CriarInvestimentoRequest
import com.thoth.app.data.remote.dto.InvestimentoDto
import retrofit2.http.*

interface InvestimentoApi {
    @POST("investimentos")
    suspend fun criar(@Body request: CriarInvestimentoRequest): InvestimentoDto

    @GET("investimentos")
    suspend fun listar(): List<InvestimentoDto>

    @PUT("investimentos/{id}/cdi")
    suspend fun atualizarCdi(
        @Path("id") id: Int,
        @Body request: AtualizarCdiRequest
    ): InvestimentoDto

    @DELETE("investimentos/{id}")
    suspend fun deletar(@Path("id") id: Int)
}
