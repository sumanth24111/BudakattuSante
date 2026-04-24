package com.budakattusante.presentation.viewmodel;

import com.budakattusante.data.repository.SupplyLogRepository;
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
    "cast"
})
public final class SupplyLogViewModel_Factory implements Factory<SupplyLogViewModel> {
  private final Provider<SupplyLogRepository> supplyLogRepositoryProvider;

  public SupplyLogViewModel_Factory(Provider<SupplyLogRepository> supplyLogRepositoryProvider) {
    this.supplyLogRepositoryProvider = supplyLogRepositoryProvider;
  }

  @Override
  public SupplyLogViewModel get() {
    return newInstance(supplyLogRepositoryProvider.get());
  }

  public static SupplyLogViewModel_Factory create(
      Provider<SupplyLogRepository> supplyLogRepositoryProvider) {
    return new SupplyLogViewModel_Factory(supplyLogRepositoryProvider);
  }

  public static SupplyLogViewModel newInstance(SupplyLogRepository supplyLogRepository) {
    return new SupplyLogViewModel(supplyLogRepository);
  }
}
