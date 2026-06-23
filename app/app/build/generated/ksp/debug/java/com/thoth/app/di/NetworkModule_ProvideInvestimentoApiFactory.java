package com.thoth.app.di;

import com.thoth.app.data.remote.api.InvestimentoApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

@ScopeMetadata("javax.inject.Singleton")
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
public final class NetworkModule_ProvideInvestimentoApiFactory implements Factory<InvestimentoApi> {
  private final Provider<Retrofit> rProvider;

  public NetworkModule_ProvideInvestimentoApiFactory(Provider<Retrofit> rProvider) {
    this.rProvider = rProvider;
  }

  @Override
  public InvestimentoApi get() {
    return provideInvestimentoApi(rProvider.get());
  }

  public static NetworkModule_ProvideInvestimentoApiFactory create(Provider<Retrofit> rProvider) {
    return new NetworkModule_ProvideInvestimentoApiFactory(rProvider);
  }

  public static InvestimentoApi provideInvestimentoApi(Retrofit r) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideInvestimentoApi(r));
  }
}
