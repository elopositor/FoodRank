package com.foodrankchallenge.ui.screens.evaluate;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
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
import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.ui.components.MealCardKt;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingEvaluationsScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a9\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002"}, d2 = {"PendingEvaluationsScreen", "", "onEvaluateMeal", "Lkotlin/Function1;", "", "onNavigateBack", "Lkotlin/Function0;", "viewModel", "Lcom/foodrankchallenge/ui/screens/evaluate/PendingEvaluationsViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/foodrankchallenge/ui/screens/evaluate/PendingEvaluationsViewModel;Landroidx/compose/runtime/Composer;II)V", "app_debug", "uiState", "Lcom/foodrankchallenge/ui/screens/evaluate/PendingEvaluationsUiState;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PendingEvaluationsScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreenKt$PendingEvaluationsScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: PendingEvaluationsScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onEvaluateMeal;
        final /* synthetic */ List<Meal> $pendingMeals;
        final /* synthetic */ State<PendingEvaluationsUiState> $uiState$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<Meal> list, State<PendingEvaluationsUiState> state, Function1<? super String, Unit> function1) {
            this.$pendingMeals = list;
            this.$uiState$delegate = state;
            this.$onEvaluateMeal = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(final List list, final Function1 function1, final State state, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1426140073, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreenKt$PendingEvaluationsScreen$2$3$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C70@3017L10,71@3090L11,68@2836L308:PendingEvaluationsScreen.kt#h28xtk");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1426140073, i, -1, "com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PendingEvaluationsScreen.kt:68)");
                    }
                    TextKt.m2717Text4IGK_g(list.size() + " comida" + (list.size() != 1 ? "s" : "") + " esperando tu evaluación", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, 0, 0, 65530);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
            final Function1 function2 = new Function1() { // from class: com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreenKt$PendingEvaluationsScreen$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PendingEvaluationsScreenKt.AnonymousClass2.invoke$lambda$7$lambda$6$lambda$3((Meal) obj);
                }
            };
            final PendingEvaluationsScreenKt$PendingEvaluationsScreen$2$invoke$lambda$7$lambda$6$$inlined$items$default$1 pendingEvaluationsScreenKt$PendingEvaluationsScreen$2$invoke$lambda$7$lambda$6$$inlined$items$default$1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreenKt$PendingEvaluationsScreen$2$invoke$lambda$7$lambda$6$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((Meal) obj);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(Meal meal) {
                    return null;
                }
            };
            LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreenKt$PendingEvaluationsScreen$2$invoke$lambda$7$lambda$6$$inlined$items$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(int i) {
                    return function2.invoke(list.get(i));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }
            }, new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreenKt$PendingEvaluationsScreen$2$invoke$lambda$7$lambda$6$$inlined$items$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(int i) {
                    return pendingEvaluationsScreenKt$PendingEvaluationsScreen$2$invoke$lambda$7$lambda$6$$inlined$items$default$1.invoke(list.get(i));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }
            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreenKt$PendingEvaluationsScreen$2$invoke$lambda$7$lambda$6$$inlined$items$default$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                    Object obj;
                    ComposerKt.sourceInformation(composer, "C152@7074L22:LazyDsl.kt#428nma");
                    int i3 = i2;
                    if ((i2 & 6) == 0) {
                        i3 |= composer.changed(lazyItemScope) ? 4 : 2;
                    }
                    if ((i2 & 48) == 0) {
                        i3 |= composer.changed(i) ? 32 : 16;
                    }
                    if ((i3 & 147) == 146 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                    }
                    int i4 = i3 & 14;
                    final Meal meal = (Meal) list.get(i);
                    composer.startReplaceGroup(2023568930);
                    ComposerKt.sourceInformation(composer, "C*79@3464L27,75@3258L259:PendingEvaluationsScreen.kt#h28xtk");
                    String currentUserId = PendingEvaluationsScreenKt.PendingEvaluationsScreen$lambda$0(state).getCurrentUserId();
                    composer.startReplaceGroup(65282777);
                    ComposerKt.sourceInformation(composer, "CC(remember):PendingEvaluationsScreen.kt#9igjgp");
                    boolean zChanged = composer.changed(function1) | composer.changedInstance(meal);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        final Function1 function3 = function1;
                        obj = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreenKt$PendingEvaluationsScreen$2$3$1$3$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function3.invoke(meal.getId());
                            }
                        };
                        composer.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue;
                    }
                    composer.endReplaceGroup();
                    MealCardKt.MealCard(meal, currentUserId, false, (Function0) obj, null, null, null, composer, ((i4 >> 3) & 14) | 384, 112);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$7$lambda$6$lambda$3(Meal it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getId();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer composer, int i) {
            Object obj;
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation(composer, "C:PendingEvaluationsScreen.kt#h28xtk");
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
                ComposerKt.traceEventStart(-744605228, i3, -1, "com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreen.<anonymous> (PendingEvaluationsScreen.kt:44)");
            }
            if (PendingEvaluationsScreenKt.PendingEvaluationsScreen$lambda$0(this.$uiState$delegate).isLoading()) {
                composer.startReplaceGroup(1101252076);
                ComposerKt.sourceInformation(composer, "46@1621L149");
                Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i4 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 1774318440, "C47@1725L27:PendingEvaluationsScreen.kt#h28xtk");
                ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else if (this.$pendingMeals.isEmpty()) {
                composer.startReplaceGroup(1101486095);
                ComposerKt.sourceInformation(composer, "51@1841L658");
                Modifier modifierPadding2 = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierPadding2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i7 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function0 = constructor2;
                    composer.createNode(function0);
                } else {
                    function0 = constructor2;
                    composer.useNode();
                }
                Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i9 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 1774552459, "C52@1945L536:PendingEvaluationsScreen.kt#h28xtk");
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i10 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function1 = constructor3;
                    composer.createNode(function1);
                } else {
                    function1 = constructor3;
                    composer.useNode();
                }
                Composer composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = (i10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i12 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 1596334039, "C53@2062L10,53@2030L56,54@2111L30,55@2210L10,55@2166L96,56@2357L10,57@2430L11,56@2287L172:PendingEvaluationsScreen.kt#h28xtk");
                TextKt.m2717Text4IGK_g("✅", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getDisplayLarge(), composer, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), composer, 6);
                TextKt.m2717Text4IGK_g("¡Todo al día!", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), composer, 196614, 0, 65502);
                TextKt.m2717Text4IGK_g("No tienes comidas pendientes de evaluar", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1102202164);
                ComposerKt.sourceInformation(composer, "66@2783L774,62@2552L1005");
                Modifier modifierPadding3 = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
                PaddingValues paddingValuesM677PaddingValues0680j_4 = PaddingKt.m677PaddingValues0680j_4(Dp.m6666constructorimpl(16));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
                composer.startReplaceGroup(1698130599);
                ComposerKt.sourceInformation(composer, "CC(remember):PendingEvaluationsScreen.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(this.$pendingMeals) | composer.changed(this.$uiState$delegate) | composer.changed(this.$onEvaluateMeal);
                final List<Meal> list = this.$pendingMeals;
                final Function1<String, Unit> function2 = this.$onEvaluateMeal;
                final State<PendingEvaluationsUiState> state = this.$uiState$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreenKt$PendingEvaluationsScreen$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PendingEvaluationsScreenKt.AnonymousClass2.invoke$lambda$7$lambda$6(list, function2, state, (LazyListScope) obj2);
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierPadding3, null, paddingValuesM677PaddingValues0680j_4, false, horizontalOrVerticalM564spacedBy0680j_4, null, null, false, (Function1) obj, composer, 24960, 234);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final void PendingEvaluationsScreen(final Function1<? super String, Unit> onEvaluateMeal, final Function0<Unit> onNavigateBack, PendingEvaluationsViewModel pendingEvaluationsViewModel, Composer composer, final int i, final int i2) {
        PendingEvaluationsViewModel pendingEvaluationsViewModel2;
        PendingEvaluationsViewModel pendingEvaluationsViewModel3;
        Intrinsics.checkNotNullParameter(onEvaluateMeal, "onEvaluateMeal");
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1581653827);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PendingEvaluationsScreen)24@955L29,28@1061L474,43@1542L2045,27@1034L2553:PendingEvaluationsScreen.kt#h28xtk");
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 |= 6;
        } else if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onEvaluateMeal) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onNavigateBack) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                pendingEvaluationsViewModel2 = pendingEvaluationsViewModel;
                int i4 = composerStartRestartGroup.changedInstance(pendingEvaluationsViewModel2) ? 256 : 128;
                i3 |= i4;
            } else {
                pendingEvaluationsViewModel2 = pendingEvaluationsViewModel;
            }
            i3 |= i4;
        } else {
            pendingEvaluationsViewModel2 = pendingEvaluationsViewModel;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            pendingEvaluationsViewModel3 = pendingEvaluationsViewModel2;
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "22@898L15");
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            } else if ((i2 & 4) != 0) {
                composerStartRestartGroup.startReplaceableGroup(1890788296);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(hiltViewModel)P(1)*45@1969L7,50@2112L47,51@2171L54:HiltViewModel.kt#9mcars");
                ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composerStartRestartGroup, LocalViewModelStoreOwner.$stable);
                if (current == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                }
                ViewModelProvider.Factory factoryCreateHiltViewModelFactory = HiltViewModelKt.createHiltViewModelFactory(current, composerStartRestartGroup, 0 & 14);
                int i5 = (0 & 14) | (0 & 112);
                composerStartRestartGroup.startReplaceableGroup(1729797275);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(viewModel)P(3,2,1)*80@3834L7,90@4209L68:ViewModel.kt#3tja67");
                ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) PendingEvaluationsViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i5 << 3) & 896) | 36936, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                pendingEvaluationsViewModel2 = (PendingEvaluationsViewModel) viewModel;
                i3 &= -897;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1581653827, i3, -1, "com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreen (PendingEvaluationsScreen.kt:23)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(pendingEvaluationsViewModel2.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(331493887, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreenKt.PendingEvaluationsScreen.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i6) {
                    ComposerKt.sourceInformation(composer2, "C36@1314L197,29@1075L450:PendingEvaluationsScreen.kt#h28xtk");
                    if ((i6 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(331493887, i6, -1, "com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreen.<anonymous> (PendingEvaluationsScreen.kt:29)");
                    }
                    Function2<Composer, Integer, Unit> function2M7280getLambda1$app_debug = ComposableSingletons$PendingEvaluationsScreenKt.INSTANCE.m7280getLambda1$app_debug();
                    final Function0<Unit> function0 = onNavigateBack;
                    AppBarKt.m1797TopAppBarGHTll3U(function2M7280getLambda1$app_debug, null, ComposableLambdaKt.rememberComposableLambda(1088994885, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreenKt.PendingEvaluationsScreen.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i7) {
                            ComposerKt.sourceInformation(composer3, "C37@1336L157:PendingEvaluationsScreen.kt#h28xtk");
                            if ((i7 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1088994885, i7, -1, "com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreen.<anonymous>.<anonymous> (PendingEvaluationsScreen.kt:37)");
                            }
                            IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$PendingEvaluationsScreenKt.INSTANCE.m7281getLambda2$app_debug(), composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), null, 0.0f, null, null, null, composer2, 390, ExponentialBackoffSender.RND_MAX);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(-744605228, true, new AnonymousClass2(PendingEvaluationsScreen$lambda$0(stateCollectAsStateWithLifecycle).getPendingMeals(), stateCollectAsStateWithLifecycle, onEvaluateMeal), composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            pendingEvaluationsViewModel3 = pendingEvaluationsViewModel2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final PendingEvaluationsViewModel pendingEvaluationsViewModel4 = pendingEvaluationsViewModel3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.evaluate.PendingEvaluationsScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PendingEvaluationsScreenKt.PendingEvaluationsScreen$lambda$1(onEvaluateMeal, onNavigateBack, pendingEvaluationsViewModel4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingEvaluationsUiState PendingEvaluationsScreen$lambda$0(State<PendingEvaluationsUiState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PendingEvaluationsScreen$lambda$1(Function1 function1, Function0 function0, PendingEvaluationsViewModel pendingEvaluationsViewModel, int i, int i2, Composer composer, int i3) {
        PendingEvaluationsScreen(function1, function0, pendingEvaluationsViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
