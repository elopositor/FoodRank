package com.foodrankchallenge.ui.screens.upload;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UploadMealScreen.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class UploadMealScreenKt$UploadMealScreen$13$1$15 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $newTagText$delegate;
    final /* synthetic */ UploadMealViewModel $viewModel;

    UploadMealScreenKt$UploadMealScreen$13$1$15(UploadMealViewModel uploadMealViewModel, MutableState<String> mutableState) {
        this.$viewModel = uploadMealViewModel;
        this.$newTagText$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(UploadMealViewModel uploadMealViewModel, MutableState mutableState) {
        uploadMealViewModel.onCustomTagAdd(UploadMealScreenKt.UploadMealScreen$lambda$14(mutableState));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        Object obj;
        ComposerKt.sourceInformation(composer, "C357@16402L40,356@16356L194:UploadMealScreen.kt#q9rna8");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-725140313, i, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous>.<anonymous>.<anonymous> (UploadMealScreen.kt:356)");
        }
        composer.startReplaceGroup(-412479165);
        ComposerKt.sourceInformation(composer, "CC(remember):UploadMealScreen.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(this.$viewModel);
        final UploadMealViewModel uploadMealViewModel = this.$viewModel;
        final MutableState<String> mutableState = this.$newTagText$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13$1$15$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UploadMealScreenKt$UploadMealScreen$13$1$15.invoke$lambda$1$lambda$0(uploadMealViewModel, mutableState);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        ButtonKt.Button((Function0) obj, null, !StringsKt.isBlank(UploadMealScreenKt.UploadMealScreen$lambda$14(this.$newTagText$delegate)), null, null, null, null, null, null, ComposableSingletons$UploadMealScreenKt.INSTANCE.m7452getLambda12$app_debug(), composer, 805306368, 506);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
