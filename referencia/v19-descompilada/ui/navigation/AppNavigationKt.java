package com.foodrankchallenge.ui.navigation;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.core.view.PointerIconCompat;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.Navigator;
import androidx.navigation.PopUpToBuilder;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import androidx.navigation.compose.NavHostKt;
import com.foodrankchallenge.ui.components.FoodRankBottomBarKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0002\u0010\u0006\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007²\u0006\f\u0010\b\u001a\u0004\u0018\u00010\tX\u008a\u0084\u0002"}, d2 = {"bottomNavScreens", "", "", "AppNavigation", "", "startDestination", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "app_debug", "navBackStackEntry", "Landroidx/navigation/NavBackStackEntry;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AppNavigationKt {
    private static final Set<String> bottomNavScreens = SetsKt.setOf((Object[]) new String[]{Screen.Feed.INSTANCE.getRoute(), Screen.Rankings.INSTANCE.getRoute(), Screen.Wellness.INSTANCE.getRoute(), Screen.Skin.INSTANCE.getRoute(), Screen.DigestiveDashboard.INSTANCE.getRoute(), Screen.Profile.INSTANCE.getRoute()});

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppNavigation.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ NavDestination $currentDestination;
        final /* synthetic */ NavHostController $navController;
        final /* synthetic */ boolean $showBottomBar;

        AnonymousClass1(boolean z, NavDestination navDestination, NavHostController navHostController) {
            this.$showBottomBar = z;
            this.$currentDestination = navDestination;
            this.$navController = navHostController;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(final NavHostController navHostController, Screen screen) {
            Intrinsics.checkNotNullParameter(screen, "screen");
            navHostController.navigate(screen.getRoute(), new Function1() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppNavigationKt.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(navHostController, (NavOptionsBuilder) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(NavHostController navHostController, NavOptionsBuilder navigate) {
            Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
            navigate.popUpTo(NavGraph.INSTANCE.findStartDestination(navHostController.getGraph()).getId(), new Function1() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppNavigationKt.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1$lambda$0((PopUpToBuilder) obj);
                }
            });
            navigate.setLaunchSingleTop(true);
            navigate.setRestoreState(true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(PopUpToBuilder popUpTo) {
            Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
            popUpTo.setSaveState(true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C60@2840L385,58@2727L516:AppNavigation.kt#hhglkc");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1247008384, i, -1, "com.foodrankchallenge.ui.navigation.AppNavigation.<anonymous> (AppNavigation.kt:57)");
            }
            if (this.$showBottomBar) {
                NavDestination navDestination = this.$currentDestination;
                composer.startReplaceGroup(-525406221);
                ComposerKt.sourceInformation(composer, "CC(remember):AppNavigation.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(this.$navController);
                final NavHostController navHostController = this.$navController;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return AppNavigationKt.AnonymousClass1.invoke$lambda$3$lambda$2(navHostController, (Screen) obj2);
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composer.endReplaceGroup();
                FoodRankBottomBarKt.FoodRankBottomBar(navDestination, (Function1) obj, composer, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppNavigation.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ NavHostController $navController;
        final /* synthetic */ String $startDestination;

        AnonymousClass2(NavHostController navHostController, String str) {
            this.$navController = navHostController;
            this.$startDestination = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(NavHostController navHostController, NavGraphBuilder NavHost) {
            Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
            NavGraphBuilderKt.composable$default(NavHost, Screen.Login.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-2061596793, true, new AppNavigationKt$AppNavigation$2$1$1$1(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.Feed.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(1980172144, true, new AppNavigationKt$AppNavigation$2$1$1$2(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.Rankings.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(1552902415, true, new AppNavigationKt$AppNavigation$2$1$1$3(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.Wellness.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableSingletons$AppNavigationKt.INSTANCE.m7178getLambda1$app_debug(), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.Skin.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableSingletons$AppNavigationKt.INSTANCE.m7179getLambda2$app_debug(), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.Profile.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(271093228, true, new AppNavigationKt$AppNavigation$2$1$1$4(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.UploadMeal.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-156176501, true, new AppNavigationKt$AppNavigation$2$1$1$5(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.PendingEvaluations.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-583446230, true, new AppNavigationKt$AppNavigation$2$1$1$6(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.EvaluateMeal.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-1010715959, true, new AppNavigationKt$AppNavigation$2$1$1$7(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.MealDetail.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-1437985688, true, new AppNavigationKt$AppNavigation$2$1$1$8(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.UserHistory.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(273667068, true, new AppNavigationKt$AppNavigation$2$1$1$9(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.Parameters.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-153602661, true, new AppNavigationKt$AppNavigation$2$1$1$10(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.UserParameters.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-580872390, true, new AppNavigationKt$AppNavigation$2$1$1$11(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.DigestiveDashboard.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-1008142119, true, new AppNavigationKt$AppNavigation$2$1$1$12(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.DigestiveHistory.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-1435411848, true, new AppNavigationKt$AppNavigation$2$1$1$13(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.DigestiveStats.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-1862681577, true, new AppNavigationKt$AppNavigation$2$1$1$14(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.DigestivePrivacy.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(2005015990, true, new AppNavigationKt$AppNavigation$2$1$1$15(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.LogSymptom.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(1577746261, true, new AppNavigationKt$AppNavigation$2$1$1$16(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.LogBowel.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(1150476532, true, new AppNavigationKt$AppNavigation$2$1$1$17(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.LogGas.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(723206803, true, new AppNavigationKt$AppNavigation$2$1$1$18(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.Stats.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-86792643, true, new AppNavigationKt$AppNavigation$2$1$1$19(navHostController)), 254, null);
            NavGraphBuilderKt.composable$default(NavHost, Screen.Admin.INSTANCE.getRoute(), null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-514062372, true, new AppNavigationKt$AppNavigation$2$1$1$20(navHostController)), 254, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) throws Throwable {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues innerPadding, Composer composer, int i) throws Throwable {
            Object obj;
            Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
            ComposerKt.sourceInformation(composer, "C77@3465L6638,73@3300L6803:AppNavigation.kt#hhglkc");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= composer.changed(innerPadding) ? 4 : 2;
            }
            int i3 = i2;
            if ((i3 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(630768074, i3, -1, "com.foodrankchallenge.ui.navigation.AppNavigation.<anonymous> (AppNavigation.kt:73)");
            }
            NavHostController navHostController = this.$navController;
            String str = this.$startDestination;
            Modifier modifierPadding = PaddingKt.padding(Modifier.INSTANCE, innerPadding);
            composer.startReplaceGroup(-525379968);
            ComposerKt.sourceInformation(composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(this.$navController);
            final NavHostController navHostController2 = this.$navController;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AppNavigationKt.AnonymousClass2.invoke$lambda$1$lambda$0(navHostController2, (NavGraphBuilder) obj2);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            NavHostKt.NavHost(navHostController, str, modifierPadding, null, null, null, null, null, null, null, (Function1) obj, composer, 0, 0, PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    public static final void AppNavigation(String str, Composer composer, final int i, final int i2) {
        final String str2;
        int i3;
        String route;
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-869860613);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AppNavigation)50@2413L23,51@2480L30,56@2676L591,72@3274L6835,55@2646L7463:AppNavigation.kt#hhglkc");
        int i5 = i;
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                str2 = str;
                if (composerStartRestartGroup.changed(str2)) {
                    i4 = 4;
                }
                i5 |= i4;
            } else {
                str2 = str;
            }
            i4 = 2;
            i5 |= i4;
        } else {
            str2 = str;
        }
        if ((i5 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 = i5 & (-15);
                    route = str2;
                } else {
                    i3 = i5;
                    route = str2;
                }
            } else if ((i2 & 1) != 0) {
                i3 = i5 & (-15);
                route = Screen.Login.INSTANCE.getRoute();
            } else {
                i3 = i5;
                route = str2;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-869860613, i3, -1, "com.foodrankchallenge.ui.navigation.AppNavigation (AppNavigation.kt:49)");
            }
            NavHostController navHostControllerRememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composerStartRestartGroup, 0);
            NavBackStackEntry navBackStackEntryAppNavigation$lambda$0 = AppNavigation$lambda$0(NavHostControllerKt.currentBackStackEntryAsState(navHostControllerRememberNavController, composerStartRestartGroup, 0));
            NavDestination destination = navBackStackEntryAppNavigation$lambda$0 != null ? navBackStackEntryAppNavigation$lambda$0.getDestination() : null;
            String str3 = route;
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, null, ComposableLambdaKt.rememberComposableLambda(-1247008384, true, new AnonymousClass1(CollectionsKt.contains(bottomNavScreens, destination != null ? destination.getRoute() : null), destination, navHostControllerRememberNavController), composerStartRestartGroup, 54), null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(630768074, true, new AnonymousClass2(navHostControllerRememberNavController, route), composerStartRestartGroup, 54), composerStartRestartGroup, 805306752, 507);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str2 = str3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppNavigationKt.AppNavigation$lambda$1(str2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final NavBackStackEntry AppNavigation$lambda$0(State<NavBackStackEntry> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavigation$lambda$1(String str, int i, int i2, Composer composer, int i3) {
        AppNavigation(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
