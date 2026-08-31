package com.foodrankchallenge.ui.theme;

import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"DarkColorScheme", "Landroidx/compose/material3/ColorScheme;", "FoodRankTheme", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ThemeKt {
    private static final ColorScheme DarkColorScheme = ColorSchemeKt.m1956darkColorSchemeCXl9yA$default(ColorKt.getPurple100(), ColorKt.getDarkBg1(), ColorKt.getPurple40(), ColorKt.getPurple100(), 0, ColorKt.getPurple80(), ColorKt.getWhite(), ColorKt.getDarkBg4(), ColorKt.getPurple100(), 0, 0, 0, 0, ColorKt.getDarkBg1(), ColorKt.getTextPrimary(), ColorKt.getDarkBg2(), ColorKt.getTextPrimary(), ColorKt.getDarkBg3(), ColorKt.getTextSecondary(), 0, 0, 0, ColorKt.getDangerColor(), ColorKt.getWhite(), androidx.compose.ui.graphics.ColorKt.Color(4283046410L), ColorKt.getDangerColor(), ColorKt.getTextMuted(), ColorKt.getBorderSubtle(), 0, 0, ColorKt.getDarkBg3(), ColorKt.getDarkBg4(), 0, ColorKt.getDarkBg2(), 0, 0, 808984080, 13, null);

    public static final void FoodRankTheme(final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-332530344);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FoodRankTheme)46@1412L126:Theme.kt#g9ii4v");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(content) ? 4 : 2;
        }
        int i3 = i2;
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-332530344, i3, -1, "com.foodrankchallenge.ui.theme.FoodRankTheme (Theme.kt:45)");
            }
            MaterialThemeKt.MaterialTheme(DarkColorScheme, null, TypeKt.getFoodRankTypography(), content, composerStartRestartGroup, ((i3 << 9) & 7168) | 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.theme.ThemeKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.FoodRankTheme$lambda$0(content, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FoodRankTheme$lambda$0(Function2 function2, int i, Composer composer, int i2) {
        FoodRankTheme(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
