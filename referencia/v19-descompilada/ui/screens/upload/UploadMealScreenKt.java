package com.foodrankchallenge.ui.screens.upload;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddAPhotoKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.ExpandLessKt;
import androidx.compose.material.icons.filled.ExpandMoreKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.DatePickerDialog_androidKt;
import androidx.compose.material3.DatePickerKt;
import androidx.compose.material3.DatePickerState;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TimePickerKt;
import androidx.compose.material3.TimePickerState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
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
import com.foodrankchallenge.domain.model.DigestiveIndices;
import com.foodrankchallenge.domain.model.MealQuantity;
import com.foodrankchallenge.domain.model.MealType;
import com.foodrankchallenge.domain.model.User;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.messaging.Constants;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: UploadMealScreen.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\u001a3\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a=\u0010\b\u001a\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010\u0010\u001a\u0089\u0001\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010\u001e\u001a\u001d\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001dH\u0003¢\u0006\u0002\u0010\"\u001a'\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'H\u0003¢\u0006\u0004\b(\u0010)¨\u0006*²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\rX\u008a\u008e\u0002²\u0006\f\u00100\u001a\u0004\u0018\u000101X\u008a\u008e\u0002"}, d2 = {"UploadMealScreen", "", "onUploadSuccess", "Lkotlin/Function0;", "onNavigateBack", "viewModel", "Lcom/foodrankchallenge/ui/screens/upload/UploadMealViewModel;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/foodrankchallenge/ui/screens/upload/UploadMealViewModel;Landroidx/compose/runtime/Composer;II)V", "EatingWithSection", "availableUsers", "", "Lcom/foodrankchallenge/domain/model/User;", "selectedIds", "", "onToggle", "Lkotlin/Function1;", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "NutritionalSection", "uiState", "Lcom/foodrankchallenge/ui/screens/upload/UploadUiState;", "expanded", "", "onToggleExpand", "onTagToggle", "onCustomTagRemove", "onShowAddCustomTag", "onQuantityChanged", "Lcom/foodrankchallenge/domain/model/MealQuantity;", "onSatietyChanged", "", "(Lcom/foodrankchallenge/ui/screens/upload/UploadUiState;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "DigestiveIndexDisplay", "inflammatoryIndex", "digestiveIndex", "(IILandroidx/compose/runtime/Composer;I)V", "IndexBar", Constants.ScionAnalytics.PARAM_LABEL, Values.VECTOR_MAP_VECTORS_KEY, "color", "Landroidx/compose/ui/graphics/Color;", "IndexBar-XO-JAsU", "(Ljava/lang/String;IJLandroidx/compose/runtime/Composer;I)V", "app_debug", "showPhotoOptions", "showDatePicker", "showTimePicker", "showNutritionSection", "newTagText", "pendingDate", ""}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class UploadMealScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$NutritionalSection$1, reason: invalid class name */
    /* JADX INFO: compiled from: UploadMealScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ boolean $expanded;
        final /* synthetic */ Function1<String, Unit> $onCustomTagRemove;
        final /* synthetic */ Function1<MealQuantity, Unit> $onQuantityChanged;
        final /* synthetic */ Function1<Integer, Unit> $onSatietyChanged;
        final /* synthetic */ Function0<Unit> $onShowAddCustomTag;
        final /* synthetic */ Function1<String, Unit> $onTagToggle;
        final /* synthetic */ Function0<Unit> $onToggleExpand;
        final /* synthetic */ UploadUiState $uiState;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function0<Unit> function0, boolean z, UploadUiState uploadUiState, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Function0<Unit> function3, Function1<? super MealQuantity, Unit> function4, Function1<? super Integer, Unit> function5) {
            this.$onToggleExpand = function0;
            this.$expanded = z;
            this.$uiState = uploadUiState;
            this.$onTagToggle = function1;
            this.$onCustomTagRemove = function2;
            this.$onShowAddCustomTag = function3;
            this.$onQuantityChanged = function4;
            this.$onSatietyChanged = function5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$11$lambda$9$lambda$8(Function1 function1, float f) {
            function1.invoke(Integer.valueOf((int) f));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(Function1 function1, MealQuantity mealQuantity) {
            function1.invoke(mealQuantity);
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
            String str;
            long j;
            Function0<ComposeUiNode> function2;
            Function0<ComposeUiNode> function3;
            Function0<ComposeUiNode> function4;
            Function0<ComposeUiNode> function5;
            Function0<ComposeUiNode> function6;
            Object obj;
            Function0<ComposeUiNode> function7;
            Object obj2;
            Intrinsics.checkNotNullParameter(ElevatedCard, "$this$ElevatedCard");
            ComposerKt.sourceInformation(composer, "C458@20125L1260,490@21453L3364:UploadMealScreen.kt#q9rna8");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-485239847, i, -1, "com.foodrankchallenge.ui.screens.upload.NutritionalSection.<anonymous> (UploadMealScreen.kt:458)");
            }
            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(ClickableKt.m272clickableXHw0xAI$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, this.$onToggleExpand, 7, null), Dp.m6666constructorimpl(16));
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            boolean z = this.$expanded;
            UploadUiState uploadUiState = this.$uiState;
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i2 = ((((432 << 3) & 112) << 6) & 896) | 6;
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
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -1867255265, "C466@20425L725,484@21333L11,481@21163L212:UploadMealScreen.kt#q9rna8");
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            ComposerKt.sourceInformationMarkerStart(composer, 783054312, "C469@20545L10,467@20450L189,476@20952L10,473@20709L427:UploadMealScreen.kt#q9rna8");
            TextKt.m2717Text4IGK_g("Información nutricional", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), composer, 196614, 0, 65502);
            int selectedTagCount = uploadUiState.getSelectedTagCount();
            if (selectedTagCount > 0) {
                String str2 = "";
                if (selectedTagCount != 1) {
                    str2 = "s";
                }
                str = selectedTagCount + " etiqueta" + str2 + " seleccionada" + (selectedTagCount != 1 ? "s" : "");
            } else {
                str = "Opcional · etiquetas, saciedad, cantidad";
            }
            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall();
            if (selectedTagCount > 0) {
                composer.startReplaceGroup(-1498742540);
                ComposerKt.sourceInformation(composer, "477@21031L11");
                long primary = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary();
                composer.endReplaceGroup();
                j = primary;
            } else {
                composer.startReplaceGroup(-1498740643);
                ComposerKt.sourceInformation(composer, "478@21090L11");
                long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant();
                composer.endReplaceGroup();
                j = onSurfaceVariant;
            }
            TextKt.m2717Text4IGK_g(str, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, composer, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Icons.Filled filled = Icons.Filled.INSTANCE;
            IconKt.m2174Iconww6aTOc(z ? ExpandLessKt.getExpandLess(filled) : ExpandMoreKt.getExpandMore(filled), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), composer, 48, 4);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (this.$expanded) {
                Modifier modifierM688paddingqDBjuR0$default = PaddingKt.m688paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(16), 0.0f, Dp.m6666constructorimpl(16), Dp.m6666constructorimpl(16), 2, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
                UploadUiState uploadUiState2 = this.$uiState;
                Function1<String, Unit> function8 = this.$onTagToggle;
                Function1<String, Unit> function9 = this.$onCustomTagRemove;
                Function0<Unit> function10 = this.$onShowAddCustomTag;
                final Function1<MealQuantity, Unit> function11 = this.$onQuantityChanged;
                final Function1<Integer, Unit> function12 = this.$onSatietyChanged;
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM688paddingqDBjuR0$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i8 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
                int i10 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -1865918917, "C496@21705L19,499@21774L322,508@22142L889,527@23076L1378:UploadMealScreen.kt#q9rna8");
                DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
                FoodTagSelectorKt.FoodTagSelector(uploadUiState2.getSelectedTagIds(), uploadUiState2.getCustomTagNames(), function8, function9, function10, null, composer, 0, 32);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, companion2);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i11 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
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
                Updater.m3684setimpl(composerM3677constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3677constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3677constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3684setimpl(composerM3677constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = (i11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i13 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 784814430, "C509@22260L10,509@22221L95,513@22476L21,510@22337L676:UploadMealScreen.kt#q9rna8");
                TextKt.m2717Text4IGK_g("Cantidad", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelLarge(), composer, 196614, 0, 65502);
                Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_6 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierHorizontalScroll$default);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i14 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
                Updater.m3684setimpl(composerM3677constructorimpl5, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM3677constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3677constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                Updater.m3684setimpl(composerM3677constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                int i15 = (i14 >> 6) & 14;
                boolean z2 = false;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i16 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 26946855, "C:UploadMealScreen.kt#q9rna8");
                composer.startReplaceGroup(-1384603417);
                ComposerKt.sourceInformation(composer, "*519@22807L24,520@22873L62,517@22687L278");
                EnumEntries<MealQuantity> entries = MealQuantity.getEntries();
                boolean z3 = false;
                Iterator<MealQuantity> it = entries.iterator();
                while (it.hasNext()) {
                    EnumEntries<MealQuantity> enumEntries = entries;
                    final MealQuantity next = it.next();
                    boolean z4 = z3;
                    boolean z5 = uploadUiState2.getQuantity() == next;
                    composer.startReplaceGroup(-1129004029);
                    ComposerKt.sourceInformation(composer, "CC(remember):UploadMealScreen.kt#9igjgp");
                    boolean zChanged = composer.changed(function11) | composer.changed(next);
                    boolean z6 = z2;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$NutritionalSection$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UploadMealScreenKt.AnonymousClass1.invoke$lambda$12$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(function11, next);
                            }
                        };
                        composer.updateRememberedValue(obj2);
                    } else {
                        obj2 = objRememberedValue;
                    }
                    composer.endReplaceGroup();
                    ChipKt.FilterChip(z5, (Function0) obj2, ComposableLambdaKt.rememberComposableLambda(-658295500, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$NutritionalSection$1$2$1$1$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i17) {
                            ComposerKt.sourceInformation(composer2, "C520@22911L10,520@22875L58:UploadMealScreen.kt#q9rna8");
                            if ((i17 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-658295500, i17, -1, "com.foodrankchallenge.ui.screens.upload.NutritionalSection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UploadMealScreen.kt:520)");
                            }
                            TextKt.m2717Text4IGK_g(next.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65534);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), null, false, null, null, null, null, null, null, null, composer, 384, 0, 4088);
                    entries = enumEntries;
                    z3 = z4;
                    z2 = z6;
                    function11 = function11;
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
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_7 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion3 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_7, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, companion3);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i17 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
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
                ComposerKt.sourceInformationMarkerStart(composer, 785756117, "C528@23155L615,542@23898L32,540@23791L242,546@24054L382:UploadMealScreen.kt#q9rna8");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween2, Alignment.INSTANCE.getTop(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
                Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int i20 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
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
                int i22 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 27660320, "C532@23380L10,532@23341L95,535@23570L10,536@23643L11,533@23461L287:UploadMealScreen.kt#q9rna8");
                TextKt.m2717Text4IGK_g("Saciedad", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelLarge(), composer, 196614, 0, 65502);
                TextKt.m2717Text4IGK_g(uploadUiState2.getSatiety() + "/10", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                float satiety = uploadUiState2.getSatiety();
                composer.startReplaceGroup(-1498651155);
                ComposerKt.sourceInformation(composer, "CC(remember):UploadMealScreen.kt#9igjgp");
                boolean zChanged2 = composer.changed(function12);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$NutritionalSection$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return UploadMealScreenKt.AnonymousClass1.invoke$lambda$12$lambda$11$lambda$9$lambda$8(function12, ((Float) obj3).floatValue());
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue2;
                }
                composer.endReplaceGroup();
                SliderKt.Slider(satiety, (Function1) obj, null, false, RangesKt.rangeTo(1.0f, 10.0f), 8, null, null, null, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 460);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical spaceBetween3 = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(spaceBetween3, Alignment.INSTANCE.getTop(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap8 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
                Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int i23 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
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
                ComposerKt.sourceInformationMarkerStart(composer, 28477635, "C547@24205L10,547@24250L11,547@24170L109,548@24340L10,548@24385L11,548@24304L110:UploadMealScreen.kt#q9rna8");
                TextKt.m2717Text4IGK_g("Poca", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 6, 0, 65530);
                TextKt.m2717Text4IGK_g("Mucha", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 6, 0, 65530);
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
                composer.startReplaceGroup(909728370);
                ComposerKt.sourceInformation(composer, "554@24606L179");
                if (!uploadUiState2.getSelectedTagIds().isEmpty()) {
                    UploadMealScreenKt.DigestiveIndexDisplay(uploadUiState2.getInflammatoryIndex(), uploadUiState2.getDigestiveIndex(), composer, 0);
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$11, reason: invalid class name */
    /* JADX INFO: compiled from: UploadMealScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass11 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ ManagedActivityResultLauncher<Uri, Boolean> $cameraLauncher;
        final /* synthetic */ ManagedActivityResultLauncher<String, Boolean> $cameraPermissionLauncher;
        final /* synthetic */ MutableState<Uri> $cameraUri;
        final /* synthetic */ Context $context;
        final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $galleryLauncher;
        final /* synthetic */ MutableState<Boolean> $showPhotoOptions$delegate;

        AnonymousClass11(Context context, ManagedActivityResultLauncher<Uri, Boolean> managedActivityResultLauncher, ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher2, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher3, MutableState<Boolean> mutableState, MutableState<Uri> mutableState2) {
            this.$context = context;
            this.$cameraLauncher = managedActivityResultLauncher;
            this.$cameraPermissionLauncher = managedActivityResultLauncher2;
            this.$galleryLauncher = managedActivityResultLauncher3;
            this.$showPhotoOptions$delegate = mutableState;
            this.$cameraUri = mutableState2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$1$lambda$0(Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2, ManagedActivityResultLauncher managedActivityResultLauncher2) {
            UploadMealScreenKt.UploadMealScreen$lambda$3(mutableState, false);
            if (ContextCompat.checkSelfPermission(context, "android.permission.CAMERA") == 0) {
                UploadMealScreenKt.UploadMealScreen$launchCamera(context, mutableState2, managedActivityResultLauncher2);
            } else {
                managedActivityResultLauncher.launch("android.permission.CAMERA");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState) {
            UploadMealScreenKt.UploadMealScreen$lambda$3(mutableState, false);
            managedActivityResultLauncher.launch("image/*");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope ModalBottomSheet, Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            Object obj;
            Object obj2;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation(composer, "C149@6112L1647:UploadMealScreen.kt#q9rna8");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(870098022, i, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous> (UploadMealScreen.kt:149)");
            }
            Modifier modifierM688paddingqDBjuR0$default = PaddingKt.m688paddingqDBjuR0$default(PaddingKt.m686paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(16), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dp.m6666constructorimpl(32), 7, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
            final Context context = this.$context;
            final ManagedActivityResultLauncher<Uri, Boolean> managedActivityResultLauncher = this.$cameraLauncher;
            final ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher2 = this.$cameraPermissionLauncher;
            final ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher3 = this.$galleryLauncher;
            final MutableState<Boolean> mutableState = this.$showPhotoOptions$delegate;
            final MutableState<Uri> mutableState2 = this.$cameraUri;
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
            ComposerKt.sourceInformationMarkerStart(composer, -1964572937, "C153@6363L10,153@6321L158,156@6542L429,155@6496L794,171@7353L63,170@7307L438:UploadMealScreen.kt#q9rna8");
            TextKt.m2717Text4IGK_g("Anadir foto", PaddingKt.m688paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6666constructorimpl(8), 7, null), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), composer, 196662, 0, 65500);
            composer.startReplaceGroup(629369417);
            ComposerKt.sourceInformation(composer, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(context) | composer.changedInstance(managedActivityResultLauncher) | composer.changedInstance(managedActivityResultLauncher2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$11$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UploadMealScreenKt.AnonymousClass11.invoke$lambda$4$lambda$1$lambda$0(context, managedActivityResultLauncher2, mutableState, mutableState2, managedActivityResultLauncher);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            ButtonKt.OutlinedButton((Function0) obj, SizeKt.m715height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(56)), false, null, null, null, null, null, null, ComposableSingletons$UploadMealScreenKt.INSTANCE.m7461getLambda6$app_debug(), composer, 805306416, 508);
            composer.startReplaceGroup(629395003);
            ComposerKt.sourceInformation(composer, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(managedActivityResultLauncher3);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$11$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UploadMealScreenKt.AnonymousClass11.invoke$lambda$4$lambda$3$lambda$2(managedActivityResultLauncher3, mutableState);
                    }
                };
                composer.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue2;
            }
            composer.endReplaceGroup();
            ButtonKt.OutlinedButton((Function0) obj2, SizeKt.m715height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(56)), false, null, null, null, null, null, null, ComposableSingletons$UploadMealScreenKt.INSTANCE.m7462getLambda7$app_debug(), composer, 805306416, 508);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13, reason: invalid class name */
    /* JADX INFO: compiled from: UploadMealScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass13 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $newTagText$delegate;
        final /* synthetic */ MutableState<Boolean> $showDatePicker$delegate;
        final /* synthetic */ MutableState<Boolean> $showNutritionSection$delegate;
        final /* synthetic */ MutableState<Boolean> $showPhotoOptions$delegate;
        final /* synthetic */ State<UploadUiState> $uiState$delegate;
        final /* synthetic */ UploadMealViewModel $viewModel;

        AnonymousClass13(UploadMealViewModel uploadMealViewModel, State<UploadUiState> state, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4) {
            this.$viewModel = uploadMealViewModel;
            this.$uiState$delegate = state;
            this.$showPhotoOptions$delegate = mutableState;
            this.$showDatePicker$delegate = mutableState2;
            this.$showNutritionSection$delegate = mutableState3;
            this.$newTagText$delegate = mutableState4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$30$lambda$13$lambda$12$lambda$11$lambda$10(UploadMealViewModel uploadMealViewModel, MealType mealType) {
            uploadMealViewModel.onTypeSelected(mealType);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$30$lambda$15$lambda$14(MutableState mutableState) {
            UploadMealScreenKt.UploadMealScreen$lambda$6(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$30$lambda$18$lambda$17(UploadMealViewModel uploadMealViewModel, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.length() <= 280) {
                uploadMealViewModel.onCommentChanged(it);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$30$lambda$20$lambda$19(MutableState mutableState) {
            UploadMealScreenKt.UploadMealScreen$lambda$12(mutableState, !UploadMealScreenKt.UploadMealScreen$lambda$11(mutableState));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$30$lambda$29$lambda$28(UploadMealViewModel uploadMealViewModel) {
            uploadMealViewModel.uploadMeal();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$30$lambda$9$lambda$4$lambda$3$lambda$1$lambda$0(UploadMealViewModel uploadMealViewModel, int i) {
            uploadMealViewModel.onPhotoRemoved(i);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$30$lambda$9$lambda$6$lambda$5(MutableState mutableState) {
            UploadMealScreenKt.UploadMealScreen$lambda$3(mutableState, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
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
        public final void invoke(PaddingValues padding, Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            Object obj;
            Object obj2;
            Object obj3;
            Object uploadMealScreenKt$UploadMealScreen$13$1$9$1;
            Object uploadMealScreenKt$UploadMealScreen$13$1$10$1;
            Object uploadMealScreenKt$UploadMealScreen$13$1$11$1;
            Object uploadMealScreenKt$UploadMealScreen$13$1$12$1;
            Object uploadMealScreenKt$UploadMealScreen$13$1$13$1;
            Object obj4;
            Object uploadMealScreenKt$UploadMealScreen$13$1$14$1;
            Object uploadMealScreenKt$UploadMealScreen$13$1$5$1;
            Object obj5;
            Object obj6;
            Function0<ComposeUiNode> function3;
            Function0<ComposeUiNode> function4;
            Function0<ComposeUiNode> function5;
            Object obj7;
            Function0<ComposeUiNode> function6;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation(composer, "C198@8332L21,194@8195L9733:UploadMealScreen.kt#q9rna8");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= composer.changed(padding) ? 4 : 2;
            }
            if ((i2 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(119633575, i2, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous> (UploadMealScreen.kt:194)");
            }
            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), Dp.m6666constructorimpl(16));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(20));
            final UploadMealViewModel uploadMealViewModel = this.$viewModel;
            final State<UploadUiState> state = this.$uiState$delegate;
            MutableState<Boolean> mutableState = this.$showPhotoOptions$delegate;
            MutableState<Boolean> mutableState2 = this.$showDatePicker$delegate;
            MutableState<Boolean> mutableState3 = this.$showNutritionSection$delegate;
            MutableState<String> mutableState4 = this.$newTagText$delegate;
            String str = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            int i5 = ((48 >> 6) & 112) | 6;
            Composer composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, -1962168360, "C203@8540L10,203@8495L102,206@8684L21,205@8611L2994,264@11694L10,264@11649L102,265@11764L545,277@12407L10,277@12364L100,279@12552L25,281@12643L1397,278@12477L1563,317@14464L10,317@14412L109,320@14626L56,325@14914L41,318@14534L435,332@15200L48,333@15280L22,334@15340L28,335@15407L29,336@15474L28,337@15539L27,329@15063L517,376@17163L26,379@17358L516,375@17129L745,393@17888L30:UploadMealScreen.kt#q9rna8");
            TextKt.m2717Text4IGK_g("Fotos (max. 4)", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer, 196614, 0, 65502);
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(10));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            char c = 432;
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, centerVertically, composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierHorizontalScroll$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = ((((432 << 3) & 112) << 6) & 896) | 6;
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
            int i7 = (i6 >> 6) & 14;
            Composer composer3 = composer2;
            ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i8 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, 90661065, "C:UploadMealScreen.kt#q9rna8");
            composer3.startReplaceGroup(-412717939);
            ComposerKt.sourceInformation(composer3, "*215@9157L11,211@8949L1325");
            List<Uri> selectedPhotoUris = UploadMealScreenKt.UploadMealScreen$lambda$0(state).getSelectedPhotoUris();
            boolean z = false;
            int i9 = 0;
            Iterator<T> it = selectedPhotoUris.iterator();
            while (true) {
                List<Uri> list = selectedPhotoUris;
                boolean z2 = z;
                Modifier modifier = modifierMaterializeModifier2;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i10 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Uri uri = (Uri) next;
                final int i11 = i9;
                char c2 = c;
                int i12 = i8;
                MutableState<Boolean> mutableState5 = mutableState3;
                MutableState<Boolean> mutableState6 = mutableState2;
                Composer composer4 = composer2;
                Composer composer5 = composer3;
                Modifier modifierM250borderxT4_qwU = BorderKt.m250borderxT4_qwU(ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(110)), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12))), Dp.m6666constructorimpl(2), MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getPrimary(), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12)));
                ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierM250borderxT4_qwU);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i13 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function5 = constructor3;
                    composer3.createNode(function5);
                } else {
                    function5 = constructor3;
                    composer3.useNode();
                }
                Composer composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer3);
                String str2 = str;
                Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i14 = (i13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                int i15 = ((0 >> 6) & 112) | 6;
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 586385443, "C217@9253L272,230@9922L35,223@9550L702:UploadMealScreen.kt#q9rna8");
                MutableState<Boolean> mutableState7 = mutableState;
                SingletonAsyncImageKt.m7034AsyncImagegl8XCv8(uri, "Foto " + (i11 + 1), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composer3, 1573248, 0, 4024);
                Modifier modifierClip = ClipKt.clip(SizeKt.m729size3ABfNKs(PaddingKt.m684padding3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6666constructorimpl(4)), Dp.m6666constructorimpl(22)), RoundedCornerShapeKt.getCircleShape());
                long jM4210getBlack0d7_KjU = Color.INSTANCE.m4210getBlack0d7_KjU();
                Modifier modifierM239backgroundbw27NRU$default = BackgroundKt.m239backgroundbw27NRU$default(modifierClip, Color.m4182copywmQWz5c(jM4210getBlack0d7_KjU, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4210getBlack0d7_KjU) : 0.6f, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4210getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4210getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4210getBlack0d7_KjU) : 0.0f), null, 2, null);
                composer3.startReplaceGroup(711672764);
                ComposerKt.sourceInformation(composer3, "CC(remember):UploadMealScreen.kt#9igjgp");
                boolean zChangedInstance = composer3.changedInstance(uploadMealViewModel) | composer3.changed(i11);
                Object objRememberedValue = composer3.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj7 = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UploadMealScreenKt.AnonymousClass13.invoke$lambda$30$lambda$9$lambda$4$lambda$3$lambda$1$lambda$0(uploadMealViewModel, i11);
                        }
                    };
                    composer3.updateRememberedValue(obj7);
                } else {
                    obj7 = objRememberedValue;
                }
                composer3.endReplaceGroup();
                Modifier modifierM272clickableXHw0xAI$default = ClickableKt.m272clickableXHw0xAI$default(modifierM239backgroundbw27NRU$default, false, null, null, (Function0) obj7, 7, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierM272clickableXHw0xAI$default);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i16 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function6 = constructor4;
                    composer3.createNode(function6);
                } else {
                    function6 = constructor4;
                    composer3.useNode();
                }
                Composer composerM3677constructorimpl4 = Updater.m3677constructorimpl(composer3);
                Updater.m3684setimpl(composerM3677constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3677constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3677constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3684setimpl(composerM3677constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = (i16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i18 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -57529064, "C233@10079L147:UploadMealScreen.kt#q9rna8");
                IconKt.m2174Iconww6aTOc(CloseKt.getClose(Icons.Filled.INSTANCE), "Eliminar foto", SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(14)), Color.INSTANCE.m4221getWhite0d7_KjU(), composer3, 3504, 0);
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
                selectedPhotoUris = list;
                z = z2;
                modifierMaterializeModifier2 = modifier;
                i9 = i10;
                i8 = i12;
                c = c2;
                mutableState3 = mutableState5;
                mutableState2 = mutableState6;
                composer2 = composer4;
                composer3 = composer5;
                str = str2;
                mutableState = mutableState7;
            }
            Composer composer6 = composer2;
            Composer composer7 = composer3;
            String str3 = str;
            final MutableState<Boolean> mutableState8 = mutableState;
            final MutableState<Boolean> mutableState9 = mutableState2;
            final MutableState<Boolean> mutableState10 = mutableState3;
            composer3.endReplaceGroup();
            composer3.startReplaceGroup(-412672868);
            ComposerKt.sourceInformation(composer3, "244@10578L11,245@10662L11,246@10749L27,240@10372L1201");
            if (UploadMealScreenKt.UploadMealScreen$lambda$0(state).getSelectedPhotoUris().size() < 4) {
                Modifier modifierM250borderxT4_qwU2 = BorderKt.m250borderxT4_qwU(BackgroundKt.m239backgroundbw27NRU$default(ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(110)), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12))), MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getSurfaceVariant(), null, 2, null), Dp.m6666constructorimpl(2), MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOutline(), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12)));
                composer3.startReplaceGroup(-412660074);
                ComposerKt.sourceInformation(composer3, "CC(remember):UploadMealScreen.kt#9igjgp");
                Object objRememberedValue2 = composer3.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    obj6 = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UploadMealScreenKt.AnonymousClass13.invoke$lambda$30$lambda$9$lambda$6$lambda$5(mutableState8);
                        }
                    };
                    composer3.updateRememberedValue(obj6);
                } else {
                    obj6 = objRememberedValue2;
                }
                composer3.endReplaceGroup();
                Modifier modifierM272clickableXHw0xAI$default2 = ClickableKt.m272clickableXHw0xAI$default(modifierM250borderxT4_qwU2, false, null, null, (Function0) obj6, 7, null);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer3, modifierM272clickableXHw0xAI$default2);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i19 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function3 = constructor5;
                    composer3.createNode(function3);
                } else {
                    function3 = constructor5;
                    composer3.useNode();
                }
                Composer composerM3677constructorimpl5 = Updater.m3677constructorimpl(composer3);
                Updater.m3684setimpl(composerM3677constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM3677constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3677constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                Updater.m3684setimpl(composerM3677constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                int i20 = (i19 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                int i21 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, 1501840048, "C249@10886L665:UploadMealScreen.kt#q9rna8");
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, str3);
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer3, companion);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i22 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function4 = constructor6;
                    composer3.createNode(function4);
                } else {
                    function4 = constructor6;
                    composer3.useNode();
                }
                Composer composerM3677constructorimpl6 = Updater.m3677constructorimpl(composer3);
                Updater.m3684setimpl(composerM3677constructorimpl6, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    composerM3677constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3677constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                }
                Updater.m3684setimpl(composerM3677constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                int i23 = (i22 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i24 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, 588079748, "C251@11117L11,250@10975L162,252@11166L29,255@11390L10,256@11467L11,253@11224L301:UploadMealScreen.kt#q9rna8");
                IconKt.m2174Iconww6aTOc(AddAPhotoKt.getAddAPhoto(Icons.Filled.INSTANCE), (String) null, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(32)), MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getPrimary(), composer3, 432, 0);
                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(6)), composer3, 6);
                TextKt.m2717Text4IGK_g(UploadMealScreenKt.UploadMealScreen$lambda$0(state).getSelectedPhotoUris().isEmpty() ? "Anadir foto" : "Anadir mas", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 0, 0, 65530);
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
            }
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            composer6.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            TextKt.m2717Text4IGK_g("Tipo de comida", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getTitleMedium(), composer6, 196614, 0, 65502);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_6 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer6, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Alignment.Vertical top = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_6, top, composer6, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer6, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer6, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composer6.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer6, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int i25 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer6, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer6.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer6.startReusableNode();
            if (composer6.getInserting()) {
                function2 = constructor7;
                composer6.createNode(function2);
            } else {
                function2 = constructor7;
                composer6.useNode();
            }
            Composer composerM3677constructorimpl7 = Updater.m3677constructorimpl(composer6);
            Updater.m3684setimpl(composerM3677constructorimpl7, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                composerM3677constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                composerM3677constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
            }
            Updater.m3684setimpl(composerM3677constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            int i26 = (i25 >> 6) & 14;
            boolean z3 = false;
            ComposerKt.sourceInformationMarkerStart(composer6, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i27 = ((54 >> 6) & 112) | 6;
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer6, 93567811, "C:UploadMealScreen.kt#q9rna8");
            composer6.startReplaceGroup(-412623153);
            ComposerKt.sourceInformation(composer6, "*269@12040L34,270@12108L91,267@11929L348");
            EnumEntries<MealType> entries = MealType.getEntries();
            boolean z4 = false;
            Iterator<MealType> it2 = entries.iterator();
            while (true) {
                EnumEntries<MealType> enumEntries = entries;
                if (!it2.hasNext()) {
                    break;
                }
                final MealType next2 = it2.next();
                boolean z5 = z4;
                boolean z6 = UploadMealScreenKt.UploadMealScreen$lambda$0(state).getSelectedType() == next2;
                boolean z7 = z3;
                composer6.startReplaceGroup(2126692732);
                ComposerKt.sourceInformation(composer6, "CC(remember):UploadMealScreen.kt#9igjgp");
                boolean zChangedInstance2 = composer6.changedInstance(uploadMealViewModel) | composer6.changed(next2);
                Alignment.Vertical vertical = top;
                Object objRememberedValue3 = composer6.rememberedValue();
                if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    obj5 = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UploadMealScreenKt.AnonymousClass13.invoke$lambda$30$lambda$13$lambda$12$lambda$11$lambda$10(uploadMealViewModel, next2);
                        }
                    };
                    composer6.updateRememberedValue(obj5);
                } else {
                    obj5 = objRememberedValue3;
                }
                composer6.endReplaceGroup();
                ChipKt.FilterChip(z6, (Function0) obj5, ComposableLambdaKt.rememberComposableLambda(-242959103, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13$1$2$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer8, Integer num) {
                        invoke(composer8, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer8, int i28) {
                        ComposerKt.sourceInformation(composer8, "C270@12174L10,270@12110L87:UploadMealScreen.kt#q9rna8");
                        if ((i28 & 3) == 2 && composer8.getSkipping()) {
                            composer8.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-242959103, i28, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UploadMealScreen.kt:270)");
                        }
                        TextKt.m2717Text4IGK_g(next2.getEmoji() + " " + next2.getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getLabelMedium(), composer8, 0, 0, 65534);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer6, 54), RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, null, null, null, composer6, 384, 0, 4080);
                entries = enumEntries;
                z4 = z5;
                z3 = z7;
                top = vertical;
                measurePolicyRowMeasurePolicy2 = measurePolicyRowMeasurePolicy2;
                i27 = i27;
            }
            composer6.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            composer6.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            TextKt.m2717Text4IGK_g("Fecha y hora", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getTitleMedium(), composer6, 196614, 0, 65502);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer6.startReplaceGroup(629561333);
            ComposerKt.sourceInformation(composer6, "CC(remember):UploadMealScreen.kt#9igjgp");
            Object objRememberedValue4 = composer6.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UploadMealScreenKt.AnonymousClass13.invoke$lambda$30$lambda$15$lambda$14(mutableState9);
                    }
                };
                composer6.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue4;
            }
            composer6.endReplaceGroup();
            CardKt.OutlinedCard(ClickableKt.m272clickableXHw0xAI$default(modifierFillMaxWidth$default2, false, null, null, (Function0) obj, 7, null), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(12)), null, null, null, ComposableLambdaKt.rememberComposableLambda(-1084151663, true, new UploadMealScreenKt$UploadMealScreen$13$1$4(uploadMealViewModel, state), composer6, 54), composer6, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            composer6.startReplaceGroup(629610496);
            ComposerKt.sourceInformation(composer6, "312@14311L29,309@14139L219");
            if (!UploadMealScreenKt.UploadMealScreen$lambda$0(state).getAvailableUsers().isEmpty()) {
                List<User> availableUsers = UploadMealScreenKt.UploadMealScreen$lambda$0(state).getAvailableUsers();
                List<String> eatingWithUserIds = UploadMealScreenKt.UploadMealScreen$lambda$0(state).getEatingWithUserIds();
                composer6.startReplaceGroup(629617625);
                ComposerKt.sourceInformation(composer6, "CC(remember):UploadMealScreen.kt#9igjgp");
                boolean zChangedInstance3 = composer6.changedInstance(uploadMealViewModel);
                Object objRememberedValue5 = composer6.rememberedValue();
                if (zChangedInstance3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    uploadMealScreenKt$UploadMealScreen$13$1$5$1 = new UploadMealScreenKt$UploadMealScreen$13$1$5$1(uploadMealViewModel);
                    composer6.updateRememberedValue(uploadMealScreenKt$UploadMealScreen$13$1$5$1);
                } else {
                    uploadMealScreenKt$UploadMealScreen$13$1$5$1 = objRememberedValue5;
                }
                composer6.endReplaceGroup();
                UploadMealScreenKt.EatingWithSection(availableUsers, eatingWithUserIds, (Function1) ((KFunction) uploadMealScreenKt$UploadMealScreen$13$1$5$1), composer6, 0);
            }
            composer6.endReplaceGroup();
            TextKt.m2717Text4IGK_g("Comentario (opcional)", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getTitleMedium(), composer6, 196614, 0, 65502);
            String comment = UploadMealScreenKt.UploadMealScreen$lambda$0(state).getComment();
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer6.startReplaceGroup(629627732);
            ComposerKt.sourceInformation(composer6, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChangedInstance4 = composer6.changedInstance(uploadMealViewModel);
            Object objRememberedValue6 = composer6.rememberedValue();
            if (zChangedInstance4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                obj2 = new Function1() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj8) {
                        return UploadMealScreenKt.AnonymousClass13.invoke$lambda$30$lambda$18$lambda$17(uploadMealViewModel, (String) obj8);
                    }
                };
                composer6.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue6;
            }
            composer6.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(comment, (Function1<? super String, Unit>) obj2, modifierFillMaxWidth$default3, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$UploadMealScreenKt.INSTANCE.m7451getLambda11$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(423675460, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13$1$7
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer8, Integer num) {
                    invoke(composer8, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer8, int i28) {
                    ComposerKt.sourceInformation(composer8, "C325@14916L37:UploadMealScreen.kt#q9rna8");
                    if ((i28 & 3) == 2 && composer8.getSkipping()) {
                        composer8.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(423675460, i28, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous>.<anonymous>.<anonymous> (UploadMealScreen.kt:325)");
                    }
                    TextKt.m2717Text4IGK_g(UploadMealScreenKt.UploadMealScreen$lambda$0(state).getComment().length() + "/280", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer8, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer6, 54), false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 5, 3, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer6, 12583296, 905970048, 0, 7597944);
            UploadUiState uploadUiStateUploadMealScreen$lambda$0 = UploadMealScreenKt.UploadMealScreen$lambda$0(state);
            boolean zUploadMealScreen$lambda$11 = UploadMealScreenKt.UploadMealScreen$lambda$11(mutableState10);
            composer6.startReplaceGroup(629646092);
            ComposerKt.sourceInformation(composer6, "CC(remember):UploadMealScreen.kt#9igjgp");
            Object objRememberedValue7 = composer6.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                obj3 = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UploadMealScreenKt.AnonymousClass13.invoke$lambda$30$lambda$20$lambda$19(mutableState10);
                    }
                };
                composer6.updateRememberedValue(obj3);
            } else {
                obj3 = objRememberedValue7;
            }
            Function0 function7 = (Function0) obj3;
            composer6.endReplaceGroup();
            composer6.startReplaceGroup(629648626);
            ComposerKt.sourceInformation(composer6, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChangedInstance5 = composer6.changedInstance(uploadMealViewModel);
            Object objRememberedValue8 = composer6.rememberedValue();
            if (zChangedInstance5 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                uploadMealScreenKt$UploadMealScreen$13$1$9$1 = new UploadMealScreenKt$UploadMealScreen$13$1$9$1(uploadMealViewModel);
                composer6.updateRememberedValue(uploadMealScreenKt$UploadMealScreen$13$1$9$1);
            } else {
                uploadMealScreenKt$UploadMealScreen$13$1$9$1 = objRememberedValue8;
            }
            composer6.endReplaceGroup();
            Function1 function8 = (Function1) ((KFunction) uploadMealScreenKt$UploadMealScreen$13$1$9$1);
            composer6.startReplaceGroup(629650552);
            ComposerKt.sourceInformation(composer6, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChangedInstance6 = composer6.changedInstance(uploadMealViewModel);
            Object objRememberedValue9 = composer6.rememberedValue();
            if (zChangedInstance6 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                uploadMealScreenKt$UploadMealScreen$13$1$10$1 = new UploadMealScreenKt$UploadMealScreen$13$1$10$1(uploadMealViewModel);
                composer6.updateRememberedValue(uploadMealScreenKt$UploadMealScreen$13$1$10$1);
            } else {
                uploadMealScreenKt$UploadMealScreen$13$1$10$1 = objRememberedValue9;
            }
            composer6.endReplaceGroup();
            Function1 function9 = (Function1) ((KFunction) uploadMealScreenKt$UploadMealScreen$13$1$10$1);
            composer6.startReplaceGroup(629652697);
            ComposerKt.sourceInformation(composer6, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChangedInstance7 = composer6.changedInstance(uploadMealViewModel);
            Object objRememberedValue10 = composer6.rememberedValue();
            if (zChangedInstance7 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                uploadMealScreenKt$UploadMealScreen$13$1$11$1 = new UploadMealScreenKt$UploadMealScreen$13$1$11$1(uploadMealViewModel);
                composer6.updateRememberedValue(uploadMealScreenKt$UploadMealScreen$13$1$11$1);
            } else {
                uploadMealScreenKt$UploadMealScreen$13$1$11$1 = objRememberedValue10;
            }
            composer6.endReplaceGroup();
            Function0 function10 = (Function0) ((KFunction) uploadMealScreenKt$UploadMealScreen$13$1$11$1);
            composer6.startReplaceGroup(629654840);
            ComposerKt.sourceInformation(composer6, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChangedInstance8 = composer6.changedInstance(uploadMealViewModel);
            Object objRememberedValue11 = composer6.rememberedValue();
            if (zChangedInstance8 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                uploadMealScreenKt$UploadMealScreen$13$1$12$1 = new UploadMealScreenKt$UploadMealScreen$13$1$12$1(uploadMealViewModel);
                composer6.updateRememberedValue(uploadMealScreenKt$UploadMealScreen$13$1$12$1);
            } else {
                uploadMealScreenKt$UploadMealScreen$13$1$12$1 = objRememberedValue11;
            }
            composer6.endReplaceGroup();
            Function1 function11 = (Function1) ((KFunction) uploadMealScreenKt$UploadMealScreen$13$1$12$1);
            composer6.startReplaceGroup(629656919);
            ComposerKt.sourceInformation(composer6, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChangedInstance9 = composer6.changedInstance(uploadMealViewModel);
            Object objRememberedValue12 = composer6.rememberedValue();
            if (zChangedInstance9 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                uploadMealScreenKt$UploadMealScreen$13$1$13$1 = new UploadMealScreenKt$UploadMealScreen$13$1$13$1(uploadMealViewModel);
                composer6.updateRememberedValue(uploadMealScreenKt$UploadMealScreen$13$1$13$1);
            } else {
                uploadMealScreenKt$UploadMealScreen$13$1$13$1 = objRememberedValue12;
            }
            composer6.endReplaceGroup();
            UploadMealScreenKt.NutritionalSection(uploadUiStateUploadMealScreen$lambda$0, zUploadMealScreen$lambda$11, function7, function8, function9, function10, function11, (Function1) ((KFunction) uploadMealScreenKt$UploadMealScreen$13$1$13$1), composer6, 384);
            composer6.startReplaceGroup(629660846);
            ComposerKt.sourceInformation(composer6, "344@15759L32,355@16330L242,361@16610L123,346@15906L386,343@15707L1044");
            if (UploadMealScreenKt.UploadMealScreen$lambda$0(state).getShowNewTagDialog()) {
                UploadMealScreenKt.UploadMealScreen$lambda$15(mutableState4, "");
                composer6.startReplaceGroup(629663964);
                ComposerKt.sourceInformation(composer6, "CC(remember):UploadMealScreen.kt#9igjgp");
                boolean zChangedInstance10 = composer6.changedInstance(uploadMealViewModel);
                Object objRememberedValue13 = composer6.rememberedValue();
                if (zChangedInstance10 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    uploadMealScreenKt$UploadMealScreen$13$1$14$1 = new UploadMealScreenKt$UploadMealScreen$13$1$14$1(uploadMealViewModel);
                    composer6.updateRememberedValue(uploadMealScreenKt$UploadMealScreen$13$1$14$1);
                } else {
                    uploadMealScreenKt$UploadMealScreen$13$1$14$1 = objRememberedValue13;
                }
                composer6.endReplaceGroup();
                AndroidAlertDialog_androidKt.m1785AlertDialogOix01E0((Function0) ((KFunction) uploadMealScreenKt$UploadMealScreen$13$1$14$1), ComposableLambdaKt.rememberComposableLambda(-725140313, true, new UploadMealScreenKt$UploadMealScreen$13$1$15(uploadMealViewModel, mutableState4), composer6, 54), null, ComposableLambdaKt.rememberComposableLambda(-1208534939, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13$1$16
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer8, Integer num) {
                        invoke(composer8, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer8, int i28) {
                        Object uploadMealScreenKt$UploadMealScreen$13$1$16$1$1;
                        ComposerKt.sourceInformation(composer8, "C362@16657L32,362@16636L75:UploadMealScreen.kt#q9rna8");
                        if ((i28 & 3) == 2 && composer8.getSkipping()) {
                            composer8.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1208534939, i28, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous>.<anonymous>.<anonymous> (UploadMealScreen.kt:362)");
                        }
                        UploadMealViewModel uploadMealViewModel2 = uploadMealViewModel;
                        composer8.startReplaceGroup(-412471013);
                        ComposerKt.sourceInformation(composer8, "CC(remember):UploadMealScreen.kt#9igjgp");
                        boolean zChangedInstance11 = composer8.changedInstance(uploadMealViewModel2);
                        Object objRememberedValue14 = composer8.rememberedValue();
                        if (zChangedInstance11 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                            uploadMealScreenKt$UploadMealScreen$13$1$16$1$1 = new UploadMealScreenKt$UploadMealScreen$13$1$16$1$1(uploadMealViewModel2);
                            composer8.updateRememberedValue(uploadMealScreenKt$UploadMealScreen$13$1$16$1$1);
                        } else {
                            uploadMealScreenKt$UploadMealScreen$13$1$16$1$1 = objRememberedValue14;
                        }
                        composer8.endReplaceGroup();
                        ButtonKt.TextButton((Function0) ((KFunction) uploadMealScreenKt$UploadMealScreen$13$1$16$1$1), null, false, null, null, null, null, null, null, ComposableSingletons$UploadMealScreenKt.INSTANCE.m7453getLambda13$app_debug(), composer8, 805306368, 510);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer6, 54), null, ComposableSingletons$UploadMealScreenKt.INSTANCE.m7454getLambda14$app_debug(), ComposableLambdaKt.rememberComposableLambda(-1933626878, true, new UploadMealScreenKt$UploadMealScreen$13$1$17(mutableState4), composer6, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer6, 1772592, 0, 16276);
            }
            composer6.endReplaceGroup();
            final String error = UploadMealScreenKt.UploadMealScreen$lambda$0(state).getError();
            composer6.startReplaceGroup(629697994);
            ComposerKt.sourceInformation(composer6, "*369@16906L11,369@16864L69,369@16935L136,369@16837L234");
            if (error != null) {
                CardKt.Card(null, null, CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer6, MaterialTheme.$stable).getErrorContainer(), 0L, 0L, 0L, composer6, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(-266966035, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13$1$18$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer8, Integer num) {
                        invoke(columnScope, composer8, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope Card, Composer composer8, int i28) {
                        Intrinsics.checkNotNullParameter(Card, "$this$Card");
                        ComposerKt.sourceInformation(composer8, "C370@17024L11,370@16957L96:UploadMealScreen.kt#q9rna8");
                        if ((i28 & 17) == 16 && composer8.getSkipping()) {
                            composer8.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-266966035, i28, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UploadMealScreen.kt:370)");
                        }
                        TextKt.m2717Text4IGK_g(error, PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme(composer8, MaterialTheme.$stable).getOnErrorContainer(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer8, 48, 0, 131064);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer6, 54), composer6, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 27);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            composer6.endReplaceGroup();
            composer6.startReplaceGroup(629708886);
            ComposerKt.sourceInformation(composer6, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChangedInstance11 = composer6.changedInstance(uploadMealViewModel);
            Object objRememberedValue14 = composer6.rememberedValue();
            if (zChangedInstance11 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                obj4 = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UploadMealScreenKt.AnonymousClass13.invoke$lambda$30$lambda$29$lambda$28(uploadMealViewModel);
                    }
                };
                composer6.updateRememberedValue(obj4);
            } else {
                obj4 = objRememberedValue14;
            }
            Function0 function12 = (Function0) obj4;
            composer6.endReplaceGroup();
            ButtonKt.Button(function12, SizeKt.m715height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(52)), (UploadMealScreenKt.UploadMealScreen$lambda$0(state).getSelectedPhotoUris().isEmpty() ^ true) && !UploadMealScreenKt.UploadMealScreen$lambda$0(state).isLoading(), null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1377041139, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$13$1$20
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer8, Integer num) {
                    invoke(rowScope, composer8, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer composer8, int i28) {
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    ComposerKt.sourceInformation(composer8, "C:UploadMealScreen.kt#q9rna8");
                    if ((i28 & 17) == 16 && composer8.getSkipping()) {
                        composer8.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1377041139, i28, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous>.<anonymous>.<anonymous> (UploadMealScreen.kt:380)");
                    }
                    if (UploadMealScreenKt.UploadMealScreen$lambda$0(state).isLoading()) {
                        composer8.startReplaceGroup(99046285);
                        ComposerKt.sourceInformation(composer8, "383@17551L11,381@17421L217,386@17659L28,387@17708L19");
                        ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme(composer8, MaterialTheme.$stable).getOnPrimary(), Dp.m6666constructorimpl(2), 0L, 0, composer8, 390, 24);
                        SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer8, 6);
                        TextKt.m2717Text4IGK_g("Subiendo...", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer8, 6, 0, 131070);
                        composer8.endReplaceGroup();
                    } else {
                        composer8.startReplaceGroup(99388122);
                        ComposerKt.sourceInformation(composer8, "389@17819L10,389@17773L69");
                        TextKt.m2717Text4IGK_g("Publicar comida", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getTitleMedium(), composer8, 6, 0, 65534);
                        composer8.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer6, 54), composer6, 805306416, 504);
            SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), composer6, 6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: UploadMealScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ DatePickerState $dateState;
        final /* synthetic */ MutableState<Long> $pendingDate$delegate;
        final /* synthetic */ MutableState<Boolean> $showDatePicker$delegate;
        final /* synthetic */ MutableState<Boolean> $showTimePicker$delegate;

        AnonymousClass3(DatePickerState datePickerState, MutableState<Long> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) {
            this.$dateState = datePickerState;
            this.$pendingDate$delegate = mutableState;
            this.$showDatePicker$delegate = mutableState2;
            this.$showTimePicker$delegate = mutableState3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(DatePickerState datePickerState, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
            UploadMealScreenKt.UploadMealScreen$lambda$18(mutableState, datePickerState.getSelectedDateMillis());
            UploadMealScreenKt.UploadMealScreen$lambda$6(mutableState2, false);
            UploadMealScreenKt.UploadMealScreen$lambda$9(mutableState3, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C98@4045L167,98@4024L211:UploadMealScreen.kt#q9rna8");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(247150857, i, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous> (UploadMealScreen.kt:98)");
            }
            composer.startReplaceGroup(-1214016860);
            ComposerKt.sourceInformation(composer, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChanged = composer.changed(this.$dateState);
            final DatePickerState datePickerState = this.$dateState;
            final MutableState<Long> mutableState = this.$pendingDate$delegate;
            final MutableState<Boolean> mutableState2 = this.$showDatePicker$delegate;
            final MutableState<Boolean> mutableState3 = this.$showTimePicker$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UploadMealScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(datePickerState, mutableState, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) obj, null, false, null, null, null, null, null, null, ComposableSingletons$UploadMealScreenKt.INSTANCE.m7449getLambda1$app_debug(), composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: UploadMealScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showDatePicker$delegate;

        AnonymousClass4(MutableState<Boolean> mutableState) {
            this.$showDatePicker$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            UploadMealScreenKt.UploadMealScreen$lambda$6(mutableState, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C105@4318L26,105@4297L69:UploadMealScreen.kt#q9rna8");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-442680633, i, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous> (UploadMealScreen.kt:105)");
            }
            composer.startReplaceGroup(-1214008265);
            ComposerKt.sourceInformation(composer, "CC(remember):UploadMealScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showDatePicker$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UploadMealScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) obj, null, false, null, null, null, null, null, null, ComposableSingletons$UploadMealScreenKt.INSTANCE.m7457getLambda2$app_debug(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: UploadMealScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Long> $pendingDate$delegate;
        final /* synthetic */ MutableState<Boolean> $showTimePicker$delegate;
        final /* synthetic */ TimePickerState $timeState;
        final /* synthetic */ UploadMealViewModel $viewModel;

        AnonymousClass7(TimePickerState timePickerState, UploadMealViewModel uploadMealViewModel, MutableState<Long> mutableState, MutableState<Boolean> mutableState2) {
            this.$timeState = timePickerState;
            this.$viewModel = uploadMealViewModel;
            this.$pendingDate$delegate = mutableState;
            this.$showTimePicker$delegate = mutableState2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(UploadMealViewModel uploadMealViewModel, TimePickerState timePickerState, MutableState mutableState, MutableState mutableState2) {
            Calendar calendar = Calendar.getInstance();
            Long lUploadMealScreen$lambda$17 = UploadMealScreenKt.UploadMealScreen$lambda$17(mutableState);
            calendar.setTimeInMillis(lUploadMealScreen$lambda$17 != null ? lUploadMealScreen$lambda$17.longValue() : System.currentTimeMillis());
            calendar.set(11, timePickerState.getHour());
            calendar.set(12, timePickerState.getMinute());
            calendar.set(13, 0);
            uploadMealViewModel.onDateChanged(calendar.getTime());
            UploadMealScreenKt.UploadMealScreen$lambda$9(mutableState2, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C129@5330L457,129@5313L495:UploadMealScreen.kt#q9rna8");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1895746676, i, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous> (UploadMealScreen.kt:129)");
            }
            composer.startReplaceGroup(-1213975450);
            ComposerKt.sourceInformation(composer, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(this.$timeState) | composer.changedInstance(this.$viewModel);
            final UploadMealViewModel uploadMealViewModel = this.$viewModel;
            final TimePickerState timePickerState = this.$timeState;
            final MutableState<Long> mutableState = this.$pendingDate$delegate;
            final MutableState<Boolean> mutableState2 = this.$showTimePicker$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UploadMealScreenKt.AnonymousClass7.invoke$lambda$2$lambda$1(uploadMealViewModel, timePickerState, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            ButtonKt.Button((Function0) obj, null, false, null, null, null, null, null, null, ComposableSingletons$UploadMealScreenKt.INSTANCE.m7458getLambda3$app_debug(), composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$8, reason: invalid class name */
    /* JADX INFO: compiled from: UploadMealScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showTimePicker$delegate;

        AnonymousClass8(MutableState<Boolean> mutableState) {
            this.$showTimePicker$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            UploadMealScreenKt.UploadMealScreen$lambda$9(mutableState, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C141@5891L26,141@5870L69:UploadMealScreen.kt#q9rna8");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(475970190, i, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous> (UploadMealScreen.kt:141)");
            }
            composer.startReplaceGroup(-1213957929);
            ComposerKt.sourceInformation(composer, "CC(remember):UploadMealScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showTimePicker$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$UploadMealScreen$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UploadMealScreenKt.AnonymousClass8.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) obj, null, false, null, null, null, null, null, null, ComposableSingletons$UploadMealScreenKt.INSTANCE.m7459getLambda4$app_debug(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:43:0x01d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x01da  */
    /* JADX WARN: Code duplicated, block: B:45:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:48:0x0225  */
    /* JADX WARN: Code duplicated, block: B:49:0x022b  */
    /* JADX WARN: Code duplicated, block: B:51:0x022f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0235  */
    /* JADX WARN: Code duplicated, block: B:55:0x02b7  */
    public static final void DigestiveIndexDisplay(final int i, final int i2, Composer composer, final int i3) {
        Function0<ComposeUiNode> function0;
        long error;
        long error2;
        Composer composerStartRestartGroup = composer.startRestartGroup(740969224);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DigestiveIndexDisplay)P(1)566@24934L1297:UploadMealScreen.kt#q9rna8");
        int i4 = i3;
        if ((i3 & 6) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 4 : 2;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        int i5 = i4;
        if ((i5 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(740969224, i5, -1, "com.foodrankchallenge.ui.screens.upload.DigestiveIndexDisplay (UploadMealScreen.kt:565)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            if (composerM3677constructorimpl.getInserting()) {
                function0 = constructor;
            } else {
                function0 = constructor;
                if (!Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = (i6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i8 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 983367462, "C567@25001L19,570@25105L10,568@25029L153,574@25192L384,583@25585L372,595@26130L10,596@26187L11,593@25967L258:UploadMealScreen.kt#q9rna8");
                DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composerStartRestartGroup, 0, 7);
                TextKt.m2717Text4IGK_g("Índices orientativos", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelLarge(), composerStartRestartGroup, 196614, 0, 65502);
                composerStartRestartGroup.startReplaceGroup(-2046479469);
                ComposerKt.sourceInformation(composerStartRestartGroup, "580@25535L11");
                if (i < 40) {
                    error = ColorKt.Color(4281652121L);
                } else if (i < 65) {
                    error = ColorKt.Color(4294286859L);
                } else {
                    error = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getError();
                }
                composerStartRestartGroup.endReplaceGroup();
                m7471IndexBarXOJAsU("Carga inflamatoria estimada", i, error, composerStartRestartGroup, ((i5 << 3) & 112) | 6);
                composerStartRestartGroup.startReplaceGroup(-2046467091);
                ComposerKt.sourceInformation(composerStartRestartGroup, "589@25916L11");
                if (i2 < 40) {
                    error2 = ColorKt.Color(4281652121L);
                } else if (i2 < 65) {
                    error2 = ColorKt.Color(4294286859L);
                } else {
                    error2 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getError();
                }
                composerStartRestartGroup.endReplaceGroup();
                m7471IndexBarXOJAsU("Carga digestiva estimada", i2, error2, composerStartRestartGroup, (i5 & 112) | 6);
                TextKt.m2717Text4IGK_g("Indicadores orientativos basados en las etiquetas seleccionadas. No son mediciones médicas ni diagnósticos.", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelSmall(), composerStartRestartGroup, 6, 0, 65530);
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
            composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = (i6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i10 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 983367462, "C567@25001L19,570@25105L10,568@25029L153,574@25192L384,583@25585L372,595@26130L10,596@26187L11,593@25967L258:UploadMealScreen.kt#q9rna8");
            DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composerStartRestartGroup, 0, 7);
            TextKt.m2717Text4IGK_g("Índices orientativos", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelLarge(), composerStartRestartGroup, 196614, 0, 65502);
            composerStartRestartGroup.startReplaceGroup(-2046479469);
            ComposerKt.sourceInformation(composerStartRestartGroup, "580@25535L11");
            if (i < 40) {
                error = ColorKt.Color(4281652121L);
            } else if (i < 65) {
                error = ColorKt.Color(4294286859L);
            } else {
                error = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getError();
            }
            composerStartRestartGroup.endReplaceGroup();
            m7471IndexBarXOJAsU("Carga inflamatoria estimada", i, error, composerStartRestartGroup, ((i5 << 3) & 112) | 6);
            composerStartRestartGroup.startReplaceGroup(-2046467091);
            ComposerKt.sourceInformation(composerStartRestartGroup, "589@25916L11");
            if (i2 < 40) {
                error2 = ColorKt.Color(4281652121L);
            } else if (i2 < 65) {
                error2 = ColorKt.Color(4294286859L);
            } else {
                error2 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getError();
            }
            composerStartRestartGroup.endReplaceGroup();
            m7471IndexBarXOJAsU("Carga digestiva estimada", i2, error2, composerStartRestartGroup, (i5 & 112) | 6);
            TextKt.m2717Text4IGK_g("Indicadores orientativos basados en las etiquetas seleccionadas. No son mediciones médicas ni diagnósticos.", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelSmall(), composerStartRestartGroup, 6, 0, 65530);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UploadMealScreenKt.DigestiveIndexDisplay$lambda$46(i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DigestiveIndexDisplay$lambda$46(int i, int i2, int i3, Composer composer, int i4) {
        DigestiveIndexDisplay(i, i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EatingWithSection(final List<User> list, final List<String> list2, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        Function0<ComposeUiNode> function0;
        Object obj;
        Composer composerStartRestartGroup = composer.startRestartGroup(1293395360);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EatingWithSection)P(!1,2)405@18120L1540:UploadMealScreen.kt#q9rna8");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1293395360, i2, -1, "com.foodrankchallenge.ui.screens.upload.EatingWithSection (UploadMealScreen.kt:404)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            int i4 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -425425374, "C408@18254L10,406@18187L145,413@18439L10,414@18495L11,411@18341L192,420@18769L533,416@18577L725:UploadMealScreen.kt#q9rna8");
            TextKt.m2717Text4IGK_g("Comida con:", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleMedium(), composerStartRestartGroup, 196614, 0, 65502);
            TextKt.m2717Text4IGK_g("Selecciona a quién se comparte esta comida", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, 6, 0, 65530);
            FlowLayoutKt.FlowRow(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8)), Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(1161137339, true, new UploadMealScreenKt$EatingWithSection$1$1(list, list2, function1), composerStartRestartGroup, 54), composerStartRestartGroup, 1573302, 56);
            composerStartRestartGroup.startReplaceGroup(263406109);
            ComposerKt.sourceInformation(composerStartRestartGroup, "434@19433L11,437@19551L10,438@19611L11,435@19457L187");
            if (!list2.isEmpty()) {
                List<User> list3 = list;
                boolean z = false;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list3) {
                    List<User> list4 = list3;
                    boolean z2 = z;
                    if (list2.contains(((User) obj2).getId())) {
                        arrayList.add(obj2);
                    }
                    list3 = list4;
                    z = z2;
                }
                ArrayList arrayList2 = arrayList;
                composerStartRestartGroup.startReplaceGroup(263409681);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return UploadMealScreenKt.EatingWithSection$lambda$42$lambda$41$lambda$40((User) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composerStartRestartGroup.endReplaceGroup();
                TextKt.m2717Text4IGK_g("📸 Foto compartida con: " + CollectionsKt.joinToString$default(arrayList2, str, null, null, 0, null, (Function1) obj, 30, null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, 0, 0, 65530);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return UploadMealScreenKt.EatingWithSection$lambda$43(list, list2, function1, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence EatingWithSection$lambda$42$lambda$41$lambda$40(User it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EatingWithSection$lambda$43(List list, List list2, Function1 function1, int i, Composer composer, int i2) {
        EatingWithSection(list, list2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0378  */
    /* JADX WARN: Code duplicated, block: B:66:0x037a  */
    /* JADX WARN: Code duplicated, block: B:73:0x038f  */
    /* JADX WARN: Code duplicated, block: B:76:0x03e9  */
    /* JADX INFO: renamed from: IndexBar-XO-JAsU, reason: not valid java name */
    private static final void m7471IndexBarXOJAsU(final String str, final int i, final long j, Composer composer, final int i2) {
        Function0<ComposeUiNode> function0;
        Modifier.Companion companion;
        boolean z;
        Object obj;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1156935348);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(IndexBar)P(1,2,0:c#ui.graphics.Color)607@26358L791:UploadMealScreen.kt#q9rna8");
        int i3 = i2;
        if ((i2 & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        int i4 = i3;
        if ((i4 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1156935348, i4, -1, "com.foodrankchallenge.ui.screens.upload.IndexBar (UploadMealScreen.kt:606)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            int i6 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i7 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1903868409, "C608@26425L493,621@26975L16,624@27107L11,620@26927L216:UploadMealScreen.kt#q9rna8");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composerStartRestartGroup, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i8 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function0 = constructor2;
                composerStartRestartGroup.createNode(function0);
            } else {
                function0 = constructor2;
                composerStartRestartGroup.useNode();
            }
            Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composerStartRestartGroup);
            Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl2.getInserting()) {
                companion = companion2;
            } else {
                companion = companion2;
                if (!Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = (i8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i10 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1987939715, "C612@26597L10,612@26642L11,612@26563L108,615@26794L10,613@26684L224:UploadMealScreen.kt#q9rna8");
                TextKt.m2717Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelSmall(), composerStartRestartGroup, i4 & 14, 0, 65530);
                TextKt.m2717Text4IGK_g(i + " — " + DigestiveIndices.INSTANCE.indexLabel(i), (Modifier) null, j, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelSmall(), composerStartRestartGroup, (i4 & 896) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(-2139608194);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
                if ((i4 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(UploadMealScreenKt.IndexBar_XO_JAsU$lambda$50$lambda$49$lambda$48(i));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composerStartRestartGroup.endReplaceGroup();
                ProgressIndicatorKt.m2395LinearProgressIndicatorGJbTh5U((Function0) obj, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), j, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurfaceVariant(), 0, 0.0f, null, composerStartRestartGroup, (i4 & 896) | 48, 112);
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
            composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = (i8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i12 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1987939715, "C612@26597L10,612@26642L11,612@26563L108,615@26794L10,613@26684L224:UploadMealScreen.kt#q9rna8");
            TextKt.m2717Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelSmall(), composerStartRestartGroup, i4 & 14, 0, 65530);
            TextKt.m2717Text4IGK_g(i + " — " + DigestiveIndices.INSTANCE.indexLabel(i), (Modifier) null, j, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelSmall(), composerStartRestartGroup, (i4 & 896) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-2139608194);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
            if ((i4 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(UploadMealScreenKt.IndexBar_XO_JAsU$lambda$50$lambda$49$lambda$48(i));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(UploadMealScreenKt.IndexBar_XO_JAsU$lambda$50$lambda$49$lambda$48(i));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            }
            composerStartRestartGroup.endReplaceGroup();
            ProgressIndicatorKt.m2395LinearProgressIndicatorGJbTh5U((Function0) obj, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), j, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurfaceVariant(), 0, 0.0f, null, composerStartRestartGroup, (i4 & 896) | 48, 112);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return UploadMealScreenKt.IndexBar_XO_JAsU$lambda$51(str, i, j, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float IndexBar_XO_JAsU$lambda$50$lambda$49$lambda$48(int i) {
        return i / 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IndexBar_XO_JAsU$lambda$51(String str, int i, long j, int i2, Composer composer, int i3) {
        m7471IndexBarXOJAsU(str, i, j, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NutritionalSection(final UploadUiState uploadUiState, final boolean z, final Function0<Unit> function0, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, final Function0<Unit> function3, final Function1<? super MealQuantity, Unit> function4, final Function1<? super Integer, Unit> function5, Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1439054260);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NutritionalSection)P(7!1,6,5!1,4)456@20080L4753,456@20031L4802:UploadMealScreen.kt#q9rna8");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(uploadUiState) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function4) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function5) ? 8388608 : 4194304;
        }
        if ((4793491 & i2) == 4793490 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1439054260, i2, -1, "com.foodrankchallenge.ui.screens.upload.NutritionalSection (UploadMealScreen.kt:455)");
            }
            CardKt.ElevatedCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ComposableLambdaKt.rememberComposableLambda(-485239847, true, new AnonymousClass1(function0, z, uploadUiState, function1, function2, function3, function4, function5), composerStartRestartGroup, 54), composerStartRestartGroup, 24582, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UploadMealScreenKt.NutritionalSection$lambda$44(uploadUiState, z, function0, function1, function2, function3, function4, function5, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NutritionalSection$lambda$44(UploadUiState uploadUiState, boolean z, Function0 function0, Function1 function1, Function1 function2, Function0 function3, Function1 function4, Function1 function5, int i, Composer composer, int i2) {
        NutritionalSection(uploadUiState, z, function0, function1, function2, function3, function4, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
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
    public static final void UploadMealScreen(final Function0<Unit> onUploadSuccess, final Function0<Unit> onNavigateBack, UploadMealViewModel uploadMealViewModel, Composer composer, final int i, final int i2) {
        final UploadMealViewModel uploadMealViewModel2;
        Object objMutableStateOf$default;
        Object objMutableStateOf$default2;
        Object objMutableStateOf$default3;
        Object objMutableStateOf$default4;
        Object objMutableStateOf$default5;
        Object objMutableStateOf$default6;
        Object obj;
        Object obj2;
        Object obj3;
        boolean z;
        String str;
        MutableState mutableState;
        Calendar calendar;
        String str2;
        int i3;
        UploadMealViewModel uploadMealViewModel3;
        Object obj4;
        Calendar calendar2;
        Object obj5;
        Object obj6;
        Intrinsics.checkNotNullParameter(onUploadSuccess, "onUploadSuccess");
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(109693142);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(UploadMealScreen)P(1)51@2120L29,52@2181L7,53@2217L34,54@2278L34,55@2339L34,56@2406L34,57@2463L31,60@2562L40,62@2640L54,62@2608L86,66@2716L39,70@2880L56,68@2783L153,74@3061L91,72@2963L189,88@3643L42,86@3539L146,183@7808L359,193@8174L9760,182@7781L10153:UploadMealScreen.kt#q9rna8");
        int i4 = i;
        if ((i2 & 1) != 0) {
            i4 |= 6;
        } else if ((i & 6) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onUploadSuccess) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onNavigateBack) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                uploadMealViewModel2 = uploadMealViewModel;
                int i5 = composerStartRestartGroup.changedInstance(uploadMealViewModel2) ? 256 : 128;
                i4 |= i5;
            } else {
                uploadMealViewModel2 = uploadMealViewModel;
            }
            i4 |= i5;
        } else {
            uploadMealViewModel2 = uploadMealViewModel;
        }
        if ((i4 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            uploadMealViewModel3 = uploadMealViewModel2;
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "49@2063L15");
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 4) != 0) {
                    i4 &= -897;
                }
            } else if ((i2 & 4) != 0) {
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
                ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) UploadMealViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i6 << 3) & 896) | 36936, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                uploadMealViewModel2 = (UploadMealViewModel) viewModel;
                i4 &= -897;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(109693142, i4, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen (UploadMealScreen.kt:50)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(uploadMealViewModel2.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(-374241120);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue;
            }
            final MutableState mutableState2 = (MutableState) objMutableStateOf$default;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-374239168);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-374237216);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default2);
            } else {
                objMutableStateOf$default2 = objRememberedValue3;
            }
            final MutableState mutableState4 = (MutableState) objMutableStateOf$default2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-374235072);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default3);
            } else {
                objMutableStateOf$default3 = objRememberedValue4;
            }
            MutableState mutableState5 = (MutableState) objMutableStateOf$default3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-374233251);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default4);
            } else {
                objMutableStateOf$default4 = objRememberedValue5;
            }
            MutableState mutableState6 = (MutableState) objMutableStateOf$default4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-374230074);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default5);
            } else {
                objMutableStateOf$default5 = objRememberedValue6;
            }
            MutableState mutableState7 = (MutableState) objMutableStateOf$default5;
            composerStartRestartGroup.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(UploadMealScreen$lambda$0(stateCollectAsStateWithLifecycle).getSuccess());
            composerStartRestartGroup.startReplaceGroup(-374227564);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | ((i4 & 14) == 4);
            UploadMealScreenKt$UploadMealScreen$1$1 uploadMealScreenKt$UploadMealScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || uploadMealScreenKt$UploadMealScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                uploadMealScreenKt$UploadMealScreen$1$1RememberedValue = new UploadMealScreenKt$UploadMealScreen$1$1(onUploadSuccess, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(uploadMealScreenKt$UploadMealScreen$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) uploadMealScreenKt$UploadMealScreen$1$1RememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-374225147);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default6);
            } else {
                objMutableStateOf$default6 = objRememberedValue7;
            }
            final MutableState mutableState8 = (MutableState) objMutableStateOf$default6;
            composerStartRestartGroup.endReplaceGroup();
            ActivityResultContracts.GetContent getContent = new ActivityResultContracts.GetContent();
            composerStartRestartGroup.startReplaceGroup(-374219882);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(uploadMealViewModel2);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj7) {
                        return UploadMealScreenKt.UploadMealScreen$lambda$23$lambda$22(uploadMealViewModel2, (Uri) obj7);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue8;
            }
            composerStartRestartGroup.endReplaceGroup();
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(getContent, (Function1) obj, composerStartRestartGroup, 0);
            ActivityResultContracts.TakePicture takePicture = new ActivityResultContracts.TakePicture();
            composerStartRestartGroup.startReplaceGroup(-374214055);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(uploadMealViewModel2);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                obj2 = new Function1() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj7) {
                        return UploadMealScreenKt.UploadMealScreen$lambda$26$lambda$25(mutableState8, uploadMealViewModel2, ((Boolean) obj7).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue9;
            }
            composerStartRestartGroup.endReplaceGroup();
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(takePicture, (Function1) obj2, composerStartRestartGroup, 0);
            ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
            composerStartRestartGroup.startReplaceGroup(-374195480);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult2);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                obj3 = new Function1() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj7) {
                        return UploadMealScreenKt.UploadMealScreen$lambda$29$lambda$28(context, mutableState8, managedActivityResultLauncherRememberLauncherForActivityResult2, ((Boolean) obj7).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj3);
            } else {
                obj3 = objRememberedValue10;
            }
            composerStartRestartGroup.endReplaceGroup();
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult3 = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) obj3, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-374192421);
            ComposerKt.sourceInformation(composerStartRestartGroup, "92@3763L129,96@3950L26,97@4006L243,104@4279L101,107@4391L53,95@3901L543");
            if (UploadMealScreen$lambda$5(mutableState3)) {
                Date customDate = UploadMealScreen$lambda$0(stateCollectAsStateWithLifecycle).getCustomDate();
                calendar = null;
                z = false;
                final DatePickerState datePickerStateM2057rememberDatePickerStateEU0dCGE = DatePickerKt.m2057rememberDatePickerStateEU0dCGE(Long.valueOf(customDate != null ? customDate.getTime() : System.currentTimeMillis()), null, null, 0, null, composerStartRestartGroup, 0, 30);
                composerStartRestartGroup.startReplaceGroup(-374185672);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):UploadMealScreen.kt#9igjgp");
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    obj6 = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UploadMealScreenKt.UploadMealScreen$lambda$31$lambda$30(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj6);
                } else {
                    obj6 = objRememberedValue11;
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState = mutableState7;
                str = "CC(remember):UploadMealScreen.kt#9igjgp";
                DatePickerDialog_androidKt.m2049DatePickerDialogGmEhDVc((Function0) obj6, ComposableLambdaKt.rememberComposableLambda(247150857, true, new AnonymousClass3(datePickerStateM2057rememberDatePickerStateEU0dCGE, mutableState7, mutableState3, mutableState4), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-442680633, true, new AnonymousClass4(mutableState3), composerStartRestartGroup, 54), null, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(709983634, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt.UploadMealScreen.5
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope DatePickerDialog, Composer composer2, int i7) {
                        Intrinsics.checkNotNullParameter(DatePickerDialog, "$this$DatePickerDialog");
                        ComposerKt.sourceInformation(composer2, "C108@4405L29:UploadMealScreen.kt#q9rna8");
                        if ((i7 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(709983634, i7, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous> (UploadMealScreen.kt:108)");
                        }
                        DatePickerKt.DatePicker(datePickerStateM2057rememberDatePickerStateEU0dCGE, null, null, null, null, false, null, composer2, 0, WebSocketProtocol.PAYLOAD_SHORT);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 100666422, 244);
            } else {
                z = false;
                str = "CC(remember):UploadMealScreen.kt#9igjgp";
                mutableState = mutableState7;
                calendar = null;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-374167187);
            ComposerKt.sourceInformation(composerStartRestartGroup, "115@4622L284,121@4959L26,128@5295L527,140@5852L101,123@5087L178,120@4915L1048");
            if (UploadMealScreen$lambda$8(mutableState4)) {
                Date customDate2 = UploadMealScreen$lambda$0(stateCollectAsStateWithLifecycle).getCustomDate();
                if (customDate2 != null) {
                    calendar2 = Calendar.getInstance();
                    calendar2.setTime(customDate2);
                } else {
                    calendar2 = calendar;
                }
                Calendar calendar3 = calendar2;
                final TimePickerState timePickerStateRememberTimePickerState = TimePickerKt.rememberTimePickerState(calendar3 != null ? calendar3.get(11) : Calendar.getInstance().get(11), calendar3 != null ? calendar3.get(12) : Calendar.getInstance().get(12), true, composerStartRestartGroup, 384, 0);
                composerStartRestartGroup.startReplaceGroup(-374153384);
                String str3 = str;
                ComposerKt.sourceInformation(composerStartRestartGroup, str3);
                Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    obj5 = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UploadMealScreenKt.UploadMealScreen$lambda$35$lambda$34(mutableState4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj5);
                } else {
                    obj5 = objRememberedValue12;
                }
                composerStartRestartGroup.endReplaceGroup();
                str2 = str3;
                AndroidAlertDialog_androidKt.m1785AlertDialogOix01E0((Function0) obj5, ComposableLambdaKt.rememberComposableLambda(-1895746676, true, new AnonymousClass7(timePickerStateRememberTimePickerState, uploadMealViewModel2, mutableState, mutableState4), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(475970190, true, new AnonymousClass8(mutableState4), composerStartRestartGroup, 54), null, ComposableSingletons$UploadMealScreenKt.INSTANCE.m7460getLambda5$app_debug(), ComposableLambdaKt.rememberComposableLambda(1886061841, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt.UploadMealScreen.9
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i7) {
                        ComposerKt.sourceInformation(composer2, "C124@5105L146:UploadMealScreen.kt#q9rna8");
                        if ((i7 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1886061841, i7, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous> (UploadMealScreen.kt:124)");
                        }
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        TimePickerState timePickerState = timePickerStateRememberTimePickerState;
                        ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int i8 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
                        Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        int i9 = (i8 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i10 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1965724246, "C125@5204L29:UploadMealScreen.kt#q9rna8");
                        TimePickerKt.m2744TimePickermT9BvqQ(timePickerState, null, null, 0, composer2, 0, 14);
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
                str2 = str;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-374118323);
            ComposerKt.sourceInformation(composerStartRestartGroup, "148@6068L28,148@6098L1671,148@6032L1737");
            if (UploadMealScreen$lambda$2(mutableState2)) {
                composerStartRestartGroup.startReplaceGroup(-374117894);
                ComposerKt.sourceInformation(composerStartRestartGroup, str2);
                Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    obj4 = new Function0() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UploadMealScreenKt.UploadMealScreen$lambda$37$lambda$36(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj4);
                } else {
                    obj4 = objRememberedValue13;
                }
                composerStartRestartGroup.endReplaceGroup();
                i3 = 54;
                ModalBottomSheetKt.m2266ModalBottomSheetdYc4hso((Function0) obj4, null, null, 0.0f, null, 0L, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(870098022, true, new AnonymousClass11(context, managedActivityResultLauncherRememberLauncherForActivityResult2, managedActivityResultLauncherRememberLauncherForActivityResult3, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState2, mutableState8), composerStartRestartGroup, 54), composerStartRestartGroup, 6, 384, 4094);
            } else {
                i3 = 54;
            }
            composerStartRestartGroup.endReplaceGroup();
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-1758867822, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt.UploadMealScreen.12
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i7) {
                    ComposerKt.sourceInformation(composer2, "C186@7946L197,184@7822L335:UploadMealScreen.kt#q9rna8");
                    if ((i7 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1758867822, i7, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous> (UploadMealScreen.kt:184)");
                    }
                    Function2<Composer, Integer, Unit> function2M7463getLambda8$app_debug = ComposableSingletons$UploadMealScreenKt.INSTANCE.m7463getLambda8$app_debug();
                    final Function0<Unit> function0 = onNavigateBack;
                    AppBarKt.m1797TopAppBarGHTll3U(function2M7463getLambda8$app_debug, null, ComposableLambdaKt.rememberComposableLambda(292300376, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt.UploadMealScreen.12.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i8) {
                            ComposerKt.sourceInformation(composer3, "C187@7968L157:UploadMealScreen.kt#q9rna8");
                            if ((i8 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(292300376, i8, -1, "com.foodrankchallenge.ui.screens.upload.UploadMealScreen.<anonymous>.<anonymous> (UploadMealScreen.kt:187)");
                            }
                            IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$UploadMealScreenKt.INSTANCE.m7464getLambda9$app_debug(), composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), null, 0.0f, null, null, null, composer2, 390, ExponentialBackoffSender.RND_MAX);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, i3), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(119633575, true, new AnonymousClass13(uploadMealViewModel2, stateCollectAsStateWithLifecycle, mutableState2, mutableState3, mutableState5, mutableState6), composerStartRestartGroup, i3), composerStartRestartGroup, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            uploadMealViewModel3 = uploadMealViewModel2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final UploadMealViewModel uploadMealViewModel4 = uploadMealViewModel3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj7, Object obj8) {
                    return UploadMealScreenKt.UploadMealScreen$lambda$38(onUploadSuccess, onNavigateBack, uploadMealViewModel4, i, i2, (Composer) obj7, ((Integer) obj8).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UploadUiState UploadMealScreen$lambda$0(State<UploadUiState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean UploadMealScreen$lambda$11(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UploadMealScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String UploadMealScreen$lambda$14(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UploadMealScreen$lambda$15(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long UploadMealScreen$lambda$17(MutableState<Long> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UploadMealScreen$lambda$18(MutableState<Long> mutableState, Long l) {
        mutableState.setValue(l);
    }

    private static final boolean UploadMealScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UploadMealScreen$lambda$23$lambda$22(UploadMealViewModel uploadMealViewModel, Uri uri) {
        if (uri != null) {
            uploadMealViewModel.onPhotoAdded(uri);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UploadMealScreen$lambda$26$lambda$25(MutableState mutableState, UploadMealViewModel uploadMealViewModel, boolean z) {
        Uri uri;
        if (z && (uri = (Uri) mutableState.getValue()) != null) {
            uploadMealViewModel.onPhotoAdded(uri);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UploadMealScreen$lambda$29$lambda$28(Context context, MutableState mutableState, ManagedActivityResultLauncher managedActivityResultLauncher, boolean z) {
        if (z) {
            UploadMealScreen$launchCamera(context, mutableState, managedActivityResultLauncher);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UploadMealScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UploadMealScreen$lambda$31$lambda$30(MutableState mutableState) {
        UploadMealScreen$lambda$6(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UploadMealScreen$lambda$35$lambda$34(MutableState mutableState) {
        UploadMealScreen$lambda$9(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UploadMealScreen$lambda$37$lambda$36(MutableState mutableState) {
        UploadMealScreen$lambda$3(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UploadMealScreen$lambda$38(Function0 function0, Function0 function1, UploadMealViewModel uploadMealViewModel, int i, int i2, Composer composer, int i3) {
        UploadMealScreen(function0, function1, uploadMealViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final boolean UploadMealScreen$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UploadMealScreen$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean UploadMealScreen$lambda$8(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UploadMealScreen$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UploadMealScreen$launchCamera(Context context, MutableState<Uri> mutableState, ManagedActivityResultLauncher<Uri, Boolean> managedActivityResultLauncher) {
        File file = new File(context.getCacheDir(), "meal_photos/camera_" + System.currentTimeMillis() + ".jpg");
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
        mutableState.setValue(uriForFile);
        Intrinsics.checkNotNull(uriForFile);
        managedActivityResultLauncher.launch(uriForFile);
    }
}
