package com.foodrankchallenge.ui.screens.mealdetail;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ExpandLessKt;
import androidx.compose.material.icons.filled.ExpandMoreKt;
import androidx.compose.material.icons.filled.PeopleKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.ui.graphics.vector.ImageVector;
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
import com.foodrankchallenge.domain.model.AiEvaluation;
import com.foodrankchallenge.domain.model.DigestiveIndices;
import com.foodrankchallenge.domain.model.Evaluation;
import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.domain.model.MealDigestiveData;
import com.foodrankchallenge.ui.components.MealCardKt;
import com.foodrankchallenge.ui.theme.ColorKt;
import com.google.firebase.messaging.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MealDetailScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aW\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001aO\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0018\u001a#\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010H\u0003¢\u0006\u0002\u0010\u001b\u001aE\u0010\u001c\u001a\u00020\u00012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\"\u001a)\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020%2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010(¨\u0006)²\u0006\n\u0010*\u001a\u00020+X\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"MealDetailScreen", "", "mealId", "", "onNavigateBack", "Lkotlin/Function0;", "onEvaluate", "Lkotlin/Function1;", "onAuthorClick", "viewModel", "Lcom/foodrankchallenge/ui/screens/mealdetail/MealDetailViewModel;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/foodrankchallenge/ui/screens/mealdetail/MealDetailViewModel;Landroidx/compose/runtime/Composer;II)V", "HumanScoreCard", "meal", "Lcom/foodrankchallenge/domain/model/Meal;", "evaluations", "", "Lcom/foodrankchallenge/domain/model/Evaluation;", "parameters", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "showEvaluations", "", "isEvaluationsLoading", "onToggle", "(Lcom/foodrankchallenge/domain/model/Meal;Ljava/util/List;Ljava/util/List;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "EvaluationDetailItem", "evaluation", "(Lcom/foodrankchallenge/domain/model/Evaluation;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "AiEvaluationCard", "aiEvaluation", "Lcom/foodrankchallenge/domain/model/AiEvaluation;", "isLoading", "aiError", "onRetry", "(Lcom/foodrankchallenge/domain/model/AiEvaluation;ZLjava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "MealDigestiveCard", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lcom/foodrankchallenge/domain/model/MealDigestiveData;", "onUpdatePerceivedDigestion", "", "(Lcom/foodrankchallenge/domain/model/MealDigestiveData;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_debug", "uiState", "Lcom/foodrankchallenge/ui/screens/mealdetail/MealDetailUiState;", "showDeleteDialog", "expanded"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MealDetailScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$AiEvaluationCard$1, reason: invalid class name */
    /* JADX INFO: compiled from: MealDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $aiError;
        final /* synthetic */ AiEvaluation $aiEvaluation;
        final /* synthetic */ MutableState<Boolean> $expanded$delegate;
        final /* synthetic */ boolean $isLoading;
        final /* synthetic */ Function0<Unit> $onRetry;
        final /* synthetic */ List<EvaluationParameter> $parameters;

        AnonymousClass1(boolean z, AiEvaluation aiEvaluation, Function0<Unit> function0, MutableState<Boolean> mutableState, String str, List<EvaluationParameter> list) {
            this.$isLoading = z;
            this.$aiEvaluation = aiEvaluation;
            this.$onRetry = function0;
            this.$expanded$delegate = mutableState;
            this.$aiError = str;
            this.$parameters = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$3$lambda$2$lambda$1(MutableState mutableState) {
            MealDetailScreenKt.AiEvaluationCard$lambda$20(mutableState, !MealDetailScreenKt.AiEvaluationCard$lambda$19(mutableState));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:102:0x086b  */
        /* JADX WARN: Code duplicated, block: B:106:0x0881 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:110:0x08d3  */
        /* JADX WARN: Code duplicated, block: B:111:0x08d6  */
        /* JADX WARN: Code duplicated, block: B:114:0x093b  */
        /* JADX WARN: Code duplicated, block: B:116:0x09ad  */
        /* JADX WARN: Code duplicated, block: B:118:0x09b3  */
        /* JADX WARN: Code duplicated, block: B:119:0x0a28  */
        /* JADX WARN: Code duplicated, block: B:122:0x0a7d  */
        /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:43:0x0348  */
        /* JADX WARN: Code duplicated, block: B:46:0x0354  */
        /* JADX WARN: Code duplicated, block: B:47:0x035a  */
        /* JADX WARN: Code duplicated, block: B:50:0x038d  */
        /* JADX WARN: Code duplicated, block: B:53:0x03a0  */
        /* JADX WARN: Code duplicated, block: B:54:0x03a3  */
        /* JADX WARN: Code duplicated, block: B:58:0x04c8 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:62:0x04e9  */
        /* JADX WARN: Code duplicated, block: B:63:0x0534  */
        /* JADX WARN: Code duplicated, block: B:66:0x0566 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:72:0x05d0  */
        /* JADX WARN: Code duplicated, block: B:75:0x05ef  */
        /* JADX WARN: Code duplicated, block: B:77:0x0666  */
        /* JADX WARN: Code duplicated, block: B:80:0x0672  */
        /* JADX WARN: Code duplicated, block: B:81:0x0676  */
        /* JADX WARN: Code duplicated, block: B:84:0x06a4  */
        /* JADX WARN: Code duplicated, block: B:88:0x06ba A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:91:0x07b1  */
        /* JADX WARN: Code duplicated, block: B:93:0x07be  */
        /* JADX WARN: Code duplicated, block: B:95:0x082d  */
        /* JADX WARN: Code duplicated, block: B:98:0x0839  */
        /* JADX WARN: Code duplicated, block: B:99:0x083d  */
        public final void invoke(ColumnScope Card, Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            CompositionLocalMap compositionLocalMap;
            int currentCompositeKeyHash;
            Function0<ComposeUiNode> constructor;
            Function0<ComposeUiNode> function2;
            Composer composerM3677constructorimpl;
            String str;
            Composer composer2;
            int i2;
            final MutableState<Boolean> mutableState;
            int i3;
            Composer composer3;
            String str2;
            int currentCompositeKeyHash2;
            Function0<ComposeUiNode> constructor2;
            Composer composerM3677constructorimpl2;
            String str3;
            int currentCompositeKeyHash3;
            Function0<ComposeUiNode> constructor3;
            Composer composerM3677constructorimpl3;
            Object obj;
            Intrinsics.checkNotNullParameter(Card, "$this$Card");
            ComposerKt.sourceInformation(composer, "C525@25384L9866:MealDetailScreen.kt#y5tzrh");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1834453482, i, -1, "com.foodrankchallenge.ui.screens.mealdetail.AiEvaluationCard.<anonymous> (MealDetailScreen.kt:525)");
            }
            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(10));
            boolean z = this.$isLoading;
            final AiEvaluation aiEvaluation = this.$aiEvaluation;
            Function0<Unit> function3 = this.$onRetry;
            MutableState<Boolean> mutableState2 = this.$expanded$delegate;
            String str4 = this.$aiError;
            final List<EvaluationParameter> list = this.$parameters;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684padding3ABfNKs);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function0 = constructor4;
                composer.createNode(function0);
            } else {
                function0 = constructor4;
                composer.useNode();
            }
            Composer composerM3677constructorimpl4 = Updater.m3677constructorimpl(composer);
            Updater.m3684setimpl(composerM3677constructorimpl4, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl4, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM3677constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3677constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash);
            }
            Updater.m3684setimpl(composerM3677constructorimpl4, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            int i6 = ((54 >> 6) & 112) | 6;
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -952500190, "C526@25492L2145:MealDetailScreen.kt#y5tzrh");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, centerVertically, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function1 = constructor5;
                composer.createNode(function1);
            } else {
                function1 = constructor5;
                composer.useNode();
            }
            Composer composerM3677constructorimpl5 = Updater.m3677constructorimpl(composer);
            Updater.m3684setimpl(composerM3677constructorimpl5, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl5, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3677constructorimpl5.getInserting()) {
                compositionLocalMap = currentCompositionLocalMap2;
                if (!Intrinsics.areEqual(composerM3677constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl5, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i9 = ((432 >> 6) & 112) | 6;
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1132013004, "C532@25744L10,530@25660L123,534@25800L669:MealDetailScreen.kt#y5tzrh");
                TextKt.m2717Text4IGK_g("🤖", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), composer, 6, 0, 65534);
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i10 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
                composerM3677constructorimpl = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3677constructorimpl.getInserting()) {
                    str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    if (!Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11 = (i10 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i12 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer, 473680458, "C537@25954L10,540@26123L11,535@25861L335,544@26310L10,545@26378L11,542@26217L234:MealDetailScreen.kt#y5tzrh");
                    TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall();
                    FontWeight bold = FontWeight.INSTANCE.getBold();
                    long sp = TextUnitKt.getSp(1);
                    long onSecondaryContainer = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSecondaryContainer();
                    TextKt.m2717Text4IGK_g("EVALUACION IA", (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer) : 0.0f), 0L, (FontStyle) null, bold, (FontFamily) null, sp, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, composer, 12779526, 0, 65370);
                    TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall();
                    long onSecondaryContainer2 = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSecondaryContainer();
                    TextKt.m2717Text4IGK_g("Gemini Vision", (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer2) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer2) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, composer, 6, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.startReplaceGroup(-1487479511);
                    ComposerKt.sourceInformation(composer, "549@26548L45");
                    if (aiEvaluation != null && !z) {
                        MealCardKt.ScoreBadge(aiEvaluation.getOverallScore(), null, composer, 0, 2);
                    }
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1487474702);
                    ComposerKt.sourceInformation(composer, "552@26666L334");
                    if (z) {
                        composer2 = composer;
                        i2 = 0;
                    } else {
                        i2 = 0;
                        composer2 = composer;
                        IconButtonKt.IconButton(function3, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(32)), false, null, null, ComposableSingletons$MealDetailScreenKt.INSTANCE.m7315getLambda9$app_debug(), composer2, 196656, 28);
                    }
                    composer2.endReplaceGroup();
                    Composer composer4 = composer2;
                    composer4.startReplaceGroup(-1487461480);
                    ComposerKt.sourceInformation(composer4, "559@27118L24,559@27177L428,559@27097L508");
                    if (aiEvaluation != null || z) {
                        mutableState = r16;
                    } else {
                        composer4.startReplaceGroup(-1487459388);
                        ComposerKt.sourceInformation(composer4, "CC(remember):MealDetailScreen.kt#9igjgp");
                        Object objRememberedValue = composer4.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            mutableState = mutableState2;
                            obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$AiEvaluationCard$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MealDetailScreenKt.AnonymousClass1.invoke$lambda$6$lambda$3$lambda$2$lambda$1(mutableState);
                                }
                            };
                            composer4.updateRememberedValue(obj);
                        } else {
                            mutableState = r16;
                            obj = objRememberedValue;
                        }
                        composer4.endReplaceGroup();
                        IconButtonKt.IconButton((Function0) obj, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(32)), false, null, null, ComposableLambdaKt.rememberComposableLambda(16090592, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$AiEvaluationCard$1$1$1$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                invoke(composer5, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer5, int i13) {
                                ComposerKt.sourceInformation(composer5, "C564@27506L11,560@27203L380:MealDetailScreen.kt#y5tzrh");
                                if ((i13 & 3) == 2 && composer5.getSkipping()) {
                                    composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(16090592, i13, -1, "com.foodrankchallenge.ui.screens.mealdetail.AiEvaluationCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:560)");
                                }
                                ImageVector expandLess = MealDetailScreenKt.AiEvaluationCard$lambda$19(mutableState) ? ExpandLessKt.getExpandLess(Icons.Filled.INSTANCE) : ExpandMoreKt.getExpandMore(Icons.Filled.INSTANCE);
                                String str5 = MealDetailScreenKt.AiEvaluationCard$lambda$19(mutableState) ? "Colapsar" : "Expandir";
                                Modifier modifierM729size3ABfNKs = SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(18));
                                long onSecondaryContainer3 = MaterialTheme.INSTANCE.getColorScheme(composer5, MaterialTheme.$stable).getOnSecondaryContainer();
                                IconKt.m2174Iconww6aTOc(expandLess, str5, modifierM729size3ABfNKs, Color.m4182copywmQWz5c(onSecondaryContainer3, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer3) : 0.6f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer3) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer3) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer3) : 0.0f), composer5, 384, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer4, 54), composer4, 196662, 28);
                    }
                    composer4.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    r62.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r62);
                    ComposerKt.sourceInformationMarkerEnd(r62);
                    ComposerKt.sourceInformationMarkerEnd(r62);
                    if (z) {
                        composer3 = composer;
                        composer3.startReplaceGroup(-950600294);
                        ComposerKt.sourceInformation(composer3, "572@27709L755");
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_6 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                        ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_6, centerVertically2, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, str);
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, i2);
                        CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, companion2);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int i13 = ((((432 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer3);
                        Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash4);
                        }
                        Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i14 = (i13 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        int i15 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1134199682, "C579@28095L11,576@27909L244,583@28293L10,584@28365L11,581@28178L264:MealDetailScreen.kt#y5tzrh");
                        ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer(), Dp.m6666constructorimpl(2), 0L, 0, composer3, 390, 24);
                        TextStyle bodySmall2 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall();
                        long onSecondaryContainer3 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                        TextKt.m2717Text4IGK_g("Analizando imagen con IA...", (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer3, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer3) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer3) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer3) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer3) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall2, composer3, 6, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        i3 = i2;
                        composer3 = r62;
                        str2 = str;
                        if (aiEvaluation == null) {
                            composer3.startReplaceGroup(-949770021);
                            ComposerKt.sourceInformation(composer3, "589@28545L786");
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_7 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(4));
                            ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_7, Alignment.INSTANCE.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, str2);
                            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, i3);
                            CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer3, companion3);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int i16 = ((((48 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor2);
                            } else {
                                composer3.useNode();
                            }
                            composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer3);
                            Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash5);
                            }
                            Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                            int i17 = (i16 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                            int i18 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1134917518, "C592@28799L10,593@28871L11,590@28628L320:MealDetailScreen.kt#y5tzrh");
                            if (str4 != 0) {
                                str3 = "Error al analizar la imagen";
                            } else {
                                str3 = "Evaluacion IA no disponible";
                            }
                            TextStyle bodySmall3 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall();
                            long onSecondaryContainer4 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                            TextKt.m2717Text4IGK_g(str3, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer4, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer4) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer4) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer4) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer4) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall3, composer3, 0, 0, 65530);
                            composer3.startReplaceGroup(-1487399716);
                            ComposerKt.sourceInformation(composer3, "598@29125L10,599@29202L11,596@29024L259");
                            if (str4 != 0) {
                                TextStyle labelSmall2 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall();
                                long onSecondaryContainer5 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                                TextKt.m2717Text4IGK_g(str4, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer5, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer5) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer5) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer5) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer5) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall2, composer3, 0, 0, 65530);
                            }
                            composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else if (aiEvaluation.getError() != null) {
                            composer3.startReplaceGroup(-948919722);
                            ComposerKt.sourceInformation(composer3, "607@29556L10,608@29624L11,605@29418L279");
                            String str5 = "No se pudo obtener la evaluacion IA: " + aiEvaluation.getError();
                            TextStyle bodySmall4 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall();
                            long onSecondaryContainer6 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                            TextKt.m2717Text4IGK_g(str5, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer6, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer6) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer6) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer6) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer6) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall4, composer3, 0, 0, 65530);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(-948418297);
                            ComposerKt.sourceInformation(composer3, "612@29801L5407,612@29762L5446");
                            AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, MealDetailScreenKt.AiEvaluationCard$lambda$19(mutableState), (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(304372133, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$AiEvaluationCard$1$1$4
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer5, Integer num) {
                                    invoke(animatedVisibilityScope, composer5, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer5, int i19) {
                                    Function0<ComposeUiNode> function4;
                                    Function0<ComposeUiNode> function5;
                                    ArrayList arrayList;
                                    Function0<ComposeUiNode> function6;
                                    long scoreAverage;
                                    ArrayList arrayList2;
                                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                    ComposerKt.sourceInformation(composer5, "C613@29827L5359:MealDetailScreen.kt#y5tzrh");
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(304372133, i19, -1, "com.foodrankchallenge.ui.screens.mealdetail.AiEvaluationCard.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:613)");
                                    }
                                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_8 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(10));
                                    AiEvaluation aiEvaluation2 = aiEvaluation;
                                    List<EvaluationParameter> list2 = list;
                                    ComposerKt.sourceInformationMarkerStart(composer5, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                    Modifier.Companion companion4 = Modifier.INSTANCE;
                                    Alignment.Horizontal start = Alignment.INSTANCE.getStart();
                                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_8, start, composer5, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                    int i20 = (48 << 3) & 112;
                                    boolean z2 = false;
                                    ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                                    CompositionLocalMap currentCompositionLocalMap6 = composer5.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer5, companion4);
                                    Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                    int i21 = ((i20 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!(composer5.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer5.startReusableNode();
                                    if (composer5.getInserting()) {
                                        function4 = constructor6;
                                        composer5.createNode(function4);
                                    } else {
                                        function4 = constructor6;
                                        composer5.useNode();
                                    }
                                    Composer composerM3677constructorimpl6 = Updater.m3677constructorimpl(composer5);
                                    Updater.m3684setimpl(composerM3677constructorimpl6, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3684setimpl(composerM3677constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3677constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                                        composerM3677constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                        composerM3677constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                                    }
                                    Updater.m3684setimpl(composerM3677constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i22 = (i21 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart(composer5, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                                    int i23 = ((48 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer5, 477919367, "C683@34426L734:MealDetailScreen.kt#y5tzrh");
                                    composer5.startReplaceGroup(-1785700993);
                                    ComposerKt.sourceInformation(composer5, "655@32649L11,655@32609L92");
                                    if (!aiEvaluation2.getParameterScores().isEmpty()) {
                                        if (!list2.isEmpty()) {
                                            List<EvaluationParameter> list3 = list2;
                                            boolean z3 = false;
                                            ArrayList arrayList3 = new ArrayList();
                                            for (EvaluationParameter evaluationParameter : list3) {
                                                List<EvaluationParameter> list4 = list3;
                                                Double d = aiEvaluation2.getParameterScores().get(evaluationParameter.getName());
                                                Pair pair = d != null ? TuplesKt.to(evaluationParameter.getName(), Double.valueOf(d.doubleValue())) : null;
                                                if (pair != null) {
                                                    arrayList2 = arrayList3;
                                                    arrayList2.add(pair);
                                                } else {
                                                    arrayList2 = arrayList3;
                                                }
                                                arrayList3 = arrayList2;
                                                z3 = z3;
                                                list3 = list4;
                                            }
                                            arrayList = arrayList3;
                                        } else {
                                            Set<Map.Entry<String, Double>> setEntrySet = aiEvaluation2.getParameterScores().entrySet();
                                            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
                                            Set<Map.Entry<String, Double>> set = setEntrySet;
                                            Iterator<T> it = set.iterator();
                                            while (it.hasNext()) {
                                                Map.Entry entry = (Map.Entry) it.next();
                                                arrayList4.add(TuplesKt.to(entry.getKey(), entry.getValue()));
                                                setEntrySet = setEntrySet;
                                                set = set;
                                            }
                                            arrayList = arrayList4;
                                        }
                                        composer5.startReplaceGroup(-1785681711);
                                        ComposerKt.sourceInformation(composer5, "*625@30686L1856");
                                        ArrayList<Pair> arrayList5 = arrayList;
                                        boolean z4 = false;
                                        for (Pair pair2 : arrayList5) {
                                            String str6 = (String) pair2.component1();
                                            boolean z5 = z4;
                                            int i24 = i23;
                                            final double dDoubleValue = ((Number) pair2.component2()).doubleValue();
                                            ArrayList arrayList6 = arrayList;
                                            Iterable iterable = arrayList5;
                                            Alignment.Horizontal horizontal = start;
                                            MeasurePolicy measurePolicy = measurePolicyColumnMeasurePolicy4;
                                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                                            ComposerKt.sourceInformationMarkerStart(composer5, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically3, composer5, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                            ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                            int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                                            CompositionLocalMap currentCompositionLocalMap7 = composer5.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer5, modifierFillMaxWidth$default);
                                            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                                            int i25 = ((((438 << 3) & 112) << 6) & 896) | 6;
                                            int i26 = i20;
                                            ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                            if (!(composer5.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer5.startReusableNode();
                                            if (composer5.getInserting()) {
                                                function6 = constructor7;
                                                composer5.createNode(function6);
                                            } else {
                                                function6 = constructor7;
                                                composer5.useNode();
                                            }
                                            Composer composerM3677constructorimpl7 = Updater.m3677constructorimpl(composer5);
                                            boolean z6 = z2;
                                            Updater.m3684setimpl(composerM3677constructorimpl7, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m3684setimpl(composerM3677constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (composerM3677constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                                                composerM3677constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                                                composerM3677constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
                                            }
                                            Updater.m3684setimpl(composerM3677constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i27 = (i25 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart(composer5, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                            int i28 = ((438 >> 6) & 112) | 6;
                                            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart(composer5, 1597226994, "C632@31151L10,633@31240L11,630@31024L366,645@32003L501,642@31811L693:MealDetailScreen.kt#y5tzrh");
                                            TextKt.m2717Text4IGK_g(str6, RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme(composer5, MaterialTheme.$stable).getOnSecondaryContainer(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodyMedium(), composer5, 0, 0, 65528);
                                            if (dDoubleValue >= 9.0d) {
                                                scoreAverage = ColorKt.getScoreExcellent();
                                            } else if (dDoubleValue >= 7.0d) {
                                                scoreAverage = ColorKt.getScoreGood();
                                            } else {
                                                scoreAverage = dDoubleValue >= 5.0d ? ColorKt.getScoreAverage() : ColorKt.getScorePoor();
                                            }
                                            SurfaceKt.m2567SurfaceT9BRK9s(null, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(6)), scoreAverage, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-540796752, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$AiEvaluationCard$1$1$4$1$1$1$1
                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer6, Integer num) {
                                                    invoke(composer6, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer6, int i29) {
                                                    ComposerKt.sourceInformation(composer6, "C648@32203L10,646@32049L413:MealDetailScreen.kt#y5tzrh");
                                                    if ((i29 & 3) == 2 && composer6.getSkipping()) {
                                                        composer6.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-540796752, i29, -1, "com.foodrankchallenge.ui.screens.mealdetail.AiEvaluationCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:646)");
                                                    }
                                                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                                    String str7 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                                                    Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                                                    TextKt.m2717Text4IGK_g(str7, PaddingKt.m685paddingVpY3zN4(Modifier.INSTANCE, Dp.m6666constructorimpl(8), Dp.m6666constructorimpl(3)), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getLabelMedium(), composer6, 196656, 0, 65500);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }, composer5, 54), composer5, 12582912, 121);
                                            ComposerKt.sourceInformationMarkerEnd(composer5);
                                            ComposerKt.sourceInformationMarkerEnd(composer5);
                                            composer5.endNode();
                                            ComposerKt.sourceInformationMarkerEnd(composer5);
                                            ComposerKt.sourceInformationMarkerEnd(composer5);
                                            ComposerKt.sourceInformationMarkerEnd(composer5);
                                            arrayList5 = iterable;
                                            z4 = z5;
                                            arrayList = arrayList6;
                                            i23 = i24;
                                            start = horizontal;
                                            measurePolicyColumnMeasurePolicy4 = measurePolicy;
                                            i20 = i26;
                                            z2 = z6;
                                        }
                                        composer5.endReplaceGroup();
                                        long onSecondaryContainer7 = MaterialTheme.INSTANCE.getColorScheme(composer5, MaterialTheme.$stable).getOnSecondaryContainer();
                                        DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, Color.m4182copywmQWz5c(onSecondaryContainer7, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer7) : 0.1f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer7) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer7) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer7) : 0.0f), composer5, 0, 3);
                                    }
                                    composer5.endReplaceGroup();
                                    composer5.startReplaceGroup(-1785612656);
                                    ComposerKt.sourceInformation(composer5, "659@32876L772,671@33721L11,671@33681L92");
                                    if (aiEvaluation2.getEstimatedKcal() > 0) {
                                        Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                                        Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_9 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                                        ComposerKt.sourceInformationMarkerStart(composer5, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                        Modifier.Companion companion5 = Modifier.INSTANCE;
                                        MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_9, centerVertically4, composer5, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                        ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                        int currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                                        CompositionLocalMap currentCompositionLocalMap8 = composer5.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer5, companion5);
                                        Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                                        int i29 = ((((432 << 3) & 112) << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                        if (!(composer5.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer5.startReusableNode();
                                        if (composer5.getInserting()) {
                                            function5 = constructor8;
                                            composer5.createNode(function5);
                                        } else {
                                            function5 = constructor8;
                                            composer5.useNode();
                                        }
                                        Composer composerM3677constructorimpl8 = Updater.m3677constructorimpl(composer5);
                                        Updater.m3684setimpl(composerM3677constructorimpl8, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m3684setimpl(composerM3677constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (composerM3677constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                                            composerM3677constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                                            composerM3677constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash8);
                                        }
                                        Updater.m3684setimpl(composerM3677constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i30 = (i29 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart(composer5, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                        RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                                        int i31 = ((432 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart(composer5, -1255398225, "C663@33167L10,663@33124L65,666@33385L10,668@33544L11,664@33226L388:MealDetailScreen.kt#y5tzrh");
                                        TextKt.m2717Text4IGK_g("🔥", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodyMedium(), composer5, 6, 0, 65534);
                                        TextKt.m2717Text4IGK_g("Estimacion: ~" + aiEvaluation2.getEstimatedKcal() + " kcal", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer5, MaterialTheme.$stable).getOnSecondaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodyMedium(), composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                                        ComposerKt.sourceInformationMarkerEnd(composer5);
                                        ComposerKt.sourceInformationMarkerEnd(composer5);
                                        composer5.endNode();
                                        ComposerKt.sourceInformationMarkerEnd(composer5);
                                        ComposerKt.sourceInformationMarkerEnd(composer5);
                                        ComposerKt.sourceInformationMarkerEnd(composer5);
                                        long onSecondaryContainer8 = MaterialTheme.INSTANCE.getColorScheme(composer5, MaterialTheme.$stable).getOnSecondaryContainer();
                                        DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, Color.m4182copywmQWz5c(onSecondaryContainer8, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer8) : 0.1f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer8) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer8) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer8) : 0.0f), composer5, 0, 3);
                                    }
                                    composer5.endReplaceGroup();
                                    composer5.startReplaceGroup(-1785579073);
                                    ComposerKt.sourceInformation(composer5, "677@34078L10,679@34225L11,675@33946L364");
                                    if (!StringsKt.isBlank(aiEvaluation2.getFeedback())) {
                                        String str7 = "\"" + aiEvaluation2.getFeedback() + "\"";
                                        TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodyMedium();
                                        int iM6245getItalic_LCdwA = FontStyle.INSTANCE.m6245getItalic_LCdwA();
                                        long onSecondaryContainer9 = MaterialTheme.INSTANCE.getColorScheme(composer5, MaterialTheme.$stable).getOnSecondaryContainer();
                                        TextKt.m2717Text4IGK_g(str7, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer9, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer9) : 0.8f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer9) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer9) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer9) : 0.0f), 0L, FontStyle.m6236boximpl(iM6245getItalic_LCdwA), (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium, composer5, 0, 0, 65514);
                                    }
                                    composer5.endReplaceGroup();
                                    Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_10 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                                    ComposerKt.sourceInformationMarkerStart(composer5, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                    Modifier.Companion companion6 = Modifier.INSTANCE;
                                    MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_10, centerVertically5, composer5, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                    ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                                    CompositionLocalMap currentCompositionLocalMap9 = composer5.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer5, companion6);
                                    Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                                    int i32 = ((((432 << 3) & 112) << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!(composer5.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer5.startReusableNode();
                                    if (composer5.getInserting()) {
                                        composer5.createNode(constructor9);
                                    } else {
                                        composer5.useNode();
                                    }
                                    Composer composerM3677constructorimpl9 = Updater.m3677constructorimpl(composer5);
                                    Updater.m3684setimpl(composerM3677constructorimpl9, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3684setimpl(composerM3677constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3677constructorimpl9.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                                        composerM3677constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                                        composerM3677constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash9);
                                    }
                                    Updater.m3684setimpl(composerM3677constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i33 = (i32 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart(composer5, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                                    int i34 = ((432 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer5, -1253877055, "C687@34705L10,687@34658L70,690@34916L10,692@35064L11,688@34761L369:MealDetailScreen.kt#y5tzrh");
                                    TextKt.m2717Text4IGK_g(aiEvaluation2.getEmoji(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getTitleMedium(), composer5, 0, 0, 65534);
                                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                    String str8 = String.format("%.1f / 10", Arrays.copyOf(new Object[]{Double.valueOf(aiEvaluation2.getOverallScore())}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                                    TextKt.m2717Text4IGK_g(str8, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer5, MaterialTheme.$stable).getOnSecondaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getTitleMedium(), composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    composer5.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    composer5.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, (i6 & 14) | 1572864, 30);
                            composer3.endReplaceGroup();
                        }
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash3);
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i19 = (i10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                int i110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 473680458, "C537@25954L10,540@26123L11,535@25861L335,544@26310L10,545@26378L11,542@26217L234:MealDetailScreen.kt#y5tzrh");
                TextStyle labelSmall3 = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall();
                FontWeight bold2 = FontWeight.INSTANCE.getBold();
                long sp2 = TextUnitKt.getSp(1);
                long onSecondaryContainer7 = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSecondaryContainer();
                TextKt.m2717Text4IGK_g("EVALUACION IA", (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer7, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer7) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer7) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer7) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer7) : 0.0f), 0L, (FontStyle) null, bold2, (FontFamily) null, sp2, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall3, composer, 12779526, 0, 65370);
                TextStyle bodySmall5 = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall();
                long onSecondaryContainer8 = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSecondaryContainer();
                TextKt.m2717Text4IGK_g("Gemini Vision", (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer8, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer8) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer8) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer8) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer8) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall5, composer, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.startReplaceGroup(-1487479511);
                ComposerKt.sourceInformation(composer, "549@26548L45");
                if (aiEvaluation != null) {
                    MealCardKt.ScoreBadge(aiEvaluation.getOverallScore(), null, composer, 0, 2);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1487474702);
                ComposerKt.sourceInformation(composer, "552@26666L334");
                if (z) {
                    i2 = 0;
                    composer2 = composer;
                    IconButtonKt.IconButton(function3, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(32)), false, null, null, ComposableSingletons$MealDetailScreenKt.INSTANCE.m7315getLambda9$app_debug(), composer2, 196656, 28);
                } else {
                    composer2 = composer;
                    i2 = 0;
                }
                composer2.endReplaceGroup();
                Composer composer5 = composer2;
                composer5.startReplaceGroup(-1487461480);
                ComposerKt.sourceInformation(composer5, "559@27118L24,559@27177L428,559@27097L508");
                if (aiEvaluation != null) {
                    mutableState = r16;
                } else {
                    mutableState = r16;
                }
                composer5.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer);
                r62.endNode();
                ComposerKt.sourceInformationMarkerEnd(r62);
                ComposerKt.sourceInformationMarkerEnd(r62);
                ComposerKt.sourceInformationMarkerEnd(r62);
                if (z) {
                    composer3 = composer;
                    composer3.startReplaceGroup(-950600294);
                    ComposerKt.sourceInformation(composer3, "572@27709L755");
                    Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_8 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_8, centerVertically3, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, str);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, i2);
                    CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer3, companion4);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int i111 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer3);
                    Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3677constructorimpl3.getInserting()) {
                    }
                    composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash6);
                    Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i112 = (i111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                    int i113 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1134199682, "C579@28095L11,576@27909L244,583@28293L10,584@28365L11,581@28178L264:MealDetailScreen.kt#y5tzrh");
                    ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer(), Dp.m6666constructorimpl(2), 0L, 0, composer3, 390, 24);
                    TextStyle bodySmall6 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall();
                    long onSecondaryContainer9 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                    TextKt.m2717Text4IGK_g("Analizando imagen con IA...", (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer9, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer9) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer9) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer9) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer9) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall6, composer3, 6, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                } else {
                    i3 = i2;
                    composer3 = r62;
                    str2 = str;
                    if (aiEvaluation == null) {
                        composer3.startReplaceGroup(-949770021);
                        ComposerKt.sourceInformation(composer3, "589@28545L786");
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_9 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_9, Alignment.INSTANCE.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, str2);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, i3);
                        CompositionLocalMap currentCompositionLocalMap7 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer3, companion5);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int i114 = ((((48 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor2);
                        } else {
                            composer3.useNode();
                        }
                        composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer3);
                        Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3677constructorimpl2.getInserting()) {
                        }
                        composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash7);
                        Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                        int i115 = (i114 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                        int i116 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1134917518, "C592@28799L10,593@28871L11,590@28628L320:MealDetailScreen.kt#y5tzrh");
                        if (str4 != 0) {
                            str3 = "Error al analizar la imagen";
                        } else {
                            str3 = "Evaluacion IA no disponible";
                        }
                        TextStyle bodySmall7 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall();
                        long onSecondaryContainer10 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                        TextKt.m2717Text4IGK_g(str3, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer10, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer10) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer10) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer10) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer10) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall7, composer3, 0, 0, 65530);
                        composer3.startReplaceGroup(-1487399716);
                        ComposerKt.sourceInformation(composer3, "598@29125L10,599@29202L11,596@29024L259");
                        if (str4 != 0) {
                            TextStyle labelSmall4 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall();
                            long onSecondaryContainer11 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                            TextKt.m2717Text4IGK_g(str4, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer11, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer11) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer11) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer11) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer11) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall4, composer3, 0, 0, 65530);
                        }
                        composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else if (aiEvaluation.getError() != null) {
                        composer3.startReplaceGroup(-948919722);
                        ComposerKt.sourceInformation(composer3, "607@29556L10,608@29624L11,605@29418L279");
                        String str6 = "No se pudo obtener la evaluacion IA: " + aiEvaluation.getError();
                        TextStyle bodySmall8 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall();
                        long onSecondaryContainer12 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                        TextKt.m2717Text4IGK_g(str6, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer12, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer12) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer12) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer12) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer12) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall8, composer3, 0, 0, 65530);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-948418297);
                        ComposerKt.sourceInformation(composer3, "612@29801L5407,612@29762L5446");
                        AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, MealDetailScreenKt.AiEvaluationCard$lambda$19(mutableState), (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(304372133, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$AiEvaluationCard$1$1$4
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer6, Integer num) {
                                invoke(animatedVisibilityScope, composer6, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer6, int i117) {
                                Function0<ComposeUiNode> function4;
                                Function0<ComposeUiNode> function5;
                                ArrayList arrayList;
                                Function0<ComposeUiNode> function6;
                                long scoreAverage;
                                ArrayList arrayList2;
                                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                ComposerKt.sourceInformation(composer6, "C613@29827L5359:MealDetailScreen.kt#y5tzrh");
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(304372133, i117, -1, "com.foodrankchallenge.ui.screens.mealdetail.AiEvaluationCard.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:613)");
                                }
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_10 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(10));
                                AiEvaluation aiEvaluation2 = aiEvaluation;
                                List<EvaluationParameter> list2 = list;
                                ComposerKt.sourceInformationMarkerStart(composer6, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion6 = Modifier.INSTANCE;
                                Alignment.Horizontal start = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_10, start, composer6, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                int i20 = (48 << 3) & 112;
                                boolean z2 = false;
                                ComposerKt.sourceInformationMarkerStart(composer6, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer6, 0);
                                CompositionLocalMap currentCompositionLocalMap8 = composer6.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer6, companion6);
                                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                int i21 = ((i20 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer6, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer6.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer6.startReusableNode();
                                if (composer6.getInserting()) {
                                    function4 = constructor6;
                                    composer6.createNode(function4);
                                } else {
                                    function4 = constructor6;
                                    composer6.useNode();
                                }
                                Composer composerM3677constructorimpl6 = Updater.m3677constructorimpl(composer6);
                                Updater.m3684setimpl(composerM3677constructorimpl6, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl6, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                                    composerM3677constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                    composerM3677constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash8);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl6, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                                int i22 = (i21 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer6, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                                int i23 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer6, 477919367, "C683@34426L734:MealDetailScreen.kt#y5tzrh");
                                composer6.startReplaceGroup(-1785700993);
                                ComposerKt.sourceInformation(composer6, "655@32649L11,655@32609L92");
                                if (!aiEvaluation2.getParameterScores().isEmpty()) {
                                    if (!list2.isEmpty()) {
                                        List<EvaluationParameter> list3 = list2;
                                        boolean z3 = false;
                                        ArrayList arrayList3 = new ArrayList();
                                        for (EvaluationParameter evaluationParameter : list3) {
                                            List<EvaluationParameter> list4 = list3;
                                            Double d = aiEvaluation2.getParameterScores().get(evaluationParameter.getName());
                                            Pair pair = d != null ? TuplesKt.to(evaluationParameter.getName(), Double.valueOf(d.doubleValue())) : null;
                                            if (pair != null) {
                                                arrayList2 = arrayList3;
                                                arrayList2.add(pair);
                                            } else {
                                                arrayList2 = arrayList3;
                                            }
                                            arrayList3 = arrayList2;
                                            z3 = z3;
                                            list3 = list4;
                                        }
                                        arrayList = arrayList3;
                                    } else {
                                        Set<Map.Entry<String, Double>> setEntrySet = aiEvaluation2.getParameterScores().entrySet();
                                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
                                        Set<Map.Entry<String, Double>> set = setEntrySet;
                                        Iterator<T> it = set.iterator();
                                        while (it.hasNext()) {
                                            Map.Entry entry = (Map.Entry) it.next();
                                            arrayList4.add(TuplesKt.to(entry.getKey(), entry.getValue()));
                                            setEntrySet = setEntrySet;
                                            set = set;
                                        }
                                        arrayList = arrayList4;
                                    }
                                    composer6.startReplaceGroup(-1785681711);
                                    ComposerKt.sourceInformation(composer6, "*625@30686L1856");
                                    ArrayList<Pair> arrayList5 = arrayList;
                                    boolean z4 = false;
                                    for (Pair pair2 : arrayList5) {
                                        String str7 = (String) pair2.component1();
                                        boolean z5 = z4;
                                        int i24 = i23;
                                        final double dDoubleValue = ((Number) pair2.component2()).doubleValue();
                                        ArrayList arrayList6 = arrayList;
                                        Iterable iterable = arrayList5;
                                        Alignment.Horizontal horizontal = start;
                                        MeasurePolicy measurePolicy = measurePolicyColumnMeasurePolicy5;
                                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                        Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                                        ComposerKt.sourceInformationMarkerStart(composer6, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                        MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically4, composer6, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                        ComposerKt.sourceInformationMarkerStart(composer6, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                        int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer6, 0);
                                        CompositionLocalMap currentCompositionLocalMap9 = composer6.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer6, modifierFillMaxWidth$default);
                                        Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                                        int i25 = ((((438 << 3) & 112) << 6) & 896) | 6;
                                        int i26 = i20;
                                        ComposerKt.sourceInformationMarkerStart(composer6, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                        if (!(composer6.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer6.startReusableNode();
                                        if (composer6.getInserting()) {
                                            function6 = constructor7;
                                            composer6.createNode(function6);
                                        } else {
                                            function6 = constructor7;
                                            composer6.useNode();
                                        }
                                        Composer composerM3677constructorimpl7 = Updater.m3677constructorimpl(composer6);
                                        boolean z6 = z2;
                                        Updater.m3684setimpl(composerM3677constructorimpl7, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m3684setimpl(composerM3677constructorimpl7, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (composerM3677constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                                            composerM3677constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                                            composerM3677constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash9);
                                        }
                                        Updater.m3684setimpl(composerM3677constructorimpl7, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i27 = (i25 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart(composer6, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                        int i28 = ((438 >> 6) & 112) | 6;
                                        RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart(composer6, 1597226994, "C632@31151L10,633@31240L11,630@31024L366,645@32003L501,642@31811L693:MealDetailScreen.kt#y5tzrh");
                                        TextKt.m2717Text4IGK_g(str7, RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme(composer6, MaterialTheme.$stable).getOnSecondaryContainer(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getBodyMedium(), composer6, 0, 0, 65528);
                                        if (dDoubleValue >= 9.0d) {
                                            scoreAverage = ColorKt.getScoreExcellent();
                                        } else if (dDoubleValue >= 7.0d) {
                                            scoreAverage = ColorKt.getScoreGood();
                                        } else {
                                            scoreAverage = dDoubleValue >= 5.0d ? ColorKt.getScoreAverage() : ColorKt.getScorePoor();
                                        }
                                        SurfaceKt.m2567SurfaceT9BRK9s(null, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(6)), scoreAverage, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-540796752, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$AiEvaluationCard$1$1$4$1$1$1$1
                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer7, Integer num) {
                                                invoke(composer7, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer7, int i29) {
                                                ComposerKt.sourceInformation(composer7, "C648@32203L10,646@32049L413:MealDetailScreen.kt#y5tzrh");
                                                if ((i29 & 3) == 2 && composer7.getSkipping()) {
                                                    composer7.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-540796752, i29, -1, "com.foodrankchallenge.ui.screens.mealdetail.AiEvaluationCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:646)");
                                                }
                                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                                String str8 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                                                Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                                                TextKt.m2717Text4IGK_g(str8, PaddingKt.m685paddingVpY3zN4(Modifier.INSTANCE, Dp.m6666constructorimpl(8), Dp.m6666constructorimpl(3)), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getLabelMedium(), composer7, 196656, 0, 65500);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer6, 54), composer6, 12582912, 121);
                                        ComposerKt.sourceInformationMarkerEnd(composer6);
                                        ComposerKt.sourceInformationMarkerEnd(composer6);
                                        composer6.endNode();
                                        ComposerKt.sourceInformationMarkerEnd(composer6);
                                        ComposerKt.sourceInformationMarkerEnd(composer6);
                                        ComposerKt.sourceInformationMarkerEnd(composer6);
                                        arrayList5 = iterable;
                                        z4 = z5;
                                        arrayList = arrayList6;
                                        i23 = i24;
                                        start = horizontal;
                                        measurePolicyColumnMeasurePolicy5 = measurePolicy;
                                        i20 = i26;
                                        z2 = z6;
                                    }
                                    composer6.endReplaceGroup();
                                    long onSecondaryContainer13 = MaterialTheme.INSTANCE.getColorScheme(composer6, MaterialTheme.$stable).getOnSecondaryContainer();
                                    DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, Color.m4182copywmQWz5c(onSecondaryContainer13, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer13) : 0.1f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer13) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer13) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer13) : 0.0f), composer6, 0, 3);
                                }
                                composer6.endReplaceGroup();
                                composer6.startReplaceGroup(-1785612656);
                                ComposerKt.sourceInformation(composer6, "659@32876L772,671@33721L11,671@33681L92");
                                if (aiEvaluation2.getEstimatedKcal() > 0) {
                                    Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_11 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                                    ComposerKt.sourceInformationMarkerStart(composer6, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                    Modifier.Companion companion7 = Modifier.INSTANCE;
                                    MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_11, centerVertically5, composer6, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                    ComposerKt.sourceInformationMarkerStart(composer6, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer6, 0);
                                    CompositionLocalMap currentCompositionLocalMap10 = composer6.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer6, companion7);
                                    Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                                    int i29 = ((((432 << 3) & 112) << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer6, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!(composer6.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer6.startReusableNode();
                                    if (composer6.getInserting()) {
                                        function5 = constructor8;
                                        composer6.createNode(function5);
                                    } else {
                                        function5 = constructor8;
                                        composer6.useNode();
                                    }
                                    Composer composerM3677constructorimpl8 = Updater.m3677constructorimpl(composer6);
                                    Updater.m3684setimpl(composerM3677constructorimpl8, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3684setimpl(composerM3677constructorimpl8, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3677constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                                        composerM3677constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                                        composerM3677constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash10);
                                    }
                                    Updater.m3684setimpl(composerM3677constructorimpl8, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i30 = (i29 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart(composer6, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                                    int i31 = ((432 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer6, -1255398225, "C663@33167L10,663@33124L65,666@33385L10,668@33544L11,664@33226L388:MealDetailScreen.kt#y5tzrh");
                                    TextKt.m2717Text4IGK_g("🔥", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getBodyMedium(), composer6, 6, 0, 65534);
                                    TextKt.m2717Text4IGK_g("Estimacion: ~" + aiEvaluation2.getEstimatedKcal() + " kcal", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer6, MaterialTheme.$stable).getOnSecondaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getBodyMedium(), composer6, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                                    ComposerKt.sourceInformationMarkerEnd(composer6);
                                    ComposerKt.sourceInformationMarkerEnd(composer6);
                                    composer6.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer6);
                                    ComposerKt.sourceInformationMarkerEnd(composer6);
                                    ComposerKt.sourceInformationMarkerEnd(composer6);
                                    long onSecondaryContainer14 = MaterialTheme.INSTANCE.getColorScheme(composer6, MaterialTheme.$stable).getOnSecondaryContainer();
                                    DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, Color.m4182copywmQWz5c(onSecondaryContainer14, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer14) : 0.1f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer14) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer14) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer14) : 0.0f), composer6, 0, 3);
                                }
                                composer6.endReplaceGroup();
                                composer6.startReplaceGroup(-1785579073);
                                ComposerKt.sourceInformation(composer6, "677@34078L10,679@34225L11,675@33946L364");
                                if (!StringsKt.isBlank(aiEvaluation2.getFeedback())) {
                                    String str8 = "\"" + aiEvaluation2.getFeedback() + "\"";
                                    TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getBodyMedium();
                                    int iM6245getItalic_LCdwA = FontStyle.INSTANCE.m6245getItalic_LCdwA();
                                    long onSecondaryContainer15 = MaterialTheme.INSTANCE.getColorScheme(composer6, MaterialTheme.$stable).getOnSecondaryContainer();
                                    TextKt.m2717Text4IGK_g(str8, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer15, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer15) : 0.8f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer15) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer15) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer15) : 0.0f), 0L, FontStyle.m6236boximpl(iM6245getItalic_LCdwA), (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium, composer6, 0, 0, 65514);
                                }
                                composer6.endReplaceGroup();
                                Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_12 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                                ComposerKt.sourceInformationMarkerStart(composer6, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                Modifier.Companion companion8 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_12, centerVertically6, composer6, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer6, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer6, 0);
                                CompositionLocalMap currentCompositionLocalMap11 = composer6.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer6, companion8);
                                Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                                int i32 = ((((432 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer6, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer6.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer6.startReusableNode();
                                if (composer6.getInserting()) {
                                    composer6.createNode(constructor9);
                                } else {
                                    composer6.useNode();
                                }
                                Composer composerM3677constructorimpl9 = Updater.m3677constructorimpl(composer6);
                                Updater.m3684setimpl(composerM3677constructorimpl9, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl9, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl9.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                                    composerM3677constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                                    composerM3677constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash11);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl9, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                                int i33 = (i32 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer6, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                                int i34 = ((432 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer6, -1253877055, "C687@34705L10,687@34658L70,690@34916L10,692@35064L11,688@34761L369:MealDetailScreen.kt#y5tzrh");
                                TextKt.m2717Text4IGK_g(aiEvaluation2.getEmoji(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getTitleMedium(), composer6, 0, 0, 65534);
                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                String str9 = String.format("%.1f / 10", Arrays.copyOf(new Object[]{Double.valueOf(aiEvaluation2.getOverallScore())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                                TextKt.m2717Text4IGK_g(str9, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer6, MaterialTheme.$stable).getOnSecondaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getTitleMedium(), composer6, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                                ComposerKt.sourceInformationMarkerEnd(composer6);
                                ComposerKt.sourceInformationMarkerEnd(composer6);
                                composer6.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer6);
                                ComposerKt.sourceInformationMarkerEnd(composer6);
                                ComposerKt.sourceInformationMarkerEnd(composer6);
                                ComposerKt.sourceInformationMarkerEnd(composer6);
                                ComposerKt.sourceInformationMarkerEnd(composer6);
                                composer6.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer6);
                                ComposerKt.sourceInformationMarkerEnd(composer6);
                                ComposerKt.sourceInformationMarkerEnd(composer6);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, (i6 & 14) | 1572864, 30);
                        composer3.endReplaceGroup();
                    }
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            compositionLocalMap = currentCompositionLocalMap2;
            composerM3677constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
            composerM3677constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash2);
            Updater.m3684setimpl(composerM3677constructorimpl5, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i20 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i21 = ((432 >> 6) & 112) | 6;
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1132013004, "C532@25744L10,530@25660L123,534@25800L669:MealDetailScreen.kt#y5tzrh");
            TextKt.m2717Text4IGK_g("🤖", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), composer, 6, 0, 65534);
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap8 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i117 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            composerM3677constructorimpl = Updater.m3677constructorimpl(composer);
            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3677constructorimpl.getInserting()) {
                str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                if (!Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                int i118 = (i117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                int i119 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 473680458, "C537@25954L10,540@26123L11,535@25861L335,544@26310L10,545@26378L11,542@26217L234:MealDetailScreen.kt#y5tzrh");
                TextStyle labelSmall5 = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall();
                FontWeight bold3 = FontWeight.INSTANCE.getBold();
                long sp3 = TextUnitKt.getSp(1);
                long onSecondaryContainer13 = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSecondaryContainer();
                TextKt.m2717Text4IGK_g("EVALUACION IA", (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer13, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer13) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer13) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer13) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer13) : 0.0f), 0L, (FontStyle) null, bold3, (FontFamily) null, sp3, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall5, composer, 12779526, 0, 65370);
                TextStyle bodySmall9 = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall();
                long onSecondaryContainer14 = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSecondaryContainer();
                TextKt.m2717Text4IGK_g("Gemini Vision", (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer14, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer14) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer14) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer14) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer14) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall9, composer, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.startReplaceGroup(-1487479511);
                ComposerKt.sourceInformation(composer, "549@26548L45");
                if (aiEvaluation != null) {
                    MealCardKt.ScoreBadge(aiEvaluation.getOverallScore(), null, composer, 0, 2);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1487474702);
                ComposerKt.sourceInformation(composer, "552@26666L334");
                if (z) {
                    i2 = 0;
                    composer2 = composer;
                    IconButtonKt.IconButton(function3, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(32)), false, null, null, ComposableSingletons$MealDetailScreenKt.INSTANCE.m7315getLambda9$app_debug(), composer2, 196656, 28);
                } else {
                    composer2 = composer;
                    i2 = 0;
                }
                composer2.endReplaceGroup();
                Composer composer6 = composer2;
                composer6.startReplaceGroup(-1487461480);
                ComposerKt.sourceInformation(composer6, "559@27118L24,559@27177L428,559@27097L508");
                if (aiEvaluation != null) {
                    mutableState = r16;
                } else {
                    mutableState = r16;
                }
                composer6.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer);
                r62.endNode();
                ComposerKt.sourceInformationMarkerEnd(r62);
                ComposerKt.sourceInformationMarkerEnd(r62);
                ComposerKt.sourceInformationMarkerEnd(r62);
                if (z) {
                    composer3 = composer;
                    composer3.startReplaceGroup(-950600294);
                    ComposerKt.sourceInformation(composer3, "572@27709L755");
                    Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_10 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_10, centerVertically4, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, str);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, i2);
                    CompositionLocalMap currentCompositionLocalMap9 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer3, companion6);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int i1110 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer3);
                    Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3677constructorimpl3.getInserting()) {
                    }
                    composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash9);
                    Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1111 = (i1110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                    int i1112 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1134199682, "C579@28095L11,576@27909L244,583@28293L10,584@28365L11,581@28178L264:MealDetailScreen.kt#y5tzrh");
                    ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer(), Dp.m6666constructorimpl(2), 0L, 0, composer3, 390, 24);
                    TextStyle bodySmall10 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall();
                    long onSecondaryContainer15 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                    TextKt.m2717Text4IGK_g("Analizando imagen con IA...", (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer15, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer15) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer15) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer15) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer15) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall10, composer3, 6, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                } else {
                    i3 = i2;
                    composer3 = r62;
                    str2 = str;
                    if (aiEvaluation == null) {
                        composer3.startReplaceGroup(-949770021);
                        ComposerKt.sourceInformation(composer3, "589@28545L786");
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_11 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier.Companion companion7 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_11, Alignment.INSTANCE.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, str2);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, i3);
                        CompositionLocalMap currentCompositionLocalMap10 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer3, companion7);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int i1113 = ((((48 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor2);
                        } else {
                            composer3.useNode();
                        }
                        composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer3);
                        Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3677constructorimpl2.getInserting()) {
                        }
                        composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash10);
                        Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1114 = (i1113 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                        int i1115 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1134917518, "C592@28799L10,593@28871L11,590@28628L320:MealDetailScreen.kt#y5tzrh");
                        if (str4 != 0) {
                            str3 = "Error al analizar la imagen";
                        } else {
                            str3 = "Evaluacion IA no disponible";
                        }
                        TextStyle bodySmall11 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall();
                        long onSecondaryContainer16 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                        TextKt.m2717Text4IGK_g(str3, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer16, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer16) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer16) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer16) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer16) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall11, composer3, 0, 0, 65530);
                        composer3.startReplaceGroup(-1487399716);
                        ComposerKt.sourceInformation(composer3, "598@29125L10,599@29202L11,596@29024L259");
                        if (str4 != 0) {
                            TextStyle labelSmall6 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall();
                            long onSecondaryContainer17 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                            TextKt.m2717Text4IGK_g(str4, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer17, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer17) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer17) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer17) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer17) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall6, composer3, 0, 0, 65530);
                        }
                        composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else if (aiEvaluation.getError() != null) {
                        composer3.startReplaceGroup(-948919722);
                        ComposerKt.sourceInformation(composer3, "607@29556L10,608@29624L11,605@29418L279");
                        String str7 = "No se pudo obtener la evaluacion IA: " + aiEvaluation.getError();
                        TextStyle bodySmall12 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall();
                        long onSecondaryContainer18 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                        TextKt.m2717Text4IGK_g(str7, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer18, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer18) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer18) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer18) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer18) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall12, composer3, 0, 0, 65530);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-948418297);
                        ComposerKt.sourceInformation(composer3, "612@29801L5407,612@29762L5446");
                        AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, MealDetailScreenKt.AiEvaluationCard$lambda$19(mutableState), (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(304372133, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$AiEvaluationCard$1$1$4
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer7, Integer num) {
                                invoke(animatedVisibilityScope, composer7, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer7, int i1116) {
                                Function0<ComposeUiNode> function4;
                                Function0<ComposeUiNode> function5;
                                ArrayList arrayList;
                                Function0<ComposeUiNode> function6;
                                long scoreAverage;
                                ArrayList arrayList2;
                                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                ComposerKt.sourceInformation(composer7, "C613@29827L5359:MealDetailScreen.kt#y5tzrh");
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(304372133, i1116, -1, "com.foodrankchallenge.ui.screens.mealdetail.AiEvaluationCard.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:613)");
                                }
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_12 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(10));
                                AiEvaluation aiEvaluation2 = aiEvaluation;
                                List<EvaluationParameter> list2 = list;
                                ComposerKt.sourceInformationMarkerStart(composer7, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion8 = Modifier.INSTANCE;
                                Alignment.Horizontal start = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_12, start, composer7, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                int i22 = (48 << 3) & 112;
                                boolean z2 = false;
                                ComposerKt.sourceInformationMarkerStart(composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer7, 0);
                                CompositionLocalMap currentCompositionLocalMap11 = composer7.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer7, companion8);
                                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                int i23 = ((i22 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer7.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer7.startReusableNode();
                                if (composer7.getInserting()) {
                                    function4 = constructor6;
                                    composer7.createNode(function4);
                                } else {
                                    function4 = constructor6;
                                    composer7.useNode();
                                }
                                Composer composerM3677constructorimpl6 = Updater.m3677constructorimpl(composer7);
                                Updater.m3684setimpl(composerM3677constructorimpl6, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl6, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                                    composerM3677constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                    composerM3677constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash11);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl6, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                                int i24 = (i23 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                                int i25 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer7, 477919367, "C683@34426L734:MealDetailScreen.kt#y5tzrh");
                                composer7.startReplaceGroup(-1785700993);
                                ComposerKt.sourceInformation(composer7, "655@32649L11,655@32609L92");
                                if (!aiEvaluation2.getParameterScores().isEmpty()) {
                                    if (!list2.isEmpty()) {
                                        List<EvaluationParameter> list3 = list2;
                                        boolean z3 = false;
                                        ArrayList arrayList3 = new ArrayList();
                                        for (EvaluationParameter evaluationParameter : list3) {
                                            List<EvaluationParameter> list4 = list3;
                                            Double d = aiEvaluation2.getParameterScores().get(evaluationParameter.getName());
                                            Pair pair = d != null ? TuplesKt.to(evaluationParameter.getName(), Double.valueOf(d.doubleValue())) : null;
                                            if (pair != null) {
                                                arrayList2 = arrayList3;
                                                arrayList2.add(pair);
                                            } else {
                                                arrayList2 = arrayList3;
                                            }
                                            arrayList3 = arrayList2;
                                            z3 = z3;
                                            list3 = list4;
                                        }
                                        arrayList = arrayList3;
                                    } else {
                                        Set<Map.Entry<String, Double>> setEntrySet = aiEvaluation2.getParameterScores().entrySet();
                                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
                                        Set<Map.Entry<String, Double>> set = setEntrySet;
                                        Iterator<T> it = set.iterator();
                                        while (it.hasNext()) {
                                            Map.Entry entry = (Map.Entry) it.next();
                                            arrayList4.add(TuplesKt.to(entry.getKey(), entry.getValue()));
                                            setEntrySet = setEntrySet;
                                            set = set;
                                        }
                                        arrayList = arrayList4;
                                    }
                                    composer7.startReplaceGroup(-1785681711);
                                    ComposerKt.sourceInformation(composer7, "*625@30686L1856");
                                    ArrayList<Pair> arrayList5 = arrayList;
                                    boolean z4 = false;
                                    for (Pair pair2 : arrayList5) {
                                        String str8 = (String) pair2.component1();
                                        boolean z5 = z4;
                                        int i26 = i25;
                                        final double dDoubleValue = ((Number) pair2.component2()).doubleValue();
                                        ArrayList arrayList6 = arrayList;
                                        Iterable iterable = arrayList5;
                                        Alignment.Horizontal horizontal = start;
                                        MeasurePolicy measurePolicy = measurePolicyColumnMeasurePolicy7;
                                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                        Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                                        ComposerKt.sourceInformationMarkerStart(composer7, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                        MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically5, composer7, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                        ComposerKt.sourceInformationMarkerStart(composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                        int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer7, 0);
                                        CompositionLocalMap currentCompositionLocalMap12 = composer7.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer7, modifierFillMaxWidth$default);
                                        Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                                        int i27 = ((((438 << 3) & 112) << 6) & 896) | 6;
                                        int i28 = i22;
                                        ComposerKt.sourceInformationMarkerStart(composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                        if (!(composer7.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer7.startReusableNode();
                                        if (composer7.getInserting()) {
                                            function6 = constructor7;
                                            composer7.createNode(function6);
                                        } else {
                                            function6 = constructor7;
                                            composer7.useNode();
                                        }
                                        Composer composerM3677constructorimpl7 = Updater.m3677constructorimpl(composer7);
                                        boolean z6 = z2;
                                        Updater.m3684setimpl(composerM3677constructorimpl7, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m3684setimpl(composerM3677constructorimpl7, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (composerM3677constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                                            composerM3677constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                                            composerM3677constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash12);
                                        }
                                        Updater.m3684setimpl(composerM3677constructorimpl7, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i29 = (i27 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart(composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                        int i210 = ((438 >> 6) & 112) | 6;
                                        RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart(composer7, 1597226994, "C632@31151L10,633@31240L11,630@31024L366,645@32003L501,642@31811L693:MealDetailScreen.kt#y5tzrh");
                                        TextKt.m2717Text4IGK_g(str8, RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme(composer7, MaterialTheme.$stable).getOnSecondaryContainer(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getBodyMedium(), composer7, 0, 0, 65528);
                                        if (dDoubleValue >= 9.0d) {
                                            scoreAverage = ColorKt.getScoreExcellent();
                                        } else if (dDoubleValue >= 7.0d) {
                                            scoreAverage = ColorKt.getScoreGood();
                                        } else {
                                            scoreAverage = dDoubleValue >= 5.0d ? ColorKt.getScoreAverage() : ColorKt.getScorePoor();
                                        }
                                        SurfaceKt.m2567SurfaceT9BRK9s(null, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(6)), scoreAverage, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-540796752, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$AiEvaluationCard$1$1$4$1$1$1$1
                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer8, Integer num) {
                                                invoke(composer8, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer8, int i211) {
                                                ComposerKt.sourceInformation(composer8, "C648@32203L10,646@32049L413:MealDetailScreen.kt#y5tzrh");
                                                if ((i211 & 3) == 2 && composer8.getSkipping()) {
                                                    composer8.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-540796752, i211, -1, "com.foodrankchallenge.ui.screens.mealdetail.AiEvaluationCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:646)");
                                                }
                                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                                String str9 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                                                Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                                                TextKt.m2717Text4IGK_g(str9, PaddingKt.m685paddingVpY3zN4(Modifier.INSTANCE, Dp.m6666constructorimpl(8), Dp.m6666constructorimpl(3)), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getLabelMedium(), composer8, 196656, 0, 65500);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer7, 54), composer7, 12582912, 121);
                                        ComposerKt.sourceInformationMarkerEnd(composer7);
                                        ComposerKt.sourceInformationMarkerEnd(composer7);
                                        composer7.endNode();
                                        ComposerKt.sourceInformationMarkerEnd(composer7);
                                        ComposerKt.sourceInformationMarkerEnd(composer7);
                                        ComposerKt.sourceInformationMarkerEnd(composer7);
                                        arrayList5 = iterable;
                                        z4 = z5;
                                        arrayList = arrayList6;
                                        i25 = i26;
                                        start = horizontal;
                                        measurePolicyColumnMeasurePolicy7 = measurePolicy;
                                        i22 = i28;
                                        z2 = z6;
                                    }
                                    composer7.endReplaceGroup();
                                    long onSecondaryContainer19 = MaterialTheme.INSTANCE.getColorScheme(composer7, MaterialTheme.$stable).getOnSecondaryContainer();
                                    DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, Color.m4182copywmQWz5c(onSecondaryContainer19, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer19) : 0.1f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer19) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer19) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer19) : 0.0f), composer7, 0, 3);
                                }
                                composer7.endReplaceGroup();
                                composer7.startReplaceGroup(-1785612656);
                                ComposerKt.sourceInformation(composer7, "659@32876L772,671@33721L11,671@33681L92");
                                if (aiEvaluation2.getEstimatedKcal() > 0) {
                                    Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_13 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                                    ComposerKt.sourceInformationMarkerStart(composer7, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                    Modifier.Companion companion9 = Modifier.INSTANCE;
                                    MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_13, centerVertically6, composer7, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                    ComposerKt.sourceInformationMarkerStart(composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer7, 0);
                                    CompositionLocalMap currentCompositionLocalMap13 = composer7.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composer7, companion9);
                                    Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                                    int i211 = ((((432 << 3) & 112) << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!(composer7.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer7.startReusableNode();
                                    if (composer7.getInserting()) {
                                        function5 = constructor8;
                                        composer7.createNode(function5);
                                    } else {
                                        function5 = constructor8;
                                        composer7.useNode();
                                    }
                                    Composer composerM3677constructorimpl8 = Updater.m3677constructorimpl(composer7);
                                    Updater.m3684setimpl(composerM3677constructorimpl8, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3684setimpl(composerM3677constructorimpl8, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3677constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                                        composerM3677constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                                        composerM3677constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash13);
                                    }
                                    Updater.m3684setimpl(composerM3677constructorimpl8, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i30 = (i211 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart(composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                                    int i31 = ((432 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer7, -1255398225, "C663@33167L10,663@33124L65,666@33385L10,668@33544L11,664@33226L388:MealDetailScreen.kt#y5tzrh");
                                    TextKt.m2717Text4IGK_g("🔥", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getBodyMedium(), composer7, 6, 0, 65534);
                                    TextKt.m2717Text4IGK_g("Estimacion: ~" + aiEvaluation2.getEstimatedKcal() + " kcal", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer7, MaterialTheme.$stable).getOnSecondaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getBodyMedium(), composer7, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                                    ComposerKt.sourceInformationMarkerEnd(composer7);
                                    ComposerKt.sourceInformationMarkerEnd(composer7);
                                    composer7.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer7);
                                    ComposerKt.sourceInformationMarkerEnd(composer7);
                                    ComposerKt.sourceInformationMarkerEnd(composer7);
                                    long onSecondaryContainer110 = MaterialTheme.INSTANCE.getColorScheme(composer7, MaterialTheme.$stable).getOnSecondaryContainer();
                                    DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, Color.m4182copywmQWz5c(onSecondaryContainer110, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer110) : 0.1f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer110) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer110) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer110) : 0.0f), composer7, 0, 3);
                                }
                                composer7.endReplaceGroup();
                                composer7.startReplaceGroup(-1785579073);
                                ComposerKt.sourceInformation(composer7, "677@34078L10,679@34225L11,675@33946L364");
                                if (!StringsKt.isBlank(aiEvaluation2.getFeedback())) {
                                    String str9 = "\"" + aiEvaluation2.getFeedback() + "\"";
                                    TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getBodyMedium();
                                    int iM6245getItalic_LCdwA = FontStyle.INSTANCE.m6245getItalic_LCdwA();
                                    long onSecondaryContainer111 = MaterialTheme.INSTANCE.getColorScheme(composer7, MaterialTheme.$stable).getOnSecondaryContainer();
                                    TextKt.m2717Text4IGK_g(str9, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer111, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer111) : 0.8f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer111) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer111) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer111) : 0.0f), 0L, FontStyle.m6236boximpl(iM6245getItalic_LCdwA), (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium, composer7, 0, 0, 65514);
                                }
                                composer7.endReplaceGroup();
                                Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_14 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                                ComposerKt.sourceInformationMarkerStart(composer7, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                Modifier.Companion companion10 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_14, centerVertically7, composer7, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer7, 0);
                                CompositionLocalMap currentCompositionLocalMap14 = composer7.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composer7, companion10);
                                Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                                int i32 = ((((432 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer7.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer7.startReusableNode();
                                if (composer7.getInserting()) {
                                    composer7.createNode(constructor9);
                                } else {
                                    composer7.useNode();
                                }
                                Composer composerM3677constructorimpl9 = Updater.m3677constructorimpl(composer7);
                                Updater.m3684setimpl(composerM3677constructorimpl9, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl9, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl9.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                                    composerM3677constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                                    composerM3677constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash14);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl9, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                                int i33 = (i32 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                                int i34 = ((432 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer7, -1253877055, "C687@34705L10,687@34658L70,690@34916L10,692@35064L11,688@34761L369:MealDetailScreen.kt#y5tzrh");
                                TextKt.m2717Text4IGK_g(aiEvaluation2.getEmoji(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getTitleMedium(), composer7, 0, 0, 65534);
                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                String str10 = String.format("%.1f / 10", Arrays.copyOf(new Object[]{Double.valueOf(aiEvaluation2.getOverallScore())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                                TextKt.m2717Text4IGK_g(str10, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer7, MaterialTheme.$stable).getOnSecondaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getTitleMedium(), composer7, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                composer7.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                composer7.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, (i6 & 14) | 1572864, 30);
                        composer3.endReplaceGroup();
                    }
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash8);
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            int i1116 = (i117 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
            int i1117 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 473680458, "C537@25954L10,540@26123L11,535@25861L335,544@26310L10,545@26378L11,542@26217L234:MealDetailScreen.kt#y5tzrh");
            TextStyle labelSmall7 = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall();
            FontWeight bold4 = FontWeight.INSTANCE.getBold();
            long sp4 = TextUnitKt.getSp(1);
            long onSecondaryContainer19 = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSecondaryContainer();
            TextKt.m2717Text4IGK_g("EVALUACION IA", (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer19, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer19) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer19) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer19) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer19) : 0.0f), 0L, (FontStyle) null, bold4, (FontFamily) null, sp4, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall7, composer, 12779526, 0, 65370);
            TextStyle bodySmall13 = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall();
            long onSecondaryContainer110 = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSecondaryContainer();
            TextKt.m2717Text4IGK_g("Gemini Vision", (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer110, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer110) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer110) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer110) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer110) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall13, composer, 6, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.startReplaceGroup(-1487479511);
            ComposerKt.sourceInformation(composer, "549@26548L45");
            if (aiEvaluation != null) {
                MealCardKt.ScoreBadge(aiEvaluation.getOverallScore(), null, composer, 0, 2);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1487474702);
            ComposerKt.sourceInformation(composer, "552@26666L334");
            if (z) {
                i2 = 0;
                composer2 = composer;
                IconButtonKt.IconButton(function3, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(32)), false, null, null, ComposableSingletons$MealDetailScreenKt.INSTANCE.m7315getLambda9$app_debug(), composer2, 196656, 28);
            } else {
                composer2 = composer;
                i2 = 0;
            }
            composer2.endReplaceGroup();
            Composer composer7 = composer2;
            composer7.startReplaceGroup(-1487461480);
            ComposerKt.sourceInformation(composer7, "559@27118L24,559@27177L428,559@27097L508");
            if (aiEvaluation != null) {
                mutableState = r16;
            } else {
                mutableState = r16;
            }
            composer7.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer);
            r62.endNode();
            ComposerKt.sourceInformationMarkerEnd(r62);
            ComposerKt.sourceInformationMarkerEnd(r62);
            ComposerKt.sourceInformationMarkerEnd(r62);
            if (z) {
                composer3 = composer;
                composer3.startReplaceGroup(-950600294);
                ComposerKt.sourceInformation(composer3, "572@27709L755");
                Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_12 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion8 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_12, centerVertically5, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, str);
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, i2);
                CompositionLocalMap currentCompositionLocalMap11 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer3, companion8);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i1118 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor3);
                } else {
                    composer3.useNode();
                }
                composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer3);
                Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3677constructorimpl3.getInserting()) {
                }
                composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash11);
                Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                int i1119 = (i1118 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                int i11110 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, 1134199682, "C579@28095L11,576@27909L244,583@28293L10,584@28365L11,581@28178L264:MealDetailScreen.kt#y5tzrh");
                ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer(), Dp.m6666constructorimpl(2), 0L, 0, composer3, 390, 24);
                TextStyle bodySmall14 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall();
                long onSecondaryContainer111 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                TextKt.m2717Text4IGK_g("Analizando imagen con IA...", (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer111, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer111) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer111) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer111) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer111) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall14, composer3, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endReplaceGroup();
            } else {
                i3 = i2;
                composer3 = r62;
                str2 = str;
                if (aiEvaluation == null) {
                    composer3.startReplaceGroup(-949770021);
                    ComposerKt.sourceInformation(composer3, "589@28545L786");
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_13 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Modifier.Companion companion9 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_13, Alignment.INSTANCE.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, str2);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, i3);
                    CompositionLocalMap currentCompositionLocalMap12 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer3, companion9);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i11111 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor2);
                    } else {
                        composer3.useNode();
                    }
                    composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer3);
                    Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3677constructorimpl2.getInserting()) {
                    }
                    composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash12);
                    Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11112 = (i11111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                    int i11113 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1134917518, "C592@28799L10,593@28871L11,590@28628L320:MealDetailScreen.kt#y5tzrh");
                    if (str4 != 0) {
                        str3 = "Error al analizar la imagen";
                    } else {
                        str3 = "Evaluacion IA no disponible";
                    }
                    TextStyle bodySmall15 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall();
                    long onSecondaryContainer112 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                    TextKt.m2717Text4IGK_g(str3, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer112, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer112) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer112) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer112) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer112) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall15, composer3, 0, 0, 65530);
                    composer3.startReplaceGroup(-1487399716);
                    ComposerKt.sourceInformation(composer3, "598@29125L10,599@29202L11,596@29024L259");
                    if (str4 != 0) {
                        TextStyle labelSmall8 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall();
                        long onSecondaryContainer113 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                        TextKt.m2717Text4IGK_g(str4, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer113, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer113) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer113) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer113) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer113) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall8, composer3, 0, 0, 65530);
                    }
                    composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                } else if (aiEvaluation.getError() != null) {
                    composer3.startReplaceGroup(-948919722);
                    ComposerKt.sourceInformation(composer3, "607@29556L10,608@29624L11,605@29418L279");
                    String str8 = "No se pudo obtener la evaluacion IA: " + aiEvaluation.getError();
                    TextStyle bodySmall16 = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall();
                    long onSecondaryContainer114 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSecondaryContainer();
                    TextKt.m2717Text4IGK_g(str8, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer114, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer114) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer114) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer114) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer114) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall16, composer3, 0, 0, 65530);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(-948418297);
                    ComposerKt.sourceInformation(composer3, "612@29801L5407,612@29762L5446");
                    AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, MealDetailScreenKt.AiEvaluationCard$lambda$19(mutableState), (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(304372133, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$AiEvaluationCard$1$1$4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer8, Integer num) {
                            invoke(animatedVisibilityScope, composer8, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer8, int i11114) {
                            Function0<ComposeUiNode> function4;
                            Function0<ComposeUiNode> function5;
                            ArrayList arrayList;
                            Function0<ComposeUiNode> function6;
                            long scoreAverage;
                            ArrayList arrayList2;
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            ComposerKt.sourceInformation(composer8, "C613@29827L5359:MealDetailScreen.kt#y5tzrh");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(304372133, i11114, -1, "com.foodrankchallenge.ui.screens.mealdetail.AiEvaluationCard.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:613)");
                            }
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_14 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(10));
                            AiEvaluation aiEvaluation2 = aiEvaluation;
                            List<EvaluationParameter> list2 = list;
                            ComposerKt.sourceInformationMarkerStart(composer8, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion10 = Modifier.INSTANCE;
                            Alignment.Horizontal start = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_14, start, composer8, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            int i22 = (48 << 3) & 112;
                            boolean z2 = false;
                            ComposerKt.sourceInformationMarkerStart(composer8, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer8, 0);
                            CompositionLocalMap currentCompositionLocalMap13 = composer8.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composer8, companion10);
                            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                            int i23 = ((i22 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer8, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer8.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer8.startReusableNode();
                            if (composer8.getInserting()) {
                                function4 = constructor6;
                                composer8.createNode(function4);
                            } else {
                                function4 = constructor6;
                                composer8.useNode();
                            }
                            Composer composerM3677constructorimpl6 = Updater.m3677constructorimpl(composer8);
                            Updater.m3684setimpl(composerM3677constructorimpl6, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3684setimpl(composerM3677constructorimpl6, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3677constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                                composerM3677constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                composerM3677constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash13);
                            }
                            Updater.m3684setimpl(composerM3677constructorimpl6, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                            int i24 = (i23 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer8, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
                            int i25 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer8, 477919367, "C683@34426L734:MealDetailScreen.kt#y5tzrh");
                            composer8.startReplaceGroup(-1785700993);
                            ComposerKt.sourceInformation(composer8, "655@32649L11,655@32609L92");
                            if (!aiEvaluation2.getParameterScores().isEmpty()) {
                                if (!list2.isEmpty()) {
                                    List<EvaluationParameter> list3 = list2;
                                    boolean z3 = false;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (EvaluationParameter evaluationParameter : list3) {
                                        List<EvaluationParameter> list4 = list3;
                                        Double d = aiEvaluation2.getParameterScores().get(evaluationParameter.getName());
                                        Pair pair = d != null ? TuplesKt.to(evaluationParameter.getName(), Double.valueOf(d.doubleValue())) : null;
                                        if (pair != null) {
                                            arrayList2 = arrayList3;
                                            arrayList2.add(pair);
                                        } else {
                                            arrayList2 = arrayList3;
                                        }
                                        arrayList3 = arrayList2;
                                        z3 = z3;
                                        list3 = list4;
                                    }
                                    arrayList = arrayList3;
                                } else {
                                    Set<Map.Entry<String, Double>> setEntrySet = aiEvaluation2.getParameterScores().entrySet();
                                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
                                    Set<Map.Entry<String, Double>> set = setEntrySet;
                                    Iterator<T> it = set.iterator();
                                    while (it.hasNext()) {
                                        Map.Entry entry = (Map.Entry) it.next();
                                        arrayList4.add(TuplesKt.to(entry.getKey(), entry.getValue()));
                                        setEntrySet = setEntrySet;
                                        set = set;
                                    }
                                    arrayList = arrayList4;
                                }
                                composer8.startReplaceGroup(-1785681711);
                                ComposerKt.sourceInformation(composer8, "*625@30686L1856");
                                ArrayList<Pair> arrayList5 = arrayList;
                                boolean z4 = false;
                                for (Pair pair2 : arrayList5) {
                                    String str9 = (String) pair2.component1();
                                    boolean z5 = z4;
                                    int i26 = i25;
                                    final double dDoubleValue = ((Number) pair2.component2()).doubleValue();
                                    ArrayList arrayList6 = arrayList;
                                    Iterable iterable = arrayList5;
                                    Alignment.Horizontal horizontal = start;
                                    MeasurePolicy measurePolicy = measurePolicyColumnMeasurePolicy8;
                                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                    Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                                    ComposerKt.sourceInformationMarkerStart(composer8, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                    MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically6, composer8, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                    ComposerKt.sourceInformationMarkerStart(composer8, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer8, 0);
                                    CompositionLocalMap currentCompositionLocalMap14 = composer8.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composer8, modifierFillMaxWidth$default);
                                    Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                                    int i27 = ((((438 << 3) & 112) << 6) & 896) | 6;
                                    int i28 = i22;
                                    ComposerKt.sourceInformationMarkerStart(composer8, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!(composer8.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer8.startReusableNode();
                                    if (composer8.getInserting()) {
                                        function6 = constructor7;
                                        composer8.createNode(function6);
                                    } else {
                                        function6 = constructor7;
                                        composer8.useNode();
                                    }
                                    Composer composerM3677constructorimpl7 = Updater.m3677constructorimpl(composer8);
                                    boolean z6 = z2;
                                    Updater.m3684setimpl(composerM3677constructorimpl7, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3684setimpl(composerM3677constructorimpl7, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3677constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                                        composerM3677constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                                        composerM3677constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash14);
                                    }
                                    Updater.m3684setimpl(composerM3677constructorimpl7, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i29 = (i27 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart(composer8, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                    int i210 = ((438 >> 6) & 112) | 6;
                                    RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(composer8, 1597226994, "C632@31151L10,633@31240L11,630@31024L366,645@32003L501,642@31811L693:MealDetailScreen.kt#y5tzrh");
                                    TextKt.m2717Text4IGK_g(str9, RowScope.weight$default(rowScopeInstance7, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme(composer8, MaterialTheme.$stable).getOnSecondaryContainer(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getBodyMedium(), composer8, 0, 0, 65528);
                                    if (dDoubleValue >= 9.0d) {
                                        scoreAverage = ColorKt.getScoreExcellent();
                                    } else if (dDoubleValue >= 7.0d) {
                                        scoreAverage = ColorKt.getScoreGood();
                                    } else {
                                        scoreAverage = dDoubleValue >= 5.0d ? ColorKt.getScoreAverage() : ColorKt.getScorePoor();
                                    }
                                    SurfaceKt.m2567SurfaceT9BRK9s(null, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(6)), scoreAverage, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-540796752, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$AiEvaluationCard$1$1$4$1$1$1$1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer9, Integer num) {
                                            invoke(composer9, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer9, int i211) {
                                            ComposerKt.sourceInformation(composer9, "C648@32203L10,646@32049L413:MealDetailScreen.kt#y5tzrh");
                                            if ((i211 & 3) == 2 && composer9.getSkipping()) {
                                                composer9.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-540796752, i211, -1, "com.foodrankchallenge.ui.screens.mealdetail.AiEvaluationCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:646)");
                                            }
                                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                            String str10 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                                            Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                                            TextKt.m2717Text4IGK_g(str10, PaddingKt.m685paddingVpY3zN4(Modifier.INSTANCE, Dp.m6666constructorimpl(8), Dp.m6666constructorimpl(3)), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer9, MaterialTheme.$stable).getLabelMedium(), composer9, 196656, 0, 65500);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer8, 54), composer8, 12582912, 121);
                                    ComposerKt.sourceInformationMarkerEnd(composer8);
                                    ComposerKt.sourceInformationMarkerEnd(composer8);
                                    composer8.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer8);
                                    ComposerKt.sourceInformationMarkerEnd(composer8);
                                    ComposerKt.sourceInformationMarkerEnd(composer8);
                                    arrayList5 = iterable;
                                    z4 = z5;
                                    arrayList = arrayList6;
                                    i25 = i26;
                                    start = horizontal;
                                    measurePolicyColumnMeasurePolicy8 = measurePolicy;
                                    i22 = i28;
                                    z2 = z6;
                                }
                                composer8.endReplaceGroup();
                                long onSecondaryContainer115 = MaterialTheme.INSTANCE.getColorScheme(composer8, MaterialTheme.$stable).getOnSecondaryContainer();
                                DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, Color.m4182copywmQWz5c(onSecondaryContainer115, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer115) : 0.1f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer115) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer115) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer115) : 0.0f), composer8, 0, 3);
                            }
                            composer8.endReplaceGroup();
                            composer8.startReplaceGroup(-1785612656);
                            ComposerKt.sourceInformation(composer8, "659@32876L772,671@33721L11,671@33681L92");
                            if (aiEvaluation2.getEstimatedKcal() > 0) {
                                Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_15 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                                ComposerKt.sourceInformationMarkerStart(composer8, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                Modifier.Companion companion11 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_15, centerVertically7, composer8, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer8, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer8, 0);
                                CompositionLocalMap currentCompositionLocalMap15 = composer8.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composer8, companion11);
                                Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                                int i211 = ((((432 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer8, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer8.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer8.startReusableNode();
                                if (composer8.getInserting()) {
                                    function5 = constructor8;
                                    composer8.createNode(function5);
                                } else {
                                    function5 = constructor8;
                                    composer8.useNode();
                                }
                                Composer composerM3677constructorimpl8 = Updater.m3677constructorimpl(composer8);
                                Updater.m3684setimpl(composerM3677constructorimpl8, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl8, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                                    composerM3677constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                                    composerM3677constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash15);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl8, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                                int i30 = (i211 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer8, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                                int i31 = ((432 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer8, -1255398225, "C663@33167L10,663@33124L65,666@33385L10,668@33544L11,664@33226L388:MealDetailScreen.kt#y5tzrh");
                                TextKt.m2717Text4IGK_g("🔥", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getBodyMedium(), composer8, 6, 0, 65534);
                                TextKt.m2717Text4IGK_g("Estimacion: ~" + aiEvaluation2.getEstimatedKcal() + " kcal", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer8, MaterialTheme.$stable).getOnSecondaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getBodyMedium(), composer8, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                                ComposerKt.sourceInformationMarkerEnd(composer8);
                                ComposerKt.sourceInformationMarkerEnd(composer8);
                                composer8.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer8);
                                ComposerKt.sourceInformationMarkerEnd(composer8);
                                ComposerKt.sourceInformationMarkerEnd(composer8);
                                long onSecondaryContainer116 = MaterialTheme.INSTANCE.getColorScheme(composer8, MaterialTheme.$stable).getOnSecondaryContainer();
                                DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, Color.m4182copywmQWz5c(onSecondaryContainer116, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer116) : 0.1f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer116) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer116) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer116) : 0.0f), composer8, 0, 3);
                            }
                            composer8.endReplaceGroup();
                            composer8.startReplaceGroup(-1785579073);
                            ComposerKt.sourceInformation(composer8, "677@34078L10,679@34225L11,675@33946L364");
                            if (!StringsKt.isBlank(aiEvaluation2.getFeedback())) {
                                String str10 = "\"" + aiEvaluation2.getFeedback() + "\"";
                                TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getBodyMedium();
                                int iM6245getItalic_LCdwA = FontStyle.INSTANCE.m6245getItalic_LCdwA();
                                long onSecondaryContainer117 = MaterialTheme.INSTANCE.getColorScheme(composer8, MaterialTheme.$stable).getOnSecondaryContainer();
                                TextKt.m2717Text4IGK_g(str10, (Modifier) null, Color.m4182copywmQWz5c(onSecondaryContainer117, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSecondaryContainer117) : 0.8f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSecondaryContainer117) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSecondaryContainer117) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSecondaryContainer117) : 0.0f), 0L, FontStyle.m6236boximpl(iM6245getItalic_LCdwA), (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium, composer8, 0, 0, 65514);
                            }
                            composer8.endReplaceGroup();
                            Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_16 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                            ComposerKt.sourceInformationMarkerStart(composer8, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            Modifier.Companion companion12 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_16, centerVertically8, composer8, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer8, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer8, 0);
                            CompositionLocalMap currentCompositionLocalMap16 = composer8.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composer8, companion12);
                            Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                            int i32 = ((((432 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer8, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer8.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer8.startReusableNode();
                            if (composer8.getInserting()) {
                                composer8.createNode(constructor9);
                            } else {
                                composer8.useNode();
                            }
                            Composer composerM3677constructorimpl9 = Updater.m3677constructorimpl(composer8);
                            Updater.m3684setimpl(composerM3677constructorimpl9, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3684setimpl(composerM3677constructorimpl9, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3677constructorimpl9.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                                composerM3677constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                                composerM3677constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash16);
                            }
                            Updater.m3684setimpl(composerM3677constructorimpl9, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                            int i33 = (i32 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer8, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
                            int i34 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer8, -1253877055, "C687@34705L10,687@34658L70,690@34916L10,692@35064L11,688@34761L369:MealDetailScreen.kt#y5tzrh");
                            TextKt.m2717Text4IGK_g(aiEvaluation2.getEmoji(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getTitleMedium(), composer8, 0, 0, 65534);
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            String str11 = String.format("%.1f / 10", Arrays.copyOf(new Object[]{Double.valueOf(aiEvaluation2.getOverallScore())}, 1));
                            Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                            TextKt.m2717Text4IGK_g(str11, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer8, MaterialTheme.$stable).getOnSecondaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getTitleMedium(), composer8, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            composer8.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            composer8.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, (i6 & 14) | 1572864, 30);
                    composer3.endReplaceGroup();
                }
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: MealDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onNavigateBack;
        final /* synthetic */ MutableState<Boolean> $showDeleteDialog$delegate;
        final /* synthetic */ State<MealDetailUiState> $uiState$delegate;
        final /* synthetic */ MealDetailViewModel $viewModel;

        AnonymousClass4(MealDetailViewModel mealDetailViewModel, Function0<Unit> function0, MutableState<Boolean> mutableState, State<MealDetailUiState> state) {
            this.$viewModel = mealDetailViewModel;
            this.$onNavigateBack = function0;
            this.$showDeleteDialog$delegate = mutableState;
            this.$uiState$delegate = state;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MealDetailViewModel mealDetailViewModel, Function0 function0, MutableState mutableState) {
            MealDetailScreenKt.MealDetailScreen$lambda$5(mutableState, false);
            mealDetailViewModel.deleteMeal(function0);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C69@3120L145,73@3355L11,73@3311L62,74@3392L173,68@3082L483:MealDetailScreen.kt#y5tzrh");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1259704147, i, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreen.<anonymous> (MealDetailScreen.kt:68)");
            }
            composer.startReplaceGroup(-449543989);
            ComposerKt.sourceInformation(composer, "CC(remember):MealDetailScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(this.$viewModel) | composer.changed(this.$onNavigateBack);
            final MealDetailViewModel mealDetailViewModel = this.$viewModel;
            final Function0<Unit> function0 = this.$onNavigateBack;
            final MutableState<Boolean> mutableState = this.$showDeleteDialog$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MealDetailScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(mealDetailViewModel, function0, mutableState);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            Function0 function1 = (Function0) obj;
            composer.endReplaceGroup();
            ButtonColors buttonColorsM1833buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m1833buttonColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError(), 0L, 0L, 0L, composer, ButtonDefaults.$stable << 12, 14);
            final State<MealDetailUiState> state = this.$uiState$delegate;
            ButtonKt.Button(function1, null, false, null, buttonColorsM1833buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1197274813, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt.MealDetailScreen.4.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer composer2, int i2) {
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    ComposerKt.sourceInformation(composer2, "C:MealDetailScreen.kt#y5tzrh");
                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1197274813, i2, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreen.<anonymous>.<anonymous> (MealDetailScreen.kt:75)");
                    }
                    if (MealDetailScreenKt.MealDetailScreen$lambda$2(state).isDeleting()) {
                        composer2.startReplaceGroup(237396796);
                        ComposerKt.sourceInformation(composer2, "75@3438L67");
                        ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), 0L, Dp.m6666constructorimpl(2), 0L, 0, composer2, 390, 26);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(237399721);
                        ComposerKt.sourceInformation(composer2, "76@3531L16");
                        TextKt.m2717Text4IGK_g("Eliminar", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 6, 0, 131070);
                        composer2.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 805306368, 494);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: MealDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showDeleteDialog$delegate;

        AnonymousClass5(MutableState<Boolean> mutableState) {
            this.$showDeleteDialog$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            MealDetailScreenKt.MealDetailScreen$lambda$5(mutableState, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C80@3648L28,80@3627L71:MealDetailScreen.kt#y5tzrh");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(264058475, i, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreen.<anonymous> (MealDetailScreen.kt:80)");
            }
            composer.startReplaceGroup(-449527210);
            ComposerKt.sourceInformation(composer, "CC(remember):MealDetailScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showDeleteDialog$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MealDetailScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) obj, null, false, null, null, null, null, null, null, ComposableSingletons$MealDetailScreenKt.INSTANCE.m7307getLambda1$app_debug(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: MealDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass7 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onEvaluate;
        final /* synthetic */ State<MealDetailUiState> $uiState$delegate;
        final /* synthetic */ MealDetailViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass7(State<MealDetailUiState> state, MealDetailViewModel mealDetailViewModel, Function1<? super String, Unit> function1) {
            this.$uiState$delegate = state;
            this.$viewModel = mealDetailViewModel;
            this.$onEvaluate = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$22$lambda$21$lambda$11$lambda$10(MealDetailViewModel mealDetailViewModel) {
            mealDetailViewModel.toggleEvaluations();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$22$lambda$21$lambda$13$lambda$12(MealDetailViewModel mealDetailViewModel, int i) {
            mealDetailViewModel.updatePerceivedDigestion(i);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$22$lambda$21$lambda$15$lambda$14(MealDetailViewModel mealDetailViewModel) {
            mealDetailViewModel.retryAiEvaluation();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$22$lambda$21$lambda$19$lambda$18(Function1 function1, Meal meal) {
            function1.invoke(meal.getId());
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
            String str;
            final MealDetailViewModel mealDetailViewModel;
            Object obj2;
            Object obj3;
            Object obj4;
            Object obj5;
            Object obj6;
            Function0<ComposeUiNode> function4;
            long jM4182copywmQWz5c;
            Function0<ComposeUiNode> function5;
            Function0<ComposeUiNode> function6;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation(composer, "C:MealDetailScreen.kt#y5tzrh");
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
                ComposerKt.traceEventStart(2120669865, i3, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreen.<anonymous> (MealDetailScreen.kt:105)");
            }
            if (MealDetailScreenKt.MealDetailScreen$lambda$2(this.$uiState$delegate).isLoading()) {
                composer.startReplaceGroup(-1049479597);
                ComposerKt.sourceInformation(composer, "107@4631L149");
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
                ComposerKt.sourceInformationMarkerStart(composer, -1229348529, "C108@4735L27:MealDetailScreen.kt#y5tzrh");
                ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else if (MealDetailScreenKt.MealDetailScreen$lambda$2(this.$uiState$delegate).getMeal() == null) {
                composer.startReplaceGroup(-1049263310);
                ComposerKt.sourceInformation(composer, "112@4849L150");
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
                ComposerKt.sourceInformationMarkerStart(composer, -1229132242, "C113@4953L28:MealDetailScreen.kt#y5tzrh");
                TextKt.m2717Text4IGK_g("Comida no encontrada", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1048704132);
                ComposerKt.sourceInformation(composer, "119@5220L15,119@5189L47,125@5423L21,121@5254L11490");
                final Meal meal = MealDetailScreenKt.MealDetailScreen$lambda$2(this.$uiState$delegate).getMeal();
                Intrinsics.checkNotNull(meal);
                List<String> photoUrls = meal.getPhotoUrls();
                if (photoUrls.isEmpty()) {
                    photoUrls = CollectionsKt.listOf(meal.getPhotoUrl());
                }
                final List<String> list = photoUrls;
                composer.startReplaceGroup(-449476919);
                ComposerKt.sourceInformation(composer, "CC(remember):MealDetailScreen.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(list);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$7$$ExternalSyntheticLambda0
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
                MealDetailViewModel mealDetailViewModel2 = this.$viewModel;
                final Function1<String, Unit> function7 = this.$onEvaluate;
                State<MealDetailUiState> state = this.$uiState$delegate;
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
                ComposerKt.sourceInformationMarkerStart(composer, -1228203079, "C128@5541L5228,222@10791L5935:MealDetailScreen.kt#y5tzrh");
                Modifier modifierM717heightInVpY3zN4$default = SizeKt.m717heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(240), 0.0f, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierM717heightInVpY3zN4$default);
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
                ComposerKt.sourceInformationMarkerStart(composer, 2111959342, "C184@8590L432,193@9047L1700:MealDetailScreen.kt#y5tzrh");
                if (list.size() > 1) {
                    composer.startReplaceGroup(2111887111);
                    ComposerKt.sourceInformation(composer, "133@5847L796,130@5681L962,149@6725L1015");
                    PagerKt.m921HorizontalPageroI3XNZo(pagerStateRememberPagerState, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, 0, 0.0f, null, null, false, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1358662417, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$7$3$1$1
                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(PagerScope pagerScope, Integer num, Composer composer2, Integer num2) {
                            invoke(pagerScope, num.intValue(), composer2, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(PagerScope HorizontalPager, final int i16, Composer composer2, int i17) {
                            Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
                            ComposerKt.sourceInformation(composer2, "C136@6051L11,137@6105L508,134@5889L724:MealDetailScreen.kt#y5tzrh");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1358662417, i17, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:134)");
                            }
                            Modifier modifierM717heightInVpY3zN4$default2 = SizeKt.m717heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(240), 0.0f, 2, null);
                            long surface = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getSurface();
                            final List<String> list2 = list;
                            SurfaceKt.m2567SurfaceT9BRK9s(modifierM717heightInVpY3zN4$default2, null, surface, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1120534132, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$7$3$1$1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i18) {
                                    ComposerKt.sourceInformation(composer3, "C138@6143L436:MealDetailScreen.kt#y5tzrh");
                                    if ((i18 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1120534132, i18, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:138)");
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
                    Modifier modifierM688paddingqDBjuR0$default = PaddingKt.m688paddingqDBjuR0$default(boxScopeInstance3.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6666constructorimpl(8), 7, null);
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
                    ComposerKt.sourceInformationMarkerStart(composer, 1409466399, "C:MealDetailScreen.kt#y5tzrh");
                    composer.startReplaceGroup(-2032743324);
                    ComposerKt.sourceInformation(composer, "*156@7124L552");
                    int size = list.size();
                    int i19 = 0;
                    while (i19 < size) {
                        int i20 = i19;
                        int i21 = size;
                        boolean z2 = z;
                        char c2 = c;
                        Modifier modifierClip = ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, pagerStateRememberPagerState.getCurrentPage() == i20 ? Dp.m6666constructorimpl(8) : Dp.m6666constructorimpl(6)), RoundedCornerShapeKt.getCircleShape());
                        if (pagerStateRememberPagerState.getCurrentPage() == i20) {
                            jM4182copywmQWz5c = Color.INSTANCE.m4221getWhite0d7_KjU();
                        } else {
                            long jM4221getWhite0d7_KjU = Color.INSTANCE.m4221getWhite0d7_KjU();
                            jM4182copywmQWz5c = Color.m4182copywmQWz5c(jM4221getWhite0d7_KjU, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4221getWhite0d7_KjU) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4221getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4221getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4221getWhite0d7_KjU) : 0.0f);
                        }
                        BoxKt.Box(BackgroundKt.m239backgroundbw27NRU$default(modifierClip, jM4182copywmQWz5c, null, 2, null), composer, 0);
                        i19++;
                        z = z2;
                        size = i21;
                        c = c2;
                        modifierMaterializeModifier5 = modifierMaterializeModifier5;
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
                    composer.startReplaceGroup(2113948518);
                    ComposerKt.sourceInformation(composer, "170@7956L11,171@8006L480,168@7802L684");
                    SurfaceKt.m2567SurfaceT9BRK9s(SizeKt.m717heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(240), 0.0f, 2, null), null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurface(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1945672301, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$7$3$1$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            ComposerKt.sourceInformation(composer2, "C172@8040L416:MealDetailScreen.kt#y5tzrh");
                            if ((i22 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1945672301, i22, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:172)");
                            }
                            SingletonAsyncImageKt.m7034AsyncImagegl8XCv8(CollectionsKt.firstOrNull((List) list), null, SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, null, composer2, 1573296, 0, 4024);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 12582918, 122);
                    composer.endReplaceGroup();
                }
                Modifier modifierM715height3ABfNKs = SizeKt.m715height3ABfNKs(boxScopeInstance3.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getBottomStart()), Dp.m6666constructorimpl(80));
                Brush.Companion companion = Brush.INSTANCE;
                long jM4210getBlack0d7_KjU = Color.INSTANCE.m4210getBlack0d7_KjU();
                BoxKt.Box(BackgroundKt.background$default(modifierM715height3ABfNKs, Brush.Companion.m4141verticalGradient8A3gB4$default(companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m4174boximpl(Color.INSTANCE.m4219getTransparent0d7_KjU()), Color.m4174boximpl(Color.m4182copywmQWz5c(jM4210getBlack0d7_KjU, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4210getBlack0d7_KjU) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4210getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4210getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4210getBlack0d7_KjU) : 0.0f))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), composer, 0);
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
                ComposerKt.sourceInformationMarkerStart(composer, 1411769079, "C200@9505L11,198@9356L479,206@9864L94,209@10116L11,210@10194L527,207@9987L734:MealDetailScreen.kt#y5tzrh");
                Modifier modifierM239backgroundbw27NRU$default = BackgroundKt.m239backgroundbw27NRU$default(ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(32)), RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary(), null, 2, null);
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
                ComposerKt.sourceInformationMarkerStart(composer, -1796313637, "C203@9659L146:MealDetailScreen.kt#y5tzrh");
                String upperCase = StringsKt.take(meal.getAuthorName(), 1).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                TextKt.m2717Text4IGK_g(upperCase, (Modifier) null, Color.INSTANCE.m4221getWhite0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200064, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                TextKt.m2717Text4IGK_g(meal.getAuthorName(), (Modifier) null, Color.INSTANCE.m4221getWhite0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200064, 0, 131026);
                RoundedCornerShape roundedCornerShapeM967RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(6));
                long primaryContainer = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer();
                SurfaceKt.m2567SurfaceT9BRK9s(null, roundedCornerShapeM967RoundedCornerShape0680j_4, Color.m4182copywmQWz5c(primaryContainer, (14 & 1) != 0 ? Color.m4186getAlphaimpl(primaryContainer) : 0.9f, (14 & 2) != 0 ? Color.m4190getRedimpl(primaryContainer) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(primaryContainer) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(primaryContainer) : 0.0f), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1598259437, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$7$3$1$4$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i28) {
                        ComposerKt.sourceInformation(composer2, "C214@10476L10,216@10627L11,211@10228L463:MealDetailScreen.kt#y5tzrh");
                        if ((i28 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1598259437, i28, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:211)");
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
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_6 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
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
                ComposerKt.sourceInformationMarkerStart(composer, 2117318033, "C229@11177L10,230@11249L11,227@11014L289,304@15302L33,299@15004L357:MealDetailScreen.kt#y5tzrh");
                String str2 = new SimpleDateFormat("dd MMMM yyyy · HH:mm", new Locale("es")).format(meal.getCreatedAt());
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                TextKt.m2717Text4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
                composer.startReplaceGroup(483950109);
                ComposerKt.sourceInformation(composer, "237@11565L11,238@11643L1654,235@11435L1862");
                if (!meal.getEatingWithNames().isEmpty()) {
                    RoundedCornerShape roundedCornerShapeM967RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(10));
                    long primaryContainer2 = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer();
                    SurfaceKt.m2567SurfaceT9BRK9s(null, roundedCornerShapeM967RoundedCornerShape0680j_5, Color.m4182copywmQWz5c(primaryContainer2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(primaryContainer2) : 0.6f, (14 & 2) != 0 ? Color.m4190getRedimpl(primaryContainer2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(primaryContainer2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(primaryContainer2) : 0.0f), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-414081690, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$7$3$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i31) {
                            Function0<ComposeUiNode> function8;
                            ComposerKt.sourceInformation(composer2, "C239@11677L1590:MealDetailScreen.kt#y5tzrh");
                            if ((i31 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-414081690, i31, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:239)");
                            }
                            Modifier modifierM685paddingVpY3zN4 = PaddingKt.m685paddingVpY3zN4(Modifier.INSTANCE, Dp.m6666constructorimpl(12), Dp.m6666constructorimpl(8));
                            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_7 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                            Meal meal2 = meal;
                            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_7, centerVertically2, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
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
                                composer2.createNode(constructor9);
                            } else {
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
                            ComposerKt.sourceInformationMarkerStart(composer2, -1793931721, "C248@12295L11,244@12027L336,250@12400L833:MealDetailScreen.kt#y5tzrh");
                            IconKt.m2174Iconww6aTOc(PeopleKt.getPeople(Icons.Filled.INSTANCE), (String) null, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(18)), MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnPrimaryContainer(), composer2, 432, 0);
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
                            ComposerKt.sourceInformationMarkerStart(composer2, -889786204, "C253@12578L10,254@12667L11,251@12449L309,258@12956L10,260@13123L11,256@12799L396:MealDetailScreen.kt#y5tzrh");
                            TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall();
                            long onPrimaryContainer = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnPrimaryContainer();
                            TextKt.m2717Text4IGK_g("Comió con", (Modifier) null, Color.m4182copywmQWz5c(onPrimaryContainer, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onPrimaryContainer) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onPrimaryContainer) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onPrimaryContainer) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onPrimaryContainer) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, composer2, 6, 0, 65530);
                            TextKt.m2717Text4IGK_g(CollectionsKt.joinToString$default(meal2.getEatingWithNames(), ", ", null, null, 0, null, null, 62, null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnPrimaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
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
                    }, composer, 54), composer, 12582912, 121);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(484013222);
                ComposerKt.sourceInformation(composer, "271@13563L10,273@13701L11,269@13448L311");
                if (!StringsKt.isBlank(meal.getComment())) {
                    TextKt.m2717Text4IGK_g("\"" + meal.getComment() + "\"", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, FontStyle.m6236boximpl(FontStyle.INSTANCE.m6245getItalic_LCdwA()), (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyLarge(), composer, 0, 0, 65514);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(484028569);
                ComposerKt.sourceInformation(composer, "285@14318L33,279@13922L459");
                if (meal.getEvaluationCount() > 0) {
                    List<Evaluation> evaluations = MealDetailScreenKt.MealDetailScreen$lambda$2(state).getEvaluations();
                    List<EvaluationParameter> parameters = MealDetailScreenKt.MealDetailScreen$lambda$2(state).getParameters();
                    boolean showEvaluations = MealDetailScreenKt.MealDetailScreen$lambda$2(state).getShowEvaluations();
                    boolean zIsEvaluationsLoading = MealDetailScreenKt.MealDetailScreen$lambda$2(state).isEvaluationsLoading();
                    composer.startReplaceGroup(484042649);
                    str = "CC(remember):MealDetailScreen.kt#9igjgp";
                    ComposerKt.sourceInformation(composer, str);
                    mealDetailViewModel = mealDetailViewModel2;
                    boolean zChangedInstance2 = composer.changedInstance(mealDetailViewModel);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        obj6 = new Function0() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$7$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MealDetailScreenKt.AnonymousClass7.invoke$lambda$22$lambda$21$lambda$11$lambda$10(mealDetailViewModel);
                            }
                        };
                        composer.updateRememberedValue(obj6);
                    } else {
                        obj6 = objRememberedValue2;
                    }
                    composer.endReplaceGroup();
                    MealDetailScreenKt.HumanScoreCard(meal, evaluations, parameters, showEvaluations, zIsEvaluationsLoading, (Function0) obj6, composer, 0);
                } else {
                    str = "CC(remember):MealDetailScreen.kt#9igjgp";
                    mealDetailViewModel = mealDetailViewModel2;
                }
                composer.endReplaceGroup();
                MealDigestiveData digestiveData = MealDetailScreenKt.MealDetailScreen$lambda$2(state).getDigestiveData();
                composer.startReplaceGroup(484051811);
                ComposerKt.sourceInformation(composer, "294@14828L42,292@14694L206");
                if (Intrinsics.areEqual(meal.getAuthorId(), MealDetailScreenKt.MealDetailScreen$lambda$2(state).getCurrentUserId()) && digestiveData != null) {
                    composer.startReplaceGroup(484058978);
                    ComposerKt.sourceInformation(composer, str);
                    boolean zChangedInstance3 = composer.changedInstance(mealDetailViewModel);
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        obj5 = new Function1() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$7$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) {
                                return MealDetailScreenKt.AnonymousClass7.invoke$lambda$22$lambda$21$lambda$13$lambda$12(mealDetailViewModel, ((Integer) obj7).intValue());
                            }
                        };
                        composer.updateRememberedValue(obj5);
                    } else {
                        obj5 = objRememberedValue3;
                    }
                    composer.endReplaceGroup();
                    MealDetailScreenKt.MealDigestiveCard(digestiveData, (Function1) obj5, composer, 0);
                }
                composer.endReplaceGroup();
                AiEvaluation aiEvaluation = MealDetailScreenKt.MealDetailScreen$lambda$2(state).getAiEvaluation();
                boolean zIsAiLoading = MealDetailScreenKt.MealDetailScreen$lambda$2(state).isAiLoading();
                String aiError = MealDetailScreenKt.MealDetailScreen$lambda$2(state).getAiError();
                List<EvaluationParameter> parameters2 = MealDetailScreenKt.MealDetailScreen$lambda$2(state).getParameters();
                composer.startReplaceGroup(484074137);
                ComposerKt.sourceInformation(composer, str);
                boolean zChangedInstance4 = composer.changedInstance(mealDetailViewModel);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$7$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MealDetailScreenKt.AnonymousClass7.invoke$lambda$22$lambda$21$lambda$15$lambda$14(mealDetailViewModel);
                        }
                    };
                    composer.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue4;
                }
                composer.endReplaceGroup();
                MealDetailScreenKt.AiEvaluationCard(aiEvaluation, zIsAiLoading, aiError, parameters2, (Function0) obj2, composer, 0);
                composer.startReplaceGroup(484079045);
                ComposerKt.sourceInformation(composer, "");
                if (!Intrinsics.areEqual(meal.getAuthorId(), MealDetailScreenKt.MealDetailScreen$lambda$2(state).getCurrentUserId())) {
                    if (MealDetailScreenKt.MealDetailScreen$lambda$2(state).getHasEvaluated()) {
                        composer.startReplaceGroup(2121628799);
                        ComposerKt.sourceInformation(composer, "311@15617L2,310@15555L459");
                        Modifier modifierM715height3ABfNKs2 = SizeKt.m715height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(52));
                        RoundedCornerShape roundedCornerShapeM967RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(14));
                        composer.startReplaceGroup(484084186);
                        ComposerKt.sourceInformation(composer, str);
                        Object objRememberedValue5 = composer.rememberedValue();
                        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            obj4 = new Function0() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$7$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composer.updateRememberedValue(obj4);
                        } else {
                            obj4 = objRememberedValue5;
                        }
                        composer.endReplaceGroup();
                        ButtonKt.OutlinedButton((Function0) obj4, modifierM715height3ABfNKs2, false, roundedCornerShapeM967RoundedCornerShape0680j_6, null, null, null, null, null, ComposableSingletons$MealDetailScreenKt.INSTANCE.m7313getLambda7$app_debug(), composer, 805306806, 496);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(2122152172);
                        ComposerKt.sourceInformation(composer, "320@16138L23,319@16084L414");
                        composer.startReplaceGroup(484100879);
                        ComposerKt.sourceInformation(composer, str);
                        boolean zChanged = composer.changed(function7) | composer.changedInstance(meal);
                        Object objRememberedValue6 = composer.rememberedValue();
                        if (zChanged || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            obj3 = new Function0() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$7$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MealDetailScreenKt.AnonymousClass7.invoke$lambda$22$lambda$21$lambda$19$lambda$18(function7, meal);
                                }
                            };
                            composer.updateRememberedValue(obj3);
                        } else {
                            obj3 = objRememberedValue6;
                        }
                        composer.endReplaceGroup();
                        ButtonKt.Button((Function0) obj3, SizeKt.m715height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(52)), false, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(14)), null, null, null, null, null, ComposableSingletons$MealDetailScreenKt.INSTANCE.m7314getLambda8$app_debug(), composer, 805306416, 500);
                        composer.endReplaceGroup();
                    }
                }
                composer.endReplaceGroup();
                String error = MealDetailScreenKt.MealDetailScreen$lambda$2(state).getError();
                composer.startReplaceGroup(484115589);
                ComposerKt.sourceInformation(composer, "*330@16660L11,330@16629L49");
                if (error != null) {
                    TextKt.m2717Text4IGK_g(error, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDigestiveCard$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MealDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C07741 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MealDigestiveData $data;
        final /* synthetic */ MutableState<Boolean> $expanded$delegate;
        final /* synthetic */ Function1<Integer, Unit> $onUpdatePerceivedDigestion;

        /* JADX WARN: Multi-variable type inference failed */
        C07741(MealDigestiveData mealDigestiveData, MutableState<Boolean> mutableState, Function1<? super Integer, Unit> function1) {
            this.$data = mealDigestiveData;
            this.$expanded$delegate = mutableState;
            this.$onUpdatePerceivedDigestion = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$lambda$18$lambda$16$lambda$11$lambda$10$lambda$9(int i) {
            return i / 100.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$lambda$18$lambda$16$lambda$15$lambda$14$lambda$13(int i) {
            return i / 100.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$2$lambda$1$lambda$0(MutableState mutableState) {
            MealDetailScreenKt.MealDigestiveCard$lambda$24(mutableState, !MealDetailScreenKt.MealDigestiveCard$lambda$23(mutableState));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$7$lambda$6$lambda$5(Function1 function1, float f) {
            function1.invoke(Integer.valueOf((int) f));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope ElevatedCard, Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Object obj;
            boolean z;
            Function0<ComposeUiNode> function2;
            Function0<ComposeUiNode> function3;
            Function0<ComposeUiNode> function4;
            String str;
            long onSurfaceVariant;
            Object obj2;
            Function0<ComposeUiNode> function5;
            Function0<ComposeUiNode> function6;
            Function0<ComposeUiNode> function7;
            Object obj3;
            Function0<ComposeUiNode> function8;
            Function0<ComposeUiNode> function9;
            Object obj4;
            Intrinsics.checkNotNullParameter(ElevatedCard, "$this$ElevatedCard");
            ComposerKt.sourceInformation(composer, "C710@35500L4159:MealDetailScreen.kt#y5tzrh");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1190783315, i, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDigestiveCard.<anonymous> (MealDetailScreen.kt:710)");
            }
            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(10));
            MealDigestiveData mealDigestiveData = this.$data;
            final MutableState<Boolean> mutableState = this.$expanded$delegate;
            final Function1<Integer, Unit> function10 = this.$onUpdatePerceivedDigestion;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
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
            int i4 = ((54 >> 6) & 112) | 6;
            Composer composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, -1259572554, "C711@35608L496:MealDetailScreen.kt#y5tzrh");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i7 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -1404018374, "C712@35823L10,712@35764L111,713@35913L24,713@35972L118,713@35892L198:MealDetailScreen.kt#y5tzrh");
            TextKt.m2717Text4IGK_g("🍽️ Mi seguimiento digestivo", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), composer2, 196614, 0, 65502);
            composer2.startReplaceGroup(370355547);
            ComposerKt.sourceInformation(composer2, "CC(remember):MealDetailScreen.kt#9igjgp");
            Object objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDigestiveCard$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MealDetailScreenKt.C07741.invoke$lambda$18$lambda$2$lambda$1$lambda$0(mutableState);
                    }
                };
                composer2.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer2.endReplaceGroup();
            IconButtonKt.IconButton((Function0) obj, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(24)), false, null, null, ComposableLambdaKt.rememberComposableLambda(1202964298, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDigestiveCard$1$1$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i8) {
                    ComposerKt.sourceInformation(composer3, "C714@35994L78:MealDetailScreen.kt#y5tzrh");
                    if ((i8 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1202964298, i8, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDigestiveCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:714)");
                    }
                    IconKt.m2174Iconww6aTOc(MealDetailScreenKt.MealDigestiveCard$lambda$23(mutableState) ? ExpandLessKt.getExpandLess(Icons.Filled.INSTANCE) : ExpandMoreKt.getExpandMore(Icons.Filled.INSTANCE), (String) null, (Modifier) null, 0L, composer3, 48, 12);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, 196662, 28);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (MealDetailScreenKt.MealDigestiveCard$lambda$23(mutableState)) {
                composer2.startReplaceGroup(-1259089544);
                ComposerKt.sourceInformation(composer2, "718@36149L357,722@36523L1113,738@37872L946,748@38911L10,748@38956L11,748@38839L146");
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default2);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i8 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function2 = constructor3;
                    composer2.createNode(function2);
                } else {
                    function2 = constructor3;
                    composer2.useNode();
                }
                Composer composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer2);
                Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = (i8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i10 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1403528419, "C719@36301L10,719@36261L61,720@36392L10,720@36436L11,720@36343L145:MealDetailScreen.kt#y5tzrh");
                TextKt.m2717Text4IGK_g("Saciedad:", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 6, 0, 65534);
                TextKt.m2717Text4IGK_g(mealDigestiveData.getSatiety() + "/10", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(2));
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, companion);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i11 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function3 = constructor4;
                    composer2.createNode(function3);
                } else {
                    function3 = constructor4;
                    composer2.useNode();
                }
                Composer composerM3677constructorimpl4 = Updater.m3677constructorimpl(composer2);
                Updater.m3684setimpl(composerM3677constructorimpl4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3677constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3677constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3684setimpl(composerM3677constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = (i11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i13 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1403165688, "C723@36602L672,732@37368L42,732@37295L149,733@37544L10,733@37589L11,733@37465L153:MealDetailScreen.kt#y5tzrh");
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical spaceBetween3 = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween3, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default3);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i14 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function4 = constructor5;
                    composer2.createNode(function4);
                } else {
                    function4 = constructor5;
                    composer2.useNode();
                }
                Composer composerM3677constructorimpl5 = Updater.m3677constructorimpl(composer2);
                Updater.m3684setimpl(composerM3677constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM3677constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3677constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                Updater.m3684setimpl(composerM3677constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                int i15 = (i14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                int i16 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1014598261, "C724@36769L10,724@36718L72,727@36990L10,725@36815L437:MealDetailScreen.kt#y5tzrh");
                TextKt.m2717Text4IGK_g("Digestión percibida:", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 6, 0, 65534);
                if (mealDigestiveData.getPerceivedDigestion() != null) {
                    str = mealDigestiveData.getPerceivedDigestion() + "/10";
                } else {
                    str = "Sin registrar";
                }
                String str2 = str;
                TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                if (mealDigestiveData.getPerceivedDigestion() != null) {
                    composer2.startReplaceGroup(244377737);
                    ComposerKt.sourceInformation(composer2, "728@37099L11");
                    onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary();
                } else {
                    composer2.startReplaceGroup(244378994);
                    ComposerKt.sourceInformation(composer2, "728@37138L11");
                    onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                }
                composer2.endReplaceGroup();
                TextKt.m2717Text4IGK_g(str2, (Modifier) null, onSurfaceVariant, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Integer perceivedDigestion = mealDigestiveData.getPerceivedDigestion();
                float fIntValue = perceivedDigestion != null ? perceivedDigestion.intValue() : 5;
                composer2.startReplaceGroup(370402125);
                ComposerKt.sourceInformation(composer2, "CC(remember):MealDetailScreen.kt#9igjgp");
                boolean zChanged = composer2.changed(function10);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function1() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDigestiveCard$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return MealDetailScreenKt.C07741.invoke$lambda$18$lambda$7$lambda$6$lambda$5(function10, ((Float) obj5).floatValue());
                        }
                    };
                    composer2.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue2;
                }
                composer2.endReplaceGroup();
                SliderKt.Slider(fIntValue, (Function1) obj2, null, false, RangesKt.rangeTo(1.0f, 10.0f), 8, null, null, null, composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 460);
                TextKt.m2717Text4IGK_g("Ajusta cómo sentiste la digestión de esta comida", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (!mealDigestiveData.getTagIds().isEmpty()) {
                    final int iComputeInflammatory = DigestiveIndices.INSTANCE.computeInflammatory(mealDigestiveData.getTagIds());
                    final int iComputeDigestive = DigestiveIndices.INSTANCE.computeDigestive(mealDigestiveData.getTagIds());
                    Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_6 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default4);
                    Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    int i17 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function5 = constructor6;
                        composer2.createNode(function5);
                    } else {
                        function5 = constructor6;
                        composer2.useNode();
                    }
                    Composer composerM3677constructorimpl6 = Updater.m3677constructorimpl(composer2);
                    Updater.m3684setimpl(composerM3677constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                        composerM3677constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                        composerM3677constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i18 = (i17 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i19 = ((54 >> 6) & 112) | 6;
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1401794341, "C739@37991L391,743@38407L389:MealDetailScreen.kt#y5tzrh");
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                    Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                    int i20 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function6 = constructor7;
                        composer2.createNode(function6);
                    } else {
                        function6 = constructor7;
                        composer2.useNode();
                    }
                    Composer composerM3677constructorimpl7 = Updater.m3677constructorimpl(composer2);
                    Updater.m3684setimpl(composerM3677constructorimpl7, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                        composerM3677constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                        composerM3677constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                    int i21 = (i20 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i22 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1013284946, "C740@38049L187,741@38300L19,741@38265L91:MealDetailScreen.kt#y5tzrh");
                    Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical spaceBetween4 = Arrangement.INSTANCE.getSpaceBetween();
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(spaceBetween4, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap8 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default5);
                    Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                    int i23 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function7 = constructor8;
                        composer2.createNode(function7);
                    } else {
                        function7 = constructor8;
                        composer2.useNode();
                    }
                    Composer composerM3677constructorimpl8 = Updater.m3677constructorimpl(composer2);
                    Updater.m3684setimpl(composerM3677constructorimpl8, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                        composerM3677constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                        composerM3677constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash8);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                    int i24 = (i23 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                    int i25 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1500071874, "C740@38148L10,740@38106L64,740@38212L10,740@38172L62:MealDetailScreen.kt#y5tzrh");
                    TextKt.m2717Text4IGK_g("Inflamación", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 6, 0, 65534);
                    TextKt.m2717Text4IGK_g(String.valueOf(iComputeInflammatory), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.startReplaceGroup(244415797);
                    ComposerKt.sourceInformation(composer2, "CC(remember):MealDetailScreen.kt#9igjgp");
                    boolean zChanged2 = composer2.changed(iComputeInflammatory);
                    Object objRememberedValue3 = composer2.rememberedValue();
                    if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        obj3 = new Function0() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDigestiveCard$1$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(MealDetailScreenKt.C07741.invoke$lambda$18$lambda$16$lambda$11$lambda$10$lambda$9(iComputeInflammatory));
                            }
                        };
                        composer2.updateRememberedValue(obj3);
                    } else {
                        obj3 = objRememberedValue3;
                    }
                    composer2.endReplaceGroup();
                    ProgressIndicatorKt.m2395LinearProgressIndicatorGJbTh5U((Function0) obj3, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, 0, 0.0f, null, composer2, 48, 124);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap9 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default2);
                    Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                    int i26 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function8 = constructor9;
                        composer2.createNode(function8);
                    } else {
                        function8 = constructor9;
                        composer2.useNode();
                    }
                    Composer composerM3677constructorimpl9 = Updater.m3677constructorimpl(composer2);
                    Updater.m3684setimpl(composerM3677constructorimpl9, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl9.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                        composerM3677constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                        composerM3677constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash9);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                    int i27 = (i26 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    int i28 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1012872336, "C744@38465L185,745@38714L19,745@38679L91:MealDetailScreen.kt#y5tzrh");
                    Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical spaceBetween5 = Arrangement.INSTANCE.getSpaceBetween();
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(spaceBetween5, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap10 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default6);
                    Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int i29 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function9 = constructor10;
                        composer2.createNode(function9);
                    } else {
                        function9 = constructor10;
                        composer2.useNode();
                    }
                    Composer composerM3677constructorimpl10 = Updater.m3677constructorimpl(composer2);
                    Updater.m3684setimpl(composerM3677constructorimpl10, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl10.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl10.rememberedValue(), Integer.valueOf(currentCompositeKeyHash10))) {
                        composerM3677constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                        composerM3677constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash10);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                    int i30 = (i29 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                    int i31 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1500484484, "C744@38562L10,744@38522L62,744@38626L10,744@38586L62:MealDetailScreen.kt#y5tzrh");
                    TextKt.m2717Text4IGK_g("Digestivo", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 6, 0, 65534);
                    TextKt.m2717Text4IGK_g(String.valueOf(iComputeDigestive), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.startReplaceGroup(244429045);
                    ComposerKt.sourceInformation(composer2, "CC(remember):MealDetailScreen.kt#9igjgp");
                    boolean zChanged3 = composer2.changed(iComputeDigestive);
                    Object objRememberedValue4 = composer2.rememberedValue();
                    if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        obj4 = new Function0() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDigestiveCard$1$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(MealDetailScreenKt.C07741.invoke$lambda$18$lambda$16$lambda$15$lambda$14$lambda$13(iComputeDigestive));
                            }
                        };
                        composer2.updateRememberedValue(obj4);
                    } else {
                        obj4 = objRememberedValue4;
                    }
                    composer2.endReplaceGroup();
                    ProgressIndicatorKt.m2395LinearProgressIndicatorGJbTh5U((Function0) obj4, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, 0, 0.0f, null, composer2, 48, 124);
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
                    composer2 = composer2;
                    TextKt.m2717Text4IGK_g("Indicadores orientativos, no diagnósticos", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 6, 0, 65530);
                }
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1256290740);
                ComposerKt.sourceInformation(composer2, "758@39545L10,758@39589L11,752@39116L519");
                int size = mealDigestiveData.getTagIds().size() + mealDigestiveData.getCustomTagNames().size();
                StringBuilder sb = new StringBuilder();
                if (size > 0) {
                    z = true;
                    sb.append(size + " etiqueta" + (size != 1 ? "s" : ""));
                } else {
                    z = true;
                }
                if (mealDigestiveData.getPerceivedDigestion() != null) {
                    if (size > 0) {
                        sb.append(" · ");
                    }
                    sb.append("Digestión " + mealDigestiveData.getPerceivedDigestion() + "/10");
                }
                if (sb.length() == 0 ? z : false) {
                    sb.append("Toca para ver detalles");
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                TextKt.m2717Text4IGK_g(string, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 0, 65530);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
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
    public static final void AiEvaluationCard(final AiEvaluation aiEvaluation, final boolean z, final String str, final List<EvaluationParameter> list, final Function0<Unit> function0, Composer composer, final int i) {
        Object objMutableStateOf$default;
        Composer composerStartRestartGroup = composer.startRestartGroup(201627556);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AiEvaluationCard)P(1,2!1,4)518@25132L33,523@25336L11,523@25294L73,524@25374L9882,520@25171L10085:MealDetailScreen.kt#y5tzrh");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(aiEvaluation) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(201627556, i2, -1, "com.foodrankchallenge.ui.screens.mealdetail.AiEvaluationCard (MealDetailScreen.kt:517)");
            }
            composerStartRestartGroup.startReplaceGroup(-467448688);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):MealDetailScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue;
            }
            composerStartRestartGroup.endReplaceGroup();
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(16)), CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSecondaryContainer(), 0L, 0L, 0L, composerStartRestartGroup, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(-1834453482, true, new AnonymousClass1(z, aiEvaluation, function0, (MutableState) objMutableStateOf$default, str, list), composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MealDetailScreenKt.AiEvaluationCard$lambda$21(aiEvaluation, z, str, list, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AiEvaluationCard$lambda$19(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AiEvaluationCard$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiEvaluationCard$lambda$21(AiEvaluation aiEvaluation, boolean z, String str, List list, Function0 function0, int i, Composer composer, int i2) {
        AiEvaluationCard(aiEvaluation, z, str, list, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EvaluationDetailItem(final Evaluation evaluation, final List<EvaluationParameter> list, Composer composer, final int i) {
        Object objMutableStateOf$default;
        Object obj;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1241322585);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EvaluationDetailItem)414@20221L33,421@20550L11,420@20495L112,423@20627L24,424@20658L4258,418@20416L4500:MealDetailScreen.kt#y5tzrh");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(evaluation) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1241322585, i2, -1, "com.foodrankchallenge.ui.screens.mealdetail.EvaluationDetailItem (MealDetailScreen.kt:413)");
            }
            composerStartRestartGroup.startReplaceGroup(1014131420);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):MealDetailScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue;
            }
            final MutableState mutableState = (MutableState) objMutableStateOf$default;
            composerStartRestartGroup.endReplaceGroup();
            List<EvaluationParameter> list2 = list;
            final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
            for (EvaluationParameter evaluationParameter : list2) {
                int i3 = i2;
                Pair pair = TuplesKt.to(evaluationParameter.getId(), evaluationParameter.getName());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
                list2 = list2;
                i2 = i3;
            }
            final double dAverageOfInt = evaluation.getScores().isEmpty() ? 0.0d : CollectionsKt.averageOfInt(evaluation.getScores().values());
            RoundedCornerShape roundedCornerShapeM967RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12));
            CardDefaults cardDefaults = CardDefaults.INSTANCE;
            long primaryContainer = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimaryContainer();
            CardColors cardColorsM1853cardColorsro_MJ88 = cardDefaults.m1853cardColorsro_MJ88(Color.m4182copywmQWz5c(primaryContainer, (14 & 1) != 0 ? Color.m4186getAlphaimpl(primaryContainer) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(primaryContainer) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(primaryContainer) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(primaryContainer) : 0.0f), 0L, 0L, 0L, composerStartRestartGroup, CardDefaults.$stable << 12, 14);
            composerStartRestartGroup.startReplaceGroup(1014144403);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):MealDetailScreen.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MealDetailScreenKt.EvaluationDetailItem$lambda$16$lambda$15(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue2;
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            CardKt.Card((Function0) obj, null, false, roundedCornerShapeM967RoundedCornerShape0680j_4, cardColorsM1853cardColorsro_MJ88, null, null, null, ComposableLambdaKt.rememberComposableLambda(-160481660, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt.EvaluationDetailItem.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope Card, Composer composer3, int i4) {
                    Function0<ComposeUiNode> function0;
                    Function0<ComposeUiNode> function1;
                    Function0<ComposeUiNode> function2;
                    long scoreAverage;
                    Intrinsics.checkNotNullParameter(Card, "$this$Card");
                    ComposerKt.sourceInformation(composer3, "C425@20668L4242:MealDetailScreen.kt#y5tzrh");
                    if ((i4 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-160481660, i4, -1, "com.foodrankchallenge.ui.screens.mealdetail.EvaluationDetailItem.<anonymous> (MealDetailScreen.kt:425)");
                    }
                    Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(12));
                    final Evaluation evaluation2 = evaluation;
                    final double d = dAverageOfInt;
                    MutableState<Boolean> mutableState2 = mutableState;
                    final List<EvaluationParameter> list3 = list;
                    final Map<String, String> map = linkedHashMap;
                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM684padding3ABfNKs);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i5 = ((((6 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function0 = constructor;
                        composer3.createNode(function0);
                    } else {
                        function0 = constructor;
                        composer3.useNode();
                    }
                    Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composer3);
                    Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = (i5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    int i7 = ((6 >> 6) & 112) | 6;
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 469021386, "C426@20740L2085,467@22878L2022,467@22839L2061:MealDetailScreen.kt#y5tzrh");
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i8 = ((((438 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function1 = constructor2;
                        composer3.createNode(function1);
                    } else {
                        function1 = constructor2;
                        composer3.useNode();
                    }
                    Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer3);
                    Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = (i8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i10 = ((438 >> 6) & 112) | 6;
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -864693362, "C431@20958L654,442@21629L1182:MealDetailScreen.kt#y5tzrh");
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int i11 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function2 = constructor3;
                        composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        composer3.useNode();
                    }
                    Composer composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer3);
                    Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i12 = (i11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i13 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1452410637, "C432@21072L10,434@21199L11,432@21019L211:MealDetailScreen.kt#y5tzrh");
                    TextKt.m2717Text4IGK_g(evaluation2.getEvaluatorName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnPrimaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodyMedium(), composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                    composer3.startReplaceGroup(-2031350834);
                    ComposerKt.sourceInformation(composer3, "437@21392L10,439@21522L11,436@21311L261");
                    if (!StringsKt.isBlank(evaluation2.getNote())) {
                        String str = "\"" + evaluation2.getNote() + "\"";
                        TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall();
                        int iM6245getItalic_LCdwA = FontStyle.INSTANCE.m6245getItalic_LCdwA();
                        long onPrimaryContainer = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnPrimaryContainer();
                        TextKt.m2717Text4IGK_g(str, (Modifier) null, Color.m4182copywmQWz5c(onPrimaryContainer, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onPrimaryContainer) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onPrimaryContainer) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onPrimaryContainer) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onPrimaryContainer) : 0.0f), 0L, FontStyle.m6236boximpl(iM6245getItalic_LCdwA), (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, composer3, 0, 0, 65514);
                    }
                    composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, centerVertically2, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, companion);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int i14 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor4);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM3677constructorimpl4 = Updater.m3677constructorimpl(composer3);
                    Updater.m3684setimpl(composerM3677constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        composerM3677constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM3677constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i15 = (i14 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i16 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1453210840, "C452@22141L309,452@22079L371,462@22722L11,458@22471L322:MealDetailScreen.kt#y5tzrh");
                    if (d >= 9.0d) {
                        scoreAverage = ColorKt.getScoreExcellent();
                    } else if (d >= 7.0d) {
                        scoreAverage = ColorKt.getScoreGood();
                    } else {
                        scoreAverage = d >= 5.0d ? ColorKt.getScoreAverage() : ColorKt.getScorePoor();
                    }
                    SurfaceKt.m2567SurfaceT9BRK9s(null, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(8)), scoreAverage, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-544723189, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$EvaluationDetailItem$2$1$1$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                            invoke(composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i17) {
                            ComposerKt.sourceInformation(composer4, "C455@22347L10,453@22167L261:MealDetailScreen.kt#y5tzrh");
                            if ((i17 & 3) == 2 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-544723189, i17, -1, "com.foodrankchallenge.ui.screens.mealdetail.EvaluationDetailItem.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:453)");
                            }
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                            TextKt.m2717Text4IGK_g(str2, PaddingKt.m685paddingVpY3zN4(Modifier.INSTANCE, Dp.m6666constructorimpl(8), Dp.m6666constructorimpl(3)), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getLabelMedium(), composer4, 196656, 0, 65500);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 12582912, 121);
                    ImageVector expandLess = MealDetailScreenKt.EvaluationDetailItem$lambda$12(mutableState2) ? ExpandLessKt.getExpandLess(Icons.Filled.INSTANCE) : ExpandMoreKt.getExpandMore(Icons.Filled.INSTANCE);
                    Modifier modifierM729size3ABfNKs = SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                    long onPrimaryContainer2 = MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnPrimaryContainer();
                    IconKt.m2174Iconww6aTOc(expandLess, (String) null, modifierM729size3ABfNKs, Color.m4182copywmQWz5c(onPrimaryContainer2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onPrimaryContainer2) : 0.6f, (14 & 2) != 0 ? Color.m4190getRedimpl(onPrimaryContainer2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onPrimaryContainer2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onPrimaryContainer2) : 0.0f), composer3, 432, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, MealDetailScreenKt.EvaluationDetailItem$lambda$12(mutableState2), (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(967630454, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$EvaluationDetailItem$2$1$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer4, Integer num) {
                            invoke(animatedVisibilityScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer4, int i17) {
                            Function0<ComposeUiNode> function3;
                            ArrayList arrayList;
                            long scoreAverage2;
                            Function0<ComposeUiNode> function4;
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            ComposerKt.sourceInformation(composer4, "C468@22896L1990:MealDetailScreen.kt#y5tzrh");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(967630454, i17, -1, "com.foodrankchallenge.ui.screens.mealdetail.EvaluationDetailItem.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:468)");
                            }
                            Modifier modifierM688paddingqDBjuR0$default = PaddingKt.m688paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6666constructorimpl(8), 0.0f, 0.0f, 13, null);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(4));
                            List<EvaluationParameter> list4 = list3;
                            Evaluation evaluation3 = evaluation2;
                            Map<String, String> map2 = map;
                            char c = '6';
                            ComposerKt.sourceInformationMarkerStart(composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer4, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            String str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                            ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                            CompositionLocalMap currentCompositionLocalMap5 = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer4, modifierM688paddingqDBjuR0$default);
                            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                            int i18 = ((((54 << 3) & 112) << 6) & 896) | 6;
                            String str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                            ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                function3 = constructor5;
                                composer4.createNode(function3);
                            } else {
                                function3 = constructor5;
                                composer4.useNode();
                            }
                            Composer composerM3677constructorimpl5 = Updater.m3677constructorimpl(composer4);
                            Updater.m3684setimpl(composerM3677constructorimpl5, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3684setimpl(composerM3677constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3677constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                                composerM3677constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                composerM3677constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                            }
                            Updater.m3684setimpl(composerM3677constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                            int i19 = (i18 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                            int i20 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer4, 1454542724, "C:MealDetailScreen.kt#y5tzrh");
                            if (!list4.isEmpty()) {
                                List<EvaluationParameter> list5 = list4;
                                boolean z = false;
                                ArrayList arrayList2 = new ArrayList();
                                for (EvaluationParameter evaluationParameter2 : list5) {
                                    List<EvaluationParameter> list6 = list5;
                                    Integer num = evaluation3.getScores().get(evaluationParameter2.getId());
                                    Pair pair2 = num != null ? TuplesKt.to(evaluationParameter2.getName(), Integer.valueOf(num.intValue())) : null;
                                    if (pair2 != null) {
                                        arrayList2.add(pair2);
                                    }
                                    list5 = list6;
                                    z = z;
                                }
                                arrayList = arrayList2;
                            } else {
                                Map<String, Integer> scores = evaluation3.getScores();
                                boolean z2 = false;
                                ArrayList arrayList3 = new ArrayList(scores.size());
                                for (Map.Entry<String, Integer> entry : scores.entrySet()) {
                                    Map<String, Integer> map3 = scores;
                                    String key = entry.getKey();
                                    int iIntValue = entry.getValue().intValue();
                                    String str4 = map2.get(key);
                                    if (str4 != null) {
                                        key = str4;
                                    }
                                    arrayList3.add(TuplesKt.to(key, Integer.valueOf(iIntValue)));
                                    scores = map3;
                                    z2 = z2;
                                }
                                arrayList = arrayList3;
                            }
                            composer4.startReplaceGroup(-2031275485);
                            ComposerKt.sourceInformation(composer4, "*488@23916L930");
                            ArrayList arrayList4 = arrayList;
                            boolean z3 = false;
                            Iterator it = arrayList4.iterator();
                            while (it.hasNext()) {
                                Pair pair3 = (Pair) it.next();
                                String str5 = (String) pair3.component1();
                                ArrayList arrayList5 = arrayList;
                                final int iIntValue2 = ((Number) pair3.component2()).intValue();
                                Iterable iterable = arrayList4;
                                if (iIntValue2 >= 9) {
                                    scoreAverage2 = ColorKt.getScoreExcellent();
                                } else if (iIntValue2 >= 7) {
                                    scoreAverage2 = ColorKt.getScoreGood();
                                } else {
                                    scoreAverage2 = iIntValue2 >= 5 ? ColorKt.getScoreAverage() : ColorKt.getScorePoor();
                                }
                                boolean z4 = z3;
                                Iterator it2 = it;
                                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                                char c2 = c;
                                ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically3, composer4, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, str2);
                                int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                CompositionLocalMap currentCompositionLocalMap6 = composer4.getCurrentCompositionLocalMap();
                                String str6 = str2;
                                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer4, modifierFillMaxWidth$default2);
                                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                int i21 = ((((438 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer4, -692256719, str3);
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer4.startReusableNode();
                                if (composer4.getInserting()) {
                                    function4 = constructor6;
                                    composer4.createNode(function4);
                                } else {
                                    function4 = constructor6;
                                    composer4.useNode();
                                }
                                String str7 = str3;
                                Composer composerM3677constructorimpl6 = Updater.m3677constructorimpl(composer4);
                                Updater.m3684setimpl(composerM3677constructorimpl6, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                                    composerM3677constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                    composerM3677constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                                int i22 = (i21 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                int i23 = ((438 >> 6) & 112) | 6;
                                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer4, -1518746724, "C493@24232L10,494@24308L11,493@24194L209,496@24494L326,496@24432L388:MealDetailScreen.kt#y5tzrh");
                                TextKt.m2717Text4IGK_g(str5, RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme(composer4, MaterialTheme.$stable).getOnPrimaryContainer(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), composer4, 0, 0, 65528);
                                SurfaceKt.m2567SurfaceT9BRK9s(null, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(6)), scoreAverage2, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-723390906, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$EvaluationDetailItem$2$1$2$1$1$1$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num2) {
                                        invoke(composer5, num2.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer5, int i24) {
                                        ComposerKt.sourceInformation(composer5, "C499@24702L10,497@24528L262:MealDetailScreen.kt#y5tzrh");
                                        if ((i24 & 3) == 2 && composer5.getSkipping()) {
                                            composer5.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-723390906, i24, -1, "com.foodrankchallenge.ui.screens.mealdetail.EvaluationDetailItem.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:497)");
                                        }
                                        TextKt.m2717Text4IGK_g(String.valueOf(iIntValue2), PaddingKt.m685paddingVpY3zN4(Modifier.INSTANCE, Dp.m6666constructorimpl(6), Dp.m6666constructorimpl(2)), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getLabelSmall(), composer5, 196656, 0, 65500);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer4, 54), composer4, 12582912, 121);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                arrayList4 = iterable;
                                arrayList = arrayList5;
                                z3 = z4;
                                it = it2;
                                c = c2;
                                str2 = str6;
                                str3 = str7;
                            }
                            composer4.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, (i7 & 14) | 1572864, 30);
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
            }, composerStartRestartGroup, 54), composer2, 100663302, 230);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return MealDetailScreenKt.EvaluationDetailItem$lambda$17(evaluation, list, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean EvaluationDetailItem$lambda$12(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void EvaluationDetailItem$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EvaluationDetailItem$lambda$16$lambda$15(MutableState mutableState) {
        EvaluationDetailItem$lambda$13(mutableState, !EvaluationDetailItem$lambda$12(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EvaluationDetailItem$lambda$17(Evaluation evaluation, List list, int i, Composer composer, int i2) {
        EvaluationDetailItem(evaluation, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HumanScoreCard(final Meal meal, final List<Evaluation> list, final List<EvaluationParameter> list2, final boolean z, final boolean z2, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1422420335);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(HumanScoreCard)P(2!1,4,5)350@17166L11,350@17124L71,351@17202L2885,348@17045L3042:MealDetailScreen.kt#y5tzrh");
        int i3 = i;
        if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(meal) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(list2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            i2 = i3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1422420335, i3, -1, "com.foodrankchallenge.ui.screens.mealdetail.HumanScoreCard (MealDetailScreen.kt:347)");
            }
            i2 = i3;
            CardKt.Card(null, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(16)), CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimaryContainer(), 0L, 0L, 0L, composerStartRestartGroup, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(1214283267, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt.HumanScoreCard.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope Card, Composer composer2, int i4) {
                    Function0<ComposeUiNode> function1;
                    Function0<ComposeUiNode> function2;
                    Function0<ComposeUiNode> function3;
                    Function0<ComposeUiNode> function4;
                    Intrinsics.checkNotNullParameter(Card, "$this$Card");
                    ComposerKt.sourceInformation(composer2, "C352@17212L2869:MealDetailScreen.kt#y5tzrh");
                    if ((i4 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1214283267, i4, -1, "com.foodrankchallenge.ui.screens.mealdetail.HumanScoreCard.<anonymous> (MealDetailScreen.kt:352)");
                    }
                    Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(16));
                    Function0<Unit> function5 = function0;
                    final boolean z3 = z;
                    Meal meal2 = meal;
                    final boolean z4 = z2;
                    final List<Evaluation> list3 = list;
                    final List<EvaluationParameter> list4 = list2;
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM684padding3ABfNKs);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i5 = ((((6 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function1 = constructor;
                        composer2.createNode(function1);
                    } else {
                        function1 = constructor;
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
                    int i6 = (i5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    int i7 = ((6 >> 6) & 112) | 6;
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 702151794, "C353@17284L1295,380@18771L646,377@18637L780,395@19477L594,395@19431L640:MealDetailScreen.kt#y5tzrh");
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i8 = ((((438 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function2 = constructor2;
                        composer2.createNode(function2);
                    } else {
                        function2 = constructor2;
                        composer2.useNode();
                    }
                    Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer2);
                    Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = (i8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i10 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1271145649, "C358@17502L567,367@18086L479:MealDetailScreen.kt#y5tzrh");
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, companion);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int i11 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function3 = constructor3;
                        composer2.createNode(function3);
                    } else {
                        function3 = constructor3;
                        composer2.useNode();
                    }
                    Composer composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer2);
                    Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i12 = (i11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i13 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1908482895, "C359@17578L10,361@17723L11,359@17531L242,363@17892L10,365@18020L11,362@17794L257:MealDetailScreen.kt#y5tzrh");
                    TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall();
                    FontWeight bold = FontWeight.INSTANCE.getBold();
                    long sp = TextUnitKt.getSp(1);
                    long onPrimaryContainer = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnPrimaryContainer();
                    TextKt.m2717Text4IGK_g("PUNTUACION MEDIA", (Modifier) null, Color.m4182copywmQWz5c(onPrimaryContainer, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onPrimaryContainer) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onPrimaryContainer) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onPrimaryContainer) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onPrimaryContainer) : 0.0f), 0L, (FontStyle) null, bold, (FontFamily) null, sp, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, composer2, 12779526, 0, 65370);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format("%.1f / 10", Arrays.copyOf(new Object[]{Double.valueOf(meal2.getAverageScore())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    TextKt.m2717Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnPrimaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineMedium(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Alignment.Horizontal end = Alignment.INSTANCE.getEnd();
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), end, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, companion2);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int i14 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function4 = constructor4;
                        composer2.createNode(function4);
                    } else {
                        function4 = constructor4;
                        composer2.useNode();
                    }
                    Composer composerM3677constructorimpl4 = Updater.m3677constructorimpl(composer2);
                    Updater.m3684setimpl(composerM3677constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        composerM3677constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM3677constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i15 = (i14 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i16 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1909095052, "C368@18206L10,370@18334L11,368@18152L213,371@18429L10,372@18497L11,371@18386L161:MealDetailScreen.kt#y5tzrh");
                    TextKt.m2717Text4IGK_g(String.valueOf(meal2.getEvaluationCount()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnPrimaryContainer(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineMedium(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                    TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                    long onPrimaryContainer2 = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnPrimaryContainer();
                    TextKt.m2717Text4IGK_g("evaluaciones", (Modifier) null, Color.m4182copywmQWz5c(onPrimaryContainer2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onPrimaryContainer2) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(onPrimaryContainer2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onPrimaryContainer2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onPrimaryContainer2) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, composer2, 6, 0, 65530);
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
                    ButtonKt.TextButton(function5, columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1631111946, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$HumanScoreCard$1$1$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                            invoke(rowScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope TextButton, Composer composer3, int i17) {
                            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                            ComposerKt.sourceInformation(composer3, "C385@19031L11,381@18789L290,387@19096L28,390@19289L10,391@19355L11,388@19141L262:MealDetailScreen.kt#y5tzrh");
                            if ((i17 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1631111946, i17, -1, "com.foodrankchallenge.ui.screens.mealdetail.HumanScoreCard.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:381)");
                            }
                            IconKt.m2174Iconww6aTOc(z3 ? ExpandLessKt.getExpandLess(Icons.Filled.INSTANCE) : ExpandMoreKt.getExpandMore(Icons.Filled.INSTANCE), (String) null, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(18)), MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnPrimaryContainer(), composer3, 432, 0);
                            SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(4)), composer3, 6);
                            TextKt.m2717Text4IGK_g(z3 ? "Ocultar evaluaciones" : "Ver evaluaciones detalladas", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnPrimaryContainer(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelMedium(), composer3, 0, 0, 65530);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 805306368, 508);
                    AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, z3, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1255856943, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$HumanScoreCard$1$1$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, Integer num) {
                            invoke(animatedVisibilityScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer3, int i17) {
                            Function0<ComposeUiNode> function6;
                            Function0<ComposeUiNode> function7;
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            ComposerKt.sourceInformation(composer3, "C396@19495L562:MealDetailScreen.kt#y5tzrh");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1255856943, i17, -1, "com.foodrankchallenge.ui.screens.mealdetail.HumanScoreCard.<anonymous>.<anonymous>.<anonymous> (MealDetailScreen.kt:396)");
                            }
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                            boolean z5 = z4;
                            List<Evaluation> list5 = list3;
                            List<EvaluationParameter> list6 = list4;
                            ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer3, companion3);
                            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                            int i18 = ((((48 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                function6 = constructor5;
                                composer3.createNode(function6);
                            } else {
                                function6 = constructor5;
                                composer3.useNode();
                            }
                            Composer composerM3677constructorimpl5 = Updater.m3677constructorimpl(composer3);
                            Updater.m3684setimpl(composerM3677constructorimpl5, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3684setimpl(composerM3677constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3677constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                                composerM3677constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                composerM3677constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                            }
                            Updater.m3684setimpl(composerM3677constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                            int i19 = (i18 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                            int i20 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1910507846, "C:MealDetailScreen.kt#y5tzrh");
                            if (z5) {
                                composer3.startReplaceGroup(1910526569);
                                ComposerKt.sourceInformation(composer3, "398@19626L189");
                                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Alignment center = Alignment.INSTANCE.getCenter();
                                ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default2);
                                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                int i21 = ((((54 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    function7 = constructor6;
                                    composer3.createNode(function7);
                                } else {
                                    function7 = constructor6;
                                    composer3.useNode();
                                }
                                Composer composerM3677constructorimpl6 = Updater.m3677constructorimpl(composer3);
                                Updater.m3684setimpl(composerM3677constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                                    composerM3677constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                    composerM3677constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                                int i22 = (i21 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                int i23 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer3, 992945781, "C399@19722L67:MealDetailScreen.kt#y5tzrh");
                                ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20)), 0L, Dp.m6666constructorimpl(2), 0L, 0, composer3, 390, 26);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                composer3.startReplaceGroup(1910766354);
                                ComposerKt.sourceInformation(composer3, "*403@19927L64");
                                Iterator<T> it = list5.iterator();
                                while (it.hasNext()) {
                                    MealDetailScreenKt.EvaluationDetailItem((Evaluation) it.next(), list6, composer3, 0);
                                }
                                composer3.endReplaceGroup();
                            }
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
                    }, composer2, 54), composer2, (i7 & 14) | 1572864, 30);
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
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 25);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MealDetailScreenKt.HumanScoreCard$lambda$10(meal, list, list2, z, z2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HumanScoreCard$lambda$10(Meal meal, List list, List list2, boolean z, boolean z2, Function0 function0, int i, Composer composer, int i2) {
        HumanScoreCard(meal, list, list2, z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MealDetailScreen(final String mealId, final Function0<Unit> onNavigateBack, final Function1<? super String, Unit> onEvaluate, Function1<? super String, Unit> function1, MealDetailViewModel mealDetailViewModel, Composer composer, final int i, final int i2) {
        MealDetailViewModel mealDetailViewModel2;
        Function1<? super String, Unit> function2;
        int i3;
        MealDetailViewModel mealDetailViewModel3;
        Function1<? super String, Unit> function3;
        Object obj;
        Composer composer2;
        Object objMutableStateOf$default;
        Object mealDetailScreenKt$MealDetailScreen$2$1;
        MealDetailViewModel mealDetailViewModel4;
        Object obj2;
        Intrinsics.checkNotNullParameter(mealId, "mealId");
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Intrinsics.checkNotNullParameter(onEvaluate, "onEvaluate");
        Composer composerStartRestartGroup = composer.startRestartGroup(944966618);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MealDetailScreen)P(!1,3,2)57@2587L29,58@2645L34,60@2708L30,60@2685L53,86@3761L784,104@4552L12222,85@3734L13040:MealDetailScreen.kt#y5tzrh");
        int i4 = i;
        if ((i2 & 1) != 0) {
            i4 |= 6;
        } else if ((i & 6) == 0) {
            i4 |= composerStartRestartGroup.changed(mealId) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onNavigateBack) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onEvaluate) ? 256 : 128;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                mealDetailViewModel2 = mealDetailViewModel;
                int i5 = composerStartRestartGroup.changedInstance(mealDetailViewModel2) ? 16384 : 8192;
                i4 |= i5;
            } else {
                mealDetailViewModel2 = mealDetailViewModel;
            }
            i4 |= i5;
        } else {
            mealDetailViewModel2 = mealDetailViewModel;
        }
        if ((i4 & 8339) == 8338 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            function3 = function1;
            mealDetailViewModel4 = mealDetailViewModel2;
            composer2 = composerStartRestartGroup;
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "54@2489L2,55@2530L15");
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 8) != 0) {
                    composerStartRestartGroup.startReplaceGroup(-909561891);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):MealDetailScreen.kt#9igjgp");
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return MealDetailScreenKt.MealDetailScreen$lambda$1$lambda$0((String) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue;
                    }
                    function2 = (Function1) obj;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function2 = function1;
                }
                if ((i2 & 16) != 0) {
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
                    ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) MealDetailViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i6 << 3) & 896) | 36936, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    i3 = i4 & (-57345);
                    mealDetailViewModel3 = (MealDetailViewModel) viewModel;
                    function3 = function2;
                } else {
                    i3 = i4;
                    mealDetailViewModel3 = mealDetailViewModel2;
                    function3 = function2;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 16) != 0) {
                    i4 &= -57345;
                }
                function3 = function1;
                mealDetailViewModel3 = mealDetailViewModel2;
                i3 = i4;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(944966618, i3, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreen (MealDetailScreen.kt:56)");
            }
            composer2 = composerStartRestartGroup;
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(mealDetailViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            composer2.startReplaceGroup(-909556867);
            ComposerKt.sourceInformation(composer2, "CC(remember):MealDetailScreen.kt#9igjgp");
            Object objRememberedValue2 = composer2.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer2.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue2;
            }
            final MutableState mutableState = (MutableState) objMutableStateOf$default;
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(-909554855);
            ComposerKt.sourceInformation(composer2, "CC(remember):MealDetailScreen.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(mealDetailViewModel3) | ((i3 & 14) == 4);
            Object objRememberedValue3 = composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                mealDetailScreenKt$MealDetailScreen$2$1 = new MealDetailScreenKt$MealDetailScreen$2$1(mealDetailViewModel3, mealId, null);
                composer2.updateRememberedValue(mealDetailScreenKt$MealDetailScreen$2$1);
            } else {
                mealDetailScreenKt$MealDetailScreen$2$1 = objRememberedValue3;
            }
            composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(mealId, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mealDetailScreenKt$MealDetailScreen$2$1, composer2, i3 & 14);
            composer2.startReplaceGroup(-909552749);
            ComposerKt.sourceInformation(composer2, "64@2820L28,67@3064L515,79@3609L103,63@2776L946");
            if (MealDetailScreen$lambda$4(mutableState)) {
                composer2.startReplaceGroup(-909551273);
                ComposerKt.sourceInformation(composer2, "CC(remember):MealDetailScreen.kt#9igjgp");
                Object objRememberedValue4 = composer2.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MealDetailScreenKt.MealDetailScreen$lambda$8$lambda$7(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue4;
                }
                composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m1785AlertDialogOix01E0((Function0) obj2, ComposableLambdaKt.rememberComposableLambda(-1259704147, true, new AnonymousClass4(mealDetailViewModel3, onNavigateBack, mutableState, stateCollectAsStateWithLifecycle), composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(264058475, true, new AnonymousClass5(mutableState), composer2, 54), null, ComposableSingletons$MealDetailScreenKt.INSTANCE.m7308getLambda2$app_debug(), ComposableSingletons$MealDetailScreenKt.INSTANCE.m7309getLambda3$app_debug(), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1772598, 0, 16276);
            }
            composer2.endReplaceGroup();
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-1299369058, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt.MealDetailScreen.6

                /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$6$2, reason: invalid class name */
                /* JADX INFO: compiled from: MealDetailScreen.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $showDeleteDialog$delegate;
                    final /* synthetic */ State<MealDetailUiState> $uiState$delegate;

                    AnonymousClass2(State<MealDetailUiState> state, MutableState<Boolean> mutableState) {
                        this.$uiState$delegate = state;
                        this.$showDeleteDialog$delegate = mutableState;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                        MealDetailScreenKt.MealDetailScreen$lambda$5(mutableState, true);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TopAppBar, Composer composer, int i) {
                        Object obj;
                        Intrinsics.checkNotNullParameter(TopAppBar, "$this$TopAppBar");
                        ComposerKt.sourceInformation(composer, "C96@4266L27,96@4245L236:MealDetailScreen.kt#y5tzrh");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-513883249, i, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreen.<anonymous>.<anonymous> (MealDetailScreen.kt:95)");
                        }
                        if (MealDetailScreenKt.MealDetailScreen$lambda$2(this.$uiState$delegate).getMeal() != null) {
                            Meal meal = MealDetailScreenKt.MealDetailScreen$lambda$2(this.$uiState$delegate).getMeal();
                            Intrinsics.checkNotNull(meal);
                            if (Intrinsics.areEqual(meal.getAuthorId(), MealDetailScreenKt.MealDetailScreen$lambda$2(this.$uiState$delegate).getCurrentUserId())) {
                                composer.startReplaceGroup(237423252);
                                ComposerKt.sourceInformation(composer, "CC(remember):MealDetailScreen.kt#9igjgp");
                                final MutableState<Boolean> mutableState = this.$showDeleteDialog$delegate;
                                Object objRememberedValue = composer.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$MealDetailScreen$6$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MealDetailScreenKt.AnonymousClass6.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState);
                                        }
                                    };
                                    composer.updateRememberedValue(obj);
                                } else {
                                    obj = objRememberedValue;
                                }
                                composer.endReplaceGroup();
                                IconButtonKt.IconButton((Function0) obj, null, false, null, null, ComposableSingletons$MealDetailScreenKt.INSTANCE.m7312getLambda6$app_debug(), composer, 196614, 30);
                            }
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i7) {
                    ComposerKt.sourceInformation(composer3, "C89@3894L197,94@4119L402,87@3775L760:MealDetailScreen.kt#y5tzrh");
                    if ((i7 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1299369058, i7, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreen.<anonymous> (MealDetailScreen.kt:87)");
                    }
                    Function2<Composer, Integer, Unit> function2M7310getLambda4$app_debug = ComposableSingletons$MealDetailScreenKt.INSTANCE.m7310getLambda4$app_debug();
                    final Function0<Unit> function0 = onNavigateBack;
                    AppBarKt.m1797TopAppBarGHTll3U(function2M7310getLambda4$app_debug, null, ComposableLambdaKt.rememberComposableLambda(325424024, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt.MealDetailScreen.6.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                            invoke(composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i8) {
                            ComposerKt.sourceInformation(composer4, "C90@3916L157:MealDetailScreen.kt#y5tzrh");
                            if ((i8 & 3) == 2 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(325424024, i8, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreen.<anonymous>.<anonymous> (MealDetailScreen.kt:90)");
                            }
                            IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$MealDetailScreenKt.INSTANCE.m7311getLambda5$app_debug(), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), ComposableLambdaKt.rememberComposableLambda(-513883249, true, new AnonymousClass2(stateCollectAsStateWithLifecycle, mutableState), composer3, 54), 0.0f, null, null, null, composer3, 3462, 242);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(2120669865, true, new AnonymousClass7(stateCollectAsStateWithLifecycle, mealDetailViewModel3, onEvaluate), composer2, 54), composer2, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            mealDetailViewModel4 = mealDetailViewModel3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super String, Unit> function4 = function3;
            final MealDetailViewModel mealDetailViewModel5 = mealDetailViewModel4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return MealDetailScreenKt.MealDetailScreen$lambda$9(mealId, onNavigateBack, onEvaluate, function4, mealDetailViewModel5, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MealDetailScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MealDetailUiState MealDetailScreen$lambda$2(State<MealDetailUiState> state) {
        return state.getValue();
    }

    private static final boolean MealDetailScreen$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MealDetailScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MealDetailScreen$lambda$8$lambda$7(MutableState mutableState) {
        MealDetailScreen$lambda$5(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MealDetailScreen$lambda$9(String str, Function0 function0, Function1 function1, Function1 function2, MealDetailViewModel mealDetailViewModel, int i, int i2, Composer composer, int i3) {
        MealDetailScreen(str, function0, function1, function2, mealDetailViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MealDigestiveCard(final MealDigestiveData mealDigestiveData, final Function1<? super Integer, Unit> function1, Composer composer, final int i) {
        Object objMutableStateOf$default;
        Composer composerStartRestartGroup = composer.startRestartGroup(671205208);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MealDigestiveCard)708@35402L34,709@35490L4175,709@35441L4224:MealDetailScreen.kt#y5tzrh");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(mealDigestiveData) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(671205208, i3, -1, "com.foodrankchallenge.ui.screens.mealdetail.MealDigestiveCard (MealDetailScreen.kt:707)");
            }
            composerStartRestartGroup.startReplaceGroup(-171551224);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):MealDetailScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue;
            }
            composerStartRestartGroup.endReplaceGroup();
            CardKt.ElevatedCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ComposableLambdaKt.rememberComposableLambda(1190783315, true, new C07741(mealDigestiveData, (MutableState) objMutableStateOf$default, function1), composerStartRestartGroup, 54), composerStartRestartGroup, 24582, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MealDetailScreenKt.MealDigestiveCard$lambda$25(mealDigestiveData, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MealDigestiveCard$lambda$23(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MealDigestiveCard$lambda$24(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MealDigestiveCard$lambda$25(MealDigestiveData mealDigestiveData, Function1 function1, int i, Composer composer, int i2) {
        MealDigestiveCard(mealDigestiveData, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
