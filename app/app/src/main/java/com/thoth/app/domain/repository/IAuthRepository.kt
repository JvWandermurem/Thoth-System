package com.thoth.app.domain.repository

import com.thoth.app.data.remote.dto.AuthResponse
import com.thoth.app.data.remote.dto.CadastroRequest
import com.thoth.app.data.remote.dto.LoginRequest

interface IAuthRepository {
    suspend fun login(request: LoginRequest): Result<AuthResponse>
    suspend fun cadastro(request: CadastroRequest): Result<AuthResponse>
}
