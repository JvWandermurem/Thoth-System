package com.thoth.app.domain.repository

import com.thoth.app.data.remote.dto.CriarSaldoRequest
import com.thoth.app.data.remote.dto.SaldoTotalResponse

interface ISaldoRepository {
    suspend fun criar(request: CriarSaldoRequest): Result<Unit>
    suspend fun buscarAtual(referencia: String): Result<SaldoTotalResponse>
}
