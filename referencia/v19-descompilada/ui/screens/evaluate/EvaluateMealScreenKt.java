package com.foodrankchallenge.ui.screens.evaluate;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.ContentScale;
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
import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.ui.theme.ColorKt;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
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
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: EvaluateMealScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u001a;\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002"}, d2 = {"EvaluateMealScreen", "", "mealId", "", "onEvaluationSuccess", "Lkotlin/Function0;", "onNavigateBack", "viewModel", "Lcom/foodrankchallenge/ui/screens/evaluate/EvaluateMealViewModel;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/foodrankchallenge/ui/screens/evaluate/EvaluateMealViewModel;Landroidx/compose/runtime/Composer;II)V", "app_debug", "uiState", "Lcom/foodrankchallenge/ui/screens/evaluate/EvaluateMealUiState;", "showConfirmDialog", ""}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class EvaluateMealScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: EvaluateMealScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showConfirmDialog$delegate;
        final /* synthetic */ EvaluateMealViewModel $viewModel;

        AnonymousClass4(EvaluateMealViewModel evaluateMealViewModel, MutableState<Boolean> mutableState) {
            this.$viewModel = evaluateMealViewModel;
            this.$showConfirmDialog$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(EvaluateMealViewModel evaluateMealViewModel, MutableState mutableState) {
            EvaluateMealScreenKt.EvaluateMealScreen$lambda$3(mutableState, false);
            evaluateMealViewModel.submitEvaluation();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C69@3123L114,69@3106L151:EvaluateMealScreen.kt#h28xtk");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2034158370, i, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen.<anonymous> (EvaluateMealScreen.kt:69)");
            }
            composer.startReplaceGroup(1306430063);
            ComposerKt.sourceInformation(composer, "CC(remember):EvaluateMealScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(this.$viewModel);
            final EvaluateMealViewModel evaluateMealViewModel = this.$viewModel;
            final MutableState<Boolean> mutableState = this.$showConfirmDialog$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EvaluateMealScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(evaluateMealViewModel, mutableState);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            ButtonKt.Button((Function0) obj, null, false, null, null, null, null, null, null, ComposableSingletons$EvaluateMealScreenKt.INSTANCE.m7274getLambda1$app_debug(), composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: EvaluateMealScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showConfirmDialog$delegate;

        AnonymousClass5(MutableState<Boolean> mutableState) {
            this.$showConfirmDialog$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            EvaluateMealScreenKt.EvaluateMealScreen$lambda$3(mutableState, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C75@3340L29,75@3319L71:EvaluateMealScreen.kt#h28xtk");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(68171616, i, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen.<anonymous> (EvaluateMealScreen.kt:75)");
            }
            composer.startReplaceGroup(1306436922);
            ComposerKt.sourceInformation(composer, "CC(remember):EvaluateMealScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showConfirmDialog$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EvaluateMealScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) obj, null, false, null, null, null, null, null, null, ComposableSingletons$EvaluateMealScreenKt.INSTANCE.m7275getLambda2$app_debug(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$8, reason: invalid class name */
    /* JADX INFO: compiled from: EvaluateMealScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass8 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showConfirmDialog$delegate;
        final /* synthetic */ State<EvaluateMealUiState> $uiState$delegate;
        final /* synthetic */ EvaluateMealViewModel $viewModel;

        AnonymousClass8(State<EvaluateMealUiState> state, EvaluateMealViewModel evaluateMealViewModel, MutableState<Boolean> mutableState) {
            this.$uiState$delegate = state;
            this.$viewModel = evaluateMealViewModel;
            this.$showConfirmDialog$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17$lambda$13$lambda$12(EvaluateMealViewModel evaluateMealViewModel, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.length() <= 140) {
                evaluateMealViewModel.onNoteChanged(it);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17$lambda$16$lambda$15(MutableState mutableState) {
            EvaluateMealScreenKt.EvaluateMealScreen$lambda$3(mutableState, true);
            return Unit.INSTANCE;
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
            Function0<ComposeUiNode> function2;
            Function0<ComposeUiNode> function3;
            final State<EvaluateMealUiState> state;
            Object obj2;
            Object obj3;
            long scoreAverage;
            Function0<ComposeUiNode> function4;
            long jM4182copywmQWz5c;
            Function0<ComposeUiNode> function5;
            Function0<ComposeUiNode> function6;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation(composer, "C:EvaluateMealScreen.kt#h28xtk");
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
                ComposerKt.traceEventStart(-1964940770, i3, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen.<anonymous> (EvaluateMealScreen.kt:92)");
            }
            if (EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(this.$uiState$delegate).isLoading()) {
                composer.startReplaceGroup(1845381978);
                ComposerKt.sourceInformation(composer, "94@3900L171");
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
                    function6 = constructor;
                    composer.createNode(function6);
                } else {
                    function6 = constructor;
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
                ComposerKt.sourceInformationMarkerStart(composer, 1461760876, "C97@4042L27:EvaluateMealScreen.kt#h28xtk");
                ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else if (EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(this.$uiState$delegate).getMeal() == null) {
                composer.startReplaceGroup(1845620089);
                ComposerKt.sourceInformation(composer, "100@4140L172");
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
                    function5 = constructor2;
                    composer.createNode(function5);
                } else {
                    function5 = constructor2;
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
                ComposerKt.sourceInformationMarkerStart(composer, 1461998987, "C103@4282L28:EvaluateMealScreen.kt#h28xtk");
                TextKt.m2717Text4IGK_g("Comida no encontrada", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1846408853);
                ComposerKt.sourceInformation(composer, "108@4533L15,108@4502L47,114@4736L21,110@4567L18214");
                final Meal meal = EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(this.$uiState$delegate).getMeal();
                Intrinsics.checkNotNull(meal);
                List<String> photoUrls = meal.getPhotoUrls();
                if (photoUrls.isEmpty()) {
                    photoUrls = CollectionsKt.listOf(meal.getPhotoUrl());
                }
                final List<String> list = photoUrls;
                composer.startReplaceGroup(1306475084);
                ComposerKt.sourceInformation(composer, "CC(remember):EvaluateMealScreen.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(list);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$8$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(list.size());
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composer.endReplaceGroup();
                PagerState pagerStateRememberPagerState = PagerStateKt.rememberPagerState(0, 0.0f, (Function0) obj, composer, 0, 3);
                Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
                final EvaluateMealViewModel evaluateMealViewModel = this.$viewModel;
                State<EvaluateMealUiState> state2 = this.$uiState$delegate;
                final MutableState<Boolean> mutableState = this.$showConfirmDialog$delegate;
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i10 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function0 = constructor3;
                    composer.createNode(function0);
                } else {
                    function0 = constructor3;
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
                int i12 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 1463123605, "C117@4857L5867,231@10799L11964:EvaluateMealScreen.kt#h28xtk");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i13 = ((((6 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function1 = constructor4;
                    composer.createNode(function1);
                } else {
                    function1 = constructor4;
                    composer.useNode();
                }
                Composer composerM3677constructorimpl4 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3677constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3677constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3684setimpl(composerM3677constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i14 = (i13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                int i15 = ((6 >> 6) & 112) | 6;
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1553675851, "C173@7832L651,188@8562L2140:EvaluateMealScreen.kt#h28xtk");
                if (list.size() > 1) {
                    composer.startReplaceGroup(-1553769286);
                    ComposerKt.sourceInformation(composer, "122@5140L773,119@4974L939,138@5995L1016");
                    PagerKt.m921HorizontalPageroI3XNZo(pagerStateRememberPagerState, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, 0, 0.0f, null, null, false, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(2134485220, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$8$3$1$1
                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(PagerScope pagerScope, Integer num, Composer composer2, Integer num2) {
                            invoke(pagerScope, num.intValue(), composer2, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(PagerScope HorizontalPager, final int i16, Composer composer2, int i17) {
                            Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
                            ComposerKt.sourceInformation(composer2, "C125@5321L11,126@5375L508,123@5182L701:EvaluateMealScreen.kt#h28xtk");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2134485220, i17, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EvaluateMealScreen.kt:123)");
                            }
                            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            long surface = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getSurface();
                            final List<String> list2 = list;
                            SurfaceKt.m2567SurfaceT9BRK9s(modifierFillMaxWidth$default2, null, surface, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(305265193, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$8$3$1$1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i18) {
                                    ComposerKt.sourceInformation(composer3, "C127@5413L436:EvaluateMealScreen.kt#h28xtk");
                                    if ((i18 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(305265193, i18, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EvaluateMealScreen.kt:127)");
                                    }
                                    SingletonAsyncImageKt.m7034AsyncImagegl8XCv8(list2.get(i16), null, SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, composer3, 1573296, 0, 4024);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 12582918, 122);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 48, 3072, 8188);
                    Modifier modifierM688paddingqDBjuR0$default = PaddingKt.m688paddingqDBjuR0$default(boxScopeInstance3.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6666constructorimpl(52), 7, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                    char c = '0';
                    ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierM688paddingqDBjuR0$default);
                    Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int i16 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        function4 = constructor5;
                        composer.createNode(function4);
                    } else {
                        function4 = constructor5;
                        composer.useNode();
                    }
                    Composer composerM3677constructorimpl5 = Updater.m3677constructorimpl(composer);
                    Updater.m3684setimpl(composerM3677constructorimpl5, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                        composerM3677constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                        composerM3677constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i17 = (i16 >> 6) & 14;
                    boolean z = false;
                    ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i18 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer, 2013388732, "C:EvaluateMealScreen.kt#h28xtk");
                    composer.startReplaceGroup(-489241305);
                    ComposerKt.sourceInformation(composer, "*145@6395L552");
                    int size = list.size();
                    int i19 = 0;
                    while (i19 < size) {
                        int i20 = i19;
                        int i21 = size;
                        Modifier modifier = modifierMaterializeModifier5;
                        boolean z2 = z;
                        Modifier modifierClip = ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, pagerStateRememberPagerState.getCurrentPage() == i20 ? Dp.m6666constructorimpl(8) : Dp.m6666constructorimpl(6)), RoundedCornerShapeKt.getCircleShape());
                        if (pagerStateRememberPagerState.getCurrentPage() == i20) {
                            jM4182copywmQWz5c = Color.INSTANCE.m4221getWhite0d7_KjU();
                        } else {
                            long jM4221getWhite0d7_KjU = Color.INSTANCE.m4221getWhite0d7_KjU();
                            jM4182copywmQWz5c = Color.m4182copywmQWz5c(jM4221getWhite0d7_KjU, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4221getWhite0d7_KjU) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4221getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4221getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4221getWhite0d7_KjU) : 0.0f);
                        }
                        BoxKt.Box(BackgroundKt.m239backgroundbw27NRU$default(modifierClip, jM4182copywmQWz5c, null, 2, null), composer, 0);
                        i19++;
                        modifierMaterializeModifier5 = modifier;
                        size = i21;
                        z = z2;
                        c = c;
                    }
                    composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-1551729734);
                    ComposerKt.sourceInformation(composer, "159@7204L11,160@7254L480,157@7073L661");
                    SurfaceKt.m2567SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurface(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-2120268574, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$8$3$1$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            ComposerKt.sourceInformation(composer2, "C161@7288L416:EvaluateMealScreen.kt#h28xtk");
                            if ((i22 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2120268574, i22, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EvaluateMealScreen.kt:161)");
                            }
                            SingletonAsyncImageKt.m7034AsyncImagegl8XCv8(CollectionsKt.firstOrNull((List) list), null, SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, composer2, 1573296, 0, 4024);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 12582918, 122);
                    composer.endReplaceGroup();
                }
                Modifier modifierM715height3ABfNKs = SizeKt.m715height3ABfNKs(boxScopeInstance3.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getBottomCenter()), Dp.m6666constructorimpl(90));
                Brush.Companion companion = Brush.INSTANCE;
                long jM4210getBlack0d7_KjU = Color.INSTANCE.m4210getBlack0d7_KjU();
                BoxKt.Box(BackgroundKt.background$default(modifierM715height3ABfNKs, Brush.Companion.m4141verticalGradient8A3gB4$default(companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m4174boximpl(Color.INSTANCE.m4219getTransparent0d7_KjU()), Color.m4174boximpl(Color.m4182copywmQWz5c(jM4210getBlack0d7_KjU, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4210getBlack0d7_KjU) : 0.75f, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4210getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4210getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4210getBlack0d7_KjU) : 0.0f))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), composer, 0);
                Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(boxScopeInstance3.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), Dp.m6666constructorimpl(12));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, centerVertically, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, modifierM684padding3ABfNKs);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i22 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function2 = constructor6;
                    composer.createNode(function2);
                } else {
                    function2 = constructor6;
                    composer.useNode();
                }
                Composer composerM3677constructorimpl6 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl6, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    composerM3677constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3677constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                }
                Updater.m3684setimpl(composerM3677constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                int i23 = (i22 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i24 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 2016010526, "C199@9160L11,195@8937L695,209@9661L252,217@10071L11,218@10149L527,215@9942L734:EvaluateMealScreen.kt#h28xtk");
                Modifier modifierM239backgroundbw27NRU$default = BackgroundKt.m239backgroundbw27NRU$default(ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary(), null, 2, null);
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer, modifierM239backgroundbw27NRU$default);
                Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int i25 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function3 = constructor7;
                    composer.createNode(function3);
                } else {
                    function3 = constructor7;
                    composer.useNode();
                }
                Composer composerM3677constructorimpl7 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                    composerM3677constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                    composerM3677constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
                }
                Updater.m3684setimpl(composerM3677constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                int i26 = (i25 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                int i27 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -386819286, "C202@9314L288:EvaluateMealScreen.kt#h28xtk");
                String upperCase = StringsKt.take(meal.getAuthorName(), 1).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                TextKt.m2717Text4IGK_g(upperCase, (Modifier) null, Color.INSTANCE.m4221getWhite0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200064, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                TextKt.m2717Text4IGK_g(meal.getAuthorName(), (Modifier) null, Color.INSTANCE.m4221getWhite0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200064, 0, 131026);
                RoundedCornerShape roundedCornerShapeM967RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(6));
                long primaryContainer = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer();
                SurfaceKt.m2567SurfaceT9BRK9s(null, roundedCornerShapeM967RoundedCornerShape0680j_4, Color.m4182copywmQWz5c(primaryContainer, (14 & 1) != 0 ? Color.m4186getAlphaimpl(primaryContainer) : 0.9f, (14 & 2) != 0 ? Color.m4190getRedimpl(primaryContainer) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(primaryContainer) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(primaryContainer) : 0.0f), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-558298270, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$8$3$1$4$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i28) {
                        ComposerKt.sourceInformation(composer2, "C222@10431L10,224@10582L11,219@10183L463:EvaluateMealScreen.kt#h28xtk");
                        if ((i28 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-558298270, i28, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EvaluateMealScreen.kt:219)");
                        }
                        TextKt.m2717Text4IGK_g(meal.getType().getEmoji() + " " + meal.getType().getDisplayName(), PaddingKt.m685paddingVpY3zN4(Modifier.INSTANCE, Dp.m6666constructorimpl(8), Dp.m6666constructorimpl(3)), MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnPrimaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 196656, 0, 65496);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 12582912, 121);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                r4.endNode();
                ComposerKt.sourceInformationMarkerEnd(r4);
                ComposerKt.sourceInformationMarkerEnd(r4);
                ComposerKt.sourceInformationMarkerEnd(r4);
                Modifier modifierM684padding3ABfNKs2 = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_6 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_6, Alignment.INSTANCE.getStart(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap8 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer, modifierM684padding3ABfNKs2);
                Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int i28 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor8);
                } else {
                    composer.useNode();
                }
                Composer composerM3677constructorimpl8 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl8, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                    composerM3677constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                    composerM3677constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash8);
                }
                Updater.m3684setimpl(composerM3677constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                int i29 = (i28 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i30 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -1547427088, "C299@14689L10,297@14585L209,392@20052L10,390@19949L213,397@20300L53,402@20639L38,395@20187L579,424@21629L28,430@21973L712,423@21583L1102,444@22711L30:EvaluateMealScreen.kt#h28xtk");
                composer.startReplaceGroup(2028281674);
                ComposerKt.sourceInformation(composer, "239@11213L10,241@11352L11,237@11098L312");
                if (!StringsKt.isBlank(meal.getComment())) {
                    TextKt.m2717Text4IGK_g("\"" + meal.getComment() + "\"", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, FontStyle.m6236boximpl(FontStyle.INSTANCE.m6245getItalic_LCdwA()), (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, 0, 0, 65514);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(2028299536);
                ComposerKt.sourceInformation(composer, "251@11851L11,250@11772L141,253@11944L2541,247@11577L2908");
                if (!EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state2).getScores().isEmpty()) {
                    state = state2;
                    CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(16)), CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer(), 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(1191599181, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$8$3$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope Card, Composer composer2, int i31) {
                            Function0<ComposeUiNode> function7;
                            Function0<ComposeUiNode> function8;
                            String str;
                            Intrinsics.checkNotNullParameter(Card, "$this$Card");
                            ComposerKt.sourceInformation(composer2, "C254@11978L2477:EvaluateMealScreen.kt#h28xtk");
                            if ((i31 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1191599181, i31, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EvaluateMealScreen.kt:254)");
                            }
                            Modifier modifierM685paddingVpY3zN4 = PaddingKt.m685paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(20), Dp.m6666constructorimpl(16));
                            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                            State<EvaluateMealUiState> state3 = state;
                            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically2, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap9 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer2, modifierM685paddingVpY3zN4);
                            Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                            int i32 = ((((438 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                function7 = constructor9;
                                composer2.createNode(function7);
                            } else {
                                function7 = constructor9;
                                composer2.useNode();
                            }
                            Composer composerM3677constructorimpl9 = Updater.m3677constructorimpl(composer2);
                            Updater.m3684setimpl(composerM3677constructorimpl9, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3684setimpl(composerM3677constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3677constructorimpl9.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                                composerM3677constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                                composerM3677constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash9);
                            }
                            Updater.m3684setimpl(composerM3677constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                            int i33 = (i32 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                            int i34 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, -383681187, "C261@12424L1401,282@13862L559:EvaluateMealScreen.kt#h28xtk");
                            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap10 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer2, companion2);
                            Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                            int i35 = ((((0 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                function8 = constructor10;
                                composer2.createNode(function8);
                            } else {
                                function8 = constructor10;
                                composer2.useNode();
                            }
                            Composer composerM3677constructorimpl10 = Updater.m3677constructorimpl(composer2);
                            Updater.m3684setimpl(composerM3677constructorimpl10, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3684setimpl(composerM3677constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3677constructorimpl10.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl10.rememberedValue(), Integer.valueOf(currentCompositeKeyHash10))) {
                                composerM3677constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                                composerM3677constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash10);
                            }
                            Updater.m3684setimpl(composerM3677constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                            int i36 = (i35 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                            int i37 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, 144659433, "C264@12609L10,267@12838L11,262@12473L456,269@12970L29,272@13201L10,274@13367L11,270@13040L399,278@13608L10,279@13696L11,276@13480L307:EvaluateMealScreen.kt#h28xtk");
                            TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall();
                            FontWeight bold = FontWeight.INSTANCE.getBold();
                            long sp = TextUnitKt.getSp(1);
                            long onPrimaryContainer = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnPrimaryContainer();
                            TextKt.m2717Text4IGK_g("PUNTUACION MEDIA", (Modifier) null, Color.m4182copywmQWz5c(onPrimaryContainer, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onPrimaryContainer) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onPrimaryContainer) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onPrimaryContainer) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onPrimaryContainer) : 0.0f), 0L, (FontStyle) null, bold, (FontFamily) null, sp, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, composer2, 12779526, 0, 65370);
                            SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(2)), composer2, 6);
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state3).getAverageScore())}, 1));
                            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                            TextKt.m2717Text4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnPrimaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getDisplaySmall(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                            long onPrimaryContainer2 = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnPrimaryContainer();
                            TextKt.m2717Text4IGK_g("sobre 10", (Modifier) null, Color.m4182copywmQWz5c(onPrimaryContainer2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onPrimaryContainer2) : 0.6f, (14 & 2) != 0 ? Color.m4190getRedimpl(onPrimaryContainer2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onPrimaryContainer2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onPrimaryContainer2) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, composer2, 6, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            if (EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state3).getAverageScore() >= 9.0d) {
                                str = "🏆";
                            } else if (EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state3).getAverageScore() >= 7.0d) {
                                str = "👍";
                            } else if (EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state3).getAverageScore() >= 5.0d) {
                                str = "😐";
                            } else {
                                str = EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state3).getAverageScore() > 0.0d ? "👎" : "🤔";
                            }
                            TextKt.m2717Text4IGK_g(str, (Modifier) null, 0L, TextUnitKt.getSp(48), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3072, 0, 131062);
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
                    }, composer, 54), composer, 196614, 24);
                } else {
                    state = state2;
                }
                composer.endReplaceGroup();
                TextKt.m2717Text4IGK_g("Tus puntuaciones", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), composer, 196614, 0, 65502);
                composer.startReplaceGroup(2028408694);
                ComposerKt.sourceInformation(composer, "*315@15492L38,316@15561L4294,312@15294L4561");
                List<EvaluationParameter> parameters = EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state).getParameters();
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : parameters) {
                    List<EvaluationParameter> list2 = parameters;
                    if (((EvaluationParameter) obj4).isActive()) {
                        arrayList.add(obj4);
                    }
                    parameters = list2;
                }
                ArrayList arrayList2 = arrayList;
                boolean z3 = false;
                for (Iterator it = arrayList2.iterator(); it.hasNext(); it = it) {
                    EvaluationParameter evaluationParameter = (EvaluationParameter) it.next();
                    ArrayList arrayList3 = arrayList2;
                    boolean z4 = z3;
                    Integer num = EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state).getScores().get(evaluationParameter.getId());
                    int iIntValue = num != null ? num.intValue() : 5;
                    if (iIntValue >= 9) {
                        scoreAverage = ColorKt.getScoreExcellent();
                    } else if (iIntValue >= 7) {
                        scoreAverage = ColorKt.getScoreGood();
                    } else {
                        scoreAverage = iIntValue >= 5 ? ColorKt.getScoreAverage() : ColorKt.getScorePoor();
                    }
                    CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(16)), null, CardDefaults.INSTANCE.m1854cardElevationaqJV_2Y(Dp.m6666constructorimpl(3), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composer, (CardDefaults.$stable << 18) | 6, 62), null, ComposableLambdaKt.rememberComposableLambda(-620635607, true, new EvaluateMealScreenKt$EvaluateMealScreen$8$3$2$3$1(iIntValue, scoreAverage, evaluateMealViewModel, evaluationParameter), composer, 54), composer, 196614, 20);
                    arrayList2 = arrayList3;
                    z3 = z4;
                }
                composer.endReplaceGroup();
                TextKt.m2717Text4IGK_g("Nota (opcional)", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), composer, 196614, 0, 65502);
                String note = EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state).getNote();
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                RoundedCornerShape roundedCornerShapeM967RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12));
                composer.startReplaceGroup(2028577744);
                ComposerKt.sourceInformation(composer, "CC(remember):EvaluateMealScreen.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(evaluateMealViewModel);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function1() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$8$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return EvaluateMealScreenKt.AnonymousClass8.invoke$lambda$18$lambda$17$lambda$13$lambda$12(evaluateMealViewModel, (String) obj5);
                        }
                    };
                    composer.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue2;
                }
                composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(note, (Function1<? super String, Unit>) obj2, modifierFillMaxWidth$default2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EvaluateMealScreenKt.INSTANCE.m7279getLambda6$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1055654582, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$8$3$2$5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num2) {
                        invoke(composer2, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i31) {
                        ComposerKt.sourceInformation(composer2, "C402@20641L34:EvaluateMealScreen.kt#h28xtk");
                        if ((i31 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1055654582, i31, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EvaluateMealScreen.kt:402)");
                        }
                        TextKt.m2717Text4IGK_g(EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state).getNote().length() + "/140", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 4, 2, (MutableInteractionSource) null, (Shape) roundedCornerShapeM967RoundedCornerShape0680j_5, (TextFieldColors) null, composer, 12583296, 905970048, 0, 5500792);
                final String error = EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state).getError();
                composer.startReplaceGroup(2028595648);
                ComposerKt.sourceInformation(composer, "*410@21025L11,409@20946L139,413@21183L308,408@20886L605");
                if (error != null) {
                    CardKt.Card(null, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12)), CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getErrorContainer(), 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(-270968255, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$8$3$2$6$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num2) {
                            invoke(columnScope, composer2, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope Card, Composer composer2, int i31) {
                            Intrinsics.checkNotNullParameter(Card, "$this$Card");
                            ComposerKt.sourceInformation(composer2, "C417@21399L11,414@21217L244:EvaluateMealScreen.kt#h28xtk");
                            if ((i31 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-270968255, i31, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EvaluateMealScreen.kt:414)");
                            }
                            TextKt.m2717Text4IGK_g(error, PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnErrorContainer(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 48, 0, 131064);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 25);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                Modifier modifierM715height3ABfNKs2 = SizeKt.m715height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(56));
                RoundedCornerShape roundedCornerShapeM967RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(14));
                boolean z5 = EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state).getCanSubmit() && !EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state).isSubmitting();
                composer.startReplaceGroup(2028620247);
                ComposerKt.sourceInformation(composer, "CC(remember):EvaluateMealScreen.kt#9igjgp");
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    obj3 = new Function0() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$8$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EvaluateMealScreenKt.AnonymousClass8.invoke$lambda$18$lambda$17$lambda$16$lambda$15(mutableState);
                        }
                    };
                    composer.updateRememberedValue(obj3);
                } else {
                    obj3 = objRememberedValue3;
                }
                composer.endReplaceGroup();
                ButtonKt.Button((Function0) obj3, modifierM715height3ABfNKs2, z5, roundedCornerShapeM967RoundedCornerShape0680j_6, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(639014177, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$EvaluateMealScreen$8$3$2$8
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num2) {
                        invoke(rowScope, composer2, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope Button, Composer composer2, int i31) {
                        Intrinsics.checkNotNullParameter(Button, "$this$Button");
                        ComposerKt.sourceInformation(composer2, "C:EvaluateMealScreen.kt#h28xtk");
                        if ((i31 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(639014177, i31, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EvaluateMealScreen.kt:431)");
                        }
                        if (EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state).isSubmitting()) {
                            composer2.startReplaceGroup(2028959039);
                            ComposerKt.sourceInformation(composer2, "434@22217L11,432@22063L265,437@22361L29,438@22465L10,438@22423L65");
                            ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnPrimary(), Dp.m6666constructorimpl(2), 0L, 0, composer2, 390, 24);
                            SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(10)), composer2, 6);
                            TextKt.m2717Text4IGK_g("Enviando...", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, 6, 0, 65534);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(2029439105);
                            ComposerKt.sourceInformation(composer2, "440@22606L10,440@22558L71");
                            TextKt.m2717Text4IGK_g("Enviar evaluacion", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, 6, 0, 65534);
                            composer2.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 805306422, 496);
                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), composer, 6);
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
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void EvaluateMealScreen(final String mealId, final Function0<Unit> onEvaluationSuccess, final Function0<Unit> onNavigateBack, EvaluateMealViewModel evaluateMealViewModel, Composer composer, final int i, final int i2) {
        EvaluateMealViewModel evaluateMealViewModel2;
        Object objMutableStateOf$default;
        EvaluateMealScreenKt$EvaluateMealScreen$1$1 evaluateMealScreenKt$EvaluateMealScreen$1$1;
        EvaluateMealScreenKt$EvaluateMealScreen$2$1 evaluateMealScreenKt$EvaluateMealScreen$2$1;
        boolean z;
        EvaluateMealViewModel evaluateMealViewModel3;
        Object obj;
        Intrinsics.checkNotNullParameter(mealId, "mealId");
        Intrinsics.checkNotNullParameter(onEvaluationSuccess, "onEvaluationSuccess");
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-246248433);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EvaluateMealScreen)42@1816L29,43@1875L34,45@1938L30,45@1915L53,46@2005L46,46@1973L78,81@3453L361,91@3821L18990,80@3426L19385:EvaluateMealScreen.kt#h28xtk");
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 |= 6;
        } else if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(mealId) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onEvaluationSuccess) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onNavigateBack) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                evaluateMealViewModel2 = evaluateMealViewModel;
                int i4 = composerStartRestartGroup.changedInstance(evaluateMealViewModel2) ? 2048 : 1024;
                i3 |= i4;
            } else {
                evaluateMealViewModel2 = evaluateMealViewModel;
            }
            i3 |= i4;
        } else {
            evaluateMealViewModel2 = evaluateMealViewModel;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            evaluateMealViewModel3 = evaluateMealViewModel2;
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "40@1759L15");
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            } else if ((i2 & 8) != 0) {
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
                ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) EvaluateMealViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i5 << 3) & 896) | 36936, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                evaluateMealViewModel2 = (EvaluateMealViewModel) viewModel;
                i3 &= -7169;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-246248433, i3, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen (EvaluateMealScreen.kt:41)");
            }
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(evaluateMealViewModel2.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            composerStartRestartGroup.startReplaceGroup(1195616544);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):EvaluateMealScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue;
            }
            final MutableState mutableState = (MutableState) objMutableStateOf$default;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1195618556);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):EvaluateMealScreen.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(evaluateMealViewModel2) | ((i3 & 14) == 4);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                evaluateMealScreenKt$EvaluateMealScreen$1$1 = new EvaluateMealScreenKt$EvaluateMealScreen$1$1(evaluateMealViewModel2, mealId, null);
                composerStartRestartGroup.updateRememberedValue(evaluateMealScreenKt$EvaluateMealScreen$1$1);
            } else {
                evaluateMealScreenKt$EvaluateMealScreen$1$1 = objRememberedValue2;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(mealId, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) evaluateMealScreenKt$EvaluateMealScreen$1$1, composerStartRestartGroup, i3 & 14);
            Boolean boolValueOf = Boolean.valueOf(EvaluateMealScreen$lambda$0(stateCollectAsStateWithLifecycle).getSuccess());
            composerStartRestartGroup.startReplaceGroup(1195620716);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):EvaluateMealScreen.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | ((i3 & 112) == 32);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                evaluateMealScreenKt$EvaluateMealScreen$2$1 = new EvaluateMealScreenKt$EvaluateMealScreen$2$1(onEvaluationSuccess, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(evaluateMealScreenKt$EvaluateMealScreen$2$1);
            } else {
                evaluateMealScreenKt$EvaluateMealScreen$2$1 = objRememberedValue3;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) evaluateMealScreenKt$EvaluateMealScreen$2$1, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1195623697);
            ComposerKt.sourceInformation(composerStartRestartGroup, "50@2134L29,68@3088L183,74@3301L103,52@2268L790,49@2090L1324");
            if (EvaluateMealScreen$lambda$2(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(1195624827);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):EvaluateMealScreen.kt#9igjgp");
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EvaluateMealScreenKt.EvaluateMealScreen$lambda$7$lambda$6(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue4;
                }
                composerStartRestartGroup.endReplaceGroup();
                z = true;
                AndroidAlertDialog_androidKt.m1785AlertDialogOix01E0((Function0) obj, ComposableLambdaKt.rememberComposableLambda(2034158370, true, new AnonymousClass4(evaluateMealViewModel2, mutableState), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(68171616, true, new AnonymousClass5(mutableState), composerStartRestartGroup, 54), null, ComposableSingletons$EvaluateMealScreenKt.INSTANCE.m7276getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(1414158781, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt.EvaluateMealScreen.6
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        ComposerKt.sourceInformation(composer2, "C53@2286L758:EvaluateMealScreen.kt#h28xtk");
                        if ((i6 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1414158781, i6, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen.<anonymous> (EvaluateMealScreen.kt:53)");
                        }
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                        State<EvaluateMealUiState> state = stateCollectAsStateWithLifecycle;
                        ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int i7 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
                        int i8 = (i7 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i9 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1460116946, "C54@2413L11,54@2365L77,57@2589L10,59@2716L11,55@2463L294,63@2908L10,64@2976L11,61@2778L248:EvaluateMealScreen.kt#h28xtk");
                        TextKt.m2717Text4IGK_g("Puntuacion media:", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 6, 0, 131066);
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str = String.format("%.1f / 10", Arrays.copyOf(new Object[]{Double.valueOf(EvaluateMealScreenKt.EvaluateMealScreen$lambda$0(state).getAverageScore())}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        TextKt.m2717Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineLarge(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                        TextKt.m2717Text4IGK_g("Una vez enviada no podras modificar tu evaluacion.", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 6, 0, 65530);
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
                }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 1772598, 0, 16276);
            } else {
                z = true;
            }
            composerStartRestartGroup.endReplaceGroup();
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-1926834477, z, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt.EvaluateMealScreen.7
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i6) {
                    ComposerKt.sourceInformation(composer2, "C84@3593L197,82@3467L337:EvaluateMealScreen.kt#h28xtk");
                    if ((i6 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1926834477, i6, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen.<anonymous> (EvaluateMealScreen.kt:82)");
                    }
                    Function2<Composer, Integer, Unit> function2M7277getLambda4$app_debug = ComposableSingletons$EvaluateMealScreenKt.INSTANCE.m7277getLambda4$app_debug();
                    final Function0<Unit> function0 = onNavigateBack;
                    AppBarKt.m1797TopAppBarGHTll3U(function2M7277getLambda4$app_debug, null, ComposableLambdaKt.rememberComposableLambda(266156621, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt.EvaluateMealScreen.7.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i7) {
                            ComposerKt.sourceInformation(composer3, "C85@3615L157:EvaluateMealScreen.kt#h28xtk");
                            if ((i7 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(266156621, i7, -1, "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreen.<anonymous>.<anonymous> (EvaluateMealScreen.kt:85)");
                            }
                            IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$EvaluateMealScreenKt.INSTANCE.m7278getLambda5$app_debug(), composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), null, 0.0f, null, null, null, composer2, 390, ExponentialBackoffSender.RND_MAX);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(-1964940770, z, new AnonymousClass8(stateCollectAsStateWithLifecycle, evaluateMealViewModel2, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            evaluateMealViewModel3 = evaluateMealViewModel2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final EvaluateMealViewModel evaluateMealViewModel4 = evaluateMealViewModel3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return EvaluateMealScreenKt.EvaluateMealScreen$lambda$8(mealId, onEvaluationSuccess, onNavigateBack, evaluateMealViewModel4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateMealUiState EvaluateMealScreen$lambda$0(State<EvaluateMealUiState> state) {
        return state.getValue();
    }

    private static final boolean EvaluateMealScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EvaluateMealScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EvaluateMealScreen$lambda$7$lambda$6(MutableState mutableState) {
        EvaluateMealScreen$lambda$3(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EvaluateMealScreen$lambda$8(String str, Function0 function0, Function0 function1, EvaluateMealViewModel evaluateMealViewModel, int i, int i2, Composer composer, int i3) {
        EvaluateMealScreen(str, function0, function1, evaluateMealViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
