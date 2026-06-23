package com.thoth.app.data.repository;

import com.thoth.app.data.local.db.dao.IndicadoresDao;
import com.thoth.app.data.remote.api.IndicadorApi;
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
public final class IndicadorRepositoryImpl_Factory implements Factory<IndicadorRepositoryImpl> {
  private final Provider<IndicadorApi> apiProvider;

  private final Provider<IndicadoresDao> daoProvider;

  public IndicadorRepositoryImpl_Factory(Provider<IndicadorApi> apiProvider,
      Provider<IndicadoresDao> daoProvider) {
    this.apiProvider = apiProvider;
    this.daoProvider = daoProvider;
  }

  @Override
  public IndicadorRepositoryImpl get() {
    return newInstance(apiProvider.get(), daoProvider.get());
  }

  public static IndicadorRepositoryImpl_Factory create(Provider<IndicadorApi> apiProvider,
      Provider<IndicadoresDao> daoProvider) {
    return new IndicadorRepositoryImpl_Factory(apiProvider, daoProvider);
  }

  public static IndicadorRepositoryImpl newInstance(IndicadorApi api, IndicadoresDao dao) {
    return new IndicadorRepositoryImpl(api, dao);
  }
}
