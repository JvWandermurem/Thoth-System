package com.thoth.app.di;

import com.thoth.app.data.local.db.ThothDatabase;
import com.thoth.app.data.local.db.dao.TransacaoDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideTransacaoDaoFactory implements Factory<TransacaoDao> {
  private final Provider<ThothDatabase> dbProvider;

  public DatabaseModule_ProvideTransacaoDaoFactory(Provider<ThothDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public TransacaoDao get() {
    return provideTransacaoDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideTransacaoDaoFactory create(
      Provider<ThothDatabase> dbProvider) {
    return new DatabaseModule_ProvideTransacaoDaoFactory(dbProvider);
  }

  public static TransacaoDao provideTransacaoDao(ThothDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideTransacaoDao(db));
  }
}
