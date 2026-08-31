package com.foodrankchallenge.ui.screens.admin;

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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AdminPanelSettingsKt;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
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
import com.foodrankchallenge.domain.model.User;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.messaging.Constants;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AdminScreen.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u000b¨\u0006\f²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2 = {"AdminScreen", "", "onNavigateBack", "Lkotlin/Function0;", "viewModel", "Lcom/foodrankchallenge/ui/screens/admin/AdminViewModel;", "(Lkotlin/jvm/functions/Function0;Lcom/foodrankchallenge/ui/screens/admin/AdminViewModel;Landroidx/compose/runtime/Composer;II)V", "StatChip", Constants.ScionAnalytics.PARAM_LABEL, "", Values.VECTOR_MAP_VECTORS_KEY, "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app_debug", "state", "Lcom/foodrankchallenge/ui/screens/admin/AdminUiState;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AdminScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.admin.AdminScreenKt$AdminScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: AdminScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass6 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ State<AdminUiState> $state$delegate;
        final /* synthetic */ AdminViewModel $viewModel;

        AnonymousClass6(State<AdminUiState> state, AdminViewModel adminViewModel) {
            this.$state$delegate = state;
            this.$viewModel = adminViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(final State state, final AdminViewModel adminViewModel, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(305004186, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt$AdminScreen$6$2$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C112@4598L11,113@4670L6,115@4757L468,111@4547L678:AdminScreen.kt#x7les0");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(305004186, i, -1, "com.foodrankchallenge.ui.screens.admin.AdminScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminScreen.kt:111)");
                    }
                    long primaryContainer = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer();
                    CornerBasedShape large = MaterialTheme.INSTANCE.getShapes(composer, MaterialTheme.$stable).getLarge();
                    final State<AdminUiState> state2 = state;
                    SurfaceKt.m2567SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), large, primaryContainer, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1151923531, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt$AdminScreen$6$2$1$1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            ComposerKt.sourceInformation(composer2, "C116@4779L428:AdminScreen.kt#x7les0");
                            if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1151923531, i2, -1, "com.foodrankchallenge.ui.screens.admin.AdminScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminScreen.kt:116)");
                            }
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), 0.0f, 1, null);
                            Arrangement.HorizontalOrVertical spaceEvenly = Arrangement.INSTANCE.getSpaceEvenly();
                            State<AdminUiState> state3 = state2;
                            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceEvenly, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int i3 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
                            int i5 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, 1549379230, "C120@4979L49,121@5053L48,122@5126L59:AdminScreen.kt#x7les0");
                            AdminScreenKt.StatChip("Usuarios", String.valueOf(AdminScreenKt.AdminScreen$lambda$0(state3).getUsers().size()), composer2, 6);
                            AdminScreenKt.StatChip("Comidas", String.valueOf(AdminScreenKt.AdminScreen$lambda$0(state3).getTotalMeals()), composer2, 6);
                            AdminScreenKt.StatChip("Evaluaciones", String.valueOf(AdminScreenKt.AdminScreen$lambda$0(state3).getTotalEvaluations()), composer2, 6);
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
                    }, composer, 54), composer, 12582918, 120);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AdminScreenKt.INSTANCE.m7187getLambda6$app_debug(), 3, null);
            final List<User> users = AdminScreenKt.AdminScreen$lambda$0(state).getUsers();
            final AdminScreenKt$AdminScreen$6$invoke$lambda$3$lambda$2$$inlined$items$default$1 adminScreenKt$AdminScreen$6$invoke$lambda$3$lambda$2$$inlined$items$default$1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt$AdminScreen$6$invoke$lambda$3$lambda$2$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((User) obj);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(User user) {
                    return null;
                }
            };
            LazyColumn.items(users.size(), null, new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt$AdminScreen$6$invoke$lambda$3$lambda$2$$inlined$items$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(int i) {
                    return adminScreenKt$AdminScreen$6$invoke$lambda$3$lambda$2$$inlined$items$default$1.invoke(users.get(i));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }
            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt$AdminScreen$6$invoke$lambda$3$lambda$2$$inlined$items$default$4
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
                    long surface;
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
                    final User user = (User) users.get(i);
                    composer.startReplaceGroup(1602815312);
                    ComposerKt.sourceInformation(composer, "C*134@5557L199,138@5775L2520,132@5453L2842:AdminScreen.kt#x7les0");
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    CardDefaults cardDefaults = CardDefaults.INSTANCE;
                    if (user.isAdmin()) {
                        composer.startReplaceGroup(-641029334);
                        ComposerKt.sourceInformation(composer, "135@5642L11");
                        surface = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getTertiaryContainer();
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-641027008);
                        ComposerKt.sourceInformation(composer, "136@5715L11");
                        surface = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurface();
                        composer.endReplaceGroup();
                    }
                    CardColors cardColorsM1853cardColorsro_MJ88 = cardDefaults.m1853cardColorsro_MJ88(surface, 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14);
                    final AdminViewModel adminViewModel2 = adminViewModel;
                    final State state2 = state;
                    CardKt.Card(modifierFillMaxWidth$default, null, cardColorsM1853cardColorsro_MJ88, null, null, ComposableLambdaKt.rememberComposableLambda(1089970629, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt$AdminScreen$6$2$1$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope Card, Composer composer2, int i5) {
                            Function0<ComposeUiNode> function0;
                            long j;
                            Function0<ComposeUiNode> function1;
                            Object obj;
                            Intrinsics.checkNotNullParameter(Card, "$this$Card");
                            ComposerKt.sourceInformation(composer2, "C139@5797L2480:AdminScreen.kt#x7les0");
                            if ((i5 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1089970629, i5, -1, "com.foodrankchallenge.ui.screens.admin.AdminScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminScreen.kt:139)");
                            }
                            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(12)), 0.0f, 1, null);
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
                            final User user2 = user;
                            final AdminViewModel adminViewModel3 = adminViewModel2;
                            State<AdminUiState> state3 = state2;
                            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, centerVertically, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default2);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int i6 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
                            int i7 = (i6 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            int i8 = ((438 >> 6) & 112) | 6;
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 1550525734, "C144@6073L415,151@6513L1061:AdminScreen.kt#x7les0");
                            ImageVector adminPanelSettings = user2.isAdmin() ? AdminPanelSettingsKt.getAdminPanelSettings(Icons.Filled.INSTANCE) : PersonKt.getPerson(Icons.Filled.INSTANCE);
                            if (user2.isAdmin()) {
                                composer2.startReplaceGroup(2128232575);
                                ComposerKt.sourceInformation(composer2, "147@6305L11");
                                long tertiary = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getTertiary();
                                composer2.endReplaceGroup();
                                j = tertiary;
                            } else {
                                composer2.startReplaceGroup(2128234759);
                                ComposerKt.sourceInformation(composer2, "148@6373L11");
                                long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                                composer2.endReplaceGroup();
                                j = onSurfaceVariant;
                            }
                            IconKt.m2174Iconww6aTOc(adminPanelSettings, (String) null, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(24)), j, composer2, 432, 0);
                            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int i9 = ((((0 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                function1 = constructor2;
                                composer2.createNode(function1);
                            } else {
                                function1 = constructor2;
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
                            int i10 = (i9 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i11 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, 42237607, "C154@6685L10,152@6582L257,159@6984L10,160@7061L11,157@6868L251:AdminScreen.kt#x7les0");
                            TextKt.m2717Text4IGK_g(user2.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, user2.isAdmin() ? FontWeight.INSTANCE.getBold() : FontWeight.INSTANCE.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), composer2, 0, 0, 65502);
                            TextKt.m2717Text4IGK_g(StringsKt.take(user2.getId(), 12) + "…", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65530);
                            composer2.startReplaceGroup(694116710);
                            ComposerKt.sourceInformation(composer2, "165@7317L10,166@7398L11,163@7200L318");
                            if (user2.isAdmin()) {
                                TextKt.m2717Text4IGK_g("Administrador", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getTertiary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 196614, 0, 65498);
                            }
                            composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.startReplaceGroup(2128274247);
                            ComposerKt.sourceInformation(composer2, "");
                            if (!user2.isAdmin()) {
                                if (Intrinsics.areEqual(AdminScreenKt.AdminScreen$lambda$0(state3).isDeletingUserId(), user2.getId())) {
                                    composer2.startReplaceGroup(1552063581);
                                    ComposerKt.sourceInformation(composer2, "173@7721L78");
                                    ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20)), 0L, Dp.m6666constructorimpl(2), 0L, 0, composer2, 390, 26);
                                    composer2.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(1552218209);
                                    ComposerKt.sourceInformation(composer2, "175@7890L37,175@7869L330");
                                    composer2.startReplaceGroup(2128282940);
                                    ComposerKt.sourceInformation(composer2, "CC(remember):AdminScreen.kt#9igjgp");
                                    boolean zChangedInstance = composer2.changedInstance(adminViewModel3) | composer2.changedInstance(user2);
                                    Object objRememberedValue = composer2.rememberedValue();
                                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        obj = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt$AdminScreen$6$2$1$2$1$1$2$1
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() {
                                                invoke2();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() {
                                                adminViewModel3.requestDeleteUser(user2);
                                            }
                                        };
                                        composer2.updateRememberedValue(obj);
                                    } else {
                                        obj = objRememberedValue;
                                    }
                                    composer2.endReplaceGroup();
                                    IconButtonKt.IconButton((Function0) obj, null, false, null, null, ComposableSingletons$AdminScreenKt.INSTANCE.m7188getLambda7$app_debug(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                    composer2.endReplaceGroup();
                                }
                            }
                            composer2.endReplaceGroup();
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
                    }, composer, 54), composer, 196614, 26);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AdminScreenKt.INSTANCE.m7189getLambda8$app_debug(), 3, null);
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
            ComposerKt.sourceInformation(composer, "C108@4482L3890,105@4319L4053:AdminScreen.kt#x7les0");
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
                ComposerKt.traceEventStart(1109769990, i3, -1, "com.foodrankchallenge.ui.screens.admin.AdminScreen.<anonymous> (AdminScreen.kt:96)");
            }
            composer.startReplaceGroup(173942747);
            ComposerKt.sourceInformation(composer, "97@4025L246");
            if (!AdminScreenKt.AdminScreen$lambda$0(this.$state$delegate).isLoading()) {
                composer.endReplaceGroup();
                Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding), Dp.m6666constructorimpl(16));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
                composer.startReplaceGroup(173962062);
                ComposerKt.sourceInformation(composer, "CC(remember):AdminScreen.kt#9igjgp");
                boolean zChanged = composer.changed(this.$state$delegate) | composer.changedInstance(this.$viewModel);
                final State<AdminUiState> state = this.$state$delegate;
                final AdminViewModel adminViewModel = this.$viewModel;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt$AdminScreen$6$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return AdminScreenKt.AnonymousClass6.invoke$lambda$3$lambda$2(state, adminViewModel, (LazyListScope) obj2);
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierM684padding3ABfNKs, null, null, false, horizontalOrVerticalM564spacedBy0680j_4, null, null, false, (Function1) obj, composer, 24576, 238);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((432 << 3) & 112) << 6) & 896) | 6;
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
            int i6 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 1281829005, "C101@4242L27:AdminScreen.kt#x7les0");
            ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer, 0, 31);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0102  */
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
    public static final void AdminScreen(final Function0<Unit> onNavigateBack, AdminViewModel adminViewModel, Composer composer, final int i, final int i2) {
        final AdminViewModel adminViewModel2;
        final AdminViewModel adminViewModel3;
        int i3;
        Object snackbarHostState;
        AdminScreenKt$AdminScreen$1$1 adminScreenKt$AdminScreen$1$1;
        AdminScreenKt$AdminScreen$2$1 adminScreenKt$AdminScreen$2$1;
        Object adminScreenKt$AdminScreen$3$1$1;
        Composer composer2;
        Composer composer3;
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-459477515);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AdminScreen)51@2252L29,52@2301L32,54@2376L98,54@2339L135,57@2507L99,57@2479L127,84@3562L349,94@3936L26,95@3969L4409,83@3535L4843:AdminScreen.kt#x7les0");
        int i4 = i;
        if ((i2 & 1) != 0) {
            i4 |= 6;
        } else if ((i & 6) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onNavigateBack) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                adminViewModel2 = adminViewModel;
                int i5 = composerStartRestartGroup.changedInstance(adminViewModel2) ? 32 : 16;
                i4 |= i5;
            } else {
                adminViewModel2 = adminViewModel;
            }
            i4 |= i5;
        } else {
            adminViewModel2 = adminViewModel;
        }
        int i6 = i4;
        if ((i6 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer3 = composerStartRestartGroup;
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "49@2197L15");
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    adminViewModel3 = adminViewModel2;
                    i3 = i6 & (-113);
                } else {
                    adminViewModel3 = adminViewModel2;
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
                ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) AdminViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i7 << 3) & 896) | 36936, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                adminViewModel3 = (AdminViewModel) viewModel;
                i3 = i6 & (-113);
            } else {
                adminViewModel3 = adminViewModel2;
                i3 = i6;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-459477515, i3, -1, "com.foodrankchallenge.ui.screens.admin.AdminScreen (AdminScreen.kt:50)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(adminViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            composerStartRestartGroup.startReplaceGroup(-254659299);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AdminScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                snackbarHostState = new SnackbarHostState();
                composerStartRestartGroup.updateRememberedValue(snackbarHostState);
            } else {
                snackbarHostState = objRememberedValue;
            }
            final SnackbarHostState snackbarHostState2 = (SnackbarHostState) snackbarHostState;
            composerStartRestartGroup.endReplaceGroup();
            String successMessage = AdminScreen$lambda$0(stateCollectAsStateWithLifecycle).getSuccessMessage();
            composerStartRestartGroup.startReplaceGroup(-254656833);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AdminScreen.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(adminViewModel3);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                adminScreenKt$AdminScreen$1$1 = new AdminScreenKt$AdminScreen$1$1(stateCollectAsStateWithLifecycle, snackbarHostState2, adminViewModel3, null);
                composerStartRestartGroup.updateRememberedValue(adminScreenKt$AdminScreen$1$1);
            } else {
                adminScreenKt$AdminScreen$1$1 = objRememberedValue2;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(successMessage, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) adminScreenKt$AdminScreen$1$1, composerStartRestartGroup, 0);
            String error = AdminScreen$lambda$0(stateCollectAsStateWithLifecycle).getError();
            composerStartRestartGroup.startReplaceGroup(-254652640);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AdminScreen.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(adminViewModel3);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                adminScreenKt$AdminScreen$2$1 = new AdminScreenKt$AdminScreen$2$1(stateCollectAsStateWithLifecycle, snackbarHostState2, adminViewModel3, null);
                composerStartRestartGroup.updateRememberedValue(adminScreenKt$AdminScreen$2$1);
            } else {
                adminScreenKt$AdminScreen$2$1 = objRememberedValue3;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(error, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) adminScreenKt$AdminScreen$2$1, composerStartRestartGroup, 0);
            final User confirmDeleteUser = AdminScreen$lambda$0(stateCollectAsStateWithLifecycle).getConfirmDeleteUser();
            composerStartRestartGroup.startReplaceGroup(-254646385);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*64@2745L23,69@3071L314,77@3415L98,66@2868L173,63@2701L822");
            if (confirmDeleteUser == null) {
                composer2 = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(173902611);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AdminScreen.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(adminViewModel3);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    adminScreenKt$AdminScreen$3$1$1 = new AdminScreenKt$AdminScreen$3$1$1(adminViewModel3);
                    composerStartRestartGroup.updateRememberedValue(adminScreenKt$AdminScreen$3$1$1);
                } else {
                    adminScreenKt$AdminScreen$3$1$1 = objRememberedValue4;
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m1785AlertDialogOix01E0((Function0) ((KFunction) adminScreenKt$AdminScreen$3$1$1), ComposableLambdaKt.rememberComposableLambda(2077468593, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt$AdminScreen$3$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i8) {
                        Object adminScreenKt$AdminScreen$3$2$1$1;
                        ComposerKt.sourceInformation(composer4, "C71@3127L24,73@3293L11,72@3224L108,70@3089L282:AdminScreen.kt#x7les0");
                        if ((i8 & 3) == 2 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2077468593, i8, -1, "com.foodrankchallenge.ui.screens.admin.AdminScreen.<anonymous>.<anonymous> (AdminScreen.kt:70)");
                        }
                        AdminViewModel adminViewModel4 = adminViewModel3;
                        composer4.startReplaceGroup(-651423021);
                        ComposerKt.sourceInformation(composer4, "CC(remember):AdminScreen.kt#9igjgp");
                        boolean zChangedInstance2 = composer4.changedInstance(adminViewModel4);
                        Object objRememberedValue5 = composer4.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            adminScreenKt$AdminScreen$3$2$1$1 = new AdminScreenKt$AdminScreen$3$2$1$1(adminViewModel4);
                            composer4.updateRememberedValue(adminScreenKt$AdminScreen$3$2$1$1);
                        } else {
                            adminScreenKt$AdminScreen$3$2$1$1 = objRememberedValue5;
                        }
                        composer4.endReplaceGroup();
                        ButtonKt.Button((Function0) ((KFunction) adminScreenKt$AdminScreen$3$2$1$1), null, false, null, ButtonDefaults.INSTANCE.m1833buttonColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer4, MaterialTheme.$stable).getError(), 0L, 0L, 0L, composer4, ButtonDefaults.$stable << 12, 14), null, null, null, null, ComposableSingletons$AdminScreenKt.INSTANCE.m7182getLambda1$app_debug(), composer4, 805306368, 494);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(111481839, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt$AdminScreen$3$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i8) {
                        Object adminScreenKt$AdminScreen$3$3$1$1;
                        ComposerKt.sourceInformation(composer4, "C78@3454L23,78@3433L66:AdminScreen.kt#x7les0");
                        if ((i8 & 3) == 2 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(111481839, i8, -1, "com.foodrankchallenge.ui.screens.admin.AdminScreen.<anonymous>.<anonymous> (AdminScreen.kt:78)");
                        }
                        AdminViewModel adminViewModel4 = adminViewModel3;
                        composer4.startReplaceGroup(-651412558);
                        ComposerKt.sourceInformation(composer4, "CC(remember):AdminScreen.kt#9igjgp");
                        boolean zChangedInstance2 = composer4.changedInstance(adminViewModel4);
                        Object objRememberedValue5 = composer4.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            adminScreenKt$AdminScreen$3$3$1$1 = new AdminScreenKt$AdminScreen$3$3$1$1(adminViewModel4);
                            composer4.updateRememberedValue(adminScreenKt$AdminScreen$3$3$1$1);
                        } else {
                            adminScreenKt$AdminScreen$3$3$1$1 = objRememberedValue5;
                        }
                        composer4.endReplaceGroup();
                        ButtonKt.TextButton((Function0) ((KFunction) adminScreenKt$AdminScreen$3$3$1$1), null, false, null, null, null, null, null, null, ComposableSingletons$AdminScreenKt.INSTANCE.m7183getLambda2$app_debug(), composer4, 805306368, 510);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), null, ComposableSingletons$AdminScreenKt.INSTANCE.m7184getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(1457469004, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt$AdminScreen$3$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i8) {
                        ComposerKt.sourceInformation(composer4, "C67@2886L141:AdminScreen.kt#x7les0");
                        if ((i8 & 3) == 2 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1457469004, i8, -1, "com.foodrankchallenge.ui.screens.admin.AdminScreen.<anonymous>.<anonymous> (AdminScreen.kt:67)");
                        }
                        TextKt.m2717Text4IGK_g("¿Eliminar el perfil de \"" + confirmDeleteUser.getName() + "\"?\n\nSus datos de Firestore se borrarán. Si vuelve a abrir la app, podrá registrarse de nuevo.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1772592, 0, 16276);
                Unit unit = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            Composer composer4 = composer2;
            AdminViewModel adminViewModel4 = adminViewModel3;
            composer3 = composer4;
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-806705487, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt.AdminScreen.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                    invoke(composer5, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer5, int i8) {
                    ComposerKt.sourceInformation(composer5, "C87@3711L176,85@3576L325:AdminScreen.kt#x7les0");
                    if ((i8 & 3) == 2 && composer5.getSkipping()) {
                        composer5.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-806705487, i8, -1, "com.foodrankchallenge.ui.screens.admin.AdminScreen.<anonymous> (AdminScreen.kt:85)");
                    }
                    Function2<Composer, Integer, Unit> function2M7185getLambda4$app_debug = ComposableSingletons$AdminScreenKt.INSTANCE.m7185getLambda4$app_debug();
                    final Function0<Unit> function0 = onNavigateBack;
                    AppBarKt.m1797TopAppBarGHTll3U(function2M7185getLambda4$app_debug, null, ComposableLambdaKt.rememberComposableLambda(-1095751177, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt.AdminScreen.4.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer6, Integer num) {
                            invoke(composer6, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer6, int i9) {
                            ComposerKt.sourceInformation(composer6, "C88@3733L136:AdminScreen.kt#x7les0");
                            if ((i9 & 3) == 2 && composer6.getSkipping()) {
                                composer6.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1095751177, i9, -1, "com.foodrankchallenge.ui.screens.admin.AdminScreen.<anonymous>.<anonymous> (AdminScreen.kt:88)");
                            }
                            IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$AdminScreenKt.INSTANCE.m7186getLambda5$app_debug(), composer6, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer5, 54), null, 0.0f, null, null, null, composer5, 390, ExponentialBackoffSender.RND_MAX);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer4, 54), null, ComposableLambdaKt.rememberComposableLambda(140332399, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt.AdminScreen.5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                    invoke(composer5, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer5, int i8) {
                    ComposerKt.sourceInformation(composer5, "C94@3938L22:AdminScreen.kt#x7les0");
                    if ((i8 & 3) == 2 && composer5.getSkipping()) {
                        composer5.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(140332399, i8, -1, "com.foodrankchallenge.ui.screens.admin.AdminScreen.<anonymous> (AdminScreen.kt:94)");
                    }
                    SnackbarHostKt.SnackbarHost(snackbarHostState2, null, null, composer5, 6, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer4, 54), null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1109769990, true, new AnonymousClass6(stateCollectAsStateWithLifecycle, adminViewModel4), composer4, 54), composer3, 805309488, 501);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            adminViewModel2 = adminViewModel4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminScreenKt.AdminScreen$lambda$6(onNavigateBack, adminViewModel2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdminUiState AdminScreen$lambda$0(State<AdminUiState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminScreen$lambda$6(Function0 function0, AdminViewModel adminViewModel, int i, int i2, Composer composer, int i3) {
        AdminScreen(function0, adminViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StatChip(final String str, final String str2, Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-265449181);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(StatChip)193@8451L380:AdminScreen.kt#x7les0");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-265449181, i3, -1, "com.foodrankchallenge.ui.screens.admin.StatChip (AdminScreen.kt:192)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((384 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1232905707, "C194@8554L10,195@8644L11,194@8520L155,196@8718L10,197@8775L11,196@8684L141:AdminScreen.kt#x7les0");
            TextKt.m2717Text4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnPrimaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getHeadlineSmall(), composerStartRestartGroup, ((i3 >> 3) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
            TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelSmall();
            long onPrimaryContainer = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnPrimaryContainer();
            composer2 = composerStartRestartGroup;
            TextKt.m2717Text4IGK_g(str, (Modifier) null, Color.m4182copywmQWz5c(onPrimaryContainer, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onPrimaryContainer) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onPrimaryContainer) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onPrimaryContainer) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onPrimaryContainer) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, composerStartRestartGroup, i3 & 14, 0, 65530);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.admin.AdminScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminScreenKt.StatChip$lambda$8(str, str2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatChip$lambda$8(String str, String str2, int i, Composer composer, int i2) {
        StatChip(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
