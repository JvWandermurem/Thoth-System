package com.thoth.app.presentation.auth;

import com.thoth.app.data.local.datastore.SessionDataStore;
import com.thoth.app.domain.repository.IAuthRepository;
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
public final class AuthViewModel_Factory implements Factory<AuthViewModel> {
  private final Provider<IAuthRepository> authRepositoryProvider;

  private final Provider<SessionDataStore> sessionProvider;

  public AuthViewModel_Factory(Provider<IAuthRepository> authRepositoryProvider,
      Provider<SessionDataStore> sessionProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.sessionProvider = sessionProvider;
  }

  @Override
  public AuthViewModel get() {
    return newInstance(authRepositoryProvider.get(), sessionProvider.get());
  }

  public static AuthViewModel_Factory create(Provider<IAuthRepository> authRepositoryProvider,
      Provider<SessionDataStore> sessionProvider) {
    return new AuthViewModel_Factory(authRepositoryProvider, sessionProvider);
  }

  public static AuthViewModel newInstance(IAuthRepository authRepository,
      SessionDataStore session) {
    return new AuthViewModel(authRepository, session);
  }
}
