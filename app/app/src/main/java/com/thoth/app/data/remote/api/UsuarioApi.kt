package com.thoth.app.data.remote.api

import com.thoth.app.data.remote.dto.AtualizarPerfilRequest
import com.thoth.app.data.remote.dto.BancoDto
import com.thoth.app.data.remote.dto.UsuarioDto
import retrofit2.http.*

interface UsuarioApi {
    @GET("usuarios/perfil")
    suspend fun getPerfil(): UsuarioDto

    @PUT("usuarios/perfil")
    suspend fun atualizarPerfil(@Body request: AtualizarPerfilRequest): UsuarioDto

    @GET("bancos")
    suspend fun getBancos(): List<BancoDto>
}
