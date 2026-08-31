package com.foodrankchallenge.ui.components;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.PeopleKt;
import androidx.compose.material3.AssistChipDefaults;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ChipColors;
import androidx.compose.material3.ChipElevation;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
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
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.PointerIconCompat;
import androidx.profileinstaller.ProfileVerifier;
import coil.compose.SingletonAsyncImageKt;
import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.ui.theme.ColorKt;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MealCard.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001ag\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a\u001f\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010\u0013\u001a\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¨\u0006\u0017"}, d2 = {"MealCard", "", "meal", "Lcom/foodrankchallenge/domain/model/Meal;", "currentUserId", "", "hasEvaluated", "", "onClick", "Lkotlin/Function0;", "onLongClick", "onAuthorClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/foodrankchallenge/domain/model/Meal;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ScoreBadge", "score", "", "(DLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "formatDate", "date", "Ljava/util/Date;", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MealCardKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.components.MealCardKt$MealCard$1, reason: invalid class name */
    /* JADX INFO: compiled from: MealCard.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $currentUserId;
        final /* synthetic */ boolean $hasEvaluated;
        final /* synthetic */ Meal $meal;
        final /* synthetic */ Function1<String, Unit> $onAuthorClick;
        final /* synthetic */ Function0<Unit> $onClick;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Meal meal, Function1<? super String, Unit> function1, String str, boolean z, Function0<Unit> function0) {
            this.$meal = meal;
            this.$onAuthorClick = function1;
            this.$currentUserId = str;
            this.$hasEvaluated = z;
            this.$onClick = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12$lambda$5$lambda$3$lambda$2(Function1 function1, Meal meal) {
            function1.invoke(meal.getAuthorId());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0626  */
        /* JADX WARN: Code duplicated, block: B:103:0x0680  */
        /* JADX WARN: Code duplicated, block: B:106:0x076a  */
        /* JADX WARN: Code duplicated, block: B:109:0x0776  */
        /* JADX WARN: Code duplicated, block: B:110:0x077c  */
        /* JADX WARN: Code duplicated, block: B:121:0x08fc  */
        /* JADX WARN: Code duplicated, block: B:124:0x093e  */
        /* JADX WARN: Code duplicated, block: B:127:0x09b5  */
        /* JADX WARN: Code duplicated, block: B:129:0x0a33  */
        /* JADX WARN: Code duplicated, block: B:132:0x0a3f  */
        /* JADX WARN: Code duplicated, block: B:133:0x0a43  */
        /* JADX WARN: Code duplicated, block: B:145:0x0c3e  */
        /* JADX WARN: Code duplicated, block: B:148:0x0c4a  */
        /* JADX WARN: Code duplicated, block: B:149:0x0c4e  */
        /* JADX WARN: Code duplicated, block: B:159:0x0d34  */
        /* JADX WARN: Code duplicated, block: B:161:0x0d5d  */
        /* JADX WARN: Code duplicated, block: B:162:0x0d6a  */
        /* JADX WARN: Code duplicated, block: B:164:0x0db4  */
        /* JADX WARN: Code duplicated, block: B:166:0x0dba  */
        /* JADX WARN: Code duplicated, block: B:168:0x0de0  */
        /* JADX WARN: Code duplicated, block: B:169:0x0ded  */
        /* JADX WARN: Code duplicated, block: B:171:0x0e37  */
        /* JADX WARN: Code duplicated, block: B:174:0x0f09  */
        /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:75:0x04f8  */
        /* JADX WARN: Code duplicated, block: B:78:0x0504  */
        /* JADX WARN: Code duplicated, block: B:79:0x050a  */
        /* JADX WARN: Code duplicated, block: B:90:0x05b4  */
        /* JADX WARN: Code duplicated, block: B:99:0x0615  */
        public final void invoke(ColumnScope Card, Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            MeasurePolicy measurePolicy;
            int currentCompositeKeyHash;
            Function0<ComposeUiNode> constructor;
            Function0<ComposeUiNode> function2;
            Composer composerM3677constructorimpl;
            Modifier.Companion companionM272clickableXHw0xAI$default;
            int currentCompositeKeyHash2;
            Function0<ComposeUiNode> constructor2;
            Function0<ComposeUiNode> function3;
            Composer composerM3677constructorimpl2;
            int currentCompositeKeyHash3;
            Function0<ComposeUiNode> constructor3;
            Composer composerM3677constructorimpl3;
            Composer composer2;
            Object objRememberedValue;
            Object obj;
            Object objRememberedValue2;
            Object obj2;
            int currentCompositeKeyHash4;
            Function0<ComposeUiNode> constructor4;
            Composer composerM3677constructorimpl4;
            boolean zChanged;
            Object obj3;
            Intrinsics.checkNotNullParameter(Card, "$this$Card");
            ComposerKt.sourceInformation(composer, "C47@1658L6985:MealCard.kt#kpx51u");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1015703048, i, -1, "com.foodrankchallenge.ui.components.MealCard.<anonymous> (MealCard.kt:47)");
            }
            final Meal meal = this.$meal;
            final Function1<String, Unit> function4 = this.$onAuthorClick;
            String str = this.$currentUserId;
            boolean z = this.$hasEvaluated;
            Function0<Unit> function5 = this.$onClick;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i2 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor5);
            } else {
                composer.useNode();
            }
            Composer composerM3677constructorimpl5 = Updater.m3677constructorimpl(composer);
            Updater.m3684setimpl(composerM3677constructorimpl5, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl5, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM3677constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM3677constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash);
            }
            Updater.m3684setimpl(composerM3677constructorimpl5, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -760487272, "C49@1759L1260,78@3033L5600:MealCard.kt#kpx51u");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((6 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function0 = constructor6;
                composer.createNode(function0);
            } else {
                function0 = constructor6;
                composer.useNode();
            }
            Composer composerM3677constructorimpl6 = Updater.m3677constructorimpl(composer);
            Updater.m3684setimpl(composerM3677constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl6, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                composerM3677constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composerM3677constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash2);
            }
            Updater.m3684setimpl(composerM3677constructorimpl6, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int i7 = ((6 >> 6) & 112) | 6;
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -995921361, "C50@1817L343:MealCard.kt#kpx51u");
            String photoUrl = (String) CollectionsKt.firstOrNull((List) meal.getPhotoUrls());
            if (photoUrl == null) {
                photoUrl = meal.getPhotoUrl();
            }
            SingletonAsyncImageKt.m7034AsyncImagegl8XCv8(photoUrl, "Foto de comida", AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.3333334f, false, 2, null), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composer, 1573296, 0, 4024);
            Integer numValueOf = Integer.valueOf(meal.getPhotoUrls().size());
            if (!(numValueOf.intValue() > 0)) {
                numValueOf = null;
            }
            final int iIntValue = numValueOf != null ? numValueOf.intValue() : 1;
            composer.startReplaceGroup(-447754976);
            ComposerKt.sourceInformation(composer, "66@2589L398,60@2295L692");
            if (iIntValue > 1) {
                RoundedCornerShape roundedCornerShapeM967RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(8));
                long jM4210getBlack0d7_KjU = Color.INSTANCE.m4210getBlack0d7_KjU();
                SurfaceKt.m2567SurfaceT9BRK9s(PaddingKt.m684padding3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6666constructorimpl(8)), roundedCornerShapeM967RoundedCornerShape0680j_4, Color.m4182copywmQWz5c(jM4210getBlack0d7_KjU, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4210getBlack0d7_KjU) : 0.55f, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4210getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4210getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4210getBlack0d7_KjU) : 0.0f), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-2059230550, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.components.MealCardKt$MealCard$1$1$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i8) {
                        ComposerKt.sourceInformation(composer3, "C70@2810L10,67@2615L350:MealCard.kt#kpx51u");
                        if ((i8 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2059230550, i8, -1, "com.foodrankchallenge.ui.components.MealCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealCard.kt:67)");
                        }
                        TextKt.m2717Text4IGK_g("📷 " + iIntValue, PaddingKt.m685paddingVpY3zN4(Modifier.INSTANCE, Dp.m6666constructorimpl(8), Dp.m6666constructorimpl(3)), Color.INSTANCE.m4221getWhite0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelMedium(), composer3, 197040, 0, 65496);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 12583296, 120);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM684padding3ABfNKs);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int i8 = ((((6 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function1 = constructor7;
                composer.createNode(function1);
            } else {
                function1 = constructor7;
                composer.useNode();
            }
            Composer composerM3677constructorimpl7 = Updater.m3677constructorimpl(composer);
            Updater.m3684setimpl(composerM3677constructorimpl7, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl7, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3677constructorimpl7.getInserting()) {
                measurePolicy = measurePolicyColumnMeasurePolicy2;
                if (!Intrinsics.areEqual(composerM3677constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl7, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = (i8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i10 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -994472080, "C80@3144L2341,160@6836L30,161@6883L19,162@6919L30,164@6967L1652:MealCard.kt#kpx51u");
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i11 = ((((390 << 3) & 112) << 6) & 896) | 6;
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
                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash4);
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = (i11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i13 = ((390 >> 6) & 112) | 6;
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -2008883639, "C110@4652L28,112@4702L628:MealCard.kt#kpx51u");
                composer.startReplaceGroup(73743427);
                ComposerKt.sourceInformation(composer, "85@3408L32");
                if (function4 != null) {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    composer.startReplaceGroup(73745583);
                    ComposerKt.sourceInformation(composer, "CC(remember):MealCard.kt#9igjgp");
                    zChanged = composer.changed(function4) | composer.changedInstance(meal);
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (!zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        obj3 = new Function0() { // from class: com.foodrankchallenge.ui.components.MealCardKt$MealCard$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MealCardKt.AnonymousClass1.invoke$lambda$13$lambda$12$lambda$5$lambda$3$lambda$2(function4, meal);
                            }
                        };
                        composer.updateRememberedValue(obj3);
                    } else {
                        obj3 = objRememberedValue3;
                    }
                    composer.endReplaceGroup();
                    companionM272clickableXHw0xAI$default = ClickableKt.m272clickableXHw0xAI$default(companion2, false, null, null, (Function0) obj3, 7, null);
                } else {
                    companionM272clickableXHw0xAI$default = Modifier.INSTANCE;
                }
                composer.endReplaceGroup();
                if (meal.getAuthorPhotoUrl() != null) {
                    composer.startReplaceGroup(-2008743768);
                    ComposerKt.sourceInformation(composer, "88@3535L315");
                    SingletonAsyncImageKt.m7034AsyncImagegl8XCv8(meal.getAuthorPhotoUrl(), null, ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()).then(companionM272clickableXHw0xAI$default), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composer, 1572912, 0, 4024);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-2008365661);
                    ComposerKt.sourceInformation(composer, "98@4099L11,99@4154L454,95@3904L704");
                    SurfaceKt.m2567SurfaceT9BRK9s(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(36)).then(companionM272clickableXHw0xAI$default), RoundedCornerShapeKt.getCircleShape(), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(992796039, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.components.MealCardKt$MealCard$1$1$2$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:30:0x014c  */
                        public final void invoke(Composer composer3, int i14) {
                            String upperCase;
                            ComposerKt.sourceInformation(composer3, "C100@4184L398:MealCard.kt#kpx51u");
                            if ((i14 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(992796039, i14, -1, "com.foodrankchallenge.ui.components.MealCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealCard.kt:100)");
                            }
                            Alignment center = Alignment.INSTANCE.getCenter();
                            Meal meal2 = meal;
                            ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer3, companion3);
                            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                            int i15 = ((((48 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor8);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM3677constructorimpl8 = Updater.m3677constructorimpl(composer3);
                            Updater.m3684setimpl(composerM3677constructorimpl8, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3684setimpl(composerM3677constructorimpl8, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3677constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                                composerM3677constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                                composerM3677constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash5);
                            }
                            Updater.m3684setimpl(composerM3677constructorimpl8, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                            int i16 = (i15 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            int i17 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1169613233, "C103@4417L10,104@4499L11,101@4259L293:MealCard.kt#kpx51u");
                            Character chFirstOrNull = StringsKt.firstOrNull(meal2.getAuthorName());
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
                            TextKt.m2717Text4IGK_g(upperCase, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getTitleMedium(), composer3, 0, 0, 65530);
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
                    }, composer, 54), composer, 12582912, 120);
                    composer.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer, 6);
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i14 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function3 = constructor2;
                    composer.createNode(function3);
                } else {
                    function3 = constructor2;
                    composer.useNode();
                }
                composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash5);
                }
                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                int i15 = (i14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i16 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 1647422808, "C115@4875L10,113@4767L218,120@5182L10,121@5254L11,118@5010L298:MealCard.kt#kpx51u");
                TextKt.m2717Text4IGK_g(meal.getAuthorName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                TextKt.m2717Text4IGK_g(meal.getType().getEmoji() + " " + meal.getType().getDisplayName() + "  ·  " + MealCardKt.formatDate(meal.getCreatedAt()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.startReplaceGroup(73807874);
                ComposerKt.sourceInformation(composer, "126@5408L37");
                if (meal.getEvaluationCount() > 0) {
                    MealCardKt.ScoreBadge(meal.getAverageScore(), null, composer, 0, 2);
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.startReplaceGroup(-447651391);
                ComposerKt.sourceInformation(composer, "131@5556L29,134@5703L10,135@5772L11,132@5606L216");
                if (!StringsKt.isBlank(meal.getComment())) {
                    SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer, 6);
                    TextKt.m2717Text4IGK_g(meal.getComment(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, 0, 0, 65530);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-447639408);
                ComposerKt.sourceInformation(composer, "140@5919L29,141@5969L831");
                if (!meal.getEatingWithNames().isEmpty()) {
                    SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(6)), composer, 6);
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, centerVertically2, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, companion3);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int i17 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor4);
                    } else {
                        composer.useNode();
                    }
                    composerM3677constructorimpl4 = Updater.m3677constructorimpl(composer);
                    Updater.m3684setimpl(composerM3677constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl4, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3677constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        composerM3677constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM3677constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash6);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl4, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i18 = (i17 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i19 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer, -2006097421, "C149@6389L11,145@6169L265,153@6600L10,154@6673L11,151@6459L319:MealCard.kt#kpx51u");
                    IconKt.m2174Iconww6aTOc(PeopleKt.getPeople(Icons.Filled.INSTANCE), (String) null, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(14)), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary(), composer, 432, 0);
                    TextKt.m2717Text4IGK_g("Con " + CollectionsKt.joinToString$default(meal.getEatingWithNames(), ", ", null, null, 0, null, null, 62, null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                }
                composer.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(10)), composer, 6);
                DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(10)), composer, 6);
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically3, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default3);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i20 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
                composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash7);
                }
                Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                int i21 = (i20 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                int i22 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -2005045312, "C171@7328L10,172@7396L11,169@7205L241:MealCard.kt#kpx51u");
                TextKt.m2717Text4IGK_g(meal.getEvaluationCount() + " evaluaciones", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
                if (Intrinsics.areEqual(meal.getAuthorId(), str)) {
                    composer.startReplaceGroup(-2004755339);
                    ComposerKt.sourceInformation(composer, "178@7621L2,177@7563L198");
                    composer.startReplaceGroup(73880369);
                    ComposerKt.sourceInformation(composer, "CC(remember):MealCard.kt#9igjgp");
                    objRememberedValue2 = composer.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        obj2 = new Function0() { // from class: com.foodrankchallenge.ui.components.MealCardKt$MealCard$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composer.updateRememberedValue(obj2);
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    composer.endReplaceGroup();
                    ChipKt.SuggestionChip((Function0<Unit>) obj2, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$MealCardKt.INSTANCE.m7147getLambda1$app_debug(), (Modifier) null, false, (Function2<? super Composer, ? super Integer, Unit>) null, (Shape) null, (ChipColors) null, (ChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer, 54, PointerIconCompat.TYPE_GRAB);
                    composer.endReplaceGroup();
                    composer2 = composer;
                } else if (z) {
                    composer.startReplaceGroup(-2004462637);
                    ComposerKt.sourceInformation(composer, "184@7916L2,183@7858L200");
                    composer.startReplaceGroup(73889809);
                    ComposerKt.sourceInformation(composer, "CC(remember):MealCard.kt#9igjgp");
                    objRememberedValue = composer.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        obj = new Function0() { // from class: com.foodrankchallenge.ui.components.MealCardKt$MealCard$1$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composer.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue;
                    }
                    composer.endReplaceGroup();
                    ChipKt.SuggestionChip((Function0<Unit>) obj, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$MealCardKt.INSTANCE.m7148getLambda2$app_debug(), (Modifier) null, false, (Function2<? super Composer, ? super Integer, Unit>) null, (Shape) null, (ChipColors) null, (ChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer, 54, PointerIconCompat.TYPE_GRAB);
                    composer.endReplaceGroup();
                    composer2 = composer;
                } else {
                    composer.startReplaceGroup(-2004169563);
                    ComposerKt.sourceInformation(composer, "193@8461L11,192@8376L147,189@8147L406");
                    composer2 = composer;
                    ChipKt.AssistChip(function5, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$MealCardKt.INSTANCE.m7149getLambda3$app_debug(), (Modifier) null, false, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Shape) null, AssistChipDefaults.INSTANCE.m1807assistChipColorsoq7We08(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, AssistChipDefaults.$stable << 24, 254), (ChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer2, 48, 0, 1916);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer);
                r12.endNode();
                ComposerKt.sourceInformationMarkerEnd(r12);
                ComposerKt.sourceInformationMarkerEnd(r12);
                ComposerKt.sourceInformationMarkerEnd(r12);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                r72.endNode();
                ComposerKt.sourceInformationMarkerEnd(r72);
                ComposerKt.sourceInformationMarkerEnd(r72);
                ComposerKt.sourceInformationMarkerEnd(r72);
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
            measurePolicy = measurePolicyColumnMeasurePolicy2;
            composerM3677constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
            composerM3677constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash3);
            Updater.m3684setimpl(composerM3677constructorimpl7, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i23 = (i8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i110 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -994472080, "C80@3144L2341,160@6836L30,161@6883L19,162@6919L30,164@6967L1652:MealCard.kt#kpx51u");
            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap8 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i111 = ((((390 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3677constructorimpl.getInserting()) {
            }
            composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash8);
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            int i112 = (i111 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i113 = ((390 >> 6) & 112) | 6;
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2008883639, "C110@4652L28,112@4702L628:MealCard.kt#kpx51u");
            composer.startReplaceGroup(73743427);
            ComposerKt.sourceInformation(composer, "85@3408L32");
            if (function4 != null) {
                Modifier.Companion companion4 = Modifier.INSTANCE;
                composer.startReplaceGroup(73745583);
                ComposerKt.sourceInformation(composer, "CC(remember):MealCard.kt#9igjgp");
                zChanged = composer.changed(function4) | composer.changedInstance(meal);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChanged) {
                }
                obj3 = new Function0() { // from class: com.foodrankchallenge.ui.components.MealCardKt$MealCard$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MealCardKt.AnonymousClass1.invoke$lambda$13$lambda$12$lambda$5$lambda$3$lambda$2(function4, meal);
                    }
                };
                composer.updateRememberedValue(obj3);
                composer.endReplaceGroup();
                companionM272clickableXHw0xAI$default = ClickableKt.m272clickableXHw0xAI$default(companion4, false, null, null, (Function0) obj3, 7, null);
            } else {
                companionM272clickableXHw0xAI$default = Modifier.INSTANCE;
            }
            composer.endReplaceGroup();
            if (meal.getAuthorPhotoUrl() != null) {
                composer.startReplaceGroup(-2008743768);
                ComposerKt.sourceInformation(composer, "88@3535L315");
                SingletonAsyncImageKt.m7034AsyncImagegl8XCv8(meal.getAuthorPhotoUrl(), null, ClipKt.clip(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()).then(companionM272clickableXHw0xAI$default), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composer, 1572912, 0, 4024);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-2008365661);
                ComposerKt.sourceInformation(composer, "98@4099L11,99@4154L454,95@3904L704");
                SurfaceKt.m2567SurfaceT9BRK9s(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(36)).then(companionM272clickableXHw0xAI$default), RoundedCornerShapeKt.getCircleShape(), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(992796039, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.components.MealCardKt$MealCard$1$1$2$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:30:0x014c  */
                    public final void invoke(Composer composer3, int i114) {
                        String upperCase;
                        ComposerKt.sourceInformation(composer3, "C100@4184L398:MealCard.kt#kpx51u");
                        if ((i114 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(992796039, i114, -1, "com.foodrankchallenge.ui.components.MealCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MealCard.kt:100)");
                        }
                        Alignment center = Alignment.INSTANCE.getCenter();
                        Meal meal2 = meal;
                        ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap9 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer3, companion5);
                        Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                        int i115 = ((((48 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor8);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM3677constructorimpl8 = Updater.m3677constructorimpl(composer3);
                        Updater.m3684setimpl(composerM3677constructorimpl8, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3684setimpl(composerM3677constructorimpl8, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3677constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                            composerM3677constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                            composerM3677constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash9);
                        }
                        Updater.m3684setimpl(composerM3677constructorimpl8, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                        int i116 = (i115 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        int i117 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1169613233, "C103@4417L10,104@4499L11,101@4259L293:MealCard.kt#kpx51u");
                        Character chFirstOrNull = StringsKt.firstOrNull(meal2.getAuthorName());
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
                        TextKt.m2717Text4IGK_g(upperCase, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getTitleMedium(), composer3, 0, 0, 65530);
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
                }, composer, 54), composer, 12582912, 120);
                composer.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer, 6);
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap9 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default2);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i114 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function3 = constructor2;
                composer.createNode(function3);
            } else {
                function3 = constructor2;
                composer.useNode();
            }
            composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer);
            Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3677constructorimpl2.getInserting()) {
            }
            composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash9);
            Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
            int i115 = (i114 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
            int i116 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 1647422808, "C115@4875L10,113@4767L218,120@5182L10,121@5254L11,118@5010L298:MealCard.kt#kpx51u");
            TextKt.m2717Text4IGK_g(meal.getAuthorName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
            TextKt.m2717Text4IGK_g(meal.getType().getEmoji() + " " + meal.getType().getDisplayName() + "  ·  " + MealCardKt.formatDate(meal.getCreatedAt()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.startReplaceGroup(73807874);
            ComposerKt.sourceInformation(composer, "126@5408L37");
            if (meal.getEvaluationCount() > 0) {
                MealCardKt.ScoreBadge(meal.getAverageScore(), null, composer, 0, 2);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.startReplaceGroup(-447651391);
            ComposerKt.sourceInformation(composer, "131@5556L29,134@5703L10,135@5772L11,132@5606L216");
            if (!StringsKt.isBlank(meal.getComment())) {
                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer, 6);
                TextKt.m2717Text4IGK_g(meal.getComment(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, 0, 0, 65530);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-447639408);
            ComposerKt.sourceInformation(composer, "140@5919L29,141@5969L831");
            if (!meal.getEatingWithNames().isEmpty()) {
                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(6)), composer, 6);
                Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_5 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion5 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_5, centerVertically5, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap10 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer, companion5);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i117 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor4);
                } else {
                    composer.useNode();
                }
                composerM3677constructorimpl4 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl4, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl4, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3677constructorimpl4.getInserting()) {
                }
                composerM3677constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3677constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash10);
                Updater.m3684setimpl(composerM3677constructorimpl4, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                int i118 = (i117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                int i119 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -2006097421, "C149@6389L11,145@6169L265,153@6600L10,154@6673L11,151@6459L319:MealCard.kt#kpx51u");
                IconKt.m2174Iconww6aTOc(PeopleKt.getPeople(Icons.Filled.INSTANCE), (String) null, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(14)), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary(), composer, 432, 0);
                TextKt.m2717Text4IGK_g("Con " + CollectionsKt.joinToString$default(meal.getEatingWithNames(), ", ", null, null, 0, null, null, 62, null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(10)), composer, 6);
            DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
            SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(10)), composer, 6);
            Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically6, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap11 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default5);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i24 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
            composerM3677constructorimpl3 = Updater.m3677constructorimpl(composer);
            Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3677constructorimpl3.getInserting()) {
            }
            composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash11);
            Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
            int i25 = (i24 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
            int i26 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -2005045312, "C171@7328L10,172@7396L11,169@7205L241:MealCard.kt#kpx51u");
            TextKt.m2717Text4IGK_g(meal.getEvaluationCount() + " evaluaciones", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
            if (Intrinsics.areEqual(meal.getAuthorId(), str)) {
                composer.startReplaceGroup(-2004755339);
                ComposerKt.sourceInformation(composer, "178@7621L2,177@7563L198");
                composer.startReplaceGroup(73880369);
                ComposerKt.sourceInformation(composer, "CC(remember):MealCard.kt#9igjgp");
                objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function0() { // from class: com.foodrankchallenge.ui.components.MealCardKt$MealCard$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composer.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue2;
                }
                composer.endReplaceGroup();
                ChipKt.SuggestionChip((Function0<Unit>) obj2, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$MealCardKt.INSTANCE.m7147getLambda1$app_debug(), (Modifier) null, false, (Function2<? super Composer, ? super Integer, Unit>) null, (Shape) null, (ChipColors) null, (ChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer, 54, PointerIconCompat.TYPE_GRAB);
                composer.endReplaceGroup();
                composer2 = composer;
            } else if (z) {
                composer.startReplaceGroup(-2004462637);
                ComposerKt.sourceInformation(composer, "184@7916L2,183@7858L200");
                composer.startReplaceGroup(73889809);
                ComposerKt.sourceInformation(composer, "CC(remember):MealCard.kt#9igjgp");
                objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function0() { // from class: com.foodrankchallenge.ui.components.MealCardKt$MealCard$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composer.endReplaceGroup();
                ChipKt.SuggestionChip((Function0<Unit>) obj, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$MealCardKt.INSTANCE.m7148getLambda2$app_debug(), (Modifier) null, false, (Function2<? super Composer, ? super Integer, Unit>) null, (Shape) null, (ChipColors) null, (ChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer, 54, PointerIconCompat.TYPE_GRAB);
                composer.endReplaceGroup();
                composer2 = composer;
            } else {
                composer.startReplaceGroup(-2004169563);
                ComposerKt.sourceInformation(composer, "193@8461L11,192@8376L147,189@8147L406");
                composer2 = composer;
                ChipKt.AssistChip(function5, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$MealCardKt.INSTANCE.m7149getLambda3$app_debug(), (Modifier) null, false, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Shape) null, AssistChipDefaults.INSTANCE.m1807assistChipColorsoq7We08(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, AssistChipDefaults.$stable << 24, 254), (ChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer2, 48, 0, 1916);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            r12.endNode();
            ComposerKt.sourceInformationMarkerEnd(r12);
            ComposerKt.sourceInformationMarkerEnd(r12);
            ComposerKt.sourceInformationMarkerEnd(r12);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            r72.endNode();
            ComposerKt.sourceInformationMarkerEnd(r72);
            ComposerKt.sourceInformationMarkerEnd(r72);
            ComposerKt.sourceInformationMarkerEnd(r72);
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

    public static final void MealCard(final Meal meal, final String currentUserId, final boolean z, final Function0<Unit> onClick, Function0<Unit> function0, Function1<? super String, Unit> function1, Modifier modifier, Composer composer, final int i, final int i2) {
        Function0<Unit> function2;
        Function1<? super String, Unit> function3;
        Modifier modifier2;
        Function0<Unit> function4;
        Function1<? super String, Unit> function5;
        Modifier modifier3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(meal, "meal");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-103077498);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MealCard)P(2!2,5,6,4)45@1603L38,46@1648L7001,37@1341L7308:MealCard.kt#kpx51u");
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 |= 6;
        } else if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(meal) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(currentUserId) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClick) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 != 0) {
            i3 |= 24576;
            function2 = function0;
        } else if ((i & 24576) == 0) {
            function2 = function0;
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 16384 : 8192;
        } else {
            function2 = function0;
        }
        int i5 = i2 & 32;
        if (i5 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function3 = function1;
        } else if ((196608 & i) == 0) {
            function3 = function1;
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
        } else {
            function3 = function1;
        }
        int i6 = i2 & 64;
        if (i6 != 0) {
            i3 |= 1572864;
            modifier2 = modifier;
        } else if ((1572864 & i) == 0) {
            modifier2 = modifier;
            i3 |= composerStartRestartGroup.changed(modifier2) ? 1048576 : 524288;
        } else {
            modifier2 = modifier;
        }
        int i7 = i3;
        if ((599187 & i7) == 599186 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            function4 = function2;
            function5 = function3;
            modifier3 = modifier2;
            composer2 = composerStartRestartGroup;
        } else {
            function4 = i4 != 0 ? null : function2;
            function5 = i5 != 0 ? null : function3;
            Modifier modifier4 = i6 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-103077498, i7, -1, "com.foodrankchallenge.ui.components.MealCard (MealCard.kt:36)");
            }
            modifier3 = modifier4;
            composer2 = composerStartRestartGroup;
            CardKt.Card(ClickableKt.m275combinedClickablecJG_KMw(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), (47 & 1) != 0, (47 & 2) != 0 ? null : null, (47 & 4) != 0 ? null : null, (47 & 8) != 0 ? null : null, (47 & 16) != 0 ? null : function4, (47 & 32) != 0 ? null : null, onClick), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(16)), null, CardDefaults.INSTANCE.m1854cardElevationaqJV_2Y(Dp.m6666constructorimpl(2), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (CardDefaults.$stable << 18) | 6, 62), null, ComposableLambdaKt.rememberComposableLambda(-1015703048, true, new AnonymousClass1(meal, function5, currentUserId, z, onClick), composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 20);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function6 = function4;
            final Function1<? super String, Unit> function7 = function5;
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.components.MealCardKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MealCardKt.MealCard$lambda$0(meal, currentUserId, z, onClick, function6, function7, modifier5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MealCard$lambda$0(Meal meal, String str, boolean z, Function0 function0, Function0 function1, Function1 function2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        MealCard(meal, str, z, function0, function1, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void ScoreBadge(final double d, Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        long scoreAverage;
        Modifier modifier3;
        Composer composerStartRestartGroup = composer.startRestartGroup(752748608);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ScoreBadge)P(1)216@9014L286,212@8905L395:MealCard.kt#kpx51u");
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 |= 6;
        } else if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(d) ? 4 : 2;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
            modifier2 = modifier;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i5 = i3;
        if ((i5 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(752748608, i5, -1, "com.foodrankchallenge.ui.components.ScoreBadge (MealCard.kt:205)");
            }
            if (d >= 9.0d) {
                scoreAverage = ColorKt.getScoreExcellent();
            } else if (d >= 7.0d) {
                scoreAverage = ColorKt.getScoreGood();
            } else {
                scoreAverage = d >= 5.0d ? ColorKt.getScoreAverage() : ColorKt.getScorePoor();
            }
            SurfaceKt.m2567SurfaceT9BRK9s(companion, RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(10)), scoreAverage, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1641145669, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.components.MealCardKt.ScoreBadge.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i6) {
                    ComposerKt.sourceInformation(composer2, "C219@9113L10,217@9024L270:MealCard.kt#kpx51u");
                    if ((i6 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1641145669, i6, -1, "com.foodrankchallenge.ui.components.ScoreBadge.<anonymous> (MealCard.kt:217)");
                    }
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    TextStyle titleMedium = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium();
                    TextKt.m2717Text4IGK_g(str, PaddingKt.m685paddingVpY3zN4(Modifier.INSTANCE, Dp.m6666constructorimpl(12), Dp.m6666constructorimpl(5)), ColorKt.getDarkBg1(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, titleMedium, composer2, 197040, 0, 65496);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i5 >> 3) & 14) | 12582912, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = companion;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.components.MealCardKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MealCardKt.ScoreBadge$lambda$1(d, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScoreBadge$lambda$1(double d, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ScoreBadge(d, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatDate(Date date) {
        String str = new SimpleDateFormat("dd MMM", new Locale("es")).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
