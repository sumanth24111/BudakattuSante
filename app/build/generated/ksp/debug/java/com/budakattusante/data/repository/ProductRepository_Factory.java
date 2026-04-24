package com.budakattusante.data.repository;

import com.budakattusante.data.local.dao.ProductDao;
import com.budakattusante.data.local.dao.SupplyLogDao;
import com.google.firebase.firestore.FirebaseFirestore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class ProductRepository_Factory implements Factory<ProductRepository> {
  private final Provider<ProductDao> productDaoProvider;

  private final Provider<SupplyLogDao> supplyLogDaoProvider;

  private final Provider<FirebaseFirestore> firestoreProvider;

  public ProductRepository_Factory(Provider<ProductDao> productDaoProvider,
      Provider<SupplyLogDao> supplyLogDaoProvider, Provider<FirebaseFirestore> firestoreProvider) {
    this.productDaoProvider = productDaoProvider;
    this.supplyLogDaoProvider = supplyLogDaoProvider;
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public ProductRepository get() {
    return newInstance(productDaoProvider.get(), supplyLogDaoProvider.get(), firestoreProvider.get());
  }

  public static ProductRepository_Factory create(Provider<ProductDao> productDaoProvider,
      Provider<SupplyLogDao> supplyLogDaoProvider, Provider<FirebaseFirestore> firestoreProvider) {
    return new ProductRepository_Factory(productDaoProvider, supplyLogDaoProvider, firestoreProvider);
  }

  public static ProductRepository newInstance(ProductDao productDao, SupplyLogDao supplyLogDao,
      FirebaseFirestore firestore) {
    return new ProductRepository(productDao, supplyLogDao, firestore);
  }
}
