package com.thoth.app.di;

import com.thoth.app.data.remote.api.ResumoApi;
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
public final class NetworkModule_ProvideResumoApiFactory implements Factory<ResumoApi> {
  private final Provider<Retrofit> rProvider;

  public NetworkModule_ProvideResumoApiFactory(Provider<Retrofit> rProvider) {
    this.rProvider = rProvider;
  }

  @Override
  public ResumoApi get() {
    return provideResumoApi(rProvider.get());
  }

  public static NetworkModule_ProvideResumoApiFactory create(Provider<Retrofit> rProvider) {
    return new NetworkModule_ProvideResumoApiFactory(rProvider);
  }

  public static ResumoApi provideResumoApi(Retrofit r) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideResumoApi(r));
  }
}
