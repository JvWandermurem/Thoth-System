package com.thoth.app.presentation.graficos;

import com.thoth.app.domain.repository.IInvestimentoRepository;
import com.thoth.app.domain.repository.ISaldoRepository;
import com.thoth.app.domain.repository.ITransacaoRepository;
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
public final class GraficosViewModel_Factory implements Factory<GraficosViewModel> {
  private final Provider<ITransacaoRepository> transacaoRepositoryProvider;

  private final Provider<IInvestimentoRepository> investimentoRepositoryProvider;

  private final Provider<ISaldoRepository> saldoRepositoryProvider;

  public GraficosViewModel_Factory(Provider<ITransacaoRepository> transacaoRepositoryProvider,
      Provider<IInvestimentoRepository> investimentoRepositoryProvider,
      Provider<ISaldoRepository> saldoRepositoryProvider) {
    this.transacaoRepositoryProvider = transacaoRepositoryProvider;
    this.investimentoRepositoryProvider = investimentoRepositoryProvider;
    this.saldoRepositoryProvider = saldoRepositoryProvider;
  }

  @Override
  public GraficosViewModel get() {
    return newInstance(transacaoRepositoryProvider.get(), investimentoRepositoryProvider.get(), saldoRepositoryProvider.get());
  }

  public static GraficosViewModel_Factory create(
      Provider<ITransacaoRepository> transacaoRepositoryProvider,
      Provider<IInvestimentoRepository> investimentoRepositoryProvider,
      Provider<ISaldoRepository> saldoRepositoryProvider) {
    return new GraficosViewModel_Factory(transacaoRepositoryProvider, investimentoRepositoryProvider, saldoRepositoryProvider);
  }

  public static GraficosViewModel newInstance(ITransacaoRepository transacaoRepository,
      IInvestimentoRepository investimentoRepository, ISaldoRepository saldoRepository) {
    return new GraficosViewModel(transacaoRepository, investimentoRepository, saldoRepository);
  }
}
