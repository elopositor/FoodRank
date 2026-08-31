package com.foodrankchallenge.ui.screens.upload;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.material3.AssistChipDefaults;
import androidx.compose.material3.ChipElevation;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FoodTagSelector.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class FoodTagSelectorKt$FoodTagSelector$1$2$1 implements Function3<FlowRowScope, Composer, Integer, Unit> {
    final /* synthetic */ List<String> $customTagNames;
    final /* synthetic */ Function1<String, Unit> $onCustomTagRemove;
    final /* synthetic */ Function0<Unit> $onShowAddCustomTag;

    /* JADX WARN: Multi-variable type inference failed */
    FoodTagSelectorKt$FoodTagSelector$1$2$1(List<String> list, Function0<Unit> function0, Function1<? super String, Unit> function1) {
        this.$customTagNames = list;
        this.$onShowAddCustomTag = function0;
        this.$onCustomTagRemove = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
        invoke(flowRowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
        Object obj;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer2, "C117@5545L11,116@5468L133,112@5148L475:FoodTagSelector.kt#q9rna8");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(195587835, i, -1, "com.foodrankchallenge.ui.screens.upload.FoodTagSelector.<anonymous>.<anonymous>.<anonymous> (FoodTagSelector.kt:102)");
        }
        composer2.startReplaceGroup(1706186608);
        ComposerKt.sourceInformation(composer2, "*105@4777L27,106@4842L59,103@4683L422");
        List<String> list = this.$customTagNames;
        final Function1<String, Unit> function1 = this.$onCustomTagRemove;
        for (final String str : list) {
            composer2.startReplaceGroup(961206692);
            ComposerKt.sourceInformation(composer2, "CC(remember):FoodTagSelector.kt#9igjgp");
            boolean zChanged = composer2.changed(function1) | composer2.changed(str);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.FoodTagSelectorKt$FoodTagSelector$1$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FoodTagSelectorKt$FoodTagSelector$1$2$1.invoke$lambda$2$lambda$1$lambda$0(function1, str);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            composer2 = composer;
            ChipKt.InputChip(true, (Function0) obj, ComposableLambdaKt.rememberComposableLambda(121773602, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.upload.FoodTagSelectorKt$FoodTagSelector$1$2$1$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i2) {
                    ComposerKt.sourceInformation(composer3, "C106@4877L10,106@4844L55:FoodTagSelector.kt#q9rna8");
                    if ((i2 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(121773602, i2, -1, "com.foodrankchallenge.ui.screens.upload.FoodTagSelector.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FoodTagSelector.kt:106)");
                    }
                    TextKt.m2717Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), null, false, null, null, ComposableSingletons$FoodTagSelectorKt.INSTANCE.m7446getLambda2$app_debug(), null, null, null, null, null, composer2, 12583302, 0, 8056);
            function1 = function1;
        }
        composer.endReplaceGroup();
        ChipKt.AssistChip(this.$onShowAddCustomTag, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FoodTagSelectorKt.INSTANCE.m7447getLambda3$app_debug(), (Modifier) null, false, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FoodTagSelectorKt.INSTANCE.m7448getLambda4$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Shape) null, AssistChipDefaults.INSTANCE.m1807assistChipColorsoq7We08(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSecondaryContainer(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, AssistChipDefaults.$stable << 24, 254), (ChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer, 24624, 0, 1900);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
