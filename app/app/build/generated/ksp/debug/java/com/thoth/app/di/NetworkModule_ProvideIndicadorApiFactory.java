package com.thoth.app.di;

import com.thoth.app.data.remote.api.IndicadorApi;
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
public final class NetworkModule_ProvideIndicadorApiFactory implements Factory<IndicadorApi> {
  private final Provider<Retrofit> rProvider;

  public NetworkModule_ProvideIndicadorApiFactory(Provider<Retrofit> rProvider) {
    this.rProvider = rProvider;
  }

  @Override
  public IndicadorApi get() {
    return provideIndicadorApi(rProvider.get());
  }

  public static NetworkModule_ProvideIndicadorApiFactory create(Provider<Retrofit> rProvider) {
    return new NetworkModule_ProvideIndicadorApiFactory(rProvider);
  }

  public static IndicadorApi provideIndicadorApi(Retrofit r) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideIndicadorApi(r));
  }
}
