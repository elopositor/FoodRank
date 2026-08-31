package com.foodrankchallenge.ui.screens.parameters;

import androidx.autofill.HintConstants;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.FloatingActionButtonKt;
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
import com.foodrankchallenge.domain.model.EvaluationParameter;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: ParametersScreen.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a5\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a[\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u0010\u001a]\u0010\u0011\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u000326\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00010\u0014H\u0003¢\u0006\u0002\u0010\u0019¨\u0006\u001a²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\f\u0010\u001f\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002²\u0006\f\u0010 \u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"ParametersScreen", "", "onNavigateBack", "Lkotlin/Function0;", "onPersonalize", "viewModel", "Lcom/foodrankchallenge/ui/screens/parameters/ParametersViewModel;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/foodrankchallenge/ui/screens/parameters/ParametersViewModel;Landroidx/compose/runtime/Composer;II)V", "ParameterItem", "parameter", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "onToggleActive", "onEdit", "onDelete", "onMoveUp", "onMoveDown", "(Lcom/foodrankchallenge/domain/model/EvaluationParameter;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ParameterDialog", "onDismiss", "onConfirm", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "description", "(Lcom/foodrankchallenge/domain/model/EvaluationParameter;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_debug", "uiState", "Lcom/foodrankchallenge/ui/screens/parameters/ParametersUiState;", "showAddDialog", "", "editingParam", "paramToDelete"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ParametersScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParameterDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: ParametersScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $description$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ Function2<String, String, Unit> $onConfirm;
        final /* synthetic */ EvaluationParameter $parameter;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function2<? super String, ? super String, Unit> function2, MutableState<String> mutableState, MutableState<String> mutableState2, EvaluationParameter evaluationParameter) {
            this.$onConfirm = function2;
            this.$name$delegate = mutableState;
            this.$description$delegate = mutableState2;
            this.$parameter = evaluationParameter;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function2 function2, MutableState mutableState, MutableState mutableState2) {
            function2.invoke(ParametersScreenKt.ParameterDialog$lambda$22(mutableState), ParametersScreenKt.ParameterDialog$lambda$25(mutableState2));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C261@10642L32,263@10734L55,260@10608L181:ParametersScreen.kt#hqeiif");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(819852819, i, -1, "com.foodrankchallenge.ui.screens.parameters.ParameterDialog.<anonymous> (ParametersScreen.kt:260)");
            }
            composer.startReplaceGroup(-666437013);
            ComposerKt.sourceInformation(composer, "CC(remember):ParametersScreen.kt#9igjgp");
            boolean zChanged = composer.changed(this.$onConfirm);
            final Function2<String, String, Unit> function2 = this.$onConfirm;
            final MutableState<String> mutableState = this.$name$delegate;
            final MutableState<String> mutableState2 = this.$description$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParameterDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ParametersScreenKt.AnonymousClass1.invoke$lambda$1$lambda$0(function2, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            boolean z = !StringsKt.isBlank(ParametersScreenKt.ParameterDialog$lambda$22(this.$name$delegate));
            final EvaluationParameter evaluationParameter = this.$parameter;
            ButtonKt.Button((Function0) obj, null, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(846935075, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt.ParameterDialog.1.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer composer2, int i2) {
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    ComposerKt.sourceInformation(composer2, "C263@10736L51:ParametersScreen.kt#hqeiif");
                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(846935075, i2, -1, "com.foodrankchallenge.ui.screens.parameters.ParameterDialog.<anonymous>.<anonymous> (ParametersScreen.kt:263)");
                    }
                    TextKt.m2717Text4IGK_g(evaluationParameter == null ? "Crear" : "Guardar", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 805306368, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParameterDialog$4, reason: invalid class name */
    /* JADX INFO: compiled from: ParametersScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $description$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;

        AnonymousClass4(MutableState<String> mutableState, MutableState<String> mutableState2) {
            this.$name$delegate = mutableState;
            this.$description$delegate = mutableState2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ParametersScreenKt.ParameterDialog$lambda$23(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ParametersScreenKt.ParameterDialog$lambda$26(mutableState, it);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            Object obj;
            Object obj2;
            ComposerKt.sourceInformation(composer, "C241@9768L790:ParametersScreen.kt#hqeiif");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1124756206, i, -1, "com.foodrankchallenge.ui.screens.parameters.ParameterDialog.<anonymous> (ParametersScreen.kt:241)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
            final MutableState<String> mutableState = this.$name$delegate;
            final MutableState<String> mutableState2 = this.$description$delegate;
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
            ComposerKt.sourceInformationMarkerStart(composer, -1421920771, "C244@9933L13,242@9844L340,252@10297L20,250@10201L343:ParametersScreen.kt#hqeiif");
            String strParameterDialog$lambda$22 = ParametersScreenKt.ParameterDialog$lambda$22(mutableState);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer.startReplaceGroup(-2124076233);
            ComposerKt.sourceInformation(composer, "CC(remember):ParametersScreen.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParameterDialog$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return ParametersScreenKt.AnonymousClass4.invoke$lambda$4$lambda$1$lambda$0(mutableState, (String) obj3);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(strParameterDialog$lambda$22, (Function1<? super String, Unit>) obj, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$ParametersScreenKt.INSTANCE.m7332getLambda16$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$ParametersScreenKt.INSTANCE.m7333getLambda17$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 14156208, 12582912, 0, 8257336);
            String strParameterDialog$lambda$25 = ParametersScreenKt.ParameterDialog$lambda$25(mutableState2);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer.startReplaceGroup(-2124064578);
            ComposerKt.sourceInformation(composer, "CC(remember):ParametersScreen.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj2 = new Function1() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParameterDialog$4$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return ParametersScreenKt.AnonymousClass4.invoke$lambda$4$lambda$3$lambda$2(mutableState2, (String) obj3);
                    }
                };
                composer.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue2;
            }
            composer.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(strParameterDialog$lambda$25, (Function1<? super String, Unit>) obj2, modifierFillMaxWidth$default2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$ParametersScreenKt.INSTANCE.m7334getLambda18$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$ParametersScreenKt.INSTANCE.m7335getLambda19$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 14156208, 0, 0, 8388408);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParameterItem$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ParametersScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C07811 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onDelete;
        final /* synthetic */ Function0<Unit> $onEdit;
        final /* synthetic */ Function0<Unit> $onMoveDown;
        final /* synthetic */ Function0<Unit> $onMoveUp;
        final /* synthetic */ Function0<Unit> $onToggleActive;
        final /* synthetic */ EvaluationParameter $parameter;

        C07811(EvaluationParameter evaluationParameter, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Function0<Unit> function4) {
            this.$parameter = evaluationParameter;
            this.$onToggleActive = function0;
            this.$onEdit = function1;
            this.$onDelete = function2;
            this.$onMoveUp = function3;
            this.$onMoveDown = function4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(Function0 function0, boolean z) {
            function0.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x01dc  */
        /* JADX WARN: Code duplicated, block: B:31:0x01e8  */
        /* JADX WARN: Code duplicated, block: B:32:0x01ee  */
        /* JADX WARN: Code duplicated, block: B:43:0x036d  */
        /* JADX WARN: Code duplicated, block: B:46:0x0379  */
        /* JADX WARN: Code duplicated, block: B:47:0x037f  */
        /* JADX WARN: Code duplicated, block: B:58:0x0430  */
        /* JADX WARN: Code duplicated, block: B:59:0x044d  */
        /* JADX WARN: Code duplicated, block: B:62:0x04ad  */
        /* JADX WARN: Code duplicated, block: B:69:0x0535  */
        /* JADX WARN: Code duplicated, block: B:72:0x05a6  */
        /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
        public final void invoke(ColumnScope Card, Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            CompositionLocalMap compositionLocalMap;
            int currentCompositeKeyHash;
            Function0<ComposeUiNode> constructor;
            Function0<ComposeUiNode> function1;
            Composer composerM3677constructorimpl;
            int currentCompositeKeyHash2;
            Function0<ComposeUiNode> constructor2;
            Function0<ComposeUiNode> function2;
            Composer composerM3677constructorimpl2;
            long j;
            boolean zChanged;
            Object obj;
            Intrinsics.checkNotNullParameter(Card, "$this$Card");
            ComposerKt.sourceInformation(composer, "C172@7158L2107:ParametersScreen.kt#hqeiif");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1450751994, i, -1, "com.foodrankchallenge.ui.screens.parameters.ParameterItem.<anonymous> (ParametersScreen.kt:172)");
            }
            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(12));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            EvaluationParameter evaluationParameter = this.$parameter;
            final Function0<Unit> function3 = this.$onToggleActive;
            Function0<Unit> function4 = this.$onEdit;
            Function0<Unit> function5 = this.$onDelete;
            Function0<Unit> function6 = this.$onMoveUp;
            Function0<Unit> function7 = this.$onMoveDown;
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684padding3ABfNKs);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i2 = ((((390 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3677constructorimpl3.getInserting()) {
                compositionLocalMap = currentCompositionLocalMap;
                if (!Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = (i2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i4 = ((390 >> 6) & 112) | 6;
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -847257548, "C177@7341L510,188@7865L28,190@7907L742,210@8789L20,208@8701L122,214@8859L177,220@9074L181:ParametersScreen.kt#hqeiif");
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i5 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function1 = constructor;
                    composer.createNode(function1);
                } else {
                    function1 = constructor;
                    composer.useNode();
                }
                composerM3677constructorimpl = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = (i5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i7 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -647440456, "C178@7366L225,182@7608L229:ParametersScreen.kt#hqeiif");
                IconButtonKt.IconButton(function6, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(32)), false, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7327getLambda11$app_debug(), composer, 196656, 28);
                IconButtonKt.IconButton(function7, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(32)), false, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7328getLambda12$app_debug(), composer, 196656, 28);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer, 6);
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i8 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
                composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash3);
                }
                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = (i8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i10 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -646841040, "C193@8055L10,191@7964L350:ParametersScreen.kt#hqeiif");
                String name = evaluationParameter.getName();
                TextStyle titleMedium = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium();
                FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
                if (evaluationParameter.isActive()) {
                    composer.startReplaceGroup(-990689923);
                    ComposerKt.sourceInformation(composer, "195@8199L11");
                    long onSurface = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface();
                    composer.endReplaceGroup();
                    j = onSurface;
                } else {
                    composer.startReplaceGroup(-990687708);
                    ComposerKt.sourceInformation(composer, "196@8268L11");
                    long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant();
                    composer.endReplaceGroup();
                    j = onSurfaceVariant;
                }
                TextKt.m2717Text4IGK_g(name, (Modifier) null, j, 0L, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, titleMedium, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                composer.startReplaceGroup(-990685788);
                ComposerKt.sourceInformation(composer, "201@8499L10,202@8567L11,199@8393L224");
                if (!StringsKt.isBlank(evaluationParameter.getDescription())) {
                    TextKt.m2717Text4IGK_g(evaluationParameter.getDescription(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                boolean zIsActive = evaluationParameter.isActive();
                composer.startReplaceGroup(-304381111);
                ComposerKt.sourceInformation(composer, "CC(remember):ParametersScreen.kt#9igjgp");
                zChanged = composer.changed(function3);
                Object objRememberedValue = composer.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParameterItem$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ParametersScreenKt.C07811.invoke$lambda$4$lambda$3$lambda$2(function3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composer.endReplaceGroup();
                SwitchKt.Switch(zIsActive, (Function1) obj, null, null, false, null, null, composer, 0, 124);
                IconButtonKt.IconButton(function4, null, false, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7329getLambda13$app_debug(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                IconButtonKt.IconButton(function5, null, false, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7330getLambda14$app_debug(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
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
            compositionLocalMap = currentCompositionLocalMap;
            composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash);
            Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i12 = ((390 >> 6) & 112) | 6;
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -847257548, "C177@7341L510,188@7865L28,190@7907L742,210@8789L20,208@8701L122,214@8859L177,220@9074L181:ParametersScreen.kt#hqeiif");
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, companion2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i13 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function1 = constructor;
                composer.createNode(function1);
            } else {
                function1 = constructor;
                composer.useNode();
            }
            composerM3677constructorimpl = Updater.m3677constructorimpl(composer);
            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3677constructorimpl.getInserting()) {
            }
            composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash4);
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = (i13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            int i15 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -647440456, "C178@7366L225,182@7608L229:ParametersScreen.kt#hqeiif");
            IconButtonKt.IconButton(function6, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(32)), false, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7327getLambda11$app_debug(), composer, 196656, 28);
            IconButtonKt.IconButton(function7, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(32)), false, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7328getLambda12$app_debug(), composer, 196656, 28);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer, 6);
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default2);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i16 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer);
            Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3677constructorimpl2.getInserting()) {
            }
            composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash5);
            Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            int i17 = (i16 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i18 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -646841040, "C193@8055L10,191@7964L350:ParametersScreen.kt#hqeiif");
            String name2 = evaluationParameter.getName();
            TextStyle titleMedium2 = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium();
            FontWeight semiBold2 = FontWeight.INSTANCE.getSemiBold();
            if (evaluationParameter.isActive()) {
                composer.startReplaceGroup(-990689923);
                ComposerKt.sourceInformation(composer, "195@8199L11");
                long onSurface2 = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface();
                composer.endReplaceGroup();
                j = onSurface2;
            } else {
                composer.startReplaceGroup(-990687708);
                ComposerKt.sourceInformation(composer, "196@8268L11");
                long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant();
                composer.endReplaceGroup();
                j = onSurfaceVariant2;
            }
            TextKt.m2717Text4IGK_g(name2, (Modifier) null, j, 0L, (FontStyle) null, semiBold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, titleMedium2, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
            composer.startReplaceGroup(-990685788);
            ComposerKt.sourceInformation(composer, "201@8499L10,202@8567L11,199@8393L224");
            if (!StringsKt.isBlank(evaluationParameter.getDescription())) {
                TextKt.m2717Text4IGK_g(evaluationParameter.getDescription(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean zIsActive2 = evaluationParameter.isActive();
            composer.startReplaceGroup(-304381111);
            ComposerKt.sourceInformation(composer, "CC(remember):ParametersScreen.kt#9igjgp");
            zChanged = composer.changed(function3);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParameterItem$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ParametersScreenKt.C07811.invoke$lambda$4$lambda$3$lambda$2(function3, ((Boolean) obj2).booleanValue());
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParameterItem$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ParametersScreenKt.C07811.invoke$lambda$4$lambda$3$lambda$2(function3, ((Boolean) obj2).booleanValue());
                    }
                };
                composer.updateRememberedValue(obj);
            }
            composer.endReplaceGroup();
            SwitchKt.Switch(zIsActive2, (Function1) obj, null, null, false, null, null, composer, 0, 124);
            IconButtonKt.IconButton(function4, null, false, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7329getLambda13$app_debug(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            IconButtonKt.IconButton(function5, null, false, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7330getLambda14$app_debug(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: ParametersScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showAddDialog$delegate;

        AnonymousClass7(MutableState<Boolean> mutableState) {
            this.$showAddDialog$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            ParametersScreenKt.ParametersScreen$lambda$5(mutableState, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C77@3062L24,77@3031L151:ParametersScreen.kt#hqeiif");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1200554912, i, -1, "com.foodrankchallenge.ui.screens.parameters.ParametersScreen.<anonymous> (ParametersScreen.kt:77)");
            }
            composer.startReplaceGroup(-1877937358);
            ComposerKt.sourceInformation(composer, "CC(remember):ParametersScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showAddDialog$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ParametersScreenKt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            FloatingActionButtonKt.m2149FloatingActionButtonXz6DiA((Function0) obj, null, null, 0L, 0L, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7341getLambda7$app_debug(), composer, 12582918, WebSocketProtocol.PAYLOAD_SHORT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$8, reason: invalid class name */
    /* JADX INFO: compiled from: ParametersScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass8 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<EvaluationParameter> $editingParam$delegate;
        final /* synthetic */ Function0<Unit> $onPersonalize;
        final /* synthetic */ MutableState<String> $paramToDelete$delegate;
        final /* synthetic */ State<ParametersUiState> $uiState$delegate;
        final /* synthetic */ ParametersViewModel $viewModel;

        AnonymousClass8(Function0<Unit> function0, State<ParametersUiState> state, ParametersViewModel parametersViewModel, MutableState<EvaluationParameter> mutableState, MutableState<String> mutableState2) {
            this.$onPersonalize = function0;
            this.$uiState$delegate = state;
            this.$viewModel = parametersViewModel;
            this.$editingParam$delegate = mutableState;
            this.$paramToDelete$delegate = mutableState2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9$lambda$8(State state, final ParametersViewModel parametersViewModel, final MutableState mutableState, final MutableState mutableState2, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            final List<EvaluationParameter> parameters = ParametersScreenKt.ParametersScreen$lambda$2(state).getParameters();
            final Function1 function1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$8$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ParametersScreenKt.AnonymousClass8.invoke$lambda$10$lambda$9$lambda$8$lambda$1((EvaluationParameter) obj);
                }
            };
            final ParametersScreenKt$ParametersScreen$8$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$1 parametersScreenKt$ParametersScreen$8$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$8$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((EvaluationParameter) obj);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(EvaluationParameter evaluationParameter) {
                    return null;
                }
            };
            LazyColumn.items(parameters.size(), new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$8$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$2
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
            }, new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$8$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(int i) {
                    return parametersScreenKt$ParametersScreen$8$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$1.invoke(parameters.get(i));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }
            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$8$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$4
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
                    Object obj4;
                    Object obj5;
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
                    composer.startReplaceGroup(-71560873);
                    ComposerKt.sourceInformation(composer, "C*142@6196L33,143@6268L24,144@6333L28,145@6402L27,146@6472L29,140@6089L438:ParametersScreen.kt#hqeiif");
                    composer.startReplaceGroup(-695042057);
                    ComposerKt.sourceInformation(composer, "CC(remember):ParametersScreen.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(parametersViewModel) | ((((i4 & 112) ^ 48) > 32 && composer.changed(evaluationParameter)) || (i4 & 48) == 32);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        final ParametersViewModel parametersViewModel2 = parametersViewModel;
                        obj = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$8$1$2$1$2$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                parametersViewModel2.toggleActive(evaluationParameter);
                            }
                        };
                        composer.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue;
                    }
                    Function0 function0 = (Function0) obj;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-695039762);
                    ComposerKt.sourceInformation(composer, "CC(remember):ParametersScreen.kt#9igjgp");
                    boolean z = (((i4 & 112) ^ 48) > 32 && composer.changed(evaluationParameter)) || (i4 & 48) == 32;
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (z || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState3 = mutableState;
                        obj2 = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$8$1$2$1$2$2$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                mutableState3.setValue(evaluationParameter);
                            }
                        };
                        composer.updateRememberedValue(obj2);
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    Function0 function2 = (Function0) obj2;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-695037678);
                    ComposerKt.sourceInformation(composer, "CC(remember):ParametersScreen.kt#9igjgp");
                    boolean z2 = (((i4 & 112) ^ 48) > 32 && composer.changed(evaluationParameter)) || (i4 & 48) == 32;
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (z2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState4 = mutableState2;
                        obj3 = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$8$1$2$1$2$3$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                mutableState4.setValue(evaluationParameter.getId());
                            }
                        };
                        composer.updateRememberedValue(obj3);
                    } else {
                        obj3 = objRememberedValue3;
                    }
                    Function0 function3 = (Function0) obj3;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-695035471);
                    ComposerKt.sourceInformation(composer, "CC(remember):ParametersScreen.kt#9igjgp");
                    boolean zChangedInstance2 = composer.changedInstance(parametersViewModel) | ((((i4 & 112) ^ 48) > 32 && composer.changed(evaluationParameter)) || (i4 & 48) == 32);
                    Object objRememberedValue4 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        final ParametersViewModel parametersViewModel3 = parametersViewModel;
                        obj4 = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$8$1$2$1$2$4$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                parametersViewModel3.moveUp(evaluationParameter);
                            }
                        };
                        composer.updateRememberedValue(obj4);
                    } else {
                        obj4 = objRememberedValue4;
                    }
                    Function0 function4 = (Function0) obj4;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-695033229);
                    ComposerKt.sourceInformation(composer, "CC(remember):ParametersScreen.kt#9igjgp");
                    boolean zChangedInstance3 = composer.changedInstance(parametersViewModel) | ((((i4 & 112) ^ 48) > 32 && composer.changed(evaluationParameter)) || (i4 & 48) == 32);
                    Object objRememberedValue5 = composer.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        final ParametersViewModel parametersViewModel4 = parametersViewModel;
                        obj5 = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$8$1$2$1$2$5$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                parametersViewModel4.moveDown(evaluationParameter);
                            }
                        };
                        composer.updateRememberedValue(obj5);
                    } else {
                        obj5 = objRememberedValue5;
                    }
                    composer.endReplaceGroup();
                    ParametersScreenKt.ParameterItem(evaluationParameter, function0, function2, function3, function4, (Function0) obj5, composer, (i4 >> 3) & 14);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7326getLambda10$app_debug(), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$10$lambda$9$lambda$8$lambda$1(EvaluationParameter it) {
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
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation(composer, "C91@3500L3151:ParametersScreen.kt#hqeiif");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= composer.changed(padding) ? 4 : 2;
            }
            if ((i2 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1531015128, i2, -1, "com.foodrankchallenge.ui.screens.parameters.ParametersScreen.<anonymous> (ParametersScreen.kt:91)");
            }
            Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
            Function0<Unit> function2 = this.$onPersonalize;
            final State<ParametersUiState> state = this.$uiState$delegate;
            final ParametersViewModel parametersViewModel = this.$viewModel;
            final MutableState<EvaluationParameter> mutableState = this.$editingParam$delegate;
            final MutableState<String> mutableState2 = this.$paramToDelete$delegate;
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
            ComposerKt.sourceInformationMarkerStart(composer, 2132609750, "C95@3796L11,95@3754L72,93@3613L1292,120@5134L11,120@5092L71,118@4951L625:ParametersScreen.kt#hqeiif");
            CardKt.Card(function2, PaddingKt.m685paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(16), Dp.m6666constructorimpl(8)), false, null, CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getTertiaryContainer(), 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14), null, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7342getLambda8$app_debug(), composer, 100663344, 236);
            CardKt.Card(PaddingKt.m685paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(16), Dp.m6666constructorimpl(4)), null, CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer(), 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14), null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7343getLambda9$app_debug(), composer, 196614, 26);
            if (ParametersScreenKt.ParametersScreen$lambda$2(state).isLoading()) {
                composer.startReplaceGroup(2134504965);
                ComposerKt.sourceInformation(composer, "131@5631L132");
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
                ComposerKt.sourceInformationMarkerStart(composer, 1330382768, "C132@5718L27:ParametersScreen.kt#hqeiif");
                ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(2134695119);
                ComposerKt.sourceInformation(composer, "138@5989L638,135@5801L826");
                PaddingValues paddingValuesM678PaddingValuesYgX7TsA = PaddingKt.m678PaddingValuesYgX7TsA(Dp.m6666constructorimpl(16), Dp.m6666constructorimpl(8));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                composer.startReplaceGroup(-1870795145);
                ComposerKt.sourceInformation(composer, "CC(remember):ParametersScreen.kt#9igjgp");
                boolean zChanged = composer.changed(state) | composer.changedInstance(parametersViewModel);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$ParametersScreen$8$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ParametersScreenKt.AnonymousClass8.invoke$lambda$10$lambda$9$lambda$8(state, parametersViewModel, mutableState, mutableState2, (LazyListScope) obj2);
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composer.endReplaceGroup();
                LazyDslKt.LazyColumn(null, null, paddingValuesM678PaddingValuesYgX7TsA, false, horizontalOrVerticalM564spacedBy0680j_4, null, null, false, (Function1) obj, composer, 24960, 235);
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

    private static final void ParameterDialog(final EvaluationParameter evaluationParameter, final Function0<Unit> function0, final Function2<? super String, ? super String, Unit> function2, Composer composer, final int i) {
        Object objMutableStateOf$default;
        Object objMutableStateOf$default2;
        Composer composer2;
        String description;
        String name;
        Composer composerStartRestartGroup = composer.startRestartGroup(-974040741);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ParameterDialog)P(2,1)234@9459L50,235@9533L57,259@10594L205,265@10825L76,239@9663L74,240@9754L814,237@9596L1311:ParametersScreen.kt#hqeiif");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changed(evaluationParameter) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-974040741, i3, -1, "com.foodrankchallenge.ui.screens.parameters.ParameterDialog (ParametersScreen.kt:233)");
            }
            composerStartRestartGroup.startReplaceGroup(-2033396066);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ParametersScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            String str = "";
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default((evaluationParameter == null || (name = evaluationParameter.getName()) == null) ? "" : name, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue;
            }
            MutableState mutableState = (MutableState) objMutableStateOf$default;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-2033393691);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ParametersScreen.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                if (evaluationParameter != null && (description = evaluationParameter.getDescription()) != null) {
                    str = description;
                }
                objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default2);
            } else {
                objMutableStateOf$default2 = objRememberedValue2;
            }
            MutableState mutableState2 = (MutableState) objMutableStateOf$default2;
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            AndroidAlertDialog_androidKt.m1785AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(819852819, true, new AnonymousClass1(function2, mutableState, mutableState2, evaluationParameter), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1800807633, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt.ParameterDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    ComposerKt.sourceInformation(composer3, "C266@10839L52:ParametersScreen.kt#hqeiif");
                    if ((i4 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1800807633, i4, -1, "com.foodrankchallenge.ui.screens.parameters.ParameterDialog.<anonymous> (ParametersScreen.kt:266)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7331getLambda15$app_debug(), composer3, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1513204849, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt.ParameterDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    ComposerKt.sourceInformation(composer3, "C239@9665L70:ParametersScreen.kt#hqeiif");
                    if ((i4 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1513204849, i4, -1, "com.foodrankchallenge.ui.screens.parameters.ParameterDialog.<anonymous> (ParametersScreen.kt:239)");
                    }
                    TextKt.m2717Text4IGK_g(evaluationParameter == null ? "Nuevo parámetro" : "Editar parámetro", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1124756206, true, new AnonymousClass4(mutableState, mutableState2), composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, ((i3 >> 3) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ParametersScreenKt.ParameterDialog$lambda$27(evaluationParameter, function0, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ParameterDialog$lambda$22(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ParameterDialog$lambda$23(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ParameterDialog$lambda$25(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ParameterDialog$lambda$26(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ParameterDialog$lambda$27(EvaluationParameter evaluationParameter, Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        ParameterDialog(evaluationParameter, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ParameterItem(final EvaluationParameter evaluationParameter, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, Composer composer, final int i) {
        long surfaceVariant;
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(143429512);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ParameterItem)P(5,4,1!1,3)167@6959L182,171@7148L2123,165@6879L2392:ParametersScreen.kt#hqeiif");
        int i3 = i;
        if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(evaluationParameter) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function4) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            i2 = i3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(143429512, i3, -1, "com.foodrankchallenge.ui.screens.parameters.ParameterItem (ParametersScreen.kt:164)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            CardDefaults cardDefaults = CardDefaults.INSTANCE;
            if (evaluationParameter.isActive()) {
                composerStartRestartGroup.startReplaceGroup(678904158);
                ComposerKt.sourceInformation(composerStartRestartGroup, "168@7038L11");
                surfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurface();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(678906309);
                ComposerKt.sourceInformation(composerStartRestartGroup, "169@7105L11");
                surfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurfaceVariant();
                composerStartRestartGroup.endReplaceGroup();
            }
            i2 = i3;
            CardKt.Card(modifierFillMaxWidth$default, null, cardDefaults.m1853cardColorsro_MJ88(surfaceVariant, 0L, 0L, 0L, composerStartRestartGroup, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(1450751994, true, new C07811(evaluationParameter, function0, function1, function2, function3, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 26);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ParametersScreenKt.ParameterItem$lambda$20(evaluationParameter, function0, function1, function2, function3, function4, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ParameterItem$lambda$20(EvaluationParameter evaluationParameter, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i, Composer composer, int i2) {
        ParameterItem(evaluationParameter, function0, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ParametersScreen(final Function0<Unit> onNavigateBack, Function0<Unit> function0, ParametersViewModel parametersViewModel, Composer composer, final int i, final int i2) {
        Function0<Unit> function1;
        ParametersViewModel parametersViewModel2;
        Function0<Unit> function2;
        final ParametersViewModel parametersViewModel3;
        Object obj;
        Object objMutableStateOf$default;
        Object objMutableStateOf$default2;
        Object objMutableStateOf$default3;
        Object obj2;
        final MutableState mutableState;
        Object obj3;
        Object obj4;
        Function0<Unit> function3;
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-322497913);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ParametersScreen)25@997L29,26@1052L34,27@1111L55,28@1192L42,66@2613L371,81@3217L255,76@3017L175,90@3479L3178,65@2586L4071:ParametersScreen.kt#hqeiif");
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 |= 6;
        } else if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onNavigateBack) ? 4 : 2;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
            function1 = function0;
        } else if ((i & 48) == 0) {
            function1 = function0;
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                parametersViewModel2 = parametersViewModel;
                int i5 = composerStartRestartGroup.changedInstance(parametersViewModel2) ? 256 : 128;
                i3 |= i5;
            } else {
                parametersViewModel2 = parametersViewModel;
            }
            i3 |= i5;
        } else {
            parametersViewModel2 = parametersViewModel;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            function3 = function1;
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "22@899L2,23@940L15");
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(284365629);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ParametersScreen.kt#9igjgp");
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue;
                    }
                    function2 = (Function0) obj;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function2 = function1;
                }
                if ((i2 & 4) != 0) {
                    composerStartRestartGroup.startReplaceableGroup(1890788296);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(hiltViewModel)P(1)*45@1969L7,50@2112L47,51@2171L54:HiltViewModel.kt#9mcars");
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composerStartRestartGroup, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    ViewModelProvider.Factory factoryCreateHiltViewModelFactory = HiltViewModelKt.createHiltViewModelFactory(current, composerStartRestartGroup, 0 & 14);
                    int i6 = (0 & 14) | (0 & 112);
                    composerStartRestartGroup.startReplaceableGroup(1729797275);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(viewModel)P(3,2,1)*80@3834L7,90@4209L68:ViewModel.kt#3tja67");
                    ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) ParametersViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i6 << 3) & 896) | 36936, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    parametersViewModel3 = (ParametersViewModel) viewModel;
                    i3 &= -897;
                } else {
                    parametersViewModel3 = parametersViewModel;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                function2 = function1;
                parametersViewModel3 = parametersViewModel2;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-322497913, i3, -1, "com.foodrankchallenge.ui.screens.parameters.ParametersScreen (ParametersScreen.kt:24)");
            }
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(parametersViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            composerStartRestartGroup.startReplaceGroup(284370557);
            ComposerKt.sourceInformation(composerStartRestartGroup, r14);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue2;
            }
            final MutableState mutableState2 = (MutableState) objMutableStateOf$default;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(284372466);
            ComposerKt.sourceInformation(composerStartRestartGroup, r14);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default2);
            } else {
                objMutableStateOf$default2 = objRememberedValue3;
            }
            MutableState mutableState3 = (MutableState) objMutableStateOf$default2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(284375045);
            ComposerKt.sourceInformation(composerStartRestartGroup, r14);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default3);
            } else {
                objMutableStateOf$default3 = objRememberedValue4;
            }
            final MutableState mutableState4 = (MutableState) objMutableStateOf$default3;
            composerStartRestartGroup.endReplaceGroup();
            String strParametersScreen$lambda$10 = ParametersScreen$lambda$10(mutableState4);
            composerStartRestartGroup.startReplaceGroup(284379112);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*33@1364L24,36@1536L272,42@1838L99,32@1320L627");
            if (strParametersScreen$lambda$10 != null) {
                composerStartRestartGroup.startReplaceGroup(-1877991694);
                ComposerKt.sourceInformation(composerStartRestartGroup, r14);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ParametersScreenKt.ParametersScreen$lambda$14$lambda$13$lambda$12(mutableState4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue5;
                }
                composerStartRestartGroup.endReplaceGroup();
                AndroidAlertDialog_androidKt.m1785AlertDialogOix01E0((Function0) obj2, ComposableLambdaKt.rememberComposableLambda(-2064414083, true, new ParametersScreenKt$ParametersScreen$2$2(parametersViewModel3, strParametersScreen$lambda$10, mutableState4), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(156532411, true, new ParametersScreenKt$ParametersScreen$2$3(mutableState4), composerStartRestartGroup, 54), null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7337getLambda3$app_debug(), ComposableSingletons$ParametersScreenKt.INSTANCE.m7338getLambda4$app_debug(), null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 1772598, 0, 16276);
                Unit unit = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(284401160);
            ComposerKt.sourceInformation(composerStartRestartGroup, "52@2123L46,53@2195L369,50@2044L530");
            if (ParametersScreen$lambda$4(mutableState2) || ParametersScreen$lambda$7(mutableState3) != null) {
                EvaluationParameter evaluationParameterParametersScreen$lambda$7 = ParametersScreen$lambda$7(mutableState3);
                composerStartRestartGroup.startReplaceGroup(284404841);
                ComposerKt.sourceInformation(composerStartRestartGroup, r14);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState3;
                    obj3 = new Function0() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ParametersScreenKt.ParametersScreen$lambda$16$lambda$15(mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj3);
                } else {
                    mutableState = mutableState3;
                    obj3 = objRememberedValue6;
                }
                Function0 function4 = (Function0) obj3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(284407468);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ParametersScreen.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(parametersViewModel3);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    obj4 = new Function2() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj5, Object obj6) {
                            return ParametersScreenKt.ParametersScreen$lambda$18$lambda$17(parametersViewModel3, mutableState, mutableState2, (String) obj5, (String) obj6);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj4);
                } else {
                    obj4 = objRememberedValue7;
                }
                composerStartRestartGroup.endReplaceGroup();
                ParameterDialog(evaluationParameterParametersScreen$lambda$7, function4, (Function2) obj4, composerStartRestartGroup, 48);
            } else {
                mutableState = mutableState3;
            }
            composerStartRestartGroup.endReplaceGroup();
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(2117458499, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt.ParametersScreen.5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i7) {
                    ComposerKt.sourceInformation(composer2, "C69@2763L197,67@2627L347:ParametersScreen.kt#hqeiif");
                    if ((i7 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2117458499, i7, -1, "com.foodrankchallenge.ui.screens.parameters.ParametersScreen.<anonymous> (ParametersScreen.kt:67)");
                    }
                    Function2<Composer, Integer, Unit> function2M7339getLambda5$app_debug = ComposableSingletons$ParametersScreenKt.INSTANCE.m7339getLambda5$app_debug();
                    final Function0<Unit> function5 = onNavigateBack;
                    AppBarKt.m1797TopAppBarGHTll3U(function2M7339getLambda5$app_debug, null, ComposableLambdaKt.rememberComposableLambda(-598024439, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt.ParametersScreen.5.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i8) {
                            ComposerKt.sourceInformation(composer3, "C70@2785L157:ParametersScreen.kt#hqeiif");
                            if ((i8 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-598024439, i8, -1, "com.foodrankchallenge.ui.screens.parameters.ParametersScreen.<anonymous>.<anonymous> (ParametersScreen.kt:70)");
                            }
                            IconButtonKt.IconButton(function5, null, false, null, null, ComposableSingletons$ParametersScreenKt.INSTANCE.m7340getLambda6$app_debug(), composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), null, 0.0f, null, null, null, composer2, 390, ExponentialBackoffSender.RND_MAX);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1506189441, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt.ParametersScreen.6
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i7) {
                    Object obj5;
                    ComposerKt.sourceInformation(composer2, "C*84@3332L116,84@3313L135:ParametersScreen.kt#hqeiif");
                    if ((i7 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1506189441, i7, -1, "com.foodrankchallenge.ui.screens.parameters.ParametersScreen.<anonymous> (ParametersScreen.kt:83)");
                    }
                    String successMessage = ParametersScreenKt.ParametersScreen$lambda$2(stateCollectAsStateWithLifecycle).getSuccessMessage();
                    if (successMessage != null) {
                        ParametersViewModel parametersViewModel4 = parametersViewModel3;
                        composer2.startReplaceGroup(-1870880691);
                        ComposerKt.sourceInformation(composer2, "CC(remember):ParametersScreen.kt#9igjgp");
                        boolean zChangedInstance2 = composer2.changedInstance(parametersViewModel4);
                        Object objRememberedValue8 = composer2.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            obj5 = (Function2) new ParametersScreenKt$ParametersScreen$6$1$1$1(parametersViewModel4, null);
                            composer2.updateRememberedValue(obj5);
                        } else {
                            obj5 = objRememberedValue8;
                        }
                        composer2.endReplaceGroup();
                        EffectsKt.LaunchedEffect(successMessage, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj5, composer2, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1200554912, true, new AnonymousClass7(mutableState2), composerStartRestartGroup, 54), 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1531015128, true, new AnonymousClass8(function2, stateCollectAsStateWithLifecycle, parametersViewModel3, mutableState, mutableState4), composerStartRestartGroup, 54), composerStartRestartGroup, 805334064, 485);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = function2;
            parametersViewModel2 = parametersViewModel3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function5 = function3;
            final ParametersViewModel parametersViewModel4 = parametersViewModel2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj5, Object obj6) {
                    return ParametersScreenKt.ParametersScreen$lambda$19(onNavigateBack, function5, parametersViewModel4, i, i2, (Composer) obj5, ((Integer) obj6).intValue());
                }
            });
        }
    }

    private static final String ParametersScreen$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ParametersScreen$lambda$14$lambda$13$lambda$12(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ParametersScreen$lambda$16$lambda$15(MutableState mutableState, MutableState mutableState2) {
        ParametersScreen$lambda$5(mutableState, false);
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ParametersScreen$lambda$18$lambda$17(ParametersViewModel parametersViewModel, MutableState mutableState, MutableState mutableState2, String name, String description) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        if (ParametersScreen$lambda$7(mutableState) != null) {
            EvaluationParameter evaluationParameterParametersScreen$lambda$7 = ParametersScreen$lambda$7(mutableState);
            Intrinsics.checkNotNull(evaluationParameterParametersScreen$lambda$7);
            parametersViewModel.updateParameter(EvaluationParameter.copy$default(evaluationParameterParametersScreen$lambda$7, null, name, description, false, 0, 0.0f, 57, null));
        } else {
            parametersViewModel.createParameter(name, description);
        }
        ParametersScreen$lambda$5(mutableState2, false);
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ParametersScreen$lambda$19(Function0 function0, Function0 function1, ParametersViewModel parametersViewModel, int i, int i2, Composer composer, int i3) {
        ParametersScreen(function0, function1, parametersViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersUiState ParametersScreen$lambda$2(State<ParametersUiState> state) {
        return state.getValue();
    }

    private static final boolean ParametersScreen$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ParametersScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final EvaluationParameter ParametersScreen$lambda$7(MutableState<EvaluationParameter> mutableState) {
        return mutableState.getValue();
    }
}
