package com.example.kashtakala.ui.quotes;

import com.example.kashtakala.data.local.dao.QuoteDao;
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
public final class QuoteViewModel_Factory implements Factory<QuoteViewModel> {
  private final Provider<QuoteDao> quoteDaoProvider;

  private final Provider<GenerativeModel> geminiModelProvider;

  public QuoteViewModel_Factory(Provider<QuoteDao> quoteDaoProvider,
      Provider<GenerativeModel> geminiModelProvider) {
    this.quoteDaoProvider = quoteDaoProvider;
    this.geminiModelProvider = geminiModelProvider;
  }

  @Override
  public QuoteViewModel get() {
    return newInstance(quoteDaoProvider.get(), geminiModelProvider.get());
  }

  public static QuoteViewModel_Factory create(Provider<QuoteDao> quoteDaoProvider,
      Provider<GenerativeModel> geminiModelProvider) {
    return new QuoteViewModel_Factory(quoteDaoProvider, geminiModelProvider);
  }

  public static QuoteViewModel newInstance(QuoteDao quoteDao, GenerativeModel geminiModel) {
    return new QuoteViewModel(quoteDao, geminiModel);
  }
}
