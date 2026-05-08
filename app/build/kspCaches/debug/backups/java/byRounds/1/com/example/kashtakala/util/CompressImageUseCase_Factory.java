package com.example.kashtakala.util;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class CompressImageUseCase_Factory implements Factory<CompressImageUseCase> {
  @Override
  public CompressImageUseCase get() {
    return newInstance();
  }

  public static CompressImageUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CompressImageUseCase newInstance() {
    return new CompressImageUseCase();
  }

  private static final class InstanceHolder {
    private static final CompressImageUseCase_Factory INSTANCE = new CompressImageUseCase_Factory();
  }
}
