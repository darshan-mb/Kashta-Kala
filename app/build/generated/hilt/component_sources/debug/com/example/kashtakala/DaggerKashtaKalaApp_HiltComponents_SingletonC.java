package com.example.kashtakala;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.example.kashtakala.data.local.KashtaKalaDatabase;
import com.example.kashtakala.data.local.UserPreferences;
import com.example.kashtakala.data.local.dao.DesignDao;
import com.example.kashtakala.data.local.dao.PortfolioDao;
import com.example.kashtakala.data.local.dao.QuoteDao;
import com.example.kashtakala.data.repository.DesignRepository;
import com.example.kashtakala.data.repository.GeminiRepository;
import com.example.kashtakala.di.AppModule_ProvideDatabaseFactory;
import com.example.kashtakala.di.AppModule_ProvideDesignDaoFactory;
import com.example.kashtakala.di.AppModule_ProvideGeminiModelFactory;
import com.example.kashtakala.di.AppModule_ProvidePortfolioDaoFactory;
import com.example.kashtakala.di.AppModule_ProvideQuoteDaoFactory;
import com.example.kashtakala.ui.catalog.CatalogViewModel;
import com.example.kashtakala.ui.catalog.CatalogViewModel_HiltModules;
import com.example.kashtakala.ui.chat.AIChatViewModel;
import com.example.kashtakala.ui.chat.AIChatViewModel_HiltModules;
import com.example.kashtakala.ui.estimator.EstimatorViewModel;
import com.example.kashtakala.ui.estimator.EstimatorViewModel_HiltModules;
import com.example.kashtakala.ui.onboarding.OnboardingViewModel;
import com.example.kashtakala.ui.onboarding.OnboardingViewModel_HiltModules;
import com.example.kashtakala.ui.portfolio.PortfolioViewModel;
import com.example.kashtakala.ui.portfolio.PortfolioViewModel_HiltModules;
import com.example.kashtakala.ui.profile.ProfileViewModel;
import com.example.kashtakala.ui.profile.ProfileViewModel_HiltModules;
import com.example.kashtakala.ui.quotes.QuoteViewModel;
import com.example.kashtakala.ui.quotes.QuoteViewModel_HiltModules;
import com.example.kashtakala.util.CompressImageUseCase;
import com.google.ai.client.generativeai.GenerativeModel;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerKashtaKalaApp_HiltComponents_SingletonC {
  private DaggerKashtaKalaApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public KashtaKalaApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements KashtaKalaApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public KashtaKalaApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements KashtaKalaApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public KashtaKalaApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements KashtaKalaApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public KashtaKalaApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements KashtaKalaApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public KashtaKalaApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements KashtaKalaApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public KashtaKalaApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements KashtaKalaApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public KashtaKalaApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements KashtaKalaApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public KashtaKalaApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends KashtaKalaApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends KashtaKalaApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends KashtaKalaApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends KashtaKalaApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>builderWithExpectedSize(7).put(LazyClassKeyProvider.com_example_kashtakala_ui_chat_AIChatViewModel, AIChatViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_kashtakala_ui_catalog_CatalogViewModel, CatalogViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_kashtakala_ui_estimator_EstimatorViewModel, EstimatorViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_kashtakala_ui_onboarding_OnboardingViewModel, OnboardingViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_kashtakala_ui_portfolio_PortfolioViewModel, PortfolioViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_kashtakala_ui_profile_ProfileViewModel, ProfileViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_kashtakala_ui_quotes_QuoteViewModel, QuoteViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_example_kashtakala_ui_profile_ProfileViewModel = "com.example.kashtakala.ui.profile.ProfileViewModel";

      static String com_example_kashtakala_ui_estimator_EstimatorViewModel = "com.example.kashtakala.ui.estimator.EstimatorViewModel";

      static String com_example_kashtakala_ui_portfolio_PortfolioViewModel = "com.example.kashtakala.ui.portfolio.PortfolioViewModel";

      static String com_example_kashtakala_ui_onboarding_OnboardingViewModel = "com.example.kashtakala.ui.onboarding.OnboardingViewModel";

      static String com_example_kashtakala_ui_chat_AIChatViewModel = "com.example.kashtakala.ui.chat.AIChatViewModel";

      static String com_example_kashtakala_ui_catalog_CatalogViewModel = "com.example.kashtakala.ui.catalog.CatalogViewModel";

      static String com_example_kashtakala_ui_quotes_QuoteViewModel = "com.example.kashtakala.ui.quotes.QuoteViewModel";

      @KeepFieldType
      ProfileViewModel com_example_kashtakala_ui_profile_ProfileViewModel2;

      @KeepFieldType
      EstimatorViewModel com_example_kashtakala_ui_estimator_EstimatorViewModel2;

      @KeepFieldType
      PortfolioViewModel com_example_kashtakala_ui_portfolio_PortfolioViewModel2;

      @KeepFieldType
      OnboardingViewModel com_example_kashtakala_ui_onboarding_OnboardingViewModel2;

      @KeepFieldType
      AIChatViewModel com_example_kashtakala_ui_chat_AIChatViewModel2;

      @KeepFieldType
      CatalogViewModel com_example_kashtakala_ui_catalog_CatalogViewModel2;

      @KeepFieldType
      QuoteViewModel com_example_kashtakala_ui_quotes_QuoteViewModel2;
    }
  }

  private static final class ViewModelCImpl extends KashtaKalaApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AIChatViewModel> aIChatViewModelProvider;

    private Provider<CatalogViewModel> catalogViewModelProvider;

    private Provider<EstimatorViewModel> estimatorViewModelProvider;

    private Provider<OnboardingViewModel> onboardingViewModelProvider;

    private Provider<PortfolioViewModel> portfolioViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider;

    private Provider<QuoteViewModel> quoteViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.aIChatViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.catalogViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.estimatorViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.onboardingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.portfolioViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.quoteViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(7).put(LazyClassKeyProvider.com_example_kashtakala_ui_chat_AIChatViewModel, ((Provider) aIChatViewModelProvider)).put(LazyClassKeyProvider.com_example_kashtakala_ui_catalog_CatalogViewModel, ((Provider) catalogViewModelProvider)).put(LazyClassKeyProvider.com_example_kashtakala_ui_estimator_EstimatorViewModel, ((Provider) estimatorViewModelProvider)).put(LazyClassKeyProvider.com_example_kashtakala_ui_onboarding_OnboardingViewModel, ((Provider) onboardingViewModelProvider)).put(LazyClassKeyProvider.com_example_kashtakala_ui_portfolio_PortfolioViewModel, ((Provider) portfolioViewModelProvider)).put(LazyClassKeyProvider.com_example_kashtakala_ui_profile_ProfileViewModel, ((Provider) profileViewModelProvider)).put(LazyClassKeyProvider.com_example_kashtakala_ui_quotes_QuoteViewModel, ((Provider) quoteViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_example_kashtakala_ui_estimator_EstimatorViewModel = "com.example.kashtakala.ui.estimator.EstimatorViewModel";

      static String com_example_kashtakala_ui_quotes_QuoteViewModel = "com.example.kashtakala.ui.quotes.QuoteViewModel";

      static String com_example_kashtakala_ui_chat_AIChatViewModel = "com.example.kashtakala.ui.chat.AIChatViewModel";

      static String com_example_kashtakala_ui_profile_ProfileViewModel = "com.example.kashtakala.ui.profile.ProfileViewModel";

      static String com_example_kashtakala_ui_catalog_CatalogViewModel = "com.example.kashtakala.ui.catalog.CatalogViewModel";

      static String com_example_kashtakala_ui_onboarding_OnboardingViewModel = "com.example.kashtakala.ui.onboarding.OnboardingViewModel";

      static String com_example_kashtakala_ui_portfolio_PortfolioViewModel = "com.example.kashtakala.ui.portfolio.PortfolioViewModel";

      @KeepFieldType
      EstimatorViewModel com_example_kashtakala_ui_estimator_EstimatorViewModel2;

      @KeepFieldType
      QuoteViewModel com_example_kashtakala_ui_quotes_QuoteViewModel2;

      @KeepFieldType
      AIChatViewModel com_example_kashtakala_ui_chat_AIChatViewModel2;

      @KeepFieldType
      ProfileViewModel com_example_kashtakala_ui_profile_ProfileViewModel2;

      @KeepFieldType
      CatalogViewModel com_example_kashtakala_ui_catalog_CatalogViewModel2;

      @KeepFieldType
      OnboardingViewModel com_example_kashtakala_ui_onboarding_OnboardingViewModel2;

      @KeepFieldType
      PortfolioViewModel com_example_kashtakala_ui_portfolio_PortfolioViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.example.kashtakala.ui.chat.AIChatViewModel 
          return (T) new AIChatViewModel(singletonCImpl.geminiRepositoryProvider.get());

          case 1: // com.example.kashtakala.ui.catalog.CatalogViewModel 
          return (T) new CatalogViewModel(singletonCImpl.designRepositoryProvider.get(), singletonCImpl.provideGeminiModelProvider.get());

          case 2: // com.example.kashtakala.ui.estimator.EstimatorViewModel 
          return (T) new EstimatorViewModel();

          case 3: // com.example.kashtakala.ui.onboarding.OnboardingViewModel 
          return (T) new OnboardingViewModel(singletonCImpl.userPreferencesProvider.get());

          case 4: // com.example.kashtakala.ui.portfolio.PortfolioViewModel 
          return (T) new PortfolioViewModel(singletonCImpl.portfolioDao(), singletonCImpl.compressImageUseCaseProvider.get(), singletonCImpl.provideGeminiModelProvider.get());

          case 5: // com.example.kashtakala.ui.profile.ProfileViewModel 
          return (T) new ProfileViewModel(singletonCImpl.userPreferencesProvider.get());

          case 6: // com.example.kashtakala.ui.quotes.QuoteViewModel 
          return (T) new QuoteViewModel(singletonCImpl.quoteDao(), singletonCImpl.provideGeminiModelProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends KashtaKalaApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends KashtaKalaApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends KashtaKalaApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<GenerativeModel> provideGeminiModelProvider;

    private Provider<GeminiRepository> geminiRepositoryProvider;

    private Provider<KashtaKalaDatabase> provideDatabaseProvider;

    private Provider<DesignRepository> designRepositoryProvider;

    private Provider<UserPreferences> userPreferencesProvider;

    private Provider<CompressImageUseCase> compressImageUseCaseProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private DesignDao designDao() {
      return AppModule_ProvideDesignDaoFactory.provideDesignDao(provideDatabaseProvider.get());
    }

    private PortfolioDao portfolioDao() {
      return AppModule_ProvidePortfolioDaoFactory.providePortfolioDao(provideDatabaseProvider.get());
    }

    private QuoteDao quoteDao() {
      return AppModule_ProvideQuoteDaoFactory.provideQuoteDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideGeminiModelProvider = DoubleCheck.provider(new SwitchingProvider<GenerativeModel>(singletonCImpl, 1));
      this.geminiRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<GeminiRepository>(singletonCImpl, 0));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<KashtaKalaDatabase>(singletonCImpl, 3));
      this.designRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<DesignRepository>(singletonCImpl, 2));
      this.userPreferencesProvider = DoubleCheck.provider(new SwitchingProvider<UserPreferences>(singletonCImpl, 4));
      this.compressImageUseCaseProvider = DoubleCheck.provider(new SwitchingProvider<CompressImageUseCase>(singletonCImpl, 5));
    }

    @Override
    public void injectKashtaKalaApp(KashtaKalaApp kashtaKalaApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.example.kashtakala.data.repository.GeminiRepository 
          return (T) new GeminiRepository(singletonCImpl.provideGeminiModelProvider.get());

          case 1: // com.google.ai.client.generativeai.GenerativeModel 
          return (T) AppModule_ProvideGeminiModelFactory.provideGeminiModel();

          case 2: // com.example.kashtakala.data.repository.DesignRepository 
          return (T) new DesignRepository(singletonCImpl.designDao(), singletonCImpl.provideGeminiModelProvider.get());

          case 3: // com.example.kashtakala.data.local.KashtaKalaDatabase 
          return (T) AppModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 4: // com.example.kashtakala.data.local.UserPreferences 
          return (T) new UserPreferences(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 5: // com.example.kashtakala.util.CompressImageUseCase 
          return (T) new CompressImageUseCase();

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
