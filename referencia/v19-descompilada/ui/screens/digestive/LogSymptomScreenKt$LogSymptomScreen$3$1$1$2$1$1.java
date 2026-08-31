package com.foodrankchallenge.ui.screens.digestive;

import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.FilterChipDefaults;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.foodrankchallenge.domain.model.DigestiveSymptomType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogSymptomScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class LogSymptomScreenKt$LogSymptomScreen$3$1$1$2$1$1 implements Function3<FlowRowScope, Composer, Integer, Unit> {
    final /* synthetic */ State<LogSymptomUiState> $state$delegate;
    final /* synthetic */ LogSymptomViewModel $viewModel;

    LogSymptomScreenKt$LogSymptomScreen$3$1$1$2$1$1(LogSymptomViewModel logSymptomViewModel, State<LogSymptomUiState> state) {
        this.$viewModel = logSymptomViewModel;
        this.$state$delegate = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(LogSymptomViewModel logSymptomViewModel, DigestiveSymptomType digestiveSymptomType) {
        logSymptomViewModel.onSymptomToggle(digestiveSymptomType);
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
        ComposerKt.sourceInformation(composer2, "C*92@4475L35,93@4552L85,98@4992L11,97@4899L155,90@4368L716:LogSymptomScreen.kt#f9gjzf");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1656711379, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:88)");
        }
        EnumEntries<DigestiveSymptomType> entries = DigestiveSymptomType.getEntries();
        final LogSymptomViewModel logSymptomViewModel = this.$viewModel;
        State<LogSymptomUiState> state = this.$state$delegate;
        for (final DigestiveSymptomType digestiveSymptomType : entries) {
            boolean zContains = LogSymptomScreenKt.LogSymptomScreen$lambda$0(state).getSelectedSymptoms().contains(digestiveSymptomType);
            composer2.startReplaceGroup(-549922906);
            ComposerKt.sourceInformation(composer2, "CC(remember):LogSymptomScreen.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(logSymptomViewModel) | composer2.changed(digestiveSymptomType);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$2$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LogSymptomScreenKt$LogSymptomScreen$3$1$1$2$1$1.invoke$lambda$2$lambda$1$lambda$0(logSymptomViewModel, digestiveSymptomType);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            Function0 function0 = (Function0) obj;
            composer.endReplaceGroup();
            ChipKt.FilterChip(zContains, function0, ComposableLambdaKt.rememberComposableLambda(-1888465160, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$2$1$1$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i2) {
                    ComposerKt.sourceInformation(composer3, "C93@4612L10,93@4554L81:LogSymptomScreen.kt#f9gjzf");
                    if ((i2 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1888465160, i2, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:93)");
                    }
                    TextKt.m2717Text4IGK_g(digestiveSymptomType.getEmoji() + " " + digestiveSymptomType.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelMedium(), composer3, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), null, false, zContains ? ComposableSingletons$LogSymptomScreenKt.INSTANCE.m7236getLambda3$app_debug() : null, null, null, FilterChipDefaults.INSTANCE.m2135filterChipColorsXqyqHi0(0L, 0L, 0L, 0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimaryContainer(), 0L, 0L, 0L, 0L, composer, 0, FilterChipDefaults.$stable << 6, 3967), null, null, null, composer, 384, 0, 3800);
            composer2 = composer;
            state = state;
            logSymptomViewModel = logSymptomViewModel;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
