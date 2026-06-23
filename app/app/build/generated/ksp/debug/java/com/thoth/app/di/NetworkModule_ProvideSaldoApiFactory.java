package com.thoth.app.di;

import com.thoth.app.data.remote.api.SaldoApi;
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
public final class NetworkModule_ProvideSaldoApiFactory implements Factory<SaldoApi> {
  private final Provider<Retrofit> rProvider;

  public NetworkModule_ProvideSaldoApiFactory(Provider<Retrofit> rProvider) {
    this.rProvider = rProvider;
  }

  @Override
  public SaldoApi get() {
    return provideSaldoApi(rProvider.get());
  }

  public static NetworkModule_ProvideSaldoApiFactory create(Provider<Retrofit> rProvider) {
    return new NetworkModule_ProvideSaldoApiFactory(rProvider);
  }

  public static SaldoApi provideSaldoApi(Retrofit r) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideSaldoApi(r));
  }
}
