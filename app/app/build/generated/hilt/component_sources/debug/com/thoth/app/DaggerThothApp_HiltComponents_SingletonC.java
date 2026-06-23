package com.thoth.app;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.thoth.app.data.local.datastore.SessionDataStore;
import com.thoth.app.data.local.db.ThothDatabase;
import com.thoth.app.data.local.db.dao.BancoDao;
import com.thoth.app.data.local.db.dao.IndicadoresDao;
import com.thoth.app.data.local.db.dao.TransacaoDao;
import com.thoth.app.data.remote.api.AuthApi;
import com.thoth.app.data.remote.api.IndicadorApi;
import com.thoth.app.data.remote.api.InvestimentoApi;
import com.thoth.app.data.remote.api.ResumoApi;
import com.thoth.app.data.remote.api.SaldoApi;
import com.thoth.app.data.remote.api.TransacaoApi;
import com.thoth.app.data.remote.api.UsuarioApi;
import com.thoth.app.data.repository.AuthRepositoryImpl;
import com.thoth.app.data.repository.IndicadorRepositoryImpl;
import com.thoth.app.data.repository.InvestimentoRepositoryImpl;
import com.thoth.app.data.repository.SaldoRepositoryImpl;
import com.thoth.app.data.repository.TransacaoRepositoryImpl;
import com.thoth.app.data.repository.UsuarioRepositoryImpl;
import com.thoth.app.di.DataStoreModule_ProvideSessionDataStoreFactory;
import com.thoth.app.di.DatabaseModule_ProvideBancoDaoFactory;
import com.thoth.app.di.DatabaseModule_ProvideDatabaseFactory;
import com.thoth.app.di.DatabaseModule_ProvideIndicadoresDaoFactory;
import com.thoth.app.di.DatabaseModule_ProvideTransacaoDaoFactory;
import com.thoth.app.di.NetworkModule_ProvideAuthApiFactory;
import com.thoth.app.di.NetworkModule_ProvideAuthInterceptorFactory;
import com.thoth.app.di.NetworkModule_ProvideIndicadorApiFactory;
import com.thoth.app.di.NetworkModule_ProvideInvestimentoApiFactory;
import com.thoth.app.di.NetworkModule_ProvideOkHttpClientFactory;
import com.thoth.app.di.NetworkModule_ProvideResumoApiFactory;
import com.thoth.app.di.NetworkModule_ProvideRetrofitFactory;
import com.thoth.app.di.NetworkModule_ProvideSaldoApiFactory;
import com.thoth.app.di.NetworkModule_ProvideTransacaoApiFactory;
import com.thoth.app.di.NetworkModule_ProvideUsuarioApiFactory;
import com.thoth.app.domain.repository.IAuthRepository;
import com.thoth.app.domain.repository.IIndicadorRepository;
import com.thoth.app.domain.repository.IInvestimentoRepository;
import com.thoth.app.domain.repository.ISaldoRepository;
import com.thoth.app.domain.repository.ITransacaoRepository;
import com.thoth.app.domain.repository.IUsuarioRepository;
import com.thoth.app.presentation.auth.AuthViewModel;
import com.thoth.app.presentation.auth.AuthViewModel_HiltModules;
import com.thoth.app.presentation.chat.ChatViewModel;
import com.thoth.app.presentation.chat.ChatViewModel_HiltModules;
import com.thoth.app.presentation.graficos.GraficosViewModel;
import com.thoth.app.presentation.graficos.GraficosViewModel_HiltModules;
import com.thoth.app.presentation.perfil.PerfilViewModel;
import com.thoth.app.presentation.perfil.PerfilViewModel_HiltModules;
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
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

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
    "cast",
    "deprecation"
})
public final class DaggerThothApp_HiltComponents_SingletonC {
  private DaggerThothApp_HiltComponents_SingletonC() {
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

    public ThothApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements ThothApp_HiltComponents.ActivityRetainedC.Builder {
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
    public ThothApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements ThothApp_HiltComponents.ActivityC.Builder {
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
    public ThothApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements ThothApp_HiltComponents.FragmentC.Builder {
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
    public ThothApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements ThothApp_HiltComponents.ViewWithFragmentC.Builder {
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
    public ThothApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements ThothApp_HiltComponents.ViewC.Builder {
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
    public ThothApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements ThothApp_HiltComponents.ViewModelC.Builder {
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
    public ThothApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements ThothApp_HiltComponents.ServiceC.Builder {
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
    public ThothApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends ThothApp_HiltComponents.ViewWithFragmentC {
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

  private static final class FragmentCImpl extends ThothApp_HiltComponents.FragmentC {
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

  private static final class ViewCImpl extends ThothApp_HiltComponents.ViewC {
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

  private static final class ActivityCImpl extends ThothApp_HiltComponents.ActivityC {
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
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(4).put(LazyClassKeyProvider.com_thoth_app_presentation_auth_AuthViewModel, AuthViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_thoth_app_presentation_chat_ChatViewModel, ChatViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_thoth_app_presentation_graficos_GraficosViewModel, GraficosViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_thoth_app_presentation_perfil_PerfilViewModel, PerfilViewModel_HiltModules.KeyModule.provide()).build());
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
      static String com_thoth_app_presentation_chat_ChatViewModel = "com.thoth.app.presentation.chat.ChatViewModel";

      static String com_thoth_app_presentation_graficos_GraficosViewModel = "com.thoth.app.presentation.graficos.GraficosViewModel";

      static String com_thoth_app_presentation_perfil_PerfilViewModel = "com.thoth.app.presentation.perfil.PerfilViewModel";

      static String com_thoth_app_presentation_auth_AuthViewModel = "com.thoth.app.presentation.auth.AuthViewModel";

      @KeepFieldType
      ChatViewModel com_thoth_app_presentation_chat_ChatViewModel2;

      @KeepFieldType
      GraficosViewModel com_thoth_app_presentation_graficos_GraficosViewModel2;

      @KeepFieldType
      PerfilViewModel com_thoth_app_presentation_perfil_PerfilViewModel2;

      @KeepFieldType
      AuthViewModel com_thoth_app_presentation_auth_AuthViewModel2;
    }
  }

  private static final class ViewModelCImpl extends ThothApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AuthViewModel> authViewModelProvider;

    private Provider<ChatViewModel> chatViewModelProvider;

    private Provider<GraficosViewModel> graficosViewModelProvider;

    private Provider<PerfilViewModel> perfilViewModelProvider;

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
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.chatViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.graficosViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.perfilViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(4).put(LazyClassKeyProvider.com_thoth_app_presentation_auth_AuthViewModel, ((Provider) authViewModelProvider)).put(LazyClassKeyProvider.com_thoth_app_presentation_chat_ChatViewModel, ((Provider) chatViewModelProvider)).put(LazyClassKeyProvider.com_thoth_app_presentation_graficos_GraficosViewModel, ((Provider) graficosViewModelProvider)).put(LazyClassKeyProvider.com_thoth_app_presentation_perfil_PerfilViewModel, ((Provider) perfilViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_thoth_app_presentation_perfil_PerfilViewModel = "com.thoth.app.presentation.perfil.PerfilViewModel";

      static String com_thoth_app_presentation_chat_ChatViewModel = "com.thoth.app.presentation.chat.ChatViewModel";

      static String com_thoth_app_presentation_graficos_GraficosViewModel = "com.thoth.app.presentation.graficos.GraficosViewModel";

      static String com_thoth_app_presentation_auth_AuthViewModel = "com.thoth.app.presentation.auth.AuthViewModel";

      @KeepFieldType
      PerfilViewModel com_thoth_app_presentation_perfil_PerfilViewModel2;

      @KeepFieldType
      ChatViewModel com_thoth_app_presentation_chat_ChatViewModel2;

      @KeepFieldType
      GraficosViewModel com_thoth_app_presentation_graficos_GraficosViewModel2;

      @KeepFieldType
      AuthViewModel com_thoth_app_presentation_auth_AuthViewModel2;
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
          case 0: // com.thoth.app.presentation.auth.AuthViewModel 
          return (T) new AuthViewModel(singletonCImpl.bindAuthProvider.get(), singletonCImpl.provideSessionDataStoreProvider.get());

          case 1: // com.thoth.app.presentation.chat.ChatViewModel 
          return (T) new ChatViewModel(singletonCImpl.bindTransacaoProvider.get(), singletonCImpl.bindIndicadorProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 2: // com.thoth.app.presentation.graficos.GraficosViewModel 
          return (T) new GraficosViewModel(singletonCImpl.bindTransacaoProvider.get(), singletonCImpl.bindInvestimentoProvider.get(), singletonCImpl.bindSaldoProvider.get());

          case 3: // com.thoth.app.presentation.perfil.PerfilViewModel 
          return (T) new PerfilViewModel(singletonCImpl.bindUsuarioProvider.get(), singletonCImpl.bindSaldoProvider.get(), singletonCImpl.provideSessionDataStoreProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends ThothApp_HiltComponents.ActivityRetainedC {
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

  private static final class ServiceCImpl extends ThothApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends ThothApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<SessionDataStore> provideSessionDataStoreProvider;

    private Provider<Interceptor> provideAuthInterceptorProvider;

    private Provider<OkHttpClient> provideOkHttpClientProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<AuthApi> provideAuthApiProvider;

    private Provider<AuthRepositoryImpl> authRepositoryImplProvider;

    private Provider<IAuthRepository> bindAuthProvider;

    private Provider<TransacaoApi> provideTransacaoApiProvider;

    private Provider<ThothDatabase> provideDatabaseProvider;

    private Provider<TransacaoRepositoryImpl> transacaoRepositoryImplProvider;

    private Provider<ITransacaoRepository> bindTransacaoProvider;

    private Provider<IndicadorApi> provideIndicadorApiProvider;

    private Provider<IndicadorRepositoryImpl> indicadorRepositoryImplProvider;

    private Provider<IIndicadorRepository> bindIndicadorProvider;

    private Provider<InvestimentoApi> provideInvestimentoApiProvider;

    private Provider<InvestimentoRepositoryImpl> investimentoRepositoryImplProvider;

    private Provider<IInvestimentoRepository> bindInvestimentoProvider;

    private Provider<SaldoApi> provideSaldoApiProvider;

    private Provider<SaldoRepositoryImpl> saldoRepositoryImplProvider;

    private Provider<ISaldoRepository> bindSaldoProvider;

    private Provider<UsuarioApi> provideUsuarioApiProvider;

    private Provider<ResumoApi> provideResumoApiProvider;

    private Provider<UsuarioRepositoryImpl> usuarioRepositoryImplProvider;

    private Provider<IUsuarioRepository> bindUsuarioProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private TransacaoDao transacaoDao() {
      return DatabaseModule_ProvideTransacaoDaoFactory.provideTransacaoDao(provideDatabaseProvider.get());
    }

    private IndicadoresDao indicadoresDao() {
      return DatabaseModule_ProvideIndicadoresDaoFactory.provideIndicadoresDao(provideDatabaseProvider.get());
    }

    private BancoDao bancoDao() {
      return DatabaseModule_ProvideBancoDaoFactory.provideBancoDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideSessionDataStoreProvider = DoubleCheck.provider(new SwitchingProvider<SessionDataStore>(singletonCImpl, 5));
      this.provideAuthInterceptorProvider = DoubleCheck.provider(new SwitchingProvider<Interceptor>(singletonCImpl, 4));
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 3));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 2));
      this.provideAuthApiProvider = DoubleCheck.provider(new SwitchingProvider<AuthApi>(singletonCImpl, 1));
      this.authRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 0);
      this.bindAuthProvider = DoubleCheck.provider((Provider) authRepositoryImplProvider);
      this.provideTransacaoApiProvider = DoubleCheck.provider(new SwitchingProvider<TransacaoApi>(singletonCImpl, 7));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<ThothDatabase>(singletonCImpl, 8));
      this.transacaoRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 6);
      this.bindTransacaoProvider = DoubleCheck.provider((Provider) transacaoRepositoryImplProvider);
      this.provideIndicadorApiProvider = DoubleCheck.provider(new SwitchingProvider<IndicadorApi>(singletonCImpl, 10));
      this.indicadorRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 9);
      this.bindIndicadorProvider = DoubleCheck.provider((Provider) indicadorRepositoryImplProvider);
      this.provideInvestimentoApiProvider = DoubleCheck.provider(new SwitchingProvider<InvestimentoApi>(singletonCImpl, 12));
      this.investimentoRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 11);
      this.bindInvestimentoProvider = DoubleCheck.provider((Provider) investimentoRepositoryImplProvider);
      this.provideSaldoApiProvider = DoubleCheck.provider(new SwitchingProvider<SaldoApi>(singletonCImpl, 14));
      this.saldoRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 13);
      this.bindSaldoProvider = DoubleCheck.provider((Provider) saldoRepositoryImplProvider);
      this.provideUsuarioApiProvider = DoubleCheck.provider(new SwitchingProvider<UsuarioApi>(singletonCImpl, 16));
      this.provideResumoApiProvider = DoubleCheck.provider(new SwitchingProvider<ResumoApi>(singletonCImpl, 17));
      this.usuarioRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 15);
      this.bindUsuarioProvider = DoubleCheck.provider((Provider) usuarioRepositoryImplProvider);
    }

    @Override
    public void injectThothApp(ThothApp thothApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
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
          case 0: // com.thoth.app.data.repository.AuthRepositoryImpl 
          return (T) new AuthRepositoryImpl(singletonCImpl.provideAuthApiProvider.get(), singletonCImpl.provideSessionDataStoreProvider.get());

          case 1: // com.thoth.app.data.remote.api.AuthApi 
          return (T) NetworkModule_ProvideAuthApiFactory.provideAuthApi(singletonCImpl.provideRetrofitProvider.get());

          case 2: // retrofit2.Retrofit 
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get());

          case 3: // okhttp3.OkHttpClient 
          return (T) NetworkModule_ProvideOkHttpClientFactory.provideOkHttpClient(singletonCImpl.provideAuthInterceptorProvider.get());

          case 4: // okhttp3.Interceptor 
          return (T) NetworkModule_ProvideAuthInterceptorFactory.provideAuthInterceptor(singletonCImpl.provideSessionDataStoreProvider.get());

          case 5: // com.thoth.app.data.local.datastore.SessionDataStore 
          return (T) DataStoreModule_ProvideSessionDataStoreFactory.provideSessionDataStore(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 6: // com.thoth.app.data.repository.TransacaoRepositoryImpl 
          return (T) new TransacaoRepositoryImpl(singletonCImpl.provideTransacaoApiProvider.get(), singletonCImpl.transacaoDao());

          case 7: // com.thoth.app.data.remote.api.TransacaoApi 
          return (T) NetworkModule_ProvideTransacaoApiFactory.provideTransacaoApi(singletonCImpl.provideRetrofitProvider.get());

          case 8: // com.thoth.app.data.local.db.ThothDatabase 
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 9: // com.thoth.app.data.repository.IndicadorRepositoryImpl 
          return (T) new IndicadorRepositoryImpl(singletonCImpl.provideIndicadorApiProvider.get(), singletonCImpl.indicadoresDao());

          case 10: // com.thoth.app.data.remote.api.IndicadorApi 
          return (T) NetworkModule_ProvideIndicadorApiFactory.provideIndicadorApi(singletonCImpl.provideRetrofitProvider.get());

          case 11: // com.thoth.app.data.repository.InvestimentoRepositoryImpl 
          return (T) new InvestimentoRepositoryImpl(singletonCImpl.provideInvestimentoApiProvider.get());

          case 12: // com.thoth.app.data.remote.api.InvestimentoApi 
          return (T) NetworkModule_ProvideInvestimentoApiFactory.provideInvestimentoApi(singletonCImpl.provideRetrofitProvider.get());

          case 13: // com.thoth.app.data.repository.SaldoRepositoryImpl 
          return (T) new SaldoRepositoryImpl(singletonCImpl.provideSaldoApiProvider.get());

          case 14: // com.thoth.app.data.remote.api.SaldoApi 
          return (T) NetworkModule_ProvideSaldoApiFactory.provideSaldoApi(singletonCImpl.provideRetrofitProvider.get());

          case 15: // com.thoth.app.data.repository.UsuarioRepositoryImpl 
          return (T) new UsuarioRepositoryImpl(singletonCImpl.provideUsuarioApiProvider.get(), singletonCImpl.provideResumoApiProvider.get(), singletonCImpl.bancoDao());

          case 16: // com.thoth.app.data.remote.api.UsuarioApi 
          return (T) NetworkModule_ProvideUsuarioApiFactory.provideUsuarioApi(singletonCImpl.provideRetrofitProvider.get());

          case 17: // com.thoth.app.data.remote.api.ResumoApi 
          return (T) NetworkModule_ProvideResumoApiFactory.provideResumoApi(singletonCImpl.provideRetrofitProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
