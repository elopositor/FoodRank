package com.foodrankchallenge;

import com.foodrankchallenge.di.FirebaseModule;
import com.foodrankchallenge.di.RepositoryModule;
import com.foodrankchallenge.ui.screens.admin.AdminViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.auth.AuthViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.digestive.DigestiveDashboardViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.digestive.DigestiveStatsViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.digestive.LogBowelViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.digestive.LogGasViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.digestive.LogSymptomViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.evaluate.EvaluateMealViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.feed.FeedViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.history.UserHistoryViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.parameters.ParametersViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.parameters.UserParametersViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.profile.ProfileViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.rankings.RankingsViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.skin.SkinViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.stats.StatsViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.upload.UploadMealViewModel_HiltModules;
import com.foodrankchallenge.ui.screens.wellness.WellnessViewModel_HiltModules;
import dagger.Binds;
import dagger.Component;
import dagger.Module;
import dagger.Subcomponent;
import dagger.hilt.android.components.ActivityComponent;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.components.FragmentComponent;
import dagger.hilt.android.components.ServiceComponent;
import dagger.hilt.android.components.ViewComponent;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.components.ViewWithFragmentComponent;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.flags.HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.HiltViewModelFactory;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_DefaultViewModelFactories_ActivityModule;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_HiltViewModelFactory_ViewModelModule;
import dagger.hilt.android.internal.managers.ActivityComponentManager;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedLifecycleEntryPoint;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_LifecycleModule;
import dagger.hilt.android.internal.managers.HiltWrapper_SavedStateHandleModule;
import dagger.hilt.android.internal.managers.ServiceComponentManager;
import dagger.hilt.android.internal.managers.ViewComponentManager;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.HiltWrapper_ActivityModule;
import dagger.hilt.components.SingletonComponent;
import dagger.hilt.internal.GeneratedComponent;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes4.dex */
public final class FoodRankApp_HiltComponents {

    @Subcomponent(modules = {FragmentCBuilderModule.class, ViewCBuilderModule.class, HiltWrapper_ActivityModule.class, HiltWrapper_DefaultViewModelFactories_ActivityModule.class})
    public static abstract class ActivityC implements MainActivity_GeneratedInjector, ActivityComponent, DefaultViewModelFactories.ActivityEntryPoint, HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint, FragmentComponentManager.FragmentComponentBuilderEntryPoint, ViewComponentManager.ViewComponentBuilderEntryPoint, GeneratedComponent {

        @Subcomponent.Builder
        interface Builder extends ActivityComponentBuilder {
        }
    }

    @Module(subcomponents = {ActivityC.class})
    interface ActivityCBuilderModule {
        @Binds
        ActivityComponentBuilder bind(ActivityC.Builder builder);
    }

    @Subcomponent(modules = {AdminViewModel_HiltModules.KeyModule.class, AuthViewModel_HiltModules.KeyModule.class, DigestiveDashboardViewModel_HiltModules.KeyModule.class, DigestiveHistoryViewModel_HiltModules.KeyModule.class, DigestivePrivacyViewModel_HiltModules.KeyModule.class, DigestiveStatsViewModel_HiltModules.KeyModule.class, EvaluateMealViewModel_HiltModules.KeyModule.class, FeedViewModel_HiltModules.KeyModule.class, ActivityCBuilderModule.class, ViewModelCBuilderModule.class, HiltWrapper_ActivityRetainedComponentManager_LifecycleModule.class, HiltWrapper_SavedStateHandleModule.class, LogBowelViewModel_HiltModules.KeyModule.class, LogGasViewModel_HiltModules.KeyModule.class, LogSymptomViewModel_HiltModules.KeyModule.class, MealDetailViewModel_HiltModules.KeyModule.class, ParametersViewModel_HiltModules.KeyModule.class, PendingEvaluationsViewModel_HiltModules.KeyModule.class, ProfileViewModel_HiltModules.KeyModule.class, RankingsViewModel_HiltModules.KeyModule.class, SkinViewModel_HiltModules.KeyModule.class, StatsViewModel_HiltModules.KeyModule.class, UploadMealViewModel_HiltModules.KeyModule.class, UserHistoryViewModel_HiltModules.KeyModule.class, UserParametersViewModel_HiltModules.KeyModule.class, WellnessViewModel_HiltModules.KeyModule.class})
    public static abstract class ActivityRetainedC implements ActivityRetainedComponent, ActivityComponentManager.ActivityComponentBuilderEntryPoint, HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedLifecycleEntryPoint, GeneratedComponent {

        @Subcomponent.Builder
        interface Builder extends ActivityRetainedComponentBuilder {
        }
    }

    @Module(subcomponents = {ActivityRetainedC.class})
    interface ActivityRetainedCBuilderModule {
        @Binds
        ActivityRetainedComponentBuilder bind(ActivityRetainedC.Builder builder);
    }

    @Subcomponent(modules = {ViewWithFragmentCBuilderModule.class})
    public static abstract class FragmentC implements FragmentComponent, DefaultViewModelFactories.FragmentEntryPoint, ViewComponentManager.ViewWithFragmentComponentBuilderEntryPoint, GeneratedComponent {

        @Subcomponent.Builder
        interface Builder extends FragmentComponentBuilder {
        }
    }

    @Module(subcomponents = {FragmentC.class})
    interface FragmentCBuilderModule {
        @Binds
        FragmentComponentBuilder bind(FragmentC.Builder builder);
    }

    @Subcomponent
    public static abstract class ServiceC implements ServiceComponent, GeneratedComponent {

        @Subcomponent.Builder
        interface Builder extends ServiceComponentBuilder {
        }
    }

    @Module(subcomponents = {ServiceC.class})
    interface ServiceCBuilderModule {
        @Binds
        ServiceComponentBuilder bind(ServiceC.Builder builder);
    }

    @Component(modules = {ApplicationContextModule.class, FirebaseModule.class, ActivityRetainedCBuilderModule.class, ServiceCBuilderModule.class, HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule.class, RepositoryModule.class})
    @Singleton
    public static abstract class SingletonC implements FoodRankApp_GeneratedInjector, FragmentGetContextFix.FragmentGetContextFixEntryPoint, HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint, ServiceComponentManager.ServiceComponentBuilderEntryPoint, SingletonComponent, GeneratedComponent {
    }

    @Subcomponent
    public static abstract class ViewC implements ViewComponent, GeneratedComponent {

        @Subcomponent.Builder
        interface Builder extends ViewComponentBuilder {
        }
    }

    @Module(subcomponents = {ViewC.class})
    interface ViewCBuilderModule {
        @Binds
        ViewComponentBuilder bind(ViewC.Builder builder);
    }

    @Subcomponent(modules = {AdminViewModel_HiltModules.BindsModule.class, AuthViewModel_HiltModules.BindsModule.class, DigestiveDashboardViewModel_HiltModules.BindsModule.class, DigestiveHistoryViewModel_HiltModules.BindsModule.class, DigestivePrivacyViewModel_HiltModules.BindsModule.class, DigestiveStatsViewModel_HiltModules.BindsModule.class, EvaluateMealViewModel_HiltModules.BindsModule.class, FeedViewModel_HiltModules.BindsModule.class, HiltWrapper_HiltViewModelFactory_ViewModelModule.class, LogBowelViewModel_HiltModules.BindsModule.class, LogGasViewModel_HiltModules.BindsModule.class, LogSymptomViewModel_HiltModules.BindsModule.class, MealDetailViewModel_HiltModules.BindsModule.class, ParametersViewModel_HiltModules.BindsModule.class, PendingEvaluationsViewModel_HiltModules.BindsModule.class, ProfileViewModel_HiltModules.BindsModule.class, RankingsViewModel_HiltModules.BindsModule.class, SkinViewModel_HiltModules.BindsModule.class, StatsViewModel_HiltModules.BindsModule.class, UploadMealViewModel_HiltModules.BindsModule.class, UserHistoryViewModel_HiltModules.BindsModule.class, UserParametersViewModel_HiltModules.BindsModule.class, WellnessViewModel_HiltModules.BindsModule.class})
    public static abstract class ViewModelC implements ViewModelComponent, HiltViewModelFactory.ViewModelFactoriesEntryPoint, GeneratedComponent {

        @Subcomponent.Builder
        interface Builder extends ViewModelComponentBuilder {
        }
    }

    @Module(subcomponents = {ViewModelC.class})
    interface ViewModelCBuilderModule {
        @Binds
        ViewModelComponentBuilder bind(ViewModelC.Builder builder);
    }

    @Subcomponent
    public static abstract class ViewWithFragmentC implements ViewWithFragmentComponent, GeneratedComponent {

        @Subcomponent.Builder
        interface Builder extends ViewWithFragmentComponentBuilder {
        }
    }

    @Module(subcomponents = {ViewWithFragmentC.class})
    interface ViewWithFragmentCBuilderModule {
        @Binds
        ViewWithFragmentComponentBuilder bind(ViewWithFragmentC.Builder builder);
    }

    private FoodRankApp_HiltComponents() {
    }
}
