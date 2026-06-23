package com.thoth.app.di

import com.thoth.app.data.repository.*
import com.thoth.app.domain.repository.*
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds @Singleton abstract fun bindAuth(impl: AuthRepositoryImpl): IAuthRepository
    @Binds @Singleton abstract fun bindTransacao(impl: TransacaoRepositoryImpl): ITransacaoRepository
    @Binds @Singleton abstract fun bindInvestimento(impl: InvestimentoRepositoryImpl): IInvestimentoRepository
    @Binds @Singleton abstract fun bindSaldo(impl: SaldoRepositoryImpl): ISaldoRepository
    @Binds @Singleton abstract fun bindIndicador(impl: IndicadorRepositoryImpl): IIndicadorRepository
    @Binds @Singleton abstract fun bindUsuario(impl: UsuarioRepositoryImpl): IUsuarioRepository
}
