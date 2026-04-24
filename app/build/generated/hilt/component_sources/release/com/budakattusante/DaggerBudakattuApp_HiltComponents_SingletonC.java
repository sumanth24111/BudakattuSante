package com.budakattusante;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.hilt.work.WorkerAssistedFactory;
import androidx.hilt.work.WorkerFactoryModule_ProvideFactoryFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.budakattusante.data.local.BudakattuDatabase;
import com.budakattusante.data.local.dao.MspInfoDao;
import com.budakattusante.data.local.dao.PreOrderDao;
import com.budakattusante.data.local.dao.ProductDao;
import com.budakattusante.data.local.dao.SupplyLogDao;
import com.budakattusante.data.repository.PreOrderRepository;
import com.budakattusante.data.repository.ProductRepository;
import com.budakattusante.data.repository.SupplyLogRepository;
import com.budakattusante.di.AppModule_ProvideDatabaseFactory;
import com.budakattusante.di.AppModule_ProvideFirebaseAuthFactory;
import com.budakattusante.di.AppModule_ProvideFirestoreFactory;
import com.budakattusante.di.AppModule_ProvideMspInfoDaoFactory;
import com.budakattusante.di.AppModule_ProvidePreOrderDaoFactory;
import com.budakattusante.di.AppModule_ProvideProductDaoFactory;
import com.budakattusante.di.AppModule_ProvideSupplyLogDaoFactory;
import com.budakattusante.presentation.ui.auth.AuthViewModel;
import com.budakattusante.presentation.ui.auth.AuthViewModel_HiltModules;
import com.budakattusante.presentation.ui.catalog.AddProductViewModel;
import com.budakattusante.presentation.ui.catalog.AddProductViewModel_HiltModules;
import com.budakattusante.presentation.ui.msp.MspViewModel;
import com.budakattusante.presentation.ui.msp.MspViewModel_HiltModules;
import com.budakattusante.presentation.ui.profile.ProfileViewModel;
import com.budakattusante.presentation.ui.profile.ProfileViewModel_HiltModules;
import com.budakattusante.presentation.viewmodel.CatalogViewModel;
import com.budakattusante.presentation.viewmodel.CatalogViewModel_HiltModules;
import com.budakattusante.presentation.viewmodel.PreOrderViewModel;
import com.budakattusante.presentation.viewmodel.PreOrderViewModel_HiltModules;
import com.budakattusante.presentation.viewmodel.SupplyLogViewModel;
import com.budakattusante.presentation.viewmodel.SupplyLogViewModel_HiltModules;
import com.budakattusante.utils.NetworkMonitor;
import com.budakattusante.utils.SyncWorker;
import com.budakattusante.utils.SyncWorker_AssistedFactory;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerBudakattuApp_HiltComponents_SingletonC {
  private DaggerBudakattuApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public BudakattuApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements BudakattuApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public BudakattuApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements BudakattuApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public BudakattuApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements BudakattuApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public BudakattuApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements BudakattuApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public BudakattuApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements BudakattuApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public BudakattuApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements BudakattuApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public BudakattuApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements BudakattuApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public BudakattuApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends BudakattuApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends BudakattuApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends BudakattuApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends BudakattuApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
      injectMainActivity2(mainActivity);
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>builderWithExpectedSize(7).put(LazyClassKeyProvider.com_budakattusante_presentation_ui_catalog_AddProductViewModel, AddProductViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_budakattusante_presentation_ui_auth_AuthViewModel, AuthViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_budakattusante_presentation_viewmodel_CatalogViewModel, CatalogViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_budakattusante_presentation_ui_msp_MspViewModel, MspViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_budakattusante_presentation_viewmodel_PreOrderViewModel, PreOrderViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_budakattusante_presentation_ui_profile_ProfileViewModel, ProfileViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_budakattusante_presentation_viewmodel_SupplyLogViewModel, SupplyLogViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @CanIgnoreReturnValue
    private MainActivity injectMainActivity2(MainActivity instance) {
      MainActivity_MembersInjector.injectNetworkMonitor(instance, singletonCImpl.networkMonitorProvider.get());
      return instance;
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_budakattusante_presentation_ui_catalog_AddProductViewModel = "com.budakattusante.presentation.ui.catalog.AddProductViewModel";

      static String com_budakattusante_presentation_viewmodel_PreOrderViewModel = "com.budakattusante.presentation.viewmodel.PreOrderViewModel";

      static String com_budakattusante_presentation_ui_auth_AuthViewModel = "com.budakattusante.presentation.ui.auth.AuthViewModel";

      static String com_budakattusante_presentation_ui_msp_MspViewModel = "com.budakattusante.presentation.ui.msp.MspViewModel";

      static String com_budakattusante_presentation_viewmodel_SupplyLogViewModel = "com.budakattusante.presentation.viewmodel.SupplyLogViewModel";

      static String com_budakattusante_presentation_viewmodel_CatalogViewModel = "com.budakattusante.presentation.viewmodel.CatalogViewModel";

      static String com_budakattusante_presentation_ui_profile_ProfileViewModel = "com.budakattusante.presentation.ui.profile.ProfileViewModel";

      @KeepFieldType
      AddProductViewModel com_budakattusante_presentation_ui_catalog_AddProductViewModel2;

      @KeepFieldType
      PreOrderViewModel com_budakattusante_presentation_viewmodel_PreOrderViewModel2;

      @KeepFieldType
      AuthViewModel com_budakattusante_presentation_ui_auth_AuthViewModel2;

      @KeepFieldType
      MspViewModel com_budakattusante_presentation_ui_msp_MspViewModel2;

      @KeepFieldType
      SupplyLogViewModel com_budakattusante_presentation_viewmodel_SupplyLogViewModel2;

      @KeepFieldType
      CatalogViewModel com_budakattusante_presentation_viewmodel_CatalogViewModel2;

      @KeepFieldType
      ProfileViewModel com_budakattusante_presentation_ui_profile_ProfileViewModel2;
    }
  }

  private static final class ViewModelCImpl extends BudakattuApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AddProductViewModel> addProductViewModelProvider;

    private Provider<AuthViewModel> authViewModelProvider;

    private Provider<CatalogViewModel> catalogViewModelProvider;

    private Provider<MspViewModel> mspViewModelProvider;

    private Provider<PreOrderViewModel> preOrderViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider;

    private Provider<SupplyLogViewModel> supplyLogViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.addProductViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.catalogViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.mspViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.preOrderViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.supplyLogViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(7).put(LazyClassKeyProvider.com_budakattusante_presentation_ui_catalog_AddProductViewModel, ((Provider) addProductViewModelProvider)).put(LazyClassKeyProvider.com_budakattusante_presentation_ui_auth_AuthViewModel, ((Provider) authViewModelProvider)).put(LazyClassKeyProvider.com_budakattusante_presentation_viewmodel_CatalogViewModel, ((Provider) catalogViewModelProvider)).put(LazyClassKeyProvider.com_budakattusante_presentation_ui_msp_MspViewModel, ((Provider) mspViewModelProvider)).put(LazyClassKeyProvider.com_budakattusante_presentation_viewmodel_PreOrderViewModel, ((Provider) preOrderViewModelProvider)).put(LazyClassKeyProvider.com_budakattusante_presentation_ui_profile_ProfileViewModel, ((Provider) profileViewModelProvider)).put(LazyClassKeyProvider.com_budakattusante_presentation_viewmodel_SupplyLogViewModel, ((Provider) supplyLogViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_budakattusante_presentation_viewmodel_CatalogViewModel = "com.budakattusante.presentation.viewmodel.CatalogViewModel";

      static String com_budakattusante_presentation_viewmodel_PreOrderViewModel = "com.budakattusante.presentation.viewmodel.PreOrderViewModel";

      static String com_budakattusante_presentation_viewmodel_SupplyLogViewModel = "com.budakattusante.presentation.viewmodel.SupplyLogViewModel";

      static String com_budakattusante_presentation_ui_msp_MspViewModel = "com.budakattusante.presentation.ui.msp.MspViewModel";

      static String com_budakattusante_presentation_ui_profile_ProfileViewModel = "com.budakattusante.presentation.ui.profile.ProfileViewModel";

      static String com_budakattusante_presentation_ui_auth_AuthViewModel = "com.budakattusante.presentation.ui.auth.AuthViewModel";

      static String com_budakattusante_presentation_ui_catalog_AddProductViewModel = "com.budakattusante.presentation.ui.catalog.AddProductViewModel";

      @KeepFieldType
      CatalogViewModel com_budakattusante_presentation_viewmodel_CatalogViewModel2;

      @KeepFieldType
      PreOrderViewModel com_budakattusante_presentation_viewmodel_PreOrderViewModel2;

      @KeepFieldType
      SupplyLogViewModel com_budakattusante_presentation_viewmodel_SupplyLogViewModel2;

      @KeepFieldType
      MspViewModel com_budakattusante_presentation_ui_msp_MspViewModel2;

      @KeepFieldType
      ProfileViewModel com_budakattusante_presentation_ui_profile_ProfileViewModel2;

      @KeepFieldType
      AuthViewModel com_budakattusante_presentation_ui_auth_AuthViewModel2;

      @KeepFieldType
      AddProductViewModel com_budakattusante_presentation_ui_catalog_AddProductViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.budakattusante.presentation.ui.catalog.AddProductViewModel 
          return (T) new AddProductViewModel(singletonCImpl.productRepositoryProvider.get());

          case 1: // com.budakattusante.presentation.ui.auth.AuthViewModel 
          return (T) new AuthViewModel(singletonCImpl.provideFirebaseAuthProvider.get(), singletonCImpl.provideFirestoreProvider.get());

          case 2: // com.budakattusante.presentation.viewmodel.CatalogViewModel 
          return (T) new CatalogViewModel(singletonCImpl.productRepositoryProvider.get());

          case 3: // com.budakattusante.presentation.ui.msp.MspViewModel 
          return (T) new MspViewModel(singletonCImpl.mspInfoDao());

          case 4: // com.budakattusante.presentation.viewmodel.PreOrderViewModel 
          return (T) new PreOrderViewModel(singletonCImpl.preOrderRepositoryProvider.get(), singletonCImpl.productRepositoryProvider.get());

          case 5: // com.budakattusante.presentation.ui.profile.ProfileViewModel 
          return (T) new ProfileViewModel(singletonCImpl.provideFirebaseAuthProvider.get(), singletonCImpl.provideFirestoreProvider.get());

          case 6: // com.budakattusante.presentation.viewmodel.SupplyLogViewModel 
          return (T) new SupplyLogViewModel(singletonCImpl.supplyLogRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends BudakattuApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends BudakattuApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends BudakattuApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<BudakattuDatabase> provideDatabaseProvider;

    private Provider<FirebaseFirestore> provideFirestoreProvider;

    private Provider<ProductRepository> productRepositoryProvider;

    private Provider<PreOrderRepository> preOrderRepositoryProvider;

    private Provider<SupplyLogRepository> supplyLogRepositoryProvider;

    private Provider<SyncWorker_AssistedFactory> syncWorker_AssistedFactoryProvider;

    private Provider<NetworkMonitor> networkMonitorProvider;

    private Provider<FirebaseAuth> provideFirebaseAuthProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private ProductDao productDao() {
      return AppModule_ProvideProductDaoFactory.provideProductDao(provideDatabaseProvider.get());
    }

    private SupplyLogDao supplyLogDao() {
      return AppModule_ProvideSupplyLogDaoFactory.provideSupplyLogDao(provideDatabaseProvider.get());
    }

    private PreOrderDao preOrderDao() {
      return AppModule_ProvidePreOrderDaoFactory.providePreOrderDao(provideDatabaseProvider.get());
    }

    private Map<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>> mapOfStringAndProviderOfWorkerAssistedFactoryOf(
        ) {
      return ImmutableMap.<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>>of("com.budakattusante.utils.SyncWorker", ((Provider) syncWorker_AssistedFactoryProvider));
    }

    private HiltWorkerFactory hiltWorkerFactory() {
      return WorkerFactoryModule_ProvideFactoryFactory.provideFactory(mapOfStringAndProviderOfWorkerAssistedFactoryOf());
    }

    private MspInfoDao mspInfoDao() {
      return AppModule_ProvideMspInfoDaoFactory.provideMspInfoDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<BudakattuDatabase>(singletonCImpl, 2));
      this.provideFirestoreProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseFirestore>(singletonCImpl, 3));
      this.productRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<ProductRepository>(singletonCImpl, 1));
      this.preOrderRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<PreOrderRepository>(singletonCImpl, 4));
      this.supplyLogRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<SupplyLogRepository>(singletonCImpl, 5));
      this.syncWorker_AssistedFactoryProvider = SingleCheck.provider(new SwitchingProvider<SyncWorker_AssistedFactory>(singletonCImpl, 0));
      this.networkMonitorProvider = DoubleCheck.provider(new SwitchingProvider<NetworkMonitor>(singletonCImpl, 6));
      this.provideFirebaseAuthProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseAuth>(singletonCImpl, 7));
    }

    @Override
    public void injectBudakattuApp(BudakattuApp budakattuApp) {
      injectBudakattuApp2(budakattuApp);
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    @CanIgnoreReturnValue
    private BudakattuApp injectBudakattuApp2(BudakattuApp instance) {
      BudakattuApp_MembersInjector.injectWorkerFactory(instance, hiltWorkerFactory());
      return instance;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.budakattusante.utils.SyncWorker_AssistedFactory 
          return (T) new SyncWorker_AssistedFactory() {
            @Override
            public SyncWorker create(Context appContext, WorkerParameters workerParams) {
              return new SyncWorker(appContext, workerParams, singletonCImpl.productRepositoryProvider.get(), singletonCImpl.preOrderRepositoryProvider.get(), singletonCImpl.supplyLogRepositoryProvider.get());
            }
          };

          case 1: // com.budakattusante.data.repository.ProductRepository 
          return (T) new ProductRepository(singletonCImpl.productDao(), singletonCImpl.supplyLogDao(), singletonCImpl.provideFirestoreProvider.get());

          case 2: // com.budakattusante.data.local.BudakattuDatabase 
          return (T) AppModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 3: // com.google.firebase.firestore.FirebaseFirestore 
          return (T) AppModule_ProvideFirestoreFactory.provideFirestore();

          case 4: // com.budakattusante.data.repository.PreOrderRepository 
          return (T) new PreOrderRepository(singletonCImpl.preOrderDao(), singletonCImpl.productDao(), singletonCImpl.supplyLogDao(), singletonCImpl.provideFirestoreProvider.get());

          case 5: // com.budakattusante.data.repository.SupplyLogRepository 
          return (T) new SupplyLogRepository(singletonCImpl.supplyLogDao(), singletonCImpl.provideFirestoreProvider.get());

          case 6: // com.budakattusante.utils.NetworkMonitor 
          return (T) new NetworkMonitor(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 7: // com.google.firebase.auth.FirebaseAuth 
          return (T) AppModule_ProvideFirebaseAuthFactory.provideFirebaseAuth();

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
