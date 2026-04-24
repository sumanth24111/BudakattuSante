package com.budakattusante.di;

import com.budakattusante.data.local.BudakattuDatabase;
import com.budakattusante.data.local.dao.PreOrderDao;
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
public final class AppModule_ProvidePreOrderDaoFactory implements Factory<PreOrderDao> {
  private final Provider<BudakattuDatabase> dbProvider;

  public AppModule_ProvidePreOrderDaoFactory(Provider<BudakattuDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public PreOrderDao get() {
    return providePreOrderDao(dbProvider.get());
  }

  public static AppModule_ProvidePreOrderDaoFactory create(Provider<BudakattuDatabase> dbProvider) {
    return new AppModule_ProvidePreOrderDaoFactory(dbProvider);
  }

  public static PreOrderDao providePreOrderDao(BudakattuDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providePreOrderDao(db));
  }
}
