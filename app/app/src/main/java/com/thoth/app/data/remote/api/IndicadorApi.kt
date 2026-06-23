package com.thoth.app.data.remote.api

import com.thoth.app.data.remote.dto.IndicadorDto
import retrofit2.http.GET

interface IndicadorApi {
    @GET("indicadores")
    suspend fun buscar(): IndicadorDto
}
