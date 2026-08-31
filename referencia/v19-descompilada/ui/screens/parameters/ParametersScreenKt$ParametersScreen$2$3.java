package com.foodrankchallenge.ui.screens.parameters;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ParametersScreen.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class ParametersScreenKt$ParametersScreen$2$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $paramToDelete$delegate;

    ParametersScreenKt$ParametersScreen$2$3(MutableState<String> mutableState) {
        this.$paramToDelete$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        Object obj;
        ComposerKt.sourceInformation(composer, "C43@1877L24,43@1856L67:ParametersScreen.kt#hqeiif");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(156532411, i, -1, "com.foodrankchallenge.ui.screens.parameters.ParametersScreen.<anonymous>.<anonymous> (ParametersScreen.kt:43)");
        }
        composer.startReplaceGroup(-1870927343);
        ComposerKt.sourceInformation(composer, "CC(remember):ParametersScreen.kt#9igjgp");
        final MutableState<String> mutableState = this.$paramToDelete$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$2$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ParametersScreenKt$ParametersScreen$2$3.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) obj, null, false, null, null, null, null, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7336getLambda2$app_debug(), composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
