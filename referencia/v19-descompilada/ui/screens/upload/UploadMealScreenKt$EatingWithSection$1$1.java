package com.foodrankchallenge.ui.screens.upload;

import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.foodrankchallenge.domain.model.User;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadMealScreen.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class UploadMealScreenKt$EatingWithSection$1$1 implements Function3<FlowRowScope, Composer, Integer, Unit> {
    final /* synthetic */ List<User> $availableUsers;
    final /* synthetic */ Function1<String, Unit> $onToggle;
    final /* synthetic */ List<String> $selectedIds;

    /* JADX WARN: Multi-variable type inference failed */
    UploadMealScreenKt$EatingWithSection$1$1(List<User> list, List<String> list2, Function1<? super String, Unit> function1) {
        this.$availableUsers = list;
        this.$selectedIds = list2;
        this.$onToggle = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, User user) {
        function1.invoke(user.getId());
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
        ComposerKt.sourceInformation(composer2, "C*425@18969L21,426@19020L65,423@18886L392:UploadMealScreen.kt#q9rna8");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1161137339, i, -1, "com.foodrankchallenge.ui.screens.upload.EatingWithSection.<anonymous>.<anonymous> (UploadMealScreen.kt:421)");
        }
        List<User> list = this.$availableUsers;
        List<String> list2 = this.$selectedIds;
        final Function1<String, Unit> function1 = this.$onToggle;
        for (final User user : list) {
            boolean zContains = list2.contains(user.getId());
            composer2.startReplaceGroup(1455341977);
            ComposerKt.sourceInformation(composer2, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChanged = composer2.changed(function1) | composer2.changedInstance(user);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$EatingWithSection$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UploadMealScreenKt$EatingWithSection$1$1.invoke$lambda$2$lambda$1$lambda$0(function1, user);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            Function0 function0 = (Function0) obj;
            composer.endReplaceGroup();
            ChipKt.FilterChip(zContains, function0, ComposableLambdaKt.rememberComposableLambda(-656763470, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$EatingWithSection$1$1$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i2) {
                    ComposerKt.sourceInformation(composer3, "C426@19060L10,426@19022L61:UploadMealScreen.kt#q9rna8");
                    if ((i2 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-656763470, i2, -1, "com.foodrankchallenge.ui.screens.upload.EatingWithSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UploadMealScreen.kt:426)");
                    }
                    TextKt.m2717Text4IGK_g(user.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelMedium(), composer3, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), null, false, zContains ? ComposableSingletons$UploadMealScreenKt.INSTANCE.m7456getLambda16$app_debug() : null, null, null, null, null, null, null, composer, 384, 0, 4056);
            composer2 = composer;
            list2 = list2;
            function1 = function1;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
