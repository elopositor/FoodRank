package com.foodrankchallenge.ui.screens.wellness;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WellnessScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class WellnessScreenKt$WellnessTab$1$1$3 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ WellnessUiState $uiState;
    final /* synthetic */ WellnessViewModel $vm;

    WellnessScreenKt$WellnessTab$1$1$3(WellnessUiState wellnessUiState, WellnessViewModel wellnessViewModel) {
        this.$uiState = wellnessUiState;
        this.$vm = wellnessViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(WellnessViewModel wellnessViewModel, int i) {
        wellnessViewModel.setSleep(i);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
        invoke(lazyItemScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope item, Composer composer, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C181@8165L19,180@8072L160:WellnessScreen.kt#7fnvlw");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-886672524, i, -1, "com.foodrankchallenge.ui.screens.wellness.WellnessTab.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:180)");
        }
        int sleep = this.$uiState.getSleep();
        composer.startReplaceGroup(729176982);
        ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(this.$vm);
        final WellnessViewModel wellnessViewModel = this.$vm;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessTab$1$1$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WellnessScreenKt$WellnessTab$1$1$3.invoke$lambda$1$lambda$0(wellnessViewModel, ((Integer) obj2).intValue());
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        WellnessScreenKt.SliderCard("💤 Sueno anoche", sleep, (Function1) obj, "Muy mal", "Excelente", null, 0, composer, 27654, 96);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
