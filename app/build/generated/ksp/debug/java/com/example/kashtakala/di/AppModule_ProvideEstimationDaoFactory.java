package com.example.kashtakala.di;

import com.example.kashtakala.data.local.KashtaKalaDatabase;
import com.example.kashtakala.data.local.dao.EstimationDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideEstimationDaoFactory implements Factory<EstimationDao> {
  private final Provider<KashtaKalaDatabase> dbProvider;

  public AppModule_ProvideEstimationDaoFactory(Provider<KashtaKalaDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public EstimationDao get() {
    return provideEstimationDao(dbProvider.get());
  }

  public static AppModule_ProvideEstimationDaoFactory create(
      Provider<KashtaKalaDatabase> dbProvider) {
    return new AppModule_ProvideEstimationDaoFactory(dbProvider);
  }

  public static EstimationDao provideEstimationDao(KashtaKalaDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideEstimationDao(db));
  }
}
