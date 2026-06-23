package com.thoth.app.di;

import com.thoth.app.data.remote.api.TransacaoApi;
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
public final class NetworkModule_ProvideTransacaoApiFactory implements Factory<TransacaoApi> {
  private final Provider<Retrofit> rProvider;

  public NetworkModule_ProvideTransacaoApiFactory(Provider<Retrofit> rProvider) {
    this.rProvider = rProvider;
  }

  @Override
  public TransacaoApi get() {
    return provideTransacaoApi(rProvider.get());
  }

  public static NetworkModule_ProvideTransacaoApiFactory create(Provider<Retrofit> rProvider) {
    return new NetworkModule_ProvideTransacaoApiFactory(rProvider);
  }

  public static TransacaoApi provideTransacaoApi(Retrofit r) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideTransacaoApi(r));
  }
}
