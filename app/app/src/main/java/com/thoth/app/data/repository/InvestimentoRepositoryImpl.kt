package com.thoth.app.data.repository

import com.thoth.app.data.remote.api.InvestimentoApi
import com.thoth.app.data.remote.dto.AtualizarCdiRequest
import com.thoth.app.data.remote.dto.CriarInvestimentoRequest
import com.thoth.app.data.remote.dto.InvestimentoDto
import com.thoth.app.domain.repository.IInvestimentoRepository
import javax.inject.Inject

class InvestimentoRepositoryImpl @Inject constructor(
    private val api: InvestimentoApi
) : IInvestimentoRepository {

    override suspend fun criar(request: CriarInvestimentoRequest): Result<InvestimentoDto> =
        runCatching { api.criar(request) }

    override suspend fun listar(): Result<List<InvestimentoDto>> =
        runCatching { api.listar() }

    override suspend fun atualizarCdi(id: Int, request: AtualizarCdiRequest): Result<InvestimentoDto> =
        runCatching { api.atualizarCdi(id, request) }

    override suspend fun deletar(id: Int): Result<Unit> =
        runCatching { api.deletar(id) }
}
