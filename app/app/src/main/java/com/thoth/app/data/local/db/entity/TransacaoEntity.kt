package com.thoth.app.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transacoes_cache")
data class TransacaoEntity(
    @PrimaryKey val id: Int,
    val usuarioId: Int,
    val bancoId: Int,
    val bancoNome: String,
    val categoriaId: Int,
    val categoriaNome: String,
    val valor: Double,
    val tipo: String,
    val isInvestimento: Boolean,
    val data: String,
    val textoOriginal: String,
    val fotoPath: String? = null,
    val cachedAt: Long = System.currentTimeMillis()
)
