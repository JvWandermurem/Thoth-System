package com.thoth.app.di;

import com.thoth.app.data.local.db.ThothDatabase;
import com.thoth.app.data.local.db.dao.IndicadoresDao;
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
public final class DatabaseModule_ProvideIndicadoresDaoFactory implements Factory<IndicadoresDao> {
  private final Provider<ThothDatabase> dbProvider;

  public DatabaseModule_ProvideIndicadoresDaoFactory(Provider<ThothDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public IndicadoresDao get() {
    return provideIndicadoresDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideIndicadoresDaoFactory create(
      Provider<ThothDatabase> dbProvider) {
    return new DatabaseModule_ProvideIndicadoresDaoFactory(dbProvider);
  }

  public static IndicadoresDao provideIndicadoresDao(ThothDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideIndicadoresDao(db));
  }
}
