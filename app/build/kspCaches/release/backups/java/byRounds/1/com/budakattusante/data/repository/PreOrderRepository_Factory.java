package com.budakattusante.data.repository;

import com.budakattusante.data.local.dao.PreOrderDao;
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
public final class PreOrderRepository_Factory implements Factory<PreOrderRepository> {
  private final Provider<PreOrderDao> preOrderDaoProvider;

  private final Provider<ProductDao> productDaoProvider;

  private final Provider<SupplyLogDao> supplyLogDaoProvider;

  private final Provider<FirebaseFirestore> firestoreProvider;

  public PreOrderRepository_Factory(Provider<PreOrderDao> preOrderDaoProvider,
      Provider<ProductDao> productDaoProvider, Provider<SupplyLogDao> supplyLogDaoProvider,
      Provider<FirebaseFirestore> firestoreProvider) {
    this.preOrderDaoProvider = preOrderDaoProvider;
    this.productDaoProvider = productDaoProvider;
    this.supplyLogDaoProvider = supplyLogDaoProvider;
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public PreOrderRepository get() {
    return newInstance(preOrderDaoProvider.get(), productDaoProvider.get(), supplyLogDaoProvider.get(), firestoreProvider.get());
  }

  public static PreOrderRepository_Factory create(Provider<PreOrderDao> preOrderDaoProvider,
      Provider<ProductDao> productDaoProvider, Provider<SupplyLogDao> supplyLogDaoProvider,
      Provider<FirebaseFirestore> firestoreProvider) {
    return new PreOrderRepository_Factory(preOrderDaoProvider, productDaoProvider, supplyLogDaoProvider, firestoreProvider);
  }

  public static PreOrderRepository newInstance(PreOrderDao preOrderDao, ProductDao productDao,
      SupplyLogDao supplyLogDao, FirebaseFirestore firestore) {
    return new PreOrderRepository(preOrderDao, productDao, supplyLogDao, firestore);
  }
}
