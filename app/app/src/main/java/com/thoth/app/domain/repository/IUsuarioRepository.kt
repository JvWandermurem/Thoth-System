package com.thoth.app.domain.repository

import com.thoth.app.data.remote.dto.AtualizarPerfilRequest
import com.thoth.app.data.remote.dto.BancoDto
import com.thoth.app.data.remote.dto.UsuarioDto

interface IUsuarioRepository {
    suspend fun getPerfil(): Result<UsuarioDto>
    suspend fun atualizarPerfil(request: AtualizarPerfilRequest): Result<UsuarioDto>
    suspend fun enviarResumo(): Result<Unit>
    suspend fun getBancos(): Result<List<BancoDto>>
}
