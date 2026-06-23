package com.thoth.app.presentation.chat;

import android.content.Context;
import com.thoth.app.domain.repository.IIndicadorRepository;
import com.thoth.app.domain.repository.ITransacaoRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class ChatViewModel_Factory implements Factory<ChatViewModel> {
  private final Provider<ITransacaoRepository> transacaoRepositoryProvider;

  private final Provider<IIndicadorRepository> indicadorRepositoryProvider;

  private final Provider<Context> contextProvider;

  public ChatViewModel_Factory(Provider<ITransacaoRepository> transacaoRepositoryProvider,
      Provider<IIndicadorRepository> indicadorRepositoryProvider,
      Provider<Context> contextProvider) {
    this.transacaoRepositoryProvider = transacaoRepositoryProvider;
    this.indicadorRepositoryProvider = indicadorRepositoryProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public ChatViewModel get() {
    return newInstance(transacaoRepositoryProvider.get(), indicadorRepositoryProvider.get(), contextProvider.get());
  }

  public static ChatViewModel_Factory create(
      Provider<ITransacaoRepository> transacaoRepositoryProvider,
      Provider<IIndicadorRepository> indicadorRepositoryProvider,
      Provider<Context> contextProvider) {
    return new ChatViewModel_Factory(transacaoRepositoryProvider, indicadorRepositoryProvider, contextProvider);
  }

  public static ChatViewModel newInstance(ITransacaoRepository transacaoRepository,
      IIndicadorRepository indicadorRepository, Context context) {
    return new ChatViewModel(transacaoRepository, indicadorRepository, context);
  }
}
