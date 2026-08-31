package com.foodrankchallenge.ui.screens.rankings;

import androidx.compose.material3.TabKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RankingsScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class RankingsScreenKt$RankingsScreen$1$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ State<RankingsUiState> $uiState$delegate;
    final /* synthetic */ RankingsViewModel $viewModel;

    RankingsScreenKt$RankingsScreen$1$1$1(RankingsViewModel rankingsViewModel, State<RankingsUiState> state) {
        this.$viewModel = rankingsViewModel;
        this.$uiState$delegate = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(RankingsViewModel rankingsViewModel, RankingPeriod rankingPeriod) {
        rankingsViewModel.selectPeriod(rankingPeriod);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        Object obj;
        ComposerKt.sourceInformation(composer, "C*47@1933L34,48@2000L22,45@1825L219:RankingsScreen.kt#imqyzg");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1809543531, i, -1, "com.foodrankchallenge.ui.screens.rankings.RankingsScreen.<anonymous>.<anonymous>.<anonymous> (RankingsScreen.kt:44)");
        }
        EnumEntries<RankingPeriod> entries = RankingPeriod.getEntries();
        final RankingsViewModel rankingsViewModel = this.$viewModel;
        State<RankingsUiState> state = this.$uiState$delegate;
        Iterator<RankingPeriod> it = entries.iterator();
        while (it.hasNext()) {
            final RankingPeriod next = it.next();
            boolean z = RankingsScreenKt.RankingsScreen$lambda$0(state).getSelectedPeriod() == next;
            composer.startReplaceGroup(1900673657);
            ComposerKt.sourceInformation(composer, "CC(remember):RankingsScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(rankingsViewModel) | composer.changed(next);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$RankingsScreen$1$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RankingsScreenKt$RankingsScreen$1$1$1.invoke$lambda$2$lambda$1$lambda$0(rankingsViewModel, next);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            TabKt.m2603TabwqdebIU(z, (Function0) obj, null, false, ComposableLambdaKt.rememberComposableLambda(-713029509, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$RankingsScreen$1$1$1$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    ComposerKt.sourceInformation(composer2, "C48@2002L18:RankingsScreen.kt#imqyzg");
                    if ((i2 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-713029509, i2, -1, "com.foodrankchallenge.ui.screens.rankings.RankingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RankingsScreen.kt:48)");
                    }
                    TextKt.m2717Text4IGK_g(next.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), null, 0L, 0L, null, composer, 24576, 492);
            state = state;
            rankingsViewModel = rankingsViewModel;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
