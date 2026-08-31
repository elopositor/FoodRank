package com.foodrankchallenge.ui.screens.wellness;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: WellnessScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class WellnessScreenKt$BodyTab$1$1$2 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ WellnessUiState $uiState;
    final /* synthetic */ WellnessViewModel $vm;

    WellnessScreenKt$BodyTab$1$1$2(WellnessUiState wellnessUiState, WellnessViewModel wellnessViewModel) {
        this.$uiState = wellnessUiState;
        this.$vm = wellnessViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(WellnessViewModel wellnessViewModel, int i) {
        wellnessViewModel.setStress(i);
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
        ComposerKt.sourceInformation(composer, "C309@13365L20,308@13265L224:WellnessScreen.kt#7fnvlw");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(335933846, i, -1, "com.foodrankchallenge.ui.screens.wellness.BodyTab.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:308)");
        }
        int stress = this.$uiState.getStress();
        composer.startReplaceGroup(-583574598);
        ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(this.$vm);
        final WellnessViewModel wellnessViewModel = this.$vm;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$BodyTab$1$1$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WellnessScreenKt$BodyTab$1$1$2.invoke$lambda$1$lambda$0(wellnessViewModel, ((Integer) obj2).intValue());
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        WellnessScreenKt.SliderCard("🧘 Nivel de bienestar", stress, (Function1) obj, "Muy estresado", "Sin estrés", RangesKt.rangeTo(0.0f, 10.0f), 9, composer, 1600518, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
