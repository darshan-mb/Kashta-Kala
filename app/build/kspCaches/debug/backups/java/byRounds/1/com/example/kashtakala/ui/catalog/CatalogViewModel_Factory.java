package com.example.kashtakala.ui.catalog;

import com.example.kashtakala.data.repository.DesignRepository;
import com.google.ai.client.generativeai.GenerativeModel;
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
public final class CatalogViewModel_Factory implements Factory<CatalogViewModel> {
  private final Provider<DesignRepository> repositoryProvider;

  private final Provider<GenerativeModel> geminiModelProvider;

  public CatalogViewModel_Factory(Provider<DesignRepository> repositoryProvider,
      Provider<GenerativeModel> geminiModelProvider) {
    this.repositoryProvider = repositoryProvider;
    this.geminiModelProvider = geminiModelProvider;
  }

  @Override
  public CatalogViewModel get() {
    return newInstance(repositoryProvider.get(), geminiModelProvider.get());
  }

  public static CatalogViewModel_Factory create(Provider<DesignRepository> repositoryProvider,
      Provider<GenerativeModel> geminiModelProvider) {
    return new CatalogViewModel_Factory(repositoryProvider, geminiModelProvider);
  }

  public static CatalogViewModel newInstance(DesignRepository repository,
      GenerativeModel geminiModel) {
    return new CatalogViewModel(repository, geminiModel);
  }
}
