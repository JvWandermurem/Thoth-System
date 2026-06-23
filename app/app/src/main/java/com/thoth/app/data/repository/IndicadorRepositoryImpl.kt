package com.thoth.app.data.repository

import com.thoth.app.data.local.db.dao.IndicadoresDao
import com.thoth.app.data.local.db.entity.IndicadoresEntity
import com.thoth.app.data.remote.api.IndicadorApi
import com.thoth.app.domain.model.Indicador
import com.thoth.app.domain.repository.IIndicadorRepository
import javax.inject.Inject

private const val CACHE_TTL_MS = 6 * 60 * 60 * 1000L // 6 horas

class IndicadorRepositoryImpl @Inject constructor(
    private val api: IndicadorApi,
    private val dao: IndicadoresDao
) : IIndicadorRepository {

    override suspend fun buscar(): Result<Indicador> = runCatching {
        val cached = dao.get()
        if (cached != null && System.currentTimeMillis() - cached.cachedAt < CACHE_TTL_MS) {
            return@runCatching Indicador(cached.selic, cached.cdi, cached.dolar, cached.euro)
        }
        val dto = api.buscar()
        dao.insert(IndicadoresEntity(
            selic     = dto.selic,
            cdi       = dto.cdi,
            dolar     = dto.dolar,
            euro      = dto.euro,
            cachedAt  = System.currentTimeMillis()
        ))
        Indicador(dto.selic, dto.cdi, dto.dolar, dto.euro)
    }
}
