package com.budakattusante.di;

import com.budakattusante.data.local.BudakattuDatabase;
import com.budakattusante.data.local.dao.ProductDao;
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
public final class AppModule_ProvideProductDaoFactory implements Factory<ProductDao> {
  private final Provider<BudakattuDatabase> dbProvider;

  public AppModule_ProvideProductDaoFactory(Provider<BudakattuDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ProductDao get() {
    return provideProductDao(dbProvider.get());
  }

  public static AppModule_ProvideProductDaoFactory create(Provider<BudakattuDatabase> dbProvider) {
    return new AppModule_ProvideProductDaoFactory(dbProvider);
  }

  public static ProductDao provideProductDao(BudakattuDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideProductDao(db));
  }
}
