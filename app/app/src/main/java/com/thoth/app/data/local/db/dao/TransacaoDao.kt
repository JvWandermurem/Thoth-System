package com.thoth.app.data.local.db.dao

import androidx.room.*
import com.thoth.app.data.local.db.entity.TransacaoEntity

@Dao
interface TransacaoDao {
    @Query("SELECT * FROM transacoes_cache ORDER BY data DESC")
    suspend fun getAll(): List<TransacaoEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(transacao: TransacaoEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(transacoes: List<TransacaoEntity>)

    @Query("UPDATE transacoes_cache SET fotoPath = :path WHERE id = :id")
    suspend fun updateFotoPath(id: Int, path: String)

    @Query("DELETE FROM transacoes_cache WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("DELETE FROM transacoes_cache")
    suspend fun clearAll()
}
