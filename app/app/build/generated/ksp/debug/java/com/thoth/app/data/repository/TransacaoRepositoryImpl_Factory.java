package com.thoth.app.data.repository;

import com.thoth.app.data.local.db.dao.TransacaoDao;
import com.thoth.app.data.remote.api.TransacaoApi;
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
public final class TransacaoRepositoryImpl_Factory implements Factory<TransacaoRepositoryImpl> {
  private final Provider<TransacaoApi> apiProvider;

  private final Provider<TransacaoDao> daoProvider;

  public TransacaoRepositoryImpl_Factory(Provider<TransacaoApi> apiProvider,
      Provider<TransacaoDao> daoProvider) {
    this.apiProvider = apiProvider;
    this.daoProvider = daoProvider;
  }

  @Override
  public TransacaoRepositoryImpl get() {
    return newInstance(apiProvider.get(), daoProvider.get());
  }

  public static TransacaoRepositoryImpl_Factory create(Provider<TransacaoApi> apiProvider,
      Provider<TransacaoDao> daoProvider) {
    return new TransacaoRepositoryImpl_Factory(apiProvider, daoProvider);
  }

  public static TransacaoRepositoryImpl newInstance(TransacaoApi api, TransacaoDao dao) {
    return new TransacaoRepositoryImpl(api, dao);
  }
}
