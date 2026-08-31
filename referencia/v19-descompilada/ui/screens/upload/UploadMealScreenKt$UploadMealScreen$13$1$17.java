package com.foodrankchallenge.ui.screens.upload;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadMealScreen.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class UploadMealScreenKt$UploadMealScreen$13$1$17 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $newTagText$delegate;

    UploadMealScreenKt$UploadMealScreen$13$1$17(MutableState<String> mutableState) {
        this.$newTagText$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        UploadMealScreenKt.UploadMealScreen$lambda$15(mutableState, it);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        Object obj;
        ComposerKt.sourceInformation(composer, "C349@16043L19,347@15932L338:UploadMealScreen.kt#q9rna8");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1933626878, i, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous>.<anonymous>.<anonymous> (UploadMealScreen.kt:347)");
        }
        String strUploadMealScreen$lambda$14 = UploadMealScreenKt.UploadMealScreen$lambda$14(this.$newTagText$delegate);
        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
        composer.startReplaceGroup(-412490674);
        ComposerKt.sourceInformation(composer, "CC(remember):UploadMealScreen.kt#9igjgp");
        final MutableState<String> mutableState = this.$newTagText$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13$1$17$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return UploadMealScreenKt$UploadMealScreen$13$1$17.invoke$lambda$1$lambda$0(mutableState, (String) obj2);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        OutlinedTextFieldKt.OutlinedTextField(strUploadMealScreen$lambda$14, (Function1<? super String, Unit>) obj, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$UploadMealScreenKt.INSTANCE.m7455getLambda15$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573296, 12582912, 0, 8257464);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
