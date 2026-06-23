package com.thoth.app.data.repository

import com.thoth.app.data.local.datastore.SessionDataStore
import com.thoth.app.data.remote.api.AuthApi
import com.thoth.app.data.remote.dto.AuthResponse
import com.thoth.app.data.remote.dto.CadastroRequest
import com.thoth.app.data.remote.dto.LoginRequest
import com.thoth.app.domain.repository.IAuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApi,
    private val session: SessionDataStore
) : IAuthRepository {

    override suspend fun login(request: LoginRequest): Result<AuthResponse> = runCatching {
        val response = api.login(request)
        session.saveSession(
            token = response.token,
            id    = response.usuario.id,
            nome  = response.usuario.nome,
            email = response.usuario.email
        )
        response
    }

    override suspend fun cadastro(request: CadastroRequest): Result<AuthResponse> = runCatching {
        val response = api.cadastro(request)
        session.saveSession(
            token = response.token,
            id    = response.usuario.id,
            nome  = response.usuario.nome,
            email = response.usuario.email
        )
        response
    }
}
