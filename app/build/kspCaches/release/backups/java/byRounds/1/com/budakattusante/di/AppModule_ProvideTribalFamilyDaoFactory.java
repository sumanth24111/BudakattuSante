package com.budakattusante.di;

import com.budakattusante.data.local.BudakattuDatabase;
import com.budakattusante.data.local.dao.TribalFamilyDao;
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
    "cast"
})
public final class AppModule_ProvideTribalFamilyDaoFactory implements Factory<TribalFamilyDao> {
  private final Provider<BudakattuDatabase> dbProvider;

  public AppModule_ProvideTribalFamilyDaoFactory(Provider<BudakattuDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public TribalFamilyDao get() {
    return provideTribalFamilyDao(dbProvider.get());
  }

  public static AppModule_ProvideTribalFamilyDaoFactory create(
      Provider<BudakattuDatabase> dbProvider) {
    return new AppModule_ProvideTribalFamilyDaoFactory(dbProvider);
  }

  public static TribalFamilyDao provideTribalFamilyDao(BudakattuDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideTribalFamilyDao(db));
  }
}
