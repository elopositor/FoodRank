package com.foodrankchallenge.ui.screens.parameters;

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
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.KeyboardArrowDownKt;
import androidx.compose.material.icons.filled.KeyboardArrowUpKt;
import androidx.compose.material.icons.filled.SaveKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.material3.SwitchKt;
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
import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: compiled from: UserParametersScreen.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001aO\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002"}, d2 = {"UserParametersScreen", "", "onNavigateBack", "Lkotlin/Function0;", "viewModel", "Lcom/foodrankchallenge/ui/screens/parameters/UserParametersViewModel;", "(Lkotlin/jvm/functions/Function0;Lcom/foodrankchallenge/ui/screens/parameters/UserParametersViewModel;Landroidx/compose/runtime/Composer;II)V", "UserParameterItem", "parameter", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "isFirst", "", "isLast", "onToggleActive", "onMoveUp", "onMoveDown", "(Lcom/foodrankchallenge/domain/model/EvaluationParameter;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_debug", "state", "Lcom/foodrankchallenge/ui/screens/parameters/UserParametersUiState;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class UserParametersScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParameterItem$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserParametersScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ boolean $isFirst;
        final /* synthetic */ boolean $isLast;
        final /* synthetic */ Function0<Unit> $onMoveDown;
        final /* synthetic */ Function0<Unit> $onMoveUp;
        final /* synthetic */ Function0<Unit> $onToggleActive;
        final /* synthetic */ EvaluationParameter $parameter;

        AnonymousClass1(EvaluationParameter evaluationParameter, Function0<Unit> function0, Function0<Unit> function1, boolean z, Function0<Unit> function2, boolean z2) {
            this.$parameter = evaluationParameter;
            this.$onToggleActive = function0;
            this.$onMoveUp = function1;
            this.$isFirst = z;
            this.$onMoveDown = function2;
            this.$isLast = z2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$2$lambda$1(Function0 function0, boolean z) {
            function0.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope Card, Composer composer, int i) {
            long j;
            Function0<ComposeUiNode> function0;
            long j2;
            Object obj;
            Intrinsics.checkNotNullParameter(Card, "$this$Card");
            ComposerKt.sourceInformation(composer, "C204@8789L2654:UserParametersScreen.kt#hqeiif");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(77588036, i, -1, "com.foodrankchallenge.ui.screens.parameters.UserParameterItem.<anonymous> (UserParametersScreen.kt:204)");
            }
            Modifier modifierM685paddingVpY3zN4 = PaddingKt.m685paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(12), Dp.m6666constructorimpl(8));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
            final EvaluationParameter evaluationParameter = this.$parameter;
            final Function0<Unit> function1 = this.$onToggleActive;
            Function0<Unit> function2 = this.$onMoveUp;
            final boolean z = this.$isFirst;
            Function0<Unit> function3 = this.$onMoveDown;
            final boolean z2 = this.$isLast;
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, centerVertically, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM685paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i2 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i4 = ((438 >> 6) & 112) | 6;
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1181238696, "C211@9111L6,214@9292L467,210@9064L695,225@9773L746,243@10588L20,243@10533L76,245@10623L810:UserParametersScreen.kt#hqeiif");
            CornerBasedShape small = MaterialTheme.INSTANCE.getShapes(composer, MaterialTheme.$stable).getSmall();
            if (evaluationParameter.isActive()) {
                composer.startReplaceGroup(1208823482);
                ComposerKt.sourceInformation(composer, "212@9187L11");
                long primaryContainer = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer();
                composer.endReplaceGroup();
                j = primaryContainer;
            } else {
                composer.startReplaceGroup(1208825528);
                ComposerKt.sourceInformation(composer, "213@9251L11");
                long surfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurfaceVariant();
                composer.endReplaceGroup();
                j = surfaceVariant;
            }
            SurfaceKt.m2567SurfaceT9BRK9s(null, small, j, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1317569341, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParameterItem$1$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i5) {
                    long j3;
                    ComposerKt.sourceInformation(composer2, "C218@9489L10,215@9310L435:UserParametersScreen.kt#hqeiif");
                    if ((i5 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1317569341, i5, -1, "com.foodrankchallenge.ui.screens.parameters.UserParameterItem.<anonymous>.<anonymous>.<anonymous> (UserParametersScreen.kt:215)");
                    }
                    String strValueOf = String.valueOf(evaluationParameter.getOrder() + 1);
                    Modifier modifierM685paddingVpY3zN5 = PaddingKt.m685paddingVpY3zN4(Modifier.INSTANCE, Dp.m6666constructorimpl(8), Dp.m6666constructorimpl(4));
                    TextStyle labelMedium = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelMedium();
                    FontWeight bold = FontWeight.INSTANCE.getBold();
                    if (evaluationParameter.isActive()) {
                        composer2.startReplaceGroup(701614331);
                        ComposerKt.sourceInformation(composer2, "220@9629L11");
                        long onPrimaryContainer = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnPrimaryContainer();
                        composer2.endReplaceGroup();
                        j3 = onPrimaryContainer;
                    } else {
                        composer2.startReplaceGroup(701616569);
                        ComposerKt.sourceInformation(composer2, "221@9699L11");
                        long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                        composer2.endReplaceGroup();
                        j3 = onSurfaceVariant;
                    }
                    TextKt.m2717Text4IGK_g(strValueOf, modifierM685paddingVpY3zN5, j3, 0L, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium, composer2, 196656, 0, 65496);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 12582912, 121);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            int i7 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 275405068, "C228@9903L10,226@9819L334:UserParametersScreen.kt#hqeiif");
            String name = evaluationParameter.getName();
            TextStyle titleSmall = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall();
            FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
            if (evaluationParameter.isActive()) {
                composer.startReplaceGroup(701627666);
                ComposerKt.sourceInformation(composer, "230@10046L11");
                long onSurface = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface();
                composer.endReplaceGroup();
                j2 = onSurface;
            } else {
                composer.startReplaceGroup(701629625);
                ComposerKt.sourceInformation(composer, "231@10107L11");
                long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant();
                composer.endReplaceGroup();
                j2 = onSurfaceVariant;
            }
            TextKt.m2717Text4IGK_g(name, (Modifier) null, j2, 0L, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, titleSmall, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
            composer.startReplaceGroup(701631576);
            ComposerKt.sourceInformation(composer, "236@10331L10,237@10399L11,234@10232L255");
            if (!StringsKt.isBlank(evaluationParameter.getDescription())) {
                TextKt.m2717Text4IGK_g(evaluationParameter.getDescription(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 3072, 57338);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean zIsActive = evaluationParameter.isActive();
            composer.startReplaceGroup(1208867934);
            ComposerKt.sourceInformation(composer, "CC(remember):UserParametersScreen.kt#9igjgp");
            boolean zChanged = composer.changed(function1);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParameterItem$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UserParametersScreenKt.AnonymousClass1.invoke$lambda$4$lambda$2$lambda$1(function1, ((Boolean) obj2).booleanValue());
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            SwitchKt.Switch(zIsActive, (Function1) obj, null, null, false, null, null, composer, 0, 124);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i8 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = (i8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i10 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 276230071, "C246@10721L303,246@10648L376,253@11115L304,253@11041L378:UserParametersScreen.kt#hqeiif");
            IconButtonKt.IconButton(function2, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(32)), !z, null, null, ComposableLambdaKt.rememberComposableLambda(1198563314, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParameterItem$1$1$4$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i11) {
                    long outlineVariant;
                    ComposerKt.sourceInformation(composer2, "C247@10743L263:UserParametersScreen.kt#hqeiif");
                    if ((i11 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1198563314, i11, -1, "com.foodrankchallenge.ui.screens.parameters.UserParameterItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UserParametersScreen.kt:247)");
                    }
                    ImageVector keyboardArrowUp = KeyboardArrowUpKt.getKeyboardArrowUp(Icons.Filled.INSTANCE);
                    Modifier modifierM729size3ABfNKs = SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20));
                    if (z) {
                        composer2.startReplaceGroup(1117211542);
                        ComposerKt.sourceInformation(composer2, "250@10958L11");
                        outlineVariant = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOutlineVariant();
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(1117209457);
                        ComposerKt.sourceInformation(composer2, "249@10893L11");
                        outlineVariant = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurface();
                        composer2.endReplaceGroup();
                    }
                    IconKt.m2174Iconww6aTOc(keyboardArrowUp, "Subir", modifierM729size3ABfNKs, outlineVariant, composer2, 432, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 196656, 24);
            IconButtonKt.IconButton(function3, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(32)), !z2, null, null, ComposableLambdaKt.rememberComposableLambda(-1485188055, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParameterItem$1$1$4$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i11) {
                    long outlineVariant;
                    ComposerKt.sourceInformation(composer2, "C254@11137L264:UserParametersScreen.kt#hqeiif");
                    if ((i11 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1485188055, i11, -1, "com.foodrankchallenge.ui.screens.parameters.UserParameterItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UserParametersScreen.kt:254)");
                    }
                    ImageVector keyboardArrowDown = KeyboardArrowDownKt.getKeyboardArrowDown(Icons.Filled.INSTANCE);
                    Modifier modifierM729size3ABfNKs = SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20));
                    if (z2) {
                        composer2.startReplaceGroup(1117224182);
                        ComposerKt.sourceInformation(composer2, "257@11353L11");
                        outlineVariant = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOutlineVariant();
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(1117222097);
                        ComposerKt.sourceInformation(composer2, "256@11288L11");
                        outlineVariant = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurface();
                        composer2.endReplaceGroup();
                    }
                    IconKt.m2174Iconww6aTOc(keyboardArrowDown, "Bajar", modifierM729size3ABfNKs, outlineVariant, composer2, 432, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 196656, 24);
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
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParametersScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: UserParametersScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass5 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ State<UserParametersUiState> $state$delegate;
        final /* synthetic */ UserParametersViewModel $viewModel;

        AnonymousClass5(State<UserParametersUiState> state, UserParametersViewModel userParametersViewModel) {
            this.$state$delegate = state;
            this.$viewModel = userParametersViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$7$lambda$6(final State state, final UserParametersViewModel userParametersViewModel, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            final List<EvaluationParameter> parameters = UserParametersScreenKt.UserParametersScreen$lambda$0(state).getParameters();
            final Function1 function1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParametersScreen$5$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UserParametersScreenKt.AnonymousClass5.invoke$lambda$11$lambda$7$lambda$6$lambda$1((EvaluationParameter) obj);
                }
            };
            final UserParametersScreenKt$UserParametersScreen$5$invoke$lambda$11$lambda$7$lambda$6$$inlined$items$default$1 userParametersScreenKt$UserParametersScreen$5$invoke$lambda$11$lambda$7$lambda$6$$inlined$items$default$1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParametersScreen$5$invoke$lambda$11$lambda$7$lambda$6$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((EvaluationParameter) obj);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(EvaluationParameter evaluationParameter) {
                    return null;
                }
            };
            LazyColumn.items(parameters.size(), new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParametersScreen$5$invoke$lambda$11$lambda$7$lambda$6$$inlined$items$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(int i) {
                    return function1.invoke(parameters.get(i));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }
            }, new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParametersScreen$5$invoke$lambda$11$lambda$7$lambda$6$$inlined$items$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(int i) {
                    return userParametersScreenKt$UserParametersScreen$5$invoke$lambda$11$lambda$7$lambda$6$$inlined$items$default$1.invoke(parameters.get(i));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }
            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParametersScreen$5$invoke$lambda$11$lambda$7$lambda$6$$inlined$items$default$4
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
                    Object obj3;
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
                    final EvaluationParameter evaluationParameter = (EvaluationParameter) parameters.get(i);
                    composer.startReplaceGroup(-1035759339);
                    ComposerKt.sourceInformation(composer, "C*148@6692L36,149@6765L30,150@6834L32,144@6427L461:UserParametersScreen.kt#hqeiif");
                    String id = evaluationParameter.getId();
                    EvaluationParameter evaluationParameter2 = (EvaluationParameter) CollectionsKt.firstOrNull((List) UserParametersScreenKt.UserParametersScreen$lambda$0(state).getParameters());
                    boolean zAreEqual = Intrinsics.areEqual(id, evaluationParameter2 != null ? evaluationParameter2.getId() : null);
                    String id2 = evaluationParameter.getId();
                    EvaluationParameter evaluationParameter3 = (EvaluationParameter) CollectionsKt.lastOrNull((List) UserParametersScreenKt.UserParametersScreen$lambda$0(state).getParameters());
                    boolean zAreEqual2 = Intrinsics.areEqual(id2, evaluationParameter3 != null ? evaluationParameter3.getId() : null);
                    composer.startReplaceGroup(1767711781);
                    ComposerKt.sourceInformation(composer, "CC(remember):UserParametersScreen.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(userParametersViewModel) | ((((i4 & 112) ^ 48) > 32 && composer.changed(evaluationParameter)) || (i4 & 48) == 32);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        final UserParametersViewModel userParametersViewModel2 = userParametersViewModel;
                        obj = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParametersScreen$5$2$1$1$2$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                userParametersViewModel2.toggleActive(evaluationParameter.getId());
                            }
                        };
                        composer.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue;
                    }
                    Function0 function0 = (Function0) obj;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(1767714111);
                    ComposerKt.sourceInformation(composer, "CC(remember):UserParametersScreen.kt#9igjgp");
                    boolean zChangedInstance2 = composer.changedInstance(userParametersViewModel) | ((((i4 & 112) ^ 48) > 32 && composer.changed(evaluationParameter)) || (i4 & 48) == 32);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        final UserParametersViewModel userParametersViewModel3 = userParametersViewModel;
                        obj2 = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParametersScreen$5$2$1$1$2$2$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                userParametersViewModel3.moveUp(evaluationParameter.getId());
                            }
                        };
                        composer.updateRememberedValue(obj2);
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    Function0 function2 = (Function0) obj2;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(1767716321);
                    ComposerKt.sourceInformation(composer, "CC(remember):UserParametersScreen.kt#9igjgp");
                    boolean zChangedInstance3 = composer.changedInstance(userParametersViewModel) | ((((i4 & 112) ^ 48) > 32 && composer.changed(evaluationParameter)) || (i4 & 48) == 32);
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        final UserParametersViewModel userParametersViewModel4 = userParametersViewModel;
                        obj3 = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParametersScreen$5$2$1$1$2$3$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                userParametersViewModel4.moveDown(evaluationParameter.getId());
                            }
                        };
                        composer.updateRememberedValue(obj3);
                    } else {
                        obj3 = objRememberedValue3;
                    }
                    composer.endReplaceGroup();
                    UserParametersScreenKt.UserParameterItem(evaluationParameter, zAreEqual, zAreEqual2, function0, function2, (Function0) obj3, composer, (i4 >> 3) & 14);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$UserParametersScreenKt.INSTANCE.m7349getLambda6$app_debug(), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$11$lambda$7$lambda$6$lambda$1(EvaluationParameter it) {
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
            Object obj;
            Function0<ComposeUiNode> function1;
            Object obj2;
            Object obj3;
            Function0<ComposeUiNode> function2;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation(composer, "C87@3644L4638:UserParametersScreen.kt#hqeiif");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= composer.changed(padding) ? 4 : 2;
            }
            if ((i2 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2119999137, i2, -1, "com.foodrankchallenge.ui.screens.parameters.UserParametersScreen.<anonymous> (UserParametersScreen.kt:80)");
            }
            composer.startReplaceGroup(720283867);
            ComposerKt.sourceInformation(composer, "81@3455L141");
            if (UserParametersScreenKt.UserParametersScreen$lambda$0(this.$state$delegate).isLoading()) {
                Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i3 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function2 = constructor;
                    composer.createNode(function2);
                } else {
                    function2 = constructor;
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
                int i4 = (i3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i5 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -155511708, "C82@3555L27:UserParametersScreen.kt#hqeiif");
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
                return;
            }
            composer.endReplaceGroup();
            Modifier modifierPadding2 = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
            final State<UserParametersUiState> state = this.$state$delegate;
            final UserParametersViewModel userParametersViewModel = this.$viewModel;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierPadding2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = (i6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            int i8 = ((0 >> 6) & 112) | 6;
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -155201026, "C92@3910L11,92@3868L73,90@3727L668,142@6337L638,138@6113L862,157@7026L1246:UserParametersScreen.kt#hqeiif");
            CardKt.Card(PaddingKt.m685paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(16), Dp.m6666constructorimpl(8)), null, CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSecondaryContainer(), 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14), null, null, ComposableSingletons$UserParametersScreenKt.INSTANCE.m7346getLambda3$app_debug(), composer, 196614, 26);
            composer.startReplaceGroup(1934675674);
            ComposerKt.sourceInformation(composer, "107@4678L11,107@4636L69,105@4487L991");
            if (UserParametersScreenKt.UserParametersScreen$lambda$0(state).getAllInactive()) {
                CardKt.Card(PaddingKt.m685paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(16), Dp.m6666constructorimpl(4)), null, CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getErrorContainer(), 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14), null, null, ComposableSingletons$UserParametersScreenKt.INSTANCE.m7347getLambda4$app_debug(), composer, 196614, 26);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(1934710319);
            ComposerKt.sourceInformation(composer, "127@5646L11,127@5591L494");
            if (UserParametersScreenKt.UserParametersScreen$lambda$0(state).getHasUnsavedChanges()) {
                SurfaceKt.m2567SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getTertiaryContainer(), 0L, 0.0f, 0.0f, null, ComposableSingletons$UserParametersScreenKt.INSTANCE.m7348getLambda5$app_debug(), composer, 12582918, 122);
            }
            composer.endReplaceGroup();
            Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            PaddingValues paddingValuesM678PaddingValuesYgX7TsA = PaddingKt.m678PaddingValuesYgX7TsA(Dp.m6666constructorimpl(16), Dp.m6666constructorimpl(8));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
            composer.startReplaceGroup(1934735778);
            ComposerKt.sourceInformation(composer, "CC(remember):UserParametersScreen.kt#9igjgp");
            boolean zChanged = composer.changed(state) | composer.changedInstance(userParametersViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParametersScreen$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return UserParametersScreenKt.AnonymousClass5.invoke$lambda$11$lambda$7$lambda$6(state, userParametersViewModel, (LazyListScope) obj4);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierWeight$default, null, paddingValuesM678PaddingValuesYgX7TsA, false, horizontalOrVerticalM564spacedBy0680j_4, null, null, false, (Function1) obj, composer, 24960, 234);
            Modifier modifierM685paddingVpY3zN4 = PaddingKt.m685paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(16), Dp.m6666constructorimpl(12));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM685paddingVpY3zN4);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i9 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i10 = (i9 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i11 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 2060439131, "C162@7267L22,165@7467L381,161@7229L619,175@7911L26,174@7865L393:UserParametersScreen.kt#hqeiif");
            composer.startReplaceGroup(1867581305);
            ComposerKt.sourceInformation(composer, "CC(remember):UserParametersScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(userParametersViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj2 = (KFunction) new UserParametersScreenKt$UserParametersScreen$5$2$2$1$1(userParametersViewModel);
                composer.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue2;
            }
            composer.endReplaceGroup();
            ButtonKt.Button((Function0) ((KFunction) obj2), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), UserParametersScreenKt.UserParametersScreen$lambda$0(state).getHasUnsavedChanges() && UserParametersScreenKt.UserParametersScreen$lambda$0(state).getHasActiveParameters() && !UserParametersScreenKt.UserParametersScreen$lambda$0(state).isSaving(), null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1533417603, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParametersScreen$5$2$2$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer composer2, int i12) {
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    ComposerKt.sourceInformation(composer2, "C:UserParametersScreen.kt#hqeiif");
                    if ((i12 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1533417603, i12, -1, "com.foodrankchallenge.ui.screens.parameters.UserParametersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UserParametersScreen.kt:166)");
                    }
                    if (UserParametersScreenKt.UserParametersScreen$lambda$0(state).isSaving()) {
                        composer2.startReplaceGroup(586970893);
                        ComposerKt.sourceInformation(composer2, "167@7535L67");
                        ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20)), 0L, Dp.m6666constructorimpl(2), 0L, 0, composer2, 390, 26);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(587093560);
                        ComposerKt.sourceInformation(composer2, "169@7656L51,170@7732L28,171@7785L23");
                        IconKt.m2174Iconww6aTOc(SaveKt.getSave(Icons.Filled.INSTANCE), (String) null, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20)), 0L, composer2, 432, 8);
                        SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer2, 6);
                        TextKt.m2717Text4IGK_g("Guardar cambios", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 6, 0, 131070);
                        composer2.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 805306416, 504);
            composer.startReplaceGroup(1867601917);
            ComposerKt.sourceInformation(composer, "CC(remember):UserParametersScreen.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(userParametersViewModel);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                obj3 = (KFunction) new UserParametersScreenKt$UserParametersScreen$5$2$2$3$1(userParametersViewModel);
                composer.updateRememberedValue(obj3);
            } else {
                obj3 = objRememberedValue3;
            }
            composer.endReplaceGroup();
            ButtonKt.OutlinedButton((Function0) ((KFunction) obj3), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), !UserParametersScreenKt.UserParametersScreen$lambda$0(state).isSaving(), null, null, null, null, null, null, ComposableSingletons$UserParametersScreenKt.INSTANCE.m7350getLambda7$app_debug(), composer, 805306416, 504);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UserParameterItem(final EvaluationParameter evaluationParameter, final boolean z, final boolean z2, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, Composer composer, final int i) {
        long jM4182copywmQWz5c;
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1388398290);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(UserParameterItem)P(5!2,4,3)199@8587L185,203@8779L2670,197@8507L2942:UserParametersScreen.kt#hqeiif");
        int i3 = i;
        if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(evaluationParameter) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            i2 = i3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1388398290, i3, -1, "com.foodrankchallenge.ui.screens.parameters.UserParameterItem (UserParametersScreen.kt:196)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            CardDefaults cardDefaults = CardDefaults.INSTANCE;
            if (evaluationParameter.isActive()) {
                composerStartRestartGroup.startReplaceGroup(-1911647213);
                ComposerKt.sourceInformation(composerStartRestartGroup, "200@8666L11");
                jM4182copywmQWz5c = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurface();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1911645090);
                ComposerKt.sourceInformation(composerStartRestartGroup, "201@8717L11");
                long surfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurfaceVariant();
                jM4182copywmQWz5c = Color.m4182copywmQWz5c(surfaceVariant, (14 & 1) != 0 ? Color.m4186getAlphaimpl(surfaceVariant) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(surfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(surfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(surfaceVariant) : 0.0f);
                composerStartRestartGroup.endReplaceGroup();
            }
            i2 = i3;
            CardKt.Card(modifierFillMaxWidth$default, null, cardDefaults.m1853cardColorsro_MJ88(jM4182copywmQWz5c, 0L, 0L, 0L, composerStartRestartGroup, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(77588036, true, new AnonymousClass1(evaluationParameter, function0, function1, z, function2, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 26);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserParametersScreenKt.UserParameterItem$lambda$5(evaluationParameter, z, z2, function0, function1, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserParameterItem$lambda$5(EvaluationParameter evaluationParameter, boolean z, boolean z2, Function0 function0, Function0 function1, Function0 function2, int i, Composer composer, int i2) {
        UserParameterItem(evaluationParameter, z, z2, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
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
    public static final void UserParametersScreen(final Function0<Unit> onNavigateBack, UserParametersViewModel userParametersViewModel, Composer composer, final int i, final int i2) {
        final UserParametersViewModel userParametersViewModel2;
        UserParametersViewModel userParametersViewModel3;
        int i3;
        Object snackbarHostState;
        UserParametersScreenKt$UserParametersScreen$1$1 userParametersScreenKt$UserParametersScreen$1$1;
        Object userParametersScreenKt$UserParametersScreen$2$1;
        Composer composer2;
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-989572720);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(UserParametersScreen)57@2600L29,58@2649L32,60@2724L98,60@2687L135,63@2855L99,63@2827L127,68@2987L354,78@3366L26,79@3399L4889,67@2960L5328:UserParametersScreen.kt#hqeiif");
        int i4 = i;
        if ((i2 & 1) != 0) {
            i4 |= 6;
        } else if ((i & 6) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onNavigateBack) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                userParametersViewModel2 = userParametersViewModel;
                int i5 = composerStartRestartGroup.changedInstance(userParametersViewModel2) ? 32 : 16;
                i4 |= i5;
            } else {
                userParametersViewModel2 = userParametersViewModel;
            }
            i4 |= i5;
        } else {
            userParametersViewModel2 = userParametersViewModel;
        }
        int i6 = i4;
        if ((i6 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "55@2545L15");
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    userParametersViewModel3 = userParametersViewModel2;
                    i3 = i6 & (-113);
                } else {
                    userParametersViewModel3 = userParametersViewModel2;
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
                ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) UserParametersViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i7 << 3) & 896) | 36936, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                userParametersViewModel3 = (UserParametersViewModel) viewModel;
                i3 = i6 & (-113);
            } else {
                userParametersViewModel3 = userParametersViewModel2;
                i3 = i6;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-989572720, i3, -1, "com.foodrankchallenge.ui.screens.parameters.UserParametersScreen (UserParametersScreen.kt:56)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(userParametersViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            composerStartRestartGroup.startReplaceGroup(-116121914);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UserParametersScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                snackbarHostState = new SnackbarHostState();
                composerStartRestartGroup.updateRememberedValue(snackbarHostState);
            } else {
                snackbarHostState = objRememberedValue;
            }
            final SnackbarHostState snackbarHostState2 = (SnackbarHostState) snackbarHostState;
            composerStartRestartGroup.endReplaceGroup();
            String successMessage = UserParametersScreen$lambda$0(stateCollectAsStateWithLifecycle).getSuccessMessage();
            composerStartRestartGroup.startReplaceGroup(-116119448);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UserParametersScreen.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(userParametersViewModel3);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                userParametersScreenKt$UserParametersScreen$1$1 = new UserParametersScreenKt$UserParametersScreen$1$1(stateCollectAsStateWithLifecycle, snackbarHostState2, userParametersViewModel3, null);
                composerStartRestartGroup.updateRememberedValue(userParametersScreenKt$UserParametersScreen$1$1);
            } else {
                userParametersScreenKt$UserParametersScreen$1$1 = objRememberedValue2;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(successMessage, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) userParametersScreenKt$UserParametersScreen$1$1, composerStartRestartGroup, 0);
            String error = UserParametersScreen$lambda$0(stateCollectAsStateWithLifecycle).getError();
            composerStartRestartGroup.startReplaceGroup(-116115255);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UserParametersScreen.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(userParametersViewModel3);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                userParametersScreenKt$UserParametersScreen$2$1 = new UserParametersScreenKt$UserParametersScreen$2$1(stateCollectAsStateWithLifecycle, snackbarHostState2, userParametersViewModel3, null);
                composerStartRestartGroup.updateRememberedValue(userParametersScreenKt$UserParametersScreen$2$1);
            } else {
                userParametersScreenKt$UserParametersScreen$2$1 = objRememberedValue3;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(error, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) userParametersScreenKt$UserParametersScreen$2$1, composerStartRestartGroup, 0);
            UserParametersViewModel userParametersViewModel4 = userParametersViewModel3;
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-1243604404, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt.UserParametersScreen.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i8) {
                    ComposerKt.sourceInformation(composer3, "C71@3141L176,69@3001L330:UserParametersScreen.kt#hqeiif");
                    if ((i8 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1243604404, i8, -1, "com.foodrankchallenge.ui.screens.parameters.UserParametersScreen.<anonymous> (UserParametersScreen.kt:69)");
                    }
                    Function2<Composer, Integer, Unit> function2M7344getLambda1$app_debug = ComposableSingletons$UserParametersScreenKt.INSTANCE.m7344getLambda1$app_debug();
                    final Function0<Unit> function0 = onNavigateBack;
                    AppBarKt.m1797TopAppBarGHTll3U(function2M7344getLambda1$app_debug, null, ComposableLambdaKt.rememberComposableLambda(517408146, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt.UserParametersScreen.3.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                            invoke(composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i9) {
                            ComposerKt.sourceInformation(composer4, "C72@3163L136:UserParametersScreen.kt#hqeiif");
                            if ((i9 & 3) == 2 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(517408146, i9, -1, "com.foodrankchallenge.ui.screens.parameters.UserParametersScreen.<anonymous>.<anonymous> (UserParametersScreen.kt:72)");
                            }
                            IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$UserParametersScreenKt.INSTANCE.m7345getLambda2$app_debug(), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), null, 0.0f, null, null, null, composer3, 390, ExponentialBackoffSender.RND_MAX);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-262649590, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt.UserParametersScreen.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i8) {
                    ComposerKt.sourceInformation(composer3, "C78@3368L22:UserParametersScreen.kt#hqeiif");
                    if ((i8 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-262649590, i8, -1, "com.foodrankchallenge.ui.screens.parameters.UserParametersScreen.<anonymous> (UserParametersScreen.kt:78)");
                    }
                    SnackbarHostKt.SnackbarHost(snackbarHostState2, null, null, composer3, 6, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(2119999137, true, new AnonymousClass5(stateCollectAsStateWithLifecycle, userParametersViewModel3), composerStartRestartGroup, 54), composer2, 805309488, 501);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            userParametersViewModel2 = userParametersViewModel4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserParametersScreenKt.UserParametersScreen$lambda$4(onNavigateBack, userParametersViewModel2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserParametersUiState UserParametersScreen$lambda$0(State<UserParametersUiState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserParametersScreen$lambda$4(Function0 function0, UserParametersViewModel userParametersViewModel, int i, int i2, Composer composer, int i3) {
        UserParametersScreen(function0, userParametersViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
