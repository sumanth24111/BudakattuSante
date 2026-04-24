package com.budakattusante.di;

import com.budakattusante.data.local.BudakattuDatabase;
import com.budakattusante.data.local.dao.SupplyLogDao;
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
public final class AppModule_ProvideSupplyLogDaoFactory implements Factory<SupplyLogDao> {
  private final Provider<BudakattuDatabase> dbProvider;

  public AppModule_ProvideSupplyLogDaoFactory(Provider<BudakattuDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public SupplyLogDao get() {
    return provideSupplyLogDao(dbProvider.get());
  }

  public static AppModule_ProvideSupplyLogDaoFactory create(
      Provider<BudakattuDatabase> dbProvider) {
    return new AppModule_ProvideSupplyLogDaoFactory(dbProvider);
  }

  public static SupplyLogDao provideSupplyLogDao(BudakattuDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideSupplyLogDao(db));
  }
}
