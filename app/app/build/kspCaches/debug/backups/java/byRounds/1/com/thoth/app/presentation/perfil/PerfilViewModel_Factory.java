package com.thoth.app.presentation.perfil;

import com.thoth.app.data.local.datastore.SessionDataStore;
import com.thoth.app.domain.repository.ISaldoRepository;
import com.thoth.app.domain.repository.IUsuarioRepository;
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
public final class PerfilViewModel_Factory implements Factory<PerfilViewModel> {
  private final Provider<IUsuarioRepository> usuarioRepositoryProvider;

  private final Provider<ISaldoRepository> saldoRepositoryProvider;

  private final Provider<SessionDataStore> sessionProvider;

  public PerfilViewModel_Factory(Provider<IUsuarioRepository> usuarioRepositoryProvider,
      Provider<ISaldoRepository> saldoRepositoryProvider,
      Provider<SessionDataStore> sessionProvider) {
    this.usuarioRepositoryProvider = usuarioRepositoryProvider;
    this.saldoRepositoryProvider = saldoRepositoryProvider;
    this.sessionProvider = sessionProvider;
  }

  @Override
  public PerfilViewModel get() {
    return newInstance(usuarioRepositoryProvider.get(), saldoRepositoryProvider.get(), sessionProvider.get());
  }

  public static PerfilViewModel_Factory create(
      Provider<IUsuarioRepository> usuarioRepositoryProvider,
      Provider<ISaldoRepository> saldoRepositoryProvider,
      Provider<SessionDataStore> sessionProvider) {
    return new PerfilViewModel_Factory(usuarioRepositoryProvider, saldoRepositoryProvider, sessionProvider);
  }

  public static PerfilViewModel newInstance(IUsuarioRepository usuarioRepository,
      ISaldoRepository saldoRepository, SessionDataStore session) {
    return new PerfilViewModel(usuarioRepository, saldoRepository, session);
  }
}
