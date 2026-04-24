package com.budakattusante;

import androidx.hilt.work.HiltWorkerFactory;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class BudakattuApp_MembersInjector implements MembersInjector<BudakattuApp> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public BudakattuApp_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<BudakattuApp> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new BudakattuApp_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(BudakattuApp instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.budakattusante.BudakattuApp.workerFactory")
  public static void injectWorkerFactory(BudakattuApp instance, HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
