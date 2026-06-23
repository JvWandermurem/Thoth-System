package com.thoth.app.di;

import com.thoth.app.data.local.datastore.SessionDataStore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import okhttp3.Interceptor;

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
public final class NetworkModule_ProvideAuthInterceptorFactory implements Factory<Interceptor> {
  private final Provider<SessionDataStore> sessionProvider;

  public NetworkModule_ProvideAuthInterceptorFactory(Provider<SessionDataStore> sessionProvider) {
    this.sessionProvider = sessionProvider;
  }

  @Override
  public Interceptor get() {
    return provideAuthInterceptor(sessionProvider.get());
  }

  public static NetworkModule_ProvideAuthInterceptorFactory create(
      Provider<SessionDataStore> sessionProvider) {
    return new NetworkModule_ProvideAuthInterceptorFactory(sessionProvider);
  }

  public static Interceptor provideAuthInterceptor(SessionDataStore session) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideAuthInterceptor(session));
  }
}
