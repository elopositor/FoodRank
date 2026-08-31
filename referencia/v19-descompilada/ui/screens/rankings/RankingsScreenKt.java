package com.foodrankchallenge.ui.screens.rankings;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TabRowKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.ContentScale;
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
import androidx.compose.ui.unit.TextUnitKt;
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
import coil.compose.SingletonAsyncImageKt;
import com.foodrankchallenge.domain.model.RankingEntry;
import com.foodrankchallenge.ui.theme.ColorKt;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RankingsScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a+\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a#\u0010\b\u001a\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\r\u001a1\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0019H\u0003¢\u0006\u0002\u0010\u001a¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002"}, d2 = {"RankingsScreen", "", "onUserClick", "Lkotlin/Function1;", "", "viewModel", "Lcom/foodrankchallenge/ui/screens/rankings/RankingsViewModel;", "(Lkotlin/jvm/functions/Function1;Lcom/foodrankchallenge/ui/screens/rankings/RankingsViewModel;Landroidx/compose/runtime/Composer;II)V", "PodiumRow", "entries", "", "Lcom/foodrankchallenge/domain/model/RankingEntry;", "currentUserId", "(Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "PodiumItem", "entry", "isCurrentUser", "", "medalColor", "Landroidx/compose/ui/graphics/Color;", "isFirst", "PodiumItem-cf5BqRc", "(Lcom/foodrankchallenge/domain/model/RankingEntry;ZJZLandroidx/compose/runtime/Composer;II)V", "RankingRow", "onClick", "Lkotlin/Function0;", "(Lcom/foodrankchallenge/domain/model/RankingEntry;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_debug", "uiState", "Lcom/foodrankchallenge/ui/screens/rankings/RankingsUiState;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RankingsScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$RankingsScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RankingsScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C07931 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onUserClick;
        final /* synthetic */ State<RankingsUiState> $uiState$delegate;
        final /* synthetic */ RankingsViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        C07931(State<RankingsUiState> state, Function1<? super String, Unit> function1, RankingsViewModel rankingsViewModel) {
            this.$uiState$delegate = state;
            this.$onUserClick = function1;
            this.$viewModel = rankingsViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(final State state, final Function1 function1, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            if (RankingsScreenKt.RankingsScreen$lambda$0(state).getEntries().size() >= 3) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(404311175, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$RankingsScreen$1$1$4$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        ComposerKt.sourceInformation(composer, "C99@4479L177:RankingsScreen.kt#imqyzg");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(404311175, i, -1, "com.foodrankchallenge.ui.screens.rankings.RankingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RankingsScreen.kt:99)");
                        }
                        RankingsScreenKt.PodiumRow(CollectionsKt.take(RankingsScreenKt.RankingsScreen$lambda$0(state).getEntries(), 3), RankingsScreenKt.RankingsScreen$lambda$0(state).getCurrentUserId(), composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 3, null);
            } else if (!RankingsScreenKt.RankingsScreen$lambda$0(state).getEntries().isEmpty()) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1772419792, true, new RankingsScreenKt$RankingsScreen$1$1$4$1$2(state, function1)), 3, null);
            }
            final List listDrop = RankingsScreenKt.RankingsScreen$lambda$0(state).getEntries().size() > 3 ? CollectionsKt.drop(RankingsScreenKt.RankingsScreen$lambda$0(state).getEntries(), 3) : CollectionsKt.emptyList();
            LazyColumn.items(listDrop.size(), null, new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$RankingsScreen$1$invoke$lambda$5$lambda$4$lambda$3$$inlined$itemsIndexed$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(int i) {
                    listDrop.get(i);
                    return null;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }
            }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$RankingsScreen$1$invoke$lambda$5$lambda$4$lambda$3$$inlined$itemsIndexed$default$3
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
                    ComposerKt.sourceInformation(composer, "C188@8866L26:LazyDsl.kt#428nma");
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
                        ComposerKt.traceEventStart(-1091073711, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                    }
                    int i4 = (i3 & 14) | (i3 & 112);
                    final RankingEntry rankingEntry = (RankingEntry) listDrop.get(i);
                    composer.startReplaceGroup(1757602598);
                    ComposerKt.sourceInformation(composer, "C*124@5771L29,121@5595L231:RankingsScreen.kt#imqyzg");
                    boolean zAreEqual = Intrinsics.areEqual(rankingEntry.getUserId(), RankingsScreenKt.RankingsScreen$lambda$0(state).getCurrentUserId());
                    composer.startReplaceGroup(-913129037);
                    ComposerKt.sourceInformation(composer, "CC(remember):RankingsScreen.kt#9igjgp");
                    boolean zChanged = composer.changed(function1) | ((((i4 & 896) ^ 384) > 256 && composer.changed(rankingEntry)) || (i4 & 384) == 256);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        final Function1 function2 = function1;
                        obj = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$RankingsScreen$1$1$4$1$3$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function2.invoke(rankingEntry.getUserId());
                            }
                        };
                        composer.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue;
                    }
                    composer.endReplaceGroup();
                    RankingsScreenKt.RankingRow(rankingEntry, zAreEqual, (Function0) obj, composer, (i4 >> 6) & 14);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            if (RankingsScreenKt.RankingsScreen$lambda$0(state).getEntries().isEmpty()) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-800777730, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$RankingsScreen$1$1$4$1$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Function0<ComposeUiNode> function0;
                        Function0<ComposeUiNode> function2;
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        ComposerKt.sourceInformation(composer, "C130@5962L796:RankingsScreen.kt#imqyzg");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-800777730, i, -1, "com.foodrankchallenge.ui.screens.rankings.RankingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RankingsScreen.kt:130)");
                        }
                        Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(32));
                        Alignment center = Alignment.INSTANCE.getCenter();
                        State<RankingsUiState> state2 = state;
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
                        ComposerKt.sourceInformationMarkerStart(composer, 1614405795, "C131@6077L651:RankingsScreen.kt#imqyzg");
                        Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int i5 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer.startReusableNode();
                        if (composer.getInserting()) {
                            function2 = constructor2;
                            composer.createNode(function2);
                        } else {
                            function2 = constructor2;
                            composer.useNode();
                        }
                        Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer);
                        Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i6 = (i5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i7 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer, -947487225, "C132@6174L28,133@6239L29,138@6628L11,134@6305L389:RankingsScreen.kt#imqyzg");
                        TextKt.m2717Text4IGK_g("😴", (Modifier) null, 0L, TextUnitKt.getSp(48), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3078, 0, 131062);
                        SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer, 6);
                        TextKt.m2717Text4IGK_g(RankingsScreenKt.RankingsScreen$lambda$0(state2).getSelectedPeriod() == RankingPeriod.DAILY ? "Sin comidas evaluadas ese dia" : "Sin datos aun. ¡Sube tu primera comida!", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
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
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 3, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            Object obj;
            Function0<ComposeUiNode> function1;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation(composer, "C41@1579L5269:RankingsScreen.kt#imqyzg");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= composer.changed(padding) ? 4 : 2;
            }
            if ((i2 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(795362823, i2, -1, "com.foodrankchallenge.ui.screens.rankings.RankingsScreen.<anonymous> (RankingsScreen.kt:41)");
            }
            Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
            final State<RankingsUiState> state = this.$uiState$delegate;
            final Function1<String, Unit> function2 = this.$onUserClick;
            RankingsViewModel rankingsViewModel = this.$viewModel;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -1335141941, "C43@1745L331,43@1687L389:RankingsScreen.kt#imqyzg");
            TabRowKt.m2622TabRowpAZo6Ak(RankingsScreenKt.RankingsScreen$lambda$0(state).getSelectedPeriod().ordinal(), null, 0L, 0L, null, null, ComposableLambdaKt.rememberComposableLambda(-1809543531, true, new RankingsScreenKt$RankingsScreen$1$1$1(rankingsViewModel, state), composer, 54), composer, 1572864, 62);
            composer.startReplaceGroup(-1151436440);
            ComposerKt.sourceInformation(composer, "56@2266L11,58@2354L1553,55@2215L1692");
            if (RankingsScreenKt.RankingsScreen$lambda$0(state).getSelectedPeriod() == RankingPeriod.DAILY) {
                SurfaceKt.m2567SurfaceT9BRK9s(null, null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurfaceVariant(), 0L, Dp.m6666constructorimpl(2), 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-711761485, true, new RankingsScreenKt$RankingsScreen$1$1$2(rankingsViewModel, state), composer, 54), composer, 12607488, 107);
            }
            composer.endReplaceGroup();
            if (RankingsScreenKt.RankingsScreen$lambda$0(state).isLoading()) {
                composer.startReplaceGroup(-1333043707);
                ComposerKt.sourceInformation(composer, "88@3976L132");
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i6 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
                Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = (i6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i8 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 1677115312, "C89@4063L27:RankingsScreen.kt#imqyzg");
                ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1332796141);
                ComposerKt.sourceInformation(composer, "95@4305L2519,92@4146L2678");
                PaddingValues paddingValuesM677PaddingValues0680j_4 = PaddingKt.m677PaddingValues0680j_4(Dp.m6666constructorimpl(16));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
                composer.startReplaceGroup(-1151366608);
                ComposerKt.sourceInformation(composer, "CC(remember):RankingsScreen.kt#9igjgp");
                boolean zChanged = composer.changed(state) | composer.changed(function2);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$RankingsScreen$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return RankingsScreenKt.C07931.invoke$lambda$5$lambda$4$lambda$3(state, function2, (LazyListScope) obj2);
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composer.endReplaceGroup();
                LazyDslKt.LazyColumn(null, null, paddingValuesM677PaddingValues0680j_4, false, horizontalOrVerticalM564spacedBy0680j_4, null, null, false, (Function1) obj, composer, 24960, 235);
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

    /* JADX WARN: Code duplicated, block: B:76:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x0240  */
    /* JADX WARN: Code duplicated, block: B:81:0x025d  */
    /* JADX WARN: Code duplicated, block: B:84:0x027c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0287  */
    /* JADX WARN: Code duplicated, block: B:88:0x02db  */
    /* JADX WARN: Code duplicated, block: B:89:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:92:0x0364  */
    /* JADX WARN: Code duplicated, block: B:93:0x0367  */
    /* JADX WARN: Code duplicated, block: B:96:0x03e0  */
    /* JADX INFO: renamed from: PodiumItem-cf5BqRc, reason: not valid java name */
    private static final void m7391PodiumItemcf5BqRc(final RankingEntry rankingEntry, final boolean z, final long j, boolean z2, Composer composer, final int i, final int i2) {
        boolean z3;
        Function0<ComposeUiNode> function0;
        MeasurePolicy measurePolicy;
        CompositionLocalMap compositionLocalMap;
        int i3;
        long j2;
        float fM6666constructorimpl;
        FontWeight.Companion companion;
        FontWeight normal;
        String str;
        boolean z4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1482299959);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PodiumItem)P(!2,3:c#ui.graphics.Color)175@7826L1787:RankingsScreen.kt#imqyzg");
        int i4 = i;
        if ((i2 & 1) != 0) {
            i4 |= 6;
        } else if ((i & 6) == 0) {
            i4 |= composerStartRestartGroup.changed(rankingEntry) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i4 |= 3072;
            z3 = z2;
        } else if ((i & 3072) == 0) {
            z3 = z2;
            i4 |= composerStartRestartGroup.changed(z3) ? 2048 : 1024;
        } else {
            z3 = z2;
        }
        int i6 = i4;
        if ((i6 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            z4 = z3;
        } else {
            boolean z5 = i5 != 0 ? false : z3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1482299959, i6, -1, "com.foodrankchallenge.ui.screens.rankings.PodiumItem (RankingsScreen.kt:173)");
            }
            float fM6666constructorimpl2 = z5 ? Dp.m6666constructorimpl(72) : Dp.m6666constructorimpl(56);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function0 = constructor;
                composerStartRestartGroup.createNode(function0);
            } else {
                function0 = constructor;
                composerStartRestartGroup.useNode();
            }
            Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composerStartRestartGroup);
            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl.getInserting()) {
                measurePolicy = measurePolicyColumnMeasurePolicy;
                compositionLocalMap = currentCompositionLocalMap;
            } else {
                measurePolicy = measurePolicyColumnMeasurePolicy;
                compositionLocalMap = currentCompositionLocalMap;
                if (!Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i9 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 938282739, "C176@7895L135,178@8039L29,185@8380L627,179@8077L930,200@9016L29,201@9097L10,201@9054L149,204@9294L10,205@9382L11,203@9212L190,207@9521L10,208@9578L11,206@9411L196:RankingsScreen.kt#imqyzg");
                String strValueOf = String.valueOf(rankingEntry.getPosition());
                if (z5) {
                    i3 = 28;
                } else {
                    i3 = 22;
                }
                TextKt.m2717Text4IGK_g(strValueOf, (Modifier) null, j, TextUnitKt.getSp(i3), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i6 & 896) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(4)), composerStartRestartGroup, 6);
                Modifier modifierM729size3ABfNKs = SizeKt.m729size3ABfNKs(Modifier.INSTANCE, fM6666constructorimpl2);
                RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(-1078102512);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "182@8216L11");
                    long primaryContainer = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimaryContainer();
                    composerStartRestartGroup.endReplaceGroup();
                    j2 = primaryContainer;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1078100338);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "183@8284L11");
                    long surfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurfaceVariant();
                    composerStartRestartGroup.endReplaceGroup();
                    j2 = surfaceVariant;
                }
                if (z5) {
                    fM6666constructorimpl = Dp.m6666constructorimpl(8);
                } else {
                    fM6666constructorimpl = Dp.m6666constructorimpl(4);
                }
                SurfaceKt.m2567SurfaceT9BRK9s(modifierM729size3ABfNKs, circleShape, j2, 0L, 0.0f, fM6666constructorimpl, null, ComposableLambdaKt.rememberComposableLambda(377187482, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$PodiumItem$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:33:0x01aa  */
                    public final void invoke(Composer composer2, int i10) {
                        String upperCase;
                        ComposerKt.sourceInformation(composer2, "C:RankingsScreen.kt#imqyzg");
                        if ((i10 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(377187482, i10, -1, "com.foodrankchallenge.ui.screens.rankings.PodiumItem.<anonymous>.<anonymous> (RankingsScreen.kt:186)");
                        }
                        if (rankingEntry.getUserPhotoUrl() != null) {
                            composer2.startReplaceGroup(-2121685283);
                            ComposerKt.sourceInformation(composer2, "187@8444L230");
                            SingletonAsyncImageKt.m7034AsyncImagegl8XCv8(rankingEntry.getUserPhotoUrl(), null, ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composer2, 1572912, 0, 4024);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(-2121418156);
                            ComposerKt.sourceInformation(composer2, "193@8712L271");
                            Alignment center = Alignment.INSTANCE.getCenter();
                            RankingEntry rankingEntry2 = rankingEntry;
                            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion3);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int i11 = ((((48 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor2);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer2);
                            Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            int i12 = (i11 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            int i13 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, -312911129, "C195@8876L10,196@8945L11,194@8775L190:RankingsScreen.kt#imqyzg");
                            Character chFirstOrNull = StringsKt.firstOrNull(rankingEntry2.getUserName());
                            if (chFirstOrNull != null) {
                                String strValueOf2 = String.valueOf(chFirstOrNull.charValue());
                                Intrinsics.checkNotNull(strValueOf2, "null cannot be cast to non-null type java.lang.String");
                                upperCase = strValueOf2.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                if (upperCase == null) {
                                    upperCase = "?";
                                }
                            } else {
                                upperCase = "?";
                            }
                            TextKt.m2717Text4IGK_g(upperCase, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleLarge(), composer2, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 88);
                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(4)), composerStartRestartGroup, 6);
                String userName = rankingEntry.getUserName();
                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelLarge();
                companion = FontWeight.INSTANCE;
                if (z) {
                    normal = companion.getBold();
                } else {
                    normal = companion.getNormal();
                }
                TextKt.m2717Text4IGK_g(userName, (Modifier) null, 0L, 0L, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelLarge, composerStartRestartGroup, 0, 0, 65502);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(rankingEntry.getAverageScore())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                TextKt.m2717Text4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleMedium(), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                int totalMeals = rankingEntry.getTotalMeals();
                if (rankingEntry.getTotalMeals() != 1) {
                    str = "s";
                } else {
                    str = "";
                }
                TextKt.m2717Text4IGK_g(totalMeals + " comida" + str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelSmall(), composerStartRestartGroup, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z5;
            }
            composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i10 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i11 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 938282739, "C176@7895L135,178@8039L29,185@8380L627,179@8077L930,200@9016L29,201@9097L10,201@9054L149,204@9294L10,205@9382L11,203@9212L190,207@9521L10,208@9578L11,206@9411L196:RankingsScreen.kt#imqyzg");
            String strValueOf2 = String.valueOf(rankingEntry.getPosition());
            if (z5) {
                i3 = 28;
            } else {
                i3 = 22;
            }
            TextKt.m2717Text4IGK_g(strValueOf2, (Modifier) null, j, TextUnitKt.getSp(i3), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i6 & 896) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
            SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(4)), composerStartRestartGroup, 6);
            Modifier modifierM729size3ABfNKs2 = SizeKt.m729size3ABfNKs(Modifier.INSTANCE, fM6666constructorimpl2);
            RoundedCornerShape circleShape2 = RoundedCornerShapeKt.getCircleShape();
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-1078102512);
                ComposerKt.sourceInformation(composerStartRestartGroup, "182@8216L11");
                long primaryContainer2 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimaryContainer();
                composerStartRestartGroup.endReplaceGroup();
                j2 = primaryContainer2;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1078100338);
                ComposerKt.sourceInformation(composerStartRestartGroup, "183@8284L11");
                long surfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurfaceVariant();
                composerStartRestartGroup.endReplaceGroup();
                j2 = surfaceVariant2;
            }
            if (z5) {
                fM6666constructorimpl = Dp.m6666constructorimpl(8);
            } else {
                fM6666constructorimpl = Dp.m6666constructorimpl(4);
            }
            SurfaceKt.m2567SurfaceT9BRK9s(modifierM729size3ABfNKs2, circleShape2, j2, 0L, 0.0f, fM6666constructorimpl, null, ComposableLambdaKt.rememberComposableLambda(377187482, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$PodiumItem$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:33:0x01aa  */
                public final void invoke(Composer composer2, int i12) {
                    String upperCase;
                    ComposerKt.sourceInformation(composer2, "C:RankingsScreen.kt#imqyzg");
                    if ((i12 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(377187482, i12, -1, "com.foodrankchallenge.ui.screens.rankings.PodiumItem.<anonymous>.<anonymous> (RankingsScreen.kt:186)");
                    }
                    if (rankingEntry.getUserPhotoUrl() != null) {
                        composer2.startReplaceGroup(-2121685283);
                        ComposerKt.sourceInformation(composer2, "187@8444L230");
                        SingletonAsyncImageKt.m7034AsyncImagegl8XCv8(rankingEntry.getUserPhotoUrl(), null, ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composer2, 1572912, 0, 4024);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-2121418156);
                        ComposerKt.sourceInformation(composer2, "193@8712L271");
                        Alignment center = Alignment.INSTANCE.getCenter();
                        RankingEntry rankingEntry2 = rankingEntry;
                        ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion3);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int i13 = ((((48 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer2);
                        Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i14 = (i13 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i15 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -312911129, "C195@8876L10,196@8945L11,194@8775L190:RankingsScreen.kt#imqyzg");
                        Character chFirstOrNull = StringsKt.firstOrNull(rankingEntry2.getUserName());
                        if (chFirstOrNull != null) {
                            String strValueOf3 = String.valueOf(chFirstOrNull.charValue());
                            Intrinsics.checkNotNull(strValueOf3, "null cannot be cast to non-null type java.lang.String");
                            upperCase = strValueOf3.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            if (upperCase == null) {
                                upperCase = "?";
                            }
                        } else {
                            upperCase = "?";
                        }
                        TextKt.m2717Text4IGK_g(upperCase, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleLarge(), composer2, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 88);
            SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(4)), composerStartRestartGroup, 6);
            String userName2 = rankingEntry.getUserName();
            TextStyle labelLarge2 = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelLarge();
            companion = FontWeight.INSTANCE;
            if (z) {
                normal = companion.getBold();
            } else {
                normal = companion.getNormal();
            }
            TextKt.m2717Text4IGK_g(userName2, (Modifier) null, 0L, 0L, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelLarge2, composerStartRestartGroup, 0, 0, 65502);
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str3 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(rankingEntry.getAverageScore())}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            TextKt.m2717Text4IGK_g(str3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleMedium(), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
            int totalMeals2 = rankingEntry.getTotalMeals();
            if (rankingEntry.getTotalMeals() != 1) {
                str = "s";
            } else {
                str = "";
            }
            TextKt.m2717Text4IGK_g(totalMeals2 + " comida" + str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelSmall(), composerStartRestartGroup, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z6 = z4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RankingsScreenKt.PodiumItem_cf5BqRc$lambda$5(rankingEntry, z, j, z6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PodiumItem_cf5BqRc$lambda$5(RankingEntry rankingEntry, boolean z, long j, boolean z2, int i, int i2, Composer composer, int i3) {
        m7391PodiumItemcf5BqRc(rankingEntry, z, j, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PodiumRow(final List<RankingEntry> list, final String str, Composer composer, final int i) {
        Function0<ComposeUiNode> function0;
        Composer composerStartRestartGroup = composer.startRestartGroup(-699953510);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PodiumRow)P(1)152@6950L649:RankingsScreen.kt#imqyzg");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-699953510, i2, -1, "com.foodrankchallenge.ui.screens.rankings.PodiumRow (RankingsScreen.kt:151)");
            }
            Modifier modifierM686paddingVpY3zN4$default = PaddingKt.m686paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6666constructorimpl(16), 1, null);
            Arrangement.HorizontalOrVertical spaceEvenly = Arrangement.INSTANCE.getSpaceEvenly();
            Alignment.Vertical bottom = Alignment.INSTANCE.getBottom();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceEvenly, bottom, composerStartRestartGroup, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function0 = constructor;
                composerStartRestartGroup.createNode(function0);
            } else {
                function0 = constructor;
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
            int i4 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i5 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1591706602, "C160@7307L122:RankingsScreen.kt#imqyzg");
            composerStartRestartGroup.startReplaceGroup(-744082330);
            ComposerKt.sourceInformation(composerStartRestartGroup, "158@7180L108");
            if (list.size() >= 2) {
                m7391PodiumItemcf5BqRc(list.get(1), Intrinsics.areEqual(list.get(1).getUserId(), str), ColorKt.getSilverColor(), false, composerStartRestartGroup, 384, 8);
            }
            composerStartRestartGroup.endReplaceGroup();
            m7391PodiumItemcf5BqRc(list.get(0), Intrinsics.areEqual(list.get(0).getUserId(), str), ColorKt.getGoldColor(), true, composerStartRestartGroup, 3456, 0);
            composerStartRestartGroup.startReplaceGroup(-744072890);
            ComposerKt.sourceInformation(composerStartRestartGroup, "162@7475L108");
            if (list.size() >= 3) {
                m7391PodiumItemcf5BqRc(list.get(2), Intrinsics.areEqual(list.get(2).getUserId(), str), ColorKt.getBronzeColor(), false, composerStartRestartGroup, 384, 8);
            }
            composerStartRestartGroup.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RankingsScreenKt.PodiumRow$lambda$3(list, str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PodiumRow$lambda$3(List list, String str, int i, Composer composer, int i2) {
        PodiumRow(list, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RankingRow(final RankingEntry rankingEntry, final boolean z, final Function0<Unit> function0, Composer composer, final int i) {
        long j;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-606121459);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RankingRow)220@9801L179,224@9987L1864,218@9738L2113:RankingsScreen.kt#imqyzg");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changed(rankingEntry) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-606121459, i3, -1, "com.foodrankchallenge.ui.screens.rankings.RankingRow (RankingsScreen.kt:217)");
            }
            CardDefaults cardDefaults = CardDefaults.INSTANCE;
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-2063638554);
                ComposerKt.sourceInformation(composerStartRestartGroup, "221@9875L11");
                long primaryContainer = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimaryContainer();
                composerStartRestartGroup.endReplaceGroup();
                j = primaryContainer;
            } else {
                composerStartRestartGroup.startReplaceGroup(-2063636131);
                ComposerKt.sourceInformation(composerStartRestartGroup, "222@9951L11");
                long surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurface();
                composerStartRestartGroup.endReplaceGroup();
                j = surface;
            }
            composer2 = composerStartRestartGroup;
            CardKt.Card(function0, null, false, null, cardDefaults.m1853cardColorsro_MJ88(j, 0L, 0L, 0L, composerStartRestartGroup, CardDefaults.$stable << 12, 14), null, null, null, ComposableLambdaKt.rememberComposableLambda(-1112380094, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt.RankingRow.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope Card, Composer composer3, int i4) {
                    Function0<ComposeUiNode> function1;
                    Function0<ComposeUiNode> function2;
                    Intrinsics.checkNotNullParameter(Card, "$this$Card");
                    ComposerKt.sourceInformation(composer3, "C225@9997L1848:RankingsScreen.kt#imqyzg");
                    if ((i4 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1112380094, i4, -1, "com.foodrankchallenge.ui.screens.rankings.RankingRow.<anonymous> (RankingsScreen.kt:225)");
                    }
                    Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(16));
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    final RankingEntry rankingEntry2 = rankingEntry;
                    boolean z2 = z;
                    ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM684padding3ABfNKs);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i5 = ((((390 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function1 = constructor;
                        composer3.createNode(function1);
                    } else {
                        function1 = constructor;
                        composer3.useNode();
                    }
                    Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composer3);
                    Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = (i5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i7 = ((390 >> 6) & 112) | 6;
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -806662440, "C231@10230L10,229@10148L214,236@10475L11,236@10503L564,235@10375L692,248@11080L29,249@11122L457,258@11695L10,260@11802L11,256@11592L243:RankingsScreen.kt#imqyzg");
                    TextKt.m2717Text4IGK_g("#" + rankingEntry2.getPosition(), SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(40)), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getTitleMedium(), composer3, 196656, 0, 65500);
                    SurfaceKt.m2567SurfaceT9BRK9s(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(40)), RoundedCornerShapeKt.getCircleShape(), MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getSurfaceVariant(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1818669441, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$RankingRow$1$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                            invoke(composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:33:0x01aa  */
                        public final void invoke(Composer composer4, int i8) {
                            String upperCase;
                            ComposerKt.sourceInformation(composer4, "C:RankingsScreen.kt#imqyzg");
                            if ((i8 & 3) == 2 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1818669441, i8, -1, "com.foodrankchallenge.ui.screens.rankings.RankingRow.<anonymous>.<anonymous>.<anonymous> (RankingsScreen.kt:237)");
                            }
                            if (rankingEntry2.getUserPhotoUrl() != null) {
                                composer4.startReplaceGroup(405900511);
                                ComposerKt.sourceInformation(composer4, "238@10575L200");
                                SingletonAsyncImageKt.m7034AsyncImagegl8XCv8(rankingEntry2.getUserPhotoUrl(), null, ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composer4, 1572912, 0, 4024);
                                composer4.endReplaceGroup();
                            } else {
                                composer4.startReplaceGroup(406144977);
                                ComposerKt.sourceInformation(composer4, "242@10821L214");
                                Alignment center = Alignment.INSTANCE.getCenter();
                                RankingEntry rankingEntry3 = rankingEntry2;
                                ComposerKt.sourceInformationMarkerStart(composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                Modifier.Companion companion = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer4, companion);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int i9 = ((((48 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer4.startReusableNode();
                                if (composer4.getInserting()) {
                                    composer4.createNode(constructor2);
                                } else {
                                    composer4.useNode();
                                }
                                Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer4);
                                Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                int i10 = (i9 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                int i11 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer4, -2016963724, "C244@10993L11,243@10888L125:RankingsScreen.kt#imqyzg");
                                Character chFirstOrNull = StringsKt.firstOrNull(rankingEntry3.getUserName());
                                if (chFirstOrNull != null) {
                                    String strValueOf = String.valueOf(chFirstOrNull.charValue());
                                    Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                                    upperCase = strValueOf.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                    if (upperCase == null) {
                                        upperCase = "?";
                                    }
                                } else {
                                    upperCase = "?";
                                }
                                TextKt.m2717Text4IGK_g(upperCase, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131066);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                composer4.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 12582918, 120);
                    SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(12)), composer3, 6);
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i8 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function2 = constructor2;
                        composer3.createNode(function2);
                    } else {
                        function2 = constructor2;
                        composer3.useNode();
                    }
                    Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer3);
                    Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = (i8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i10 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 406526030, "C250@11222L10,250@11179L158,253@11472L10,254@11536L11,252@11354L211:RankingsScreen.kt#imqyzg");
                    String userName = rankingEntry2.getUserName();
                    TextStyle titleMedium = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getTitleMedium();
                    FontWeight.Companion companion = FontWeight.INSTANCE;
                    TextKt.m2717Text4IGK_g(userName, (Modifier) null, 0L, 0L, (FontStyle) null, z2 ? companion.getBold() : companion.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, titleMedium, composer3, 0, 0, 65502);
                    TextKt.m2717Text4IGK_g(rankingEntry2.getTotalMeals() + " comida" + (rankingEntry2.getTotalMeals() != 1 ? "s" : ""), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), composer3, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(rankingEntry2.getAverageScore())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    TextKt.m2717Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getTitleLarge(), composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 6) & 14) | 100663296, 238);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RankingsScreenKt.RankingRow$lambda$6(rankingEntry, z, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RankingRow$lambda$6(RankingEntry rankingEntry, boolean z, Function0 function0, int i, Composer composer, int i2) {
        RankingRow(rankingEntry, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0102  */
    public static final void RankingsScreen(final Function1<? super String, Unit> onUserClick, RankingsViewModel rankingsViewModel, Composer composer, final int i, final int i2) {
        final RankingsViewModel rankingsViewModel2;
        RankingsViewModel rankingsViewModel3;
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(onUserClick, "onUserClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(249398902);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RankingsScreen)34@1393L29,40@1558L5296,36@1428L5426:RankingsScreen.kt#imqyzg");
        int i4 = i;
        if ((i2 & 1) != 0) {
            i4 |= 6;
        } else if ((i & 6) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onUserClick) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                rankingsViewModel2 = rankingsViewModel;
                int i5 = composerStartRestartGroup.changedInstance(rankingsViewModel2) ? 32 : 16;
                i4 |= i5;
            } else {
                rankingsViewModel2 = rankingsViewModel;
            }
            i4 |= i5;
        } else {
            rankingsViewModel2 = rankingsViewModel;
        }
        int i6 = i4;
        if ((i6 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "32@1336L15");
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    rankingsViewModel3 = rankingsViewModel2;
                    i3 = i6 & (-113);
                } else {
                    rankingsViewModel3 = rankingsViewModel2;
                    i3 = i6;
                }
            } else if ((i2 & 2) != 0) {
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
                ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) RankingsViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i7 << 3) & 896) | 36936, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                rankingsViewModel3 = (RankingsViewModel) viewModel;
                i3 = i6 & (-113);
            } else {
                rankingsViewModel3 = rankingsViewModel2;
                i3 = i6;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(249398902, i3, -1, "com.foodrankchallenge.ui.screens.rankings.RankingsScreen (RankingsScreen.kt:33)");
            }
            RankingsViewModel rankingsViewModel4 = rankingsViewModel3;
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableSingletons$RankingsScreenKt.INSTANCE.m7389getLambda2$app_debug(), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(795362823, true, new C07931(FlowExtKt.collectAsStateWithLifecycle(rankingsViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7), onUserClick, rankingsViewModel3), composerStartRestartGroup, 54), composer2, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            rankingsViewModel2 = rankingsViewModel4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.rankings.RankingsScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RankingsScreenKt.RankingsScreen$lambda$1(onUserClick, rankingsViewModel2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RankingsUiState RankingsScreen$lambda$0(State<RankingsUiState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RankingsScreen$lambda$1(Function1 function1, RankingsViewModel rankingsViewModel, int i, int i2, Composer composer, int i3) {
        RankingsScreen(function1, rankingsViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
