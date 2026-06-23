package com.thoth.app.data.repository;

import com.thoth.app.data.local.db.dao.BancoDao;
import com.thoth.app.data.remote.api.ResumoApi;
import com.thoth.app.data.remote.api.UsuarioApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class UsuarioRepositoryImpl_Factory implements Factory<UsuarioRepositoryImpl> {
  private final Provider<UsuarioApi> apiProvider;

  private final Provider<ResumoApi> resumoApiProvider;

  private final Provider<BancoDao> bancoDaoProvider;

  public UsuarioRepositoryImpl_Factory(Provider<UsuarioApi> apiProvider,
      Provider<ResumoApi> resumoApiProvider, Provider<BancoDao> bancoDaoProvider) {
    this.apiProvider = apiProvider;
    this.resumoApiProvider = resumoApiProvider;
    this.bancoDaoProvider = bancoDaoProvider;
  }

  @Override
  public UsuarioRepositoryImpl get() {
    return newInstance(apiProvider.get(), resumoApiProvider.get(), bancoDaoProvider.get());
  }

  public static UsuarioRepositoryImpl_Factory create(Provider<UsuarioApi> apiProvider,
      Provider<ResumoApi> resumoApiProvider, Provider<BancoDao> bancoDaoProvider) {
    return new UsuarioRepositoryImpl_Factory(apiProvider, resumoApiProvider, bancoDaoProvider);
  }

  public static UsuarioRepositoryImpl newInstance(UsuarioApi api, ResumoApi resumoApi,
      BancoDao bancoDao) {
    return new UsuarioRepositoryImpl(api, resumoApi, bancoDao);
  }
}
