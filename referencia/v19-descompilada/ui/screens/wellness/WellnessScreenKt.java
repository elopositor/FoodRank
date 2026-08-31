package com.foodrankchallenge.ui.screens.wellness;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CalendarMonthKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.DatePickerDialog_androidKt;
import androidx.compose.material3.DatePickerKt;
import androidx.compose.material3.DatePickerState;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TabRowKt;
import androidx.compose.material3.TextFieldColors;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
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
import com.foodrankchallenge.domain.model.BodyEntry;
import com.foodrankchallenge.domain.model.WellnessEntry;
import com.foodrankchallenge.ui.components.LineChartData;
import com.foodrankchallenge.ui.components.LineChartKt;
import com.foodrankchallenge.ui.theme.ColorKt;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.messaging.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: WellnessScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\u001a\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002\u001a\u0017\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\n\u001a\u001d\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u000f\u001a#\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014H\u0003¢\u0006\u0002\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0002H\u0003¢\u0006\u0002\u0010\u0018\u001a\u001d\u0010\u0019\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u000f\u001a#\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u001b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014H\u0003¢\u0006\u0002\u0010\u001c\u001a\u001d\u0010\u001f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u000f\u001a\u0015\u0010 \u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0003¢\u0006\u0002\u0010!\u001a\u001f\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0002H\u0003¢\u0006\u0004\b&\u0010'\u001aa\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00070.2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00070.2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00070.H\u0003¢\u0006\u0002\u00101\u001a[\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00022\u0006\u00104\u001a\u00020*2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00070.2\u0006\u00106\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u00022\u000e\b\u0002\u00108\u001a\b\u0012\u0004\u0012\u00020:092\b\b\u0002\u0010;\u001a\u00020*H\u0003¢\u0006\u0002\u0010<\u001a;\u0010=\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00022\u0006\u00104\u001a\u00020\u00022\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070.2\b\b\u0002\u0010>\u001a\u00020?H\u0003¢\u0006\u0002\u0010@\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006A²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002²\u0006\n\u0010B\u001a\u00020CX\u008a\u008e\u0002"}, d2 = {"moodEmojis", "", "", "moodLabels", "formatDateDisplay", "dateStr", "WellnessScreen", "", "viewModel", "Lcom/foodrankchallenge/ui/screens/wellness/WellnessViewModel;", "(Lcom/foodrankchallenge/ui/screens/wellness/WellnessViewModel;Landroidx/compose/runtime/Composer;II)V", "WellnessTab", "uiState", "Lcom/foodrankchallenge/ui/screens/wellness/WellnessUiState;", "vm", "(Lcom/foodrankchallenge/ui/screens/wellness/WellnessUiState;Lcom/foodrankchallenge/ui/screens/wellness/WellnessViewModel;Landroidx/compose/runtime/Composer;I)V", "WellnessHistoryCard", "entry", "Lcom/foodrankchallenge/domain/model/WellnessEntry;", "onClick", "Lkotlin/Function0;", "(Lcom/foodrankchallenge/domain/model/WellnessEntry;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "EnergyChip", "text", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "BodyTab", "BodyHistoryCard", "Lcom/foodrankchallenge/domain/model/BodyEntry;", "(Lcom/foodrankchallenge/domain/model/BodyEntry;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "periodSymptomsList", "bleedingLabels", "MenstruationCard", "EvolutionTab", "(Lcom/foodrankchallenge/ui/screens/wellness/WellnessUiState;Landroidx/compose/runtime/Composer;I)V", "LegendItem", "color", "Landroidx/compose/ui/graphics/Color;", Constants.ScionAnalytics.PARAM_LABEL, "LegendItem-Iv8Zu3U", "(JLjava/lang/String;Landroidx/compose/runtime/Composer;I)V", "AnxietyCard", "morning", "", "afternoon", "night", "onMorningChange", "Lkotlin/Function1;", "onAfternoonChange", "onNightChange", "(IIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "SliderCard", "title", Values.VECTOR_MAP_VECTORS_KEY, "onValueChange", "lowLabel", "highLabel", "valueRange", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "steps", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Lkotlin/ranges/ClosedFloatingPointRange;ILandroidx/compose/runtime/Composer;II)V", "MetricField", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_debug", "showDatePicker", ""}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class WellnessScreenKt {
    private static final List<String> moodEmojis = CollectionsKt.listOf((Object[]) new String[]{"😞", "😕", "😐", "🙂", "😁"});
    private static final List<String> moodLabels = CollectionsKt.listOf((Object[]) new String[]{"Muy mal", "Mal", "Regular", "Bien", "Muy bien"});
    private static final List<String> periodSymptomsList = CollectionsKt.listOf((Object[]) new String[]{"Calambres", "Dolor de cabeza", "Cambios de animo", "Nauseas", "Dolor de espalda", "Hinchazon"});
    private static final List<String> bleedingLabels = CollectionsKt.listOf((Object[]) new String[]{"—", "Leve", "Moderado", "Abundante", "Muy abundante"});

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$AnxietyCard$1, reason: invalid class name */
    /* JADX INFO: compiled from: WellnessScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ List<Pair<String, Pair<Integer, Function1<Integer, Unit>>>> $slots;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<? extends Pair<String, ? extends Pair<Integer, ? extends Function1<? super Integer, Unit>>>> list) {
            this.$slots = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(Function1 function1, float f) {
            function1.invoke(Integer.valueOf((int) f));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope Card, Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            boolean z;
            int i2;
            long scoreAverage;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            Function0<ComposeUiNode> function3;
            Object obj;
            Intrinsics.checkNotNullParameter(Card, "$this$Card");
            ComposerKt.sourceInformation(composer, "C786@34937L2399:WellnessScreen.kt#7fnvlw");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1728551607, i, -1, "com.foodrankchallenge.ui.screens.wellness.AnxietyCard.<anonymous> (WellnessScreen.kt:786)");
            }
            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
            List<Pair<String, Pair<Integer, Function1<Integer, Unit>>>> list = this.$slots;
            char c = '6';
            String str = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Alignment.Horizontal start = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, start, composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int i3 = (54 << 3) & 112;
            String str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((i3 << 6) & 896) | 6;
            String str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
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
            boolean z2 = false;
            String str4 = "C88@4444L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 1082914986, "C787@35121L10,787@35045L99,790@35257L10,791@35317L11,788@35157L202:WellnessScreen.kt#7fnvlw");
            TextKt.m2717Text4IGK_g("😰 Ansiedad", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), composer, 196614, 0, 65502);
            TextKt.m2717Text4IGK_g("0 = tranquilo/a · 10 = muy ansioso/a", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 6, 0, 65530);
            composer.startReplaceGroup(-380698932);
            ComposerKt.sourceInformation(composer, "*803@35839L1473");
            List<Pair<String, Pair<Integer, Function1<Integer, Unit>>>> list2 = list;
            boolean z3 = false;
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String str5 = (String) pair.component1();
                Pair pair2 = (Pair) pair.component2();
                int iIntValue = ((Number) pair2.component1()).intValue();
                List<Pair<String, Pair<Integer, Function1<Integer, Unit>>>> list3 = list2;
                final Function1 function4 = (Function1) pair2.component2();
                boolean z4 = z2;
                boolean z5 = iIntValue >= 0;
                int i7 = z5 ? iIntValue : 0;
                composer.startReplaceGroup(-380694205);
                ComposerKt.sourceInformation(composer, "798@35630L11");
                if (z5) {
                    z = z3;
                    i2 = i7;
                    if (i2 <= 3) {
                        scoreAverage = ColorKt.getScoreExcellent();
                    } else {
                        scoreAverage = i2 <= 6 ? ColorKt.getScoreAverage() : ColorKt.getScorePoor();
                    }
                } else {
                    z = z3;
                    scoreAverage = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurfaceVariant();
                    i2 = i7;
                }
                composer.endReplaceGroup();
                char c2 = c;
                Iterator it2 = it;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, str);
                Modifier.Companion companion = Modifier.INSTANCE;
                CompositionLocalMap compositionLocalMap = currentCompositionLocalMap;
                String str6 = str;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str2);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i8 = ((((48 << 3) & 112) << 6) & 896) | 6;
                Alignment.Horizontal horizontal = start;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str3);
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
                MeasurePolicy measurePolicy = measurePolicyColumnMeasurePolicy;
                Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = (i8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, str4);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i10 = ((48 >> 6) & 112) | 6;
                String str7 = str4;
                ComposerKt.sourceInformationMarkerStart(composer, 209306677, "C804@35918L980,826@37154L58,824@37023L24,822@36919L375:WellnessScreen.kt#7fnvlw");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str2);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i11 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str3);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function2 = constructor3;
                    composer.createNode(function2);
                } else {
                    function2 = constructor3;
                    composer.useNode();
                }
                Composer composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = (i11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i13 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -603591430, "C809@36210L10,809@36176L88,810@36289L587:WellnessScreen.kt#7fnvlw");
                TextKt.m2717Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                Modifier modifierM239backgroundbw27NRU$default = BackgroundKt.m239backgroundbw27NRU$default(ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(36)), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(8))), scoreAverage, null, 2, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                int i14 = i3;
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str2);
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierM239backgroundbw27NRU$default);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i15 = ((((48 << 3) & 112) << 6) & 896) | 6;
                String str8 = str2;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str3);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function3 = constructor4;
                    composer.createNode(function3);
                } else {
                    function3 = constructor4;
                    composer.useNode();
                }
                String str9 = str3;
                Composer composerM3677constructorimpl4 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3677constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3677constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3684setimpl(composerM3677constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i16 = (i15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i17 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -93234988, "C814@36527L323:WellnessScreen.kt#7fnvlw");
                String strValueOf = z5 ? String.valueOf(i2) : "—";
                FontWeight bold = FontWeight.INSTANCE.getBold();
                long sp = TextUnitKt.getSp(14);
                composer.startReplaceGroup(-695737234);
                ComposerKt.sourceInformation(composer, "818@36792L11");
                long darkBg1 = z5 ? ColorKt.getDarkBg1() : MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant();
                composer.endReplaceGroup();
                TextKt.m2717Text4IGK_g(strValueOf, (Modifier) null, darkBg1, sp, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 0, 131026);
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
                float f = i2;
                ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 10.0f);
                SliderColors sliderColorsM2519colorsq0g_0yA = SliderDefaults.INSTANCE.m2519colorsq0g_0yA(scoreAverage, scoreAverage, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 0, 6, PointerIconCompat.TYPE_GRAB);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                composer.startReplaceGroup(1946448486);
                ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
                boolean zChanged = composer.changed(function4);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$AnxietyCard$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WellnessScreenKt.AnonymousClass1.invoke$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(function4, ((Float) obj2).floatValue());
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composer.endReplaceGroup();
                SliderKt.Slider(f, (Function1) obj, modifierFillMaxWidth$default2, false, closedFloatingPointRangeRangeTo, 9, null, sliderColorsM2519colorsq0g_0yA, null, composer, 196992, 328);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                i3 = i14;
                str2 = str8;
                str3 = str9;
                list2 = list3;
                z2 = z4;
                c = c2;
                z3 = z;
                it = it2;
                currentCompositionLocalMap = compositionLocalMap;
                str = str6;
                start = horizontal;
                measurePolicyColumnMeasurePolicy = measurePolicy;
                str4 = str7;
            }
            composer.endReplaceGroup();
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$2, reason: invalid class name */
    /* JADX INFO: compiled from: WellnessScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ DatePickerState $datePickerState;
        final /* synthetic */ SimpleDateFormat $sdf;
        final /* synthetic */ MutableState<Boolean> $showDatePicker$delegate;
        final /* synthetic */ WellnessViewModel $vm;

        AnonymousClass2(DatePickerState datePickerState, WellnessViewModel wellnessViewModel, SimpleDateFormat simpleDateFormat, MutableState<Boolean> mutableState) {
            this.$datePickerState = datePickerState;
            this.$vm = wellnessViewModel;
            this.$sdf = simpleDateFormat;
            this.$showDatePicker$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(DatePickerState datePickerState, WellnessViewModel wellnessViewModel, SimpleDateFormat simpleDateFormat, MutableState mutableState) {
            Long selectedDateMillis = datePickerState.getSelectedDateMillis();
            if (selectedDateMillis != null) {
                String str = simpleDateFormat.format(new Date(selectedDateMillis.longValue()));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                wellnessViewModel.setMenstruationStartDate(str);
            }
            WellnessScreenKt.MenstruationCard$lambda$22(mutableState, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C427@18414L176,427@18397L214:WellnessScreen.kt#7fnvlw");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1544209102, i, -1, "com.foodrankchallenge.ui.screens.wellness.MenstruationCard.<anonymous> (WellnessScreen.kt:427)");
            }
            composer.startReplaceGroup(118002532);
            ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
            boolean zChanged = composer.changed(this.$datePickerState) | composer.changedInstance(this.$vm) | composer.changedInstance(this.$sdf);
            final DatePickerState datePickerState = this.$datePickerState;
            final WellnessViewModel wellnessViewModel = this.$vm;
            final SimpleDateFormat simpleDateFormat = this.$sdf;
            final MutableState<Boolean> mutableState = this.$showDatePicker$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WellnessScreenKt.AnonymousClass2.invoke$lambda$2$lambda$1(datePickerState, wellnessViewModel, simpleDateFormat, mutableState);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            ButtonKt.Button((Function0) obj, null, false, null, null, null, null, null, null, ComposableSingletons$WellnessScreenKt.INSTANCE.m7484getLambda13$app_debug(), composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$3, reason: invalid class name */
    /* JADX INFO: compiled from: WellnessScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showDatePicker$delegate;

        AnonymousClass3(MutableState<Boolean> mutableState) {
            this.$showDatePicker$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            WellnessScreenKt.MenstruationCard$lambda$22(mutableState, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C432@18678L26,432@18657L69:WellnessScreen.kt#7fnvlw");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-973937296, i, -1, "com.foodrankchallenge.ui.screens.wellness.MenstruationCard.<anonymous> (WellnessScreen.kt:432)");
            }
            composer.startReplaceGroup(118010830);
            ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showDatePicker$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WellnessScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) obj, null, false, null, null, null, null, null, null, ComposableSingletons$WellnessScreenKt.INSTANCE.m7485getLambda14$app_debug(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$5, reason: invalid class name */
    /* JADX INFO: compiled from: WellnessScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ SimpleDateFormat $displaySdf;
        final /* synthetic */ SimpleDateFormat $sdf;
        final /* synthetic */ MutableState<Boolean> $showDatePicker$delegate;
        final /* synthetic */ WellnessUiState $uiState;
        final /* synthetic */ WellnessViewModel $vm;

        AnonymousClass5(WellnessUiState wellnessUiState, WellnessViewModel wellnessViewModel, MutableState<Boolean> mutableState, SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2) {
            this.$uiState = wellnessUiState;
            this.$vm = wellnessViewModel;
            this.$showDatePicker$delegate = mutableState;
            this.$displaySdf = simpleDateFormat;
            this.$sdf = simpleDateFormat2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$27$lambda$10$lambda$9$lambda$8(WellnessViewModel wellnessViewModel) {
            wellnessViewModel.setMenstruationStartDate("");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$27$lambda$15$lambda$13$lambda$12(WellnessViewModel wellnessViewModel, float f) {
            wellnessViewModel.setPeriodPain((int) f);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$27$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(WellnessViewModel wellnessViewModel, int i) {
            wellnessViewModel.setPeriodBleeding(i);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21(WellnessViewModel wellnessViewModel, String str) {
            wellnessViewModel.togglePeriodSymptom(str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$27$lambda$3$lambda$2$lambda$1(WellnessViewModel wellnessViewModel, boolean z) {
            wellnessViewModel.setMenstruation(z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$27$lambda$5$lambda$4(MutableState mutableState) {
            WellnessScreenKt.MenstruationCard$lambda$22(mutableState, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope Card, Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            Object obj;
            Object obj2;
            Function0<ComposeUiNode> function3;
            Function0<ComposeUiNode> function4;
            Object objM7787constructorimpl;
            String str;
            long j;
            Function0<ComposeUiNode> function5;
            Function0<ComposeUiNode> function6;
            long scoreAverage;
            Object obj3;
            Function0<ComposeUiNode> function7;
            Function0<ComposeUiNode> function8;
            Function0<ComposeUiNode> function9;
            Function0<ComposeUiNode> function10;
            Function0<ComposeUiNode> function11;
            boolean z;
            String str2;
            Object obj4;
            Object obj5;
            Intrinsics.checkNotNullParameter(Card, "$this$Card");
            ComposerKt.sourceInformation(composer, "C437@18840L6970:WellnessScreen.kt#7fnvlw");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1482392819, i, -1, "com.foodrankchallenge.ui.screens.wellness.MenstruationCard.<anonymous> (WellnessScreen.kt:437)");
            }
            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
            final WellnessUiState wellnessUiState = this.$uiState;
            final WellnessViewModel wellnessViewModel = this.$vm;
            final MutableState<Boolean> mutableState = this.$showDatePicker$delegate;
            SimpleDateFormat simpleDateFormat = this.$displaySdf;
            SimpleDateFormat simpleDateFormat2 = this.$sdf;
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
            ComposerKt.sourceInformationMarkerStart(composer, 1740020428, "C439@18980L710:WellnessScreen.kt#7fnvlw");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
            int i6 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i7 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -834131469, "C444@19198L377,451@19649L26,451@19592L84:WellnessScreen.kt#7fnvlw");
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
                function2 = constructor3;
                composer.createNode(function2);
            } else {
                function2 = constructor3;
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
            ComposerKt.sourceInformationMarkerStart(composer, 179061064, "C446@19331L10,445@19227L127,448@19460L10,449@19528L11,447@19375L182:WellnessScreen.kt#7fnvlw");
            TextKt.m2717Text4IGK_g("🌸 Menstruacion", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), composer, 196614, 0, 65502);
            TextKt.m2717Text4IGK_g("Marca si tienes el periodo hoy", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 6, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean menstruation = wellnessUiState.getMenstruation();
            composer.startReplaceGroup(-1273819476);
            String str3 = "CC(remember):WellnessScreen.kt#9igjgp";
            ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(wellnessViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        return WellnessScreenKt.AnonymousClass5.invoke$lambda$27$lambda$3$lambda$2$lambda$1(wellnessViewModel, ((Boolean) obj6).booleanValue());
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            SwitchKt.Switch(menstruation, (Function1) obj, null, null, false, null, null, composer, 0, 124);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.startReplaceGroup(-82395197);
            ComposerKt.sourceInformation(composer, "455@19748L19,459@19890L25,458@19820L1827,487@21665L19,490@21736L2011,522@23765L19,525@23839L840,540@24697L19,543@24762L1024");
            if (wellnessUiState.getMenstruation()) {
                DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                composer.startReplaceGroup(-82395316);
                ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$5$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WellnessScreenKt.AnonymousClass5.invoke$lambda$27$lambda$5$lambda$4(mutableState);
                        }
                    };
                    composer.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue2;
                }
                composer.endReplaceGroup();
                Modifier modifierM272clickableXHw0xAI$default = ClickableKt.m272clickableXHw0xAI$default(modifierFillMaxWidth$default2, false, null, null, (Function0) obj2, 7, null);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, centerVertically2, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierM272clickableXHw0xAI$default);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i11 = ((((432 << 3) & 112) << 6) & 896) | 6;
                String str4 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str4);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function3 = constructor4;
                    composer.createNode(function3);
                } else {
                    function3 = constructor4;
                    composer.useNode();
                }
                Composer composerM3677constructorimpl4 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3677constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3677constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3684setimpl(composerM3677constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = (i11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i13 = ((432 >> 6) & 112) | 6;
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -833207948, "C464@20201L11,463@20096L158,465@20275L1063:WellnessScreen.kt#7fnvlw");
                IconKt.m2174Iconww6aTOc(CalendarMonthKt.getCalendarMonth(Icons.Filled.INSTANCE), (String) null, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary(), composer, 432, 0);
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i14 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str4);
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
                Updater.m3684setimpl(composerM3677constructorimpl5, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM3677constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3677constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                Updater.m3684setimpl(composerM3677constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                int i15 = (i14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i16 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 180185186, "C467@20426L10,468@20498L11,466@20340L187,474@20933L10,469@20552L764:WellnessScreen.kt#7fnvlw");
                TextKt.m2717Text4IGK_g("Fecha de inicio del periodo", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 6, 0, 65530);
                if (wellnessUiState.getMenstruationStartDate().length() > 0) {
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        Date date = simpleDateFormat2.parse(wellnessUiState.getMenstruationStartDate());
                        Intrinsics.checkNotNull(date);
                        objM7787constructorimpl = Result.m7787constructorimpl(simpleDateFormat.format(date));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                    }
                    String menstruationStartDate = wellnessUiState.getMenstruationStartDate();
                    if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                        objM7787constructorimpl = menstruationStartDate;
                    }
                    str = (String) objM7787constructorimpl;
                } else {
                    str = "Toca para seleccionar";
                }
                Intrinsics.checkNotNull(str);
                TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium();
                FontWeight semiBold = wellnessUiState.getMenstruationStartDate().length() > 0 ? FontWeight.INSTANCE.getSemiBold() : FontWeight.INSTANCE.getNormal();
                if (wellnessUiState.getMenstruationStartDate().length() > 0) {
                    composer.startReplaceGroup(-271255720);
                    ComposerKt.sourceInformation(composer, "476@21187L11");
                    long primary = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary();
                    composer.endReplaceGroup();
                    j = primary;
                } else {
                    composer.startReplaceGroup(-271253311);
                    ComposerKt.sourceInformation(composer, "477@21262L11");
                    long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant();
                    composer.endReplaceGroup();
                    j = onSurfaceVariant;
                }
                TextKt.m2717Text4IGK_g(str, (Modifier) null, j, 0L, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium, composer, 0, 0, 65498);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.startReplaceGroup(-1273764512);
                ComposerKt.sourceInformation(composer, "481@21454L35,481@21433L174");
                if (wellnessUiState.getMenstruationStartDate().length() > 0) {
                    composer.startReplaceGroup(-1273761707);
                    ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
                    boolean zChangedInstance2 = composer.changedInstance(wellnessViewModel);
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        obj5 = new Function0() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$5$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WellnessScreenKt.AnonymousClass5.invoke$lambda$27$lambda$10$lambda$9$lambda$8(wellnessViewModel);
                            }
                        };
                        composer.updateRememberedValue(obj5);
                    } else {
                        obj5 = objRememberedValue3;
                    }
                    composer.endReplaceGroup();
                    ButtonKt.TextButton((Function0) obj5, null, false, null, null, null, null, null, null, ComposableSingletons$WellnessScreenKt.INSTANCE.m7486getLambda15$app_debug(), composer, 805306368, 510);
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_6 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion4 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_6, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, companion4);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i17 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str4);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function5 = constructor6;
                    composer.createNode(function5);
                } else {
                    function5 = constructor6;
                    composer.useNode();
                }
                Composer composerM3677constructorimpl6 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl6, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    composerM3677constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3677constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                }
                Updater.m3684setimpl(composerM3677constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                int i18 = (i17 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                int i19 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -831490889, "C491@21815L1141,510@23087L32,508@22977L281,514@23279L450:WellnessScreen.kt#7fnvlw");
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically3, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default3);
                Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int i20 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str4);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function6 = constructor7;
                    composer.createNode(function6);
                } else {
                    function6 = constructor7;
                    composer.useNode();
                }
                Composer composerM3677constructorimpl7 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl7, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                    composerM3677constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                    composerM3677constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
                }
                Updater.m3684setimpl(composerM3677constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                int i21 = (i20 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                int i22 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 181833487, "C493@22042L10,493@22003L95,500@22532L402,500@22471L463:WellnessScreen.kt#7fnvlw");
                TextKt.m2717Text4IGK_g("😣 Dolor", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, 196614, 0, 65502);
                composer.startReplaceGroup(-271225340);
                ComposerKt.sourceInformation(composer, "495@22215L11");
                if (wellnessUiState.getPeriodPain() == 0) {
                    scoreAverage = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurfaceVariant();
                } else if (wellnessUiState.getPeriodPain() <= 3) {
                    scoreAverage = ColorKt.getScoreGood();
                } else {
                    scoreAverage = wellnessUiState.getPeriodPain() <= 6 ? ColorKt.getScoreAverage() : ColorKt.getScorePoor();
                }
                composer.endReplaceGroup();
                SurfaceKt.m2567SurfaceT9BRK9s(null, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(8)), scoreAverage, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(73476487, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$5$1$4$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i23) {
                        String str5;
                        ComposerKt.sourceInformation(composer2, "C504@22826L10,501@22562L346:WellnessScreen.kt#7fnvlw");
                        if ((i23 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(73476487, i23, -1, "com.foodrankchallenge.ui.screens.wellness.MenstruationCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:501)");
                        }
                        if (wellnessUiState.getPeriodPain() == 0) {
                            str5 = "Sin dolor";
                        } else {
                            str5 = wellnessUiState.getPeriodPain() + "/10";
                        }
                        TextKt.m2717Text4IGK_g(str5, PaddingKt.m685paddingVpY3zN4(Modifier.INSTANCE, Dp.m6666constructorimpl(10), Dp.m6666constructorimpl(3)), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelMedium(), composer2, 196656, 0, 65500);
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
                float periodPain = wellnessUiState.getPeriodPain();
                ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 10.0f);
                Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                composer.startReplaceGroup(-1273709454);
                ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
                boolean zChangedInstance3 = composer.changedInstance(wellnessViewModel);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    obj3 = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$5$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            return WellnessScreenKt.AnonymousClass5.invoke$lambda$27$lambda$15$lambda$13$lambda$12(wellnessViewModel, ((Float) obj6).floatValue());
                        }
                    };
                    composer.updateRememberedValue(obj3);
                } else {
                    obj3 = objRememberedValue4;
                }
                composer.endReplaceGroup();
                SliderKt.Slider(periodPain, (Function1) obj3, modifierFillMaxWidth$default4, false, closedFloatingPointRangeRangeTo, 9, null, null, null, composer, 196992, 456);
                Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical spaceBetween3 = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(spaceBetween3, Alignment.INSTANCE.getTop(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap8 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default5);
                Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int i23 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str4);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function7 = constructor8;
                    composer.createNode(function7);
                } else {
                    function7 = constructor8;
                    composer.useNode();
                }
                Composer composerM3677constructorimpl8 = Updater.m3677constructorimpl(composer);
                WellnessViewModel wellnessViewModel2 = wellnessViewModel;
                Updater.m3684setimpl(composerM3677constructorimpl8, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                    composerM3677constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                    composerM3677constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash8);
                }
                Updater.m3684setimpl(composerM3677constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                int i24 = (i23 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                int i25 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 183195162, "C515@23435L10,516@23508L11,515@23395L142,517@23605L10,518@23678L11,517@23562L145:WellnessScreen.kt#7fnvlw");
                TextKt.m2717Text4IGK_g("Sin dolor", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 6, 0, 65530);
                TextKt.m2717Text4IGK_g("Insoportable", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 6, 0, 65530);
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
                DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_7 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion5 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_7, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap9 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer, companion5);
                Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                int i26 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str4);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function8 = constructor9;
                    composer.createNode(function8);
                } else {
                    function8 = constructor9;
                    composer.useNode();
                }
                Composer composerM3677constructorimpl9 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl9, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl9.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                    composerM3677constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                    composerM3677constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash9);
                }
                Updater.m3684setimpl(composerM3677constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                int i27 = (i26 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i28 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -829441014, "C526@23969L10,526@23918L107,527@24046L615:WellnessScreen.kt#7fnvlw");
                TextKt.m2717Text4IGK_g("🩸 Nivel de sangrado", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, 196614, 0, 65502);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_8 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion6 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_8, Alignment.INSTANCE.getTop(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap10 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer, companion6);
                Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                int i29 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str4);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function9 = constructor10;
                    composer.createNode(function9);
                } else {
                    function9 = constructor10;
                    composer.useNode();
                }
                Composer composerM3677constructorimpl10 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl10, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl10.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl10.rememberedValue(), Integer.valueOf(currentCompositeKeyHash10))) {
                    composerM3677constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                    composerM3677constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash10);
                }
                Updater.m3684setimpl(composerM3677constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                int i30 = (i29 >> 6) & 14;
                boolean z2 = false;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i31 = ((48 >> 6) & 112) | 6;
                RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 183928467, "C:WellnessScreen.kt#7fnvlw");
                composer.startReplaceGroup(-271161023);
                ComposerKt.sourceInformation(composer, "*532@24386L31,533@24459L60,530@24279L334");
                List list = WellnessScreenKt.bleedingLabels;
                boolean z3 = false;
                int i32 = 0;
                for (Object obj6 : list) {
                    int i33 = i32 + 1;
                    if (i32 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    List list2 = list;
                    final String str5 = (String) obj6;
                    final int i34 = i32;
                    boolean z4 = z3;
                    int i35 = i30;
                    boolean z5 = wellnessUiState.getPeriodBleeding() == i34;
                    composer.startReplaceGroup(-1718475185);
                    ComposerKt.sourceInformation(composer, str3);
                    final WellnessViewModel wellnessViewModel3 = wellnessViewModel2;
                    boolean zChangedInstance4 = composer.changedInstance(wellnessViewModel3) | composer.changed(i34);
                    boolean z6 = z2;
                    Object objRememberedValue5 = composer.rememberedValue();
                    if (zChangedInstance4) {
                        str2 = str3;
                    } else {
                        str2 = str3;
                        if (objRememberedValue5 != Composer.INSTANCE.getEmpty()) {
                            obj4 = objRememberedValue5;
                        }
                        composer.endReplaceGroup();
                        wellnessViewModel2 = wellnessViewModel3;
                        ChipKt.FilterChip(z5, (Function0) obj4, ComposableLambdaKt.rememberComposableLambda(1316711474, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$5$1$5$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i36) {
                                ComposerKt.sourceInformation(composer2, "C533@24495L10,533@24461L56:WellnessScreen.kt#7fnvlw");
                                if ((i36 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1316711474, i36, -1, "com.foodrankchallenge.ui.screens.wellness.MenstruationCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:533)");
                                }
                                TextKt.m2717Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65534);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, null, null, null, composer, 384, 0, 4080);
                        i32 = i33;
                        list = list2;
                        z2 = z6;
                        z3 = z4;
                        i30 = i35;
                        str3 = str2;
                    }
                    obj4 = new Function0() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$5$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WellnessScreenKt.AnonymousClass5.invoke$lambda$27$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(wellnessViewModel3, i34);
                        }
                    };
                    composer.updateRememberedValue(obj4);
                    composer.endReplaceGroup();
                    wellnessViewModel2 = wellnessViewModel3;
                    ChipKt.FilterChip(z5, (Function0) obj4, ComposableLambdaKt.rememberComposableLambda(1316711474, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$5$1$5$1$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i36) {
                            ComposerKt.sourceInformation(composer2, "C533@24495L10,533@24461L56:WellnessScreen.kt#7fnvlw");
                            if ((i36 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1316711474, i36, -1, "com.foodrankchallenge.ui.screens.wellness.MenstruationCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:533)");
                            }
                            TextKt.m2717Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65534);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, null, null, null, composer, 384, 0, 4080);
                    i32 = i33;
                    list = list2;
                    z2 = z6;
                    z3 = z4;
                    i30 = i35;
                    str3 = str2;
                }
                String str6 = str3;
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
                DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_9 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion7 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_9, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int i36 = (48 << 3) & 112;
                boolean z7 = false;
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap11 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer, companion7);
                Function0<ComposeUiNode> constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                int i37 = ((i36 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str4);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function10 = constructor11;
                    composer.createNode(function10);
                } else {
                    function10 = constructor11;
                    composer.useNode();
                }
                Composer composerM3677constructorimpl11 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl11, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl11.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl11.rememberedValue(), Integer.valueOf(currentCompositeKeyHash11))) {
                    composerM3677constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
                    composerM3677constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash11);
                }
                Updater.m3684setimpl(composerM3677constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                int i38 = (i37 >> 6) & 14;
                boolean z8 = false;
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                int i39 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -828519694, "C544@24883L10,544@24841L98:WellnessScreen.kt#7fnvlw");
                TextKt.m2717Text4IGK_g("🔍 Sintomas", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, 196614, 0, 65502);
                composer.startReplaceGroup(-1273647812);
                ComposerKt.sourceInformation(composer, "*546@25031L715");
                List<List> listChunked = CollectionsKt.chunked(WellnessScreenKt.periodSymptomsList, 2);
                boolean z9 = false;
                for (List list3 : listChunked) {
                    List list4 = listChunked;
                    boolean z10 = z9;
                    boolean z11 = z8;
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_10 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                    int i40 = i39;
                    ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion8 = Modifier.INSTANCE;
                    int i41 = i36;
                    MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_10, Alignment.INSTANCE.getTop(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash12 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap12 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer, companion8);
                    Function0<ComposeUiNode> constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                    int i42 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    boolean z12 = z7;
                    ComposerKt.sourceInformationMarkerStart(composer, -692256719, str4);
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        function11 = constructor12;
                        composer.createNode(function11);
                    } else {
                        function11 = constructor12;
                        composer.useNode();
                    }
                    String str7 = str4;
                    Composer composerM3677constructorimpl12 = Updater.m3677constructorimpl(composer);
                    Updater.m3684setimpl(composerM3677constructorimpl12, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl12.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl12.rememberedValue(), Integer.valueOf(currentCompositeKeyHash12))) {
                        composerM3677constructorimpl12.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash12));
                        composerM3677constructorimpl12.apply(Integer.valueOf(currentCompositeKeyHash12), setCompositeKeyHash12);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                    int i43 = (i42 >> 6) & 14;
                    boolean z13 = false;
                    ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i44 = ((48 >> 6) & 112) | 6;
                    RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, -1732380296, "C:WellnessScreen.kt#7fnvlw");
                    composer.startReplaceGroup(-1718451172);
                    ComposerKt.sourceInformation(composer, "*551@25370L35,552@25451L62,549@25255L360");
                    List<String> list5 = list3;
                    boolean z14 = false;
                    for (final String str8 : list5) {
                        List list6 = list5;
                        int i45 = i43;
                        boolean zContains = wellnessUiState.getPeriodSymptoms().contains(str8);
                        WellnessUiState wellnessUiState2 = wellnessUiState;
                        composer.startReplaceGroup(-1176601774);
                        ComposerKt.sourceInformation(composer, str6);
                        final WellnessViewModel wellnessViewModel4 = wellnessViewModel2;
                        boolean zChangedInstance5 = composer.changedInstance(wellnessViewModel4) | composer.changed(str8);
                        int i46 = i42;
                        Object objRememberedValue6 = composer.rememberedValue();
                        if (zChangedInstance5) {
                            z = z13;
                        } else {
                            z = z13;
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            }
                            composer.endReplaceGroup();
                            ChipKt.FilterChip(zContains, (Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(1026704018, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$5$1$6$1$1$1$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                    invoke(composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i47) {
                                    ComposerKt.sourceInformation(composer2, "C552@25489L10,552@25453L58:WellnessScreen.kt#7fnvlw");
                                    if ((i47 & 3) == 2 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1026704018, i47, -1, "com.foodrankchallenge.ui.screens.wellness.MenstruationCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:552)");
                                    }
                                    TextKt.m2717Text4IGK_g(str8, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65534);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, null, null, null, composer, 384, 0, 4080);
                            list5 = list6;
                            i43 = i45;
                            wellnessUiState = wellnessUiState2;
                            i42 = i46;
                            z13 = z;
                            wellnessViewModel2 = wellnessViewModel4;
                            z14 = z14;
                        }
                        objRememberedValue6 = new Function0() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$5$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WellnessScreenKt.AnonymousClass5.invoke$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21(wellnessViewModel4, str8);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue6);
                        composer.endReplaceGroup();
                        ChipKt.FilterChip(zContains, (Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(1026704018, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$MenstruationCard$5$1$6$1$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i47) {
                                ComposerKt.sourceInformation(composer2, "C552@25489L10,552@25453L58:WellnessScreen.kt#7fnvlw");
                                if ((i47 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1026704018, i47, -1, "com.foodrankchallenge.ui.screens.wellness.MenstruationCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:552)");
                                }
                                TextKt.m2717Text4IGK_g(str8, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65534);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, null, null, null, composer, 384, 0, 4080);
                        list5 = list6;
                        i43 = i45;
                        wellnessUiState = wellnessUiState2;
                        i42 = i46;
                        z13 = z;
                        wellnessViewModel2 = wellnessViewModel4;
                        z14 = z14;
                    }
                    WellnessUiState wellnessUiState3 = wellnessUiState;
                    WellnessViewModel wellnessViewModel5 = wellnessViewModel2;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1718433954);
                    ComposerKt.sourceInformation(composer, "556@25693L27");
                    if (list3.size() == 1) {
                        SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
                    }
                    composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    i39 = i40;
                    listChunked = list4;
                    z9 = z10;
                    z8 = z11;
                    i36 = i41;
                    z7 = z12;
                    str4 = str7;
                    wellnessUiState = wellnessUiState3;
                    wellnessViewModel2 = wellnessViewModel5;
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            composer.endReplaceGroup();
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$SliderCard$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WellnessScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C08131 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $highLabel;
        final /* synthetic */ String $lowLabel;
        final /* synthetic */ Function1<Integer, Unit> $onValueChange;
        final /* synthetic */ long $scoreColor;
        final /* synthetic */ int $steps;
        final /* synthetic */ String $title;
        final /* synthetic */ int $value;
        final /* synthetic */ ClosedFloatingPointRange<Float> $valueRange;

        /* JADX WARN: Multi-variable type inference failed */
        C08131(int i, long j, Function1<? super Integer, Unit> function1, ClosedFloatingPointRange<Float> closedFloatingPointRange, int i2, String str, String str2, String str3) {
            this.$value = i;
            this.$scoreColor = j;
            this.$onValueChange = function1;
            this.$valueRange = closedFloatingPointRange;
            this.$steps = i2;
            this.$title = str;
            this.$lowLabel = str2;
            this.$highLabel = str3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$3$lambda$2(Function1 function1, float f) {
            function1.invoke(Integer.valueOf((int) f));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:43:0x0378  */
        /* JADX WARN: Code duplicated, block: B:46:0x0384  */
        /* JADX WARN: Code duplicated, block: B:47:0x038a  */
        /* JADX WARN: Code duplicated, block: B:62:0x04f1  */
        /* JADX WARN: Code duplicated, block: B:65:0x0584  */
        /* JADX WARN: Code duplicated, block: B:68:0x0590  */
        /* JADX WARN: Code duplicated, block: B:69:0x0594  */
        /* JADX WARN: Code duplicated, block: B:80:0x06e4  */
        /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
        public final void invoke(ColumnScope Card, Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            String str;
            int currentCompositeKeyHash;
            Function0<ComposeUiNode> constructor;
            Function0<ComposeUiNode> function1;
            Composer composerM3677constructorimpl;
            boolean zChanged;
            Object obj;
            int currentCompositeKeyHash2;
            Function0<ComposeUiNode> constructor2;
            Composer composerM3677constructorimpl2;
            Intrinsics.checkNotNullParameter(Card, "$this$Card");
            ComposerKt.sourceInformation(composer, "C852@37796L1444:WellnessScreen.kt#7fnvlw");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(6551957, i, -1, "com.foodrankchallenge.ui.screens.wellness.SliderCard.<anonymous> (WellnessScreen.kt:852)");
            }
            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
            int i2 = this.$value;
            long j = this.$scoreColor;
            final Function1<Integer, Unit> function2 = this.$onValueChange;
            ClosedFloatingPointRange<Float> closedFloatingPointRange = this.$valueRange;
            int i3 = this.$steps;
            String str2 = this.$title;
            String str3 = this.$lowLabel;
            String str4 = this.$highLabel;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684padding3ABfNKs);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash);
            }
            Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -955926757, "C853@37903L563,865@38687L62,863@38560L29,861@38479L336,868@38828L402:WellnessScreen.kt#7fnvlw");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3684setimpl(composerM3677constructorimpl4, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl4, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3677constructorimpl4.getInserting()) {
                str = str4;
                if (!Intrinsics.areEqual(composerM3677constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl4, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i9 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 1752410610, "C855@38143L10,855@38075L91,856@38183L269:WellnessScreen.kt#7fnvlw");
                TextKt.m2717Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                Modifier modifierM239backgroundbw27NRU$default = BackgroundKt.m239backgroundbw27NRU$default(ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(44)), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(10))), j, null, 2, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM239backgroundbw27NRU$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i10 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash3);
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = (i10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i12 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -2026864388, "C858@38354L80:WellnessScreen.kt#7fnvlw");
                TextKt.m2717Text4IGK_g(String.valueOf(i2), (Modifier) null, ColorKt.getDarkBg1(), TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200064, 0, 131026);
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
                float f = i2;
                SliderColors sliderColorsM2519colorsq0g_0yA = SliderDefaults.INSTANCE.m2519colorsq0g_0yA(j, j, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 0, 6, PointerIconCompat.TYPE_GRAB);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                composer.startReplaceGroup(-1000647946);
                ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
                zChanged = composer.changed(function2);
                Object objRememberedValue = composer.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$SliderCard$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WellnessScreenKt.C08131.invoke$lambda$5$lambda$3$lambda$2(function2, ((Float) obj2).floatValue());
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composer.endReplaceGroup();
                SliderKt.Slider(f, (Function1) obj, modifierFillMaxWidth$default2, false, closedFloatingPointRange, i3, null, sliderColorsM2519colorsq0g_0yA, null, composer, 384, 328);
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, Alignment.INSTANCE.getTop(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i13 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash4);
                }
                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i14 = (i13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i15 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 1753261715, "C869@38973L10,870@39038L11,869@38936L131,871@39122L10,872@39187L11,871@39084L132:WellnessScreen.kt#7fnvlw");
                TextKt.m2717Text4IGK_g(str3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 0, 0, 65530);
                TextKt.m2717Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 0, 0, 65530);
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
            str = str4;
            composerM3677constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
            composerM3677constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash2);
            Updater.m3684setimpl(composerM3677constructorimpl4, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i16 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            int i17 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 1752410610, "C855@38143L10,855@38075L91,856@38183L269:WellnessScreen.kt#7fnvlw");
            TextKt.m2717Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
            Modifier modifierM239backgroundbw27NRU$default2 = BackgroundKt.m239backgroundbw27NRU$default(ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(44)), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(10))), j, null, 2, null);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierM239backgroundbw27NRU$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i18 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3677constructorimpl.getInserting()) {
            }
            composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash5);
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            int i19 = (i18 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i110 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -2026864388, "C858@38354L80:WellnessScreen.kt#7fnvlw");
            TextKt.m2717Text4IGK_g(String.valueOf(i2), (Modifier) null, ColorKt.getDarkBg1(), TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200064, 0, 131026);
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
            float f2 = i2;
            SliderColors sliderColorsM2519colorsq0g_0yA2 = SliderDefaults.INSTANCE.m2519colorsq0g_0yA(j, j, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 0, 6, PointerIconCompat.TYPE_GRAB);
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer.startReplaceGroup(-1000647946);
            ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
            zChanged = composer.changed(function2);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$SliderCard$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return WellnessScreenKt.C08131.invoke$lambda$5$lambda$3$lambda$2(function2, ((Float) obj2).floatValue());
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$SliderCard$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return WellnessScreenKt.C08131.invoke$lambda$5$lambda$3$lambda$2(function2, ((Float) obj2).floatValue());
                    }
                };
                composer.updateRememberedValue(obj);
            }
            composer.endReplaceGroup();
            SliderKt.Slider(f2, (Function1) obj, modifierFillMaxWidth$default4, false, closedFloatingPointRange, i3, null, sliderColorsM2519colorsq0g_0yA2, null, composer, 384, 328);
            Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween3 = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween3, Alignment.INSTANCE.getTop(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default5);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i111 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer);
            Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3677constructorimpl2.getInserting()) {
            }
            composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash6);
            Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            int i112 = (i111 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            int i113 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 1753261715, "C869@38973L10,870@39038L11,869@38936L131,871@39122L10,872@39187L11,871@39084L132:WellnessScreen.kt#7fnvlw");
            TextKt.m2717Text4IGK_g(str3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 0, 0, 65530);
            TextKt.m2717Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 0, 0, 65530);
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
    public static final void AnxietyCard(final int i, final int i2, final int i3, final Function1<? super Integer, Unit> function1, final Function1<? super Integer, Unit> function2, final Function1<? super Integer, Unit> function3, Composer composer, final int i4) {
        Composer composerStartRestartGroup = composer.startRestartGroup(487044549);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AnxietyCard)P(1!2,4)785@34927L2415,785@34887L2455:WellnessScreen.kt#7fnvlw");
        int i5 = i4;
        if ((i4 & 6) == 0) {
            i5 |= composerStartRestartGroup.changed(i) ? 4 : 2;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= composerStartRestartGroup.changed(i3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
        }
        int i6 = i5;
        if ((74899 & i6) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(487044549, i6, -1, "com.foodrankchallenge.ui.screens.wellness.AnxietyCard (WellnessScreen.kt:779)");
            }
            CardKt.Card(null, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(16)), null, null, null, ComposableLambdaKt.rememberComposableLambda(1728551607, true, new AnonymousClass1(CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("🌅 Mañana", TuplesKt.to(Integer.valueOf(i), function1)), TuplesKt.to("☀️ Tarde", TuplesKt.to(Integer.valueOf(i2), function2)), TuplesKt.to("🌙 Noche", TuplesKt.to(Integer.valueOf(i3), function3))})), composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 29);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WellnessScreenKt.AnxietyCard$lambda$38(i, i2, i3, function1, function2, function3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnxietyCard$lambda$38(int i, int i2, int i3, Function1 function1, Function1 function2, Function1 function3, int i4, Composer composer, int i5) {
        AnxietyCard(i, i2, i3, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BodyHistoryCard(final BodyEntry bodyEntry, final Function0<Unit> function0, Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1414293995);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(BodyHistoryCard)363@15301L11,363@15259L69,364@15335L2017,360@15107L2245:WellnessScreen.kt#7fnvlw");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(bodyEntry) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1414293995, i3, -1, "com.foodrankchallenge.ui.screens.wellness.BodyHistoryCard (WellnessScreen.kt:359)");
            }
            composer2 = composerStartRestartGroup;
            CardKt.Card(ClickableKt.m272clickableXHw0xAI$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, function0, 7, null), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12)), CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurfaceVariant(), 0L, 0L, 0L, composer2, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(-1413871779, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt.BodyHistoryCard.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope Card, Composer composer3, int i4) {
                    Function0<ComposeUiNode> function1;
                    Function0<ComposeUiNode> function2;
                    Function0<ComposeUiNode> function3;
                    Function0<ComposeUiNode> function4;
                    long scoreAverage;
                    Function0<ComposeUiNode> function5;
                    Intrinsics.checkNotNullParameter(Card, "$this$Card");
                    ComposerKt.sourceInformation(composer3, "C365@15345L2001:WellnessScreen.kt#7fnvlw");
                    if ((i4 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1413871779, i4, -1, "com.foodrankchallenge.ui.screens.wellness.BodyHistoryCard.<anonymous> (WellnessScreen.kt:365)");
                    }
                    Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(12));
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
                    BodyEntry bodyEntry2 = bodyEntry;
                    ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, centerVertically, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM684padding3ABfNKs);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i5 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
                    int i7 = ((438 >> 6) & 112) | 6;
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -469624497, "C372@15663L11,370@15546L274,377@15833L943,399@17041L295:WellnessScreen.kt#7fnvlw");
                    Modifier modifierM239backgroundbw27NRU$default = BackgroundKt.m239backgroundbw27NRU$default(ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(40)), RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getPrimaryContainer(), null, 2, null);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierM239backgroundbw27NRU$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i8 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
                    Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = (i8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i10 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -902273582, "C375@15778L28:WellnessScreen.kt#7fnvlw");
                    TextKt.m2717Text4IGK_g("📊", (Modifier) null, 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3078, 0, 131062);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
                        function3 = constructor3;
                        composer3.createNode(function3);
                    } else {
                        function3 = constructor3;
                        composer3.useNode();
                    }
                    Composer composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer3);
                    Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i12 = (i11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i13 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -902136314, "C379@16002L10,378@15890L134,380@16041L507:WellnessScreen.kt#7fnvlw");
                    TextKt.m2717Text4IGK_g(WellnessScreenKt.formatDateDisplay(bodyEntry2.getDate()), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodyMedium(), composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, companion);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int i14 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function4 = constructor4;
                        composer3.createNode(function4);
                    } else {
                        function4 = constructor4;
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
                    int i16 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 2065502964, "C:WellnessScreen.kt#7fnvlw");
                    composer3.startReplaceGroup(-764655080);
                    ComposerKt.sourceInformation(composer3, "382@16218L10,383@16286L11,381@16142L173");
                    if (bodyEntry2.getWeight() > 0.0f) {
                        TextKt.m2717Text4IGK_g("⚖️ " + bodyEntry2.getWeight() + " kg", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), composer3, 0, 0, 65530);
                    }
                    composer3.endReplaceGroup();
                    composer3.startReplaceGroup(-764648138);
                    ComposerKt.sourceInformation(composer3, "385@16433L10,386@16501L11,384@16358L172");
                    if (bodyEntry2.getWaist() > 0.0f) {
                        TextKt.m2717Text4IGK_g("📏 " + bodyEntry2.getWaist() + " cm", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), composer3, 0, 0, 65530);
                    }
                    composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.startReplaceGroup(525109082);
                    ComposerKt.sourceInformation(composer3, "389@16656L10,390@16724L11,389@16611L133");
                    if (bodyEntry2.getMenstruation()) {
                        TextKt.m2717Text4IGK_g("🌸 Con periodo", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), composer3, 6, 0, 65530);
                    }
                    composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (bodyEntry2.getStress() >= 8) {
                        scoreAverage = ColorKt.getScoreExcellent();
                    } else {
                        scoreAverage = bodyEntry2.getStress() >= 5 ? ColorKt.getScoreAverage() : ColorKt.getScorePoor();
                    }
                    Modifier modifierM239backgroundbw27NRU$default2 = BackgroundKt.m239backgroundbw27NRU$default(ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(36)), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(8))), scoreAverage, null, 2, null);
                    Alignment center2 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer3, modifierM239backgroundbw27NRU$default2);
                    Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int i17 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function5 = constructor5;
                        composer3.createNode(function5);
                    } else {
                        function5 = constructor5;
                        composer3.useNode();
                    }
                    Composer composerM3677constructorimpl5 = Updater.m3677constructorimpl(composer3);
                    Updater.m3684setimpl(composerM3677constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                        composerM3677constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                        composerM3677constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i18 = (i17 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    int i19 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -900827370, "C403@17234L88:WellnessScreen.kt#7fnvlw");
                    TextKt.m2717Text4IGK_g(String.valueOf(bodyEntry2.getStress()), (Modifier) null, ColorKt.getDarkBg1(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 200064, 0, 131026);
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
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WellnessScreenKt.BodyHistoryCard$lambda$19(bodyEntry, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BodyHistoryCard$lambda$19(BodyEntry bodyEntry, Function0 function0, int i, Composer composer, int i2) {
        BodyHistoryCard(bodyEntry, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void BodyTab(final WellnessUiState wellnessUiState, final WellnessViewModel wellnessViewModel, Composer composer, final int i) {
        Object obj;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-6957941);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(BodyTab)288@12207L2811,284@12041L2977:WellnessScreen.kt#7fnvlw");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(wellnessUiState) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(wellnessViewModel) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-6957941, i3, -1, "com.foodrankchallenge.ui.screens.wellness.BodyTab (WellnessScreen.kt:283)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues paddingValuesM677PaddingValues0680j_4 = PaddingKt.m677PaddingValues0680j_4(Dp.m6666constructorimpl(16));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
            composerStartRestartGroup.startReplaceGroup(171865060);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):WellnessScreen.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(wellnessUiState) | composerStartRestartGroup.changedInstance(wellnessViewModel);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return WellnessScreenKt.BodyTab$lambda$17$lambda$16(wellnessUiState, wellnessViewModel, (LazyListScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, paddingValuesM677PaddingValues0680j_4, false, horizontalOrVerticalM564spacedBy0680j_4, null, null, false, (Function1) obj, composerStartRestartGroup, 24966, 234);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return WellnessScreenKt.BodyTab$lambda$18(wellnessUiState, wellnessViewModel, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BodyTab$lambda$17$lambda$16(final WellnessUiState wellnessUiState, final WellnessViewModel wellnessViewModel, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(380445215, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$BodyTab$1$1$1

            /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$BodyTab$1$1$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: WellnessScreen.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                final /* synthetic */ WellnessUiState $uiState;
                final /* synthetic */ WellnessViewModel $vm;

                AnonymousClass1(WellnessUiState wellnessUiState, WellnessViewModel wellnessViewModel) {
                    this.$uiState = wellnessUiState;
                    this.$vm = wellnessViewModel;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$7$lambda$4$lambda$1$lambda$0(WellnessViewModel wellnessViewModel, String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    wellnessViewModel.setWeight(it);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$7$lambda$4$lambda$3$lambda$2(WellnessViewModel wellnessViewModel, String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    wellnessViewModel.setWaist(it);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$7$lambda$6$lambda$5(WellnessViewModel wellnessViewModel, String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    wellnessViewModel.setHeight(it);
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope Card, Composer composer, int i) {
                    Function0<ComposeUiNode> function0;
                    Function0<ComposeUiNode> function1;
                    Object obj;
                    Object obj2;
                    Intrinsics.checkNotNullParameter(Card, "$this$Card");
                    ComposerKt.sourceInformation(composer, "C292@12313L899:WellnessScreen.kt#7fnvlw");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1902331247, i, -1, "com.foodrankchallenge.ui.screens.wellness.BodyTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:292)");
                    }
                    Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
                    WellnessUiState wellnessUiState = this.$uiState;
                    final WellnessViewModel wellnessViewModel = this.$vm;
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
                    ComposerKt.sourceInformationMarkerStart(composer, 383807234, "C294@12525L10,293@12429L119,295@12569L445,302@13137L20,301@13035L159:WellnessScreen.kt#7fnvlw");
                    TextKt.m2717Text4IGK_g("Medidas", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), composer, 196614, 0, 65502);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i5 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
                    int i6 = (i5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i7 = ((48 >> 6) & 112) | 6;
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, 1840152460, "C297@12756L20,296@12652L157,299@12940L19,298@12834L158:WellnessScreen.kt#7fnvlw");
                    String weightStr = wellnessUiState.getWeightStr();
                    composer.startReplaceGroup(-1741752553);
                    ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(wellnessViewModel);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x02f7: CONSTRUCTOR (r8v7 'objRememberedValue' java.lang.Object) = (r7v2 'wellnessViewModel' com.foodrankchallenge.ui.screens.wellness.WellnessViewModel A[DONT_INLINE]) A[MD:(com.foodrankchallenge.ui.screens.wellness.WellnessViewModel):void (m)] call: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$BodyTab$1$1$1$1$$ExternalSyntheticLambda0.<init>(com.foodrankchallenge.ui.screens.wellness.WellnessViewModel):void type: CONSTRUCTOR in method: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$BodyTab$1$1$1.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: classes6.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$BodyTab$1$1$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 25 more
                            */
                        /*
                            Method dump skipped, instruction units count: 1047
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$BodyTab$1$1$1.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C291@12295L931,291@12255L971:WellnessScreen.kt#7fnvlw");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(380445215, i, -1, "com.foodrankchallenge.ui.screens.wellness.BodyTab.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:291)");
                    }
                    CardKt.Card(null, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(16)), null, null, null, ComposableLambdaKt.rememberComposableLambda(-1902331247, true, new AnonymousClass1(wellnessUiState, wellnessViewModel), composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 29);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(335933846, true, new WellnessScreenKt$BodyTab$1$1$2(wellnessUiState, wellnessViewModel)), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-72089769, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$BodyTab$1$1$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C314@13528L44:WellnessScreen.kt#7fnvlw");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-72089769, i, -1, "com.foodrankchallenge.ui.screens.wellness.BodyTab.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:314)");
                    }
                    WellnessScreenKt.MenstruationCard(wellnessUiState, wellnessViewModel, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-480113384, true, new WellnessScreenKt$BodyTab$1$1$4(wellnessUiState, wellnessViewModel)), 3, null);
            final String error = wellnessUiState.getError();
            if (error != null) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-715395841, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$BodyTab$1$1$5$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        ComposerKt.sourceInformation(composer, "C329@14106L11,329@14075L49:WellnessScreen.kt#7fnvlw");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-715395841, i, -1, "com.foodrankchallenge.ui.screens.wellness.BodyTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:329)");
                        }
                        TextKt.m2717Text4IGK_g(error, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 3, null);
            }
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-888136999, true, new WellnessScreenKt$BodyTab$1$1$6(wellnessViewModel, wellnessUiState)), 3, null);
            if (!wellnessUiState.getBodyHistory().isEmpty()) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$WellnessScreenKt.INSTANCE.m7482getLambda11$app_debug(), 3, null);
                final List<BodyEntry> bodyHistory = wellnessUiState.getBodyHistory();
                final WellnessScreenKt$BodyTab$lambda$17$lambda$16$$inlined$items$default$1 wellnessScreenKt$BodyTab$lambda$17$lambda$16$$inlined$items$default$1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$BodyTab$lambda$17$lambda$16$$inlined$items$default$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke((BodyEntry) obj);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Void invoke(BodyEntry bodyEntry) {
                        return null;
                    }
                };
                LazyColumn.items(bodyHistory.size(), null, new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$BodyTab$lambda$17$lambda$16$$inlined$items$default$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final Object invoke(int i) {
                        return wellnessScreenKt$BodyTab$lambda$17$lambda$16$$inlined$items$default$1.invoke(bodyHistory.get(i));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$BodyTab$lambda$17$lambda$16$$inlined$items$default$4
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
                        final BodyEntry bodyEntry = (BodyEntry) bodyHistory.get(i);
                        composer.startReplaceGroup(-909447911);
                        ComposerKt.sourceInformation(composer, "C*350@14912L26,350@14871L68:WellnessScreen.kt#7fnvlw");
                        composer.startReplaceGroup(-583525088);
                        ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
                        boolean zChangedInstance = composer.changedInstance(wellnessViewModel) | composer.changedInstance(bodyEntry);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            final WellnessViewModel wellnessViewModel2 = wellnessViewModel;
                            obj = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$BodyTab$1$1$7$1$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    wellnessViewModel2.loadDay(bodyEntry.getDate());
                                }
                            };
                            composer.updateRememberedValue(obj);
                        } else {
                            obj = objRememberedValue;
                        }
                        composer.endReplaceGroup();
                        WellnessScreenKt.BodyHistoryCard(bodyEntry, (Function0) obj, composer, (i4 >> 3) & 14);
                        composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }));
            }
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$WellnessScreenKt.INSTANCE.m7483getLambda12$app_debug(), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit BodyTab$lambda$18(WellnessUiState wellnessUiState, WellnessViewModel wellnessViewModel, int i, Composer composer, int i2) {
            BodyTab(wellnessUiState, wellnessViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void EnergyChip(final String str, Composer composer, final int i) {
            Composer composer2;
            Composer composerStartRestartGroup = composer.startRestartGroup(586121114);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(EnergyChip)275@11776L11,276@11802L148,273@11695L255:WellnessScreen.kt#7fnvlw");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= composerStartRestartGroup.changed(str) ? 4 : 2;
            }
            int i3 = i2;
            if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(586121114, i3, -1, "com.foodrankchallenge.ui.screens.wellness.EnergyChip (WellnessScreen.kt:272)");
                }
                composer2 = composerStartRestartGroup;
                SurfaceKt.m2567SurfaceT9BRK9s(null, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(6)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurface(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1234487413, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt.EnergyChip.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i4) {
                        ComposerKt.sourceInformation(composer3, "C278@11922L10,277@11812L132:WellnessScreen.kt#7fnvlw");
                        if ((i4 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1234487413, i4, -1, "com.foodrankchallenge.ui.screens.wellness.EnergyChip.<anonymous> (WellnessScreen.kt:277)");
                        }
                        TextKt.m2717Text4IGK_g(str, PaddingKt.m685paddingVpY3zN4(Modifier.INSTANCE, Dp.m6666constructorimpl(6), Dp.m6666constructorimpl(2)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 48, 0, 65532);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 121);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WellnessScreenKt.EnergyChip$lambda$12(str, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit EnergyChip$lambda$12(String str, int i, Composer composer, int i2) {
            EnergyChip(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        private static final void EvolutionTab(final WellnessUiState wellnessUiState, Composer composer, final int i) {
            Object obj;
            Object obj2;
            Composer composerStartRestartGroup = composer.startRestartGroup(404364123);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(EvolutionTab)567@25925L228,586@26706L7317,582@26540L7483:WellnessScreen.kt#7fnvlw");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(wellnessUiState) ? 4 : 2;
            }
            int i3 = i2;
            if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(404364123, i3, -1, "com.foodrankchallenge.ui.screens.wellness.EvolutionTab (WellnessScreen.kt:566)");
                }
                composerStartRestartGroup.startReplaceGroup(-608348760);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):WellnessScreen.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return WellnessScreenKt.EvolutionTab$lambda$29$lambda$28((String) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                final Function1 function1 = (Function1) obj;
                composerStartRestartGroup.endReplaceGroup();
                final List listReversed = CollectionsKt.reversed(wellnessUiState.getBodyHistory());
                ArrayList arrayList = new ArrayList();
                Iterator it = listReversed.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((BodyEntry) next).getWeight() > 0.0f) {
                        arrayList.add(next);
                    }
                }
                final ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listReversed) {
                    if (((BodyEntry) obj3).getWaist() > 0.0f) {
                        arrayList3.add(obj3);
                    }
                }
                final ArrayList arrayList4 = arrayList3;
                final List listReversed2 = CollectionsKt.reversed(wellnessUiState.getWellnessHistory());
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                PaddingValues paddingValuesM677PaddingValues0680j_4 = PaddingKt.m677PaddingValues0680j_4(Dp.m6666constructorimpl(16));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
                composerStartRestartGroup.startReplaceGroup(-608316679);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):WellnessScreen.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(arrayList4) | composerStartRestartGroup.changedInstance(listReversed2) | composerStartRestartGroup.changedInstance(listReversed);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return WellnessScreenKt.EvolutionTab$lambda$34$lambda$33(listReversed, arrayList2, function1, arrayList4, listReversed2, (LazyListScope) obj4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue2;
                }
                composerStartRestartGroup.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, paddingValuesM677PaddingValues0680j_4, false, horizontalOrVerticalM564spacedBy0680j_4, null, null, false, (Function1) obj2, composerStartRestartGroup, 24966, 234);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        return WellnessScreenKt.EvolutionTab$lambda$35(wellnessUiState, i, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String EvolutionTab$lambda$29$lambda$28(String dateStr) {
            Object objM7787constructorimpl;
            Intrinsics.checkNotNullParameter(dateStr, "dateStr");
            try {
                Result.Companion companion = Result.INSTANCE;
                Date date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(dateStr);
                Intrinsics.checkNotNull(date);
                objM7787constructorimpl = Result.m7787constructorimpl(new SimpleDateFormat("d/M", Locale.getDefault()).format(date));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                objM7787constructorimpl = dateStr;
            }
            return (String) objM7787constructorimpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit EvolutionTab$lambda$34$lambda$33(List list, final List list2, final Function1 function1, final List list3, final List list4, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-2066723513, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$EvolutionTab$1$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    String str;
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C601@27364L611,589@26751L1224:WellnessScreen.kt#7fnvlw");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2066723513, i, -1, "com.foodrankchallenge.ui.screens.wellness.EvolutionTab.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:589)");
                    }
                    if (list2.size() >= 2) {
                        float weight = ((BodyEntry) CollectionsKt.first((List) list2)).getWeight();
                        float weight2 = ((BodyEntry) CollectionsKt.last((List) list2)).getWeight();
                        float f = weight2 - weight;
                        String str2 = String.format("Último: " + weight2 + " kg  ·  Cambio: " + (f >= 0.0f ? "+" : "") + "%.1f kg", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        str = str2;
                    } else {
                        str = list2.size() == 1 ? "Último: " + ((BodyEntry) CollectionsKt.first((List) list2)).getWeight() + " kg" : "";
                    }
                    float fM6666constructorimpl = Dp.m6666constructorimpl(200);
                    final List<BodyEntry> list5 = list2;
                    final Function1<String, String> function2 = function1;
                    LineChartKt.m7157ChartCardhGBTI10("⚖️ Evolución del peso", str, null, fM6666constructorimpl, ComposableLambdaKt.rememberComposableLambda(651074248, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$EvolutionTab$1$1$1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            ComposerKt.sourceInformation(composer2, "C:WellnessScreen.kt#7fnvlw");
                            if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(651074248, i2, -1, "com.foodrankchallenge.ui.screens.wellness.EvolutionTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:602)");
                            }
                            if (list5.size() >= 2) {
                                composer2.startReplaceGroup(-1374975076);
                                ComposerKt.sourceInformation(composer2, "607@27689L11,603@27433L382");
                                List<BodyEntry> list6 = list5;
                                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                                Iterator<T> it = list6.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(Float.valueOf(((BodyEntry) it.next()).getWeight()));
                                }
                                ArrayList arrayList2 = arrayList;
                                List<BodyEntry> list7 = list5;
                                Function1<String, String> function3 = function2;
                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                                Iterator<T> it2 = list7.iterator();
                                while (it2.hasNext()) {
                                    arrayList3.add(function3.invoke(((BodyEntry) it2.next()).getDate()));
                                }
                                LineChartKt.m7158LineChartqKj4JfE(new LineChartData(arrayList2, arrayList3, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary(), 0.0f, 8, null), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, 0, 0.0f, 0.0f, false, false, composer2, 48, 508);
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(-1374559800);
                                ComposerKt.sourceInformation(composer2, "612@27861L82");
                                LineChartKt.EmptyChartPlaceholder("Registra al menos 2 medidas de peso para ver la evolución", null, composer2, 6, 2);
                                composer2.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 27654, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(698919024, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$EvolutionTab$1$1$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    String str;
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C631@28640L611,619@28033L1218:WellnessScreen.kt#7fnvlw");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(698919024, i, -1, "com.foodrankchallenge.ui.screens.wellness.EvolutionTab.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:619)");
                    }
                    if (list3.size() >= 2) {
                        float waist = ((BodyEntry) CollectionsKt.first((List) list3)).getWaist();
                        float waist2 = ((BodyEntry) CollectionsKt.last((List) list3)).getWaist();
                        float f = waist2 - waist;
                        String str2 = String.format("Último: " + waist2 + " cm  ·  Cambio: " + (f >= 0.0f ? "+" : "") + "%.1f cm", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        str = str2;
                    } else {
                        str = list3.size() == 1 ? "Último: " + ((BodyEntry) CollectionsKt.first((List) list3)).getWaist() + " cm" : "";
                    }
                    float fM6666constructorimpl = Dp.m6666constructorimpl(200);
                    final List<BodyEntry> list5 = list3;
                    final Function1<String, String> function2 = function1;
                    LineChartKt.m7157ChartCardhGBTI10("📏 Evolución de cintura", str, null, fM6666constructorimpl, ComposableLambdaKt.rememberComposableLambda(1162451377, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$EvolutionTab$1$1$2.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            ComposerKt.sourceInformation(composer2, "C:WellnessScreen.kt#7fnvlw");
                            if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1162451377, i2, -1, "com.foodrankchallenge.ui.screens.wellness.EvolutionTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:632)");
                            }
                            if (list5.size() >= 2) {
                                composer2.startReplaceGroup(-1373710338);
                                ComposerKt.sourceInformation(composer2, "637@28961L11,633@28708L380");
                                List<BodyEntry> list6 = list5;
                                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                                Iterator<T> it = list6.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(Float.valueOf(((BodyEntry) it.next()).getWaist()));
                                }
                                ArrayList arrayList2 = arrayList;
                                List<BodyEntry> list7 = list5;
                                Function1<String, String> function3 = function2;
                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                                Iterator<T> it2 = list7.iterator();
                                while (it2.hasNext()) {
                                    arrayList3.add(function3.invoke(((BodyEntry) it2.next()).getDate()));
                                }
                                LineChartKt.m7158LineChartqKj4JfE(new LineChartData(arrayList2, arrayList3, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getTertiary(), 0.0f, 8, null), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, 0, 0.0f, 0.0f, false, false, composer2, 48, 508);
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(-1373296891);
                                ComposerKt.sourceInformation(composer2, "642@29134L85");
                                LineChartKt.EmptyChartPlaceholder("Registra al menos 2 medidas de cintura para ver la evolución", null, composer2, 6, 2);
                                composer2.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 27654, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(953308431, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$EvolutionTab$1$1$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    String str;
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C657@29748L742,649@29307L1183:WellnessScreen.kt#7fnvlw");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(953308431, i, -1, "com.foodrankchallenge.ui.screens.wellness.EvolutionTab.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:649)");
                    }
                    if (!list4.isEmpty()) {
                        List<WellnessEntry> list5 = list4;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                        Iterator<T> it = list5.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(((WellnessEntry) it.next()).getMood()));
                        }
                        double dAverageOfInt = CollectionsKt.averageOfInt(arrayList);
                        List list6 = WellnessScreenKt.moodLabels;
                        int iCoerceIn = RangesKt.coerceIn((int) dAverageOfInt, 1, 5) - 1;
                        boolean z = false;
                        if (iCoerceIn >= 0 && iCoerceIn < list6.size()) {
                            z = true;
                        }
                        str = String.format("Media: %.1f / 5  ·  " + ((String) (z ? list6.get(iCoerceIn) : "Regular")), Arrays.copyOf(new Object[]{Double.valueOf(dAverageOfInt)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = "";
                    }
                    float fM6666constructorimpl = Dp.m6666constructorimpl(180);
                    final List<WellnessEntry> list7 = list4;
                    final Function1<String, String> function2 = function1;
                    LineChartKt.m7157ChartCardhGBTI10("😊 Evolución del ánimo", str, null, fM6666constructorimpl, ComposableLambdaKt.rememberComposableLambda(1416840784, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$EvolutionTab$1$1$3.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            ComposerKt.sourceInformation(composer2, "C:WellnessScreen.kt#7fnvlw");
                            if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1416840784, i2, -1, "com.foodrankchallenge.ui.screens.wellness.EvolutionTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:658)");
                            }
                            if (list7.size() >= 2) {
                                composer2.startReplaceGroup(-1372598368);
                                ComposerKt.sourceInformation(composer2, "659@29825L506");
                                List<WellnessEntry> list8 = list7;
                                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
                                Iterator<T> it2 = list8.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(Float.valueOf(((WellnessEntry) it2.next()).getMood()));
                                }
                                ArrayList arrayList3 = arrayList2;
                                List<WellnessEntry> list9 = list7;
                                Function1<String, String> function3 = function2;
                                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list9, 10));
                                Iterator<T> it3 = list9.iterator();
                                while (it3.hasNext()) {
                                    arrayList4.add(function3.invoke(((WellnessEntry) it3.next()).getDate()));
                                }
                                LineChartKt.m7158LineChartqKj4JfE(new LineChartData(arrayList3, arrayList4, ColorKt.getScoreGood(), 0.2f, null), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Float.valueOf(1.0f), Float.valueOf(5.0f), 0, 0.0f, 0.0f, false, false, composer2, 3504, 496);
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(-1372063959);
                                ComposerKt.sourceInformation(composer2, "671@30377L81");
                                LineChartKt.EmptyChartPlaceholder("Registra más entradas de bienestar para ver la tendencia", null, composer2, 6, 2);
                                composer2.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 27654, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1207697838, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$EvolutionTab$1$1$4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    String str;
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C686@31019L1995,678@30556L2458:WellnessScreen.kt#7fnvlw");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1207697838, i, -1, "com.foodrankchallenge.ui.screens.wellness.EvolutionTab.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:678)");
                    }
                    if (!list4.isEmpty()) {
                        List<WellnessEntry> list5 = list4;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                        Iterator<T> it = list5.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(((WellnessEntry) it.next()).getEnergy()));
                        }
                        double dAverageOfInt = CollectionsKt.averageOfInt(arrayList);
                        List<WellnessEntry> list6 = list4;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                        Iterator<T> it2 = list6.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(Integer.valueOf(((WellnessEntry) it2.next()).getSleep()));
                        }
                        String str2 = String.format("Energía media: %.1f  ·  Sueño medio: %.1f", Arrays.copyOf(new Object[]{Double.valueOf(dAverageOfInt), Double.valueOf(CollectionsKt.averageOfInt(arrayList2))}, 2));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        str = str2;
                    } else {
                        str = "";
                    }
                    float fM6666constructorimpl = Dp.m6666constructorimpl(200);
                    final List<WellnessEntry> list7 = list4;
                    final Function1<String, String> function2 = function1;
                    LineChartKt.m7157ChartCardhGBTI10("⚡ Energía y 💤 Sueño", str, null, fM6666constructorimpl, ComposableLambdaKt.rememberComposableLambda(1671230191, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$EvolutionTab$1$1$4.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            Function0<ComposeUiNode> function0;
                            ComposerKt.sourceInformation(composer2, "C:WellnessScreen.kt#7fnvlw");
                            if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1671230191, i2, -1, "com.foodrankchallenge.ui.screens.wellness.EvolutionTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:687)");
                            }
                            if (list7.size() >= 2) {
                                composer2.startReplaceGroup(-1371298290);
                                ComposerKt.sourceInformation(composer2, "688@31096L1341,716@32489L379");
                                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                List<WellnessEntry> list8 = list7;
                                Function1<String, String> function3 = function2;
                                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                int i3 = ((((6 << 3) & 112) << 6) & 896) | 6;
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
                                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                int i4 = (i3 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                int i5 = ((6 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer2, -1024171650, "C689@31161L599,705@32045L11,701@31785L630:WellnessScreen.kt#7fnvlw");
                                List<WellnessEntry> list9 = list8;
                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list9, 10));
                                Iterator<T> it3 = list9.iterator();
                                while (it3.hasNext()) {
                                    arrayList3.add(Float.valueOf(((WellnessEntry) it3.next()).getEnergy()));
                                }
                                ArrayList arrayList4 = arrayList3;
                                List<WellnessEntry> list10 = list8;
                                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list10, 10));
                                Iterator<T> it4 = list10.iterator();
                                while (it4.hasNext()) {
                                    arrayList5.add(function3.invoke(((WellnessEntry) it4.next()).getDate()));
                                    list10 = list10;
                                }
                                LineChartKt.m7158LineChartqKj4JfE(new LineChartData(arrayList4, arrayList5, ColorKt.getScoreExcellent(), 0.1f, null), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Float.valueOf(1.0f), Float.valueOf(10.0f), 0, 0.0f, 0.0f, true, false, composer2, 12586416, 368);
                                List<WellnessEntry> list11 = list8;
                                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list11, 10));
                                Iterator<T> it5 = list11.iterator();
                                while (it5.hasNext()) {
                                    arrayList6.add(Float.valueOf(((WellnessEntry) it5.next()).getSleep()));
                                }
                                LineChartKt.m7158LineChartqKj4JfE(new LineChartData(arrayList6, CollectionsKt.emptyList(), MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary(), 0.05f, null), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Float.valueOf(1.0f), Float.valueOf(10.0f), 0, 0.0f, 0.0f, false, false, composer2, 113249712, 112);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                Modifier modifierM688paddingqDBjuR0$default = PaddingKt.m688paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6666constructorimpl(4), 0.0f, 0.0f, 13, null);
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
                                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM688paddingqDBjuR0$default);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int i6 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
                                Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                int i7 = (i6 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                int i8 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer2, -1022681232, "C720@32698L53,721@32809L11,721@32776L70:WellnessScreen.kt#7fnvlw");
                                WellnessScreenKt.m7502LegendItemIv8Zu3U(ColorKt.getScoreExcellent(), "Energía", composer2, 54);
                                WellnessScreenKt.m7502LegendItemIv8Zu3U(MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary(), "Sueño", composer2, 48);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(-1369547658);
                                ComposerKt.sourceInformation(composer2, "724@32914L68");
                                LineChartKt.EmptyChartPlaceholder("Registra más entradas para ver la tendencia", null, composer2, 6, 2);
                                composer2.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 27654, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((BodyEntry) obj).getStress() >= 0) {
                    arrayList.add(obj);
                }
            }
            final ArrayList arrayList2 = arrayList;
            if (arrayList2.size() >= 2) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(306054348, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$EvolutionTab$1$1$5
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        ComposerKt.sourceInformation(composer, "C737@33407L537,733@33219L725:WellnessScreen.kt#7fnvlw");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(306054348, i, -1, "com.foodrankchallenge.ui.screens.wellness.EvolutionTab.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:733)");
                        }
                        float fM6666constructorimpl = Dp.m6666constructorimpl(180);
                        final List<BodyEntry> list5 = arrayList2;
                        final Function1<String, String> function2 = function1;
                        LineChartKt.m7157ChartCardhGBTI10("🧘 Nivel de bienestar", "10 = sin estrés · 0 = muy estresado", null, fM6666constructorimpl, ComposableLambdaKt.rememberComposableLambda(-1614928627, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$EvolutionTab$1$1$5.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i2) {
                                ComposerKt.sourceInformation(composer2, "C738@33429L497:WellnessScreen.kt#7fnvlw");
                                if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1614928627, i2, -1, "com.foodrankchallenge.ui.screens.wellness.EvolutionTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:738)");
                                }
                                List<BodyEntry> list6 = list5;
                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                                Iterator<T> it = list6.iterator();
                                while (it.hasNext()) {
                                    arrayList3.add(Float.valueOf(((BodyEntry) it.next()).getStress()));
                                }
                                ArrayList arrayList4 = arrayList3;
                                List<BodyEntry> list7 = list5;
                                Function1<String, String> function3 = function2;
                                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                                Iterator<T> it2 = list7.iterator();
                                while (it2.hasNext()) {
                                    arrayList5.add(function3.invoke(((BodyEntry) it2.next()).getDate()));
                                }
                                LineChartKt.m7158LineChartqKj4JfE(new LineChartData(arrayList4, arrayList5, ColorKt.getScoreAverage(), 0.15f, null), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Float.valueOf(0.0f), Float.valueOf(10.0f), 0, 0.0f, 0.0f, false, false, composer2, 3504, 496);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 27702, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 3, null);
            }
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$WellnessScreenKt.INSTANCE.m7487getLambda16$app_debug(), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit EvolutionTab$lambda$35(WellnessUiState wellnessUiState, int i, Composer composer, int i2) {
            EvolutionTab(wellnessUiState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: LegendItem-Iv8Zu3U, reason: not valid java name */
        public static final void m7502LegendItemIv8Zu3U(final long j, String str, Composer composer, final int i) {
            Composer composer2;
            final String str2;
            Composer composerStartRestartGroup = composer.startRestartGroup(173084439);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(LegendItem)P(0:c#ui.graphics.Color)759@34097L394:WellnessScreen.kt#7fnvlw");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= composerStartRestartGroup.changed(j) ? 4 : 2;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
            }
            int i3 = i2;
            if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                str2 = str;
                composer2 = composerStartRestartGroup;
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(173084439, i3, -1, "com.foodrankchallenge.ui.screens.wellness.LegendItem (WellnessScreen.kt:758)");
                }
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, centerVertically, composerStartRestartGroup, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i4 = ((((432 << 3) & 112) << 6) & 896) | 6;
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
                int i6 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1624553688, "C760@34211L145,766@34399L10,767@34456L11,766@34365L120:WellnessScreen.kt#7fnvlw");
                BoxKt.Box(BackgroundKt.m239backgroundbw27NRU$default(ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(10)), RoundedCornerShapeKt.getCircleShape()), j, null, 2, null), composerStartRestartGroup, 0);
                composer2 = composerStartRestartGroup;
                str2 = str;
                TextKt.m2717Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelSmall(), composerStartRestartGroup, (i3 >> 3) & 14, 0, 65530);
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
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WellnessScreenKt.LegendItem_Iv8Zu3U$lambda$37(j, str2, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit LegendItem_Iv8Zu3U$lambda$37(long j, String str, int i, Composer composer, int i2) {
            m7502LegendItemIv8Zu3U(j, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void MenstruationCard(final WellnessUiState wellnessUiState, final WellnessViewModel wellnessViewModel, Composer composer, final int i) {
            Object objMutableStateOf$default;
            int i2;
            SimpleDateFormat simpleDateFormat;
            Composer composer2;
            Object objM7787constructorimpl;
            long jLongValue;
            Object obj;
            Composer composerStartRestartGroup = composer.startRestartGroup(2125130431);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(MenstruationCard)415@17742L34,436@18830L6986,436@18790L7026:WellnessScreen.kt#7fnvlw");
            int i3 = i;
            if ((i & 6) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(wellnessUiState) ? 4 : 2;
            }
            if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(wellnessViewModel) ? 32 : 16;
            }
            int i4 = i3;
            if ((i4 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2125130431, i4, -1, "com.foodrankchallenge.ui.screens.wellness.MenstruationCard (WellnessScreen.kt:414)");
                }
                composerStartRestartGroup.startReplaceGroup(1467221079);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):WellnessScreen.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                } else {
                    objMutableStateOf$default = objRememberedValue;
                }
                final MutableState mutableState = (MutableState) objMutableStateOf$default;
                composerStartRestartGroup.endReplaceGroup();
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("d MMM yyyy", new Locale("es"));
                composerStartRestartGroup.startReplaceGroup(1467227419);
                ComposerKt.sourceInformation(composerStartRestartGroup, "423@18199L66,425@18323L26,426@18379L246,432@18655L73,433@18739L39,424@18274L504");
                if (MenstruationCard$lambda$21(mutableState)) {
                    if (wellnessUiState.getMenstruationStartDate().length() > 0) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Date date = simpleDateFormat2.parse(wellnessUiState.getMenstruationStartDate());
                            objM7787constructorimpl = Result.m7787constructorimpl(date != null ? Long.valueOf(date.getTime()) : null);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                        }
                        Long l = (Long) (Result.m7793isFailureimpl(objM7787constructorimpl) ? null : objM7787constructorimpl);
                        jLongValue = l != null ? l.longValue() : System.currentTimeMillis();
                    } else {
                        jLongValue = System.currentTimeMillis();
                    }
                    final DatePickerState datePickerStateM2057rememberDatePickerStateEU0dCGE = DatePickerKt.m2057rememberDatePickerStateEU0dCGE(Long.valueOf(jLongValue), null, null, 0, null, composerStartRestartGroup, 0, 30);
                    composerStartRestartGroup.startReplaceGroup(1467239663);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):WellnessScreen.kt#9igjgp");
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WellnessScreenKt.MenstruationCard$lambda$25$lambda$24(mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    simpleDateFormat = simpleDateFormat2;
                    i2 = 54;
                    DatePickerDialog_androidKt.m2049DatePickerDialogGmEhDVc((Function0) obj, ComposableLambdaKt.rememberComposableLambda(-1544209102, true, new AnonymousClass2(datePickerStateM2057rememberDatePickerStateEU0dCGE, wellnessViewModel, simpleDateFormat, mutableState), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-973937296, true, new AnonymousClass3(mutableState), composerStartRestartGroup, 54), null, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(748149883, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt.MenstruationCard.4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope DatePickerDialog, Composer composer3, int i5) {
                            Intrinsics.checkNotNullParameter(DatePickerDialog, "$this$DatePickerDialog");
                            ComposerKt.sourceInformation(composer3, "C433@18741L35:WellnessScreen.kt#7fnvlw");
                            if ((i5 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(748149883, i5, -1, "com.foodrankchallenge.ui.screens.wellness.MenstruationCard.<anonymous> (WellnessScreen.kt:433)");
                            }
                            DatePickerKt.DatePicker(datePickerStateM2057rememberDatePickerStateEU0dCGE, null, null, null, null, false, null, composer3, 0, WebSocketProtocol.PAYLOAD_SHORT);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 100666422, 244);
                } else {
                    i2 = 54;
                    simpleDateFormat = simpleDateFormat2;
                }
                composerStartRestartGroup.endReplaceGroup();
                RoundedCornerShape roundedCornerShapeM967RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(16));
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1482392819, true, new AnonymousClass5(wellnessUiState, wellnessViewModel, mutableState, simpleDateFormat3, simpleDateFormat), composerStartRestartGroup, i2);
                composer2 = composerStartRestartGroup;
                CardKt.Card(null, roundedCornerShapeM967RoundedCornerShape0680j_4, null, null, null, composableLambdaRememberComposableLambda, composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 29);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WellnessScreenKt.MenstruationCard$lambda$26(wellnessUiState, wellnessViewModel, i, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }

        private static final boolean MenstruationCard$lambda$21(MutableState<Boolean> mutableState) {
            return mutableState.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void MenstruationCard$lambda$22(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit MenstruationCard$lambda$25$lambda$24(MutableState mutableState) {
            MenstruationCard$lambda$22(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit MenstruationCard$lambda$26(WellnessUiState wellnessUiState, WellnessViewModel wellnessViewModel, int i, Composer composer, int i2) {
            MenstruationCard(wellnessUiState, wellnessViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void MetricField(final String str, final String str2, final Function1<? super String, Unit> function1, Modifier modifier, Composer composer, final int i, final int i2) {
            Modifier modifier2;
            Modifier modifier3;
            Composer composerStartRestartGroup = composer.startRestartGroup(-705488263);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(MetricField)P(!1,3,2)882@39475L15,880@39386L281:WellnessScreen.kt#7fnvlw");
            int i3 = i;
            if ((i2 & 1) != 0) {
                i3 |= 6;
            } else if ((i & 6) == 0) {
                i3 |= composerStartRestartGroup.changed(str) ? 4 : 2;
            }
            if ((i2 & 2) != 0) {
                i3 |= 48;
            } else if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
            }
            int i4 = i2 & 8;
            if (i4 != 0) {
                i3 |= 3072;
                modifier2 = modifier;
            } else if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            } else {
                modifier2 = modifier;
            }
            if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-705488263, i3, -1, "com.foodrankchallenge.ui.screens.wellness.MetricField (WellnessScreen.kt:879)");
                }
                OutlinedTextFieldKt.OutlinedTextField(str2, function1, companion, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(898632607, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt.MetricField.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i5) {
                        ComposerKt.sourceInformation(composer2, "C882@39477L11:WellnessScreen.kt#7fnvlw");
                        if ((i5 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(898632607, i5, -1, "com.foodrankchallenge.ui.screens.wellness.MetricField.<anonymous> (WellnessScreen.kt:882)");
                        }
                        TextKt.m2717Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m6362getDecimalPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(10)), (TextFieldColors) null, composerStartRestartGroup, ((i3 >> 3) & 14) | 1572864 | ((i3 >> 3) & 112) | ((i3 >> 3) & 896), 12779520, 0, 6127544);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier4 = modifier3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WellnessScreenKt.MetricField$lambda$40(str, str2, function1, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit MetricField$lambda$40(String str, String str2, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
            MetricField(str, str2, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void SliderCard(final String str, final int i, final Function1<? super Integer, Unit> function1, final String str2, final String str3, ClosedFloatingPointRange<Float> closedFloatingPointRange, int i2, Composer composer, final int i3, final int i4) {
            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo;
            int i5;
            int i6;
            ClosedFloatingPointRange<Float> closedFloatingPointRange2;
            int i7;
            long scoreAverage;
            Composer composer2;
            Composer composerStartRestartGroup = composer.startRestartGroup(-2140998841);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(SliderCard)P(4,5,2,1!1,6)851@37786L1460,851@37746L1500:WellnessScreen.kt#7fnvlw");
            int i8 = i3;
            if ((i4 & 1) != 0) {
                i8 |= 6;
            } else if ((i3 & 6) == 0) {
                i8 |= composerStartRestartGroup.changed(str) ? 4 : 2;
            }
            if ((i4 & 2) != 0) {
                i8 |= 48;
            } else if ((i3 & 48) == 0) {
                i8 |= composerStartRestartGroup.changed(i) ? 32 : 16;
            }
            if ((i4 & 4) != 0) {
                i8 |= 384;
            } else if ((i3 & 384) == 0) {
                i8 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
            }
            if ((i4 & 8) != 0) {
                i8 |= 3072;
            } else if ((i3 & 3072) == 0) {
                i8 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
            }
            if ((i4 & 16) != 0) {
                i8 |= 24576;
            } else if ((i3 & 24576) == 0) {
                i8 |= composerStartRestartGroup.changed(str3) ? 16384 : 8192;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                    int i9 = composerStartRestartGroup.changed(closedFloatingPointRangeRangeTo) ? 131072 : 65536;
                    i8 |= i9;
                } else {
                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                }
                i8 |= i9;
            } else {
                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
            }
            int i10 = i4 & 64;
            if (i10 != 0) {
                i8 |= 1572864;
                i5 = i2;
            } else if ((1572864 & i3) == 0) {
                i5 = i2;
                i8 |= composerStartRestartGroup.changed(i5) ? 1048576 : 524288;
            } else {
                i5 = i2;
            }
            if ((599187 & i8) == 599186 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                i7 = i5;
                composer2 = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i3 & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if ((i4 & 32) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(1.0f, 10.0f);
                        i8 &= -458753;
                    }
                    if (i10 != 0) {
                        i6 = i8;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        i7 = 8;
                    } else {
                        i6 = i8;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        i7 = i5;
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i4 & 32) != 0) {
                        i8 &= -458753;
                    }
                    i6 = i8;
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    i7 = i5;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2140998841, i6, -1, "com.foodrankchallenge.ui.screens.wellness.SliderCard (WellnessScreen.kt:844)");
                }
                if (i >= 8) {
                    scoreAverage = ColorKt.getScoreExcellent();
                } else if (i >= 6) {
                    scoreAverage = ColorKt.getScoreGood();
                } else {
                    scoreAverage = i >= 4 ? ColorKt.getScoreAverage() : ColorKt.getScorePoor();
                }
                composer2 = composerStartRestartGroup;
                CardKt.Card(null, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(16)), null, null, null, ComposableLambdaKt.rememberComposableLambda(6551957, true, new C08131(i, scoreAverage, function1, closedFloatingPointRange2, i7, str, str2, str3), composerStartRestartGroup, 54), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 29);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final ClosedFloatingPointRange<Float> closedFloatingPointRange3 = closedFloatingPointRange2;
                final int i11 = i7;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WellnessScreenKt.SliderCard$lambda$39(str, i, function1, str2, str3, closedFloatingPointRange3, i11, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SliderCard$lambda$39(String str, int i, Function1 function1, String str2, String str3, ClosedFloatingPointRange closedFloatingPointRange, int i2, int i3, int i4, Composer composer, int i5) {
            SliderCard(str, i, function1, str2, str3, closedFloatingPointRange, i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void WellnessHistoryCard(final WellnessEntry wellnessEntry, final Function0<Unit> function0, Composer composer, final int i) {
            Composer composer2;
            Composer composerStartRestartGroup = composer.startRestartGroup(-1167349723);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(WellnessHistoryCard)241@10370L11,241@10328L69,242@10404L1232,238@10176L1460:WellnessScreen.kt#7fnvlw");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(wellnessEntry) ? 4 : 2;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
            }
            int i3 = i2;
            if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1167349723, i3, -1, "com.foodrankchallenge.ui.screens.wellness.WellnessHistoryCard (WellnessScreen.kt:237)");
                }
                composer2 = composerStartRestartGroup;
                CardKt.Card(ClickableKt.m272clickableXHw0xAI$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, function0, 7, null), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12)), CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurfaceVariant(), 0L, 0L, 0L, composer2, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(1399174039, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt.WellnessHistoryCard.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope Card, Composer composer3, int i4) {
                        Function0<ComposeUiNode> function1;
                        Function0<ComposeUiNode> function2;
                        Function0<ComposeUiNode> function3;
                        Intrinsics.checkNotNullParameter(Card, "$this$Card");
                        ComposerKt.sourceInformation(composer3, "C243@10414L1216:WellnessScreen.kt#7fnvlw");
                        if ((i4 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1399174039, i4, -1, "com.foodrankchallenge.ui.screens.wellness.WellnessHistoryCard.<anonymous> (WellnessScreen.kt:243)");
                        }
                        Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(12));
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
                        WellnessEntry wellnessEntry2 = wellnessEntry;
                        ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, centerVertically, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM684padding3ABfNKs);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int i5 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
                        int i7 = ((438 >> 6) & 112) | 6;
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -445373981, "C248@10615L69,249@10697L709,262@11419L201:WellnessScreen.kt#7fnvlw");
                        List list = WellnessScreenKt.moodEmojis;
                        int mood = wellnessEntry2.getMood() - 1;
                        TextKt.m2717Text4IGK_g((String) (mood >= 0 && mood < list.size() ? list.get(mood) : "😐"), (Modifier) null, 0L, TextUnitKt.getSp(28), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3072, 0, 131062);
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
                        ComposerKt.sourceInformationMarkerStart(composer3, 633070195, "C251@10866L10,250@10754L134,253@11004L10,254@11068L11,252@10905L192:WellnessScreen.kt#7fnvlw");
                        TextKt.m2717Text4IGK_g(WellnessScreenKt.formatDateDisplay(wellnessEntry2.getDate()), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodyMedium(), composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                        List list2 = WellnessScreenKt.moodLabels;
                        int mood2 = wellnessEntry2.getMood() - 1;
                        TextKt.m2717Text4IGK_g((String) (mood2 >= 0 && mood2 < list2.size() ? list2.get(mood2) : "Regular"), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), composer3, 0, 0, 65530);
                        composer3.startReplaceGroup(990264104);
                        ComposerKt.sourceInformation(composer3, "257@11239L10,258@11307L11,256@11166L208");
                        if (!StringsKt.isBlank(wellnessEntry2.getNotes())) {
                            TextKt.m2717Text4IGK_g("\"" + wellnessEntry2.getNotes() + "\"", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), composer3, 0, 3072, 57338);
                        }
                        composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Alignment.Horizontal end = Alignment.INSTANCE.getEnd();
                        ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), end, composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, companion);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int i11 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            function3 = constructor3;
                            composer3.createNode(function3);
                        } else {
                            function3 = constructor3;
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
                        int i13 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 633775476, "C263@11481L31,264@11529L29,265@11575L31:WellnessScreen.kt#7fnvlw");
                        WellnessScreenKt.EnergyChip("⚡ " + wellnessEntry2.getEnergy(), composer3, 0);
                        SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(2)), composer3, 6);
                        WellnessScreenKt.EnergyChip("💤 " + wellnessEntry2.getSleep(), composer3, 0);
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
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WellnessScreenKt.WellnessHistoryCard$lambda$11(wellnessEntry, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit WellnessHistoryCard$lambda$11(WellnessEntry wellnessEntry, Function0 function0, int i, Composer composer, int i2) {
            WellnessHistoryCard(wellnessEntry, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        public static final void WellnessScreen(WellnessViewModel wellnessViewModel, Composer composer, final int i, final int i2) {
            final WellnessViewModel wellnessViewModel2;
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            int i3;
            Composer composerStartRestartGroup = composer.startRestartGroup(1997003737);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(WellnessScreen)54@2377L29,56@2412L2932:WellnessScreen.kt#7fnvlw");
            int i4 = i;
            if ((i & 6) == 0) {
                if ((i2 & 1) == 0) {
                    wellnessViewModel2 = wellnessViewModel;
                    if (composerStartRestartGroup.changedInstance(wellnessViewModel2)) {
                        i3 = 4;
                    }
                    i4 |= i3;
                } else {
                    wellnessViewModel2 = wellnessViewModel;
                }
                i3 = 2;
                i4 |= i3;
            } else {
                wellnessViewModel2 = wellnessViewModel;
            }
            int i5 = i4;
            if ((i5 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "52@2320L15");
                if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 1) != 0) {
                        i5 &= -15;
                    }
                } else if ((i2 & 1) != 0) {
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
                    ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) WellnessViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i6 << 3) & 896) | 36936, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    i5 &= -15;
                    wellnessViewModel2 = (WellnessViewModel) viewModel;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1997003737, i5, -1, "com.foodrankchallenge.ui.screens.wellness.WellnessScreen (WellnessScreen.kt:53)");
                }
                final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(wellnessViewModel2.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i7 = ((((6 << 3) & 112) << 6) & 896) | 6;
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
                if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i9 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 801340065, "C60@2573L11,62@2638L493,58@2482L649,75@3216L11,77@3288L1215,74@3173L1330,105@4552L396,105@4513L435:WellnessScreen.kt#7fnvlw");
                SurfaceKt.m2567SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurface(), 0L, Dp.m6666constructorimpl(2), 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-854944408, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessScreen$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i10) {
                        ComposerKt.sourceInformation(composer2, "C63@2652L469:WellnessScreen.kt#7fnvlw");
                        if ((i10 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-854944408, i10, -1, "com.foodrankchallenge.ui.screens.wellness.WellnessScreen.<anonymous>.<anonymous> (WellnessScreen.kt:63)");
                        }
                        Modifier modifierM685paddingVpY3zN4 = PaddingKt.m685paddingVpY3zN4(Modifier.INSTANCE, Dp.m6666constructorimpl(16), Dp.m6666constructorimpl(12));
                        State<WellnessUiState> state = stateCollectAsStateWithLifecycle;
                        ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM685paddingVpY3zN4);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int i11 = ((((6 << 3) & 112) << 6) & 896) | 6;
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
                        Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i12 = (i11 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i13 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, 268321856, "C64@2784L10,64@2744L95,67@2997L10,68@3061L11,65@2856L251:WellnessScreen.kt#7fnvlw");
                        TextKt.m2717Text4IGK_g("Bienestar", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineSmall(), composer2, 196614, 0, 65502);
                        TextKt.m2717Text4IGK_g(WellnessScreenKt.WellnessScreen$lambda$1(state).isToday() ? "Hoy" : WellnessScreenKt.formatDateDisplay(WellnessScreenKt.WellnessScreen$lambda$1(state).getSelectedDate()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 0, 65530);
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
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12607494, 106);
                SurfaceKt.m2567SurfaceT9BRK9s(null, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurfaceVariant(), 0L, Dp.m6666constructorimpl(1), 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1505221969, true, new WellnessScreenKt$WellnessScreen$1$2(wellnessViewModel2, stateCollectAsStateWithLifecycle), composerStartRestartGroup, 54), composerStartRestartGroup, 12607488, 107);
                TabRowKt.m2622TabRowpAZo6Ak(WellnessScreen$lambda$1(stateCollectAsStateWithLifecycle).getTab(), null, 0L, 0L, null, null, ComposableLambdaKt.rememberComposableLambda(801102219, true, new WellnessScreenKt$WellnessScreen$1$3(wellnessViewModel2, stateCollectAsStateWithLifecycle), composerStartRestartGroup, 54), composerStartRestartGroup, 1572864, 62);
                if (WellnessScreen$lambda$1(stateCollectAsStateWithLifecycle).isLoading()) {
                    composerStartRestartGroup.startReplaceGroup(803735124);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "115@4995L124");
                    Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default2);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i10 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        function1 = constructor2;
                        composerStartRestartGroup.createNode(function1);
                    } else {
                        function1 = constructor2;
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composerStartRestartGroup);
                    Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11 = (i10 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i12 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -992209809, "C116@5078L27:WellnessScreen.kt#7fnvlw");
                    ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composerStartRestartGroup, 0, 31);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(803889597);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "");
                    switch (WellnessScreen$lambda$1(stateCollectAsStateWithLifecycle).getTab()) {
                        case 0:
                            composerStartRestartGroup.startReplaceGroup(-1498087111);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "120@5191L31");
                            WellnessTab(WellnessScreen$lambda$1(stateCollectAsStateWithLifecycle), wellnessViewModel2, composerStartRestartGroup, (i5 << 3) & 112);
                            composerStartRestartGroup.endReplaceGroup();
                            break;
                        case 1:
                            composerStartRestartGroup.startReplaceGroup(-1498085419);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "121@5244L27");
                            BodyTab(WellnessScreen$lambda$1(stateCollectAsStateWithLifecycle), wellnessViewModel2, composerStartRestartGroup, (i5 << 3) & 112);
                            composerStartRestartGroup.endReplaceGroup();
                            break;
                        case 2:
                            composerStartRestartGroup.startReplaceGroup(-1498083857);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "122@5293L21");
                            EvolutionTab(WellnessScreen$lambda$1(stateCollectAsStateWithLifecycle), composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            break;
                        default:
                            composerStartRestartGroup.startReplaceGroup(804074760);
                            composerStartRestartGroup.endReplaceGroup();
                            break;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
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
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WellnessScreenKt.WellnessScreen$lambda$4(wellnessViewModel2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WellnessUiState WellnessScreen$lambda$1(State<WellnessUiState> state) {
            return state.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit WellnessScreen$lambda$4(WellnessViewModel wellnessViewModel, int i, int i2, Composer composer, int i3) {
            WellnessScreen(wellnessViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            return Unit.INSTANCE;
        }

        private static final void WellnessTab(final WellnessUiState wellnessUiState, final WellnessViewModel wellnessViewModel, Composer composer, final int i) {
            Object obj;
            Composer composer2;
            Composer composerStartRestartGroup = composer.startRestartGroup(-1292726616);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(WellnessTab)134@5605L4474,130@5439L4640:WellnessScreen.kt#7fnvlw");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(wellnessUiState) ? 4 : 2;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(wellnessViewModel) ? 32 : 16;
            }
            int i3 = i2;
            if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1292726616, i3, -1, "com.foodrankchallenge.ui.screens.wellness.WellnessTab (WellnessScreen.kt:129)");
                }
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                PaddingValues paddingValuesM677PaddingValues0680j_4 = PaddingKt.m677PaddingValues0680j_4(Dp.m6666constructorimpl(16));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
                composerStartRestartGroup.startReplaceGroup(21951872);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):WellnessScreen.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(wellnessUiState) | composerStartRestartGroup.changedInstance(wellnessViewModel);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WellnessScreenKt.WellnessTab$lambda$9$lambda$8(wellnessUiState, wellnessViewModel, (LazyListScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, paddingValuesM677PaddingValues0680j_4, false, horizontalOrVerticalM564spacedBy0680j_4, null, null, false, (Function1) obj, composerStartRestartGroup, 24966, 234);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WellnessScreenKt.WellnessTab$lambda$10(wellnessUiState, wellnessViewModel, i, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit WellnessTab$lambda$10(WellnessUiState wellnessUiState, WellnessViewModel wellnessViewModel, int i, Composer composer, int i2) {
            WellnessTab(wellnessUiState, wellnessViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit WellnessTab$lambda$9$lambda$8(final WellnessUiState wellnessUiState, final WellnessViewModel wellnessViewModel, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1413418436, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessTab$1$1$1

                /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessTab$1$1$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: WellnessScreen.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ WellnessUiState $uiState;
                    final /* synthetic */ WellnessViewModel $vm;

                    AnonymousClass1(WellnessUiState wellnessUiState, WellnessViewModel wellnessViewModel) {
                        this.$uiState = wellnessUiState;
                        this.$vm = wellnessViewModel;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$1$lambda$0(WellnessViewModel wellnessViewModel, int i) {
                        wellnessViewModel.setMood(i + 1);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope Card, Composer composer, int i) {
                        Function0<ComposeUiNode> function0;
                        Function0<ComposeUiNode> function1;
                        Object obj;
                        Function0<ComposeUiNode> function2;
                        long j;
                        Intrinsics.checkNotNullParameter(Card, "$this$Card");
                        ComposerKt.sourceInformation(composer, "C138@5717L2096:WellnessScreen.kt#7fnvlw");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-127204946, i, -1, "com.foodrankchallenge.ui.screens.wellness.WellnessTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:138)");
                        }
                        Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
                        WellnessUiState wellnessUiState = this.$uiState;
                        final WellnessViewModel wellnessViewModel = this.$vm;
                        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        boolean z = false;
                        String str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684padding3ABfNKs);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int i2 = ((((54 << 3) & 112) << 6) & 896) | 6;
                        String str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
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
                        Composer composer2 = composer;
                        String str3 = "C88@4444L9:Column.kt#2w3rfo";
                        ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i4 = ((54 >> 6) & 112) | 6;
                        Composer composer3 = composer2;
                        ComposerKt.sourceInformationMarkerStart(composer3, -1988853448, "C140@5942L10,139@5833L132,141@5986L1809:WellnessScreen.kt#7fnvlw");
                        TextKt.m2717Text4IGK_g("¿Como te encuentras?", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getTitleMedium(), composer2, 196614, 0, 65502);
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.HorizontalOrVertical spaceEvenly = Arrangement.INSTANCE.getSpaceEvenly();
                        char c = '6';
                        ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceEvenly, Alignment.INSTANCE.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int i5 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
                        int i6 = (i5 >> 6) & 14;
                        boolean z2 = false;
                        ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i7 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -573683007, "C:WellnessScreen.kt#7fnvlw");
                        composer3.startReplaceGroup(1644062423);
                        ComposerKt.sourceInformation(composer3, "*157@7056L25,147@6312L1435");
                        List list = WellnessScreenKt.moodEmojis;
                        boolean z3 = false;
                        int i8 = 0;
                        for (Object obj2 : list) {
                            int i9 = i8 + 1;
                            if (i8 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            String str4 = (String) obj2;
                            final int i10 = i8;
                            List list2 = list;
                            WellnessUiState wellnessUiState2 = wellnessUiState;
                            boolean z4 = z3;
                            boolean z5 = wellnessUiState.getMood() == i10 + 1;
                            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                            char c2 = c;
                            boolean z6 = z2;
                            int i11 = i7;
                            Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12)));
                            composer3.startReplaceGroup(1644073423);
                            ComposerKt.sourceInformation(composer3, "151@6601L11");
                            long primaryContainer = z5 ? MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getPrimaryContainer() : Color.INSTANCE.m4219getTransparent0d7_KjU();
                            composer3.endReplaceGroup();
                            Modifier modifierM239backgroundbw27NRU$default = BackgroundKt.m239backgroundbw27NRU$default(modifierClip, primaryContainer, null, 2, null);
                            float fM6666constructorimpl = z5 ? Dp.m6666constructorimpl(2) : Dp.m6666constructorimpl(0);
                            composer3.startReplaceGroup(1644081478);
                            ComposerKt.sourceInformation(composer3, "154@6853L11");
                            long primary = z5 ? MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getPrimary() : Color.INSTANCE.m4219getTransparent0d7_KjU();
                            composer3.endReplaceGroup();
                            Composer composer4 = composer2;
                            Composer composer5 = composer3;
                            Modifier modifierM250borderxT4_qwU = BorderKt.m250borderxT4_qwU(modifierM239backgroundbw27NRU$default, fM6666constructorimpl, primary, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12)));
                            composer3.startReplaceGroup(-312655880);
                            ComposerKt.sourceInformation(composer3, "CC(remember):WellnessScreen.kt#9igjgp");
                            boolean zChangedInstance = composer3.changedInstance(wellnessViewModel) | composer3.changed(i10);
                            Object objRememberedValue = composer3.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                obj = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x03da: CONSTRUCTOR (r3v20 'obj' java.lang.Object) = 
                                      (r7v3 'wellnessViewModel' com.foodrankchallenge.ui.screens.wellness.WellnessViewModel A[DONT_INLINE])
                                      (r84v1 'i10' int A[DONT_INLINE])
                                     A[MD:(com.foodrankchallenge.ui.screens.wellness.WellnessViewModel, int):void (m)] call: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessTab$1$1$1$1$$ExternalSyntheticLambda0.<init>(com.foodrankchallenge.ui.screens.wellness.WellnessViewModel, int):void type: CONSTRUCTOR in method: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessTab$1$1$1.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: classes6.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:207)
                                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessTab$1$1$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 31 more
                                    */
                                /*
                                    Method dump skipped, instruction units count: 1612
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessTab$1$1$1.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                            invoke(lazyItemScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(LazyItemScope item, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(item, "$this$item");
                            ComposerKt.sourceInformation(composer, "C137@5699L2128,137@5659L2168:WellnessScreen.kt#7fnvlw");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1413418436, i, -1, "com.foodrankchallenge.ui.screens.wellness.WellnessTab.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:137)");
                            }
                            CardKt.Card(null, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(16)), null, null, null, ComposableLambdaKt.rememberComposableLambda(-127204946, true, new AnonymousClass1(wellnessUiState, wellnessViewModel), composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 29);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), 3, null);
                    LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1465438669, true, new WellnessScreenKt$WellnessTab$1$1$2(wellnessUiState, wellnessViewModel)), 3, null);
                    LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-886672524, true, new WellnessScreenKt$WellnessTab$1$1$3(wellnessUiState, wellnessViewModel)), 3, null);
                    LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-307906379, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessTab$1$1$4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                            invoke(lazyItemScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(LazyItemScope item, Composer composer, int i) {
                            Object wellnessScreenKt$WellnessTab$1$1$4$1$1;
                            Object wellnessScreenKt$WellnessTab$1$1$4$2$1;
                            WellnessScreenKt$WellnessTab$1$1$4$3$1 wellnessScreenKt$WellnessTab$1$1$4$3$1;
                            Intrinsics.checkNotNullParameter(item, "$this$item");
                            ComposerKt.sourceInformation(composer, "C189@8468L21,190@8527L23,191@8584L19,185@8271L346:WellnessScreen.kt#7fnvlw");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-307906379, i, -1, "com.foodrankchallenge.ui.screens.wellness.WellnessTab.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:185)");
                            }
                            int anxietyMorning = wellnessUiState.getAnxietyMorning();
                            int anxietyAfternoon = wellnessUiState.getAnxietyAfternoon();
                            int anxietyNight = wellnessUiState.getAnxietyNight();
                            WellnessViewModel wellnessViewModel2 = wellnessViewModel;
                            composer.startReplaceGroup(729186680);
                            ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
                            boolean zChangedInstance = composer.changedInstance(wellnessViewModel2);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                wellnessScreenKt$WellnessTab$1$1$4$1$1 = new WellnessScreenKt$WellnessTab$1$1$4$1$1(wellnessViewModel2);
                                composer.updateRememberedValue(wellnessScreenKt$WellnessTab$1$1$4$1$1);
                            } else {
                                wellnessScreenKt$WellnessTab$1$1$4$1$1 = objRememberedValue;
                            }
                            composer.endReplaceGroup();
                            Function1 function1 = (Function1) ((KFunction) wellnessScreenKt$WellnessTab$1$1$4$1$1);
                            WellnessViewModel wellnessViewModel3 = wellnessViewModel;
                            composer.startReplaceGroup(729188570);
                            ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
                            boolean zChangedInstance2 = composer.changedInstance(wellnessViewModel3);
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                wellnessScreenKt$WellnessTab$1$1$4$2$1 = new WellnessScreenKt$WellnessTab$1$1$4$2$1(wellnessViewModel3);
                                composer.updateRememberedValue(wellnessScreenKt$WellnessTab$1$1$4$2$1);
                            } else {
                                wellnessScreenKt$WellnessTab$1$1$4$2$1 = objRememberedValue2;
                            }
                            composer.endReplaceGroup();
                            Function1 function2 = (Function1) ((KFunction) wellnessScreenKt$WellnessTab$1$1$4$2$1);
                            WellnessViewModel wellnessViewModel4 = wellnessViewModel;
                            composer.startReplaceGroup(729190390);
                            ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
                            boolean zChangedInstance3 = composer.changedInstance(wellnessViewModel4);
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                wellnessScreenKt$WellnessTab$1$1$4$3$1 = new WellnessScreenKt$WellnessTab$1$1$4$3$1(wellnessViewModel4);
                                composer.updateRememberedValue(wellnessScreenKt$WellnessTab$1$1$4$3$1);
                            } else {
                                wellnessScreenKt$WellnessTab$1$1$4$3$1 = objRememberedValue3;
                            }
                            composer.endReplaceGroup();
                            WellnessScreenKt.AnxietyCard(anxietyMorning, anxietyAfternoon, anxietyNight, function1, function2, (Function1) ((KFunction) wellnessScreenKt$WellnessTab$1$1$4$3$1), composer, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), 3, null);
                    LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(270859766, true, new WellnessScreenKt$WellnessTab$1$1$5(wellnessUiState, wellnessViewModel)), 3, null);
                    final String error = wellnessUiState.getError();
                    if (error != null) {
                        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1907405540, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessTab$1$1$6$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                invoke(lazyItemScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyItemScope item, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(item, "$this$item");
                                ComposerKt.sourceInformation(composer, "C207@9153L11,207@9122L49:WellnessScreen.kt#7fnvlw");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1907405540, i, -1, "com.foodrankchallenge.ui.screens.wellness.WellnessTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WellnessScreen.kt:207)");
                                }
                                TextKt.m2717Text4IGK_g(error, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), 3, null);
                    }
                    LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(849625911, true, new WellnessScreenKt$WellnessTab$1$1$7(wellnessViewModel, wellnessUiState)), 3, null);
                    if (!wellnessUiState.getWellnessHistory().isEmpty()) {
                        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$WellnessScreenKt.INSTANCE.m7493getLambda7$app_debug(), 3, null);
                        final List<WellnessEntry> wellnessHistory = wellnessUiState.getWellnessHistory();
                        final WellnessScreenKt$WellnessTab$lambda$9$lambda$8$$inlined$items$default$1 wellnessScreenKt$WellnessTab$lambda$9$lambda$8$$inlined$items$default$1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessTab$lambda$9$lambda$8$$inlined$items$default$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return invoke((WellnessEntry) obj);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Void invoke(WellnessEntry wellnessEntry) {
                                return null;
                            }
                        };
                        LazyColumn.items(wellnessHistory.size(), null, new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessTab$lambda$9$lambda$8$$inlined$items$default$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final Object invoke(int i) {
                                return wellnessScreenKt$WellnessTab$lambda$9$lambda$8$$inlined$items$default$1.invoke(wellnessHistory.get(i));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                return invoke(num.intValue());
                            }
                        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessTab$lambda$9$lambda$8$$inlined$items$default$4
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
                                final WellnessEntry wellnessEntry = (WellnessEntry) wellnessHistory.get(i);
                                composer.startReplaceGroup(1131400504);
                                ComposerKt.sourceInformation(composer, "C*228@9973L26,228@9928L72:WellnessScreen.kt#7fnvlw");
                                composer.startReplaceGroup(729234845);
                                ComposerKt.sourceInformation(composer, "CC(remember):WellnessScreen.kt#9igjgp");
                                boolean zChangedInstance = composer.changedInstance(wellnessViewModel) | composer.changedInstance(wellnessEntry);
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    final WellnessViewModel wellnessViewModel2 = wellnessViewModel;
                                    obj = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessScreenKt$WellnessTab$1$1$8$1$1
                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                            invoke2();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            wellnessViewModel2.loadDay(wellnessEntry.getDate());
                                        }
                                    };
                                    composer.updateRememberedValue(obj);
                                } else {
                                    obj = objRememberedValue;
                                }
                                composer.endReplaceGroup();
                                WellnessScreenKt.WellnessHistoryCard(wellnessEntry, (Function0) obj, composer, (i4 >> 3) & 14);
                                composer.endReplaceGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }));
                    }
                    LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$WellnessScreenKt.INSTANCE.m7494getLambda8$app_debug(), 3, null);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final String formatDateDisplay(String str) {
                    try {
                        Date date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(str);
                        if (date == null) {
                            return str;
                        }
                        String str2 = new SimpleDateFormat("EEEE, d MMM", new Locale("es")).format(date);
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        if (!(str2.length() > 0)) {
                            return str2;
                        }
                        StringBuilder sb = new StringBuilder();
                        String strValueOf = String.valueOf(str2.charAt(0));
                        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        StringBuilder sbAppend = sb.append((Object) upperCase);
                        String strSubstring = str2.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        return sbAppend.append(strSubstring).toString();
                    } catch (Exception e) {
                        return str;
                    }
                }
            }
