package com.example.kashtakala.data.repository;

import com.example.kashtakala.data.local.dao.DesignDao;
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
public final class DesignRepository_Factory implements Factory<DesignRepository> {
  private final Provider<DesignDao> designDaoProvider;

  private final Provider<GenerativeModel> geminiModelProvider;

  public DesignRepository_Factory(Provider<DesignDao> designDaoProvider,
      Provider<GenerativeModel> geminiModelProvider) {
    this.designDaoProvider = designDaoProvider;
    this.geminiModelProvider = geminiModelProvider;
  }

  @Override
  public DesignRepository get() {
    return newInstance(designDaoProvider.get(), geminiModelProvider.get());
  }

  public static DesignRepository_Factory create(Provider<DesignDao> designDaoProvider,
      Provider<GenerativeModel> geminiModelProvider) {
    return new DesignRepository_Factory(designDaoProvider, geminiModelProvider);
  }

  public static DesignRepository newInstance(DesignDao designDao, GenerativeModel geminiModel) {
    return new DesignRepository(designDao, geminiModel);
  }
}
