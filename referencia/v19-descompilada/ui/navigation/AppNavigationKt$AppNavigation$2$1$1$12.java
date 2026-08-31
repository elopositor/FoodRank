package com.foodrankchallenge.ui.navigation;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.foodrankchallenge.ui.screens.digestive.DigestiveDashboardScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class AppNavigationKt$AppNavigation$2$1$1$12 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$2$1$1$12(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(NavHostController navHostController) {
        NavController.navigate$default((NavController) navHostController, Screen.LogSymptom.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10(NavHostController navHostController) {
        NavController.navigate$default((NavController) navHostController, Screen.DigestivePrivacy.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(NavHostController navHostController) {
        NavController.navigate$default((NavController) navHostController, Screen.LogBowel.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(NavHostController navHostController) {
        NavController.navigate$default((NavController) navHostController, Screen.LogGas.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(NavHostController navHostController) {
        NavController.navigate$default((NavController) navHostController, Screen.DigestiveHistory.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8(NavHostController navHostController) {
        NavController.navigate$default((NavController) navHostController, Screen.DigestiveStats.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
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
        Object obj6;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "C187@8343L51,188@8429L49,189@8511L47,190@8596L57,191@8689L55,192@8782L57,186@8282L575:AppNavigation.kt#hhglkc");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1008142119, i, -1, "com.foodrankchallenge.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:186)");
        }
        composer.startReplaceGroup(684965890);
        ComposerKt.sourceInformation(composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(this.$navController);
        final NavHostController navHostController = this.$navController;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function0() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$1$1$12$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$2$1$1$12.invoke$lambda$1$lambda$0(navHostController);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        Function0 function0 = (Function0) obj;
        composer.endReplaceGroup();
        composer.startReplaceGroup(684968640);
        ComposerKt.sourceInformation(composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean zChangedInstance2 = composer.changedInstance(this.$navController);
        final NavHostController navHostController2 = this.$navController;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            obj2 = new Function0() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$1$1$12$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$2$1$1$12.invoke$lambda$3$lambda$2(navHostController2);
                }
            };
            composer.updateRememberedValue(obj2);
        } else {
            obj2 = objRememberedValue2;
        }
        Function0 function1 = (Function0) obj2;
        composer.endReplaceGroup();
        composer.startReplaceGroup(684971262);
        ComposerKt.sourceInformation(composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean zChangedInstance3 = composer.changedInstance(this.$navController);
        final NavHostController navHostController3 = this.$navController;
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            obj3 = new Function0() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$1$1$12$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$2$1$1$12.invoke$lambda$5$lambda$4(navHostController3);
                }
            };
            composer.updateRememberedValue(obj3);
        } else {
            obj3 = objRememberedValue3;
        }
        Function0 function2 = (Function0) obj3;
        composer.endReplaceGroup();
        composer.startReplaceGroup(684973992);
        ComposerKt.sourceInformation(composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean zChangedInstance4 = composer.changedInstance(this.$navController);
        final NavHostController navHostController4 = this.$navController;
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            obj4 = new Function0() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$1$1$12$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$2$1$1$12.invoke$lambda$7$lambda$6(navHostController4);
                }
            };
            composer.updateRememberedValue(obj4);
        } else {
            obj4 = objRememberedValue4;
        }
        Function0 function3 = (Function0) obj4;
        composer.endReplaceGroup();
        composer.startReplaceGroup(684976966);
        ComposerKt.sourceInformation(composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean zChangedInstance5 = composer.changedInstance(this.$navController);
        final NavHostController navHostController5 = this.$navController;
        Object objRememberedValue5 = composer.rememberedValue();
        if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            obj5 = new Function0() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$1$1$12$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$2$1$1$12.invoke$lambda$9$lambda$8(navHostController5);
                }
            };
            composer.updateRememberedValue(obj5);
        } else {
            obj5 = objRememberedValue5;
        }
        Function0 function4 = (Function0) obj5;
        composer.endReplaceGroup();
        composer.startReplaceGroup(684979944);
        ComposerKt.sourceInformation(composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean zChangedInstance6 = composer.changedInstance(this.$navController);
        final NavHostController navHostController6 = this.$navController;
        Object objRememberedValue6 = composer.rememberedValue();
        if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
            obj6 = new Function0() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$1$1$12$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$2$1$1$12.invoke$lambda$11$lambda$10(navHostController6);
                }
            };
            composer.updateRememberedValue(obj6);
        } else {
            obj6 = objRememberedValue6;
        }
        composer.endReplaceGroup();
        DigestiveDashboardScreenKt.DigestiveDashboardScreen(function0, function1, function2, function3, function4, (Function0) obj6, null, composer, 0, 64);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
