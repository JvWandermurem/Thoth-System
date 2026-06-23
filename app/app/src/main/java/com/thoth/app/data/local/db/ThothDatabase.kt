package com.thoth.app.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.thoth.app.data.local.db.dao.*
import com.thoth.app.data.local.db.entity.*

@Database(
    entities = [
        TransacaoEntity::class,
        IndicadoresEntity::class,
        BancoEntity::class,
        CategoriaEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class ThothDatabase : RoomDatabase() {
    abstract fun transacaoDao(): TransacaoDao
    abstract fun indicadoresDao(): IndicadoresDao
    abstract fun bancoDao(): BancoDao
    abstract fun categoriaDao(): CategoriaDao

    companion object {
        @Volatile private var INSTANCE: ThothDatabase? = null

        fun getInstance(context: Context): ThothDatabase =
            INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(context, ThothDatabase::class.java, "thoth.db")
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
    }
}
