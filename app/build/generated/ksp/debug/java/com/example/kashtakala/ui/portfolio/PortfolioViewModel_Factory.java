package com.example.kashtakala.ui.portfolio;

import com.example.kashtakala.data.local.dao.PortfolioDao;
import com.example.kashtakala.util.CompressImageUseCase;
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
public final class PortfolioViewModel_Factory implements Factory<PortfolioViewModel> {
  private final Provider<PortfolioDao> portfolioDaoProvider;

  private final Provider<CompressImageUseCase> compressImageUseCaseProvider;

  private final Provider<GenerativeModel> geminiModelProvider;

  public PortfolioViewModel_Factory(Provider<PortfolioDao> portfolioDaoProvider,
      Provider<CompressImageUseCase> compressImageUseCaseProvider,
      Provider<GenerativeModel> geminiModelProvider) {
    this.portfolioDaoProvider = portfolioDaoProvider;
    this.compressImageUseCaseProvider = compressImageUseCaseProvider;
    this.geminiModelProvider = geminiModelProvider;
  }

  @Override
  public PortfolioViewModel get() {
    return newInstance(portfolioDaoProvider.get(), compressImageUseCaseProvider.get(), geminiModelProvider.get());
  }

  public static PortfolioViewModel_Factory create(Provider<PortfolioDao> portfolioDaoProvider,
      Provider<CompressImageUseCase> compressImageUseCaseProvider,
      Provider<GenerativeModel> geminiModelProvider) {
    return new PortfolioViewModel_Factory(portfolioDaoProvider, compressImageUseCaseProvider, geminiModelProvider);
  }

  public static PortfolioViewModel newInstance(PortfolioDao portfolioDao,
      CompressImageUseCase compressImageUseCase, GenerativeModel geminiModel) {
    return new PortfolioViewModel(portfolioDao, compressImageUseCase, geminiModel);
  }
}
