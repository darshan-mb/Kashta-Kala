package com.example.kashtakala.di;

import com.example.kashtakala.data.local.KashtaKalaDatabase;
import com.example.kashtakala.data.local.dao.DesignDao;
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
public final class AppModule_ProvideDesignDaoFactory implements Factory<DesignDao> {
  private final Provider<KashtaKalaDatabase> dbProvider;

  public AppModule_ProvideDesignDaoFactory(Provider<KashtaKalaDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public DesignDao get() {
    return provideDesignDao(dbProvider.get());
  }

  public static AppModule_ProvideDesignDaoFactory create(Provider<KashtaKalaDatabase> dbProvider) {
    return new AppModule_ProvideDesignDaoFactory(dbProvider);
  }

  public static DesignDao provideDesignDao(KashtaKalaDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideDesignDao(db));
  }
}
