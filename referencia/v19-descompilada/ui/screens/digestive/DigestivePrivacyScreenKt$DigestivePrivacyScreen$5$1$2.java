package com.foodrankchallenge.ui.screens.digestive;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.foodrankchallenge.domain.model.DigestivePrivacySettings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigestivePrivacyScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ State<DigestivePrivacyUiState> $state$delegate;
    final /* synthetic */ DigestivePrivacyViewModel $viewModel;

    DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2(DigestivePrivacyViewModel digestivePrivacyViewModel, State<DigestivePrivacyUiState> state) {
        this.$viewModel = digestivePrivacyViewModel;
        this.$state$delegate = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$27$lambda$11$lambda$10(DigestivePrivacyViewModel digestivePrivacyViewModel, final boolean z) {
        digestivePrivacyViewModel.onSettingChange(new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$11$lambda$10$lambda$9(z, (DigestivePrivacySettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DigestivePrivacySettings invoke$lambda$27$lambda$11$lambda$10$lambda$9(boolean z, DigestivePrivacySettings s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.copy((2045 & 1) != 0 ? s.shareWithPartner : false, (2045 & 2) != 0 ? s.partnerUserId : null, (2045 & 4) != 0 ? s.shareMeals : false, (2045 & 8) != 0 ? s.shareMealPhotos : false, (2045 & 16) != 0 ? s.shareSymptoms : false, (2045 & 32) != 0 ? s.shareBowelCount : z, (2045 & 64) != 0 ? s.shareBristol : false, (2045 & 128) != 0 ? s.shareBowelPhotos : false, (2045 & 256) != 0 ? s.shareGas : false, (2045 & 512) != 0 ? s.shareStatistics : false, (2045 & 1024) != 0 ? s.shareComments : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$27$lambda$14$lambda$13(DigestivePrivacyViewModel digestivePrivacyViewModel, final boolean z) {
        digestivePrivacyViewModel.onSettingChange(new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$14$lambda$13$lambda$12(z, (DigestivePrivacySettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DigestivePrivacySettings invoke$lambda$27$lambda$14$lambda$13$lambda$12(boolean z, DigestivePrivacySettings s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.copy((2045 & 1) != 0 ? s.shareWithPartner : false, (2045 & 2) != 0 ? s.partnerUserId : null, (2045 & 4) != 0 ? s.shareMeals : false, (2045 & 8) != 0 ? s.shareMealPhotos : false, (2045 & 16) != 0 ? s.shareSymptoms : false, (2045 & 32) != 0 ? s.shareBowelCount : false, (2045 & 64) != 0 ? s.shareBristol : z, (2045 & 128) != 0 ? s.shareBowelPhotos : false, (2045 & 256) != 0 ? s.shareGas : false, (2045 & 512) != 0 ? s.shareStatistics : false, (2045 & 1024) != 0 ? s.shareComments : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$27$lambda$17$lambda$16(DigestivePrivacyViewModel digestivePrivacyViewModel, final boolean z) {
        digestivePrivacyViewModel.onSettingChange(new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$17$lambda$16$lambda$15(z, (DigestivePrivacySettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DigestivePrivacySettings invoke$lambda$27$lambda$17$lambda$16$lambda$15(boolean z, DigestivePrivacySettings s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.copy((2045 & 1) != 0 ? s.shareWithPartner : false, (2045 & 2) != 0 ? s.partnerUserId : null, (2045 & 4) != 0 ? s.shareMeals : false, (2045 & 8) != 0 ? s.shareMealPhotos : false, (2045 & 16) != 0 ? s.shareSymptoms : false, (2045 & 32) != 0 ? s.shareBowelCount : false, (2045 & 64) != 0 ? s.shareBristol : false, (2045 & 128) != 0 ? s.shareBowelPhotos : false, (2045 & 256) != 0 ? s.shareGas : z, (2045 & 512) != 0 ? s.shareStatistics : false, (2045 & 1024) != 0 ? s.shareComments : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$27$lambda$2$lambda$1(DigestivePrivacyViewModel digestivePrivacyViewModel, final boolean z) {
        digestivePrivacyViewModel.onSettingChange(new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$2$lambda$1$lambda$0(z, (DigestivePrivacySettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DigestivePrivacySettings invoke$lambda$27$lambda$2$lambda$1$lambda$0(boolean z, DigestivePrivacySettings s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.copy((2045 & 1) != 0 ? s.shareWithPartner : false, (2045 & 2) != 0 ? s.partnerUserId : null, (2045 & 4) != 0 ? s.shareMeals : z, (2045 & 8) != 0 ? s.shareMealPhotos : false, (2045 & 16) != 0 ? s.shareSymptoms : false, (2045 & 32) != 0 ? s.shareBowelCount : false, (2045 & 64) != 0 ? s.shareBristol : false, (2045 & 128) != 0 ? s.shareBowelPhotos : false, (2045 & 256) != 0 ? s.shareGas : false, (2045 & 512) != 0 ? s.shareStatistics : false, (2045 & 1024) != 0 ? s.shareComments : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$27$lambda$20$lambda$19(DigestivePrivacyViewModel digestivePrivacyViewModel, final boolean z) {
        digestivePrivacyViewModel.onSettingChange(new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$20$lambda$19$lambda$18(z, (DigestivePrivacySettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DigestivePrivacySettings invoke$lambda$27$lambda$20$lambda$19$lambda$18(boolean z, DigestivePrivacySettings s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.copy((2045 & 1) != 0 ? s.shareWithPartner : false, (2045 & 2) != 0 ? s.partnerUserId : null, (2045 & 4) != 0 ? s.shareMeals : false, (2045 & 8) != 0 ? s.shareMealPhotos : false, (2045 & 16) != 0 ? s.shareSymptoms : false, (2045 & 32) != 0 ? s.shareBowelCount : false, (2045 & 64) != 0 ? s.shareBristol : false, (2045 & 128) != 0 ? s.shareBowelPhotos : false, (2045 & 256) != 0 ? s.shareGas : false, (2045 & 512) != 0 ? s.shareStatistics : false, (2045 & 1024) != 0 ? s.shareComments : z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$27$lambda$23$lambda$22(DigestivePrivacyViewModel digestivePrivacyViewModel, final boolean z) {
        digestivePrivacyViewModel.onSettingChange(new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$23$lambda$22$lambda$21(z, (DigestivePrivacySettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DigestivePrivacySettings invoke$lambda$27$lambda$23$lambda$22$lambda$21(boolean z, DigestivePrivacySettings s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.copy((2045 & 1) != 0 ? s.shareWithPartner : false, (2045 & 2) != 0 ? s.partnerUserId : null, (2045 & 4) != 0 ? s.shareMeals : false, (2045 & 8) != 0 ? s.shareMealPhotos : false, (2045 & 16) != 0 ? s.shareSymptoms : false, (2045 & 32) != 0 ? s.shareBowelCount : false, (2045 & 64) != 0 ? s.shareBristol : false, (2045 & 128) != 0 ? s.shareBowelPhotos : false, (2045 & 256) != 0 ? s.shareGas : false, (2045 & 512) != 0 ? s.shareStatistics : z, (2045 & 1024) != 0 ? s.shareComments : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$27$lambda$26$lambda$25(DigestivePrivacyViewModel digestivePrivacyViewModel, final boolean z) {
        digestivePrivacyViewModel.onSettingChange(new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$26$lambda$25$lambda$24(z, (DigestivePrivacySettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DigestivePrivacySettings invoke$lambda$27$lambda$26$lambda$25$lambda$24(boolean z, DigestivePrivacySettings s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.copy((2045 & 1) != 0 ? s.shareWithPartner : false, (2045 & 2) != 0 ? s.partnerUserId : null, (2045 & 4) != 0 ? s.shareMeals : false, (2045 & 8) != 0 ? s.shareMealPhotos : false, (2045 & 16) != 0 ? s.shareSymptoms : false, (2045 & 32) != 0 ? s.shareBowelCount : false, (2045 & 64) != 0 ? s.shareBristol : false, (2045 & 128) != 0 ? s.shareBowelPhotos : z, (2045 & 256) != 0 ? s.shareGas : false, (2045 & 512) != 0 ? s.shareStatistics : false, (2045 & 1024) != 0 ? s.shareComments : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$27$lambda$5$lambda$4(DigestivePrivacyViewModel digestivePrivacyViewModel, final boolean z) {
        digestivePrivacyViewModel.onSettingChange(new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$5$lambda$4$lambda$3(z, (DigestivePrivacySettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DigestivePrivacySettings invoke$lambda$27$lambda$5$lambda$4$lambda$3(boolean z, DigestivePrivacySettings s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.copy((2045 & 1) != 0 ? s.shareWithPartner : false, (2045 & 2) != 0 ? s.partnerUserId : null, (2045 & 4) != 0 ? s.shareMeals : false, (2045 & 8) != 0 ? s.shareMealPhotos : z, (2045 & 16) != 0 ? s.shareSymptoms : false, (2045 & 32) != 0 ? s.shareBowelCount : false, (2045 & 64) != 0 ? s.shareBristol : false, (2045 & 128) != 0 ? s.shareBowelPhotos : false, (2045 & 256) != 0 ? s.shareGas : false, (2045 & 512) != 0 ? s.shareStatistics : false, (2045 & 1024) != 0 ? s.shareComments : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$27$lambda$8$lambda$7(DigestivePrivacyViewModel digestivePrivacyViewModel, final boolean z) {
        digestivePrivacyViewModel.onSettingChange(new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$8$lambda$7$lambda$6(z, (DigestivePrivacySettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DigestivePrivacySettings invoke$lambda$27$lambda$8$lambda$7$lambda$6(boolean z, DigestivePrivacySettings s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.copy((2045 & 1) != 0 ? s.shareWithPartner : false, (2045 & 2) != 0 ? s.partnerUserId : null, (2045 & 4) != 0 ? s.shareMeals : false, (2045 & 8) != 0 ? s.shareMealPhotos : false, (2045 & 16) != 0 ? s.shareSymptoms : z, (2045 & 32) != 0 ? s.shareBowelCount : false, (2045 & 64) != 0 ? s.shareBristol : false, (2045 & 128) != 0 ? s.shareBowelPhotos : false, (2045 & 256) != 0 ? s.shareGas : false, (2045 & 512) != 0 ? s.shareStatistics : false, (2045 & 1024) != 0 ? s.shareComments : false);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope Card, Composer composer, int i) {
        Function0<ComposeUiNode> function0;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C116@5400L2689:DigestivePrivacyScreen.kt#f9gjzf");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(422034375, i, -1, "com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreen.<anonymous>.<anonymous>.<anonymous> (DigestivePrivacyScreen.kt:116)");
        }
        Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
        Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(4));
        final DigestivePrivacyViewModel digestivePrivacyViewModel = this.$viewModel;
        State<DigestivePrivacyUiState> state = this.$state$delegate;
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
        ComposerKt.sourceInformationMarkerStart(composer, -1076116902, "C117@5565L10,117@5519L102,118@5646L63,120@5815L114,120@5735L194,123@6048L119,123@5954L213,126@6289L117,126@6192L214,129@6520L119,129@6431L208,132@6751L116,132@6664L203,135@6970L112,135@6892L190,138@7191L117,138@7107L201,141@7422L119,141@7333L208,145@7567L63,153@7999L68,148@7715L352:DigestivePrivacyScreen.kt#f9gjzf");
        TextKt.m2717Text4IGK_g("¿Qué compartir?", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), composer, 196614, 0, 65502);
        DividerKt.m2096HorizontalDivider9IZ8Weo(PaddingKt.m686paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6666constructorimpl(8), 1, null), 0.0f, 0L, composer, 6, 6);
        boolean shareMeals = DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).getSettings().getShareMeals();
        composer.startReplaceGroup(1627861575);
        ComposerKt.sourceInformation(composer, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(digestivePrivacyViewModel);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj10) {
                    return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$2$lambda$1(digestivePrivacyViewModel, ((Boolean) obj10).booleanValue());
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        DigestivePrivacyScreenKt.PrivacyToggleRow("Comidas", "Qué comidas registras", shareMeals, false, false, (Function1) obj, composer, 54, 24);
        boolean shareMealPhotos = DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).getSettings().getShareMealPhotos();
        composer.startReplaceGroup(1627869036);
        ComposerKt.sourceInformation(composer, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
        boolean zChangedInstance2 = composer.changedInstance(digestivePrivacyViewModel);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            obj2 = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj10) {
                    return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$5$lambda$4(digestivePrivacyViewModel, ((Boolean) obj10).booleanValue());
                }
            };
            composer.updateRememberedValue(obj2);
        } else {
            obj2 = objRememberedValue2;
        }
        composer.endReplaceGroup();
        DigestivePrivacyScreenKt.PrivacyToggleRow("Fotos de comidas", "Fotos de lo que comes", shareMealPhotos, false, false, (Function1) obj2, composer, 54, 24);
        boolean shareSymptoms = DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).getSettings().getShareSymptoms();
        composer.startReplaceGroup(1627876746);
        ComposerKt.sourceInformation(composer, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
        boolean zChangedInstance3 = composer.changedInstance(digestivePrivacyViewModel);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            obj3 = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj10) {
                    return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$8$lambda$7(digestivePrivacyViewModel, ((Boolean) obj10).booleanValue());
                }
            };
            composer.updateRememberedValue(obj3);
        } else {
            obj3 = objRememberedValue3;
        }
        composer.endReplaceGroup();
        DigestivePrivacyScreenKt.PrivacyToggleRow("Síntomas digestivos", "Tipo, intensidad y hora", shareSymptoms, false, false, (Function1) obj3, composer, 54, 24);
        boolean shareBowelCount = DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).getSettings().getShareBowelCount();
        composer.startReplaceGroup(1627884140);
        ComposerKt.sourceInformation(composer, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
        boolean zChangedInstance4 = composer.changedInstance(digestivePrivacyViewModel);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            obj4 = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj10) {
                    return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$11$lambda$10(digestivePrivacyViewModel, ((Boolean) obj10).booleanValue());
                }
            };
            composer.updateRememberedValue(obj4);
        } else {
            obj4 = objRememberedValue4;
        }
        composer.endReplaceGroup();
        DigestivePrivacyScreenKt.PrivacyToggleRow("Nº de deposiciones", "Cuántas al día", shareBowelCount, false, false, (Function1) obj4, composer, 54, 24);
        boolean shareBristol = DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).getSettings().getShareBristol();
        composer.startReplaceGroup(1627891529);
        ComposerKt.sourceInformation(composer, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
        boolean zChangedInstance5 = composer.changedInstance(digestivePrivacyViewModel);
        Object objRememberedValue5 = composer.rememberedValue();
        if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            obj5 = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj10) {
                    return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$14$lambda$13(digestivePrivacyViewModel, ((Boolean) obj10).booleanValue());
                }
            };
            composer.updateRememberedValue(obj5);
        } else {
            obj5 = objRememberedValue5;
        }
        composer.endReplaceGroup();
        DigestivePrivacyScreenKt.PrivacyToggleRow("Tipo Bristol", "Consistencia de heces", shareBristol, false, false, (Function1) obj5, composer, 54, 24);
        boolean shareGas = DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).getSettings().getShareGas();
        composer.startReplaceGroup(1627898533);
        ComposerKt.sourceInformation(composer, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
        boolean zChangedInstance6 = composer.changedInstance(digestivePrivacyViewModel);
        Object objRememberedValue6 = composer.rememberedValue();
        if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
            obj6 = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj10) {
                    return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$17$lambda$16(digestivePrivacyViewModel, ((Boolean) obj10).booleanValue());
                }
            };
            composer.updateRememberedValue(obj6);
        } else {
            obj6 = objRememberedValue6;
        }
        composer.endReplaceGroup();
        DigestivePrivacyScreenKt.PrivacyToggleRow("Gases", "Frecuencia e intensidad", shareGas, false, false, (Function1) obj6, composer, 54, 24);
        boolean shareComments = DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).getSettings().getShareComments();
        composer.startReplaceGroup(1627905610);
        ComposerKt.sourceInformation(composer, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
        boolean zChangedInstance7 = composer.changedInstance(digestivePrivacyViewModel);
        Object objRememberedValue7 = composer.rememberedValue();
        if (zChangedInstance7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
            obj7 = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj10) {
                    return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$20$lambda$19(digestivePrivacyViewModel, ((Boolean) obj10).booleanValue());
                }
            };
            composer.updateRememberedValue(obj7);
        } else {
            obj7 = objRememberedValue7;
        }
        composer.endReplaceGroup();
        DigestivePrivacyScreenKt.PrivacyToggleRow("Comentarios", "Notas de registros", shareComments, false, false, (Function1) obj7, composer, 54, 24);
        boolean shareStatistics = DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).getSettings().getShareStatistics();
        composer.startReplaceGroup(1627913004);
        ComposerKt.sourceInformation(composer, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
        boolean zChangedInstance8 = composer.changedInstance(digestivePrivacyViewModel);
        Object objRememberedValue8 = composer.rememberedValue();
        if (zChangedInstance8 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
            obj8 = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj10) {
                    return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$23$lambda$22(digestivePrivacyViewModel, ((Boolean) obj10).booleanValue());
                }
            };
            composer.updateRememberedValue(obj8);
        } else {
            obj8 = objRememberedValue8;
        }
        composer.endReplaceGroup();
        DigestivePrivacyScreenKt.PrivacyToggleRow("Estadísticas", "Resúmenes y patrones", shareStatistics, false, false, (Function1) obj8, composer, 54, 24);
        DividerKt.m2096HorizontalDivider9IZ8Weo(PaddingKt.m686paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6666constructorimpl(4), 1, null), 0.0f, 0L, composer, 6, 6);
        boolean shareBowelPhotos = DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).getSettings().getShareBowelPhotos();
        composer.startReplaceGroup(1627931417);
        ComposerKt.sourceInformation(composer, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
        boolean zChangedInstance9 = composer.changedInstance(digestivePrivacyViewModel);
        Object objRememberedValue9 = composer.rememberedValue();
        if (zChangedInstance9 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
            obj9 = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj10) {
                    return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2.invoke$lambda$27$lambda$26$lambda$25(digestivePrivacyViewModel, ((Boolean) obj10).booleanValue());
                }
            };
            composer.updateRememberedValue(obj9);
        } else {
            obj9 = objRememberedValue9;
        }
        composer.endReplaceGroup();
        DigestivePrivacyScreenKt.PrivacyToggleRow("Fotos de heces", "Permiso separado requerido · nunca aparecen en listas", shareBowelPhotos, false, true, (Function1) obj9, composer, 24630, 8);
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
