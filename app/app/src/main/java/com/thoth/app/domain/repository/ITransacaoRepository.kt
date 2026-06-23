package com.thoth.app.domain.repository

import com.thoth.app.data.remote.dto.CriarTransacaoRequest
import com.thoth.app.data.remote.dto.ParseTransacaoResponse
import com.thoth.app.data.remote.dto.TransacaoDto
import com.thoth.app.domain.model.Transacao

interface ITransacaoRepository {
    suspend fun parseTexto(texto: String): Result<ParseTransacaoResponse>
    suspend fun criar(request: CriarTransacaoRequest): Result<TransacaoDto>
    suspend fun listar(inicio: String? = null, fim: String? = null): Result<List<TransacaoDto>>
    suspend fun deletar(id: Int): Result<Unit>
    suspend fun getCached(): List<Transacao>
    suspend fun saveCache(transacao: Transacao)
    suspend fun updateFotoPath(id: Int, path: String)
}
