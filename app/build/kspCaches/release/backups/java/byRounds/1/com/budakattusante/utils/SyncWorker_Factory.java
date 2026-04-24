package com.budakattusante.utils;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.budakattusante.data.repository.PreOrderRepository;
import com.budakattusante.data.repository.ProductRepository;
import com.budakattusante.data.repository.SupplyLogRepository;
import dagger.internal.DaggerGenerated;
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
public final class SyncWorker_Factory {
  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<PreOrderRepository> preOrderRepositoryProvider;

  private final Provider<SupplyLogRepository> supplyLogRepositoryProvider;

  public SyncWorker_Factory(Provider<ProductRepository> productRepositoryProvider,
      Provider<PreOrderRepository> preOrderRepositoryProvider,
      Provider<SupplyLogRepository> supplyLogRepositoryProvider) {
    this.productRepositoryProvider = productRepositoryProvider;
    this.preOrderRepositoryProvider = preOrderRepositoryProvider;
    this.supplyLogRepositoryProvider = supplyLogRepositoryProvider;
  }

  public SyncWorker get(Context appContext, WorkerParameters workerParams) {
    return newInstance(appContext, workerParams, productRepositoryProvider.get(), preOrderRepositoryProvider.get(), supplyLogRepositoryProvider.get());
  }

  public static SyncWorker_Factory create(Provider<ProductRepository> productRepositoryProvider,
      Provider<PreOrderRepository> preOrderRepositoryProvider,
      Provider<SupplyLogRepository> supplyLogRepositoryProvider) {
    return new SyncWorker_Factory(productRepositoryProvider, preOrderRepositoryProvider, supplyLogRepositoryProvider);
  }

  public static SyncWorker newInstance(Context appContext, WorkerParameters workerParams,
      ProductRepository productRepository, PreOrderRepository preOrderRepository,
      SupplyLogRepository supplyLogRepository) {
    return new SyncWorker(appContext, workerParams, productRepository, preOrderRepository, supplyLogRepository);
  }
}
