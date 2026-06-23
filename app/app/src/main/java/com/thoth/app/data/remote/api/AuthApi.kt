package com.thoth.app.data.remote.api

import com.thoth.app.data.remote.dto.AuthResponse
import com.thoth.app.data.remote.dto.CadastroRequest
import com.thoth.app.data.remote.dto.LoginRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("auth/cadastro")
    suspend fun cadastro(@Body request: CadastroRequest): AuthResponse
}
