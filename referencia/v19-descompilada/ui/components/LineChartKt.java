package com.foodrankchallenge.ui.components;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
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
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.google.firebase.messaging.Constants;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LineChart.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ak\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aH\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\f2\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00010\u0019¢\u0006\u0002\b\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00152\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u001f¨\u0006 "}, d2 = {"LineChart", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lcom/foodrankchallenge/ui/components/LineChartData;", "modifier", "Landroidx/compose/ui/Modifier;", "minValue", "", "maxValue", "gridLines", "", "strokeWidth", "Landroidx/compose/ui/unit/Dp;", "dotRadius", "showDots", "", "showLabels", "LineChart-qKj4JfE", "(Lcom/foodrankchallenge/ui/components/LineChartData;Landroidx/compose/ui/Modifier;Ljava/lang/Float;Ljava/lang/Float;IFFZZLandroidx/compose/runtime/Composer;II)V", "ChartCard", "title", "", "subtitle", "height", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "ChartCard-hGBTI10", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "EmptyChartPlaceholder", "message", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LineChartKt {
    /* JADX INFO: renamed from: ChartCard-hGBTI10, reason: not valid java name */
    public static final void m7157ChartCardhGBTI10(final String title, String str, Modifier modifier, float f, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        String str2;
        Modifier modifier2;
        float f2;
        String str3;
        Modifier modifier3;
        float f3;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(1772640994);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ChartCard)P(4,3,2,1:c#ui.unit.Dp)189@6892L605,186@6794L703:LineChart.kt#kpx51u");
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 |= 6;
        } else if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(title) ? 4 : 2;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
            str2 = str;
        } else if ((i & 48) == 0) {
            str2 = str;
            i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
            modifier2 = modifier;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
            f2 = f;
        } else if ((i & 3072) == 0) {
            f2 = f;
            i3 |= composerStartRestartGroup.changed(f2) ? 2048 : 1024;
        } else {
            f2 = f;
        }
        if ((i2 & 16) != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            f3 = f2;
            str3 = str2;
        } else {
            final String str4 = i4 != 0 ? "" : str2;
            Modifier.Companion companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
            final float fM6666constructorimpl = i6 != 0 ? Dp.m6666constructorimpl(180) : f2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1772640994, i3, -1, "com.foodrankchallenge.ui.components.ChartCard (LineChart.kt:185)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), RoundedCornerShapeKt.m967RoundedCornerShape0680j_4(Dp.m6666constructorimpl(16)), null, null, null, ComposableLambdaKt.rememberComposableLambda(-269501008, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.components.LineChartKt$ChartCard$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope Card, Composer composer2, int i7) {
                    Function0<ComposeUiNode> function0;
                    Composer composer3;
                    Intrinsics.checkNotNullParameter(Card, "$this$Card");
                    ComposerKt.sourceInformation(composer2, "C190@6902L589:LineChart.kt#kpx51u");
                    if ((i7 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-269501008, i7, -1, "com.foodrankchallenge.ui.components.ChartCard.<anonymous> (LineChart.kt:190)");
                    }
                    Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                    float f4 = fM6666constructorimpl;
                    String str5 = title;
                    String str6 = str4;
                    Function2<Composer, Integer, Unit> function2 = content;
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM684padding3ABfNKs);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i8 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
                    Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = (i8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i10 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1056940799, "C194@7043L344,201@7400L81:LineChart.kt#kpx51u");
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion2);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i11 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
                    int i13 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -884224601, "C195@7102L10,195@7068L87:LineChart.kt#kpx51u");
                    TextKt.m2717Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                    composer2.startReplaceGroup(-1829635468);
                    ComposerKt.sourceInformation(composer2, "197@7258L10,198@7326L11,197@7221L134");
                    if (!StringsKt.isBlank(str6)) {
                        composer3 = composer2;
                        TextKt.m2717Text4IGK_g(str6, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer3, 0, 0, 65530);
                    } else {
                        composer3 = composer2;
                    }
                    composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierM715height3ABfNKs = SizeKt.m715height3ABfNKs(Modifier.INSTANCE, f4);
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM715height3ABfNKs);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int i14 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
                    Updater.m3684setimpl(composerM3677constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM3677constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3677constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i15 = (i14 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i16 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -883846897, "C202@7458L9:LineChart.kt#kpx51u");
                    function2.invoke(composer2, 0);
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
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str3 = str4;
            modifier3 = companion;
            f3 = fM6666constructorimpl;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str5 = str3;
            final Modifier modifier4 = modifier3;
            final float f4 = f3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.components.LineChartKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LineChartKt.ChartCard_hGBTI10$lambda$10(title, str5, modifier4, f4, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChartCard_hGBTI10$lambda$10(String str, String str2, Modifier modifier, float f, Function2 function2, int i, int i2, Composer composer, int i3) {
        m7157ChartCardhGBTI10(str, str2, modifier, f, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:55:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:56:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:59:0x022d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0240  */
    /* JADX WARN: Code duplicated, block: B:63:0x0243  */
    /* JADX WARN: Code duplicated, block: B:67:0x0372  */
    public static final void EmptyChartPlaceholder(final String message, Modifier modifier, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        int currentCompositeKeyHash;
        CompositionLocalMap currentCompositionLocalMap;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Composer composerM3677constructorimpl;
        CompositionLocalMap compositionLocalMap;
        Composer composer2;
        Intrinsics.checkNotNullParameter(message, "message");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1700400804);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EmptyChartPlaceholder)210@7593L394:LineChart.kt#kpx51u");
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 |= 6;
        } else if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(message) ? 4 : 2;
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
            composer2 = composerStartRestartGroup;
        } else {
            Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1700400804, i5, -1, "com.foodrankchallenge.ui.components.EmptyChartPlaceholder (LineChart.kt:209)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl2.getInserting()) {
                function1 = function0;
            } else {
                function1 = function0;
                if (!Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = (i6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i8 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1074085100, "C211@7679L302:LineChart.kt#kpx51u");
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i9 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function2 = constructor;
                    composerStartRestartGroup.createNode(function2);
                } else {
                    function2 = constructor;
                    composerStartRestartGroup.useNode();
                }
                composerM3677constructorimpl = Updater.m3677constructorimpl(composerStartRestartGroup);
                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl.getInserting()) {
                    compositionLocalMap = currentCompositionLocalMap;
                } else {
                    compositionLocalMap = currentCompositionLocalMap;
                    if (!Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i10 = (i9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i11 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1453900984, "C212@7752L28,213@7793L40,214@7882L10,215@7942L11,214@7846L125:LineChart.kt#kpx51u");
                    TextKt.m2717Text4IGK_g("📊", (Modifier) null, 0L, TextUnitKt.getSp(32), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3078, 0, 131062);
                    SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composerStartRestartGroup, 6);
                    Modifier modifier4 = modifier3;
                    composer2 = composerStartRestartGroup;
                    TextKt.m2717Text4IGK_g(message, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, i5 & 14, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier4;
                }
                composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = (i9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i13 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1453900984, "C212@7752L28,213@7793L40,214@7882L10,215@7942L11,214@7846L125:LineChart.kt#kpx51u");
                TextKt.m2717Text4IGK_g("📊", (Modifier) null, 0L, TextUnitKt.getSp(32), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3078, 0, 131062);
                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composerStartRestartGroup, 6);
                Modifier modifier5 = modifier3;
                composer2 = composerStartRestartGroup;
                TextKt.m2717Text4IGK_g(message, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, i5 & 14, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier5;
            }
            composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash);
            Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = (i6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i15 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1074085100, "C211@7679L302:LineChart.kt#kpx51u");
            Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally2, composerStartRestartGroup, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i16 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function2 = constructor;
                composerStartRestartGroup.createNode(function2);
            } else {
                function2 = constructor;
                composerStartRestartGroup.useNode();
            }
            composerM3677constructorimpl = Updater.m3677constructorimpl(composerStartRestartGroup);
            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl.getInserting()) {
                compositionLocalMap = currentCompositionLocalMap;
                if (!Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = (i16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i18 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1453900984, "C212@7752L28,213@7793L40,214@7882L10,215@7942L11,214@7846L125:LineChart.kt#kpx51u");
                TextKt.m2717Text4IGK_g("📊", (Modifier) null, 0L, TextUnitKt.getSp(32), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3078, 0, 131062);
                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composerStartRestartGroup, 6);
                Modifier modifier6 = modifier3;
                composer2 = composerStartRestartGroup;
                TextKt.m2717Text4IGK_g(message, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, i5 & 14, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier6;
            } else {
                compositionLocalMap = currentCompositionLocalMap;
            }
            composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash3);
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i19 = (i16 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i110 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1453900984, "C212@7752L28,213@7793L40,214@7882L10,215@7942L11,214@7846L125:LineChart.kt#kpx51u");
            TextKt.m2717Text4IGK_g("📊", (Modifier) null, 0L, TextUnitKt.getSp(32), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3078, 0, 131062);
            SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composerStartRestartGroup, 6);
            Modifier modifier7 = modifier3;
            composer2 = composerStartRestartGroup;
            TextKt.m2717Text4IGK_g(message, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, i5 & 14, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier7;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.components.LineChartKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LineChartKt.EmptyChartPlaceholder$lambda$13(message, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyChartPlaceholder$lambda$13(String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        EmptyChartPlaceholder(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:169:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:172:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:173:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:176:0x0409  */
    /* JADX WARN: Code duplicated, block: B:177:0x040b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0415  */
    /* JADX WARN: Code duplicated, block: B:181:0x0417  */
    /* JADX WARN: Code duplicated, block: B:184:0x0421  */
    /* JADX WARN: Code duplicated, block: B:185:0x0423  */
    /* JADX WARN: Code duplicated, block: B:192:0x045f  */
    /* JADX WARN: Code duplicated, block: B:199:0x054d  */
    /* JADX WARN: Code duplicated, block: B:202:0x0559  */
    /* JADX WARN: Code duplicated, block: B:203:0x055f  */
    /* JADX WARN: Code duplicated, block: B:214:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:215:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:217:0x0602  */
    /* JADX WARN: Code duplicated, block: B:218:0x0606  */
    /* JADX WARN: Code duplicated, block: B:224:0x063b  */
    /* JADX WARN: Code duplicated, block: B:228:0x066d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0675  */
    /* JADX WARN: Code duplicated, block: B:233:0x068c  */
    /* JADX WARN: Code duplicated, block: B:234:0x0690  */
    /* JADX WARN: Code duplicated, block: B:237:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:238:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:241:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:242:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:248:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:250:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:251:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:256:0x0762  */
    /* JADX WARN: Code duplicated, block: B:261:0x07b9  */
    /* JADX INFO: renamed from: LineChart-qKj4JfE, reason: not valid java name */
    public static final void m7158LineChartqKj4JfE(final LineChartData data, Modifier modifier, Float f, Float f2, int i, float f3, float f4, boolean z, boolean z2, Composer composer, final int i2, final int i3) {
        int i4;
        float f5;
        float f6;
        Float f7;
        Float f8;
        int i5;
        float fM6666constructorimpl;
        float fM6666constructorimpl2;
        boolean z3;
        boolean z4;
        Function0<ComposeUiNode> function0;
        CompositionLocalMap compositionLocalMap;
        MeasurePolicy measurePolicy;
        Modifier modifier2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        Object objRememberedValue;
        int size;
        Alignment.Vertical top;
        int currentCompositeKeyHash;
        Modifier modifierMaterializeModifier;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer composerM3677constructorimpl;
        RowScopeInstance rowScopeInstance;
        int iCoerceAtLeast;
        List list;
        Integer num;
        List listDistinct;
        int i6;
        List list2;
        int i7;
        int iIntValue;
        int i8;
        int iIntValue2;
        int i9;
        List<String> labels;
        boolean z11;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1612565756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LineChart)P(!1,5,4,3,2,8:c#ui.unit.Dp,1:c#ui.unit.Dp)48@1615L11,49@1692L11,53@1848L10,55@1875L4738:LineChart.kt#kpx51u");
        int i10 = i2;
        if ((i3 & 1) != 0) {
            i10 |= 6;
        } else if ((i2 & 6) == 0) {
            i10 |= composerStartRestartGroup.changedInstance(data) ? 4 : 2;
        }
        int i11 = i3 & 2;
        if (i11 != 0) {
            i10 |= 48;
        } else if ((i2 & 48) == 0) {
            i10 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i12 = i3 & 4;
        if (i12 != 0) {
            i10 |= 384;
        } else if ((i2 & 384) == 0) {
            i10 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        int i13 = i3 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i10 |= composerStartRestartGroup.changed(f2) ? 2048 : 1024;
        }
        int i14 = i3 & 16;
        if (i14 != 0) {
            i10 |= 24576;
            i4 = i;
        } else if ((i2 & 24576) == 0) {
            i4 = i;
            i10 |= composerStartRestartGroup.changed(i4) ? 16384 : 8192;
        } else {
            i4 = i;
        }
        int i15 = i3 & 32;
        if (i15 != 0) {
            i10 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            f5 = f3;
        } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            f5 = f3;
            i10 |= composerStartRestartGroup.changed(f5) ? 131072 : 65536;
        } else {
            f5 = f3;
        }
        int i16 = i3 & 64;
        if (i16 != 0) {
            i10 |= 1572864;
            f6 = f4;
        } else if ((i2 & 1572864) == 0) {
            f6 = f4;
            i10 |= composerStartRestartGroup.changed(f6) ? 1048576 : 524288;
        } else {
            f6 = f4;
        }
        int i17 = i3 & 128;
        if (i17 != 0) {
            i10 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            i10 |= composerStartRestartGroup.changed(z) ? 8388608 : 4194304;
        }
        int i18 = i3 & 256;
        if (i18 != 0) {
            i10 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            i10 |= composerStartRestartGroup.changed(z2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((i10 & 38347923) == 38347922 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
            f7 = f;
            f8 = f2;
            z3 = z;
            z4 = z2;
            fM6666constructorimpl2 = f6;
            i5 = i4;
            fM6666constructorimpl = f5;
            composerStartRestartGroup = composerStartRestartGroup;
        } else {
            Modifier modifier3 = i11 != 0 ? Modifier.INSTANCE : modifier;
            f7 = i12 != 0 ? null : f;
            f8 = i13 != 0 ? null : f2;
            i5 = i14 != 0 ? 4 : i4;
            fM6666constructorimpl = i15 != 0 ? Dp.m6666constructorimpl((float) 2.5d) : f5;
            fM6666constructorimpl2 = i16 != 0 ? Dp.m6666constructorimpl(4) : f6;
            z3 = i17 != 0 ? true : z;
            z4 = i18 != 0 ? true : z2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1612565756, i10, -1, "com.foodrankchallenge.ui.components.LineChart (LineChart.kt:41)");
            }
            if (data.getValues().isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier4 = modifier3;
                    final Float f9 = f7;
                    final Float f10 = f8;
                    final int i19 = i5;
                    final float f11 = fM6666constructorimpl;
                    final float f12 = fM6666constructorimpl2;
                    final boolean z12 = z3;
                    final boolean z13 = z4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.components.LineChartKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return LineChartKt.LineChart_qKj4JfE$lambda$0(data, modifier4, f9, f10, i19, f11, f12, z12, z13, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            int i20 = i10;
            Modifier modifier5 = modifier3;
            final float fFloatValue = f7 != null ? f7.floatValue() : CollectionsKt.minOrThrow((Iterable<Double>) data.getValues()) * 0.95f;
            final float fCoerceAtLeast = RangesKt.coerceAtLeast((f8 != null ? f8.floatValue() : RangesKt.coerceAtLeast(CollectionsKt.maxOrThrow((Iterable<Double>) data.getValues()) * 1.05f, 1.0f + fFloatValue)) - fFloatValue, 0.1f);
            long onSurface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurface();
            final long jM4182copywmQWz5c = Color.m4182copywmQWz5c(onSurface, (14 & 1) != 0 ? Color.m4186getAlphaimpl(onSurface) : 0.08f, (14 & 2) != 0 ? Color.m4190getRedimpl(onSurface) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(onSurface) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(onSurface) : 0.0f);
            long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant();
            final long jM7154getColor0d7_KjU = data.m7154getColor0d7_KjU();
            long jM7154getColor0d7_KjU2 = data.m7154getColor0d7_KjU();
            final long jM4182copywmQWz5c2 = Color.m4182copywmQWz5c(jM7154getColor0d7_KjU2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM7154getColor0d7_KjU2) : data.getFillAlpha(), (14 & 2) != 0 ? Color.m4190getRedimpl(jM7154getColor0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM7154getColor0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM7154getColor0d7_KjU2) : 0.0f);
            TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelSmall();
            int i21 = (i20 >> 3) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, ((i21 >> 3) & 14) | ((i21 >> 3) & 112));
            int i22 = (i21 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier5);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i23 = ((i22 << 6) & 896) | 6;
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
            Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl2.getInserting()) {
                compositionLocalMap = currentCompositionLocalMap;
                measurePolicy = measurePolicyColumnMeasurePolicy;
            } else {
                compositionLocalMap = currentCompositionLocalMap;
                measurePolicy = measurePolicyColumnMeasurePolicy;
                if (!Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i24 = (i23 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                int i25 = ((i21 >> 6) & 112) | 6;
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 363014276, "C60@2023L3066,56@1913L3176:LineChart.kt#kpx51u");
                modifier2 = modifier5;
                Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                composerStartRestartGroup.startReplaceGroup(1258638019);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LineChart.kt#9igjgp");
                if ((i20 & 234881024) == 67108864) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean zChangedInstance = z5 | composerStartRestartGroup.changedInstance(data);
                if ((i20 & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zChanged = z6 | zChangedInstance | composerStartRestartGroup.changed(jM4182copywmQWz5c) | composerStartRestartGroup.changed(fFloatValue) | composerStartRestartGroup.changed(fCoerceAtLeast) | composerStartRestartGroup.changed(jM4182copywmQWz5c2) | composerStartRestartGroup.changed(jM7154getColor0d7_KjU);
                if ((i20 & 458752) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z14 = zChanged | z7;
                if ((i20 & 29360128) == 8388608) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z15 = z14 | z8;
                if ((i20 & 3670016) == 1048576) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z15 | z9;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z10 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final boolean z16 = z4;
                    final int i26 = i5;
                    final float f13 = fM6666constructorimpl;
                    final boolean z17 = z3;
                    final float f14 = fM6666constructorimpl2;
                    objRememberedValue = new Function1() { // from class: com.foodrankchallenge.ui.components.LineChartKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LineChartKt.LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2(z16, data, i26, jM4182copywmQWz5c, jM7154getColor0d7_KjU, f13, z17, f14, fFloatValue, fCoerceAtLeast, jM4182copywmQWz5c2, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                r2.endReplaceGroup();
                CanvasKt.Canvas(modifierWeight$default, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(1258735668);
                ComposerKt.sourceInformation(composerStartRestartGroup, "143@5219L1378");
                if (z4 && (!data.getLabels().isEmpty())) {
                    size = data.getValues().size();
                    Modifier modifierM686paddingVpY3zN4$default = PaddingKt.m686paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(4), 0.0f, 2, null);
                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    top = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, top, composerStartRestartGroup, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingVpY3zN4$default);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i27 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        function1 = constructor;
                        composerStartRestartGroup.createNode(function1);
                    } else {
                        function1 = constructor;
                        composerStartRestartGroup.useNode();
                    }
                    composerM3677constructorimpl = Updater.m3677constructorimpl(composerStartRestartGroup);
                    Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    int i28 = (i27 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i29 = ((54 >> 6) & 112) | 6;
                    rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -165991716, "C:LineChart.kt#kpx51u");
                    if (size <= 7) {
                        iCoerceAtLeast = 1;
                    } else if (size <= 14) {
                        iCoerceAtLeast = 2;
                    } else {
                        iCoerceAtLeast = RangesKt.coerceAtLeast(size / 5, 1);
                    }
                    list = CollectionsKt.toList(RangesKt.step(RangesKt.until(0, size), iCoerceAtLeast));
                    num = (Integer) CollectionsKt.lastOrNull(list);
                    int i30 = size - 1;
                    if (num != null || num.intValue() != i30) {
                        list = CollectionsKt.plus((Collection<? extends Integer>) list, Integer.valueOf(size - 1));
                    }
                    listDistinct = CollectionsKt.distinct(list);
                    i6 = size;
                    composerStartRestartGroup.startReplaceGroup(-1529361554);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*163@6163L216");
                    list2 = listDistinct;
                    i7 = 0;
                    for (Object obj : list2) {
                        int i31 = i7 + 1;
                        if (i7 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        int i32 = size;
                        iIntValue = ((Number) obj).intValue();
                        i8 = i7;
                        List list3 = list2;
                        if (i8 == 0) {
                            iIntValue2 = iIntValue;
                        } else {
                            iIntValue2 = iIntValue - ((Number) listDistinct.get(i8 - 1)).intValue();
                        }
                        Alignment.Vertical vertical = top;
                        if (i8 == CollectionsKt.getLastIndex(listDistinct)) {
                            i9 = (i6 - 1) - iIntValue;
                        } else {
                            i9 = 0;
                        }
                        int i33 = i6;
                        composerStartRestartGroup.startReplaceGroup(-1529355144);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "162@6075L67");
                        if (i8 > 0) {
                            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, RangesKt.coerceAtLeast(iIntValue2, 0.001f), false, 2, null), composerStartRestartGroup, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        labels = data.getLabels();
                        if (iIntValue >= 0 || iIntValue >= labels.size()) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (z11) {
                            str = labels.get(iIntValue);
                        } else {
                            str = "";
                        }
                        TextKt.m2717Text4IGK_g(str, (Modifier) null, onSurfaceVariant, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, composerStartRestartGroup, 0, 3072, 57338);
                        composerStartRestartGroup.startReplaceGroup(-1529344243);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "170@6475L68");
                        if (i8 != CollectionsKt.getLastIndex(listDistinct) && i9 > 0) {
                            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, RangesKt.coerceAtLeast(i9, 0.001f), false, 2, null), composerStartRestartGroup, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i7 = i31;
                        size = i32;
                        modifierMaterializeModifier = modifierMaterializeModifier;
                        list2 = list3;
                        top = vertical;
                        i6 = i33;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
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
            composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash);
            Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i210 = (i23 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            int i211 = ((i21 >> 6) & 112) | 6;
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 363014276, "C60@2023L3066,56@1913L3176:LineChart.kt#kpx51u");
            modifier2 = modifier5;
            Modifier modifierWeight$default2 = ColumnScope.weight$default(columnScopeInstance2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
            composerStartRestartGroup.startReplaceGroup(1258638019);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LineChart.kt#9igjgp");
            if ((i20 & 234881024) == 67108864) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean zChangedInstance2 = z5 | composerStartRestartGroup.changedInstance(data);
            if ((i20 & 57344) == 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean zChanged2 = z6 | zChangedInstance2 | composerStartRestartGroup.changed(jM4182copywmQWz5c) | composerStartRestartGroup.changed(fFloatValue) | composerStartRestartGroup.changed(fCoerceAtLeast) | composerStartRestartGroup.changed(jM4182copywmQWz5c2) | composerStartRestartGroup.changed(jM7154getColor0d7_KjU);
            if ((i20 & 458752) == 131072) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z18 = zChanged2 | z7;
            if ((i20 & 29360128) == 8388608) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z19 = z18 | z8;
            if ((i20 & 3670016) == 1048576) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z19 | z9;
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z10) {
                final boolean z110 = z4;
                final int i212 = i5;
                final float f15 = fM6666constructorimpl;
                final boolean z111 = z3;
                final float f16 = fM6666constructorimpl2;
                objRememberedValue = new Function1() { // from class: com.foodrankchallenge.ui.components.LineChartKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LineChartKt.LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2(z110, data, i212, jM4182copywmQWz5c, jM7154getColor0d7_KjU, f15, z111, f16, fFloatValue, fCoerceAtLeast, jM4182copywmQWz5c2, (DrawScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                final boolean z112 = z4;
                final int i213 = i5;
                final float f17 = fM6666constructorimpl;
                final boolean z113 = z3;
                final float f18 = fM6666constructorimpl2;
                objRememberedValue = new Function1() { // from class: com.foodrankchallenge.ui.components.LineChartKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LineChartKt.LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2(z112, data, i213, jM4182copywmQWz5c, jM7154getColor0d7_KjU, f17, z113, f18, fFloatValue, fCoerceAtLeast, jM4182copywmQWz5c2, (DrawScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            r2.endReplaceGroup();
            CanvasKt.Canvas(modifierWeight$default2, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1258735668);
            ComposerKt.sourceInformation(composerStartRestartGroup, "143@5219L1378");
            if (z4) {
                size = data.getValues().size();
                Modifier modifierM686paddingVpY3zN4$default2 = PaddingKt.m686paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(4), 0.0f, 2, null);
                Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                top = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, top, composerStartRestartGroup, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingVpY3zN4$default2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i214 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function1 = constructor;
                    composerStartRestartGroup.createNode(function1);
                } else {
                    function1 = constructor;
                    composerStartRestartGroup.useNode();
                }
                composerM3677constructorimpl = Updater.m3677constructorimpl(composerStartRestartGroup);
                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3677constructorimpl.getInserting()) {
                }
                composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash3);
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i215 = (i214 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i216 = ((54 >> 6) & 112) | 6;
                rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -165991716, "C:LineChart.kt#kpx51u");
                if (size <= 7) {
                    iCoerceAtLeast = 1;
                } else if (size <= 14) {
                    iCoerceAtLeast = 2;
                } else {
                    iCoerceAtLeast = RangesKt.coerceAtLeast(size / 5, 1);
                }
                list = CollectionsKt.toList(RangesKt.step(RangesKt.until(0, size), iCoerceAtLeast));
                num = (Integer) CollectionsKt.lastOrNull(list);
                int i34 = size - 1;
                if (num != null) {
                    list = CollectionsKt.plus((Collection<? extends Integer>) list, Integer.valueOf(size - 1));
                } else {
                    list = CollectionsKt.plus((Collection<? extends Integer>) list, Integer.valueOf(size - 1));
                }
                listDistinct = CollectionsKt.distinct(list);
                i6 = size;
                composerStartRestartGroup.startReplaceGroup(-1529361554);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*163@6163L216");
                list2 = listDistinct;
                i7 = 0;
                while (r76.hasNext()) {
                    int i35 = i7 + 1;
                    if (i7 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    int i36 = size;
                    iIntValue = ((Number) obj).intValue();
                    i8 = i7;
                    List list4 = list2;
                    if (i8 == 0) {
                        iIntValue2 = iIntValue;
                    } else {
                        iIntValue2 = iIntValue - ((Number) listDistinct.get(i8 - 1)).intValue();
                    }
                    Alignment.Vertical vertical2 = top;
                    if (i8 == CollectionsKt.getLastIndex(listDistinct)) {
                        i9 = (i6 - 1) - iIntValue;
                    } else {
                        i9 = 0;
                    }
                    int i37 = i6;
                    composerStartRestartGroup.startReplaceGroup(-1529355144);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "162@6075L67");
                    if (i8 > 0) {
                        SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, RangesKt.coerceAtLeast(iIntValue2, 0.001f), false, 2, null), composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    labels = data.getLabels();
                    if (iIntValue >= 0) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        str = labels.get(iIntValue);
                    } else {
                        str = "";
                    }
                    TextKt.m2717Text4IGK_g(str, (Modifier) null, onSurfaceVariant, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, composerStartRestartGroup, 0, 3072, 57338);
                    composerStartRestartGroup.startReplaceGroup(-1529344243);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "170@6475L68");
                    if (i8 != CollectionsKt.getLastIndex(listDistinct)) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i7 = i35;
                    size = i36;
                    modifierMaterializeModifier = modifierMaterializeModifier;
                    list2 = list4;
                    top = vertical2;
                    i6 = i37;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Modifier modifier6 = modifier2;
            final Float f19 = f7;
            final Float f20 = f8;
            final int i38 = i5;
            final float f21 = fM6666constructorimpl;
            final float f22 = fM6666constructorimpl2;
            final boolean z20 = z3;
            final boolean z21 = z4;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.components.LineChartKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LineChartKt.LineChart_qKj4JfE$lambda$9(data, modifier6, f19, f20, i38, f21, f22, z20, z21, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LineChart_qKj4JfE$lambda$0(LineChartData lineChartData, Modifier modifier, Float f, Float f2, int i, float f3, float f4, boolean z, boolean z2, int i2, int i3, Composer composer, int i4) {
        m7158LineChartqKj4JfE(lineChartData, modifier, f, f2, i, f3, f4, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2(boolean z, LineChartData lineChartData, int i, long j, long j2, float f, boolean z2, float f2, float f3, float f4, long j3, DrawScope Canvas) throws Throwable {
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        DrawScope drawScope;
        float f13;
        float f14;
        float f15;
        long j4;
        DrawContext drawContext;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f16 = 8.0f;
        float f17 = 8.0f;
        float f18 = (z && (lineChartData.getLabels().isEmpty() ^ true)) ? 24.0f : 8.0f;
        float fM4012getWidthimpl = (Size.m4012getWidthimpl(Canvas.mo4740getSizeNHjbRc()) - 8.0f) - 8.0f;
        float fM4009getHeightimpl = (Size.m4009getHeightimpl(Canvas.mo4740getSizeNHjbRc()) - 8.0f) - f18;
        if (fM4012getWidthimpl <= 0.0f || fM4009getHeightimpl <= 0.0f) {
            return Unit.INSTANCE;
        }
        if (0 <= i) {
            int i2 = 0;
            while (true) {
                float f19 = (f17 + fM4009getHeightimpl) - ((i2 * fM4009getHeightimpl) / i);
                int i3 = i2;
                f5 = fM4012getWidthimpl;
                f6 = fM4009getHeightimpl;
                f7 = f17;
                f8 = f16;
                DrawScope.m4726drawLineNGM6Ib0$default(Canvas, j, OffsetKt.Offset(f16, f19), OffsetKt.Offset(f16 + fM4012getWidthimpl, f19), 1.0f, 0, null, 0.0f, null, 0, 496, null);
                if (i3 == i) {
                    break;
                }
                i2 = i3 + 1;
                fM4012getWidthimpl = f5;
                fM4009getHeightimpl = f6;
                f17 = f7;
                f16 = f8;
            }
        } else {
            f5 = fM4012getWidthimpl;
            f6 = fM4009getHeightimpl;
            f7 = 8.0f;
            f8 = 8.0f;
        }
        int size = lineChartData.getValues().size();
        if (size > 1) {
            Path Path = AndroidPath_androidKt.Path();
            float f20 = f5;
            float f21 = f8;
            float f22 = f6;
            float f23 = f7;
            Path.moveTo(LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf(f21, size, f20, 0), f22 + f23);
            Path.lineTo(LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf(f21, size, f20, 0), LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf(f23, f22, f3, f4, lineChartData.getValues().get(0).floatValue()));
            int i4 = 1;
            while (i4 < size) {
                float fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf = LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf(f21, size, f20, i4 - 1);
                float fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf = LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf(f23, f22, f3, f4, lineChartData.getValues().get(i4 - 1).floatValue());
                float fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf2 = LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf(f21, size, f20, i4);
                float fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf2 = LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf(f23, f22, f3, f4, lineChartData.getValues().get(i4).floatValue());
                float f24 = (fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf + fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf2) / 2.0f;
                Path.cubicTo(f24, fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf, f24, fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf2, fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf2, fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf2);
                i4++;
                f23 = f23;
                f21 = f21;
                f20 = f20;
                f22 = f22;
            }
            f10 = f22;
            f11 = f23;
            f9 = f20;
            f12 = f21;
            Path.lineTo(LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf(f12, size, f9, size - 1), f10 + f11);
            Path.close();
            float fM4012getWidthimpl2 = Size.m4012getWidthimpl(Canvas.mo4740getSizeNHjbRc());
            float fM4009getHeightimpl2 = Size.m4009getHeightimpl(Canvas.mo4740getSizeNHjbRc());
            int iM4173getIntersectrtfAjoo = ClipOp.INSTANCE.m4173getIntersectrtfAjoo();
            DrawContext drawContext2 = Canvas.getDrawContext();
            long jMo4661getSizeNHjbRc = drawContext2.mo4661getSizeNHjbRc();
            drawContext2.getCanvas().save();
            try {
                j4 = jMo4661getSizeNHjbRc;
                try {
                    drawContext2.getTransform().mo4664clipRectN_I0leg(0.0f, 0.0f, fM4012getWidthimpl2, fM4009getHeightimpl2, iM4173getIntersectrtfAjoo);
                    DrawScope.m4730drawPathLG529CI$default(Canvas, Path, j3, 0.0f, null, null, 0, 60, null);
                    drawContext2.getCanvas().restore();
                    drawContext2.mo4662setSizeuvyYCjk(j4);
                } catch (Throwable th) {
                    th = th;
                    drawContext = drawContext2;
                    drawContext.getCanvas().restore();
                    drawContext.mo4662setSizeuvyYCjk(j4);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                j4 = jMo4661getSizeNHjbRc;
                drawContext = drawContext2;
            }
        } else {
            f9 = f5;
            f10 = f6;
            f11 = f7;
            f12 = f8;
        }
        if (size > 1) {
            Path Path2 = AndroidPath_androidKt.Path();
            float f25 = f4;
            Path2.moveTo(LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf(f12, size, f9, 0), LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf(f11, f10, f3, f25, lineChartData.getValues().get(0).floatValue()));
            int i5 = 1;
            while (i5 < size) {
                float fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf3 = LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf(f12, size, f9, i5 - 1);
                float fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf3 = LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf(f11, f10, f3, f25, lineChartData.getValues().get(i5 - 1).floatValue());
                float fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf4 = LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf(f12, size, f9, i5);
                float fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf4 = LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf(f11, f10, f3, f25, lineChartData.getValues().get(i5).floatValue());
                float f26 = (fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf3 + fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf4) / 2.0f;
                Path2.cubicTo(f26, fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf3, f26, fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf4, fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf4, fLineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf4);
                i5++;
                f25 = f4;
            }
            drawScope = Canvas;
            float f27 = f12;
            f15 = f;
            f14 = f10;
            f13 = f27;
            DrawScope.m4730drawPathLG529CI$default(Canvas, Path2, j2, 0.0f, new Stroke(drawScope.mo376toPx0680j_4(f15), 0.0f, StrokeCap.INSTANCE.m4538getRoundKaPHkGw(), StrokeJoin.INSTANCE.m4549getRoundLxFBmk8(), null, 18, null), null, 0, 52, null);
        } else {
            drawScope = Canvas;
            f13 = f12;
            f14 = f10;
            f15 = f;
        }
        if (z2) {
            int i6 = 0;
            int size2 = lineChartData.getValues().size();
            while (i6 < size2) {
                float f28 = f9;
                float f29 = f13;
                float f30 = f14;
                DrawScope.m4721drawCircleVaOC9Bg$default(Canvas, j2, drawScope.mo376toPx0680j_4(f2), OffsetKt.Offset(LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf(f29, size, f28, i6), LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf(f11, f30, f3, f4, lineChartData.getValues().get(i6).floatValue())), 0.0f, null, null, 0, 120, null);
                DrawScope.m4721drawCircleVaOC9Bg$default(Canvas, Color.INSTANCE.m4221getWhite0d7_KjU(), RangesKt.coerceAtLeast(drawScope.mo376toPx0680j_4(f2) - drawScope.mo376toPx0680j_4(f15), 1.0f), OffsetKt.Offset(LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf(f29, size, f28, i6), LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf(f11, f30, f3, f4, lineChartData.getValues().get(i6).floatValue())), 0.0f, null, null, 0, 120, null);
                i6++;
                f9 = f28;
                f13 = f29;
                f14 = f30;
            }
        }
        return Unit.INSTANCE;
    }

    private static final float LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$xOf(float f, int i, float f2, int i2) {
        return (i == 1 ? f2 / 2.0f : (i2 * f2) / (i - 1)) + f;
    }

    private static final float LineChart_qKj4JfE$lambda$8$lambda$3$lambda$2$yOf(float f, float f2, float f3, float f4, float f5) {
        return (f + f2) - (RangesKt.coerceIn((f5 - f3) / f4, 0.0f, 1.0f) * f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LineChart_qKj4JfE$lambda$9(LineChartData lineChartData, Modifier modifier, Float f, Float f2, int i, float f3, float f4, boolean z, boolean z2, int i2, int i3, Composer composer, int i4) {
        m7158LineChartqKj4JfE(lineChartData, modifier, f, f2, i, f3, f4, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
