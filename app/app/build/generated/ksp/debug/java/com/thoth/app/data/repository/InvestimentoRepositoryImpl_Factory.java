package com.thoth.app.data.repository;

import com.thoth.app.data.remote.api.InvestimentoApi;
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
public final class InvestimentoRepositoryImpl_Factory implements Factory<InvestimentoRepositoryImpl> {
  private final Provider<InvestimentoApi> apiProvider;

  public InvestimentoRepositoryImpl_Factory(Provider<InvestimentoApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public InvestimentoRepositoryImpl get() {
    return newInstance(apiProvider.get());
  }

  public static InvestimentoRepositoryImpl_Factory create(Provider<InvestimentoApi> apiProvider) {
    return new InvestimentoRepositoryImpl_Factory(apiProvider);
  }

  public static InvestimentoRepositoryImpl newInstance(InvestimentoApi api) {
    return new InvestimentoRepositoryImpl(api);
  }
}
