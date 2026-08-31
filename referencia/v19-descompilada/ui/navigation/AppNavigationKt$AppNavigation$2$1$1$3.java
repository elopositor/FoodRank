package com.foodrankchallenge.ui.navigation;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class AppNavigationKt$AppNavigation$2$1$1$3 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$2$1$1$3(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(NavHostController navHostController, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        NavController.navigate$default((NavController) navHostController, Screen.UserHistory.INSTANCE.createRoute(userId), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(AnimatedContentScope animatedContentScope, NavBackStackEntry navBackStackEntry, Composer composer, Integer num) {
        invoke(animatedContentScope, navBackStackEntry, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "C105@4618L120,104@4568L188:AppNavigation.kt#hhglkc");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1552902415, i, -1, "com.foodrankchallenge.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:104)");
        }
        composer.startReplaceGroup(684846759);
        ComposerKt.sourceInformation(composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(this.$navController);
        final NavHostController navHostController = this.$navController;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function1() { // from class: com.foodrankchallenge.ui.navigation.AppNavigationKt$AppNavigation$2$1$1$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AppNavigationKt$AppNavigation$2$1$1$3.invoke$lambda$1$lambda$0(navHostController, (String) obj2);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        RankingsScreenKt.RankingsScreen((Function1) obj, null, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
