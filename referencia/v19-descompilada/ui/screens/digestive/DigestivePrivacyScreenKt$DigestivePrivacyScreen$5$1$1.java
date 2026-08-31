package com.foodrankchallenge.ui.screens.digestive;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.unit.Dp;
import com.foodrankchallenge.domain.model.DigestivePrivacySettings;
import com.foodrankchallenge.domain.model.User;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: DigestivePrivacyScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ State<DigestivePrivacyUiState> $state$delegate;
    final /* synthetic */ DigestivePrivacyViewModel $viewModel;

    DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$1(DigestivePrivacyViewModel digestivePrivacyViewModel, State<DigestivePrivacyUiState> state) {
        this.$viewModel = digestivePrivacyViewModel;
        this.$state$delegate = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$2$lambda$1(DigestivePrivacyViewModel digestivePrivacyViewModel, final boolean z) {
        digestivePrivacyViewModel.onSettingChange(new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$1.invoke$lambda$4$lambda$2$lambda$1$lambda$0(z, (DigestivePrivacySettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DigestivePrivacySettings invoke$lambda$4$lambda$2$lambda$1$lambda$0(boolean z, DigestivePrivacySettings s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.copy((2045 & 1) != 0 ? s.shareWithPartner : z, (2045 & 2) != 0 ? s.partnerUserId : null, (2045 & 4) != 0 ? s.shareMeals : false, (2045 & 8) != 0 ? s.shareMealPhotos : false, (2045 & 16) != 0 ? s.shareSymptoms : false, (2045 & 32) != 0 ? s.shareBowelCount : false, (2045 & 64) != 0 ? s.shareBristol : false, (2045 & 128) != 0 ? s.shareBowelPhotos : false, (2045 & 256) != 0 ? s.shareGas : false, (2045 & 512) != 0 ? s.shareStatistics : false, (2045 & 1024) != 0 ? s.shareComments : false);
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
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C95@4372L812:DigestivePrivacyScreen.kt#f9gjzf");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2135659115, i, -1, "com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreen.<anonymous>.<anonymous>.<anonymous> (DigestivePrivacyScreen.kt:95)");
        }
        Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
        Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(12));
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
        ComposerKt.sourceInformationMarkerStart(composer, -1077197624, "C101@4762L68,96@4488L342:DigestivePrivacyScreen.kt#f9gjzf");
        boolean shareWithPartner = DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).getSettings().getShareWithPartner();
        composer.startReplaceGroup(1627827833);
        ComposerKt.sourceInformation(composer, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(digestivePrivacyViewModel);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$1.invoke$lambda$4$lambda$2$lambda$1(digestivePrivacyViewModel, ((Boolean) obj3).booleanValue());
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        DigestivePrivacyScreenKt.PrivacyToggleRow("Compartir con mi compañero/a", "Activa el acceso compartido", shareWithPartner, true, false, (Function1) obj, composer, 3126, 16);
        composer.startReplaceGroup(1627830959);
        ComposerKt.sourceInformation(composer, "107@5090L28,104@4915L229");
        if (DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).getSettings().getShareWithPartner()) {
            String partnerIdInput = DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).getPartnerIdInput();
            List<User> availableUsers = DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).getAvailableUsers();
            composer.startReplaceGroup(1627838289);
            ComposerKt.sourceInformation(composer, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(digestivePrivacyViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj2 = (KFunction) new DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$1$1$2$1(digestivePrivacyViewModel);
                composer.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue2;
            }
            composer.endReplaceGroup();
            DigestivePrivacyScreenKt.PartnerPicker(partnerIdInput, availableUsers, (Function1) ((KFunction) obj2), composer, 0);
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
