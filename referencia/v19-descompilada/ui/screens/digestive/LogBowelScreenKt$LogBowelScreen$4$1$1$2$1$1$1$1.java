package com.foodrankchallenge.ui.screens.digestive;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.foodrankchallenge.domain.model.BristolType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogBowelScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class LogBowelScreenKt$LogBowelScreen$4$1$1$2$1$1$1$1 implements Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
    final /* synthetic */ State<LogBowelUiState> $state$delegate;
    final /* synthetic */ LogBowelViewModel $viewModel;

    LogBowelScreenKt$LogBowelScreen$4$1$1$2$1$1$1$1(LogBowelViewModel logBowelViewModel, State<LogBowelUiState> state) {
        this.$viewModel = logBowelViewModel;
        this.$state$delegate = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(LogBowelViewModel logBowelViewModel, int i) {
        logBowelViewModel.onBristolChange(i);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
        invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope items, int i, Composer composer, int i2) {
        long jColor;
        Object obj;
        long j;
        BorderStroke borderStrokeM266BorderStrokecXLIe8U;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        ComposerKt.sourceInformation(composer, "C122@5567L35,123@5658L213,128@5994L1014,119@5412L1596:LogBowelScreen.kt#f9gjzf");
        int i3 = i2;
        if ((i2 & 48) == 0) {
            i3 |= composer.changed(i) ? 32 : 16;
        }
        int i4 = i3;
        if ((i4 & 145) == 144 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1029571963, i4, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogBowelScreen.kt:111)");
        }
        final int i5 = i + 1;
        final BristolType bristolTypeFromInt = BristolType.INSTANCE.fromInt(i5);
        final boolean z = LogBowelScreenKt.LogBowelScreen$lambda$0(this.$state$delegate).getBristolType() == i5;
        switch (i5) {
            case 1:
            case 2:
                jColor = ColorKt.Color(4293870660L);
                break;
            case 3:
            case 4:
                jColor = ColorKt.Color(4281652121L);
                break;
            default:
                jColor = ColorKt.Color(4294538006L);
                break;
        }
        long j2 = jColor;
        Modifier modifierM734width3ABfNKs = SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(90));
        composer.startReplaceGroup(-1879168851);
        ComposerKt.sourceInformation(composer, "CC(remember):LogBowelScreen.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(this.$viewModel) | composer.changed(i5);
        final LogBowelViewModel logBowelViewModel = this.$viewModel;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$4$1$1$2$1$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LogBowelScreenKt$LogBowelScreen$4$1$1$2$1$1$1$1.invoke$lambda$1$lambda$0(logBowelViewModel, i5);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        Modifier modifierM272clickableXHw0xAI$default = ClickableKt.m272clickableXHw0xAI$default(modifierM734width3ABfNKs, false, null, null, (Function0) obj, 7, null);
        CardDefaults cardDefaults = CardDefaults.INSTANCE;
        composer.startReplaceGroup(-1879163780);
        ComposerKt.sourceInformation(composer, "125@5818L11");
        long jM4182copywmQWz5c = z ? Color.m4182copywmQWz5c(j2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(j2) : 0.15f, (14 & 2) != 0 ? Color.m4190getRedimpl(j2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(j2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(j2) : 0.0f) : MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurface();
        composer.endReplaceGroup();
        CardColors cardColorsM1853cardColorsro_MJ88 = cardDefaults.m1853cardColorsro_MJ88(jM4182copywmQWz5c, 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14);
        if (z) {
            j = j2;
            borderStrokeM266BorderStrokecXLIe8U = BorderStrokeKt.m266BorderStrokecXLIe8U(Dp.m6666constructorimpl(2), j);
        } else {
            j = j2;
            borderStrokeM266BorderStrokecXLIe8U = null;
        }
        final long j3 = j;
        CardKt.Card(modifierM272clickableXHw0xAI$default, null, cardColorsM1853cardColorsro_MJ88, null, borderStrokeM266BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(1236998765, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$4$1$1$2$1$1$1$1.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                invoke(columnScope, composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope Card, Composer composer2, int i6) {
                Intrinsics.checkNotNullParameter(Card, "$this$Card");
                ComposerKt.sourceInformation(composer2, "C129@6028L950:LogBowelScreen.kt#f9gjzf");
                if ((i6 & 17) == 16 && composer2.getSkipping()) {
                    composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1236998765, i6, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogBowelScreen.kt:129)");
                }
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), 0.0f, 1, null);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(2));
                int i7 = i5;
                long j4 = j3;
                BristolType bristolType = bristolTypeFromInt;
                boolean z2 = z;
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, centerHorizontally, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i8 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor);
                } else {
                    composer2.useNode();
                }
                Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composer2);
                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = (i8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i10 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -7890214, "C134@6403L10,134@6367L146,136@6592L10,136@6550L181,138@6816L10,139@6901L11,138@6768L176:LogBowelScreen.kt#f9gjzf");
                TextKt.m2717Text4IGK_g(String.valueOf(i7), (Modifier) null, j4, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineSmall(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                String label = bristolType.getLabel();
                TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall();
                composer2.startReplaceGroup(138301771);
                ComposerKt.sourceInformation(composer2, "137@6702L11");
                long onSurfaceVariant = z2 ? j4 : MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                composer2.endReplaceGroup();
                TextKt.m2717Text4IGK_g(label, (Modifier) null, onSurfaceVariant, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, composer2, 0, 0, 65530);
                TextKt.m2717Text4IGK_g(bristolType.getDescription(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 3072, 57338);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 10);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
