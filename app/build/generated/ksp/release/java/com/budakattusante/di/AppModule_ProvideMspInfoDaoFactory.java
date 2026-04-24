package com.budakattusante.di;

import com.budakattusante.data.local.BudakattuDatabase;
import com.budakattusante.data.local.dao.MspInfoDao;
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
public final class AppModule_ProvideMspInfoDaoFactory implements Factory<MspInfoDao> {
  private final Provider<BudakattuDatabase> dbProvider;

  public AppModule_ProvideMspInfoDaoFactory(Provider<BudakattuDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public MspInfoDao get() {
    return provideMspInfoDao(dbProvider.get());
  }

  public static AppModule_ProvideMspInfoDaoFactory create(Provider<BudakattuDatabase> dbProvider) {
    return new AppModule_ProvideMspInfoDaoFactory(dbProvider);
  }

  public static MspInfoDao provideMspInfoDao(BudakattuDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideMspInfoDao(db));
  }
}
