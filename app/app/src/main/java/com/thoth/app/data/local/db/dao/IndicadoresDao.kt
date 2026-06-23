package com.thoth.app.data.local.db.dao

import androidx.room.*
import com.thoth.app.data.local.db.entity.IndicadoresEntity

@Dao
interface IndicadoresDao {
    @Query("SELECT * FROM indicadores_cache WHERE id = 1")
    suspend fun get(): IndicadoresEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: IndicadoresEntity)
}
