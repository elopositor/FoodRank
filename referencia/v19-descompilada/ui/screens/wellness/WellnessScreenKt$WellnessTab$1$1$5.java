package com.foodrankchallenge.ui.screens.wellness;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WellnessScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class WellnessScreenKt$WellnessTab$1$1$5 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ WellnessUiState $uiState;
    final /* synthetic */ WellnessViewModel $vm;

    WellnessScreenKt$WellnessTab$1$1$5(WellnessUiState wellnessUiState, WellnessViewModel wellnessViewModel) {
        this.$uiState = wellnessUiState;
        this.$vm = wellnessViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(WellnessViewModel wellnessViewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wellnessViewModel.setWellnessNotes(it);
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
        ComposerKt.sourceInformation(composer, "C198@8754L27,196@8656L418:WellnessScreen.kt#7fnvlw");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(270859766, i, -1, "com.foodrankchallenge.ui.screens.wellness.WellnessTab.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:196)");
        }
        String wellnessNotes = this.$uiState.getWellnessNotes();
        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
        RoundedCornerShape roundedCornerShapeM967RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12));
        composer.startReplaceGroup(729195838);
        ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(this.$vm);
        final WellnessViewModel wellnessViewModel = this.$vm;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessTab$1$1$5$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WellnessScreenKt$WellnessTab$1$1$5.invoke$lambda$1$lambda$0(wellnessViewModel, (String) obj2);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        OutlinedTextFieldKt.OutlinedTextField(wellnessNotes, (Function1<? super String, Unit>) obj, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$WellnessScreenKt.INSTANCE.m7491getLambda5$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$WellnessScreenKt.INSTANCE.m7492getLambda6$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 4, 2, (MutableInteractionSource) null, (Shape) roundedCornerShapeM967RoundedCornerShape0680j_4, (TextFieldColors) null, composer, 14156160, 905969664, 0, 5504824);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
