package com.foodrankchallenge.ui.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.EmojiEventsKt;
import androidx.compose.material.icons.filled.FaceKt;
import androidx.compose.material.icons.filled.FavoriteKt;
import androidx.compose.material.icons.filled.HomeKt;
import androidx.compose.material.icons.filled.MonitorHeartKt;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.NavigationBarKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.navigation.NavDestination;
import androidx.profileinstaller.ProfileVerifier;
import com.foodrankchallenge.ui.navigation.Screen;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: FoodRankBottomBar.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"FoodRankBottomBar", "", "currentDestination", "Landroidx/navigation/NavDestination;", "onNavigate", "Lkotlin/Function1;", "Lcom/foodrankchallenge/ui/navigation/Screen;", "(Landroidx/navigation/NavDestination;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FoodRankBottomBarKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.components.FoodRankBottomBarKt$FoodRankBottomBar$1, reason: invalid class name */
    /* JADX INFO: compiled from: FoodRankBottomBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ NavDestination $currentDestination;
        final /* synthetic */ Function1<Screen, Unit> $onNavigate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(NavDestination navDestination, Function1<? super Screen, Unit> function1) {
            this.$currentDestination = navDestination;
            this.$onNavigate = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(Function1 function1, Screen screen) {
            function1.invoke(screen);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0128  */
        public final void invoke(RowScope NavigationBar, Composer composer, int i) {
            boolean z;
            Object obj;
            Sequence<NavDestination> hierarchy;
            boolean z2;
            Intrinsics.checkNotNullParameter(NavigationBar, "$this$NavigationBar");
            ComposerKt.sourceInformation(composer, "C*36@1670L22,37@1717L56,38@1799L15,34@1588L240:FoodRankBottomBar.kt#kpx51u");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= composer.changed(NavigationBar) ? 4 : 2;
            }
            int i3 = i2;
            if ((i3 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(824597821, i3, -1, "com.foodrankchallenge.ui.components.FoodRankBottomBar.<anonymous> (FoodRankBottomBar.kt:24)");
            }
            List<Triple> listListOf = CollectionsKt.listOf((Object[]) new Triple[]{new Triple(Screen.Feed.INSTANCE, "Inicio", HomeKt.getHome(Icons.Filled.INSTANCE)), new Triple(Screen.Rankings.INSTANCE, "Ranking", EmojiEventsKt.getEmojiEvents(Icons.Filled.INSTANCE)), new Triple(Screen.Wellness.INSTANCE, "Bienestar", FavoriteKt.getFavorite(Icons.Filled.INSTANCE)), new Triple(Screen.Skin.INSTANCE, "Piel", FaceKt.getFace(Icons.Filled.INSTANCE)), new Triple(Screen.DigestiveDashboard.INSTANCE, "Digestión", MonitorHeartKt.getMonitorHeart(Icons.Filled.INSTANCE)), new Triple(Screen.Profile.INSTANCE, "Mi perfil", PersonKt.getPerson(Icons.Filled.INSTANCE))});
            NavDestination navDestination = this.$currentDestination;
            final Function1<Screen, Unit> function1 = this.$onNavigate;
            for (Triple triple : listListOf) {
                final Screen screen = (Screen) triple.component1();
                final String str = (String) triple.component2();
                final ImageVector imageVector = (ImageVector) triple.component3();
                if (navDestination == null || (hierarchy = NavDestination.INSTANCE.getHierarchy(navDestination)) == null) {
                    z = false;
                } else {
                    Iterator<NavDestination> it = hierarchy.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (Intrinsics.areEqual(it.next().getRoute(), screen.getRoute())) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    if (z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                composer.startReplaceGroup(575423826);
                ComposerKt.sourceInformation(composer, "CC(remember):FoodRankBottomBar.kt#9igjgp");
                boolean zChanged = composer.changed(function1) | composer.changed(screen);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function0() { // from class: com.foodrankchallenge.ui.components.FoodRankBottomBarKt$FoodRankBottomBar$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FoodRankBottomBarKt.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(function1, screen);
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composer.endReplaceGroup();
                NavigationBarKt.NavigationBarItem(NavigationBar, z, (Function0) obj, ComposableLambdaKt.rememberComposableLambda(-1304458347, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.components.FoodRankBottomBarKt$FoodRankBottomBar$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C37@1719L52:FoodRankBottomBar.kt#kpx51u");
                        if ((i4 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1304458347, i4, -1, "com.foodrankchallenge.ui.components.FoodRankBottomBar.<anonymous>.<anonymous>.<anonymous> (FoodRankBottomBar.kt:37)");
                        }
                        IconKt.m2174Iconww6aTOc(imageVector, str, (Modifier) null, 0L, composer2, 0, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), null, false, ComposableLambdaKt.rememberComposableLambda(-12658664, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.components.FoodRankBottomBarKt$FoodRankBottomBar$1$1$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C38@1801L11:FoodRankBottomBar.kt#kpx51u");
                        if ((i4 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-12658664, i4, -1, "com.foodrankchallenge.ui.components.FoodRankBottomBar.<anonymous>.<anonymous>.<anonymous> (FoodRankBottomBar.kt:38)");
                        }
                        TextKt.m2717Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), false, null, null, composer, (i3 & 14) | 1575936, 472);
                i3 = i3;
                function1 = function1;
                navDestination = navDestination;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final void FoodRankBottomBar(final NavDestination navDestination, final Function1<? super Screen, Unit> onNavigate, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
        Composer composerStartRestartGroup = composer.startRestartGroup(-46919146);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FoodRankBottomBar)23@924L920,23@910L934:FoodRankBottomBar.kt#kpx51u");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(navDestination) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onNavigate) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-46919146, i3, -1, "com.foodrankchallenge.ui.components.FoodRankBottomBar (FoodRankBottomBar.kt:22)");
            }
            NavigationBarKt.m2297NavigationBarHsRjFd4(null, 0L, 0L, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(824597821, true, new AnonymousClass1(navDestination, onNavigate), composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.components.FoodRankBottomBarKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FoodRankBottomBarKt.FoodRankBottomBar$lambda$0(navDestination, onNavigate, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FoodRankBottomBar$lambda$0(NavDestination navDestination, Function1 function1, int i, Composer composer, int i2) {
        FoodRankBottomBar(navDestination, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
