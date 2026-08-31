package com.foodrankchallenge.ui.navigation;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.Navigator;
import androidx.navigation.PopUpToBuilder;
import com.foodrankchallenge.ui.screens.profile.ProfileScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class AppNavigationKt$AppNavigation$2$1$1$4 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$2$1$1$4(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(NavHostController navHostController, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        NavController.navigate$default((NavController) navHostController, Screen.UserHistory.INSTANCE.createRoute(userId), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10(NavHostController navHostController) {
        navHostController.navigate(Screen.Login.INSTANCE.getRoute(), new Function1() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$1$1$4$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppNavigationKt$AppNavigation$2$1$1$4.invoke$lambda$11$lambda$10$lambda$9((NavOptionsBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10$lambda$9(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(0, new Function1() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$1$1$4$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppNavigationKt$AppNavigation$2$1$1$4.invoke$lambda$11$lambda$10$lambda$9$lambda$8((PopUpToBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10$lambda$9$lambda$8(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(NavHostController navHostController) {
        NavController.navigate$default((NavController) navHostController, Screen.Parameters.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(NavHostController navHostController) {
        NavController.navigate$default((NavController) navHostController, Screen.Stats.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(NavHostController navHostController) {
        NavController.navigate$default((NavController) navHostController, Screen.Admin.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(AnimatedContentScope animatedContentScope, NavBackStackEntry navBackStackEntry, Composer composer, Integer num) {
        invoke(animatedContentScope, navBackStackEntry, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "C118@5067L120,121@5228L51,122@5315L46,123@5397L46,124@5477L178,117@5016L657:AppNavigation.kt#hhglkc");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(271093228, i, -1, "com.foodrankchallenge.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:117)");
        }
        composer.startReplaceGroup(684861127);
        ComposerKt.sourceInformation(composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(this.$navController);
        final NavHostController navHostController = this.$navController;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function1() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$1$1$4$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj6) {
                    return AppNavigationKt$AppNavigation$2$1$1$4.invoke$lambda$1$lambda$0(navHostController, (String) obj6);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        Function1 function1 = (Function1) obj;
        composer.endReplaceGroup();
        composer.startReplaceGroup(684866210);
        ComposerKt.sourceInformation(composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean zChangedInstance2 = composer.changedInstance(this.$navController);
        final NavHostController navHostController2 = this.$navController;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            obj2 = new Function0() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$1$1$4$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$2$1$1$4.invoke$lambda$3$lambda$2(navHostController2);
                }
            };
            composer.updateRememberedValue(obj2);
        } else {
            obj2 = objRememberedValue2;
        }
        Function0 function0 = (Function0) obj2;
        composer.endReplaceGroup();
        composer.startReplaceGroup(684868989);
        ComposerKt.sourceInformation(composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean zChangedInstance3 = composer.changedInstance(this.$navController);
        final NavHostController navHostController3 = this.$navController;
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            obj3 = new Function0() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$1$1$4$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$2$1$1$4.invoke$lambda$5$lambda$4(navHostController3);
                }
            };
            composer.updateRememberedValue(obj3);
        } else {
            obj3 = objRememberedValue3;
        }
        Function0 function2 = (Function0) obj3;
        composer.endReplaceGroup();
        composer.startReplaceGroup(684871613);
        ComposerKt.sourceInformation(composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean zChangedInstance4 = composer.changedInstance(this.$navController);
        final NavHostController navHostController4 = this.$navController;
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            obj4 = new Function0() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$1$1$4$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$2$1$1$4.invoke$lambda$7$lambda$6(navHostController4);
                }
            };
            composer.updateRememberedValue(obj4);
        } else {
            obj4 = objRememberedValue4;
        }
        Function0 function3 = (Function0) obj4;
        composer.endReplaceGroup();
        composer.startReplaceGroup(684874305);
        ComposerKt.sourceInformation(composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean zChangedInstance5 = composer.changedInstance(this.$navController);
        final NavHostController navHostController5 = this.$navController;
        Object objRememberedValue5 = composer.rememberedValue();
        if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            obj5 = new Function0() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$1$1$4$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$2$1$1$4.invoke$lambda$11$lambda$10(navHostController5);
                }
            };
            composer.updateRememberedValue(obj5);
        } else {
            obj5 = objRememberedValue5;
        }
        composer.endReplaceGroup();
        ProfileScreenKt.ProfileScreen(function1, function0, function2, function3, (Function0) obj5, null, composer, 0, 32);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
