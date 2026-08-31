package com.foodrankchallenge.ui.screens.skin;

import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SkinScreen.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SkinScreenKt$AddCreamDialog$4$1$2 implements Function3<FlowRowScope, Composer, Integer, Unit> {
    final /* synthetic */ SkinUiState $state;
    final /* synthetic */ SkinViewModel $viewModel;

    SkinScreenKt$AddCreamDialog$4$1$2(SkinUiState skinUiState, SkinViewModel skinViewModel) {
        this.$state = skinUiState;
        this.$viewModel = skinViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(SkinViewModel skinViewModel, String str) {
        skinViewModel.onNewCreamTime(str);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
        invoke(flowRowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
        Object obj;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer2, "C*482@24067L31,482@24108L11,482@24010L110:SkinScreen.kt#spg31g");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(71962405, i, -1, "com.foodrankchallenge.ui.screens.skin.AddCreamDialog.<anonymous>.<anonymous>.<anonymous> (SkinScreen.kt:481)");
        }
        List<Pair> listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("morning", "Mañana"), TuplesKt.to("night", "Noche"), TuplesKt.to("both", "Ambas")});
        SkinUiState skinUiState = this.$state;
        final SkinViewModel skinViewModel = this.$viewModel;
        for (Pair pair : listListOf) {
            final String str = (String) pair.component1();
            final String str2 = (String) pair.component2();
            boolean zAreEqual = Intrinsics.areEqual(skinUiState.getNewCreamTime(), str);
            composer2.startReplaceGroup(-1941335434);
            ComposerKt.sourceInformation(composer2, "CC(remember):SkinScreen.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(skinViewModel) | composer2.changed(str);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$AddCreamDialog$4$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkinScreenKt$AddCreamDialog$4$1$2.invoke$lambda$2$lambda$1$lambda$0(skinViewModel, str);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            ChipKt.FilterChip(zAreEqual, (Function0) obj, ComposableLambdaKt.rememberComposableLambda(1347397611, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$AddCreamDialog$4$1$2$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i2) {
                    ComposerKt.sourceInformation(composer3, "C482@24110L7:SkinScreen.kt#spg31g");
                    if ((i2 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1347397611, i2, -1, "com.foodrankchallenge.ui.screens.skin.AddCreamDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkinScreen.kt:482)");
                    }
                    TextKt.m2717Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), null, false, null, null, null, null, null, null, null, composer, 384, 0, 4088);
            composer2 = composer;
            skinViewModel = skinViewModel;
            skinUiState = skinUiState;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
