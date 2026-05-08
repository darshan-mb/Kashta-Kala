package com.example.kashtakala.data.repository;

import com.google.ai.client.generativeai.GenerativeModel;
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
public final class GeminiRepository_Factory implements Factory<GeminiRepository> {
  private final Provider<GenerativeModel> geminiModelProvider;

  public GeminiRepository_Factory(Provider<GenerativeModel> geminiModelProvider) {
    this.geminiModelProvider = geminiModelProvider;
  }

  @Override
  public GeminiRepository get() {
    return newInstance(geminiModelProvider.get());
  }

  public static GeminiRepository_Factory create(Provider<GenerativeModel> geminiModelProvider) {
    return new GeminiRepository_Factory(geminiModelProvider);
  }

  public static GeminiRepository newInstance(GenerativeModel geminiModel) {
    return new GeminiRepository(geminiModel);
  }
}
