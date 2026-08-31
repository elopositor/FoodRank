package com.foodrankchallenge.ui.screens.digestive;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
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
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SliderKt;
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
import com.foodrankchallenge.domain.model.HealthWarning;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.messaging.Constants;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LogBowelScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a1\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\rH\u0003¢\u0006\u0002\u0010\u000e\u001a;\u0010\u000f\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002"}, d2 = {"LogBowelScreen", "", "onNavigateBack", "Lkotlin/Function0;", "viewModel", "Lcom/foodrankchallenge/ui/screens/digestive/LogBowelViewModel;", "(Lkotlin/jvm/functions/Function0;Lcom/foodrankchallenge/ui/screens/digestive/LogBowelViewModel;Landroidx/compose/runtime/Composer;II)V", "LabeledSlider", Constants.ScionAnalytics.PARAM_LABEL, "", Values.VECTOR_MAP_VECTORS_KEY, "", "onValueChange", "Lkotlin/Function1;", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ToggleRow", "", "onChange", "warningColor", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;II)V", "app_debug", "state", "Lcom/foodrankchallenge/ui/screens/digestive/LogBowelUiState;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LogBowelScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: LogBowelScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ State<LogBowelUiState> $state$delegate;
        final /* synthetic */ LogBowelViewModel $viewModel;

        AnonymousClass4(State<LogBowelUiState> state, LogBowelViewModel logBowelViewModel) {
            this.$state$delegate = state;
            this.$viewModel = logBowelViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(final State state, final LogBowelViewModel logBowelViewModel, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-419754915, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$4$1$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C96@4155L394,96@4114L435:LogBowelScreen.kt#f9gjzf");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-419754915, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogBowelScreen.kt:96)");
                    }
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    final State<LogBowelUiState> state2 = state;
                    CardKt.Card(modifierFillMaxWidth$default, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1832566827, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$4$1$1$1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope Card, Composer composer2, int i2) {
                            Function0<ComposeUiNode> function0;
                            Intrinsics.checkNotNullParameter(Card, "$this$Card");
                            ComposerKt.sourceInformation(composer2, "C97@4177L354:LogBowelScreen.kt#f9gjzf");
                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1832566827, i2, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogBowelScreen.kt:97)");
                            }
                            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            State<LogBowelUiState> state3 = state2;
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
                            ComposerKt.sourceInformationMarkerStart(composer2, -1846461347, "C98@4324L10,98@4291L56,99@4372L28,100@4487L10,100@4425L84:LogBowelScreen.kt#f9gjzf");
                            TextKt.m2717Text4IGK_g("📅", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, 6, 0, 65534);
                            SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer2, 6);
                            TextKt.m2717Text4IGK_g(LogBowelScreenKt.LogBowelScreen$lambda$0(state3).getDate() + "  ·  " + LogBowelScreenKt.LogBowelScreen$lambda$0(state3).getTime(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), composer2, 0, 0, 65534);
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
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1265967930, true, new LogBowelScreenKt$LogBowelScreen$4$1$1$2(state, logBowelViewModel)), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1383604699, true, new LogBowelScreenKt$LogBowelScreen$4$1$1$3(logBowelViewModel, state)), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1501241468, true, new LogBowelScreenKt$LogBowelScreen$4$1$1$4(logBowelViewModel, state)), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1618878237, true, new LogBowelScreenKt$LogBowelScreen$4$1$1$5(logBowelViewModel, state)), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1736515006, true, new LogBowelScreenKt$LogBowelScreen$4$1$1$6(logBowelViewModel, state)), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1854151775, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$4$1$1$7
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C211@10439L908,211@10398L949:LogBowelScreen.kt#f9gjzf");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1854151775, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogBowelScreen.kt:211)");
                    }
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    final LogBowelViewModel logBowelViewModel2 = logBowelViewModel;
                    final State<LogBowelUiState> state2 = state;
                    CardKt.Card(modifierFillMaxWidth$default, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-2036474897, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$4$1$1$7.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope Card, Composer composer2, int i2) {
                            Function0<ComposeUiNode> function0;
                            LogBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$1$1 logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$1$1;
                            LogBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$2$1 logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$2$1;
                            LogBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$3$1 logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$3$1;
                            LogBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$4$1 logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$4$1;
                            Intrinsics.checkNotNullParameter(Card, "$this$Card");
                            ComposerKt.sourceInformation(composer2, "C212@10461L868:LogBowelScreen.kt#f9gjzf");
                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2036474897, i2, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogBowelScreen.kt:212)");
                            }
                            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(2));
                            LogBowelViewModel logBowelViewModel3 = logBowelViewModel2;
                            State<LogBowelUiState> state3 = state2;
                            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM684padding3ABfNKs);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int i3 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
                            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            int i4 = (i3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i5 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, -1840206880, "C213@10638L10,213@10580L114,214@10719L63,215@10844L26,215@10807L64,216@10949L29,216@10896L83,217@11040L24,217@11004L61,221@11208L24,218@11090L217:LogBowelScreen.kt#f9gjzf");
                            TextKt.m2717Text4IGK_g("Características adicionales", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), composer2, 196614, 0, 65502);
                            DividerKt.m2096HorizontalDivider9IZ8Weo(PaddingKt.m686paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6666constructorimpl(8), 1, null), 0.0f, 0L, composer2, 6, 6);
                            boolean urgency = LogBowelScreenKt.LogBowelScreen$lambda$0(state3).getUrgency();
                            composer2.startReplaceGroup(-752090426);
                            ComposerKt.sourceInformation(composer2, "CC(remember):LogBowelScreen.kt#9igjgp");
                            boolean zChangedInstance = composer2.changedInstance(logBowelViewModel3);
                            Object objRememberedValue = composer2.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$1$1 = new LogBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$1$1(logBowelViewModel3);
                                composer2.updateRememberedValue(logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$1$1);
                            } else {
                                logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$1$1 = objRememberedValue;
                            }
                            composer2.endReplaceGroup();
                            LogBowelScreenKt.ToggleRow("Urgencia", urgency, (Function1) ((KFunction) logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$1$1), false, composer2, 6, 8);
                            boolean incomplete = LogBowelScreenKt.LogBowelScreen$lambda$0(state3).getIncomplete();
                            composer2.startReplaceGroup(-752087063);
                            ComposerKt.sourceInformation(composer2, "CC(remember):LogBowelScreen.kt#9igjgp");
                            boolean zChangedInstance2 = composer2.changedInstance(logBowelViewModel3);
                            Object objRememberedValue2 = composer2.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$2$1 = new LogBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$2$1(logBowelViewModel3);
                                composer2.updateRememberedValue(logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$2$1);
                            } else {
                                logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$2$1 = objRememberedValue2;
                            }
                            composer2.endReplaceGroup();
                            LogBowelScreenKt.ToggleRow("Evacuación incompleta", incomplete, (Function1) ((KFunction) logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$2$1), false, composer2, 6, 8);
                            boolean mucus = LogBowelScreenKt.LogBowelScreen$lambda$0(state3).getMucus();
                            composer2.startReplaceGroup(-752084156);
                            ComposerKt.sourceInformation(composer2, "CC(remember):LogBowelScreen.kt#9igjgp");
                            boolean zChangedInstance3 = composer2.changedInstance(logBowelViewModel3);
                            Object objRememberedValue3 = composer2.rememberedValue();
                            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$3$1 = new LogBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$3$1(logBowelViewModel3);
                                composer2.updateRememberedValue(logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$3$1);
                            } else {
                                logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$3$1 = objRememberedValue3;
                            }
                            composer2.endReplaceGroup();
                            LogBowelScreenKt.ToggleRow("Mucosidad", mucus, (Function1) ((KFunction) logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$3$1), false, composer2, 6, 8);
                            boolean blood = LogBowelScreenKt.LogBowelScreen$lambda$0(state3).getBlood();
                            composer2.startReplaceGroup(-752078780);
                            ComposerKt.sourceInformation(composer2, "CC(remember):LogBowelScreen.kt#9igjgp");
                            boolean zChangedInstance4 = composer2.changedInstance(logBowelViewModel3);
                            Object objRememberedValue4 = composer2.rememberedValue();
                            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$4$1 = new LogBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$4$1(logBowelViewModel3);
                                composer2.updateRememberedValue(logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$4$1);
                            } else {
                                logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$4$1 = objRememberedValue4;
                            }
                            composer2.endReplaceGroup();
                            LogBowelScreenKt.ToggleRow("Sangre", blood, (Function1) ((KFunction) logBowelScreenKt$LogBowelScreen$4$1$1$7$1$1$4$1), true, composer2, 3078, 0);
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
            if (LogBowelScreenKt.LogBowelScreen$lambda$0(state).getBlood()) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$LogBowelScreenKt.INSTANCE.m7227getLambda7$app_debug(), 3, null);
            }
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1971788544, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$4$1$1$8
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Object logBowelScreenKt$LogBowelScreen$4$1$1$8$1$1;
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C251@12527L24,249@12431L286:LogBowelScreen.kt#f9gjzf");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1971788544, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogBowelScreen.kt:249)");
                    }
                    String notes = LogBowelScreenKt.LogBowelScreen$lambda$0(state).getNotes();
                    LogBowelViewModel logBowelViewModel2 = logBowelViewModel;
                    composer.startReplaceGroup(1620378022);
                    ComposerKt.sourceInformation(composer, "CC(remember):LogBowelScreen.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(logBowelViewModel2);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        logBowelScreenKt$LogBowelScreen$4$1$1$8$1$1 = new LogBowelScreenKt$LogBowelScreen$4$1$1$8$1$1(logBowelViewModel2);
                        composer.updateRememberedValue(logBowelScreenKt$LogBowelScreen$4$1$1$8$1$1);
                    } else {
                        logBowelScreenKt$LogBowelScreen$4$1$1$8$1$1 = objRememberedValue;
                    }
                    composer.endReplaceGroup();
                    OutlinedTextFieldKt.OutlinedTextField(notes, (Function1<? super String, Unit>) ((KFunction) logBowelScreenKt$LogBowelScreen$4$1$1$8$1$1), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$LogBowelScreenKt.INSTANCE.m7228getLambda8$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 3, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 100663296, 0, 8126392);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
            final String error = LogBowelScreenKt.LogBowelScreen$lambda$0(state).getError();
            if (error != null) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(62897533, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$4$1$1$9$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        ComposerKt.sourceInformation(composer, "C261@12897L11,261@12855L69,261@12926L136,261@12828L234:LogBowelScreen.kt#f9gjzf");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(62897533, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogBowelScreen.kt:261)");
                        }
                        CardColors cardColorsM1853cardColorsro_MJ88 = CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getErrorContainer(), 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14);
                        final String str = error;
                        CardKt.Card(null, null, cardColorsM1853cardColorsro_MJ88, null, null, ComposableLambdaKt.rememberComposableLambda(-1568027025, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$4$1$1$9$1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                                invoke(columnScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope Card, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(Card, "$this$Card");
                                ComposerKt.sourceInformation(composer2, "C262@13019L10,262@12952L88:LogBowelScreen.kt#f9gjzf");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1568027025, i2, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogBowelScreen.kt:262)");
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
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-2089425313, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$4$1$1$10
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Object logBowelScreenKt$LogBowelScreen$4$1$1$10$1$1;
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C270@13189L15,273@13340L225,269@13151L414,277@13582L30:LogBowelScreen.kt#f9gjzf");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2089425313, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogBowelScreen.kt:269)");
                    }
                    LogBowelViewModel logBowelViewModel2 = logBowelViewModel;
                    composer.startReplaceGroup(1620399197);
                    ComposerKt.sourceInformation(composer, "CC(remember):LogBowelScreen.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(logBowelViewModel2);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        logBowelScreenKt$LogBowelScreen$4$1$1$10$1$1 = new LogBowelScreenKt$LogBowelScreen$4$1$1$10$1$1(logBowelViewModel2);
                        composer.updateRememberedValue(logBowelScreenKt$LogBowelScreen$4$1$1$10$1$1);
                    } else {
                        logBowelScreenKt$LogBowelScreen$4$1$1$10$1$1 = objRememberedValue;
                    }
                    composer.endReplaceGroup();
                    Modifier modifierM715height3ABfNKs = SizeKt.m715height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(52));
                    boolean z = !LogBowelScreenKt.LogBowelScreen$lambda$0(state).isSaving();
                    final State<LogBowelUiState> state2 = state;
                    ButtonKt.Button((Function0) ((KFunction) logBowelScreenKt$LogBowelScreen$4$1$1$10$1$1), modifierM715height3ABfNKs, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(795086959, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$4$1$1$10.2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                            invoke(rowScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope Button, Composer composer2, int i2) {
                            Intrinsics.checkNotNullParameter(Button, "$this$Button");
                            ComposerKt.sourceInformation(composer2, "C:LogBowelScreen.kt#f9gjzf");
                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(795086959, i2, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogBowelScreen.kt:274)");
                            }
                            if (LogBowelScreenKt.LogBowelScreen$lambda$0(state2).isSaving()) {
                                composer2.startReplaceGroup(-1387226704);
                                ComposerKt.sourceInformation(composer2, "274@13382L67");
                                ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20)), 0L, Dp.m6666constructorimpl(2), 0L, 0, composer2, 390, 26);
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(-1387223723);
                                ComposerKt.sourceInformation(composer2, "275@13524L10,275@13475L72");
                                TextKt.m2717Text4IGK_g("Guardar deposición", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, 6, 0, 65534);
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
            ComposerKt.sourceInformation(composer, "C93@4052L9584,89@3853L9783:LogBowelScreen.kt#f9gjzf");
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
                ComposerKt.traceEventStart(1093426033, i3, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous> (LogBowelScreen.kt:89)");
            }
            Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
            PaddingValues paddingValuesM677PaddingValues0680j_4 = PaddingKt.m677PaddingValues0680j_4(Dp.m6666constructorimpl(16));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(20));
            composer.startReplaceGroup(-1393633887);
            ComposerKt.sourceInformation(composer, "CC(remember):LogBowelScreen.kt#9igjgp");
            boolean zChanged = composer.changed(this.$state$delegate) | composer.changedInstance(this.$viewModel);
            final State<LogBowelUiState> state = this.$state$delegate;
            final LogBowelViewModel logBowelViewModel = this.$viewModel;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LogBowelScreenKt.AnonymousClass4.invoke$lambda$2$lambda$1(state, logBowelViewModel, (LazyListScope) obj2);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:52:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:53:0x0202  */
    /* JADX WARN: Code duplicated, block: B:56:0x0233  */
    /* JADX WARN: Code duplicated, block: B:59:0x0246  */
    /* JADX WARN: Code duplicated, block: B:60:0x0249  */
    /* JADX WARN: Code duplicated, block: B:64:0x0387  */
    /* JADX WARN: Code duplicated, block: B:65:0x038a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0396  */
    /* JADX WARN: Code duplicated, block: B:72:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:75:0x03f4  */
    public static final void LabeledSlider(final String str, int i, Function1<? super Integer, Unit> function1, Composer composer, final int i2) {
        Function0<ComposeUiNode> function0;
        MeasurePolicy measurePolicy;
        int currentCompositeKeyHash;
        CompositionLocalMap currentCompositionLocalMap;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Composer composerM3677constructorimpl;
        CompositionLocalMap compositionLocalMap;
        Composer composer2;
        final int i3;
        boolean z;
        boolean z2;
        final Function1<? super Integer, Unit> function3;
        Object obj;
        Composer composerStartRestartGroup = composer.startRestartGroup(-253635551);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LabeledSlider)P(!1,2)285@13747L524:LogBowelScreen.kt#f9gjzf");
        int i4 = i2;
        if ((i2 & 6) == 0) {
            i4 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i5 = i4;
        if ((i5 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            function3 = function1;
            i3 = i;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-253635551, i5, -1, "com.foodrankchallenge.ui.screens.digestive.LabeledSlider (LogBowelScreen.kt:284)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function0 = constructor2;
                composerStartRestartGroup.createNode(function0);
            } else {
                function0 = constructor2;
                composerStartRestartGroup.useNode();
            }
            Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composerStartRestartGroup);
            Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl2.getInserting()) {
                measurePolicy = measurePolicyColumnMeasurePolicy;
            } else {
                measurePolicy = measurePolicyColumnMeasurePolicy;
                if (!Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = (i6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i8 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 570167174, "C286@13814L319,290@14190L29,290@14142L123:LogBowelScreen.kt#f9gjzf");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composerStartRestartGroup, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i9 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function2 = constructor;
                    composerStartRestartGroup.createNode(function2);
                } else {
                    function2 = constructor;
                    composerStartRestartGroup.useNode();
                }
                composerM3677constructorimpl = Updater.m3677constructorimpl(composerStartRestartGroup);
                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl.getInserting()) {
                    compositionLocalMap = currentCompositionLocalMap;
                } else {
                    compositionLocalMap = currentCompositionLocalMap;
                    if (!Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i10 = (i9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i11 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1963735453, "C287@13952L10,287@13918L88,288@14059L10,288@14103L11,288@14019L104:LogBowelScreen.kt#f9gjzf");
                    composer2 = composerStartRestartGroup;
                    TextKt.m2717Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelLarge(), composerStartRestartGroup, (i5 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                    i3 = i;
                    TextKt.m2717Text4IGK_g(i3 + "/10", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    float f = i3;
                    composerStartRestartGroup.startReplaceGroup(-397237897);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LogBowelScreen.kt#9igjgp");
                    if ((i5 & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z;
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        function3 = function1;
                        obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return LogBowelScreenKt.LabeledSlider$lambda$8$lambda$7$lambda$6(function3, ((Float) obj2).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        function3 = function1;
                        obj = objRememberedValue;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    SliderKt.Slider(f, (Function1) obj, null, false, RangesKt.rangeTo(0.0f, 10.0f), 9, null, null, null, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 460);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = (i9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i13 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1963735453, "C287@13952L10,287@13918L88,288@14059L10,288@14103L11,288@14019L104:LogBowelScreen.kt#f9gjzf");
                composer2 = composerStartRestartGroup;
                TextKt.m2717Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelLarge(), composerStartRestartGroup, (i5 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                i3 = i;
                TextKt.m2717Text4IGK_g(i3 + "/10", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                float f2 = i3;
                composerStartRestartGroup.startReplaceGroup(-397237897);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LogBowelScreen.kt#9igjgp");
                if ((i5 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z;
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z2) {
                    function3 = function1;
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LogBowelScreenKt.LabeledSlider$lambda$8$lambda$7$lambda$6(function3, ((Float) obj2).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    function3 = function1;
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LogBowelScreenKt.LabeledSlider$lambda$8$lambda$7$lambda$6(function3, ((Float) obj2).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                composerStartRestartGroup.endReplaceGroup();
                SliderKt.Slider(f2, (Function1) obj, null, false, RangesKt.rangeTo(0.0f, 10.0f), 9, null, null, null, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 460);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash);
            Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = (i6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i15 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 570167174, "C286@13814L319,290@14190L29,290@14142L123:LogBowelScreen.kt#f9gjzf");
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, Alignment.INSTANCE.getTop(), composerStartRestartGroup, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i16 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function2 = constructor;
                composerStartRestartGroup.createNode(function2);
            } else {
                function2 = constructor;
                composerStartRestartGroup.useNode();
            }
            composerM3677constructorimpl = Updater.m3677constructorimpl(composerStartRestartGroup);
            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl.getInserting()) {
                compositionLocalMap = currentCompositionLocalMap;
                if (!Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = (i16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                int i18 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1963735453, "C287@13952L10,287@13918L88,288@14059L10,288@14103L11,288@14019L104:LogBowelScreen.kt#f9gjzf");
                composer2 = composerStartRestartGroup;
                TextKt.m2717Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelLarge(), composerStartRestartGroup, (i5 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                i3 = i;
                TextKt.m2717Text4IGK_g(i3 + "/10", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                float f3 = i3;
                composerStartRestartGroup.startReplaceGroup(-397237897);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LogBowelScreen.kt#9igjgp");
                if ((i5 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z;
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z2) {
                    function3 = function1;
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LogBowelScreenKt.LabeledSlider$lambda$8$lambda$7$lambda$6(function3, ((Float) obj2).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    function3 = function1;
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LogBowelScreenKt.LabeledSlider$lambda$8$lambda$7$lambda$6(function3, ((Float) obj2).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                composerStartRestartGroup.endReplaceGroup();
                SliderKt.Slider(f3, (Function1) obj, null, false, RangesKt.rangeTo(0.0f, 10.0f), 9, null, null, null, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 460);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                compositionLocalMap = currentCompositionLocalMap;
            }
            composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash3);
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i19 = (i16 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            int i110 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1963735453, "C287@13952L10,287@13918L88,288@14059L10,288@14103L11,288@14019L104:LogBowelScreen.kt#f9gjzf");
            composer2 = composerStartRestartGroup;
            TextKt.m2717Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelLarge(), composerStartRestartGroup, (i5 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
            i3 = i;
            TextKt.m2717Text4IGK_g(i3 + "/10", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            float f4 = i3;
            composerStartRestartGroup.startReplaceGroup(-397237897);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LogBowelScreen.kt#9igjgp");
            if ((i5 & 896) == 256) {
                z = true;
            } else {
                z = false;
            }
            z2 = z;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z2) {
                function3 = function1;
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LogBowelScreenKt.LabeledSlider$lambda$8$lambda$7$lambda$6(function3, ((Float) obj2).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                function3 = function1;
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LogBowelScreenKt.LabeledSlider$lambda$8$lambda$7$lambda$6(function3, ((Float) obj2).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            }
            composerStartRestartGroup.endReplaceGroup();
            SliderKt.Slider(f4, (Function1) obj, null, false, RangesKt.rangeTo(0.0f, 10.0f), 9, null, null, null, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 460);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LogBowelScreenKt.LabeledSlider$lambda$9(str, i3, function3, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LabeledSlider$lambda$8$lambda$7$lambda$6(Function1 function1, float f) {
        function1.invoke(Integer.valueOf((int) f));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LabeledSlider$lambda$9(String str, int i, Function1 function1, int i2, Composer composer, int i3) {
        LabeledSlider(str, i, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0110  */
    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
    /* JADX WARN: Code duplicated, block: B:55:0x0145  */
    /* JADX WARN: Code duplicated, block: B:62:0x015d  */
    /* JADX WARN: Code duplicated, block: B:65:0x018f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0197  */
    /* JADX WARN: Code duplicated, block: B:72:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:76:0x0278  */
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
    public static final void LogBowelScreen(final Function0<Unit> onNavigateBack, LogBowelViewModel logBowelViewModel, Composer composer, final int i, final int i2) {
        final LogBowelViewModel logBowelViewModel2;
        int i3;
        final LogBowelViewModel logBowelViewModel3;
        State stateCollectAsStateWithLifecycle;
        boolean z;
        boolean z2;
        Object logBowelScreenKt$LogBowelScreen$1$1;
        final HealthWarning bloodWarning;
        boolean zChangedInstance;
        Object logBowelScreenKt$LogBowelScreen$2$1$1;
        Composer composer2;
        Composer composer3;
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1348413666);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LogBowelScreen)62@2808L29,64@2873L39,64@2843L69,78@3479L346,88@3832L9810,77@3452L10190:LogBowelScreen.kt#f9gjzf");
        int i4 = i;
        if ((i2 & 1) != 0) {
            i4 |= 6;
        } else if ((i & 6) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onNavigateBack) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                logBowelViewModel2 = logBowelViewModel;
                int i5 = composerStartRestartGroup.changedInstance(logBowelViewModel2) ? 32 : 16;
                i4 |= i5;
            } else {
                logBowelViewModel2 = logBowelViewModel;
            }
            i4 |= i5;
        } else {
            logBowelViewModel2 = logBowelViewModel;
        }
        int i6 = i4;
        if ((i6 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer3 = composerStartRestartGroup;
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "60@2753L15");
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
                    ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) LogBowelViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i7 << 3) & 896) | 36936, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    i3 = i6 & (-113);
                    logBowelViewModel3 = (LogBowelViewModel) viewModel;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1348413666, i3, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen (LogBowelScreen.kt:61)");
                }
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(logBowelViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                Boolean boolValueOf = Boolean.valueOf(LogBowelScreen$lambda$0(stateCollectAsStateWithLifecycle).getSuccess());
                composerStartRestartGroup.startReplaceGroup(-1017162247);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LogBowelScreen.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
                if ((i3 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zChanged | z;
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    logBowelScreenKt$LogBowelScreen$1$1 = new LogBowelScreenKt$LogBowelScreen$1$1(onNavigateBack, stateCollectAsStateWithLifecycle, null);
                    composerStartRestartGroup.updateRememberedValue(logBowelScreenKt$LogBowelScreen$1$1);
                } else {
                    logBowelScreenKt$LogBowelScreen$1$1 = objRememberedValue;
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) logBowelScreenKt$LogBowelScreen$1$1, composerStartRestartGroup, 0);
                bloodWarning = LogBowelScreen$lambda$0(stateCollectAsStateWithLifecycle).getBloodWarning();
                composerStartRestartGroup.startReplaceGroup(-1017158830);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*69@3035L30,73@3352L78,72@3252L70,68@2991L449");
                if (bloodWarning == null) {
                    composer2 = composerStartRestartGroup;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1393675985);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LogBowelScreen.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(logBowelViewModel3);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        logBowelScreenKt$LogBowelScreen$2$1$1 = new LogBowelScreenKt$LogBowelScreen$2$1$1(logBowelViewModel3);
                        composerStartRestartGroup.updateRememberedValue(logBowelScreenKt$LogBowelScreen$2$1$1);
                    } else {
                        logBowelScreenKt$LogBowelScreen$2$1$1 = objRememberedValue2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    AndroidAlertDialog_androidKt.m1785AlertDialogOix01E0((Function0) ((KFunction) logBowelScreenKt$LogBowelScreen$2$1$1), ComposableLambdaKt.rememberComposableLambda(1960862165, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                            invoke(composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i8) {
                            Object logBowelScreenKt$LogBowelScreen$2$2$1$1;
                            ComposerKt.sourceInformation(composer4, "C73@3375L30,73@3354L74:LogBowelScreen.kt#f9gjzf");
                            if ((i8 & 3) == 2 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1960862165, i8, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous> (LogBowelScreen.kt:73)");
                            }
                            LogBowelViewModel logBowelViewModel4 = logBowelViewModel3;
                            composer4.startReplaceGroup(-1660445650);
                            ComposerKt.sourceInformation(composer4, "CC(remember):LogBowelScreen.kt#9igjgp");
                            boolean zChangedInstance2 = composer4.changedInstance(logBowelViewModel4);
                            Object objRememberedValue3 = composer4.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                logBowelScreenKt$LogBowelScreen$2$2$1$1 = new LogBowelScreenKt$LogBowelScreen$2$2$1$1(logBowelViewModel4);
                                composer4.updateRememberedValue(logBowelScreenKt$LogBowelScreen$2$2$1$1);
                            } else {
                                logBowelScreenKt$LogBowelScreen$2$2$1$1 = objRememberedValue3;
                            }
                            composer4.endReplaceGroup();
                            ButtonKt.TextButton((Function0) ((KFunction) logBowelScreenKt$LogBowelScreen$2$2$1$1), null, false, null, null, null, null, null, null, ComposableSingletons$LogBowelScreenKt.INSTANCE.m7221getLambda1$app_debug(), composer4, 805306368, 510);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), null, null, ComposableSingletons$LogBowelScreenKt.INSTANCE.m7222getLambda2$app_debug(), ComposableSingletons$LogBowelScreenKt.INSTANCE.m7223getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(347421232, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                            invoke(composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i8) {
                            ComposerKt.sourceInformation(composer4, "C72@3298L10,72@3254L66:LogBowelScreen.kt#f9gjzf");
                            if ((i8 & 3) == 2 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(347421232, i8, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous> (LogBowelScreen.kt:72)");
                            }
                            TextKt.m2717Text4IGK_g(bloodWarning.getMessage(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodyMedium(), composer4, 0, 0, 65534);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1794096, 0, 16268);
                    Unit unit = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                Composer composer4 = composer2;
                LogBowelViewModel logBowelViewModel4 = logBowelViewModel3;
                composer3 = composer4;
                ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(838631846, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt.LogBowelScreen.3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                        invoke(composer5, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer5, int i8) {
                        ComposerKt.sourceInformation(composer5, "C81@3625L176,79@3493L322:LogBowelScreen.kt#f9gjzf");
                        if ((i8 & 3) == 2 && composer5.getSkipping()) {
                            composer5.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(838631846, i8, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous> (LogBowelScreen.kt:79)");
                        }
                        Function2<Composer, Integer, Unit> function2M7224getLambda4$app_debug = ComposableSingletons$LogBowelScreenKt.INSTANCE.m7224getLambda4$app_debug();
                        final Function0<Unit> function0 = onNavigateBack;
                        AppBarKt.m1797TopAppBarGHTll3U(function2M7224getLambda4$app_debug, null, ComposableLambdaKt.rememberComposableLambda(1814626336, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt.LogBowelScreen.3.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer6, Integer num) {
                                invoke(composer6, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer6, int i9) {
                                ComposerKt.sourceInformation(composer6, "C82@3647L136:LogBowelScreen.kt#f9gjzf");
                                if ((i9 & 3) == 2 && composer6.getSkipping()) {
                                    composer6.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1814626336, i9, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous> (LogBowelScreen.kt:82)");
                                }
                                IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$LogBowelScreenKt.INSTANCE.m7225getLambda5$app_debug(), composer6, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer5, 54), null, 0.0f, null, null, null, composer5, 390, ExponentialBackoffSender.RND_MAX);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer4, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1093426033, true, new AnonymousClass4(stateCollectAsStateWithLifecycle, logBowelViewModel4), composer4, 54), composer3, 805306416, 509);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                logBowelViewModel2 = logBowelViewModel4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i6 &= -113;
                }
            }
            int i8 = i6;
            logBowelViewModel3 = logBowelViewModel2;
            i3 = i8;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1348413666, i3, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen (LogBowelScreen.kt:61)");
            }
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(logBowelViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            Boolean boolValueOf2 = Boolean.valueOf(LogBowelScreen$lambda$0(stateCollectAsStateWithLifecycle).getSuccess());
            composerStartRestartGroup.startReplaceGroup(-1017162247);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LogBowelScreen.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
            if ((i3 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            z2 = zChanged2 | z;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z2) {
                logBowelScreenKt$LogBowelScreen$1$1 = new LogBowelScreenKt$LogBowelScreen$1$1(onNavigateBack, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(logBowelScreenKt$LogBowelScreen$1$1);
            } else {
                logBowelScreenKt$LogBowelScreen$1$1 = new LogBowelScreenKt$LogBowelScreen$1$1(onNavigateBack, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(logBowelScreenKt$LogBowelScreen$1$1);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) logBowelScreenKt$LogBowelScreen$1$1, composerStartRestartGroup, 0);
            bloodWarning = LogBowelScreen$lambda$0(stateCollectAsStateWithLifecycle).getBloodWarning();
            composerStartRestartGroup.startReplaceGroup(-1017158830);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*69@3035L30,73@3352L78,72@3252L70,68@2991L449");
            if (bloodWarning == null) {
                composer2 = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1393675985);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LogBowelScreen.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(logBowelViewModel3);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    logBowelScreenKt$LogBowelScreen$2$1$1 = new LogBowelScreenKt$LogBowelScreen$2$1$1(logBowelViewModel3);
                    composerStartRestartGroup.updateRememberedValue(logBowelScreenKt$LogBowelScreen$2$1$1);
                } else {
                    logBowelScreenKt$LogBowelScreen$2$1$1 = new LogBowelScreenKt$LogBowelScreen$2$1$1(logBowelViewModel3);
                    composerStartRestartGroup.updateRememberedValue(logBowelScreenKt$LogBowelScreen$2$1$1);
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m1785AlertDialogOix01E0((Function0) ((KFunction) logBowelScreenKt$LogBowelScreen$2$1$1), ComposableLambdaKt.rememberComposableLambda(1960862165, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                        invoke(composer5, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer5, int i9) {
                        Object logBowelScreenKt$LogBowelScreen$2$2$1$1;
                        ComposerKt.sourceInformation(composer5, "C73@3375L30,73@3354L74:LogBowelScreen.kt#f9gjzf");
                        if ((i9 & 3) == 2 && composer5.getSkipping()) {
                            composer5.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1960862165, i9, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous> (LogBowelScreen.kt:73)");
                        }
                        LogBowelViewModel logBowelViewModel5 = logBowelViewModel3;
                        composer5.startReplaceGroup(-1660445650);
                        ComposerKt.sourceInformation(composer5, "CC(remember):LogBowelScreen.kt#9igjgp");
                        boolean zChangedInstance2 = composer5.changedInstance(logBowelViewModel5);
                        Object objRememberedValue5 = composer5.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            logBowelScreenKt$LogBowelScreen$2$2$1$1 = new LogBowelScreenKt$LogBowelScreen$2$2$1$1(logBowelViewModel5);
                            composer5.updateRememberedValue(logBowelScreenKt$LogBowelScreen$2$2$1$1);
                        } else {
                            logBowelScreenKt$LogBowelScreen$2$2$1$1 = objRememberedValue5;
                        }
                        composer5.endReplaceGroup();
                        ButtonKt.TextButton((Function0) ((KFunction) logBowelScreenKt$LogBowelScreen$2$2$1$1), null, false, null, null, null, null, null, null, ComposableSingletons$LogBowelScreenKt.INSTANCE.m7221getLambda1$app_debug(), composer5, 805306368, 510);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), null, null, ComposableSingletons$LogBowelScreenKt.INSTANCE.m7222getLambda2$app_debug(), ComposableSingletons$LogBowelScreenKt.INSTANCE.m7223getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(347421232, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$LogBowelScreen$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                        invoke(composer5, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer5, int i9) {
                        ComposerKt.sourceInformation(composer5, "C72@3298L10,72@3254L66:LogBowelScreen.kt#f9gjzf");
                        if ((i9 & 3) == 2 && composer5.getSkipping()) {
                            composer5.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(347421232, i9, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous> (LogBowelScreen.kt:72)");
                        }
                        TextKt.m2717Text4IGK_g(bloodWarning.getMessage(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodyMedium(), composer5, 0, 0, 65534);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1794096, 0, 16268);
                Unit unit2 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            Composer composer5 = composer2;
            LogBowelViewModel logBowelViewModel5 = logBowelViewModel3;
            composer3 = composer5;
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(838631846, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt.LogBowelScreen.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer6, Integer num) {
                    invoke(composer6, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer6, int i9) {
                    ComposerKt.sourceInformation(composer6, "C81@3625L176,79@3493L322:LogBowelScreen.kt#f9gjzf");
                    if ((i9 & 3) == 2 && composer6.getSkipping()) {
                        composer6.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(838631846, i9, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous> (LogBowelScreen.kt:79)");
                    }
                    Function2<Composer, Integer, Unit> function2M7224getLambda4$app_debug = ComposableSingletons$LogBowelScreenKt.INSTANCE.m7224getLambda4$app_debug();
                    final Function0<Unit> function0 = onNavigateBack;
                    AppBarKt.m1797TopAppBarGHTll3U(function2M7224getLambda4$app_debug, null, ComposableLambdaKt.rememberComposableLambda(1814626336, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt.LogBowelScreen.3.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer7, Integer num) {
                            invoke(composer7, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer7, int i10) {
                            ComposerKt.sourceInformation(composer7, "C82@3647L136:LogBowelScreen.kt#f9gjzf");
                            if ((i10 & 3) == 2 && composer7.getSkipping()) {
                                composer7.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1814626336, i10, -1, "com.foodrankchallenge.ui.screens.digestive.LogBowelScreen.<anonymous>.<anonymous> (LogBowelScreen.kt:82)");
                            }
                            IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$LogBowelScreenKt.INSTANCE.m7225getLambda5$app_debug(), composer7, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer6, 54), null, 0.0f, null, null, null, composer6, 390, ExponentialBackoffSender.RND_MAX);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer5, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1093426033, true, new AnonymousClass4(stateCollectAsStateWithLifecycle, logBowelViewModel5), composer5, 54), composer3, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            logBowelViewModel2 = logBowelViewModel5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LogBowelScreenKt.LogBowelScreen$lambda$4(onNavigateBack, logBowelViewModel2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LogBowelUiState LogBowelScreen$lambda$0(State<LogBowelUiState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LogBowelScreen$lambda$4(Function0 function0, LogBowelViewModel logBowelViewModel, int i, int i2, Composer composer, int i3) {
        LogBowelScreen(function0, logBowelViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:76:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:79:0x028c  */
    public static final void ToggleRow(final String str, final boolean z, final Function1<? super Boolean, Unit> function1, boolean z2, Composer composer, final int i, final int i2) {
        boolean z3;
        boolean z4;
        Function0<ComposeUiNode> function0;
        CompositionLocalMap compositionLocalMap;
        long onSurface;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1465457730);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ToggleRow)P(!1,2)297@14406L480:LogBowelScreen.kt#f9gjzf");
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 |= 6;
        } else if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
            z3 = z2;
        } else if ((i & 3072) == 0) {
            z3 = z2;
            i3 |= composerStartRestartGroup.changed(z3) ? 2048 : 1024;
        } else {
            z3 = z2;
        }
        int i5 = i3;
        if ((i5 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            z4 = z3;
        } else {
            z4 = i4 != 0 ? false : z3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1465457730, i5, -1, "com.foodrankchallenge.ui.screens.digestive.ToggleRow (LogBowelScreen.kt:296)");
            }
            Modifier modifierM686paddingVpY3zN4$default = PaddingKt.m686paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6666constructorimpl(4), 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composerStartRestartGroup);
            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl.getInserting()) {
                function0 = constructor;
                compositionLocalMap = currentCompositionLocalMap;
            } else {
                function0 = constructor;
                compositionLocalMap = currentCompositionLocalMap;
                if (!Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = (i6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i8 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1284207624, "C304@14668L10,302@14609L211,307@14829L51:LogBowelScreen.kt#f9gjzf");
                TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyMedium();
                if (z4 || !z) {
                    composerStartRestartGroup.startReplaceGroup(-1344041387);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "305@14789L11");
                    onSurface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurface();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1344042575);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "305@14752L11");
                    onSurface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getError();
                }
                composerStartRestartGroup.endReplaceGroup();
                TextKt.m2717Text4IGK_g(str, (Modifier) null, onSurface, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium, composerStartRestartGroup, i5 & 14, 0, 65530);
                SwitchKt.Switch(z, function1, null, null, false, null, null, composerStartRestartGroup, ((i5 >> 3) & 14) | ((i5 >> 3) & 112), 124);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = (i6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i10 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1284207624, "C304@14668L10,302@14609L211,307@14829L51:LogBowelScreen.kt#f9gjzf");
            TextStyle bodyMedium2 = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyMedium();
            if (z4) {
                composerStartRestartGroup.startReplaceGroup(-1344041387);
                ComposerKt.sourceInformation(composerStartRestartGroup, "305@14789L11");
                onSurface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurface();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1344041387);
                ComposerKt.sourceInformation(composerStartRestartGroup, "305@14789L11");
                onSurface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurface();
            }
            composerStartRestartGroup.endReplaceGroup();
            TextKt.m2717Text4IGK_g(str, (Modifier) null, onSurface, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium2, composerStartRestartGroup, i5 & 14, 0, 65530);
            SwitchKt.Switch(z, function1, null, null, false, null, null, composerStartRestartGroup, ((i5 >> 3) & 14) | ((i5 >> 3) & 112), 124);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z5 = z4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.digestive.LogBowelScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LogBowelScreenKt.ToggleRow$lambda$11(str, z, function1, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToggleRow$lambda$11(String str, boolean z, Function1 function1, boolean z2, int i, int i2, Composer composer, int i3) {
        ToggleRow(str, z, function1, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
