package com.foodrankchallenge.ui.screens.digestive;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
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
import com.foodrankchallenge.domain.model.BristolType;
import com.foodrankchallenge.domain.model.DigestiveSymptomType;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.messaging.Constants;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DigestiveStatsScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a(\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u000bH\u0003¢\u0006\u0002\u0010\f\u001a'\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010\u0012¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2 = {"DigestiveStatsScreen", "", "onNavigateBack", "Lkotlin/Function0;", "viewModel", "Lcom/foodrankchallenge/ui/screens/digestive/DigestiveStatsViewModel;", "(Lkotlin/jvm/functions/Function0;Lcom/foodrankchallenge/ui/screens/digestive/DigestiveStatsViewModel;Landroidx/compose/runtime/Composer;II)V", "StatsCard", "title", "", "content", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "StatRow", Constants.ScionAnalytics.PARAM_LABEL, Values.VECTOR_MAP_VECTORS_KEY, "warning", "", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "app_debug", "state", "Lcom/foodrankchallenge/ui/screens/digestive/DigestiveStatsUiState;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DigestiveStatsScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: DigestiveStatsScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ State<DigestiveStatsUiState> $state$delegate;
        final /* synthetic */ DigestiveStatsViewModel $viewModel;

        AnonymousClass2(State<DigestiveStatsUiState> state, DigestiveStatsViewModel digestiveStatsViewModel) {
            this.$state$delegate = state;
            this.$viewModel = digestiveStatsViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(DigestiveStatsViewModel digestiveStatsViewModel, final State state, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-646492161, true, new DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$1(digestiveStatsViewModel, state)), 3, null);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-879413208, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$2

                /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: DigestiveStatsScreen.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ State<DigestiveStatsUiState> $state$delegate;

                    AnonymousClass1(State<DigestiveStatsUiState> state) {
                        this.$state$delegate = state;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final float invoke$lambda$4$lambda$3$lambda$2$lambda$1(int i, int i2) {
                        return i / i2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer, int i) {
                        Iterator<Integer> it;
                        Function0<ComposeUiNode> function0;
                        boolean zChanged;
                        Object obj;
                        ComposerKt.sourceInformation(composer, "C87@3719L79,95@4294L29,96@4399L10,96@4348L108:DigestiveStatsScreen.kt#f9gjzf");
                        if ((i & 3) == 2 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(117459269, i, -1, "com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigestiveStatsScreen.kt:87)");
                        }
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(this.$state$delegate).getAvgBowelPerDay())}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        DigestiveStatsScreenKt.StatRow("Media diaria", str + " / día", false, composer, 6, 4);
                        Integer mostCommonBristol = DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(this.$state$delegate).getMostCommonBristol();
                        composer.startReplaceGroup(-1928277655);
                        ComposerKt.sourceInformation(composer, "*89@3885L95");
                        if (mostCommonBristol != null) {
                            int iIntValue = mostCommonBristol.intValue();
                            DigestiveStatsScreenKt.StatRow("Bristol más frecuente", "Tipo " + iIntValue + " · " + BristolType.INSTANCE.fromInt(iIntValue).getDescription(), false, composer, 6, 4);
                            Unit unit = Unit.INSTANCE;
                        }
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1928271905);
                        ComposerKt.sourceInformation(composer, "92@4075L106");
                        if (DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(this.$state$delegate).getBloodCount() > 0) {
                            DigestiveStatsScreenKt.StatRow("Con sangre", DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(this.$state$delegate).getBloodCount() + " vez" + (DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(this.$state$delegate).getBloodCount() != 1 ? "es" : ""), true, composer, 390, 0);
                        }
                        composer.endReplaceGroup();
                        if (!DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(this.$state$delegate).getBristolDistribution().isEmpty()) {
                            SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer, 6);
                            TextKt.m2717Text4IGK_g("Distribución Bristol", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), composer, 196614, 0, 65502);
                            int i2 = 1;
                            final int iCoerceAtLeast = RangesKt.coerceAtLeast(CollectionsKt.sumOfInt(DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(this.$state$delegate).getBristolDistribution().values()), 1);
                            IntRange intRange = new IntRange(1, 7);
                            State<DigestiveStatsUiState> state = this.$state$delegate;
                            boolean z = false;
                            Iterator<Integer> it2 = intRange.iterator();
                            while (it2.hasNext()) {
                                int iNextInt = ((IntIterator) it2).nextInt();
                                Integer num = DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(state).getBristolDistribution().get(Integer.valueOf(iNextInt));
                                final int iIntValue2 = num != null ? num.intValue() : 0;
                                composer.startReplaceGroup(-1928249856);
                                ComposerKt.sourceInformation(composer, "101@4746L582");
                                if (iIntValue2 > 0) {
                                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i2, null);
                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                                    ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, centerVertically, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    int i3 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
                                    if (composerM3677constructorimpl.getInserting()) {
                                        it = it2;
                                    } else {
                                        it = it2;
                                        if (!Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        }
                                        Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i4 = (i3 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                        int i5 = ((438 >> 6) & 112) | 6;
                                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart(composer, -945270360, "C102@4957L10,102@4924L90,103@5086L27,103@5051L95,104@5220L10,104@5265L11,104@5183L111:DigestiveStatsScreen.kt#f9gjzf");
                                        TextKt.m2717Text4IGK_g(String.valueOf(iNextInt), SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), composer, 48, 0, 65532);
                                        composer.startReplaceGroup(-723224412);
                                        ComposerKt.sourceInformation(composer, "CC(remember):DigestiveStatsScreen.kt#9igjgp");
                                        zChanged = composer.changed(iIntValue2) | composer.changed(iCoerceAtLeast);
                                        Object objRememberedValue = composer.rememberedValue();
                                        if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                            obj = 
                                            /*  JADX ERROR: Method code generation error
                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0387: CONSTRUCTOR (r3v24 'obj' java.lang.Object) = (r10v6 'iIntValue2' int A[DONT_INLINE]), (r1v40 'iCoerceAtLeast' int A[DONT_INLINE]) A[MD:(int, int):void (m)] call: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$2$1$$ExternalSyntheticLambda0.<init>(int, int):void type: CONSTRUCTOR in method: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$2.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes8.dex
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
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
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
                                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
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
                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$2$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                	... 49 more
                                                */
                                            /*
                                                Method dump skipped, instruction units count: 1089
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$2.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                        invoke(lazyItemScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                                        Intrinsics.checkNotNullParameter(item, "$this$item");
                                        ComposerKt.sourceInformation(composer, "C86@3697L1727,86@3660L1764:DigestiveStatsScreen.kt#f9gjzf");
                                        if ((i & 17) == 16 && composer.getSkipping()) {
                                            composer.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-879413208, i, -1, "com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigestiveStatsScreen.kt:86)");
                                        }
                                        DigestiveStatsScreenKt.StatsCard("🚽 Deposiciones", ComposableLambdaKt.rememberComposableLambda(117459269, true, new AnonymousClass1(state), composer, 54), composer, 54);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }), 3, null);
                                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1542340551, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$3

                                    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$3$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: DigestiveStatsScreen.kt */
                                    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                                    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                        final /* synthetic */ State<DigestiveStatsUiState> $state$delegate;

                                        AnonymousClass1(State<DigestiveStatsUiState> state) {
                                            this.$state$delegate = state;
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final float invoke$lambda$4$lambda$3$lambda$2$lambda$1(int i, int i2) {
                                            return i / i2;
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                            invoke(composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer, int i) {
                                            Integer numValueOf;
                                            Function0<ComposeUiNode> function0;
                                            Object obj;
                                            ComposerKt.sourceInformation(composer, "C115@5559L61,120@5895L29,121@5994L10,121@5949L102,*124@6237L708:DigestiveStatsScreen.kt#f9gjzf");
                                            if ((i & 3) == 2 && composer.getSkipping()) {
                                                composer.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1755754268, i, -1, "com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigestiveStatsScreen.kt:115)");
                                            }
                                            DigestiveStatsScreenKt.StatRow("Episodios totales", String.valueOf(DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(this.$state$delegate).getTotalSymptomEpisodes()), false, composer, 6, 4);
                                            composer.startReplaceGroup(-1928220138);
                                            ComposerKt.sourceInformation(composer, "117@5703L87");
                                            if (DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(this.$state$delegate).getAvgSymptomIntensity() > 0.0f) {
                                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(this.$state$delegate).getAvgSymptomIntensity())}, 1));
                                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                                DigestiveStatsScreenKt.StatRow("Intensidad media", str + " / 10", false, composer, 6, 4);
                                            }
                                            composer.endReplaceGroup();
                                            if (!DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(this.$state$delegate).getTopSymptoms().isEmpty()) {
                                                SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer, 6);
                                                TextKt.m2717Text4IGK_g("Más frecuentes", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), composer, 196614, 0, 65502);
                                                Iterator<T> it = DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(this.$state$delegate).getTopSymptoms().iterator();
                                                Object obj2 = null;
                                                if (it.hasNext()) {
                                                    numValueOf = Integer.valueOf(((Number) ((Pair) it.next()).getSecond()).intValue());
                                                    while (it.hasNext()) {
                                                        Integer numValueOf2 = Integer.valueOf(((Number) ((Pair) it.next()).getSecond()).intValue());
                                                        if (numValueOf.compareTo(numValueOf2) < 0) {
                                                            numValueOf = numValueOf2;
                                                        }
                                                    }
                                                } else {
                                                    numValueOf = null;
                                                }
                                                Integer num = numValueOf;
                                                final int iIntValue = num != null ? num.intValue() : 1;
                                                List<Pair<DigestiveSymptomType, Integer>> topSymptoms = DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(this.$state$delegate).getTopSymptoms();
                                                boolean z = false;
                                                Iterator it2 = topSymptoms.iterator();
                                                while (it2.hasNext()) {
                                                    Pair pair = (Pair) it2.next();
                                                    DigestiveSymptomType digestiveSymptomType = (DigestiveSymptomType) pair.component1();
                                                    final int iIntValue2 = ((Number) pair.component2()).intValue();
                                                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj2);
                                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                                                    ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, centerVertically, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                                    List<Pair<DigestiveSymptomType, Integer>> list = topSymptoms;
                                                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                                                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
                                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                    boolean z2 = z;
                                                    int i2 = ((((438 << 3) & 112) << 6) & 896) | 6;
                                                    Iterator it3 = it2;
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
                                                    int i4 = ((438 >> 6) & 112) | 6;
                                                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                                    ComposerKt.sourceInformationMarkerStart(composer, -943791102, "C125@6455L10,125@6411L100,126@6583L10,126@6544L96,127@6708L30,127@6673L98,128@6841L10,128@6886L11,128@6804L111:DigestiveStatsScreen.kt#f9gjzf");
                                                    TextKt.m2717Text4IGK_g(String.valueOf(digestiveSymptomType.getEmoji()), SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 48, 0, 65532);
                                                    TextKt.m2717Text4IGK_g(digestiveSymptomType.getLabel(), SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(120)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 48, 0, 65532);
                                                    composer.startReplaceGroup(-723172505);
                                                    ComposerKt.sourceInformation(composer, "CC(remember):DigestiveStatsScreen.kt#9igjgp");
                                                    boolean zChanged = composer.changed(iIntValue2) | composer.changed(iIntValue);
                                                    Object objRememberedValue = composer.rememberedValue();
                                                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                                        obj = 
                                                        /*  JADX ERROR: Method code generation error
                                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x038d: CONSTRUCTOR (r2v40 'obj' java.lang.Object) = (r7v5 'iIntValue2' int A[DONT_INLINE]), (r1v31 'iIntValue' int A[DONT_INLINE]) A[MD:(int, int):void (m)] call: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$3$1$$ExternalSyntheticLambda0.<init>(int, int):void type: CONSTRUCTOR in method: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$3.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes8.dex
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
                                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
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
                                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                            	... 37 more
                                                            */
                                                        /*
                                                            Method dump skipped, instruction units count: 1078
                                                            To view this dump add '--comments-level debug' option
                                                        */
                                                        throw new UnsupportedOperationException("Method not decompiled: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$3.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                                    }
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                                    invoke(lazyItemScope, composer, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(LazyItemScope item, Composer composer, int i) {
                                                    Intrinsics.checkNotNullParameter(item, "$this$item");
                                                    ComposerKt.sourceInformation(composer, "C114@5537L1474,114@5504L1507:DigestiveStatsScreen.kt#f9gjzf");
                                                    if ((i & 17) == 16 && composer.getSkipping()) {
                                                        composer.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(1542340551, i, -1, "com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigestiveStatsScreen.kt:114)");
                                                    }
                                                    DigestiveStatsScreenKt.StatsCard("😣 Síntomas", ComposableLambdaKt.rememberComposableLambda(-1755754268, true, new AnonymousClass1(state), composer, 54), composer, 54);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }), 3, null);
                                            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-330872986, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$4
                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                                    invoke(lazyItemScope, composer, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(LazyItemScope item, Composer composer, int i) {
                                                    Intrinsics.checkNotNullParameter(item, "$this$item");
                                                    ComposerKt.sourceInformation(composer, "C137@7117L301,137@7087L331:DigestiveStatsScreen.kt#f9gjzf");
                                                    if ((i & 17) == 16 && composer.getSkipping()) {
                                                        composer.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-330872986, i, -1, "com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigestiveStatsScreen.kt:137)");
                                                    }
                                                    final State<DigestiveStatsUiState> state2 = state;
                                                    DigestiveStatsScreenKt.StatsCard("💨 Gases", ComposableLambdaKt.rememberComposableLambda(665999491, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$2$1$4.1
                                                        @Override // kotlin.jvm.functions.Function2
                                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                                            invoke(composer2, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void invoke(Composer composer2, int i2) {
                                                            ComposerKt.sourceInformation(composer2, "C138@7139L77,140@7295L83:DigestiveStatsScreen.kt#f9gjzf");
                                                            if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                                                composer2.skipToGroupEnd();
                                                                return;
                                                            }
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(665999491, i2, -1, "com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigestiveStatsScreen.kt:138)");
                                                            }
                                                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                                            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(state2).getAvgGasPerDay())}, 1));
                                                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                                            DigestiveStatsScreenKt.StatRow("Media diaria", str + " / día", false, composer2, 6, 4);
                                                            if (DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(state2).getAvgGasIntensity() > 0.0f) {
                                                                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                                                                String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(state2).getAvgGasIntensity())}, 1));
                                                                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                                                DigestiveStatsScreenKt.StatRow("Intensidad media", str2 + " / 10", false, composer2, 6, 4);
                                                            }
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                            }
                                                        }
                                                    }, composer, 54), composer, 54);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }), 3, null);
                                            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$DigestiveStatsScreenKt.INSTANCE.m7220getLambda3$app_debug(), 3, null);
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
                                            ComposerKt.sourceInformation(composer, "C64@2740L4755,60@2541L4954:DigestiveStatsScreen.kt#f9gjzf");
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
                                                ComposerKt.traceEventStart(249725459, i3, -1, "com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreen.<anonymous> (DigestiveStatsScreen.kt:55)");
                                            }
                                            composer.startReplaceGroup(1104654121);
                                            ComposerKt.sourceInformation(composer, "56@2380L113");
                                            if (!DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$0(this.$state$delegate).isLoading()) {
                                                composer.endReplaceGroup();
                                                Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
                                                PaddingValues paddingValuesM677PaddingValues0680j_4 = PaddingKt.m677PaddingValues0680j_4(Dp.m6666constructorimpl(16));
                                                Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
                                                composer.startReplaceGroup(1104671330);
                                                ComposerKt.sourceInformation(composer, "CC(remember):DigestiveStatsScreen.kt#9igjgp");
                                                boolean zChanged = composer.changed(this.$state$delegate) | composer.changedInstance(this.$viewModel);
                                                final DigestiveStatsViewModel digestiveStatsViewModel = this.$viewModel;
                                                final State<DigestiveStatsUiState> state = this.$state$delegate;
                                                Object objRememberedValue = composer.rememberedValue();
                                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$DigestiveStatsScreen$2$$ExternalSyntheticLambda0
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj2) {
                                                            return DigestiveStatsScreenKt.AnonymousClass2.invoke$lambda$2$lambda$1(digestiveStatsViewModel, state, (LazyListScope) obj2);
                                                        }
                                                    };
                                                    composer.updateRememberedValue(obj);
                                                } else {
                                                    obj = objRememberedValue;
                                                }
                                                composer.endReplaceGroup();
                                                LazyDslKt.LazyColumn(modifierPadding, null, paddingValuesM677PaddingValues0680j_4, false, horizontalOrVerticalM564spacedBy0680j_4, null, null, false, (Function1) obj, composer, 24960, 234);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            Modifier modifierPadding2 = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
                                            Alignment center = Alignment.INSTANCE.getCenter();
                                            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding2);
                                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                            int i4 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
                                            ComposerKt.sourceInformationMarkerStart(composer, -1515873222, "C56@2464L27:DigestiveStatsScreen.kt#f9gjzf");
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
                                    public static final void DigestiveStatsScreen(final Function0<Unit> onNavigateBack, DigestiveStatsViewModel digestiveStatsViewModel, Composer composer, final int i, final int i2) {
                                        final DigestiveStatsViewModel digestiveStatsViewModel2;
                                        DigestiveStatsViewModel digestiveStatsViewModel3;
                                        int i3;
                                        Composer composer2;
                                        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
                                        Composer composerStartRestartGroup = composer.startRestartGroup(-1374603964);
                                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DigestiveStatsScreen)45@1986L29,48@2048L269,54@2324L5177,47@2021L5480:DigestiveStatsScreen.kt#f9gjzf");
                                        int i4 = i;
                                        if ((i2 & 1) != 0) {
                                            i4 |= 6;
                                        } else if ((i & 6) == 0) {
                                            i4 |= composerStartRestartGroup.changedInstance(onNavigateBack) ? 4 : 2;
                                        }
                                        if ((i & 48) == 0) {
                                            if ((i2 & 2) == 0) {
                                                digestiveStatsViewModel2 = digestiveStatsViewModel;
                                                int i5 = composerStartRestartGroup.changedInstance(digestiveStatsViewModel2) ? 32 : 16;
                                                i4 |= i5;
                                            } else {
                                                digestiveStatsViewModel2 = digestiveStatsViewModel;
                                            }
                                            i4 |= i5;
                                        } else {
                                            digestiveStatsViewModel2 = digestiveStatsViewModel;
                                        }
                                        int i6 = i4;
                                        if ((i6 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
                                            composerStartRestartGroup.skipToGroupEnd();
                                            composer2 = composerStartRestartGroup;
                                        } else {
                                            composerStartRestartGroup.startDefaults();
                                            ComposerKt.sourceInformation(composerStartRestartGroup, "43@1931L15");
                                            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                                                composerStartRestartGroup.skipToGroupEnd();
                                                if ((i2 & 2) != 0) {
                                                    digestiveStatsViewModel3 = digestiveStatsViewModel2;
                                                    i3 = i6 & (-113);
                                                } else {
                                                    digestiveStatsViewModel3 = digestiveStatsViewModel2;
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
                                                ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) DigestiveStatsViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i7 << 3) & 896) | 36936, 0);
                                                composerStartRestartGroup.endReplaceableGroup();
                                                composerStartRestartGroup.endReplaceableGroup();
                                                digestiveStatsViewModel3 = (DigestiveStatsViewModel) viewModel;
                                                i3 = i6 & (-113);
                                            } else {
                                                digestiveStatsViewModel3 = digestiveStatsViewModel2;
                                                i3 = i6;
                                            }
                                            composerStartRestartGroup.endDefaults();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1374603964, i3, -1, "com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreen (DigestiveStatsScreen.kt:44)");
                                            }
                                            DigestiveStatsViewModel digestiveStatsViewModel4 = digestiveStatsViewModel3;
                                            composer2 = composerStartRestartGroup;
                                            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(1249600776, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt.DigestiveStatsScreen.1
                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                    invoke(composer3, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer3, int i8) {
                                                    ComposerKt.sourceInformation(composer3, "C51@2197L96,49@2062L245:DigestiveStatsScreen.kt#f9gjzf");
                                                    if ((i8 & 3) == 2 && composer3.getSkipping()) {
                                                        composer3.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(1249600776, i8, -1, "com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreen.<anonymous> (DigestiveStatsScreen.kt:49)");
                                                    }
                                                    Function2<Composer, Integer, Unit> function2M7218getLambda1$app_debug = ComposableSingletons$DigestiveStatsScreenKt.INSTANCE.m7218getLambda1$app_debug();
                                                    final Function0<Unit> function0 = onNavigateBack;
                                                    AppBarKt.m1797TopAppBarGHTll3U(function2M7218getLambda1$app_debug, null, ComposableLambdaKt.rememberComposableLambda(-1325991678, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt.DigestiveStatsScreen.1.1
                                                        @Override // kotlin.jvm.functions.Function2
                                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                            invoke(composer4, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void invoke(Composer composer4, int i9) {
                                                            ComposerKt.sourceInformation(composer4, "C51@2199L92:DigestiveStatsScreen.kt#f9gjzf");
                                                            if ((i9 & 3) == 2 && composer4.getSkipping()) {
                                                                composer4.skipToGroupEnd();
                                                                return;
                                                            }
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(-1325991678, i9, -1, "com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreen.<anonymous>.<anonymous> (DigestiveStatsScreen.kt:51)");
                                                            }
                                                            IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$DigestiveStatsScreenKt.INSTANCE.m7219getLambda2$app_debug(), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                            }
                                                        }
                                                    }, composer3, 54), null, 0.0f, null, null, null, composer3, 390, ExponentialBackoffSender.RND_MAX);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }, composerStartRestartGroup, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(249725459, true, new AnonymousClass2(FlowExtKt.collectAsStateWithLifecycle(digestiveStatsViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7), digestiveStatsViewModel3), composerStartRestartGroup, 54), composer2, 805306416, 509);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                            digestiveStatsViewModel2 = digestiveStatsViewModel4;
                                        }
                                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                        if (scopeUpdateScopeEndRestartGroup != null) {
                                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$$ExternalSyntheticLambda2
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return DigestiveStatsScreenKt.DigestiveStatsScreen$lambda$1(onNavigateBack, digestiveStatsViewModel2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                                }
                                            });
                                        }
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final DigestiveStatsUiState DigestiveStatsScreen$lambda$0(State<DigestiveStatsUiState> state) {
                                        return state.getValue();
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit DigestiveStatsScreen$lambda$1(Function0 function0, DigestiveStatsViewModel digestiveStatsViewModel, int i, int i2, Composer composer, int i3) {
                                        DigestiveStatsScreen(function0, digestiveStatsViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final void StatRow(final String str, final String str2, boolean z, Composer composer, final int i, final int i2) {
                                        boolean z2;
                                        long onSurface;
                                        boolean z3;
                                        Composer composerStartRestartGroup = composer.startRestartGroup(438809870);
                                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(StatRow)165@8082L464:DigestiveStatsScreen.kt#f9gjzf");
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
                                        int i4 = i2 & 4;
                                        if (i4 != 0) {
                                            i3 |= 384;
                                            z2 = z;
                                        } else if ((i & 384) == 0) {
                                            z2 = z;
                                            i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
                                        } else {
                                            z2 = z;
                                        }
                                        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
                                            composerStartRestartGroup.skipToGroupEnd();
                                            z3 = z2;
                                        } else {
                                            boolean z4 = i4 != 0 ? false : z2;
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(438809870, i3, -1, "com.foodrankchallenge.ui.screens.digestive.StatRow (DigestiveStatsScreen.kt:164)");
                                            }
                                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composerStartRestartGroup, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
                                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                            int i5 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
                                            int i6 = (i5 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                            int i7 = ((54 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1328837425, "C166@8216L10,166@8261L11,166@8182L108,169@8358L10,167@8299L241:DigestiveStatsScreen.kt#f9gjzf");
                                            TextKt.m2717Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyMedium(), composerStartRestartGroup, i3 & 14, 0, 65530);
                                            TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyMedium();
                                            FontWeight medium = FontWeight.INSTANCE.getMedium();
                                            if (z4) {
                                                composerStartRestartGroup.startReplaceGroup(-1342598287);
                                                ComposerKt.sourceInformation(composerStartRestartGroup, "171@8472L11");
                                                onSurface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getError();
                                            } else {
                                                composerStartRestartGroup.startReplaceGroup(-1342597099);
                                                ComposerKt.sourceInformation(composerStartRestartGroup, "171@8509L11");
                                                onSurface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurface();
                                            }
                                            composerStartRestartGroup.endReplaceGroup();
                                            TextKt.m2717Text4IGK_g(str2, (Modifier) null, onSurface, 0L, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium, composerStartRestartGroup, ((i3 >> 3) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            composerStartRestartGroup.endNode();
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                            z3 = z4;
                                        }
                                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                        if (scopeUpdateScopeEndRestartGroup != null) {
                                            final boolean z5 = z3;
                                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return DigestiveStatsScreenKt.StatRow$lambda$4(str, str2, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                                }
                                            });
                                        }
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit StatRow$lambda$4(String str, String str2, boolean z, int i, int i2, Composer composer, int i3) {
                                        StatRow(str, str2, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final void StatsCard(final String str, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
                                        Composer composer2;
                                        Composer composerStartRestartGroup = composer.startRestartGroup(-27529265);
                                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(StatsCard)P(1)154@7715L11,154@7673L62,155@7742L242,152@7593L391:DigestiveStatsScreen.kt#f9gjzf");
                                        int i2 = i;
                                        if ((i & 6) == 0) {
                                            i2 |= composerStartRestartGroup.changed(str) ? 4 : 2;
                                        }
                                        if ((i & 48) == 0) {
                                            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
                                        }
                                        int i3 = i2;
                                        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
                                            composerStartRestartGroup.skipToGroupEnd();
                                            composer2 = composerStartRestartGroup;
                                        } else {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-27529265, i3, -1, "com.foodrankchallenge.ui.screens.digestive.StatsCard (DigestiveStatsScreen.kt:151)");
                                            }
                                            composer2 = composerStartRestartGroup;
                                            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getSurface(), 0L, 0L, 0L, composerStartRestartGroup, CardDefaults.$stable << 12, 14), null, null, ComposableLambdaKt.rememberComposableLambda(-1755972799, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt.StatsCard.1
                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                                    invoke(columnScope, composer3, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(ColumnScope Card, Composer composer3, int i4) {
                                                    Intrinsics.checkNotNullParameter(Card, "$this$Card");
                                                    ComposerKt.sourceInformation(composer3, "C156@7752L226:DigestiveStatsScreen.kt#f9gjzf");
                                                    if ((i4 & 17) == 16 && composer3.getSkipping()) {
                                                        composer3.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-1755972799, i4, -1, "com.foodrankchallenge.ui.screens.digestive.StatsCard.<anonymous> (DigestiveStatsScreen.kt:156)");
                                                    }
                                                    Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                                                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(8));
                                                    String str2 = str;
                                                    Function2<Composer, Integer, Unit> function3 = function2;
                                                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM684padding3ABfNKs);
                                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                    int i5 = ((((54 << 3) & 112) << 6) & 896) | 6;
                                                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                                    if (!(composer3.getApplier() instanceof Applier)) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer3.startReusableNode();
                                                    if (composer3.getInserting()) {
                                                        composer3.createNode(constructor);
                                                    } else {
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
                                                    int i7 = ((54 >> 6) & 112) | 6;
                                                    ComposerKt.sourceInformationMarkerStart(composer3, 29664258, "C157@7893L10,157@7859L87,158@7959L9:DigestiveStatsScreen.kt#f9gjzf");
                                                    TextKt.m2717Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getTitleMedium(), composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                                                    function3.invoke(composer3, 0);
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
                                            }, composer2, 54), composer2, 196614, 26);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                        if (scopeUpdateScopeEndRestartGroup != null) {
                                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsScreenKt$$ExternalSyntheticLambda0
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return DigestiveStatsScreenKt.StatsCard$lambda$2(str, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                                                }
                                            });
                                        }
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit StatsCard$lambda$2(String str, Function2 function2, int i, Composer composer, int i2) {
                                        StatsCard(str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                                        return Unit.INSTANCE;
                                    }
                                }
