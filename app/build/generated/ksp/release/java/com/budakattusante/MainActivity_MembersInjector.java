package com.budakattusante;

import com.budakattusante.utils.NetworkMonitor;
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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<NetworkMonitor> networkMonitorProvider;

  public MainActivity_MembersInjector(Provider<NetworkMonitor> networkMonitorProvider) {
    this.networkMonitorProvider = networkMonitorProvider;
  }

  public static MembersInjector<MainActivity> create(
      Provider<NetworkMonitor> networkMonitorProvider) {
    return new MainActivity_MembersInjector(networkMonitorProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectNetworkMonitor(instance, networkMonitorProvider.get());
  }

  @InjectedFieldSignature("com.budakattusante.MainActivity.networkMonitor")
  public static void injectNetworkMonitor(MainActivity instance, NetworkMonitor networkMonitor) {
    instance.networkMonitor = networkMonitor;
  }
}
