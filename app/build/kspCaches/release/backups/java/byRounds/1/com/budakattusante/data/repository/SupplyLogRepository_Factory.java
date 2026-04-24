package com.budakattusante.data.repository;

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
public final class SupplyLogRepository_Factory implements Factory<SupplyLogRepository> {
  private final Provider<SupplyLogDao> supplyLogDaoProvider;

  private final Provider<FirebaseFirestore> firestoreProvider;

  public SupplyLogRepository_Factory(Provider<SupplyLogDao> supplyLogDaoProvider,
      Provider<FirebaseFirestore> firestoreProvider) {
    this.supplyLogDaoProvider = supplyLogDaoProvider;
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public SupplyLogRepository get() {
    return newInstance(supplyLogDaoProvider.get(), firestoreProvider.get());
  }

  public static SupplyLogRepository_Factory create(Provider<SupplyLogDao> supplyLogDaoProvider,
      Provider<FirebaseFirestore> firestoreProvider) {
    return new SupplyLogRepository_Factory(supplyLogDaoProvider, firestoreProvider);
  }

  public static SupplyLogRepository newInstance(SupplyLogDao supplyLogDao,
      FirebaseFirestore firestore) {
    return new SupplyLogRepository(supplyLogDao, firestore);
  }
}
