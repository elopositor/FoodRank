package com.foodrankchallenge.ui.screens.parameters;

import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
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
final class ParametersScreenKt$ParametersScreen$2$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ String $id;
    final /* synthetic */ MutableState<String> $paramToDelete$delegate;
    final /* synthetic */ ParametersViewModel $viewModel;

    ParametersScreenKt$ParametersScreen$2$2(ParametersViewModel parametersViewModel, String str, MutableState<String> mutableState) {
        this.$viewModel = parametersViewModel;
        this.$id = str;
        this.$paramToDelete$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ParametersViewModel parametersViewModel, String str, MutableState mutableState) {
        parametersViewModel.deleteParameter(str);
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
        ComposerKt.sourceInformation(composer, "C38@1592L55,39@1737L11,39@1693L62,37@1554L240:ParametersScreen.kt#hqeiif");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2064414083, i, -1, "com.foodrankchallenge.ui.screens.parameters.ParametersScreen.<anonymous>.<anonymous> (ParametersScreen.kt:37)");
        }
        composer.startReplaceGroup(-1870936432);
        ComposerKt.sourceInformation(composer, "CC(remember):ParametersScreen.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(this.$viewModel) | composer.changed(this.$id);
        final ParametersViewModel parametersViewModel = this.$viewModel;
        final String str = this.$id;
        final MutableState<String> mutableState = this.$paramToDelete$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$2$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ParametersScreenKt$ParametersScreen$2$2.invoke$lambda$1$lambda$0(parametersViewModel, str, mutableState);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        ButtonKt.Button((Function0) obj, null, false, null, ButtonDefaults.INSTANCE.m1833buttonColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError(), 0L, 0L, 0L, composer, ButtonDefaults.$stable << 12, 14), null, null, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7325getLambda1$app_debug(), composer, 805306368, 494);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
