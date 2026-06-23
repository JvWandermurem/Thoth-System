package com.thoth.app.data.repository

import com.thoth.app.data.remote.api.SaldoApi
import com.thoth.app.data.remote.dto.CriarSaldoRequest
import com.thoth.app.data.remote.dto.SaldoTotalResponse
import com.thoth.app.domain.repository.ISaldoRepository
import javax.inject.Inject

class SaldoRepositoryImpl @Inject constructor(
    private val api: SaldoApi
) : ISaldoRepository {

    override suspend fun criar(request: CriarSaldoRequest): Result<Unit> =
        runCatching { api.criar(request) }

    override suspend fun buscarAtual(referencia: String): Result<SaldoTotalResponse> =
        runCatching { api.buscarAtual(referencia) }
}
