package com.foodrankchallenge.ui.screens.digestive;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.hilt.navigation.compose.HiltViewModelKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.profileinstaller.ProfileVerifier;
import com.foodrankchallenge.domain.model.DigestiveSymptomType;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LogSymptomScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002"}, d2 = {"LogSymptomScreen", "", "onNavigateBack", "Lkotlin/Function0;", "viewModel", "Lcom/foodrankchallenge/ui/screens/digestive/LogSymptomViewModel;", "(Lkotlin/jvm/functions/Function0;Lcom/foodrankchallenge/ui/screens/digestive/LogSymptomViewModel;Landroidx/compose/runtime/Composer;II)V", "app_debug", "state", "Lcom/foodrankchallenge/ui/screens/digestive/LogSymptomUiState;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LogSymptomScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: LogSymptomScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ State<LogSymptomUiState> $state$delegate;
        final /* synthetic */ LogSymptomViewModel $viewModel;

        AnonymousClass3(State<LogSymptomUiState> state, LogSymptomViewModel logSymptomViewModel) {
            this.$state$delegate = state;
            this.$viewModel = logSymptomViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(final State state, final LogSymptomViewModel logSymptomViewModel, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-364144091, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C71@3147L394,71@3106L435:LogSymptomScreen.kt#f9gjzf");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-364144091, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:71)");
                    }
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    final State<LogSymptomUiState> state2 = state;
                    CardKt.Card(modifierFillMaxWidth$default, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(301775731, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope Card, Composer composer2, int i2) {
                            Function0<ComposeUiNode> function0;
                            Intrinsics.checkNotNullParameter(Card, "$this$Card");
                            ComposerKt.sourceInformation(composer2, "C72@3169L354:LogSymptomScreen.kt#f9gjzf");
                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(301775731, i2, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:72)");
                            }
                            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            State<LogSymptomUiState> state3 = state2;
                            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM684padding3ABfNKs);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int i3 = ((((390 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                function0 = constructor;
                                composer2.createNode(function0);
                            } else {
                                function0 = constructor;
                                composer2.useNode();
                            }
                            Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composer2);
                            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            int i4 = (i3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            int i5 = ((390 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, 415683685, "C73@3316L10,73@3283L56,74@3364L28,75@3479L10,75@3417L84:LogSymptomScreen.kt#f9gjzf");
                            TextKt.m2717Text4IGK_g("📅", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, 6, 0, 65534);
                            SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer2, 6);
                            TextKt.m2717Text4IGK_g(LogSymptomScreenKt.LogSymptomScreen$lambda$0(state3).getDate() + "  ·  " + LogSymptomScreenKt.LogSymptomScreen$lambda$0(state3).getTime(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), composer2, 0, 0, 65534);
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
                    }, composer, 54), composer, 196614, 30);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-751978546, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Function0<ComposeUiNode> function0;
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C82@3630L1520:LogSymptomScreen.kt#f9gjzf");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-751978546, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:82)");
                    }
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(10));
                    State<LogSymptomUiState> state2 = state;
                    LogSymptomViewModel logSymptomViewModel2 = logSymptomViewModel;
                    ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i2 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        function0 = constructor;
                        composer.createNode(function0);
                    } else {
                        function0 = constructor;
                        composer.useNode();
                    }
                    Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composer);
                    Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = (i2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i4 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer, -1874428048, "C83@3762L10,83@3710L109,87@4193L939,87@4083L1049:LogSymptomScreen.kt#f9gjzf");
                    TextKt.m2717Text4IGK_g("¿Qué síntomas tienes?", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), composer, 196614, 0, 65502);
                    composer.startReplaceGroup(-60462461);
                    ComposerKt.sourceInformation(composer, "85@3967L10,85@4011L11,85@3904L136");
                    if (LogSymptomScreenKt.LogSymptomScreen$lambda$0(state2).getSelectedSymptoms().isEmpty()) {
                        TextKt.m2717Text4IGK_g("Selecciona uno o varios síntomas", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 6, 0, 65530);
                    }
                    composer.endReplaceGroup();
                    FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8)), Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(1656711379, true, new LogSymptomScreenKt$LogSymptomScreen$3$1$1$2$1$1(logSymptomViewModel2, state2), composer, 54), composer, 1573296, 57);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
            if (!LogSymptomScreenKt.LogSymptomScreen$lambda$0(state).getSelectedSymptoms().isEmpty()) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-605124054, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$3

                    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: LogSymptomScreen.kt */
                    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ State<LogSymptomUiState> $state$delegate;
                        final /* synthetic */ LogSymptomViewModel $viewModel;

                        AnonymousClass1(State<LogSymptomUiState> state, LogSymptomViewModel logSymptomViewModel) {
                            this.$state$delegate = state;
                            this.$viewModel = logSymptomViewModel;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(LogSymptomViewModel logSymptomViewModel, DigestiveSymptomType digestiveSymptomType, float f) {
                            logSymptomViewModel.onIntensityChange(digestiveSymptomType.name(), (int) f);
                            return Unit.INSTANCE;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope ElevatedCard, Composer composer, int i) {
                            Function0<ComposeUiNode> function0;
                            Function0<ComposeUiNode> function1;
                            Function0<ComposeUiNode> function2;
                            Object obj;
                            Intrinsics.checkNotNullParameter(ElevatedCard, "$this$ElevatedCard");
                            ComposerKt.sourceInformation(composer, "C110@5384L1494:LogSymptomScreen.kt#f9gjzf");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-984502577, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:110)");
                            }
                            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
                            State<LogSymptomUiState> state = this.$state$delegate;
                            final LogSymptomViewModel logSymptomViewModel = this.$viewModel;
                            char c = '6';
                            String str = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
                            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Alignment.Horizontal start = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, start, composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            int i2 = (54 << 3) & 112;
                            String str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684padding3ABfNKs);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int i3 = ((i2 << 6) & 896) | 6;
                            String str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer.startReusableNode();
                            if (composer.getInserting()) {
                                function0 = constructor;
                                composer.createNode(function0);
                            } else {
                                function0 = constructor;
                                composer.useNode();
                            }
                            Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composer);
                            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            int i4 = (i3 >> 6) & 14;
                            boolean z = false;
                            String str4 = "C88@4444L9:Column.kt#2w3rfo";
                            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i5 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer, 418004593, "C114@5643L10,114@5590L109:LogSymptomScreen.kt#f9gjzf");
                            TextKt.m2717Text4IGK_g("Intensidad por síntoma", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), composer, 196614, 0, 65502);
                            composer.startReplaceGroup(-1094889647);
                            ComposerKt.sourceInformation(composer, "*117@5883L939");
                            List<DigestiveSymptomType> selectedSymptoms = LogSymptomScreenKt.LogSymptomScreen$lambda$0(state).getSelectedSymptoms();
                            boolean z2 = false;
                            for (final DigestiveSymptomType digestiveSymptomType : selectedSymptoms) {
                                List<DigestiveSymptomType> list = selectedSymptoms;
                                State<LogSymptomUiState> state2 = state;
                                char c2 = c;
                                Integer num = LogSymptomScreenKt.LogSymptomScreen$lambda$0(state).getIntensities().get(digestiveSymptomType.name());
                                int iIntValue = num != null ? num.intValue() : 5;
                                boolean z3 = z;
                                boolean z4 = z2;
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(2));
                                ComposerKt.sourceInformationMarkerStart(composer, -483455358, str);
                                Modifier.Companion companion = Modifier.INSTANCE;
                                String str5 = str;
                                Alignment.Horizontal horizontal = start;
                                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str2);
                                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int i6 = ((((48 << 3) & 112) << 6) & 896) | 6;
                                MeasurePolicy measurePolicy = measurePolicyColumnMeasurePolicy;
                                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str3);
                                if (!(composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer.startReusableNode();
                                if (composer.getInserting()) {
                                    function1 = constructor2;
                                    composer.createNode(function1);
                                } else {
                                    function1 = constructor2;
                                    composer.useNode();
                                }
                                Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer);
                                int i7 = i2;
                                Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                int i8 = (i6 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer, -384784025, str4);
                                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                int i9 = ((48 >> 6) & 112) | 6;
                                String str6 = str4;
                                ComposerKt.sourceInformationMarkerStart(composer, -842611337, "C118@5978L475,125@6623L54,123@6490L298:LogSymptomScreen.kt#f9gjzf");
                                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str2);
                                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                                String str7 = str2;
                                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
                                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                int i10 = ((((54 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str3);
                                if (!(composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer.startReusableNode();
                                if (composer.getInserting()) {
                                    function2 = constructor3;
                                    composer.createNode(function2);
                                } else {
                                    function2 = constructor3;
                                    composer.useNode();
                                }
                                String str8 = str3;
                                Composer composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer);
                                Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                    composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                    composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                int i11 = (i10 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                int i12 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer, 1228703921, "C119@6168L10,119@6110L80,120@6275L10,121@6363L11,120@6231L184:LogSymptomScreen.kt#f9gjzf");
                                TextKt.m2717Text4IGK_g(digestiveSymptomType.getEmoji() + " " + digestiveSymptomType.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, 0, 0, 65534);
                                TextKt.m2717Text4IGK_g(iIntValue + "/10", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                float f = iIntValue;
                                composer.startReplaceGroup(-1135539784);
                                ComposerKt.sourceInformation(composer, "CC(remember):LogSymptomScreen.kt#9igjgp");
                                boolean zChangedInstance = composer.changedInstance(logSymptomViewModel) | composer.changed(digestiveSymptomType);
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    obj = 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0521: CONSTRUCTOR (r13v24 'obj' java.lang.Object) = 
                                          (r7v2 'logSymptomViewModel' com.foodrankchallenge.ui.screens.digestive.LogSymptomViewModel A[DONT_INLINE])
                                          (r2v13 'digestiveSymptomType' com.foodrankchallenge.domain.model.DigestiveSymptomType A[DONT_INLINE])
                                         A[MD:(com.foodrankchallenge.ui.screens.digestive.LogSymptomViewModel, com.foodrankchallenge.domain.model.DigestiveSymptomType):void (m)] call: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$3$1$$ExternalSyntheticLambda0.<init>(com.foodrankchallenge.ui.screens.digestive.LogSymptomViewModel, com.foodrankchallenge.domain.model.DigestiveSymptomType):void type: CONSTRUCTOR in method: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$3.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: classes8.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:207)
                                        	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 31 more
                                        */
                                    /*
                                        Method dump skipped, instruction units count: 1458
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$3.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                invoke(lazyItemScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyItemScope item, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(item, "$this$item");
                                ComposerKt.sourceInformation(composer, "C109@5358L1542,109@5309L1591:LogSymptomScreen.kt#f9gjzf");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-605124054, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:109)");
                                }
                                CardKt.ElevatedCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ComposableLambdaKt.rememberComposableLambda(-984502577, true, new AnonymousClass1(state, logSymptomViewModel), composer, 54), composer, 24582, 14);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), 3, null);
                    }
                    LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-501877267, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                            invoke(lazyItemScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(LazyItemScope item, Composer composer, int i) {
                            Object logSymptomScreenKt$LogSymptomScreen$3$1$1$4$1$1;
                            Intrinsics.checkNotNullParameter(item, "$this$item");
                            ComposerKt.sourceInformation(composer, "C139@7099L27,137@6993L316:LogSymptomScreen.kt#f9gjzf");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-501877267, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:137)");
                            }
                            String durationMinutes = LogSymptomScreenKt.LogSymptomScreen$lambda$0(state).getDurationMinutes();
                            LogSymptomViewModel logSymptomViewModel2 = logSymptomViewModel;
                            composer.startReplaceGroup(-2027976671);
                            ComposerKt.sourceInformation(composer, "CC(remember):LogSymptomScreen.kt#9igjgp");
                            boolean zChangedInstance = composer.changedInstance(logSymptomViewModel2);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                logSymptomScreenKt$LogSymptomScreen$3$1$1$4$1$1 = new LogSymptomScreenKt$LogSymptomScreen$3$1$1$4$1$1(logSymptomViewModel2);
                                composer.updateRememberedValue(logSymptomScreenKt$LogSymptomScreen$3$1$1$4$1$1);
                            } else {
                                logSymptomScreenKt$LogSymptomScreen$3$1$1$4$1$1 = objRememberedValue;
                            }
                            composer.endReplaceGroup();
                            OutlinedTextFieldKt.OutlinedTextField(durationMinutes, (Function1<? super String, Unit>) ((KFunction) logSymptomScreenKt$LogSymptomScreen$3$1$1$4$1$1), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$LogSymptomScreenKt.INSTANCE.m7237getLambda4$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 12582912, 0, 8257464);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), 3, null);
                    LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-251775988, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$5

                        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$5$1, reason: invalid class name */
                        /* JADX INFO: compiled from: LogSymptomScreen.kt */
                        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ State<LogSymptomUiState> $state$delegate;
                            final /* synthetic */ LogSymptomViewModel $viewModel;

                            AnonymousClass1(LogSymptomViewModel logSymptomViewModel, State<LogSymptomUiState> state) {
                                this.$viewModel = logSymptomViewModel;
                                this.$state$delegate = state;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$5$lambda$4$lambda$3(LogSymptomViewModel logSymptomViewModel, float f) {
                                logSymptomViewModel.onStressLevelChange((int) f);
                                return Unit.INSTANCE;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope ElevatedCard, Composer composer, int i) {
                                Function0<ComposeUiNode> function0;
                                Function0<ComposeUiNode> function1;
                                Function0<ComposeUiNode> function2;
                                Object obj;
                                Intrinsics.checkNotNullParameter(ElevatedCard, "$this$ElevatedCard");
                                ComposerKt.sourceInformation(composer, "C149@7453L1250:LogSymptomScreen.kt#f9gjzf");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1408159153, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:149)");
                                }
                                Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                                final LogSymptomViewModel logSymptomViewModel = this.$viewModel;
                                State<LogSymptomUiState> state = this.$state$delegate;
                                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684padding3ABfNKs);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                int i2 = ((((54 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer.startReusableNode();
                                if (composer.getInserting()) {
                                    function0 = constructor;
                                    composer.createNode(function0);
                                } else {
                                    function0 = constructor;
                                    composer.useNode();
                                }
                                Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composer);
                                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                int i3 = (i2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i4 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer, 419965994, "C150@7572L406:LogSymptomScreen.kt#f9gjzf");
                                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int i5 = ((((438 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer.startReusableNode();
                                if (composer.getInserting()) {
                                    function1 = constructor2;
                                    composer.createNode(function1);
                                } else {
                                    function1 = constructor2;
                                    composer.useNode();
                                }
                                Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer);
                                Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                int i6 = (i5 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                int i7 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer, 135503468, "C151@7791L10,151@7740L105,152@7926L25,152@7874L78:LogSymptomScreen.kt#f9gjzf");
                                TextKt.m2717Text4IGK_g("Estrés en el momento", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, 196614, 0, 65502);
                                boolean hasStress = LogSymptomScreenKt.LogSymptomScreen$lambda$0(state).getHasStress();
                                composer.startReplaceGroup(-549812484);
                                ComposerKt.sourceInformation(composer, "CC(remember):LogSymptomScreen.kt#9igjgp");
                                boolean zChangedInstance = composer.changedInstance(logSymptomViewModel);
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = (KFunction) new LogSymptomScreenKt$LogSymptomScreen$3$1$1$5$1$1$1$1$1(logSymptomViewModel);
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                SwitchKt.Switch(hasStress, (Function1) ((KFunction) objRememberedValue), null, null, false, null, null, composer, 0, 124);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                composer.startReplaceGroup(-1094818006);
                                ComposerKt.sourceInformation(composer, "155@8054L433,160@8576L45,160@8516L139");
                                if (LogSymptomScreenKt.LogSymptomScreen$lambda$0(state).getHasStress()) {
                                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                                    ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, Alignment.INSTANCE.getTop(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                                    CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
                                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                    int i8 = ((((54 << 3) & 112) << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!(composer.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer.startReusableNode();
                                    if (composer.getInserting()) {
                                        function2 = constructor3;
                                        composer.createNode(function2);
                                    } else {
                                        function2 = constructor3;
                                        composer.useNode();
                                    }
                                    Composer composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer);
                                    Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                        composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                        composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                    }
                                    Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i9 = (i8 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                    int i10 = ((54 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer, 135940041, "C156@8215L10,156@8178L60,157@8325L10,158@8405L11,157@8271L186:LogSymptomScreen.kt#f9gjzf");
                                    TextKt.m2717Text4IGK_g("Nivel:", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), composer, 6, 0, 65534);
                                    TextKt.m2717Text4IGK_g(LogSymptomScreenKt.LogSymptomScreen$lambda$0(state).getStressLevel() + "/10", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                                    ComposerKt.sourceInformationMarkerEnd(composer);
                                    ComposerKt.sourceInformationMarkerEnd(composer);
                                    composer.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer);
                                    ComposerKt.sourceInformationMarkerEnd(composer);
                                    ComposerKt.sourceInformationMarkerEnd(composer);
                                    float stressLevel = LogSymptomScreenKt.LogSymptomScreen$lambda$0(state).getStressLevel();
                                    composer.startReplaceGroup(-1094800303);
                                    ComposerKt.sourceInformation(composer, "CC(remember):LogSymptomScreen.kt#9igjgp");
                                    boolean zChangedInstance2 = composer.changedInstance(logSymptomViewModel);
                                    Object objRememberedValue2 = composer.rememberedValue();
                                    if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        obj = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0544: CONSTRUCTOR (r6v4 'obj' java.lang.Object) = (r6v3 'logSymptomViewModel' com.foodrankchallenge.ui.screens.digestive.LogSymptomViewModel A[DONT_INLINE]) A[MD:(com.foodrankchallenge.ui.screens.digestive.LogSymptomViewModel):void (m)] call: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$5$1$$ExternalSyntheticLambda0.<init>(com.foodrankchallenge.ui.screens.digestive.LogSymptomViewModel):void type: CONSTRUCTOR in method: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$5.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: classes8.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$5$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 31 more
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 1434
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$5.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                    invoke(lazyItemScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(LazyItemScope item, Composer composer, int i) {
                                    Intrinsics.checkNotNullParameter(item, "$this$item");
                                    ComposerKt.sourceInformation(composer, "C148@7431L1290,148@7382L1339:LogSymptomScreen.kt#f9gjzf");
                                    if ((i & 17) == 16 && composer.getSkipping()) {
                                        composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-251775988, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:148)");
                                    }
                                    CardKt.ElevatedCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ComposableLambdaKt.rememberComposableLambda(1408159153, true, new AnonymousClass1(logSymptomViewModel, state), composer, 54), composer, 24582, 14);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }), 3, null);
                            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1674709, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$6
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                    invoke(lazyItemScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(LazyItemScope item, Composer composer, int i) {
                                    Object logSymptomScreenKt$LogSymptomScreen$3$1$1$6$1$1;
                                    Intrinsics.checkNotNullParameter(item, "$this$item");
                                    ComposerKt.sourceInformation(composer, "C170@8899L29,168@8798L313:LogSymptomScreen.kt#f9gjzf");
                                    if ((i & 17) == 16 && composer.getSkipping()) {
                                        composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1674709, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:168)");
                                    }
                                    String medication = LogSymptomScreenKt.LogSymptomScreen$lambda$0(state).getMedication();
                                    LogSymptomViewModel logSymptomViewModel2 = logSymptomViewModel;
                                    composer.startReplaceGroup(-2027919069);
                                    ComposerKt.sourceInformation(composer, "CC(remember):LogSymptomScreen.kt#9igjgp");
                                    boolean zChangedInstance = composer.changedInstance(logSymptomViewModel2);
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        logSymptomScreenKt$LogSymptomScreen$3$1$1$6$1$1 = new LogSymptomScreenKt$LogSymptomScreen$3$1$1$6$1$1(logSymptomViewModel2);
                                        composer.updateRememberedValue(logSymptomScreenKt$LogSymptomScreen$3$1$1$6$1$1);
                                    } else {
                                        logSymptomScreenKt$LogSymptomScreen$3$1$1$6$1$1 = objRememberedValue;
                                    }
                                    composer.endReplaceGroup();
                                    OutlinedTextFieldKt.OutlinedTextField(medication, (Function1<? super String, Unit>) ((KFunction) logSymptomScreenKt$LogSymptomScreen$3$1$1$6$1$1), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$LogSymptomScreenKt.INSTANCE.m7238getLambda5$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 12582912, 0, 8257464);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }), 3, null);
                            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(248426570, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$7
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                    invoke(lazyItemScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(LazyItemScope item, Composer composer, int i) {
                                    Object logSymptomScreenKt$LogSymptomScreen$3$1$1$7$1$1;
                                    Intrinsics.checkNotNullParameter(item, "$this$item");
                                    ComposerKt.sourceInformation(composer, "C180@9259L24,179@9183L246:LogSymptomScreen.kt#f9gjzf");
                                    if ((i & 17) == 16 && composer.getSkipping()) {
                                        composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(248426570, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:179)");
                                    }
                                    String notes = LogSymptomScreenKt.LogSymptomScreen$lambda$0(state).getNotes();
                                    LogSymptomViewModel logSymptomViewModel2 = logSymptomViewModel;
                                    composer.startReplaceGroup(-2027907554);
                                    ComposerKt.sourceInformation(composer, "CC(remember):LogSymptomScreen.kt#9igjgp");
                                    boolean zChangedInstance = composer.changedInstance(logSymptomViewModel2);
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        logSymptomScreenKt$LogSymptomScreen$3$1$1$7$1$1 = new LogSymptomScreenKt$LogSymptomScreen$3$1$1$7$1$1(logSymptomViewModel2);
                                        composer.updateRememberedValue(logSymptomScreenKt$LogSymptomScreen$3$1$1$7$1$1);
                                    } else {
                                        logSymptomScreenKt$LogSymptomScreen$3$1$1$7$1$1 = objRememberedValue;
                                    }
                                    composer.endReplaceGroup();
                                    OutlinedTextFieldKt.OutlinedTextField(notes, (Function1<? super String, Unit>) ((KFunction) logSymptomScreenKt$LogSymptomScreen$3$1$1$7$1$1), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$LogSymptomScreenKt.INSTANCE.m7239getLambda6$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 3, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 100663296, 0, 8126392);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }), 3, null);
                            final String error = LogSymptomScreenKt.LogSymptomScreen$lambda$0(state).getError();
                            if (error != null) {
                                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(802091845, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$8$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                        invoke(lazyItemScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                                        Intrinsics.checkNotNullParameter(item, "$this$item");
                                        ComposerKt.sourceInformation(composer, "C188@9588L11,188@9546L69,188@9617L136,188@9519L234:LogSymptomScreen.kt#f9gjzf");
                                        if ((i & 17) == 16 && composer.getSkipping()) {
                                            composer.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(802091845, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:188)");
                                        }
                                        CardColors cardColorsM1853cardColorsro_MJ88 = CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getErrorContainer(), 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14);
                                        final String str = error;
                                        CardKt.Card(null, null, cardColorsM1853cardColorsro_MJ88, null, null, ComposableLambdaKt.rememberComposableLambda(1953564343, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$8$1.1
                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                                                invoke(columnScope, composer2, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(ColumnScope Card, Composer composer2, int i2) {
                                                Intrinsics.checkNotNullParameter(Card, "$this$Card");
                                                ComposerKt.sourceInformation(composer2, "C189@9710L10,189@9643L88:LogSymptomScreen.kt#f9gjzf");
                                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                                    composer2.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1953564343, i2, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:189)");
                                                }
                                                TextKt.m2717Text4IGK_g(str, PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(12)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 48, 0, 65532);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 27);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }), 3, null);
                            }
                            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(498527849, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$9
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                    invoke(lazyItemScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(LazyItemScope item, Composer composer, int i) {
                                    Object logSymptomScreenKt$LogSymptomScreen$3$1$1$9$1$1;
                                    Intrinsics.checkNotNullParameter(item, "$this$item");
                                    ComposerKt.sourceInformation(composer, "C196@9860L15,199@10028L222,195@9822L428,203@10267L30:LogSymptomScreen.kt#f9gjzf");
                                    if ((i & 17) == 16 && composer.getSkipping()) {
                                        composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(498527849, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:195)");
                                    }
                                    LogSymptomViewModel logSymptomViewModel2 = logSymptomViewModel;
                                    composer.startReplaceGroup(-2027888331);
                                    ComposerKt.sourceInformation(composer, "CC(remember):LogSymptomScreen.kt#9igjgp");
                                    boolean zChangedInstance = composer.changedInstance(logSymptomViewModel2);
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        logSymptomScreenKt$LogSymptomScreen$3$1$1$9$1$1 = new LogSymptomScreenKt$LogSymptomScreen$3$1$1$9$1$1(logSymptomViewModel2);
                                        composer.updateRememberedValue(logSymptomScreenKt$LogSymptomScreen$3$1$1$9$1$1);
                                    } else {
                                        logSymptomScreenKt$LogSymptomScreen$3$1$1$9$1$1 = objRememberedValue;
                                    }
                                    composer.endReplaceGroup();
                                    Function0 function0 = (Function0) ((KFunction) logSymptomScreenKt$LogSymptomScreen$3$1$1$9$1$1);
                                    Modifier modifierM715height3ABfNKs = SizeKt.m715height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(52));
                                    boolean z = LogSymptomScreenKt.LogSymptomScreen$lambda$0(state).getCanSave() && !LogSymptomScreenKt.LogSymptomScreen$lambda$0(state).isSaving();
                                    final State<LogSymptomUiState> state2 = state;
                                    ButtonKt.Button(function0, modifierM715height3ABfNKs, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1287566215, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$1$1$9.2
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                            invoke(rowScope, composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope Button, Composer composer2, int i2) {
                                            Intrinsics.checkNotNullParameter(Button, "$this$Button");
                                            ComposerKt.sourceInformation(composer2, "C:LogSymptomScreen.kt#f9gjzf");
                                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                                composer2.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1287566215, i2, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogSymptomScreen.kt:200)");
                                            }
                                            if (LogSymptomScreenKt.LogSymptomScreen$lambda$0(state2).isSaving()) {
                                                composer2.startReplaceGroup(-60263256);
                                                ComposerKt.sourceInformation(composer2, "200@10070L67");
                                                ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20)), 0L, Dp.m6666constructorimpl(2), 0L, 0, composer2, 390, 26);
                                                composer2.endReplaceGroup();
                                            } else {
                                                composer2.startReplaceGroup(-60260278);
                                                ComposerKt.sourceInformation(composer2, "201@10209L10,201@10163L69");
                                                TextKt.m2717Text4IGK_g("Guardar síntoma", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, 6, 0, 65534);
                                                composer2.endReplaceGroup();
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer, 54), composer, 805306416, 504);
                                    SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(24)), composer, 6);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }), 3, null);
                            return Unit.INSTANCE;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
                            invoke(paddingValues, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(PaddingValues padding, Composer composer, int i) {
                            Object obj;
                            Intrinsics.checkNotNullParameter(padding, "padding");
                            ComposerKt.sourceInformation(composer, "C68@3044L7277,64@2845L7476:LogSymptomScreen.kt#f9gjzf");
                            int i2 = i;
                            if ((i & 6) == 0) {
                                i2 |= composer.changed(padding) ? 4 : 2;
                            }
                            int i3 = i2;
                            if ((i3 & 19) == 18 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1241664057, i3, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous> (LogSymptomScreen.kt:64)");
                            }
                            Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
                            PaddingValues paddingValuesM677PaddingValues0680j_4 = PaddingKt.m677PaddingValues0680j_4(Dp.m6666constructorimpl(16));
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(20));
                            composer.startReplaceGroup(594188182);
                            ComposerKt.sourceInformation(composer, "CC(remember):LogSymptomScreen.kt#9igjgp");
                            boolean zChanged = composer.changed(this.$state$delegate) | composer.changedInstance(this.$viewModel);
                            final State<LogSymptomUiState> state = this.$state$delegate;
                            final LogSymptomViewModel logSymptomViewModel = this.$viewModel;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$LogSymptomScreen$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return LogSymptomScreenKt.AnonymousClass3.invoke$lambda$2$lambda$1(state, logSymptomViewModel, (LazyListScope) obj2);
                                    }
                                };
                                composer.updateRememberedValue(obj);
                            } else {
                                obj = objRememberedValue;
                            }
                            composer.endReplaceGroup();
                            LazyDslKt.LazyColumn(modifierPadding, null, paddingValuesM677PaddingValues0680j_4, false, horizontalOrVerticalM564spacedBy0680j_4, null, null, false, (Function1) obj, composer, 24960, 234);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    /* JADX WARN: Code duplicated, block: B:51:0x0110  */
                    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
                    /* JADX WARN: Code duplicated, block: B:55:0x0145  */
                    /* JADX WARN: Code duplicated, block: B:62:0x015b  */
                    /* JADX WARN: Code duplicated, block: B:65:0x01c1  */
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    public static final void LogSymptomScreen(final Function0<Unit> onNavigateBack, LogSymptomViewModel logSymptomViewModel, Composer composer, final int i, final int i2) {
                        final LogSymptomViewModel logSymptomViewModel2;
                        int i3;
                        LogSymptomViewModel logSymptomViewModel3;
                        State stateCollectAsStateWithLifecycle;
                        boolean z;
                        boolean z2;
                        Object logSymptomScreenKt$LogSymptomScreen$1$1;
                        Composer composer2;
                        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
                        Composer composerStartRestartGroup = composer.startRestartGroup(1657241322);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LogSymptomScreen)53@2418L29,54@2482L39,54@2452L69,57@2554L263,63@2824L7503,56@2527L7800:LogSymptomScreen.kt#f9gjzf");
                        int i4 = i;
                        if ((i2 & 1) != 0) {
                            i4 |= 6;
                        } else if ((i & 6) == 0) {
                            i4 |= composerStartRestartGroup.changedInstance(onNavigateBack) ? 4 : 2;
                        }
                        if ((i & 48) == 0) {
                            if ((i2 & 2) == 0) {
                                logSymptomViewModel2 = logSymptomViewModel;
                                int i5 = composerStartRestartGroup.changedInstance(logSymptomViewModel2) ? 32 : 16;
                                i4 |= i5;
                            } else {
                                logSymptomViewModel2 = logSymptomViewModel;
                            }
                            i4 |= i5;
                        } else {
                            logSymptomViewModel2 = logSymptomViewModel;
                        }
                        int i6 = i4;
                        if ((i6 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            composer2 = composerStartRestartGroup;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "51@2363L15");
                            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if ((i2 & 2) != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1890788296);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(hiltViewModel)P(1)*45@1969L7,50@2112L47,51@2171L54:HiltViewModel.kt#9mcars");
                                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composerStartRestartGroup, LocalViewModelStoreOwner.$stable);
                                    if (current == null) {
                                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                                    }
                                    ViewModelProvider.Factory factoryCreateHiltViewModelFactory = HiltViewModelKt.createHiltViewModelFactory(current, composerStartRestartGroup, 0 & 14);
                                    int i7 = (0 & 14) | (0 & 112);
                                    composerStartRestartGroup.startReplaceableGroup(1729797275);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(viewModel)P(3,2,1)*80@3834L7,90@4209L68:ViewModel.kt#3tja67");
                                    ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) LogSymptomViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i7 << 3) & 896) | 36936, 0);
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    i3 = i6 & (-113);
                                    logSymptomViewModel3 = (LogSymptomViewModel) viewModel;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1657241322, i3, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen (LogSymptomScreen.kt:52)");
                                }
                                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(logSymptomViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                                Boolean boolValueOf = Boolean.valueOf(LogSymptomScreen$lambda$0(stateCollectAsStateWithLifecycle).getSuccess());
                                composerStartRestartGroup.startReplaceGroup(1929847313);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LogSymptomScreen.kt#9igjgp");
                                boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
                                if ((i3 & 14) == 4) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                z2 = zChanged | z;
                                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    logSymptomScreenKt$LogSymptomScreen$1$1 = new LogSymptomScreenKt$LogSymptomScreen$1$1(onNavigateBack, stateCollectAsStateWithLifecycle, null);
                                    composerStartRestartGroup.updateRememberedValue(logSymptomScreenKt$LogSymptomScreen$1$1);
                                } else {
                                    logSymptomScreenKt$LogSymptomScreen$1$1 = objRememberedValue;
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) logSymptomScreenKt$LogSymptomScreen$1$1, composerStartRestartGroup, 0);
                                LogSymptomViewModel logSymptomViewModel4 = logSymptomViewModel3;
                                composer2 = composerStartRestartGroup;
                                ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(2135438510, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt.LogSymptomScreen.2
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i8) {
                                        ComposerKt.sourceInformation(composer3, "C60@2697L96,58@2568L239:LogSymptomScreen.kt#f9gjzf");
                                        if ((i8 & 3) == 2 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(2135438510, i8, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous> (LogSymptomScreen.kt:58)");
                                        }
                                        Function2<Composer, Integer, Unit> function2M7234getLambda1$app_debug = ComposableSingletons$LogSymptomScreenKt.INSTANCE.m7234getLambda1$app_debug();
                                        final Function0<Unit> function0 = onNavigateBack;
                                        AppBarKt.m1797TopAppBarGHTll3U(function2M7234getLambda1$app_debug, null, ComposableLambdaKt.rememberComposableLambda(-279547992, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt.LogSymptomScreen.2.1
                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                invoke(composer4, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer4, int i9) {
                                                ComposerKt.sourceInformation(composer4, "C60@2699L92:LogSymptomScreen.kt#f9gjzf");
                                                if ((i9 & 3) == 2 && composer4.getSkipping()) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-279547992, i9, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous> (LogSymptomScreen.kt:60)");
                                                }
                                                IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$LogSymptomScreenKt.INSTANCE.m7235getLambda2$app_debug(), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer3, 54), null, 0.0f, null, null, null, composer3, 390, ExponentialBackoffSender.RND_MAX);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1241664057, true, new AnonymousClass3(stateCollectAsStateWithLifecycle, logSymptomViewModel3), composerStartRestartGroup, 54), composer2, 805306416, 509);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                logSymptomViewModel2 = logSymptomViewModel4;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i2 & 2) != 0) {
                                    i6 &= -113;
                                }
                            }
                            int i8 = i6;
                            logSymptomViewModel3 = logSymptomViewModel2;
                            i3 = i8;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1657241322, i3, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen (LogSymptomScreen.kt:52)");
                            }
                            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(logSymptomViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                            Boolean boolValueOf2 = Boolean.valueOf(LogSymptomScreen$lambda$0(stateCollectAsStateWithLifecycle).getSuccess());
                            composerStartRestartGroup.startReplaceGroup(1929847313);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LogSymptomScreen.kt#9igjgp");
                            boolean zChanged2 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
                            if ((i3 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            z2 = zChanged2 | z;
                            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (z2) {
                                logSymptomScreenKt$LogSymptomScreen$1$1 = new LogSymptomScreenKt$LogSymptomScreen$1$1(onNavigateBack, stateCollectAsStateWithLifecycle, null);
                                composerStartRestartGroup.updateRememberedValue(logSymptomScreenKt$LogSymptomScreen$1$1);
                            } else {
                                logSymptomScreenKt$LogSymptomScreen$1$1 = new LogSymptomScreenKt$LogSymptomScreen$1$1(onNavigateBack, stateCollectAsStateWithLifecycle, null);
                                composerStartRestartGroup.updateRememberedValue(logSymptomScreenKt$LogSymptomScreen$1$1);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) logSymptomScreenKt$LogSymptomScreen$1$1, composerStartRestartGroup, 0);
                            LogSymptomViewModel logSymptomViewModel5 = logSymptomViewModel3;
                            composer2 = composerStartRestartGroup;
                            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(2135438510, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt.LogSymptomScreen.2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i9) {
                                    ComposerKt.sourceInformation(composer3, "C60@2697L96,58@2568L239:LogSymptomScreen.kt#f9gjzf");
                                    if ((i9 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2135438510, i9, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous> (LogSymptomScreen.kt:58)");
                                    }
                                    Function2<Composer, Integer, Unit> function2M7234getLambda1$app_debug = ComposableSingletons$LogSymptomScreenKt.INSTANCE.m7234getLambda1$app_debug();
                                    final Function0<Unit> function0 = onNavigateBack;
                                    AppBarKt.m1797TopAppBarGHTll3U(function2M7234getLambda1$app_debug, null, ComposableLambdaKt.rememberComposableLambda(-279547992, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt.LogSymptomScreen.2.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                            invoke(composer4, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer4, int i10) {
                                            ComposerKt.sourceInformation(composer4, "C60@2699L92:LogSymptomScreen.kt#f9gjzf");
                                            if ((i10 & 3) == 2 && composer4.getSkipping()) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-279547992, i10, -1, "com.foodrankchallenge.ui.screens.digestive.LogSymptomScreen.<anonymous>.<anonymous> (LogSymptomScreen.kt:60)");
                                            }
                                            IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$LogSymptomScreenKt.INSTANCE.m7235getLambda2$app_debug(), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer3, 54), null, 0.0f, null, null, null, composer3, 390, ExponentialBackoffSender.RND_MAX);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1241664057, true, new AnonymousClass3(stateCollectAsStateWithLifecycle, logSymptomViewModel3), composerStartRestartGroup, 54), composer2, 805306416, 509);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            logSymptomViewModel2 = logSymptomViewModel5;
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.digestive.LogSymptomScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return LogSymptomScreenKt.LogSymptomScreen$lambda$2(onNavigateBack, logSymptomViewModel2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final LogSymptomUiState LogSymptomScreen$lambda$0(State<LogSymptomUiState> state) {
                        return state.getValue();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit LogSymptomScreen$lambda$2(Function0 function0, LogSymptomViewModel logSymptomViewModel, int i, int i2, Composer composer, int i3) {
                        LogSymptomScreen(function0, logSymptomViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        return Unit.INSTANCE;
                    }
                }
