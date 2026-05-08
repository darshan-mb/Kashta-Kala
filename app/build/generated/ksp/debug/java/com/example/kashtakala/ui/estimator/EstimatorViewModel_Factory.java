package com.example.kashtakala.ui.estimator;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class EstimatorViewModel_Factory implements Factory<EstimatorViewModel> {
  @Override
  public EstimatorViewModel get() {
    return newInstance();
  }

  public static EstimatorViewModel_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static EstimatorViewModel newInstance() {
    return new EstimatorViewModel();
  }

  private static final class InstanceHolder {
    private static final EstimatorViewModel_Factory INSTANCE = new EstimatorViewModel_Factory();
  }
}
