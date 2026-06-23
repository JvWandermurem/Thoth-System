package com.thoth.app.data.local.db.dao

import androidx.room.*
import com.thoth.app.data.local.db.entity.BancoEntity

@Dao
interface BancoDao {
    @Query("SELECT * FROM bancos_cache")
    suspend fun getAll(): List<BancoEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(bancos: List<BancoEntity>)
}
