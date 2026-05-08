package com.example.kashtakala.di;

import com.google.ai.client.generativeai.GenerativeModel;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideGeminiModelFactory implements Factory<GenerativeModel> {
  @Override
  public GenerativeModel get() {
    return provideGeminiModel();
  }

  public static AppModule_ProvideGeminiModelFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static GenerativeModel provideGeminiModel() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideGeminiModel());
  }

  private static final class InstanceHolder {
    private static final AppModule_ProvideGeminiModelFactory INSTANCE = new AppModule_ProvideGeminiModelFactory();
  }
}
