package com.thoth.app.domain.repository

import com.thoth.app.data.remote.dto.AtualizarCdiRequest
import com.thoth.app.data.remote.dto.CriarInvestimentoRequest
import com.thoth.app.data.remote.dto.InvestimentoDto

interface IInvestimentoRepository {
    suspend fun criar(request: CriarInvestimentoRequest): Result<InvestimentoDto>
    suspend fun listar(): Result<List<InvestimentoDto>>
    suspend fun atualizarCdi(id: Int, request: AtualizarCdiRequest): Result<InvestimentoDto>
    suspend fun deletar(id: Int): Result<Unit>
}
