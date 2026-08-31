package com.foodrankchallenge.ui.screens.skin;

import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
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
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.BadgeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TabRowKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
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
import com.foodrankchallenge.domain.model.Cream;
import com.foodrankchallenge.domain.model.PimpleMarker;
import com.foodrankchallenge.domain.model.PimpleType;
import com.foodrankchallenge.domain.model.SkinEntry;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SkinScreen.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a-\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010\n\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\f\u001a\u0015\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u0010\u001aK\u0010\u0011\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010\u0019\u001a\u001d\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u001b\u001a#\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010 \u001a\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0002\u001a\u001d\u0010$\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u001b¨\u0006%²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020'X\u008a\u008e\u0002"}, d2 = {"SkinScreen", "", "viewModel", "Lcom/foodrankchallenge/ui/screens/skin/SkinViewModel;", "(Lcom/foodrankchallenge/ui/screens/skin/SkinViewModel;Landroidx/compose/runtime/Composer;II)V", "PimplesTab", "state", "Lcom/foodrankchallenge/ui/screens/skin/SkinUiState;", "onPickPhoto", "Lkotlin/Function0;", "(Lcom/foodrankchallenge/ui/screens/skin/SkinUiState;Lcom/foodrankchallenge/ui/screens/skin/SkinViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PimpleLegend", "(Landroidx/compose/runtime/Composer;I)V", "SkinHistoryItem", "entry", "Lcom/foodrankchallenge/domain/model/SkinEntry;", "(Lcom/foodrankchallenge/domain/model/SkinEntry;Landroidx/compose/runtime/Composer;I)V", "TypeSelectorSheet", "pendingTypes", "", "Lcom/foodrankchallenge/domain/model/PimpleType;", "onTypeToggle", "Lkotlin/Function1;", "onConfirm", "onDismiss", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CreamsTab", "(Lcom/foodrankchallenge/ui/screens/skin/SkinUiState;Lcom/foodrankchallenge/ui/screens/skin/SkinViewModel;Landroidx/compose/runtime/Composer;I)V", "CreamItem", "cream", "Lcom/foodrankchallenge/domain/model/Cream;", "onDelete", "(Lcom/foodrankchallenge/domain/model/Cream;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "formatSkinDate", "", "dateStr", "AddCreamDialog", "app_debug", "selectedTab", ""}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SkinScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$TypeSelectorSheet$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkinScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C07951 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onConfirm;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ Function1<PimpleType, Unit> $onTypeToggle;
        final /* synthetic */ List<PimpleType> $pendingTypes;

        /* JADX WARN: Multi-variable type inference failed */
        C07951(List<? extends PimpleType> list, Function1<? super PimpleType, Unit> function1, Function0<Unit> function0, Function0<Unit> function2) {
            this.$pendingTypes = list;
            this.$onTypeToggle = function1;
            this.$onDismiss = function0;
            this.$onConfirm = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$2$lambda$1$lambda$0(Function1 function1, PimpleType pimpleType) {
            function1.invoke(pimpleType);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invoke$lambda$6$lambda$4$lambda$3(PimpleType it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getLabel();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope ModalBottomSheet, Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Object obj;
            Object obj2;
            long j;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation(composer, "C367@17661L2702:SkinScreen.kt#spg31g");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-469187703, i, -1, "com.foodrankchallenge.ui.screens.skin.TypeSelectorSheet.<anonymous> (SkinScreen.kt:367)");
            }
            Modifier modifierM688paddingqDBjuR0$default = PaddingKt.m688paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6666constructorimpl(16), 0.0f, Dp.m6666constructorimpl(16), Dp.m6666constructorimpl(24), 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
            List<PimpleType> list = this.$pendingTypes;
            final Function1<PimpleType, Unit> function2 = this.$onTypeToggle;
            Function0<Unit> function3 = this.$onDismiss;
            Function0<Unit> function4 = this.$onConfirm;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM688paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1212328951, "C369@17861L10,369@17817L96,370@17982L10,371@18042L11,370@17926L145,406@19928L383,412@20324L29:SkinScreen.kt#spg31g");
            TextKt.m2717Text4IGK_g("Tipo de grano", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), composer, 196614, 0, 65502);
            TextKt.m2717Text4IGK_g("Puedes seleccionar varios", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 6, 0, 65530);
            composer.startReplaceGroup(-454741288);
            ComposerKt.sourceInformation(composer, "*376@18261L22,377@18327L194,382@18676L860,375@18190L1346");
            EnumEntries<PimpleType> entries = PimpleType.getEntries();
            boolean z = false;
            Iterator<PimpleType> it = entries.iterator();
            while (true) {
                EnumEntries<PimpleType> enumEntries = entries;
                boolean z2 = z;
                Modifier modifier = modifierMaterializeModifier;
                if (!it.hasNext()) {
                    break;
                }
                final PimpleType next = it.next();
                final boolean zContains = list.contains(next);
                Modifier modifier2 = modifierM688paddingqDBjuR0$default;
                Arrangement.HorizontalOrVertical horizontalOrVertical = horizontalOrVerticalM564spacedBy0680j_4;
                Function0<ComposeUiNode> function5 = function0;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                composer.startReplaceGroup(2056570855);
                ComposerKt.sourceInformation(composer, "CC(remember):SkinScreen.kt#9igjgp");
                boolean zChanged = composer.changed(function2) | composer.changed(next);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$TypeSelectorSheet$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkinScreenKt.C07951.invoke$lambda$6$lambda$2$lambda$1$lambda$0(function2, next);
                        }
                    };
                    composer.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue;
                }
                composer.endReplaceGroup();
                Modifier modifierM272clickableXHw0xAI$default = ClickableKt.m272clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) obj2, 7, null);
                CardDefaults cardDefaults = CardDefaults.INSTANCE;
                if (zContains) {
                    composer.startReplaceGroup(2056575937);
                    ComposerKt.sourceInformation(composer, "378@18408L11");
                    long primaryContainer = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer();
                    composer.endReplaceGroup();
                    j = primaryContainer;
                } else {
                    composer.startReplaceGroup(2056578232);
                    ComposerKt.sourceInformation(composer, "379@18480L11");
                    long surface = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurface();
                    composer.endReplaceGroup();
                    j = surface;
                }
                CardColors cardColorsM1853cardColorsro_MJ88 = cardDefaults.m1853cardColorsro_MJ88(j, 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14);
                composer.startReplaceGroup(-454728293);
                ComposerKt.sourceInformation(composer, "381@18627L11");
                BorderStroke borderStrokeM266BorderStrokecXLIe8U = zContains ? BorderStrokeKt.m266BorderStrokecXLIe8U(Dp.m6666constructorimpl(2), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary()) : null;
                composer.endReplaceGroup();
                CardKt.Card(modifierM272clickableXHw0xAI$default, null, cardColorsM1853cardColorsro_MJ88, null, borderStrokeM266BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(578521659, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$TypeSelectorSheet$1$1$1$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope Card, Composer composer2, int i5) {
                        Intrinsics.checkNotNullParameter(Card, "$this$Card");
                        ComposerKt.sourceInformation(composer2, "C383@18698L820:SkinScreen.kt#spg31g");
                        if ((i5 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(578521659, i5, -1, "com.foodrankchallenge.ui.screens.skin.TypeSelectorSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkinScreen.kt:383)");
                        }
                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(10)), 0.0f, 1, null);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
                        PimpleType pimpleType = next;
                        boolean z3 = zContains;
                        ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, centerVertically, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int i6 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
                        int i8 = ((438 >> 6) & 112) | 6;
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1067342596, "C386@18928L155,388@19147L10,388@19108L216:SkinScreen.kt#spg31g");
                        Modifier modifierM239backgroundbw27NRU$default = BackgroundKt.m239backgroundbw27NRU$default(ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20)), RoundedCornerShapeKt.getCircleShape()), FaceMapCanvasKt.markerColor(pimpleType), null, 2, null);
                        float fM6666constructorimpl = Dp.m6666constructorimpl((float) 1.5d);
                        long jM4210getBlack0d7_KjU = Color.INSTANCE.m4210getBlack0d7_KjU();
                        BoxKt.Box(BorderKt.m250borderxT4_qwU(modifierM239backgroundbw27NRU$default, fM6666constructorimpl, Color.m4182copywmQWz5c(jM4210getBlack0d7_KjU, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4210getBlack0d7_KjU) : 0.2f, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4210getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4210getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4210getBlack0d7_KjU) : 0.0f), RoundedCornerShapeKt.getCircleShape()), composer2, 0);
                        String label = pimpleType.getLabel();
                        TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium();
                        FontWeight.Companion companion = FontWeight.INSTANCE;
                        TextKt.m2717Text4IGK_g(label, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, z3 ? companion.getBold() : companion.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium, composer2, 0, 0, 65500);
                        composer2.startReplaceGroup(1489603298);
                        ComposerKt.sourceInformation(composer2, "392@19443L11,391@19363L133");
                        if (z3) {
                            IconKt.m2174Iconww6aTOc(CheckKt.getCheck(Icons.Filled.INSTANCE), (String) null, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary(), composer2, 432, 0);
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
                }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 10);
                entries = enumEntries;
                z = z2;
                modifierMaterializeModifier = modifier;
                modifierM688paddingqDBjuR0$default = modifier2;
                horizontalOrVerticalM564spacedBy0680j_4 = horizontalOrVertical;
                function0 = function5;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-454695664);
            ComposerKt.sourceInformation(composer, "399@19689L12,400@19747L10,401@19811L11,398@19613L287");
            List<PimpleType> list2 = list;
            if (!list2.isEmpty()) {
                List<PimpleType> list3 = list;
                composer.startReplaceGroup(-454692002);
                ComposerKt.sourceInformation(composer, "CC(remember):SkinScreen.kt#9igjgp");
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$TypeSelectorSheet$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return SkinScreenKt.C07951.invoke$lambda$6$lambda$4$lambda$3((PimpleType) obj3);
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue2;
                }
                composer.endReplaceGroup();
                TextKt.m2717Text4IGK_g("Seleccionados: " + CollectionsKt.joinToString$default(list3, str, null, null, 0, null, (Function1) obj, 30, null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
            }
            composer.endReplaceGroup();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
            int i7 = ((54 >> 6) & 112) | 6;
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -669041840, "C407@20039L84,408@20140L157:SkinScreen.kt#spg31g");
            ButtonKt.TextButton(function3, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, null, null, ComposableSingletons$SkinScreenKt.INSTANCE.m7396getLambda11$app_debug(), composer, 805306368, 508);
            ButtonKt.Button(function4, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), !list2.isEmpty(), null, null, null, null, null, null, ComposableSingletons$SkinScreenKt.INSTANCE.m7397getLambda12$app_debug(), composer, 805306368, 504);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer, 6);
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

    private static final void AddCreamDialog(final SkinUiState skinUiState, final SkinViewModel skinViewModel, Composer composer, final int i) {
        Object skinScreenKt$AddCreamDialog$1$1;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1205813437);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AddCreamDialog)473@23331L28,489@24425L107,490@24558L75,475@23418L981,472@23291L1348:SkinScreen.kt#spg31g");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(skinUiState) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(skinViewModel) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1205813437, i3, -1, "com.foodrankchallenge.ui.screens.skin.AddCreamDialog (SkinScreen.kt:471)");
            }
            composerStartRestartGroup.startReplaceGroup(-428648585);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SkinScreen.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(skinViewModel);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                skinScreenKt$AddCreamDialog$1$1 = new SkinScreenKt$AddCreamDialog$1$1(skinViewModel);
                composerStartRestartGroup.updateRememberedValue(skinScreenKt$AddCreamDialog$1$1);
            } else {
                skinScreenKt$AddCreamDialog$1$1 = objRememberedValue;
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            AndroidAlertDialog_androidKt.m1785AlertDialogOix01E0((Function0) ((KFunction) skinScreenKt$AddCreamDialog$1$1), ComposableLambdaKt.rememberComposableLambda(1589636869, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt.AddCreamDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    Object skinScreenKt$AddCreamDialog$2$1$1;
                    ComposerKt.sourceInformation(composer3, "C489@24448L19,489@24427L103:SkinScreen.kt#spg31g");
                    if ((i4 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1589636869, i4, -1, "com.foodrankchallenge.ui.screens.skin.AddCreamDialog.<anonymous> (SkinScreen.kt:489)");
                    }
                    SkinViewModel skinViewModel2 = skinViewModel;
                    composer3.startReplaceGroup(-1602648947);
                    ComposerKt.sourceInformation(composer3, "CC(remember):SkinScreen.kt#9igjgp");
                    boolean zChangedInstance2 = composer3.changedInstance(skinViewModel2);
                    Object objRememberedValue2 = composer3.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        skinScreenKt$AddCreamDialog$2$1$1 = new SkinScreenKt$AddCreamDialog$2$1$1(skinViewModel2);
                        composer3.updateRememberedValue(skinScreenKt$AddCreamDialog$2$1$1);
                    } else {
                        skinScreenKt$AddCreamDialog$2$1$1 = objRememberedValue2;
                    }
                    composer3.endReplaceGroup();
                    ButtonKt.TextButton((Function0) ((KFunction) skinScreenKt$AddCreamDialog$2$1$1), null, !StringsKt.isBlank(skinUiState.getNewCreamName()), null, null, null, null, null, null, ComposableSingletons$SkinScreenKt.INSTANCE.m7400getLambda15$app_debug(), composer3, 805306368, 506);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(641584903, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt.AddCreamDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    Object skinScreenKt$AddCreamDialog$3$1$1;
                    ComposerKt.sourceInformation(composer3, "C490@24581L28,490@24560L71:SkinScreen.kt#spg31g");
                    if ((i4 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(641584903, i4, -1, "com.foodrankchallenge.ui.screens.skin.AddCreamDialog.<anonymous> (SkinScreen.kt:490)");
                    }
                    SkinViewModel skinViewModel2 = skinViewModel;
                    composer3.startReplaceGroup(-1602644682);
                    ComposerKt.sourceInformation(composer3, "CC(remember):SkinScreen.kt#9igjgp");
                    boolean zChangedInstance2 = composer3.changedInstance(skinViewModel2);
                    Object objRememberedValue2 = composer3.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        skinScreenKt$AddCreamDialog$3$1$1 = new SkinScreenKt$AddCreamDialog$3$1$1(skinViewModel2);
                        composer3.updateRememberedValue(skinScreenKt$AddCreamDialog$3$1$1);
                    } else {
                        skinScreenKt$AddCreamDialog$3$1$1 = objRememberedValue2;
                    }
                    composer3.endReplaceGroup();
                    ButtonKt.TextButton((Function0) ((KFunction) skinScreenKt$AddCreamDialog$3$1$1), null, false, null, null, null, null, null, null, ComposableSingletons$SkinScreenKt.INSTANCE.m7401getLambda16$app_debug(), composer3, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, ComposableSingletons$SkinScreenKt.INSTANCE.m7402getLambda17$app_debug(), ComposableLambdaKt.rememberComposableLambda(-780493046, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt.AddCreamDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    Function0<ComposeUiNode> function0;
                    Object obj;
                    Object obj2;
                    ComposerKt.sourceInformation(composer3, "C476@23432L957:SkinScreen.kt#spg31g");
                    if ((i4 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-780493046, i4, -1, "com.foodrankchallenge.ui.screens.skin.AddCreamDialog.<anonymous> (SkinScreen.kt:476)");
                    }
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
                    SkinUiState skinUiState2 = skinUiState;
                    SkinViewModel skinViewModel2 = skinViewModel;
                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i5 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i7 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1838693927, "C477@23570L25,477@23508L203,479@23776L10,479@23728L70,480@23875L285,480@23815L345,485@24240L26,485@24177L198:SkinScreen.kt#spg31g");
                    String newCreamName = skinUiState2.getNewCreamName();
                    composer3.startReplaceGroup(890597842);
                    ComposerKt.sourceInformation(composer3, "CC(remember):SkinScreen.kt#9igjgp");
                    boolean zChangedInstance2 = composer3.changedInstance(skinViewModel2);
                    Object objRememberedValue2 = composer3.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        obj = (KFunction) new SkinScreenKt$AddCreamDialog$4$1$1$1(skinViewModel2);
                        composer3.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue2;
                    }
                    composer3.endReplaceGroup();
                    OutlinedTextFieldKt.OutlinedTextField(newCreamName, (Function1<? super String, Unit>) ((KFunction) obj), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$SkinScreenKt.INSTANCE.m7403getLambda18$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer3, 1573248, 12582912, 0, 8257464);
                    TextKt.m2717Text4IGK_g("Cuándo aplicarla:", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelLarge(), composer3, 6, 0, 65534);
                    FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8)), null, 0, 0, null, ComposableLambdaKt.rememberComposableLambda(71962405, true, new SkinScreenKt$AddCreamDialog$4$1$2(skinUiState2, skinViewModel2), composer3, 54), composer3, 1572912, 61);
                    String newCreamNotes = skinUiState2.getNewCreamNotes();
                    composer3.startReplaceGroup(890619283);
                    ComposerKt.sourceInformation(composer3, "CC(remember):SkinScreen.kt#9igjgp");
                    boolean zChangedInstance3 = composer3.changedInstance(skinViewModel2);
                    Object objRememberedValue3 = composer3.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        obj2 = (KFunction) new SkinScreenKt$AddCreamDialog$4$1$3$1(skinViewModel2);
                        composer3.updateRememberedValue(obj2);
                    } else {
                        obj2 = objRememberedValue3;
                    }
                    composer3.endReplaceGroup();
                    OutlinedTextFieldKt.OutlinedTextField(newCreamNotes, (Function1<? super String, Unit>) ((KFunction) obj2), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$SkinScreenKt.INSTANCE.m7404getLambda19$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 2, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer3, 1573248, 100663296, 0, 8126392);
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
            }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SkinScreenKt.AddCreamDialog$lambda$41(skinUiState, skinViewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddCreamDialog$lambda$41(SkinUiState skinUiState, SkinViewModel skinViewModel, int i, Composer composer, int i2) {
        AddCreamDialog(skinUiState, skinViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CreamItem(final Cream cream, final Function0<Unit> function0, Composer composer, final int i) {
        final String str;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2095453696);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CreamItem)448@22010L819,448@21969L860:SkinScreen.kt#spg31g");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changed(cream) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2095453696, i3, -1, "com.foodrankchallenge.ui.screens.skin.CreamItem (SkinScreen.kt:446)");
            }
            String timeOfDay = cream.getTimeOfDay();
            if (Intrinsics.areEqual(timeOfDay, "morning")) {
                str = "Mañana";
            } else {
                str = Intrinsics.areEqual(timeOfDay, "night") ? "Noche" : "Mañana y noche";
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1664458766, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt.CreamItem.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope Card, Composer composer2, int i4) {
                    Function0<ComposeUiNode> function1;
                    Intrinsics.checkNotNullParameter(Card, "$this$Card");
                    ComposerKt.sourceInformation(composer2, "C449@22020L803:SkinScreen.kt#spg31g");
                    if ((i4 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1664458766, i4, -1, "com.foodrankchallenge.ui.screens.skin.CreamItem.<anonymous> (SkinScreen.kt:449)");
                    }
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Function0<Unit> function2 = function0;
                    Cream cream2 = cream;
                    String str2 = str;
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i5 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
                    int i6 = (i5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i7 = ((438 >> 6) & 112) | 6;
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1306660124, "C451@22199L461,457@22673L140:SkinScreen.kt#spg31g");
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i8 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
                    int i9 = (i8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i10 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 852448829, "C452@22295L10,452@22256L91,453@22402L10,453@22446L11,453@22364L102:SkinScreen.kt#spg31g");
                    TextKt.m2717Text4IGK_g(cream2.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                    TextKt.m2717Text4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 0, 65530);
                    composer2.startReplaceGroup(858789379);
                    ComposerKt.sourceInformation(composer2, "454@22553L10,455@22617L11,454@22513L133");
                    if (cream2.getNotes().length() > 0) {
                        TextKt.m2717Text4IGK_g(cream2.getNotes(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 0, 65530);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    IconButtonKt.IconButton(function2, null, false, null, null, ComposableSingletons$SkinScreenKt.INSTANCE.m7399getLambda14$app_debug(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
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
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SkinScreenKt.CreamItem$lambda$37(cream, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreamItem$lambda$37(Cream cream, Function0 function0, int i, Composer composer, int i2) {
        CreamItem(cream, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void CreamsTab(final SkinUiState skinUiState, final SkinViewModel skinViewModel, Composer composer, final int i) {
        Function0<ComposeUiNode> function0;
        Object obj;
        Object skinScreenKt$CreamsTab$1$3$1;
        Function0<ComposeUiNode> function1;
        Composer composerStartRestartGroup = composer.startRestartGroup(-112029764);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CreamsTab)419@20459L1315:SkinScreen.kt#spg31g");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(skinUiState) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(skinViewModel) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-112029764, i2, -1, "com.foodrankchallenge.ui.screens.skin.CreamsTab (SkinScreen.kt:418)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((6 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int i5 = ((6 >> 6) & 112) | 6;
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 379107078, "C438@21604L25,438@21573L195:SkinScreen.kt#spg31g");
            if (skinUiState.getCreams().isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(379114362);
                ComposerKt.sourceInformation(composerStartRestartGroup, "421@20550L575");
                Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(32));
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composerStartRestartGroup, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684padding3ABfNKs);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i6 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
                Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = (i6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i8 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1473492229, "C423@20794L10,424@20858L11,423@20735L152,425@20904L29,426@21017L10,427@21082L11,426@20950L161:SkinScreen.kt#spg31g");
                TextKt.m2717Text4IGK_g("No tienes cremas registradas", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyLarge(), composerStartRestartGroup, 6, 0, 65530);
                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composerStartRestartGroup, 6);
                TextKt.m2717Text4IGK_g("Pulsa + para añadir tu primera crema", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyMedium(), composerStartRestartGroup, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(379709066);
                ComposerKt.sourceInformation(composerStartRestartGroup, "432@21372L182,430@21155L399");
                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                PaddingValues paddingValuesM680PaddingValuesa9UjIt4 = PaddingKt.m680PaddingValuesa9UjIt4(Dp.m6666constructorimpl(16), Dp.m6666constructorimpl(16), Dp.m6666constructorimpl(16), Dp.m6666constructorimpl(88));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                composerStartRestartGroup.startReplaceGroup(566445159);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SkinScreen.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(skinUiState) | composerStartRestartGroup.changedInstance(skinViewModel);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return SkinScreenKt.CreamsTab$lambda$35$lambda$33$lambda$32(skinUiState, skinViewModel, (LazyListScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composerStartRestartGroup.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierFillMaxSize$default2, null, paddingValuesM680PaddingValuesa9UjIt4, false, horizontalOrVerticalM564spacedBy0680j_4, null, null, false, (Function1) obj, composerStartRestartGroup, 24582, 234);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.startReplaceGroup(566452426);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SkinScreen.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(skinViewModel);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                skinScreenKt$CreamsTab$1$3$1 = new SkinScreenKt$CreamsTab$1$3$1(skinViewModel);
                composerStartRestartGroup.updateRememberedValue(skinScreenKt$CreamsTab$1$3$1);
            } else {
                skinScreenKt$CreamsTab$1$3$1 = objRememberedValue2;
            }
            composerStartRestartGroup.endReplaceGroup();
            FloatingActionButtonKt.m2149FloatingActionButtonXz6DiA((Function0) ((KFunction) skinScreenKt$CreamsTab$1$3$1), PaddingKt.m684padding3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m6666constructorimpl(16)), null, 0L, 0L, null, null, ComposableSingletons$SkinScreenKt.INSTANCE.m7398getLambda13$app_debug(), composerStartRestartGroup, 12582912, 124);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SkinScreenKt.CreamsTab$lambda$36(skinUiState, skinViewModel, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreamsTab$lambda$35$lambda$33$lambda$32(SkinUiState skinUiState, final SkinViewModel skinViewModel, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<Cream> creams = skinUiState.getCreams();
        final Function1 function1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkinScreenKt.CreamsTab$lambda$35$lambda$33$lambda$32$lambda$29((Cream) obj);
            }
        };
        final SkinScreenKt$CreamsTab$lambda$35$lambda$33$lambda$32$$inlined$items$default$1 skinScreenKt$CreamsTab$lambda$35$lambda$33$lambda$32$$inlined$items$default$1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$CreamsTab$lambda$35$lambda$33$lambda$32$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((Cream) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(Cream cream) {
                return null;
            }
        };
        LazyColumn.items(creams.size(), new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$CreamsTab$lambda$35$lambda$33$lambda$32$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final Object invoke(int i) {
                return function1.invoke(creams.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }
        }, new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$CreamsTab$lambda$35$lambda$33$lambda$32$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final Object invoke(int i) {
                return skinScreenKt$CreamsTab$lambda$35$lambda$33$lambda$32$$inlined$items$default$1.invoke(creams.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$CreamsTab$lambda$35$lambda$33$lambda$32$$inlined$items$default$4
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
                final Cream cream = (Cream) creams.get(i);
                composer.startReplaceGroup(-454076139);
                ComposerKt.sourceInformation(composer, "C*434@21486L35,434@21458L64:SkinScreen.kt#spg31g");
                composer.startReplaceGroup(-568836079);
                ComposerKt.sourceInformation(composer, "CC(remember):SkinScreen.kt#9igjgp");
                boolean zChangedInstance = ((((i4 & 112) ^ 48) > 32 && composer.changed(cream)) || (i4 & 48) == 32) | composer.changedInstance(skinViewModel);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final SkinViewModel skinViewModel2 = skinViewModel;
                    obj = (Function0) new Function0<Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$CreamsTab$1$2$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            skinViewModel2.deleteCream(cream.getId());
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composer.endReplaceGroup();
                SkinScreenKt.CreamItem(cream, (Function0) obj, composer, (i4 >> 3) & 14);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object CreamsTab$lambda$35$lambda$33$lambda$32$lambda$29(Cream it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreamsTab$lambda$36(SkinUiState skinUiState, SkinViewModel skinViewModel, int i, Composer composer, int i2) {
        CreamsTab(skinUiState, skinViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PimpleLegend(Composer composer, final int i) {
        Object obj;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1333433237);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PimpleLegend)288@13861L622,288@13801L682:SkinScreen.kt#spg31g");
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1333433237, i, -1, "com.foodrankchallenge.ui.screens.skin.PimpleLegend (SkinScreen.kt:287)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
            composerStartRestartGroup.startReplaceGroup(-480692350);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SkinScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SkinScreenKt.PimpleLegend$lambda$24$lambda$23((LazyListScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composerStartRestartGroup.endReplaceGroup();
            LazyDslKt.LazyRow(null, null, null, false, horizontalOrVerticalM564spacedBy0680j_4, null, null, false, (Function1) obj, composerStartRestartGroup, 100687872, 239);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SkinScreenKt.PimpleLegend$lambda$25(i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PimpleLegend$lambda$24$lambda$23(LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final List list = CollectionsKt.toList(PimpleType.getEntries());
        final SkinScreenKt$PimpleLegend$lambda$24$lambda$23$$inlined$items$default$1 skinScreenKt$PimpleLegend$lambda$24$lambda$23$$inlined$items$default$1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimpleLegend$lambda$24$lambda$23$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((PimpleType) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(PimpleType pimpleType) {
                return null;
            }
        };
        LazyRow.items(list.size(), null, new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimpleLegend$lambda$24$lambda$23$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final Object invoke(int i) {
                return skinScreenKt$PimpleLegend$lambda$24$lambda$23$$inlined$items$default$1.invoke(list.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimpleLegend$lambda$24$lambda$23$$inlined$items$default$4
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
                Function0<ComposeUiNode> function0;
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
                PimpleType pimpleType = (PimpleType) list.get(i);
                composer.startReplaceGroup(781482359);
                ComposerKt.sourceInformation(composer, "C*290@13928L539:SkinScreen.kt#spg31g");
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, centerVertically, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i5 = ((((432 << 3) & 112) << 6) & 896) | 6;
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
                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = (i5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i7 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 1744040224, "C291@14050L273,298@14379L10,298@14424L11,298@14340L113:SkinScreen.kt#spg31g");
                Modifier modifierM239backgroundbw27NRU$default = BackgroundKt.m239backgroundbw27NRU$default(ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(12)), RoundedCornerShapeKt.getCircleShape()), FaceMapCanvasKt.markerColor(pimpleType), null, 2, null);
                float fM6666constructorimpl = Dp.m6666constructorimpl(1);
                long jM4210getBlack0d7_KjU = Color.INSTANCE.m4210getBlack0d7_KjU();
                BoxKt.Box(BorderKt.m250borderxT4_qwU(modifierM239backgroundbw27NRU$default, fM6666constructorimpl, Color.m4182copywmQWz5c(jM4210getBlack0d7_KjU, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4210getBlack0d7_KjU) : 0.2f, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4210getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4210getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4210getBlack0d7_KjU) : 0.0f), RoundedCornerShapeKt.getCircleShape()), composer, 0);
                TextKt.m2717Text4IGK_g(pimpleType.getLabel(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PimpleLegend$lambda$25(int i, Composer composer, int i2) {
        PimpleLegend(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PimplesTab(final SkinUiState skinUiState, final SkinViewModel skinViewModel, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Function0<Unit> function1;
        final Function0<Unit> function2;
        Object obj;
        Object obj2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-784246601);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PimplesTab)P(1,2)161@7329L2,168@7616L6136,164@7450L6302:SkinScreen.kt#spg31g");
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 |= 6;
        } else if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(skinUiState) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(skinViewModel) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
            function1 = function0;
        } else if ((i & 384) == 0) {
            function1 = function0;
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            i3 = i3;
        } else {
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(1274687243);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SkinScreen.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue;
                }
                function2 = (Function0) obj2;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-784246601, i3, -1, "com.foodrankchallenge.ui.screens.skin.PimplesTab (SkinScreen.kt:161)");
            }
            final Map mapMapOf = MapsKt.mapOf(TuplesKt.to(1, "Muy leve"), TuplesKt.to(2, "Leve"), TuplesKt.to(3, "Moderado"), TuplesKt.to(4, "Grave"), TuplesKt.to(5, "Muy grave"));
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues paddingValuesM677PaddingValues0680j_4 = PaddingKt.m677PaddingValues0680j_4(Dp.m6666constructorimpl(16));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
            composerStartRestartGroup.startReplaceGroup(1274702561);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SkinScreen.kt#9igjgp");
            boolean zChangedInstance = ((i3 & 896) == 256) | composerStartRestartGroup.changedInstance(skinUiState) | composerStartRestartGroup.changedInstance(skinViewModel);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return SkinScreenKt.PimplesTab$lambda$19$lambda$18(skinUiState, skinViewModel, function2, mapMapOf, (LazyListScope) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue2;
            }
            composerStartRestartGroup.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, paddingValuesM677PaddingValues0680j_4, false, horizontalOrVerticalM564spacedBy0680j_4, null, null, false, (Function1) obj, composerStartRestartGroup, 24966, 234);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function3 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return SkinScreenKt.PimplesTab$lambda$20(skinUiState, skinViewModel, function3, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PimplesTab$lambda$19$lambda$18(final SkinUiState skinUiState, final SkinViewModel skinViewModel, final Function0 function0, final Map map, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1535316899, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimplesTab$2$1$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                invoke(lazyItemScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope item, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                ComposerKt.sourceInformation(composer, "C171@7715L3755,171@7674L3796:SkinScreen.kt#spg31g");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1535316899, i, -1, "com.foodrankchallenge.ui.screens.skin.PimplesTab.<anonymous>.<anonymous>.<anonymous> (SkinScreen.kt:171)");
                }
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                final SkinUiState skinUiState2 = skinUiState;
                final SkinViewModel skinViewModel2 = skinViewModel;
                final Function0<Unit> function1 = function0;
                CardKt.Card(modifierFillMaxWidth$default, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-631922575, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimplesTab$2$1$1.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:86:0x05f7  */
                    /* JADX WARN: Code duplicated, block: B:92:0x0618  */
                    /* JADX WARN: Code duplicated, block: B:96:0x06c7  */
                    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
                    public final void invoke(ColumnScope Card, Composer composer2, int i2) {
                        Function0<ComposeUiNode> function2;
                        String str;
                        Function0<ComposeUiNode> function3;
                        boolean z;
                        BoxScopeInstance boxScopeInstance;
                        boolean zChangedInstance;
                        SkinScreenKt$PimplesTab$2$1$1$1$1$2$1$1 skinScreenKt$PimplesTab$2$1$1$1$1$2$1$1;
                        boolean zChangedInstance2;
                        SkinScreenKt$PimplesTab$2$1$1$1$1$2$2$1 skinScreenKt$PimplesTab$2$1$1$1$1$2$2$1;
                        boolean zChangedInstance3;
                        Object skinScreenKt$PimplesTab$2$1$1$1$1$2$3$1;
                        Intrinsics.checkNotNullParameter(Card, "$this$Card");
                        ComposerKt.sourceInformation(composer2, "C172@7733L3723:SkinScreen.kt#spg31g");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-631922575, i2, -1, "com.foodrankchallenge.ui.screens.skin.PimplesTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkinScreen.kt:172)");
                        }
                        Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(12));
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                        final SkinUiState skinUiState3 = skinUiState2;
                        SkinViewModel skinViewModel3 = skinViewModel2;
                        Function0<Unit> function4 = function1;
                        ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM684padding3ABfNKs);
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
                        Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        int i4 = (i3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i5 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -2025762343, "C173@7848L806,191@8888L10,192@8956L11,188@8675L331,196@9101L2271,237@11424L14:SkinScreen.kt#spg31g");
                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int i6 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
                        int i7 = (i6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i8 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1975944590, "C180@8281L10,178@8106L249:SkinScreen.kt#spg31g");
                        if (skinUiState3.isToday()) {
                            str = "Mapa facial — hoy";
                        } else {
                            str = "Mapa facial — " + SkinScreenKt.formatSkinDate(skinUiState3.getSelectedDate());
                        }
                        TextKt.m2717Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                        composer2.startReplaceGroup(1183194335);
                        ComposerKt.sourceInformation(composer2, "183@8474L11,183@8493L113,183@8437L169");
                        if (skinUiState3.getPimpleCount() > 0) {
                            BadgeKt.m1813BadgeeopBjH0(null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getError(), 0L, ComposableLambdaKt.rememberComposableLambda(1950106639, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimplesTab$2$1$1$1$1$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                    invoke(rowScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope Badge, Composer composer3, int i9) {
                                    Intrinsics.checkNotNullParameter(Badge, "$this$Badge");
                                    ComposerKt.sourceInformation(composer3, "C184@8527L49:SkinScreen.kt#spg31g");
                                    if ((i9 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1950106639, i9, -1, "com.foodrankchallenge.ui.screens.skin.PimplesTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkinScreen.kt:184)");
                                    }
                                    TextKt.m2717Text4IGK_g(String.valueOf(skinUiState3.getPimpleCount()), (Modifier) null, Color.INSTANCE.m4221getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 384, 0, 131066);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 3072, 5);
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        TextKt.m2717Text4IGK_g(skinUiState3.getPendingX() == null ? "Toca la cara donde tengas un grano" : "Selecciona el tipo en el panel inferior", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, companion);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int i9 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
                        Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3677constructorimpl3.getInserting()) {
                            z = false;
                            if (!Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            }
                            Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i10 = (i9 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            int i11 = ((0 >> 6) & 112) | 6;
                            boxScopeInstance = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, -1974875307, "C203@9477L20,204@9541L22,197@9131L674,214@10052L11,211@9893L609:SkinScreen.kt#spg31g");
                            List<PimpleMarker> markers = skinUiState3.getMarkers();
                            Float pendingX = skinUiState3.getPendingX();
                            Float pendingY = skinUiState3.getPendingY();
                            List<PimpleType> pendingTypes = skinUiState3.getPendingTypes();
                            String facePhotoPath = skinUiState3.getFacePhotoPath();
                            composer2.startReplaceGroup(1183229207);
                            ComposerKt.sourceInformation(composer2, "CC(remember):SkinScreen.kt#9igjgp");
                            zChangedInstance = composer2.changedInstance(skinViewModel3);
                            Object objRememberedValue = composer2.rememberedValue();
                            if (!zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                skinScreenKt$PimplesTab$2$1$1$1$1$2$1$1 = new SkinScreenKt$PimplesTab$2$1$1$1$1$2$1$1(skinViewModel3);
                                composer2.updateRememberedValue(skinScreenKt$PimplesTab$2$1$1$1$1$2$1$1);
                            } else {
                                skinScreenKt$PimplesTab$2$1$1$1$1$2$1$1 = objRememberedValue;
                            }
                            composer2.endReplaceGroup();
                            Function2 function5 = (Function2) ((KFunction) skinScreenKt$PimplesTab$2$1$1$1$1$2$1$1);
                            composer2.startReplaceGroup(1183231257);
                            ComposerKt.sourceInformation(composer2, "CC(remember):SkinScreen.kt#9igjgp");
                            zChangedInstance2 = composer2.changedInstance(skinViewModel3);
                            Object objRememberedValue2 = composer2.rememberedValue();
                            if (!zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                skinScreenKt$PimplesTab$2$1$1$1$1$2$2$1 = new SkinScreenKt$PimplesTab$2$1$1$1$1$2$2$1(skinViewModel3);
                                composer2.updateRememberedValue(skinScreenKt$PimplesTab$2$1$1$1$1$2$2$1);
                            } else {
                                skinScreenKt$PimplesTab$2$1$1$1$1$2$2$1 = objRememberedValue2;
                            }
                            composer2.endReplaceGroup();
                            FaceMapCanvasKt.FaceMapCanvas(markers, pendingX, pendingY, pendingTypes, null, facePhotoPath, false, function5, (Function1) ((KFunction) skinScreenKt$PimplesTab$2$1$1$1$1$2$2$1), ClipKt.clip(AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.75f, false, 2, null), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12))), composer2, 0, 80);
                            RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                            long primaryContainer = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimaryContainer();
                            SurfaceKt.m2570Surfaceo_FOJdg(function4, PaddingKt.m684padding3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m6666constructorimpl(8)), false, circleShape, Color.m4182copywmQWz5c(primaryContainer, (14 & 1) != 0 ? Color.m4186getAlphaimpl(primaryContainer) : 0.92f, (14 & 2) != 0 ? Color.m4190getRedimpl(primaryContainer) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(primaryContainer) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(primaryContainer) : 0.0f), 0L, 0.0f, 0.0f, null, null, ComposableSingletons$SkinScreenKt.INSTANCE.m7410getLambda7$app_debug(), composer2, 0, 6, 996);
                            composer2.startReplaceGroup(1183266152);
                            ComposerKt.sourceInformation(composer2, "224@10723L26,226@10858L11,223@10672L652");
                            if (skinUiState3.getFacePhotoPath() != null) {
                                composer2.startReplaceGroup(1183269085);
                                ComposerKt.sourceInformation(composer2, "CC(remember):SkinScreen.kt#9igjgp");
                                zChangedInstance3 = composer2.changedInstance(skinViewModel3);
                                Object objRememberedValue3 = composer2.rememberedValue();
                                if (!zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    skinScreenKt$PimplesTab$2$1$1$1$1$2$3$1 = new SkinScreenKt$PimplesTab$2$1$1$1$1$2$3$1(skinViewModel3);
                                    composer2.updateRememberedValue(skinScreenKt$PimplesTab$2$1$1$1$1$2$3$1);
                                } else {
                                    skinScreenKt$PimplesTab$2$1$1$1$1$2$3$1 = objRememberedValue3;
                                }
                                composer2.endReplaceGroup();
                                RoundedCornerShape circleShape2 = RoundedCornerShapeKt.getCircleShape();
                                long errorContainer = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getErrorContainer();
                                SurfaceKt.m2570Surfaceo_FOJdg((Function0) ((KFunction) skinScreenKt$PimplesTab$2$1$1$1$1$2$3$1), PaddingKt.m684padding3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), Dp.m6666constructorimpl(8)), false, circleShape2, Color.m4182copywmQWz5c(errorContainer, (14 & 1) != 0 ? Color.m4186getAlphaimpl(errorContainer) : 0.92f, (14 & 2) != 0 ? Color.m4190getRedimpl(errorContainer) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(errorContainer) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(errorContainer) : 0.0f), 0L, 0.0f, 0.0f, null, null, ComposableSingletons$SkinScreenKt.INSTANCE.m7411getLambda8$app_debug(), composer2, 0, 6, 996);
                            }
                            composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            SkinScreenKt.PimpleLegend(composer2, 0);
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
                        z = false;
                        composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i12 = (i9 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        int i13 = ((0 >> 6) & 112) | 6;
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1974875307, "C203@9477L20,204@9541L22,197@9131L674,214@10052L11,211@9893L609:SkinScreen.kt#spg31g");
                        List<PimpleMarker> markers2 = skinUiState3.getMarkers();
                        Float pendingX2 = skinUiState3.getPendingX();
                        Float pendingY2 = skinUiState3.getPendingY();
                        List<PimpleType> pendingTypes2 = skinUiState3.getPendingTypes();
                        String facePhotoPath2 = skinUiState3.getFacePhotoPath();
                        composer2.startReplaceGroup(1183229207);
                        ComposerKt.sourceInformation(composer2, "CC(remember):SkinScreen.kt#9igjgp");
                        zChangedInstance = composer2.changedInstance(skinViewModel3);
                        Object objRememberedValue4 = composer2.rememberedValue();
                        if (zChangedInstance) {
                        }
                        skinScreenKt$PimplesTab$2$1$1$1$1$2$1$1 = new SkinScreenKt$PimplesTab$2$1$1$1$1$2$1$1(skinViewModel3);
                        composer2.updateRememberedValue(skinScreenKt$PimplesTab$2$1$1$1$1$2$1$1);
                        composer2.endReplaceGroup();
                        Function2 function6 = (Function2) ((KFunction) skinScreenKt$PimplesTab$2$1$1$1$1$2$1$1);
                        composer2.startReplaceGroup(1183231257);
                        ComposerKt.sourceInformation(composer2, "CC(remember):SkinScreen.kt#9igjgp");
                        zChangedInstance2 = composer2.changedInstance(skinViewModel3);
                        Object objRememberedValue5 = composer2.rememberedValue();
                        if (zChangedInstance2) {
                        }
                        skinScreenKt$PimplesTab$2$1$1$1$1$2$2$1 = new SkinScreenKt$PimplesTab$2$1$1$1$1$2$2$1(skinViewModel3);
                        composer2.updateRememberedValue(skinScreenKt$PimplesTab$2$1$1$1$1$2$2$1);
                        composer2.endReplaceGroup();
                        FaceMapCanvasKt.FaceMapCanvas(markers2, pendingX2, pendingY2, pendingTypes2, null, facePhotoPath2, false, function6, (Function1) ((KFunction) skinScreenKt$PimplesTab$2$1$1$1$1$2$2$1), ClipKt.clip(AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.75f, false, 2, null), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12))), composer2, 0, 80);
                        RoundedCornerShape circleShape3 = RoundedCornerShapeKt.getCircleShape();
                        long primaryContainer2 = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimaryContainer();
                        SurfaceKt.m2570Surfaceo_FOJdg(function4, PaddingKt.m684padding3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m6666constructorimpl(8)), false, circleShape3, Color.m4182copywmQWz5c(primaryContainer2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(primaryContainer2) : 0.92f, (14 & 2) != 0 ? Color.m4190getRedimpl(primaryContainer2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(primaryContainer2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(primaryContainer2) : 0.0f), 0L, 0.0f, 0.0f, null, null, ComposableSingletons$SkinScreenKt.INSTANCE.m7410getLambda7$app_debug(), composer2, 0, 6, 996);
                        composer2.startReplaceGroup(1183266152);
                        ComposerKt.sourceInformation(composer2, "224@10723L26,226@10858L11,223@10672L652");
                        if (skinUiState3.getFacePhotoPath() != null) {
                            composer2.startReplaceGroup(1183269085);
                            ComposerKt.sourceInformation(composer2, "CC(remember):SkinScreen.kt#9igjgp");
                            zChangedInstance3 = composer2.changedInstance(skinViewModel3);
                            Object objRememberedValue6 = composer2.rememberedValue();
                            if (zChangedInstance3) {
                                skinScreenKt$PimplesTab$2$1$1$1$1$2$3$1 = new SkinScreenKt$PimplesTab$2$1$1$1$1$2$3$1(skinViewModel3);
                                composer2.updateRememberedValue(skinScreenKt$PimplesTab$2$1$1$1$1$2$3$1);
                            } else {
                                skinScreenKt$PimplesTab$2$1$1$1$1$2$3$1 = new SkinScreenKt$PimplesTab$2$1$1$1$1$2$3$1(skinViewModel3);
                                composer2.updateRememberedValue(skinScreenKt$PimplesTab$2$1$1$1$1$2$3$1);
                            }
                            composer2.endReplaceGroup();
                            RoundedCornerShape circleShape4 = RoundedCornerShapeKt.getCircleShape();
                            long errorContainer2 = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getErrorContainer();
                            SurfaceKt.m2570Surfaceo_FOJdg((Function0) ((KFunction) skinScreenKt$PimplesTab$2$1$1$1$1$2$3$1), PaddingKt.m684padding3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), Dp.m6666constructorimpl(8)), false, circleShape4, Color.m4182copywmQWz5c(errorContainer2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(errorContainer2) : 0.92f, (14 & 2) != 0 ? Color.m4190getRedimpl(errorContainer2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(errorContainer2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(errorContainer2) : 0.0f), 0L, 0.0f, 0.0f, null, null, ComposableSingletons$SkinScreenKt.INSTANCE.m7411getLambda8$app_debug(), composer2, 0, 6, 996);
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        SkinScreenKt.PimpleLegend(composer2, 0);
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
                }, composer, 54), composer, 196614, 30);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-158969972, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimplesTab$2$1$2

            /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimplesTab$2$1$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: SkinScreen.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                final /* synthetic */ Map<Integer, String> $severityLabels;
                final /* synthetic */ SkinUiState $state;
                final /* synthetic */ SkinViewModel $viewModel;

                AnonymousClass1(SkinUiState skinUiState, SkinViewModel skinViewModel, Map<Integer, String> map) {
                    this.$state = skinUiState;
                    this.$viewModel = skinViewModel;
                    this.$severityLabels = map;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$6$lambda$2$lambda$1(SkinViewModel skinViewModel, float f) {
                    skinViewModel.onSeverityChange((int) f);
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
                    Object obj3;
                    Intrinsics.checkNotNullParameter(Card, "$this$Card");
                    ComposerKt.sourceInformation(composer, "C244@11568L1889:SkinScreen.kt#spg31g");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(183034074, i, -1, "com.foodrankchallenge.ui.screens.skin.PimplesTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkinScreen.kt:244)");
                    }
                    Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
                    final SkinUiState skinUiState = this.$state;
                    final SkinViewModel skinViewModel = this.$viewModel;
                    Map<Integer, String> map = this.$severityLabels;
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
                    ComposerKt.sourceInformationMarkerStart(composer, -2022013916, "C245@11684L423,250@12185L42,250@12128L156,253@12361L24,253@12306L238,258@12608L25,261@12767L537,257@12566L738:SkinScreen.kt#spg31g");
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i5 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
                    int i7 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer, -1972287613, "C246@11848L10,246@11800L70,247@11960L10,248@12033L11,247@11895L190:SkinScreen.kt#spg31g");
                    TextKt.m2717Text4IGK_g("Gravedad general:", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelLarge(), composer, 6, 0, 65534);
                    String str = map.get(Integer.valueOf(skinUiState.getSeverity()));
                    if (str == null) {
                        str = "";
                    }
                    TextKt.m2717Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    float severity = skinUiState.getSeverity();
                    composer.startReplaceGroup(-1727779922);
                    ComposerKt.sourceInformation(composer, "CC(remember):SkinScreen.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(skinViewModel);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        obj = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x035c: CONSTRUCTOR (r2v16 'obj' java.lang.Object) = (r7v2 'skinViewModel' com.foodrankchallenge.ui.screens.skin.SkinViewModel A[DONT_INLINE]) A[MD:(com.foodrankchallenge.ui.screens.skin.SkinViewModel):void (m)] call: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimplesTab$2$1$2$1$$ExternalSyntheticLambda0.<init>(com.foodrankchallenge.ui.screens.skin.SkinViewModel):void type: CONSTRUCTOR in method: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimplesTab$2$1$2.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: classes12.dex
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimplesTab$2$1$2$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 25 more
                            */
                        /*
                            Method dump skipped, instruction units count: 1277
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimplesTab$2$1$2.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation(composer, "C243@11550L1921,243@11509L1962:SkinScreen.kt#spg31g");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-158969972, i, -1, "com.foodrankchallenge.ui.screens.skin.PimplesTab.<anonymous>.<anonymous>.<anonymous> (SkinScreen.kt:243)");
                    }
                    CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(183034074, true, new AnonymousClass1(skinUiState, skinViewModel, map), composer, 54), composer, 196614, 30);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
            if (!skinUiState.getHistory().isEmpty()) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$SkinScreenKt.INSTANCE.m7395getLambda10$app_debug(), 3, null);
                final List<SkinEntry> history = skinUiState.getHistory();
                final SkinScreenKt$PimplesTab$lambda$19$lambda$18$$inlined$items$default$1 skinScreenKt$PimplesTab$lambda$19$lambda$18$$inlined$items$default$1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimplesTab$lambda$19$lambda$18$$inlined$items$default$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke((SkinEntry) obj);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Void invoke(SkinEntry skinEntry) {
                        return null;
                    }
                };
                LazyColumn.items(history.size(), null, new Function1<Integer, Object>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimplesTab$lambda$19$lambda$18$$inlined$items$default$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final Object invoke(int i) {
                        return skinScreenKt$PimplesTab$lambda$19$lambda$18$$inlined$items$default$1.invoke(history.get(i));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$PimplesTab$lambda$19$lambda$18$$inlined$items$default$4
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
                        SkinEntry skinEntry = (SkinEntry) history.get(i);
                        composer.startReplaceGroup(618700935);
                        ComposerKt.sourceInformation(composer, "C*281@13712L22:SkinScreen.kt#spg31g");
                        SkinScreenKt.SkinHistoryItem(skinEntry, composer, ((i3 & 14) >> 3) & 14);
                        composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PimplesTab$lambda$20(SkinUiState skinUiState, SkinViewModel skinViewModel, Function0 function0, int i, int i2, Composer composer, int i3) {
            PimplesTab(skinUiState, skinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void SkinHistoryItem(final SkinEntry skinEntry, Composer composer, final int i) {
            long tertiary;
            Composer composerStartRestartGroup = composer.startRestartGroup(633627196);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(SkinHistoryItem)313@14902L2400,313@14861L2441:SkinScreen.kt#spg31g");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(skinEntry) ? 4 : 2;
            }
            int i3 = i2;
            if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(633627196, i3, -1, "com.foodrankchallenge.ui.screens.skin.SkinHistoryItem (SkinScreen.kt:305)");
                }
                switch (skinEntry.getSeverity()) {
                    case 1:
                        composerStartRestartGroup.startReplaceGroup(-620712736);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "307@14622L11");
                        tertiary = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getTertiary();
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case 2:
                        composerStartRestartGroup.startReplaceGroup(-620711199);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "308@14670L11");
                        tertiary = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSecondary();
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case 3:
                        composerStartRestartGroup.startReplaceGroup(-620709633);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "309@14719L11");
                        tertiary = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimary();
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case 4:
                        composerStartRestartGroup.startReplaceGroup(-620707926);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "310@14766L11");
                        long error = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getError();
                        tertiary = Color.m4182copywmQWz5c(error, (14 & 1) != 0 ? Color.m4186getAlphaimpl(error) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(error) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(error) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(error) : 0.0f);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    default:
                        composerStartRestartGroup.startReplaceGroup(-620705987);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "311@14833L11");
                        tertiary = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getError();
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                }
                final long j = tertiary;
                CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1064622126, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt.SkinHistoryItem.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:104:0x0939  */
                    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:57:0x0528  */
                    /* JADX WARN: Code duplicated, block: B:58:0x052a  */
                    /* JADX WARN: Code duplicated, block: B:60:0x052d  */
                    /* JADX WARN: Code duplicated, block: B:63:0x058f  */
                    /* JADX WARN: Code duplicated, block: B:66:0x05a9 A[LOOP:0: B:64:0x05a3->B:66:0x05a9, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:69:0x063d  */
                    /* JADX WARN: Code duplicated, block: B:72:0x0649  */
                    /* JADX WARN: Code duplicated, block: B:73:0x064f  */
                    /* JADX WARN: Code duplicated, block: B:85:0x070b  */
                    /* JADX WARN: Code duplicated, block: B:87:0x0796  */
                    /* JADX WARN: Code duplicated, block: B:90:0x07a2  */
                    /* JADX WARN: Code duplicated, block: B:91:0x07a8  */
                    public final void invoke(ColumnScope Card, Composer composer2, int i4) {
                        Function0<ComposeUiNode> function0;
                        Function0<ComposeUiNode> function1;
                        String str;
                        boolean z;
                        ArrayList arrayList;
                        Iterator<T> it;
                        Map mapEachCount;
                        boolean z2;
                        int currentCompositeKeyHash;
                        Function0<ComposeUiNode> constructor;
                        String str2;
                        Function0<ComposeUiNode> function2;
                        Composer composerM3677constructorimpl;
                        int i5;
                        boolean z3;
                        List<PimpleType> listTake;
                        boolean z4;
                        int currentCompositeKeyHash2;
                        Function0<ComposeUiNode> constructor2;
                        Function0<ComposeUiNode> function3;
                        Composer composerM3677constructorimpl2;
                        Intrinsics.checkNotNullParameter(Card, "$this$Card");
                        ComposerKt.sourceInformation(composer2, "C314@14912L2384:SkinScreen.kt#spg31g");
                        if ((i4 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1064622126, i4, -1, "com.foodrankchallenge.ui.screens.skin.SkinHistoryItem.<anonymous> (SkinScreen.kt:314)");
                        }
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        final SkinEntry skinEntry2 = skinEntry;
                        long j2 = j;
                        ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        String str3 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int i6 = ((((6 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor3);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer2);
                        Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash);
                        }
                        Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = (i6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i8 = ((6 >> 6) & 112) | 6;
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -738379700, "C316@15013L299,324@15325L1961:SkinScreen.kt#spg31g");
                        FaceMapCanvasKt.FaceMapCanvas(skinEntry2.getMarkers(), null, null, null, null, null, false, null, null, ClipKt.clip(AspectRatioKt.aspectRatio$default(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(90)), 0.75f, false, 2, null), RoundedCornerShapeKt.m969RoundedCornerShapea9UjIt4$default(Dp.m6666constructorimpl(12), 0.0f, 0.0f, Dp.m6666constructorimpl(12), 6, null)), composer2, 1572864, 446);
                        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(12)), 1.0f, false, 2, null);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int i9 = ((((48 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            function0 = constructor4;
                            composer2.createNode(function0);
                        } else {
                            function0 = constructor4;
                            composer2.useNode();
                        }
                        Composer composerM3677constructorimpl4 = Updater.m3677constructorimpl(composer2);
                        Updater.m3684setimpl(composerM3677constructorimpl4, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3684setimpl(composerM3677constructorimpl4, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3677constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                            composerM3677constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM3677constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash2);
                        }
                        Updater.m3684setimpl(composerM3677constructorimpl4, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i10 = (i9 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i11 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -552202405, "C328@15532L10,328@15578L11,328@15493L114,329@15624L560:SkinScreen.kt#spg31g");
                        TextKt.m2717Text4IGK_g(skinEntry2.getDate(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelMedium(), composer2, 0, 0, 65530);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                        ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, centerVertically, composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, companion);
                        Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        int i12 = ((((432 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor5);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM3677constructorimpl5 = Updater.m3677constructorimpl(composer2);
                        Updater.m3684setimpl(composerM3677constructorimpl5, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3684setimpl(composerM3677constructorimpl5, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3677constructorimpl5.getInserting()) {
                            function1 = constructor5;
                            if (!Intrinsics.areEqual(composerM3677constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                            }
                            Updater.m3684setimpl(composerM3677constructorimpl5, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i13 = (i12 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            int i14 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, -384904305, "C330@15801L10,330@15750L150,332@15960L10,332@16004L11,332@15921L112,333@16092L74,333@16054L112:SkinScreen.kt#spg31g");
                            str = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
                            TextKt.m2717Text4IGK_g(String.valueOf(skinEntry2.getPimpleCount()), (Modifier) null, j2, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleLarge(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                            TextKt.m2717Text4IGK_g("granitos", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 6, 0, 65530);
                            BadgeKt.m1813BadgeeopBjH0(null, j2, 0L, ComposableLambdaKt.rememberComposableLambda(-642749799, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$SkinHistoryItem$1$1$1$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                    invoke(rowScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope Badge, Composer composer3, int i15) {
                                    Intrinsics.checkNotNullParameter(Badge, "$this$Badge");
                                    ComposerKt.sourceInformation(composer3, "C333@16144L11,333@16094L70:SkinScreen.kt#spg31g");
                                    if ((i15 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-642749799, i15, -1, "com.foodrankchallenge.ui.screens.skin.SkinHistoryItem.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkinScreen.kt:333)");
                                    }
                                    TextKt.m2717Text4IGK_g(skinEntry2.getSeverity() + "/5", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131066);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 3072, 5);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.startReplaceGroup(952039442);
                            ComposerKt.sourceInformation(composer2, "336@16293L10,337@16361L11,336@16253L151");
                            if (skinEntry2.getNotes().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                TextKt.m2717Text4IGK_g(skinEntry2.getNotes(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 3072, 57338);
                            }
                            composer2.endReplaceGroup();
                            composer2.startReplaceGroup(952048724);
                            ComposerKt.sourceInformation(composer2, "342@16625L629");
                            if (!skinEntry2.getMarkers().isEmpty()) {
                                List<PimpleMarker> markers = skinEntry2.getMarkers();
                                arrayList = new ArrayList();
                                it = markers.iterator();
                                while (it.hasNext()) {
                                    CollectionsKt.addAll(arrayList, ((PimpleMarker) it.next()).getTypes());
                                }
                                final ArrayList arrayList2 = arrayList;
                                mapEachCount = GroupingKt.eachCount(new Grouping<PimpleType, PimpleType>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$SkinHistoryItem$1$invoke$lambda$7$lambda$6$$inlined$groupingBy$1
                                    @Override // kotlin.collections.Grouping
                                    public PimpleType keyOf(PimpleType element) {
                                        return element;
                                    }

                                    @Override // kotlin.collections.Grouping
                                    public Iterator<PimpleType> sourceIterator() {
                                        return arrayList2.iterator();
                                    }
                                });
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_6 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, str);
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                z2 = false;
                                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, companion2);
                                constructor = ComposeUiNode.INSTANCE.getConstructor();
                                int i15 = ((((48 << 3) & 112) << 6) & 896) | 6;
                                str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str2);
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    function2 = constructor;
                                    composer2.createNode(function2);
                                } else {
                                    function2 = constructor;
                                    composer2.useNode();
                                }
                                composerM3677constructorimpl = Updater.m3677constructorimpl(composer2);
                                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash4);
                                }
                                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                                i5 = (i15 >> 6) & 14;
                                z3 = false;
                                ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                                int i16 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer2, -383951582, "C:SkinScreen.kt#spg31g");
                                composer2.startReplaceGroup(-12384915);
                                ComposerKt.sourceInformation(composer2, "*344@16774L432");
                                listTake = CollectionsKt.take(mapEachCount.keySet(), 4);
                                z4 = false;
                                for (PimpleType pimpleType : listTake) {
                                    List list = listTake;
                                    boolean z5 = z4;
                                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                                    int i17 = i5;
                                    boolean z6 = z3;
                                    boolean z7 = z2;
                                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_7 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(3));
                                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, str);
                                    Modifier.Companion companion3 = Modifier.INSTANCE;
                                    String str4 = str;
                                    MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_7, centerVertically2, composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str3);
                                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                                    String str5 = str3;
                                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, companion3);
                                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int i18 = ((((432 << 3) & 112) << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str2);
                                    if (!(composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        function3 = constructor2;
                                        composer2.createNode(function3);
                                    } else {
                                        function3 = constructor2;
                                        composer2.useNode();
                                    }
                                    composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer2);
                                    String str6 = str2;
                                    Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                        composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                        composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash5);
                                    }
                                    Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i19 = (i18 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                                    int i20 = ((432 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer2, 115312169, "C345@16912L74,346@17066L10,347@17147L11,346@17019L157:SkinScreen.kt#spg31g");
                                    BoxKt.Box(BackgroundKt.m239backgroundbw27NRU$default(ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), RoundedCornerShapeKt.getCircleShape()), FaceMapCanvasKt.markerColor(pimpleType), null, 2, null), composer2, 0);
                                    TextKt.m2717Text4IGK_g(String.valueOf(mapEachCount.get(pimpleType)), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65530);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    listTake = list;
                                    i5 = i17;
                                    z4 = z5;
                                    z3 = z6;
                                    z2 = z7;
                                    str = str4;
                                    str3 = str5;
                                    str2 = str6;
                                }
                                composer2.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                            }
                            composer2.endReplaceGroup();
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
                        function1 = constructor5;
                        composerM3677constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                        composerM3677constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash3);
                        Updater.m3684setimpl(composerM3677constructorimpl5, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i110 = (i12 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                        int i111 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -384904305, "C330@15801L10,330@15750L150,332@15960L10,332@16004L11,332@15921L112,333@16092L74,333@16054L112:SkinScreen.kt#spg31g");
                        str = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
                        TextKt.m2717Text4IGK_g(String.valueOf(skinEntry2.getPimpleCount()), (Modifier) null, j2, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleLarge(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                        TextKt.m2717Text4IGK_g("granitos", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 6, 0, 65530);
                        BadgeKt.m1813BadgeeopBjH0(null, j2, 0L, ComposableLambdaKt.rememberComposableLambda(-642749799, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$SkinHistoryItem$1$1$1$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                invoke(rowScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope Badge, Composer composer3, int i112) {
                                Intrinsics.checkNotNullParameter(Badge, "$this$Badge");
                                ComposerKt.sourceInformation(composer3, "C333@16144L11,333@16094L70:SkinScreen.kt#spg31g");
                                if ((i112 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-642749799, i112, -1, "com.foodrankchallenge.ui.screens.skin.SkinHistoryItem.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkinScreen.kt:333)");
                                }
                                TextKt.m2717Text4IGK_g(skinEntry2.getSeverity() + "/5", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131066);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 3072, 5);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.startReplaceGroup(952039442);
                        ComposerKt.sourceInformation(composer2, "336@16293L10,337@16361L11,336@16253L151");
                        if (skinEntry2.getNotes().length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            TextKt.m2717Text4IGK_g(skinEntry2.getNotes(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 3072, 57338);
                        }
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(952048724);
                        ComposerKt.sourceInformation(composer2, "342@16625L629");
                        if (!skinEntry2.getMarkers().isEmpty()) {
                            List<PimpleMarker> markers2 = skinEntry2.getMarkers();
                            arrayList = new ArrayList();
                            it = markers2.iterator();
                            while (it.hasNext()) {
                                CollectionsKt.addAll(arrayList, ((PimpleMarker) it.next()).getTypes());
                            }
                            final Iterable arrayList3 = arrayList;
                            mapEachCount = GroupingKt.eachCount(new Grouping<PimpleType, PimpleType>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$SkinHistoryItem$1$invoke$lambda$7$lambda$6$$inlined$groupingBy$1
                                @Override // kotlin.collections.Grouping
                                public PimpleType keyOf(PimpleType element) {
                                    return element;
                                }

                                @Override // kotlin.collections.Grouping
                                public Iterator<PimpleType> sourceIterator() {
                                    return arrayList3.iterator();
                                }
                            });
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_8 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, str);
                            Modifier.Companion companion4 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_8, Alignment.INSTANCE.getTop(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            z2 = false;
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, companion4);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int i112 = ((((48 << 3) & 112) << 6) & 896) | 6;
                            str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str2);
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                function2 = constructor;
                                composer2.createNode(function2);
                            } else {
                                function2 = constructor;
                                composer2.useNode();
                            }
                            composerM3677constructorimpl = Updater.m3677constructorimpl(composer2);
                            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3677constructorimpl.getInserting()) {
                            }
                            composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash6);
                            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                            i5 = (i112 >> 6) & 14;
                            z3 = false;
                            ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                            int i113 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, -383951582, "C:SkinScreen.kt#spg31g");
                            composer2.startReplaceGroup(-12384915);
                            ComposerKt.sourceInformation(composer2, "*344@16774L432");
                            listTake = CollectionsKt.take(mapEachCount.keySet(), 4);
                            z4 = false;
                            while (r25.hasNext()) {
                                List list2 = listTake;
                                boolean z8 = z4;
                                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                                int i114 = i5;
                                boolean z9 = z3;
                                boolean z10 = z2;
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_9 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(3));
                                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, str);
                                Modifier.Companion companion5 = Modifier.INSTANCE;
                                String str7 = str;
                                MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_9, centerVertically3, composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str3);
                                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
                                String str8 = str3;
                                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer2, companion5);
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int i115 = ((((432 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str2);
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    function3 = constructor2;
                                    composer2.createNode(function3);
                                } else {
                                    function3 = constructor2;
                                    composer2.useNode();
                                }
                                composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer2);
                                String str9 = str2;
                                Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!composerM3677constructorimpl2.getInserting()) {
                                }
                                composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash7);
                                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                                int i116 = (i115 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                                int i21 = ((432 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer2, 115312169, "C345@16912L74,346@17066L10,347@17147L11,346@17019L157:SkinScreen.kt#spg31g");
                                BoxKt.Box(BackgroundKt.m239backgroundbw27NRU$default(ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), RoundedCornerShapeKt.getCircleShape()), FaceMapCanvasKt.markerColor(pimpleType), null, 2, null), composer2, 0);
                                TextKt.m2717Text4IGK_g(String.valueOf(mapEachCount.get(pimpleType)), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                listTake = list2;
                                i5 = i114;
                                z4 = z8;
                                z3 = z9;
                                z2 = z10;
                                str = str7;
                                str3 = str8;
                                str2 = str9;
                            }
                            composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                        }
                        composer2.endReplaceGroup();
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
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 30);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SkinScreenKt.SkinHistoryItem$lambda$26(skinEntry, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SkinHistoryItem$lambda$26(SkinEntry skinEntry, int i, Composer composer, int i2) {
            SkinHistoryItem(skinEntry, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00e1  */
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
        public static final void SkinScreen(SkinViewModel skinViewModel, Composer composer, final int i, final int i2) {
            final SkinViewModel skinViewModel2;
            final SkinViewModel skinViewModel3;
            int i3;
            Object objMutableIntStateOf;
            Object obj;
            Object obj2;
            Composer composer2;
            Composer composer3;
            Composer composer4;
            Object skinScreenKt$SkinScreen$5$1;
            SkinScreenKt$SkinScreen$2$1 skinScreenKt$SkinScreen$2$1;
            SkinScreenKt$SkinScreen$3$1 skinScreenKt$SkinScreen$3$1;
            SkinScreenKt$SkinScreen$4$1 skinScreenKt$SkinScreen$4$1;
            int i4;
            Composer composerStartRestartGroup = composer.startRestartGroup(663805225);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(SkinScreen)78@3696L29,79@3749L33,81@3788L2465,156@7180L32:SkinScreen.kt#spg31g");
            int i5 = i;
            if ((i & 6) == 0) {
                if ((i2 & 1) == 0) {
                    skinViewModel2 = skinViewModel;
                    if (composerStartRestartGroup.changedInstance(skinViewModel2)) {
                        i4 = 4;
                    }
                    i5 |= i4;
                } else {
                    skinViewModel2 = skinViewModel;
                }
                i4 = 2;
                i5 |= i4;
            } else {
                skinViewModel2 = skinViewModel;
            }
            int i6 = i5;
            if ((i6 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                composer4 = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "77@3642L15");
                if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 1) != 0) {
                        skinViewModel3 = skinViewModel2;
                        i3 = i6 & (-15);
                    } else {
                        skinViewModel3 = skinViewModel2;
                        i3 = i6;
                    }
                } else if ((i2 & 1) != 0) {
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
                    ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) SkinViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i7 << 3) & 896) | 36936, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    skinViewModel3 = (SkinViewModel) viewModel;
                    i3 = i6 & (-15);
                } else {
                    skinViewModel3 = skinViewModel2;
                    i3 = i6;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(663805225, i3, -1, "com.foodrankchallenge.ui.screens.skin.SkinScreen (SkinScreen.kt:77)");
                }
                State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(skinViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                composerStartRestartGroup.startReplaceGroup(60489724);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SkinScreen.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objMutableIntStateOf = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objMutableIntStateOf);
                } else {
                    objMutableIntStateOf = objRememberedValue;
                }
                MutableIntState mutableIntState = (MutableIntState) objMutableIntStateOf;
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i8 = ((((6 << 3) & 112) << 6) & 896) | 6;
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
                int i9 = (i8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i10 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 58486274, "C82@3870L11,82@3840L543,92@4455L11,92@4506L1148,92@4425L1229,117@5703L191,117@5664L230,123@5992L77,123@5920L149:SkinScreen.kt#spg31g");
                SurfaceKt.m2567SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimaryContainer(), 0L, 0.0f, 0.0f, null, ComposableSingletons$SkinScreenKt.INSTANCE.m7394getLambda1$app_debug(), composerStartRestartGroup, 12582918, 122);
                SurfaceKt.m2567SurfaceT9BRK9s(null, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurfaceVariant(), 0L, Dp.m6666constructorimpl(1), 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1834824031, true, new SkinScreenKt$SkinScreen$1$1(skinViewModel3, stateCollectAsStateWithLifecycle), composerStartRestartGroup, 54), composerStartRestartGroup, 12607488, 107);
                TabRowKt.m2622TabRowpAZo6Ak(SkinScreen$lambda$2(mutableIntState), null, 0L, 0L, null, null, ComposableLambdaKt.rememberComposableLambda(-1886486821, true, new SkinScreenKt$SkinScreen$1$2(mutableIntState), composerStartRestartGroup, 54), composerStartRestartGroup, 1572864, 62);
                ActivityResultContracts.GetContent getContent = new ActivityResultContracts.GetContent();
                composerStartRestartGroup.startReplaceGroup(-967878137);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SkinScreen.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(skinViewModel3);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return SkinScreenKt.SkinScreen$lambda$9$lambda$6$lambda$5(skinViewModel3, (Uri) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue2;
                }
                composerStartRestartGroup.endReplaceGroup();
                final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(getContent, (Function1) obj, composerStartRestartGroup, 0);
                switch (SkinScreen$lambda$2(mutableIntState)) {
                    case 0:
                        composerStartRestartGroup.startReplaceGroup(-967874139);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "128@6160L31,128@6117L75");
                        SkinUiState skinUiStateSkinScreen$lambda$0 = SkinScreen$lambda$0(stateCollectAsStateWithLifecycle);
                        composerStartRestartGroup.startReplaceGroup(-967872807);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SkinScreen.kt#9igjgp");
                        boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
                        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SkinScreenKt.SkinScreen$lambda$9$lambda$8$lambda$7(managedActivityResultLauncherRememberLauncherForActivityResult);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(obj2);
                        } else {
                            obj2 = objRememberedValue3;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        PimplesTab(skinUiStateSkinScreen$lambda$0, skinViewModel3, (Function0) obj2, composerStartRestartGroup, (i3 << 3) & 112, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                        composer2 = composerStartRestartGroup;
                        break;
                    case 1:
                        composerStartRestartGroup.startReplaceGroup(-967871211);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "129@6210L27");
                        CreamsTab(SkinScreen$lambda$0(stateCollectAsStateWithLifecycle), skinViewModel3, composerStartRestartGroup, (i3 << 3) & 112);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                        composer2 = composerStartRestartGroup;
                        break;
                    default:
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(60799400);
                        composer2.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                        break;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(60571382);
                ComposerKt.sourceInformation(composerStartRestartGroup, "137@6424L30,138@6480L24,139@6530L30,135@6331L239");
                if (SkinScreen$lambda$0(stateCollectAsStateWithLifecycle).getShowTypeSelector()) {
                    List<PimpleType> pendingTypes = SkinScreen$lambda$0(stateCollectAsStateWithLifecycle).getPendingTypes();
                    composerStartRestartGroup.startReplaceGroup(60575321);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SkinScreen.kt#9igjgp");
                    boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(skinViewModel3);
                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        skinScreenKt$SkinScreen$2$1 = new SkinScreenKt$SkinScreen$2$1(skinViewModel3);
                        composerStartRestartGroup.updateRememberedValue(skinScreenKt$SkinScreen$2$1);
                    } else {
                        skinScreenKt$SkinScreen$2$1 = objRememberedValue4;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Function1 function1 = (Function1) ((KFunction) skinScreenKt$SkinScreen$2$1);
                    composerStartRestartGroup.startReplaceGroup(60577107);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SkinScreen.kt#9igjgp");
                    boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(skinViewModel3);
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        skinScreenKt$SkinScreen$3$1 = new SkinScreenKt$SkinScreen$3$1(skinViewModel3);
                        composerStartRestartGroup.updateRememberedValue(skinScreenKt$SkinScreen$3$1);
                    } else {
                        skinScreenKt$SkinScreen$3$1 = objRememberedValue5;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Function0 function0 = (Function0) ((KFunction) skinScreenKt$SkinScreen$3$1);
                    composerStartRestartGroup.startReplaceGroup(60578713);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SkinScreen.kt#9igjgp");
                    boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(skinViewModel3);
                    Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        skinScreenKt$SkinScreen$4$1 = new SkinScreenKt$SkinScreen$4$1(skinViewModel3);
                        composerStartRestartGroup.updateRememberedValue(skinScreenKt$SkinScreen$4$1);
                    } else {
                        skinScreenKt$SkinScreen$4$1 = objRememberedValue6;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    TypeSelectorSheet(pendingTypes, function1, function0, (Function0) ((KFunction) skinScreenKt$SkinScreen$4$1), composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(60581749);
                ComposerKt.sourceInformation(composerStartRestartGroup, "146@6698L29,149@6876L118,150@7024L76,145@6654L456");
                if (SkinScreen$lambda$0(stateCollectAsStateWithLifecycle).getMarkerToDelete() != null) {
                    composerStartRestartGroup.startReplaceGroup(60584088);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SkinScreen.kt#9igjgp");
                    boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(skinViewModel3);
                    Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance6 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        skinScreenKt$SkinScreen$5$1 = new SkinScreenKt$SkinScreen$5$1(skinViewModel3);
                        composerStartRestartGroup.updateRememberedValue(skinScreenKt$SkinScreen$5$1);
                    } else {
                        skinScreenKt$SkinScreen$5$1 = objRememberedValue7;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composer3 = composerStartRestartGroup;
                    AndroidAlertDialog_androidKt.m1785AlertDialogOix01E0((Function0) ((KFunction) skinScreenKt$SkinScreen$5$1), ComposableLambdaKt.rememberComposableLambda(568440287, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt.SkinScreen.6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                            invoke(composer5, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer5, int i11) {
                            Object skinScreenKt$SkinScreen$6$1$1;
                            ComposerKt.sourceInformation(composer5, "C149@6899L30,149@6878L114:SkinScreen.kt#spg31g");
                            if ((i11 & 3) == 2 && composer5.getSkipping()) {
                                composer5.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(568440287, i11, -1, "com.foodrankchallenge.ui.screens.skin.SkinScreen.<anonymous> (SkinScreen.kt:149)");
                            }
                            SkinViewModel skinViewModel4 = skinViewModel3;
                            composer5.startReplaceGroup(-967849160);
                            ComposerKt.sourceInformation(composer5, "CC(remember):SkinScreen.kt#9igjgp");
                            boolean zChangedInstance7 = composer5.changedInstance(skinViewModel4);
                            Object objRememberedValue8 = composer5.rememberedValue();
                            if (zChangedInstance7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                skinScreenKt$SkinScreen$6$1$1 = new SkinScreenKt$SkinScreen$6$1$1(skinViewModel4);
                                composer5.updateRememberedValue(skinScreenKt$SkinScreen$6$1$1);
                            } else {
                                skinScreenKt$SkinScreen$6$1$1 = objRememberedValue8;
                            }
                            composer5.endReplaceGroup();
                            ButtonKt.TextButton((Function0) ((KFunction) skinScreenKt$SkinScreen$6$1$1), null, false, null, null, null, null, null, null, ComposableSingletons$SkinScreenKt.INSTANCE.m7406getLambda3$app_debug(), composer5, 805306368, 510);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-138156319, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt.SkinScreen.7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                            invoke(composer5, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer5, int i11) {
                            Object skinScreenKt$SkinScreen$7$1$1;
                            ComposerKt.sourceInformation(composer5, "C150@7047L29,150@7026L72:SkinScreen.kt#spg31g");
                            if ((i11 & 3) == 2 && composer5.getSkipping()) {
                                composer5.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-138156319, i11, -1, "com.foodrankchallenge.ui.screens.skin.SkinScreen.<anonymous> (SkinScreen.kt:150)");
                            }
                            SkinViewModel skinViewModel4 = skinViewModel3;
                            composer5.startReplaceGroup(-967844425);
                            ComposerKt.sourceInformation(composer5, "CC(remember):SkinScreen.kt#9igjgp");
                            boolean zChangedInstance7 = composer5.changedInstance(skinViewModel4);
                            Object objRememberedValue8 = composer5.rememberedValue();
                            if (zChangedInstance7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                skinScreenKt$SkinScreen$7$1$1 = new SkinScreenKt$SkinScreen$7$1$1(skinViewModel4);
                                composer5.updateRememberedValue(skinScreenKt$SkinScreen$7$1$1);
                            } else {
                                skinScreenKt$SkinScreen$7$1$1 = objRememberedValue8;
                            }
                            composer5.endReplaceGroup();
                            ButtonKt.TextButton((Function0) ((KFunction) skinScreenKt$SkinScreen$7$1$1), null, false, null, null, null, null, null, null, ComposableSingletons$SkinScreenKt.INSTANCE.m7407getLambda4$app_debug(), composer5, 805306368, 510);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), null, ComposableSingletons$SkinScreenKt.INSTANCE.m7408getLambda5$app_debug(), ComposableSingletons$SkinScreenKt.INSTANCE.m7409getLambda6$app_debug(), null, 0L, 0L, 0L, 0L, 0.0f, null, composer3, 1772592, 0, 16276);
                } else {
                    composer3 = composerStartRestartGroup;
                }
                composer3.endReplaceGroup();
                if (SkinScreen$lambda$0(stateCollectAsStateWithLifecycle).getShowAddCream()) {
                    composer4 = composer3;
                    skinViewModel2 = skinViewModel3;
                    AddCreamDialog(SkinScreen$lambda$0(stateCollectAsStateWithLifecycle), skinViewModel2, composer4, (i3 << 3) & 112);
                } else {
                    composer4 = composer3;
                    skinViewModel2 = skinViewModel3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return SkinScreenKt.SkinScreen$lambda$14(skinViewModel2, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SkinUiState SkinScreen$lambda$0(State<SkinUiState> state) {
            return state.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SkinScreen$lambda$14(SkinViewModel skinViewModel, int i, int i2, Composer composer, int i3) {
            SkinScreen(skinViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int SkinScreen$lambda$2(MutableIntState mutableIntState) {
            return mutableIntState.getIntValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SkinScreen$lambda$9$lambda$6$lambda$5(SkinViewModel skinViewModel, Uri uri) {
            if (uri != null) {
                skinViewModel.onFacePhotoSelected(uri);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SkinScreen$lambda$9$lambda$8$lambda$7(ManagedActivityResultLauncher managedActivityResultLauncher) {
            managedActivityResultLauncher.launch("image/*");
            return Unit.INSTANCE;
        }

        private static final void TypeSelectorSheet(final List<? extends PimpleType> list, final Function1<? super PimpleType, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function2, Composer composer, final int i) {
            Composer composerStartRestartGroup = composer.startRestartGroup(-302281658);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(TypeSelectorSheet)P(3,2)365@17543L31,366@17651L2718,366@17579L2790:SkinScreen.kt#spg31g");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(list) ? 4 : 2;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
            }
            int i3 = i2;
            if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-302281658, i3, -1, "com.foodrankchallenge.ui.screens.skin.TypeSelectorSheet (SkinScreen.kt:364)");
                }
                ModalBottomSheetKt.m2266ModalBottomSheetdYc4hso(function2, null, ModalBottomSheetKt.rememberModalBottomSheetState(false, null, composerStartRestartGroup, 0, 3), 0.0f, null, 0L, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(-469187703, true, new C07951(list, function1, function2, function0), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 >> 9) & 14, 384, 4090);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SkinScreenKt.TypeSelectorSheet$lambda$27(list, function1, function0, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit TypeSelectorSheet$lambda$27(List list, Function1 function1, Function0 function0, Function0 function2, int i, Composer composer, int i2) {
            TypeSelectorSheet(list, function1, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String formatSkinDate(String str) {
            Object objM7787constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Date date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(str);
                Intrinsics.checkNotNull(date);
                String string = new SimpleDateFormat("EEEE, d MMM", new Locale("es")).format(date);
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
                if (string.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    String strValueOf = String.valueOf(string.charAt(0));
                    Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                    String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    StringBuilder sbAppend = sb.append((Object) upperCase);
                    String strSubstring = string.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    string = sbAppend.append(strSubstring).toString();
                }
                objM7787constructorimpl = Result.m7787constructorimpl(string);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                objM7787constructorimpl = str;
            }
            return (String) objM7787constructorimpl;
        }
    }
