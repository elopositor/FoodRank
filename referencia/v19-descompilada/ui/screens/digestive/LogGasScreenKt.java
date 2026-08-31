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
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LogGasScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a1\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\rH\u0003¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002"}, d2 = {"LogGasScreen", "", "onNavigateBack", "Lkotlin/Function0;", "viewModel", "Lcom/foodrankchallenge/ui/screens/digestive/LogGasViewModel;", "(Lkotlin/jvm/functions/Function0;Lcom/foodrankchallenge/ui/screens/digestive/LogGasViewModel;Landroidx/compose/runtime/Composer;II)V", "GasToggleRow", Constants.ScionAnalytics.PARAM_LABEL, "", Values.VECTOR_MAP_VECTORS_KEY, "", "onChange", "Lkotlin/Function1;", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_debug", "state", "Lcom/foodrankchallenge/ui/screens/digestive/LogGasUiState;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LogGasScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt$LogGasScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: LogGasScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ State<LogGasUiState> $state$delegate;
        final /* synthetic */ LogGasViewModel $viewModel;

        AnonymousClass3(State<LogGasUiState> state, LogGasViewModel logGasViewModel) {
            this.$state$delegate = state;
            this.$viewModel = logGasViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(final State state, final LogGasViewModel logGasViewModel, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1403936117, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt$LogGasScreen$3$1$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C72@3140L394,72@3099L435:LogGasScreen.kt#f9gjzf");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1403936117, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogGasScreen.kt:72)");
                    }
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    final State<LogGasUiState> state2 = state;
                    CardKt.Card(modifierFillMaxWidth$default, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1585675325, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt$LogGasScreen$3$1$1$1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope Card, Composer composer2, int i2) {
                            Function0<ComposeUiNode> function0;
                            Intrinsics.checkNotNullParameter(Card, "$this$Card");
                            ComposerKt.sourceInformation(composer2, "C73@3162L354:LogGasScreen.kt#f9gjzf");
                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1585675325, i2, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogGasScreen.kt:73)");
                            }
                            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            State<LogGasUiState> state3 = state2;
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
                            ComposerKt.sourceInformationMarkerStart(composer2, 787864597, "C74@3309L10,74@3276L56,75@3357L28,76@3472L10,76@3410L84:LogGasScreen.kt#f9gjzf");
                            TextKt.m2717Text4IGK_g("📅", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, 6, 0, 65534);
                            SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer2, 6);
                            TextKt.m2717Text4IGK_g(LogGasScreenKt.LogGasScreen$lambda$0(state3).getDate() + "  ·  " + LogGasScreenKt.LogGasScreen$lambda$0(state3).getTime(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), composer2, 0, 0, 65534);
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
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1143410530, true, new LogGasScreenKt$LogGasScreen$3$1$1$2(logGasViewModel, state)), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-242342595, true, new LogGasScreenKt$LogGasScreen$3$1$1$3(logGasViewModel, state)), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(658725340, true, new LogGasScreenKt$LogGasScreen$3$1$1$4(logGasViewModel, state)), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1559793275, true, new LogGasScreenKt$LogGasScreen$3$1$1$5(logGasViewModel, state)), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1834106086, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt$LogGasScreen$3$1$1$6
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C164@8405L840,164@8364L881:LogGasScreen.kt#f9gjzf");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1834106086, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogGasScreen.kt:164)");
                    }
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    final LogGasViewModel logGasViewModel2 = logGasViewModel;
                    final State<LogGasUiState> state2 = state;
                    CardKt.Card(modifierFillMaxWidth$default, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1517580824, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt$LogGasScreen$3$1$1$6.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope Card, Composer composer2, int i2) {
                            Function0<ComposeUiNode> function0;
                            LogGasScreenKt$LogGasScreen$3$1$1$6$1$1$1$1 logGasScreenKt$LogGasScreen$3$1$1$6$1$1$1$1;
                            LogGasScreenKt$LogGasScreen$3$1$1$6$1$1$2$1 logGasScreenKt$LogGasScreen$3$1$1$6$1$1$2$1;
                            LogGasScreenKt$LogGasScreen$3$1$1$6$1$1$3$1 logGasScreenKt$LogGasScreen$3$1$1$6$1$1$3$1;
                            LogGasScreenKt$LogGasScreen$3$1$1$6$1$1$4$1 logGasScreenKt$LogGasScreen$3$1$1$6$1$1$4$1;
                            LogGasScreenKt$LogGasScreen$3$1$1$6$1$1$5$1 logGasScreenKt$LogGasScreen$3$1$1$6$1$1$5$1;
                            Intrinsics.checkNotNullParameter(Card, "$this$Card");
                            ComposerKt.sourceInformation(composer2, "C165@8427L800:LogGasScreen.kt#f9gjzf");
                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1517580824, i2, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogGasScreen.kt:165)");
                            }
                            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(2));
                            LogGasViewModel logGasViewModel3 = logGasViewModel2;
                            State<LogGasUiState> state3 = state2;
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
                            ComposerKt.sourceInformationMarkerStart(composer2, 793106108, "C166@8592L10,166@8546L102,167@8673L63,168@8800L24,168@8761L64,169@8887L23,169@8850L61,170@8981L27,170@8936L73,171@9084L25,171@9034L76,172@9178L26,172@9135L70:LogGasScreen.kt#f9gjzf");
                            TextKt.m2717Text4IGK_g("Características", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), composer2, 196614, 0, 65502);
                            DividerKt.m2096HorizontalDivider9IZ8Weo(PaddingKt.m686paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6666constructorimpl(8), 1, null), 0.0f, 0L, composer2, 6, 6);
                            boolean hasSound = LogGasScreenKt.LogGasScreen$lambda$0(state3).getHasSound();
                            composer2.startReplaceGroup(-944239764);
                            ComposerKt.sourceInformation(composer2, "CC(remember):LogGasScreen.kt#9igjgp");
                            boolean zChangedInstance = composer2.changedInstance(logGasViewModel3);
                            Object objRememberedValue = composer2.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                logGasScreenKt$LogGasScreen$3$1$1$6$1$1$1$1 = new LogGasScreenKt$LogGasScreen$3$1$1$6$1$1$1$1(logGasViewModel3);
                                composer2.updateRememberedValue(logGasScreenKt$LogGasScreen$3$1$1$6$1$1$1$1);
                            } else {
                                logGasScreenKt$LogGasScreen$3$1$1$6$1$1$1$1 = objRememberedValue;
                            }
                            composer2.endReplaceGroup();
                            LogGasScreenKt.GasToggleRow("Sonido", hasSound, (Function1) ((KFunction) logGasScreenKt$LogGasScreen$3$1$1$6$1$1$1$1), composer2, 6);
                            boolean hasPain = LogGasScreenKt.LogGasScreen$lambda$0(state3).getHasPain();
                            composer2.startReplaceGroup(-944236981);
                            ComposerKt.sourceInformation(composer2, "CC(remember):LogGasScreen.kt#9igjgp");
                            boolean zChangedInstance2 = composer2.changedInstance(logGasViewModel3);
                            Object objRememberedValue2 = composer2.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                logGasScreenKt$LogGasScreen$3$1$1$6$1$1$2$1 = new LogGasScreenKt$LogGasScreen$3$1$1$6$1$1$2$1(logGasViewModel3);
                                composer2.updateRememberedValue(logGasScreenKt$LogGasScreen$3$1$1$6$1$1$2$1);
                            } else {
                                logGasScreenKt$LogGasScreen$3$1$1$6$1$1$2$1 = objRememberedValue2;
                            }
                            composer2.endReplaceGroup();
                            LogGasScreenKt.GasToggleRow("Dolor", hasPain, (Function1) ((KFunction) logGasScreenKt$LogGasScreen$3$1$1$6$1$1$2$1), composer2, 6);
                            boolean hasBloating = LogGasScreenKt.LogGasScreen$lambda$0(state3).getHasBloating();
                            composer2.startReplaceGroup(-944233969);
                            ComposerKt.sourceInformation(composer2, "CC(remember):LogGasScreen.kt#9igjgp");
                            boolean zChangedInstance3 = composer2.changedInstance(logGasViewModel3);
                            Object objRememberedValue3 = composer2.rememberedValue();
                            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                logGasScreenKt$LogGasScreen$3$1$1$6$1$1$3$1 = new LogGasScreenKt$LogGasScreen$3$1$1$6$1$1$3$1(logGasViewModel3);
                                composer2.updateRememberedValue(logGasScreenKt$LogGasScreen$3$1$1$6$1$1$3$1);
                            } else {
                                logGasScreenKt$LogGasScreen$3$1$1$6$1$1$3$1 = objRememberedValue3;
                            }
                            composer2.endReplaceGroup();
                            LogGasScreenKt.GasToggleRow("Hinchazón", hasBloating, (Function1) ((KFunction) logGasScreenKt$LogGasScreen$3$1$1$6$1$1$3$1), composer2, 6);
                            boolean hasRelief = LogGasScreenKt.LogGasScreen$lambda$0(state3).getHasRelief();
                            composer2.startReplaceGroup(-944230675);
                            ComposerKt.sourceInformation(composer2, "CC(remember):LogGasScreen.kt#9igjgp");
                            boolean zChangedInstance4 = composer2.changedInstance(logGasViewModel3);
                            Object objRememberedValue4 = composer2.rememberedValue();
                            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                logGasScreenKt$LogGasScreen$3$1$1$6$1$1$4$1 = new LogGasScreenKt$LogGasScreen$3$1$1$6$1$1$4$1(logGasViewModel3);
                                composer2.updateRememberedValue(logGasScreenKt$LogGasScreen$3$1$1$6$1$1$4$1);
                            } else {
                                logGasScreenKt$LogGasScreen$3$1$1$6$1$1$4$1 = objRememberedValue4;
                            }
                            composer2.endReplaceGroup();
                            LogGasScreenKt.GasToggleRow("Alivio posterior", hasRelief, (Function1) ((KFunction) logGasScreenKt$LogGasScreen$3$1$1$6$1$1$4$1), composer2, 6);
                            boolean hasUrgency = LogGasScreenKt.LogGasScreen$lambda$0(state3).getHasUrgency();
                            composer2.startReplaceGroup(-944227666);
                            ComposerKt.sourceInformation(composer2, "CC(remember):LogGasScreen.kt#9igjgp");
                            boolean zChangedInstance5 = composer2.changedInstance(logGasViewModel3);
                            Object objRememberedValue5 = composer2.rememberedValue();
                            if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                logGasScreenKt$LogGasScreen$3$1$1$6$1$1$5$1 = new LogGasScreenKt$LogGasScreen$3$1$1$6$1$1$5$1(logGasViewModel3);
                                composer2.updateRememberedValue(logGasScreenKt$LogGasScreen$3$1$1$6$1$1$5$1);
                            } else {
                                logGasScreenKt$LogGasScreen$3$1$1$6$1$1$5$1 = objRememberedValue5;
                            }
                            composer2.endReplaceGroup();
                            LogGasScreenKt.GasToggleRow("Urgencia", hasUrgency, (Function1) ((KFunction) logGasScreenKt$LogGasScreen$3$1$1$6$1$1$5$1), composer2, 6);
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
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-933038151, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt$LogGasScreen$3$1$1$7
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Object logGasScreenKt$LogGasScreen$3$1$1$7$1$1;
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C179@9372L24,179@9317L188:LogGasScreen.kt#f9gjzf");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-933038151, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogGasScreen.kt:179)");
                    }
                    String notes = LogGasScreenKt.LogGasScreen$lambda$0(state).getNotes();
                    LogGasViewModel logGasViewModel2 = logGasViewModel;
                    composer.startReplaceGroup(1620342638);
                    ComposerKt.sourceInformation(composer, "CC(remember):LogGasScreen.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(logGasViewModel2);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        logGasScreenKt$LogGasScreen$3$1$1$7$1$1 = new LogGasScreenKt$LogGasScreen$3$1$1$7$1$1(logGasViewModel2);
                        composer.updateRememberedValue(logGasScreenKt$LogGasScreen$3$1$1$7$1$1);
                    } else {
                        logGasScreenKt$LogGasScreen$3$1$1$7$1$1 = objRememberedValue;
                    }
                    composer.endReplaceGroup();
                    OutlinedTextFieldKt.OutlinedTextField(notes, (Function1<? super String, Unit>) ((KFunction) logGasScreenKt$LogGasScreen$3$1$1$7$1$1), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$LogGasScreenKt.INSTANCE.m7233getLambda5$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 3, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 100663296, 0, 8126392);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
            final String error = LogGasScreenKt.LogGasScreen$lambda$0(state).getError();
            if (error != null) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-912890219, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt$LogGasScreen$3$1$1$8$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        ComposerKt.sourceInformation(composer, "C185@9664L11,185@9622L69,185@9693L136,185@9595L234:LogGasScreen.kt#f9gjzf");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-912890219, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogGasScreen.kt:185)");
                        }
                        CardColors cardColorsM1853cardColorsro_MJ88 = CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getErrorContainer(), 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14);
                        final String str = error;
                        CardKt.Card(null, null, cardColorsM1853cardColorsro_MJ88, null, null, ComposableLambdaKt.rememberComposableLambda(-1984654073, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt$LogGasScreen$3$1$1$8$1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                                invoke(columnScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope Card, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(Card, "$this$Card");
                                ComposerKt.sourceInformation(composer2, "C186@9786L10,186@9719L88:LogGasScreen.kt#f9gjzf");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1984654073, i2, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogGasScreen.kt:186)");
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
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-31970216, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt$LogGasScreen$3$1$1$9
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Object logGasScreenKt$LogGasScreen$3$1$1$9$1$1;
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C192@9915L15,192@10009L218,192@9898L329,196@10244L30:LogGasScreen.kt#f9gjzf");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-31970216, i, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogGasScreen.kt:192)");
                    }
                    LogGasViewModel logGasViewModel2 = logGasViewModel;
                    composer.startReplaceGroup(1620360005);
                    ComposerKt.sourceInformation(composer, "CC(remember):LogGasScreen.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(logGasViewModel2);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        logGasScreenKt$LogGasScreen$3$1$1$9$1$1 = new LogGasScreenKt$LogGasScreen$3$1$1$9$1$1(logGasViewModel2);
                        composer.updateRememberedValue(logGasScreenKt$LogGasScreen$3$1$1$9$1$1);
                    } else {
                        logGasScreenKt$LogGasScreen$3$1$1$9$1$1 = objRememberedValue;
                    }
                    composer.endReplaceGroup();
                    Modifier modifierM715height3ABfNKs = SizeKt.m715height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(52));
                    boolean z = !LogGasScreenKt.LogGasScreen$lambda$0(state).isSaving();
                    final State<LogGasUiState> state2 = state;
                    ButtonKt.Button((Function0) ((KFunction) logGasScreenKt$LogGasScreen$3$1$1$9$1$1), modifierM715height3ABfNKs, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(439558760, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt$LogGasScreen$3$1$1$9.2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                            invoke(rowScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope Button, Composer composer2, int i2) {
                            Intrinsics.checkNotNullParameter(Button, "$this$Button");
                            ComposerKt.sourceInformation(composer2, "C:LogGasScreen.kt#f9gjzf");
                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(439558760, i2, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogGasScreen.kt:193)");
                            }
                            if (LogGasScreenKt.LogGasScreen$lambda$0(state2).isSaving()) {
                                composer2.startReplaceGroup(-129434248);
                                ComposerKt.sourceInformation(composer2, "193@10051L67");
                                ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20)), 0L, Dp.m6666constructorimpl(2), 0L, 0, composer2, 390, 26);
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(-129431274);
                                ComposerKt.sourceInformation(composer2, "194@10186L10,194@10144L65");
                                TextKt.m2717Text4IGK_g("Guardar gas", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, 6, 0, 65534);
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
            ComposerKt.sourceInformation(composer, "C69@3037L7261,65@2838L7460:LogGasScreen.kt#f9gjzf");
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
                ComposerKt.traceEventStart(1149078409, i3, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen.<anonymous> (LogGasScreen.kt:65)");
            }
            Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
            PaddingValues paddingValuesM677PaddingValues0680j_4 = PaddingKt.m677PaddingValues0680j_4(Dp.m6666constructorimpl(16));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(20));
            composer.startReplaceGroup(1772110294);
            ComposerKt.sourceInformation(composer, "CC(remember):LogGasScreen.kt#9igjgp");
            boolean zChanged = composer.changed(this.$state$delegate) | composer.changedInstance(this.$viewModel);
            final State<LogGasUiState> state = this.$state$delegate;
            final LogGasViewModel logGasViewModel = this.$viewModel;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt$LogGasScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LogGasScreenKt.AnonymousClass3.invoke$lambda$2$lambda$1(state, logGasViewModel, (LazyListScope) obj2);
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
    public static final void GasToggleRow(final String str, final boolean z, final Function1<? super Boolean, Unit> function1, Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-986008395);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(GasToggleRow)P(!1,2)204@10411L325:LogGasScreen.kt#f9gjzf");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-986008395, i3, -1, "com.foodrankchallenge.ui.screens.digestive.GasToggleRow (LogGasScreen.kt:203)");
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
            int i4 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
            if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i6 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2115328458, "C209@10648L10,209@10614L56,210@10679L51:LogGasScreen.kt#f9gjzf");
            composer2 = composerStartRestartGroup;
            TextKt.m2717Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyMedium(), composerStartRestartGroup, i3 & 14, 0, 65534);
            SwitchKt.Switch(z, function1, null, null, false, null, null, composerStartRestartGroup, ((i3 >> 3) & 14) | ((i3 >> 3) & 112), 124);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LogGasScreenKt.GasToggleRow$lambda$4(str, z, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GasToggleRow$lambda$4(String str, boolean z, Function1 function1, int i, Composer composer, int i2) {
        GasToggleRow(str, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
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
    public static final void LogGasScreen(final Function0<Unit> onNavigateBack, LogGasViewModel logGasViewModel, Composer composer, final int i, final int i2) {
        final LogGasViewModel logGasViewModel2;
        int i3;
        LogGasViewModel logGasViewModel3;
        State stateCollectAsStateWithLifecycle;
        boolean z;
        boolean z2;
        Object logGasScreenKt$LogGasScreen$1$1;
        Composer composer2;
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1351646790);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LogGasScreen)54@2415L29,55@2479L39,55@2449L69,58@2551L259,64@2817L7487,57@2524L7780:LogGasScreen.kt#f9gjzf");
        int i4 = i;
        if ((i2 & 1) != 0) {
            i4 |= 6;
        } else if ((i & 6) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onNavigateBack) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                logGasViewModel2 = logGasViewModel;
                int i5 = composerStartRestartGroup.changedInstance(logGasViewModel2) ? 32 : 16;
                i4 |= i5;
            } else {
                logGasViewModel2 = logGasViewModel;
            }
            i4 |= i5;
        } else {
            logGasViewModel2 = logGasViewModel;
        }
        int i6 = i4;
        if ((i6 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "52@2360L15");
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
                    ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) LogGasViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i7 << 3) & 896) | 36936, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    i3 = i6 & (-113);
                    logGasViewModel3 = (LogGasViewModel) viewModel;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1351646790, i3, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen (LogGasScreen.kt:53)");
                }
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(logGasViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                Boolean boolValueOf = Boolean.valueOf(LogGasScreen$lambda$0(stateCollectAsStateWithLifecycle).getSuccess());
                composerStartRestartGroup.startReplaceGroup(-1786768159);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LogGasScreen.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
                if ((i3 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zChanged | z;
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    logGasScreenKt$LogGasScreen$1$1 = new LogGasScreenKt$LogGasScreen$1$1(onNavigateBack, stateCollectAsStateWithLifecycle, null);
                    composerStartRestartGroup.updateRememberedValue(logGasScreenKt$LogGasScreen$1$1);
                } else {
                    logGasScreenKt$LogGasScreen$1$1 = objRememberedValue;
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) logGasScreenKt$LogGasScreen$1$1, composerStartRestartGroup, 0);
                LogGasViewModel logGasViewModel4 = logGasViewModel3;
                composer2 = composerStartRestartGroup;
                ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(85966206, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt.LogGasScreen.2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i8) {
                        ComposerKt.sourceInformation(composer3, "C61@2690L96,59@2565L235:LogGasScreen.kt#f9gjzf");
                        if ((i8 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(85966206, i8, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen.<anonymous> (LogGasScreen.kt:59)");
                        }
                        Function2<Composer, Integer, Unit> function2M7229getLambda1$app_debug = ComposableSingletons$LogGasScreenKt.INSTANCE.m7229getLambda1$app_debug();
                        final Function0<Unit> function0 = onNavigateBack;
                        AppBarKt.m1797TopAppBarGHTll3U(function2M7229getLambda1$app_debug, null, ComposableLambdaKt.rememberComposableLambda(-2143084680, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt.LogGasScreen.2.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                invoke(composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer4, int i9) {
                                ComposerKt.sourceInformation(composer4, "C61@2692L92:LogGasScreen.kt#f9gjzf");
                                if ((i9 & 3) == 2 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2143084680, i9, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen.<anonymous>.<anonymous> (LogGasScreen.kt:61)");
                                }
                                IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$LogGasScreenKt.INSTANCE.m7230getLambda2$app_debug(), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), null, 0.0f, null, null, null, composer3, 390, ExponentialBackoffSender.RND_MAX);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1149078409, true, new AnonymousClass3(stateCollectAsStateWithLifecycle, logGasViewModel3), composerStartRestartGroup, 54), composer2, 805306416, 509);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                logGasViewModel2 = logGasViewModel4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i6 &= -113;
                }
            }
            int i8 = i6;
            logGasViewModel3 = logGasViewModel2;
            i3 = i8;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1351646790, i3, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen (LogGasScreen.kt:53)");
            }
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(logGasViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            Boolean boolValueOf2 = Boolean.valueOf(LogGasScreen$lambda$0(stateCollectAsStateWithLifecycle).getSuccess());
            composerStartRestartGroup.startReplaceGroup(-1786768159);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LogGasScreen.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
            if ((i3 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            z2 = zChanged2 | z;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2) {
                logGasScreenKt$LogGasScreen$1$1 = new LogGasScreenKt$LogGasScreen$1$1(onNavigateBack, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(logGasScreenKt$LogGasScreen$1$1);
            } else {
                logGasScreenKt$LogGasScreen$1$1 = new LogGasScreenKt$LogGasScreen$1$1(onNavigateBack, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(logGasScreenKt$LogGasScreen$1$1);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) logGasScreenKt$LogGasScreen$1$1, composerStartRestartGroup, 0);
            LogGasViewModel logGasViewModel5 = logGasViewModel3;
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(85966206, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt.LogGasScreen.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    ComposerKt.sourceInformation(composer3, "C61@2690L96,59@2565L235:LogGasScreen.kt#f9gjzf");
                    if ((i9 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(85966206, i9, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen.<anonymous> (LogGasScreen.kt:59)");
                    }
                    Function2<Composer, Integer, Unit> function2M7229getLambda1$app_debug = ComposableSingletons$LogGasScreenKt.INSTANCE.m7229getLambda1$app_debug();
                    final Function0<Unit> function0 = onNavigateBack;
                    AppBarKt.m1797TopAppBarGHTll3U(function2M7229getLambda1$app_debug, null, ComposableLambdaKt.rememberComposableLambda(-2143084680, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt.LogGasScreen.2.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                            invoke(composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i10) {
                            ComposerKt.sourceInformation(composer4, "C61@2692L92:LogGasScreen.kt#f9gjzf");
                            if ((i10 & 3) == 2 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2143084680, i10, -1, "com.foodrankchallenge.ui.screens.digestive.LogGasScreen.<anonymous>.<anonymous> (LogGasScreen.kt:61)");
                            }
                            IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$LogGasScreenKt.INSTANCE.m7230getLambda2$app_debug(), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), null, 0.0f, null, null, null, composer3, 390, ExponentialBackoffSender.RND_MAX);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1149078409, true, new AnonymousClass3(stateCollectAsStateWithLifecycle, logGasViewModel3), composerStartRestartGroup, 54), composer2, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            logGasViewModel2 = logGasViewModel5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.digestive.LogGasScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LogGasScreenKt.LogGasScreen$lambda$2(onNavigateBack, logGasViewModel2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LogGasUiState LogGasScreen$lambda$0(State<LogGasUiState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LogGasScreen$lambda$2(Function0 function0, LogGasViewModel logGasViewModel, int i, int i2, Composer composer, int i3) {
        LogGasScreen(function0, logGasViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
