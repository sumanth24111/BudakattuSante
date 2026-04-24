package com.budakattusante.presentation.viewmodel;

import com.budakattusante.data.repository.PreOrderRepository;
import com.budakattusante.data.repository.ProductRepository;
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
public final class PreOrderViewModel_Factory implements Factory<PreOrderViewModel> {
  private final Provider<PreOrderRepository> preOrderRepositoryProvider;

  private final Provider<ProductRepository> productRepositoryProvider;

  public PreOrderViewModel_Factory(Provider<PreOrderRepository> preOrderRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider) {
    this.preOrderRepositoryProvider = preOrderRepositoryProvider;
    this.productRepositoryProvider = productRepositoryProvider;
  }

  @Override
  public PreOrderViewModel get() {
    return newInstance(preOrderRepositoryProvider.get(), productRepositoryProvider.get());
  }

  public static PreOrderViewModel_Factory create(
      Provider<PreOrderRepository> preOrderRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider) {
    return new PreOrderViewModel_Factory(preOrderRepositoryProvider, productRepositoryProvider);
  }

  public static PreOrderViewModel newInstance(PreOrderRepository preOrderRepository,
      ProductRepository productRepository) {
    return new PreOrderViewModel(preOrderRepository, productRepository);
  }
}
