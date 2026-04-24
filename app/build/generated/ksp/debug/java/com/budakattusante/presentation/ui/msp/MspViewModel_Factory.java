package com.budakattusante.presentation.ui.msp;

import com.budakattusante.data.local.dao.MspInfoDao;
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
public final class MspViewModel_Factory implements Factory<MspViewModel> {
  private final Provider<MspInfoDao> mspInfoDaoProvider;

  public MspViewModel_Factory(Provider<MspInfoDao> mspInfoDaoProvider) {
    this.mspInfoDaoProvider = mspInfoDaoProvider;
  }

  @Override
  public MspViewModel get() {
    return newInstance(mspInfoDaoProvider.get());
  }

  public static MspViewModel_Factory create(Provider<MspInfoDao> mspInfoDaoProvider) {
    return new MspViewModel_Factory(mspInfoDaoProvider);
  }

  public static MspViewModel newInstance(MspInfoDao mspInfoDao) {
    return new MspViewModel(mspInfoDao);
  }
}
