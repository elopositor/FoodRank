package com.foodrankchallenge.ui.screens.rankings;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.foodrankchallenge.domain.model.RankingEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RankingsScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class RankingsScreenKt$RankingsScreen$1$1$4$1$2 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ Function1<String, Unit> $onUserClick;
    final /* synthetic */ State<RankingsUiState> $uiState$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    RankingsScreenKt$RankingsScreen$1$1$4$1$2(State<RankingsUiState> state, Function1<? super String, Unit> function1) {
        this.$uiState$delegate = state;
        this.$onUserClick = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, RankingEntry rankingEntry) {
        function1.invoke(rankingEntry.getUserId());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
        invoke(lazyItemScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C*111@5144L29,108@4944L263,113@5240L29:RankingsScreen.kt#imqyzg");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1772419792, i, -1, "com.foodrankchallenge.ui.screens.rankings.RankingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RankingsScreen.kt:107)");
        }
        List<RankingEntry> entries = RankingsScreenKt.RankingsScreen$lambda$0(this.$uiState$delegate).getEntries();
        final Function1<String, Unit> function1 = this.$onUserClick;
        State<RankingsUiState> state = this.$uiState$delegate;
        for (final RankingEntry rankingEntry : entries) {
            boolean zAreEqual = Intrinsics.areEqual(rankingEntry.getUserId(), RankingsScreenKt.RankingsScreen$lambda$0(state).getCurrentUserId());
            composer.startReplaceGroup(1991709778);
            ComposerKt.sourceInformation(composer, "CC(remember):RankingsScreen.kt#9igjgp");
            boolean zChanged = composer.changed(function1) | composer.changed(rankingEntry);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$RankingsScreen$1$1$4$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RankingsScreenKt$RankingsScreen$1$1$4$1$2.invoke$lambda$2$lambda$1$lambda$0(function1, rankingEntry);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            RankingsScreenKt.RankingRow(rankingEntry, zAreEqual, (Function0) objRememberedValue, composer, 0);
            SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer, 6);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
