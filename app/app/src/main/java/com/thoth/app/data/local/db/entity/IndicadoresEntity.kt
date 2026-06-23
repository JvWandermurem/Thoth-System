package com.thoth.app.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "indicadores_cache")
data class IndicadoresEntity(
    @PrimaryKey val id: Int = 1,
    val selic: Double,
    val cdi: Double,
    val dolar: Double,
    val euro: Double,
    val cachedAt: Long
)
