package com.thoth.app.data.local.db.dao

import androidx.room.*
import com.thoth.app.data.local.db.entity.CategoriaEntity

@Dao
interface CategoriaDao {
    @Query("SELECT * FROM categorias_cache")
    suspend fun getAll(): List<CategoriaEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(categorias: List<CategoriaEntity>)
}
