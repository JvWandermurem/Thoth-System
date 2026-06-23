package com.thoth.app.data.repository

import com.thoth.app.data.local.db.dao.BancoDao
import com.thoth.app.data.local.db.entity.BancoEntity
import com.thoth.app.data.remote.api.ResumoApi
import com.thoth.app.data.remote.api.UsuarioApi
import com.thoth.app.data.remote.dto.AtualizarPerfilRequest
import com.thoth.app.data.remote.dto.BancoDto
import com.thoth.app.data.remote.dto.UsuarioDto
import com.thoth.app.domain.repository.IUsuarioRepository
import javax.inject.Inject

class UsuarioRepositoryImpl @Inject constructor(
    private val api: UsuarioApi,
    private val resumoApi: ResumoApi,
    private val bancoDao: BancoDao
) : IUsuarioRepository {

    override suspend fun getPerfil(): Result<UsuarioDto> =
        runCatching { api.getPerfil() }

    override suspend fun atualizarPerfil(request: AtualizarPerfilRequest): Result<UsuarioDto> =
        runCatching { api.atualizarPerfil(request) }

    override suspend fun enviarResumo(): Result<Unit> =
        runCatching { resumoApi.enviar() }

    override suspend fun getBancos(): Result<List<BancoDto>> = runCatching {
        val bancos = api.getBancos()
        bancoDao.insertAll(bancos.map { BancoEntity(it.id, it.nome, it.codigo) })
        bancos
    }
}
