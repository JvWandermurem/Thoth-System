package com.thoth.app.data.repository

import com.thoth.app.data.local.db.dao.TransacaoDao
import com.thoth.app.data.local.db.entity.TransacaoEntity
import com.thoth.app.data.remote.api.TransacaoApi
import com.thoth.app.data.remote.dto.CriarTransacaoRequest
import com.thoth.app.data.remote.dto.ParseTransacaoRequest
import com.thoth.app.data.remote.dto.ParseTransacaoResponse
import com.thoth.app.data.remote.dto.TransacaoDto
import com.thoth.app.domain.model.Transacao
import com.thoth.app.domain.repository.ITransacaoRepository
import javax.inject.Inject

class TransacaoRepositoryImpl @Inject constructor(
    private val api: TransacaoApi,
    private val dao: TransacaoDao
) : ITransacaoRepository {

    override suspend fun parseTexto(texto: String): Result<ParseTransacaoResponse> =
        runCatching { api.parseTexto(ParseTransacaoRequest(texto)) }

    override suspend fun criar(request: CriarTransacaoRequest): Result<TransacaoDto> =
        runCatching { api.criar(request) }

    override suspend fun listar(inicio: String?, fim: String?): Result<List<TransacaoDto>> =
        runCatching {
            val list = api.listar(inicio, fim)
            dao.insertAll(list.map { it.toEntity() })
            list
        }

    override suspend fun deletar(id: Int): Result<Unit> = runCatching {
        api.deletar(id)
        dao.deleteById(id)
    }

    override suspend fun getCached(): List<Transacao> =
        dao.getAll().map { it.toDomain() }

    override suspend fun saveCache(transacao: Transacao) =
        dao.insert(transacao.toEntity())

    override suspend fun updateFotoPath(id: Int, path: String) =
        dao.updateFotoPath(id, path)

    private fun TransacaoDto.toEntity() = TransacaoEntity(
        id             = id,
        usuarioId      = usuarioId,
        bancoId        = bancoId,
        bancoNome      = banco?.nome ?: "",
        categoriaId    = categoriaId,
        categoriaNome  = categoria?.nome ?: "",
        valor          = valor,
        tipo           = tipo,
        isInvestimento = isInvestimento,
        data           = data,
        textoOriginal  = textoOriginal
    )

    private fun TransacaoEntity.toDomain() = Transacao(
        id             = id,
        usuarioId      = usuarioId,
        bancoId        = bancoId,
        bancoNome      = bancoNome,
        categoriaId    = categoriaId,
        categoriaNome  = categoriaNome,
        valor          = valor,
        tipo           = tipo,
        isInvestimento = isInvestimento,
        data           = data,
        textoOriginal  = textoOriginal,
        fotoPath       = fotoPath
    )

    private fun Transacao.toEntity() = TransacaoEntity(
        id             = id,
        usuarioId      = usuarioId,
        bancoId        = bancoId,
        bancoNome      = bancoNome,
        categoriaId    = categoriaId,
        categoriaNome  = categoriaNome,
        valor          = valor,
        tipo           = tipo,
        isInvestimento = isInvestimento,
        data           = data,
        textoOriginal  = textoOriginal,
        fotoPath       = fotoPath
    )
}
