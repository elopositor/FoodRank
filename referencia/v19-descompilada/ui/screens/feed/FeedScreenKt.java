package com.foodrankchallenge.ui.screens.feed;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.PendingKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.BadgeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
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
import androidx.core.view.PointerIconCompat;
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

/* JADX INFO: compiled from: FeedScreen.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a]\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u008a\u008e\u0002"}, d2 = {"FeedScreen", "", "onUploadMeal", "Lkotlin/Function0;", "onOpenEvaluations", "onMealClick", "Lkotlin/Function1;", "", "onAuthorClick", "viewModel", "Lcom/foodrankchallenge/ui/screens/feed/FeedViewModel;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/foodrankchallenge/ui/screens/feed/FeedViewModel;Landroidx/compose/runtime/Composer;II)V", "app_debug", "uiState", "Lcom/foodrankchallenge/ui/screens/feed/FeedUiState;", "mealPendingDelete", "Lcom/foodrankchallenge/domain/model/Meal;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FeedScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: FeedScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass5 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Meal> $mealPendingDelete$delegate;
        final /* synthetic */ Function1<String, Unit> $onAuthorClick;
        final /* synthetic */ Function1<String, Unit> $onMealClick;
        final /* synthetic */ Function0<Unit> $onOpenEvaluations;
        final /* synthetic */ Function0<Unit> $onUploadMeal;
        final /* synthetic */ State<FeedUiState> $uiState$delegate;
        final /* synthetic */ FeedViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(State<FeedUiState> state, Function0<Unit> function0, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, FeedViewModel feedViewModel, Function0<Unit> function3, MutableState<Meal> mutableState) {
            this.$uiState$delegate = state;
            this.$onOpenEvaluations = function0;
            this.$onMealClick = function1;
            this.$onAuthorClick = function2;
            this.$viewModel = feedViewModel;
            this.$onUploadMeal = function3;
            this.$mealPendingDelete$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7(final State state, final Function0 function0, final Function1 function1, final Function1 function2, final MutableState mutableState, FeedViewModel feedViewModel, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            if (FeedScreenKt.FeedScreen$lambda$2(state).getPendingCount() > 0) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1167375482, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$5$3$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        ComposerKt.sourceInformation(composer, "C110@4798L11,110@4756L71,111@4858L1342,108@4635L1565:FeedScreen.kt#spoif7");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1167375482, i, -1, "com.foodrankchallenge.ui.screens.feed.FeedScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FeedScreen.kt:108)");
                        }
                        Function0<Unit> function3 = function0;
                        CardColors cardColorsM1853cardColorsro_MJ88 = CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer(), 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14);
                        final State<FeedUiState> state2 = state;
                        CardKt.Card(function3, null, false, null, cardColorsM1853cardColorsro_MJ88, null, null, null, ComposableLambdaKt.rememberComposableLambda(1289968303, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$5$3$1$1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                                invoke(columnScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope Card, Composer composer2, int i2) {
                                Function0<ComposeUiNode> function4;
                                Function0<ComposeUiNode> function5;
                                Intrinsics.checkNotNullParameter(Card, "$this$Card");
                                ComposerKt.sourceInformation(composer2, "C112@4892L1278:FeedScreen.kt#spoif7");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1289968303, i2, -1, "com.foodrankchallenge.ui.screens.feed.FeedScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FeedScreen.kt:112)");
                                }
                                Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(16));
                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                State<FeedUiState> state3 = state2;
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
                                    function4 = constructor;
                                    composer2.createNode(function4);
                                } else {
                                    function4 = constructor;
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
                                int i5 = ((390 >> 6) & 112) | 6;
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer2, -1123816023, "C116@5193L11,116@5139L74,117@5250L29,118@5316L820:FeedScreen.kt#spoif7");
                                IconKt.m2174Iconww6aTOc(PendingKt.getPending(Icons.Filled.INSTANCE), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary(), composer2, 48, 4);
                                SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(12)), composer2, 6);
                                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int i6 = ((((0 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    function5 = constructor2;
                                    composer2.createNode(function5);
                                } else {
                                    function5 = constructor2;
                                    composer2.useNode();
                                }
                                Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer2);
                                Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                int i7 = (i6 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i8 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer2, 310449906, "C121@5611L10,123@5779L11,119@5397L443,126@5979L10,127@6067L11,125@5881L217:FeedScreen.kt#spoif7");
                                TextKt.m2717Text4IGK_g("Tienes " + FeedScreenKt.FeedScreen$lambda$2(state3).getPendingCount() + " comida" + (FeedScreenKt.FeedScreen$lambda$2(state3).getPendingCount() != 1 ? "s" : "") + " por evaluar", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                                TextKt.m2717Text4IGK_g("Toca para evaluar ahora", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnPrimaryContainer(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 6, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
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
                        }, composer, 54), composer, 100663296, 238);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 3, null);
            }
            final List<Meal> meals = FeedScreenKt.FeedScreen$lambda$2(state).getMeals();
            final Function1 function3 = new Function1() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$5$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FeedScreenKt.AnonymousClass5.invoke$lambda$8$lambda$7$lambda$3((Meal) obj);
                }
            };
            final FeedScreenKt$FeedScreen$5$invoke$lambda$8$lambda$7$$inlined$items$default$1 feedScreenKt$FeedScreen$5$invoke$lambda$8$lambda$7$$inlined$items$default$1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$5$invoke$lambda$8$lambda$7$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((Meal) obj);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(Meal meal) {
                    return null;
                }
            };
            LazyColumn.items(meals.size(), new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$5$invoke$lambda$8$lambda$7$$inlined$items$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(int i) {
                    return function3.invoke(meals.get(i));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }
            }, new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$5$invoke$lambda$8$lambda$7$$inlined$items$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(int i) {
                    return feedScreenKt$FeedScreen$5$invoke$lambda$8$lambda$7$$inlined$items$default$1.invoke(meals.get(i));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }
            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$5$invoke$lambda$8$lambda$7$$inlined$items$default$4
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
                    Object obj2;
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
                    final Meal meal = (Meal) meals.get(i);
                    composer.startReplaceGroup(-1118046773);
                    ComposerKt.sourceInformation(composer, "C*139@6578L24,140@6646L28,135@6342L417:FeedScreen.kt#spoif7");
                    String currentUserId = FeedScreenKt.FeedScreen$lambda$2(state).getCurrentUserId();
                    boolean zContains = FeedScreenKt.FeedScreen$lambda$2(state).getEvaluatedMealIds().contains(meal.getId());
                    composer.startReplaceGroup(1072319791);
                    ComposerKt.sourceInformation(composer, "CC(remember):FeedScreen.kt#9igjgp");
                    boolean zChanged = composer.changed(function1) | composer.changedInstance(meal);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        final Function1 function4 = function1;
                        obj = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$5$3$1$3$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function4.invoke(meal.getId());
                            }
                        };
                        composer.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue;
                    }
                    Function0 function5 = (Function0) obj;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(1072321971);
                    ComposerKt.sourceInformation(composer, "CC(remember):FeedScreen.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(meal);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState2 = mutableState;
                        obj2 = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$5$3$1$3$2$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                mutableState2.setValue(meal);
                            }
                        };
                        composer.updateRememberedValue(obj2);
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    composer.endReplaceGroup();
                    MealCardKt.MealCard(meal, currentUserId, zContains, function5, (Function0) obj2, function2, null, composer, (i4 >> 3) & 14, 64);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            if (FeedScreenKt.FeedScreen$lambda$2(state).getHasMore()) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1129690319, true, new FeedScreenKt$FeedScreen$5$3$1$4(feedViewModel, state)), 3, null);
            }
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$FeedScreenKt.INSTANCE.m7296getLambda9$app_debug(), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$8$lambda$7$lambda$3(Meal it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getId();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation(composer, "C:FeedScreen.kt#spoif7");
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
                ComposerKt.traceEventStart(-1261359158, i3, -1, "com.foodrankchallenge.ui.screens.feed.FeedScreen.<anonymous> (FeedScreen.kt:83)");
            }
            if (FeedScreenKt.FeedScreen$lambda$2(this.$uiState$delegate).isLoading()) {
                composer.startReplaceGroup(-102440141);
                ComposerKt.sourceInformation(composer, "85@3415L149");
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
                ComposerKt.sourceInformationMarkerStart(composer, 1054080559, "C86@3519L27:FeedScreen.kt#spoif7");
                ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else if (FeedScreenKt.FeedScreen$lambda$2(this.$uiState$delegate).getAllMeals().isEmpty()) {
                composer.startReplaceGroup(-102203983);
                ComposerKt.sourceInformation(composer, "90@3639L599");
                Modifier modifierPadding2 = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                Function0<Unit> function2 = this.$onUploadMeal;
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
                ComposerKt.sourceInformationMarkerStart(composer, 1054316717, "C91@3743L477:FeedScreen.kt#spoif7");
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
                ComposerKt.sourceInformationMarkerStart(composer, 663806073, "C92@3862L10,92@3828L58,93@3911L30,94@4030L10,94@3966L87,95@4078L29,96@4132L66:FeedScreen.kt#spoif7");
                TextKt.m2717Text4IGK_g("🍽️", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getDisplayLarge(), composer, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), composer, 6);
                TextKt.m2717Text4IGK_g("Se el primero en subir una comida", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), composer, 6, 0, 65534);
                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer, 6);
                ButtonKt.Button(function2, null, false, null, null, null, null, null, null, ComposableSingletons$FeedScreenKt.INSTANCE.m7295getLambda8$app_debug(), composer, 805306368, 510);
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
                composer.startReplaceGroup(-101480009);
                ComposerKt.sourceInformation(composer, "105@4522L2858,101@4291L3089");
                Modifier modifierPadding3 = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
                PaddingValues paddingValuesM677PaddingValues0680j_4 = PaddingKt.m677PaddingValues0680j_4(Dp.m6666constructorimpl(16));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
                composer.startReplaceGroup(-280360508);
                ComposerKt.sourceInformation(composer, "CC(remember):FeedScreen.kt#9igjgp");
                boolean zChanged = composer.changed(this.$uiState$delegate) | composer.changed(this.$onOpenEvaluations) | composer.changed(this.$onMealClick) | composer.changed(this.$onAuthorClick) | composer.changedInstance(this.$viewModel);
                final State<FeedUiState> state = this.$uiState$delegate;
                final Function0<Unit> function3 = this.$onOpenEvaluations;
                final Function1<String, Unit> function4 = this.$onMealClick;
                final Function1<String, Unit> function5 = this.$onAuthorClick;
                final MutableState<Meal> mutableState = this.$mealPendingDelete$delegate;
                final FeedViewModel feedViewModel = this.$viewModel;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FeedScreenKt.AnonymousClass5.invoke$lambda$8$lambda$7(state, function3, function4, function5, mutableState, feedViewModel, (LazyListScope) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierPadding3, null, paddingValuesM677PaddingValues0680j_4, false, horizontalOrVerticalM564spacedBy0680j_4, null, null, false, (Function1) objRememberedValue, composer, 24960, 234);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final void FeedScreen(final Function0<Unit> onUploadMeal, final Function0<Unit> onOpenEvaluations, final Function1<? super String, Unit> onMealClick, Function1<? super String, Unit> function1, FeedViewModel feedViewModel, Composer composer, final int i, final int i2) {
        Function1<? super String, Unit> function2;
        FeedViewModel feedViewModel2;
        Function1<? super String, Unit> function3;
        int i3;
        Function1<? super String, Unit> function4;
        FeedViewModel feedViewModel3;
        Object obj;
        Object objMutableStateOf$default;
        Object obj2;
        Composer composer2;
        Composer composer3;
        Intrinsics.checkNotNullParameter(onUploadMeal, "onUploadMeal");
        Intrinsics.checkNotNullParameter(onOpenEvaluations, "onOpenEvaluations");
        Intrinsics.checkNotNullParameter(onMealClick, "onMealClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1271299591);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FeedScreen)P(3,2,1)29@1136L29,31@1196L40,61@2478L579,75@3090L239,82@3336L4074,60@2451L4959:FeedScreen.kt#spoif7");
        int i4 = i;
        if ((i2 & 1) != 0) {
            i4 |= 6;
        } else if ((i & 6) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onUploadMeal) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onOpenEvaluations) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onMealClick) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i4 |= 3072;
            function2 = function1;
        } else if ((i & 3072) == 0) {
            function2 = function1;
            i4 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
        } else {
            function2 = function1;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                feedViewModel2 = feedViewModel;
                int i6 = composerStartRestartGroup.changedInstance(feedViewModel2) ? 16384 : 8192;
                i4 |= i6;
            } else {
                feedViewModel2 = feedViewModel;
            }
            i4 |= i6;
        } else {
            feedViewModel2 = feedViewModel;
        }
        if ((i4 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            function4 = function2;
            feedViewModel3 = feedViewModel2;
            composer3 = composerStartRestartGroup;
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "26@1044L2,27@1079L15");
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if (i5 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-364709283);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FeedScreen.kt#9igjgp");
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return FeedScreenKt.FeedScreen$lambda$1$lambda$0((String) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue;
                    }
                    function3 = (Function1) obj;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function3 = function2;
                }
                if ((i2 & 16) != 0) {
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
                    ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) FeedViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i7 << 3) & 896) | 36936, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    i3 = i4 & (-57345);
                    function4 = function3;
                    feedViewModel3 = (FeedViewModel) viewModel;
                } else {
                    i3 = i4;
                    function4 = function3;
                    feedViewModel3 = feedViewModel2;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 16) != 0) {
                    i4 &= -57345;
                }
                function4 = function2;
                feedViewModel3 = feedViewModel2;
                i3 = i4;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1271299591, i3, -1, "com.foodrankchallenge.ui.screens.feed.FeedScreen (FeedScreen.kt:28)");
            }
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(feedViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            composerStartRestartGroup.startReplaceGroup(-364704381);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FeedScreen.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue2;
            }
            final MutableState mutableState = (MutableState) objMutableStateOf$default;
            composerStartRestartGroup.endReplaceGroup();
            final Meal mealFeedScreen$lambda$4 = FeedScreen$lambda$4(mutableState);
            composerStartRestartGroup.startReplaceGroup(-364701157);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*35@1327L28,39@1709L587,54@2326L103,38@1572L107,34@1283L1156");
            if (mealFeedScreen$lambda$4 == null) {
                composer2 = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(-280465578);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FeedScreen.kt#9igjgp");
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeedScreenKt.FeedScreen$lambda$8$lambda$7$lambda$6(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue3;
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m1785AlertDialogOix01E0((Function0) obj2, ComposableLambdaKt.rememberComposableLambda(398638013, true, new FeedScreenKt$FeedScreen$2$2(feedViewModel3, mealFeedScreen$lambda$4, mutableState, stateCollectAsStateWithLifecycle), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-469289349, true, new FeedScreenKt$FeedScreen$2$3(mutableState), composer2, 54), ComposableSingletons$FeedScreenKt.INSTANCE.m7289getLambda2$app_debug(), ComposableSingletons$FeedScreenKt.INSTANCE.m7290getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(-1771180392, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$2$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i8) {
                        ComposerKt.sourceInformation(composer4, "C38@1574L103:FeedScreen.kt#spoif7");
                        if ((i8 & 3) == 2 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1771180392, i8, -1, "com.foodrankchallenge.ui.screens.feed.FeedScreen.<anonymous>.<anonymous> (FeedScreen.kt:38)");
                        }
                        TextKt.m2717Text4IGK_g("¿Seguro que quieres eliminar la comida de " + mealFeedScreen$lambda$4.getAuthorName() + "? Esta accion no se puede deshacer.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1797174, 0, 16260);
                Unit unit = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            Composer composer4 = composer2;
            composer3 = composer4;
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(1155106741, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt.FeedScreen.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                    invoke(composer5, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer5, int i8) {
                    ComposerKt.sourceInformation(composer5, "C64@2610L423,62@2492L555:FeedScreen.kt#spoif7");
                    if ((i8 & 3) == 2 && composer5.getSkipping()) {
                        composer5.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1155106741, i8, -1, "com.foodrankchallenge.ui.screens.feed.FeedScreen.<anonymous> (FeedScreen.kt:62)");
                    }
                    Function2<Composer, Integer, Unit> function2M7291getLambda4$app_debug = ComposableSingletons$FeedScreenKt.INSTANCE.m7291getLambda4$app_debug();
                    final State<FeedUiState> state = stateCollectAsStateWithLifecycle;
                    final Function0<Unit> function0 = onOpenEvaluations;
                    AppBarKt.m1797TopAppBarGHTll3U(function2M7291getLambda4$app_debug, null, null, ComposableLambdaKt.rememberComposableLambda(-31014108, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt.FeedScreen.3.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer6, Integer num) {
                            invoke(rowScope, composer6, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope TopAppBar, Composer composer6, int i9) {
                            Intrinsics.checkNotNullParameter(TopAppBar, "$this$TopAppBar");
                            ComposerKt.sourceInformation(composer6, "C66@2706L51,66@2759L234,66@2688L305:FeedScreen.kt#spoif7");
                            if ((i9 & 17) == 16 && composer6.getSkipping()) {
                                composer6.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-31014108, i9, -1, "com.foodrankchallenge.ui.screens.feed.FeedScreen.<anonymous>.<anonymous> (FeedScreen.kt:65)");
                            }
                            if (FeedScreenKt.FeedScreen$lambda$2(state).getPendingCount() > 0) {
                                final State<FeedUiState> state2 = state;
                                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1495013919, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt.FeedScreen.3.1.1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer7, Integer num) {
                                        invoke(boxScope, composer7, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(BoxScope BadgedBox, Composer composer7, int i10) {
                                        Intrinsics.checkNotNullParameter(BadgedBox, "$this$BadgedBox");
                                        ComposerKt.sourceInformation(composer7, "C66@2714L41,66@2708L47:FeedScreen.kt#spoif7");
                                        if ((i10 & 17) == 16 && composer7.getSkipping()) {
                                            composer7.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1495013919, i10, -1, "com.foodrankchallenge.ui.screens.feed.FeedScreen.<anonymous>.<anonymous>.<anonymous> (FeedScreen.kt:66)");
                                        }
                                        final State<FeedUiState> state3 = state2;
                                        BadgeKt.m1813BadgeeopBjH0(null, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(1651538388, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt.FeedScreen.3.1.1.1
                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer8, Integer num) {
                                                invoke(rowScope, composer8, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(RowScope Badge, Composer composer8, int i11) {
                                                Intrinsics.checkNotNullParameter(Badge, "$this$Badge");
                                                ComposerKt.sourceInformation(composer8, "C66@2716L37:FeedScreen.kt#spoif7");
                                                if ((i11 & 17) == 16 && composer8.getSkipping()) {
                                                    composer8.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1651538388, i11, -1, "com.foodrankchallenge.ui.screens.feed.FeedScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FeedScreen.kt:66)");
                                                }
                                                TextKt.m2717Text4IGK_g(String.valueOf(FeedScreenKt.FeedScreen$lambda$2(state3).getPendingCount()), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer8, 0, 0, 131070);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer7, 54), composer7, 3072, 7);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer6, 54);
                                final Function0<Unit> function5 = function0;
                                BadgeKt.BadgedBox(composableLambdaRememberComposableLambda, null, ComposableLambdaKt.rememberComposableLambda(-1670136221, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt.FeedScreen.3.1.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer7, Integer num) {
                                        invoke(boxScope, composer7, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(BoxScope BadgedBox, Composer composer7, int i10) {
                                        Intrinsics.checkNotNullParameter(BadgedBox, "$this$BadgedBox");
                                        ComposerKt.sourceInformation(composer7, "C67@2789L178:FeedScreen.kt#spoif7");
                                        if ((i10 & 17) == 16 && composer7.getSkipping()) {
                                            composer7.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1670136221, i10, -1, "com.foodrankchallenge.ui.screens.feed.FeedScreen.<anonymous>.<anonymous>.<anonymous> (FeedScreen.kt:67)");
                                        }
                                        IconButtonKt.IconButton(function5, null, false, null, null, ComposableSingletons$FeedScreenKt.INSTANCE.m7292getLambda5$app_debug(), composer7, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer6, 54), composer6, 390, 2);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer5, 54), 0.0f, null, null, null, composer5, 3078, 246);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), null, null, ComposableLambdaKt.rememberComposableLambda(1917839250, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt.FeedScreen.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                    invoke(composer5, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer5, int i8) {
                    ComposerKt.sourceInformation(composer5, "C76@3104L215:FeedScreen.kt#spoif7");
                    if ((i8 & 3) == 2 && composer5.getSkipping()) {
                        composer5.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1917839250, i8, -1, "com.foodrankchallenge.ui.screens.feed.FeedScreen.<anonymous> (FeedScreen.kt:76)");
                    }
                    FloatingActionButtonKt.m2147ExtendedFloatingActionButtonElI57k(ComposableSingletons$FeedScreenKt.INSTANCE.m7293getLambda6$app_debug(), ComposableSingletons$FeedScreenKt.INSTANCE.m7294getLambda7$app_debug(), onUploadMeal, null, false, null, 0L, 0L, null, null, composer5, 54, PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(-1261359158, true, new AnonymousClass5(stateCollectAsStateWithLifecycle, onOpenEvaluations, onMealClick, function4, feedViewModel3, onUploadMeal, mutableState), composer4, 54), composer3, 805330992, 493);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super String, Unit> function5 = function4;
            final FeedViewModel feedViewModel4 = feedViewModel3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return FeedScreenKt.FeedScreen$lambda$9(onUploadMeal, onOpenEvaluations, onMealClick, function5, feedViewModel4, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FeedUiState FeedScreen$lambda$2(State<FeedUiState> state) {
        return state.getValue();
    }

    private static final Meal FeedScreen$lambda$4(MutableState<Meal> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedScreen$lambda$8$lambda$7$lambda$6(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedScreen$lambda$9(Function0 function0, Function0 function1, Function1 function2, Function1 function3, FeedViewModel feedViewModel, int i, int i2, Composer composer, int i3) {
        FeedScreen(function0, function1, function2, function3, feedViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
