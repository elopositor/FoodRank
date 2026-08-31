package com.foodrankchallenge.ui.screens.history;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TabRowKt;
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
import com.foodrankchallenge.domain.model.MealType;
import com.foodrankchallenge.ui.components.MealCardKt;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: UserHistoryScreen.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002"}, d2 = {"UserHistoryScreen", "", "userId", "", "onNavigateBack", "Lkotlin/Function0;", "viewModel", "Lcom/foodrankchallenge/ui/screens/history/UserHistoryViewModel;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/foodrankchallenge/ui/screens/history/UserHistoryViewModel;Landroidx/compose/runtime/Composer;II)V", "app_debug", "uiState", "Lcom/foodrankchallenge/ui/screens/history/UserHistoryUiState;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class UserHistoryScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: UserHistoryScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ SimpleDateFormat $dateSdf;
        final /* synthetic */ SimpleDateFormat $displaySdf;
        final /* synthetic */ State<UserHistoryUiState> $uiState$delegate;
        final /* synthetic */ UserHistoryViewModel $viewModel;

        AnonymousClass3(UserHistoryViewModel userHistoryViewModel, State<UserHistoryUiState> state, SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2) {
            this.$viewModel = userHistoryViewModel;
            this.$uiState$delegate = state;
            this.$displaySdf = simpleDateFormat;
            this.$dateSdf = simpleDateFormat2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$15$lambda$14$lambda$13(final List list, final State state, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            final Function1 function1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UserHistoryScreenKt.AnonymousClass3.invoke$lambda$15$lambda$14$lambda$13$lambda$10((Meal) obj);
                }
            };
            final UserHistoryScreenKt$UserHistoryScreen$3$invoke$lambda$15$lambda$14$lambda$13$$inlined$items$default$1 userHistoryScreenKt$UserHistoryScreen$3$invoke$lambda$15$lambda$14$lambda$13$$inlined$items$default$1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3$invoke$lambda$15$lambda$14$lambda$13$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((Meal) obj);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(Meal meal) {
                    return null;
                }
            };
            LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3$invoke$lambda$15$lambda$14$lambda$13$$inlined$items$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(int i) {
                    return function1.invoke(list.get(i));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }
            }, new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3$invoke$lambda$15$lambda$14$lambda$13$$inlined$items$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(int i) {
                    return userHistoryScreenKt$UserHistoryScreen$3$invoke$lambda$15$lambda$14$lambda$13$$inlined$items$default$1.invoke(list.get(i));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }
            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3$invoke$lambda$15$lambda$14$lambda$13$$inlined$items$default$4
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
                    Meal meal = (Meal) list.get(i);
                    composer.startReplaceGroup(1119127587);
                    ComposerKt.sourceInformation(composer, "C*115@5122L2,111@4917L233:UserHistoryScreen.kt#dzr9wr");
                    String currentUserId = UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).getCurrentUserId();
                    composer.startReplaceGroup(-1903555431);
                    ComposerKt.sourceInformation(composer, "CC(remember):UserHistoryScreen.kt#9igjgp");
                    Object objRememberedValue = composer.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        obj = new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3$1$4$1$2$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                            }
                        };
                        composer.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue;
                    }
                    composer.endReplaceGroup();
                    MealCardKt.MealCard(meal, currentUserId, true, (Function0) obj, null, null, null, composer, ((i4 >> 3) & 14) | 3456, 112);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            if (list.isEmpty()) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1591581204, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3$1$4$1$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Function0<ComposeUiNode> function0;
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        ComposerKt.sourceInformation(composer, "C120@5278L361:UserHistoryScreen.kt#dzr9wr");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1591581204, i, -1, "com.foodrankchallenge.ui.screens.history.UserHistoryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UserHistoryScreen.kt:120)");
                        }
                        Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(32));
                        Alignment center = Alignment.INSTANCE.getCenter();
                        State<UserHistoryUiState> state2 = state;
                        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
                        Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = (i2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i4 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer, -385076491, "C121@5393L216:UserHistoryScreen.kt#dzr9wr");
                        TextKt.m2717Text4IGK_g(UserHistoryScreenKt.UserHistoryScreen$lambda$0(state2).getSelectedDateFilter() != null ? "Sin comidas en esta fecha" : "Sin comidas en esta categoria", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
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
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$15$lambda$14$lambda$13$lambda$10(Meal it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$15$lambda$6$lambda$1$lambda$0(UserHistoryViewModel userHistoryViewModel) {
            userHistoryViewModel.setDateFilter(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$15$lambda$6$lambda$5$lambda$4$lambda$3(UserHistoryViewModel userHistoryViewModel, String str) {
            userHistoryViewModel.setDateFilter(str);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            boolean z;
            int iOrdinal;
            Object obj;
            Function0<ComposeUiNode> function1;
            Object obj2;
            Object objM7787constructorimpl;
            Object obj3;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation(composer, "C48@1811L3918:UserHistoryScreen.kt#dzr9wr");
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
                ComposerKt.traceEventStart(-1416859500, i3, -1, "com.foodrankchallenge.ui.screens.history.UserHistoryScreen.<anonymous> (UserHistoryScreen.kt:48)");
            }
            Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
            final UserHistoryViewModel userHistoryViewModel = this.$viewModel;
            final State<UserHistoryUiState> state = this.$uiState$delegate;
            SimpleDateFormat simpleDateFormat = this.$displaySdf;
            SimpleDateFormat simpleDateFormat2 = this.$dateSdf;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 420073208, "C51@2009L464,51@1926L547:UserHistoryScreen.kt#dzr9wr");
            MealType selectedFilter = UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).getSelectedFilter();
            if (selectedFilter != null) {
                z = true;
                iOrdinal = selectedFilter.ordinal() + 1;
            } else {
                z = true;
                iOrdinal = 0;
            }
            TabRowKt.m2617ScrollableTabRowsKfQg0A(iOrdinal, null, 0L, 0L, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(-1885934082, z, new UserHistoryScreenKt$UserHistoryScreen$3$1$1(userHistoryViewModel, state), composer, 54), composer, 12582912, WebSocketProtocol.PAYLOAD_SHORT);
            composer.startReplaceGroup(-1648999843);
            ComposerKt.sourceInformation(composer, "69@2879L21,66@2740L1307");
            if (!UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).isLoading() && (!UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).getMeals().isEmpty())) {
                List<String> listAvailableDates = userHistoryViewModel.availableDates(UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).getMeals());
                if (listAvailableDates.size() > 1) {
                    Modifier modifierM685paddingVpY3zN4 = PaddingKt.m685paddingVpY3zN4(ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), Dp.m6666constructorimpl(12), Dp.m6666constructorimpl(8));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, centerVertically, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM685paddingVpY3zN4);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i7 = ((((432 << 3) & 112) << 6) & 896) | 6;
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
                    int i8 = (i7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i9 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer, 52794374, "C77@3346L33,75@3221L248:UserHistoryScreen.kt#dzr9wr");
                    boolean z2 = UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).getSelectedDateFilter() == null;
                    composer.startReplaceGroup(832990266);
                    ComposerKt.sourceInformation(composer, "CC(remember):UserHistoryScreen.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(userHistoryViewModel);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UserHistoryScreenKt.AnonymousClass3.invoke$lambda$15$lambda$6$lambda$1$lambda$0(userHistoryViewModel);
                            }
                        };
                        composer.updateRememberedValue(obj2);
                    } else {
                        obj2 = objRememberedValue;
                    }
                    composer.endReplaceGroup();
                    ChipKt.FilterChip(z2, (Function0) obj2, ComposableSingletons$UserHistoryScreenKt.INSTANCE.m7304getLambda3$app_debug(), null, false, null, null, null, null, null, null, null, composer, 384, 0, 4088);
                    composer.startReplaceGroup(832995965);
                    ComposerKt.sourceInformation(composer, "*86@3876L36,87@3954L15,84@3740L259");
                    List<String> list = listAvailableDates;
                    boolean z3 = false;
                    for (final String str : list) {
                        List<String> list2 = list;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Date date = simpleDateFormat2.parse(str);
                            Intrinsics.checkNotNull(date);
                            objM7787constructorimpl = Result.m7787constructorimpl(simpleDateFormat.format(date));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                            objM7787constructorimpl = str;
                        }
                        final String str2 = (String) objM7787constructorimpl;
                        boolean z4 = z3;
                        boolean zAreEqual = Intrinsics.areEqual(UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).getSelectedDateFilter(), str);
                        composer.startReplaceGroup(1320874748);
                        ComposerKt.sourceInformation(composer, "CC(remember):UserHistoryScreen.kt#9igjgp");
                        boolean zChangedInstance2 = composer.changedInstance(userHistoryViewModel) | composer.changed(str);
                        SimpleDateFormat simpleDateFormat3 = simpleDateFormat;
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            obj3 = new Function0() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UserHistoryScreenKt.AnonymousClass3.invoke$lambda$15$lambda$6$lambda$5$lambda$4$lambda$3(userHistoryViewModel, str);
                                }
                            };
                            composer.updateRememberedValue(obj3);
                        } else {
                            obj3 = objRememberedValue2;
                        }
                        composer.endReplaceGroup();
                        ChipKt.FilterChip(zAreEqual, (Function0) obj3, ComposableLambdaKt.rememberComposableLambda(-1152791449, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3$1$2$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i10) {
                                ComposerKt.sourceInformation(composer2, "C87@3956L11:UserHistoryScreen.kt#dzr9wr");
                                if ((i10 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1152791449, i10, -1, "com.foodrankchallenge.ui.screens.history.UserHistoryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UserHistoryScreen.kt:87)");
                                }
                                String str3 = str2;
                                Intrinsics.checkNotNull(str3);
                                TextKt.m2717Text4IGK_g(str3, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), null, false, null, null, null, null, null, null, null, composer, 384, 0, 4088);
                        userHistoryViewModel = userHistoryViewModel;
                        list = list2;
                        z3 = z4;
                        simpleDateFormat = simpleDateFormat3;
                    }
                    composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                }
            }
            composer.endReplaceGroup();
            if (UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).isLoading()) {
                composer.startReplaceGroup(422133188);
                ComposerKt.sourceInformation(composer, "95@4134L132");
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i10 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor3);
                } else {
                    composer.useNode();
                }
                Composer composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = (i10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i12 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 53762287, "C96@4221L27:UserHistoryScreen.kt#dzr9wr");
                ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(422341167);
                ComposerKt.sourceInformation(composer, "109@4828L877,106@4669L1036");
                List<Meal> meals = UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).getMeals();
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : meals) {
                    if (UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).getSelectedFilter() == null || ((Meal) obj4).getType() == UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).getSelectedFilter()) {
                        arrayList.add(obj4);
                    }
                }
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj5 : arrayList2) {
                    if (UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).getSelectedDateFilter() == null ? true : Intrinsics.areEqual(simpleDateFormat2.format(((Meal) obj5).getCreatedAt()), UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).getSelectedDateFilter())) {
                        arrayList3.add(obj5);
                    }
                    arrayList2 = arrayList2;
                }
                final ArrayList arrayList4 = arrayList3;
                PaddingValues paddingValuesM677PaddingValues0680j_4 = PaddingKt.m677PaddingValues0680j_4(Dp.m6666constructorimpl(16));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
                composer.startReplaceGroup(-1648927289);
                ComposerKt.sourceInformation(composer, "CC(remember):UserHistoryScreen.kt#9igjgp");
                boolean zChangedInstance3 = composer.changedInstance(arrayList4) | composer.changed(state);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            return UserHistoryScreenKt.AnonymousClass3.invoke$lambda$15$lambda$14$lambda$13(arrayList4, state, (LazyListScope) obj6);
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue3;
                }
                composer.endReplaceGroup();
                LazyDslKt.LazyColumn(null, null, paddingValuesM677PaddingValues0680j_4, false, horizontalOrVerticalM564spacedBy0680j_5, null, null, false, (Function1) obj, composer, 24960, 235);
                composer.endReplaceGroup();
            }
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
    }

    public static final void UserHistoryScreen(final String userId, final Function0<Unit> onNavigateBack, UserHistoryViewModel userHistoryViewModel, Composer composer, final int i, final int i2) {
        UserHistoryViewModel userHistoryViewModel2;
        Object userHistoryScreenKt$UserHistoryScreen$1$1;
        UserHistoryViewModel userHistoryViewModel3;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1725012923);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(UserHistoryScreen)P(1)29@1138L29,31@1196L37,31@1173L60,37@1398L385,47@1790L3945,36@1371L4364:UserHistoryScreen.kt#dzr9wr");
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 |= 6;
        } else if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(userId) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onNavigateBack) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                userHistoryViewModel2 = userHistoryViewModel;
                int i4 = composerStartRestartGroup.changedInstance(userHistoryViewModel2) ? 256 : 128;
                i3 |= i4;
            } else {
                userHistoryViewModel2 = userHistoryViewModel;
            }
            i3 |= i4;
        } else {
            userHistoryViewModel2 = userHistoryViewModel;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            userHistoryViewModel3 = userHistoryViewModel2;
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "27@1081L15");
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
                ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) UserHistoryViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i5 << 3) & 896) | 36936, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                userHistoryViewModel2 = (UserHistoryViewModel) viewModel;
                i3 &= -897;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1725012923, i3, -1, "com.foodrankchallenge.ui.screens.history.UserHistoryScreen (UserHistoryScreen.kt:28)");
            }
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(userHistoryViewModel2.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            composerStartRestartGroup.startReplaceGroup(-842241279);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UserHistoryScreen.kt#9igjgp");
            boolean zChangedInstance = ((i3 & 14) == 4) | composerStartRestartGroup.changedInstance(userHistoryViewModel2);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                userHistoryScreenKt$UserHistoryScreen$1$1 = new UserHistoryScreenKt$UserHistoryScreen$1$1(userHistoryViewModel2, userId, null);
                composerStartRestartGroup.updateRememberedValue(userHistoryScreenKt$UserHistoryScreen$1$1);
            } else {
                userHistoryScreenKt$UserHistoryScreen$1$1 = objRememberedValue;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(userId, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) userHistoryScreenKt$UserHistoryScreen$1$1, composerStartRestartGroup, i3 & 14);
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(479139337, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt.UserHistoryScreen.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i6) {
                    ComposerKt.sourceInformation(composer2, "C39@1447L80,40@1562L197,38@1412L361:UserHistoryScreen.kt#dzr9wr");
                    if ((i6 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(479139337, i6, -1, "com.foodrankchallenge.ui.screens.history.UserHistoryScreen.<anonymous> (UserHistoryScreen.kt:38)");
                    }
                    final State<UserHistoryUiState> state = stateCollectAsStateWithLifecycle;
                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-285571387, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt.UserHistoryScreen.2.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i7) {
                            ComposerKt.sourceInformation(composer3, "C39@1449L76:UserHistoryScreen.kt#dzr9wr");
                            if ((i7 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-285571387, i7, -1, "com.foodrankchallenge.ui.screens.history.UserHistoryScreen.<anonymous>.<anonymous> (UserHistoryScreen.kt:39)");
                            }
                            String userName = UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).getUserName();
                            if (userName.length() == 0) {
                                userName = "Historial";
                            }
                            TextKt.m2717Text4IGK_g(userName, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131038);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54);
                    final Function0<Unit> function0 = onNavigateBack;
                    AppBarKt.m1797TopAppBarGHTll3U(composableLambdaRememberComposableLambda, null, ComposableLambdaKt.rememberComposableLambda(-359155965, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt.UserHistoryScreen.2.2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i7) {
                            ComposerKt.sourceInformation(composer3, "C41@1584L157:UserHistoryScreen.kt#dzr9wr");
                            if ((i7 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-359155965, i7, -1, "com.foodrankchallenge.ui.screens.history.UserHistoryScreen.<anonymous>.<anonymous> (UserHistoryScreen.kt:41)");
                            }
                            IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$UserHistoryScreenKt.INSTANCE.m7302getLambda1$app_debug(), composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), null, 0.0f, null, null, null, composer2, 390, ExponentialBackoffSender.RND_MAX);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(-1416859500, true, new AnonymousClass3(userHistoryViewModel2, stateCollectAsStateWithLifecycle, new SimpleDateFormat("d MMM", new Locale("es")), new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())), composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            userHistoryViewModel3 = userHistoryViewModel2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final UserHistoryViewModel userHistoryViewModel4 = userHistoryViewModel3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserHistoryScreenKt.UserHistoryScreen$lambda$2(userId, onNavigateBack, userHistoryViewModel4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserHistoryUiState UserHistoryScreen$lambda$0(State<UserHistoryUiState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserHistoryScreen$lambda$2(String str, Function0 function0, UserHistoryViewModel userHistoryViewModel, int i, int i2, Composer composer, int i3) {
        UserHistoryScreen(str, function0, userHistoryViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
