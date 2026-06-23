package com.thoth.app.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bancos_cache")
data class BancoEntity(
    @PrimaryKey val id: Int,
    val nome: String,
    val codigo: String
)
