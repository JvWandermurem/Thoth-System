package com.thoth.app.data.repository;

import com.thoth.app.data.remote.api.SaldoApi;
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
public final class SaldoRepositoryImpl_Factory implements Factory<SaldoRepositoryImpl> {
  private final Provider<SaldoApi> apiProvider;

  public SaldoRepositoryImpl_Factory(Provider<SaldoApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public SaldoRepositoryImpl get() {
    return newInstance(apiProvider.get());
  }

  public static SaldoRepositoryImpl_Factory create(Provider<SaldoApi> apiProvider) {
    return new SaldoRepositoryImpl_Factory(apiProvider);
  }

  public static SaldoRepositoryImpl newInstance(SaldoApi api) {
    return new SaldoRepositoryImpl(api);
  }
}
