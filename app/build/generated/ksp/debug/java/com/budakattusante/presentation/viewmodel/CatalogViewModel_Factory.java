package com.budakattusante.presentation.viewmodel;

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
public final class CatalogViewModel_Factory implements Factory<CatalogViewModel> {
  private final Provider<ProductRepository> productRepositoryProvider;

  public CatalogViewModel_Factory(Provider<ProductRepository> productRepositoryProvider) {
    this.productRepositoryProvider = productRepositoryProvider;
  }

  @Override
  public CatalogViewModel get() {
    return newInstance(productRepositoryProvider.get());
  }

  public static CatalogViewModel_Factory create(
      Provider<ProductRepository> productRepositoryProvider) {
    return new CatalogViewModel_Factory(productRepositoryProvider);
  }

  public static CatalogViewModel newInstance(ProductRepository productRepository) {
    return new CatalogViewModel(productRepository);
  }
}
