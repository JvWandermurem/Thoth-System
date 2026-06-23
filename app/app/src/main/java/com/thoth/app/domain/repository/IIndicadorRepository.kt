package com.thoth.app.domain.repository

import com.thoth.app.domain.model.Indicador

interface IIndicadorRepository {
    suspend fun buscar(): Result<Indicador>
}
