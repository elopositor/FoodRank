package com.foodrankchallenge.ui.screens.wellness;

import androidx.compose.material3.TabKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: WellnessScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class WellnessScreenKt$WellnessScreen$1$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ State<WellnessUiState> $uiState$delegate;
    final /* synthetic */ WellnessViewModel $viewModel;

    WellnessScreenKt$WellnessScreen$1$3(WellnessViewModel wellnessViewModel, State<WellnessUiState> state) {
        this.$viewModel = wellnessViewModel;
        this.$uiState$delegate = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(WellnessViewModel wellnessViewModel) {
        wellnessViewModel.setTab(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(WellnessViewModel wellnessViewModel) {
        wellnessViewModel.setTab(1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(WellnessViewModel wellnessViewModel) {
        wellnessViewModel.setTab(2);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        Object obj;
        Object obj2;
        Object obj3;
        ComposerKt.sourceInformation(composer, "C106@4609L23,106@4566L118,108@4740L23,108@4697L115,110@4868L23,110@4825L113:WellnessScreen.kt#7fnvlw");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(801102219, i, -1, "com.foodrankchallenge.ui.screens.wellness.WellnessScreen.<anonymous>.<anonymous> (WellnessScreen.kt:106)");
        }
        boolean z = WellnessScreenKt.WellnessScreen$lambda$1(this.$uiState$delegate).getTab() == 0;
        composer.startReplaceGroup(106525552);
        ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(this.$viewModel);
        final WellnessViewModel wellnessViewModel = this.$viewModel;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessScreen$1$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WellnessScreenKt$WellnessScreen$1$3.invoke$lambda$1$lambda$0(wellnessViewModel);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        TabKt.m2603TabwqdebIU(z, (Function0) obj, null, false, ComposableSingletons$WellnessScreenKt.INSTANCE.m7488getLambda2$app_debug(), null, 0L, 0L, null, composer, 24576, 492);
        boolean z2 = WellnessScreenKt.WellnessScreen$lambda$1(this.$uiState$delegate).getTab() == 1;
        composer.startReplaceGroup(106529744);
        ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
        boolean zChangedInstance2 = composer.changedInstance(this.$viewModel);
        final WellnessViewModel wellnessViewModel2 = this.$viewModel;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessScreen$1$3$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WellnessScreenKt$WellnessScreen$1$3.invoke$lambda$3$lambda$2(wellnessViewModel2);
                }
            };
            composer.updateRememberedValue(obj2);
        } else {
            obj2 = objRememberedValue2;
        }
        composer.endReplaceGroup();
        TabKt.m2603TabwqdebIU(z2, (Function0) obj2, null, false, ComposableSingletons$WellnessScreenKt.INSTANCE.m7489getLambda3$app_debug(), null, 0L, 0L, null, composer, 24576, 492);
        boolean z3 = WellnessScreenKt.WellnessScreen$lambda$1(this.$uiState$delegate).getTab() == 2;
        composer.startReplaceGroup(106533840);
        ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
        boolean zChangedInstance3 = composer.changedInstance(this.$viewModel);
        final WellnessViewModel wellnessViewModel3 = this.$viewModel;
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            obj3 = new Function0() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessScreen$1$3$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WellnessScreenKt$WellnessScreen$1$3.invoke$lambda$5$lambda$4(wellnessViewModel3);
                }
            };
            composer.updateRememberedValue(obj3);
        } else {
            obj3 = objRememberedValue3;
        }
        composer.endReplaceGroup();
        TabKt.m2603TabwqdebIU(z3, (Function0) obj3, null, false, ComposableSingletons$WellnessScreenKt.INSTANCE.m7490getLambda4$app_debug(), null, 0L, 0L, null, composer, 24576, 492);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
