package com.thoth.app.di;

import com.thoth.app.data.local.db.ThothDatabase;
import com.thoth.app.data.local.db.dao.CategoriaDao;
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
public final class DatabaseModule_ProvideCategoriaDaoFactory implements Factory<CategoriaDao> {
  private final Provider<ThothDatabase> dbProvider;

  public DatabaseModule_ProvideCategoriaDaoFactory(Provider<ThothDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public CategoriaDao get() {
    return provideCategoriaDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideCategoriaDaoFactory create(
      Provider<ThothDatabase> dbProvider) {
    return new DatabaseModule_ProvideCategoriaDaoFactory(dbProvider);
  }

  public static CategoriaDao provideCategoriaDao(ThothDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideCategoriaDao(db));
  }
}
