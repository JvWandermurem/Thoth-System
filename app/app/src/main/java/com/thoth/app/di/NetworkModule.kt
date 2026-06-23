package com.thoth.app.di

import com.thoth.app.data.local.datastore.SessionDataStore
import com.thoth.app.data.remote.api.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    // Device físico via adb reverse tcp:8080 tcp:8080
    private const val BASE_URL = "http://localhost:8080/api/v1/"

    @Provides
    @Singleton
    fun provideAuthInterceptor(session: SessionDataStore): Interceptor =
        Interceptor { chain ->
            val token = runBlocking { session.getToken() }
            val req = if (token != null) {
                chain.request().newBuilder()
                    .addHeader("Authorization", "Bearer $token")
                    .build()
            } else chain.request()
            chain.proceed(req)
        }

    @Provides
    @Singleton
    fun provideOkHttpClient(authInterceptor: Interceptor): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .build()

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides @Singleton fun provideAuthApi(r: Retrofit): AuthApi             = r.create(AuthApi::class.java)
    @Provides @Singleton fun provideTransacaoApi(r: Retrofit): TransacaoApi   = r.create(TransacaoApi::class.java)
    @Provides @Singleton fun provideInvestimentoApi(r: Retrofit): InvestimentoApi = r.create(InvestimentoApi::class.java)
    @Provides @Singleton fun provideSaldoApi(r: Retrofit): SaldoApi           = r.create(SaldoApi::class.java)
    @Provides @Singleton fun provideIndicadorApi(r: Retrofit): IndicadorApi   = r.create(IndicadorApi::class.java)
    @Provides @Singleton fun provideUsuarioApi(r: Retrofit): UsuarioApi       = r.create(UsuarioApi::class.java)
    @Provides @Singleton fun provideResumoApi(r: Retrofit): ResumoApi         = r.create(ResumoApi::class.java)
}
