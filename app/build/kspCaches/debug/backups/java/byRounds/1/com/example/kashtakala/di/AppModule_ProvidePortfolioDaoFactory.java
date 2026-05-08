package com.example.kashtakala.di;

import com.example.kashtakala.data.local.KashtaKalaDatabase;
import com.example.kashtakala.data.local.dao.PortfolioDao;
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
public final class AppModule_ProvidePortfolioDaoFactory implements Factory<PortfolioDao> {
  private final Provider<KashtaKalaDatabase> dbProvider;

  public AppModule_ProvidePortfolioDaoFactory(Provider<KashtaKalaDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public PortfolioDao get() {
    return providePortfolioDao(dbProvider.get());
  }

  public static AppModule_ProvidePortfolioDaoFactory create(
      Provider<KashtaKalaDatabase> dbProvider) {
    return new AppModule_ProvidePortfolioDaoFactory(dbProvider);
  }

  public static PortfolioDao providePortfolioDao(KashtaKalaDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providePortfolioDao(db));
  }
}
