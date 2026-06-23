package com.thoth.app.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categorias_cache")
data class CategoriaEntity(
    @PrimaryKey val id: Int,
    val nome: String,
    val codigo: String
)
