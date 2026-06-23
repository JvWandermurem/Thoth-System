package com.thoth.app.di;

import com.thoth.app.data.local.db.ThothDatabase;
import com.thoth.app.data.local.db.dao.BancoDao;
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
public final class DatabaseModule_ProvideBancoDaoFactory implements Factory<BancoDao> {
  private final Provider<ThothDatabase> dbProvider;

  public DatabaseModule_ProvideBancoDaoFactory(Provider<ThothDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public BancoDao get() {
    return provideBancoDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideBancoDaoFactory create(Provider<ThothDatabase> dbProvider) {
    return new DatabaseModule_ProvideBancoDaoFactory(dbProvider);
  }

  public static BancoDao provideBancoDao(ThothDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideBancoDao(db));
  }
}
