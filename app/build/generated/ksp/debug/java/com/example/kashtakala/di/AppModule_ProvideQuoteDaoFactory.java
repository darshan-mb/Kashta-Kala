package com.example.kashtakala.di;

import com.example.kashtakala.data.local.KashtaKalaDatabase;
import com.example.kashtakala.data.local.dao.QuoteDao;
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
public final class AppModule_ProvideQuoteDaoFactory implements Factory<QuoteDao> {
  private final Provider<KashtaKalaDatabase> dbProvider;

  public AppModule_ProvideQuoteDaoFactory(Provider<KashtaKalaDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public QuoteDao get() {
    return provideQuoteDao(dbProvider.get());
  }

  public static AppModule_ProvideQuoteDaoFactory create(Provider<KashtaKalaDatabase> dbProvider) {
    return new AppModule_ProvideQuoteDaoFactory(dbProvider);
  }

  public static QuoteDao provideQuoteDao(KashtaKalaDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideQuoteDao(db));
  }
}
