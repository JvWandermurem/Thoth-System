package com.thoth.app.di

import android.content.Context
import com.thoth.app.data.local.db.ThothDatabase
import com.thoth.app.data.local.db.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ThothDatabase =
        ThothDatabase.getInstance(context)

    @Provides fun provideTransacaoDao(db: ThothDatabase): TransacaoDao       = db.transacaoDao()
    @Provides fun provideIndicadoresDao(db: ThothDatabase): IndicadoresDao   = db.indicadoresDao()
    @Provides fun provideBancoDao(db: ThothDatabase): BancoDao               = db.bancoDao()
    @Provides fun provideCategoriaDao(db: ThothDatabase): CategoriaDao       = db.categoriaDao()
}
