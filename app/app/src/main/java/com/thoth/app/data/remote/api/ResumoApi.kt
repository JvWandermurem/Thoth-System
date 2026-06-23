package com.thoth.app.data.remote.api

import retrofit2.http.POST

interface ResumoApi {
    @POST("resumo/enviar")
    suspend fun enviar()
}
