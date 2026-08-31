package com.foodrankchallenge.ui.screens.profile;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.ListItemKt;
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
import com.foodrankchallenge.domain.model.User;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class ProfileScreenKt$ProfileScreen$11$1$1$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Function0<Unit> $onOpenAdmin;
    final /* synthetic */ Function1<String, Unit> $onOpenHistory;
    final /* synthetic */ Function0<Unit> $onOpenParameters;
    final /* synthetic */ Function0<Unit> $onOpenStats;
    final /* synthetic */ State<ProfileUiState> $uiState$delegate;
    final /* synthetic */ User $user;

    /* JADX WARN: Multi-variable type inference failed */
    ProfileScreenKt$ProfileScreen$11$1$1$2(Function0<Unit> function0, Function1<? super String, Unit> function1, State<ProfileUiState> state, Function0<Unit> function2, User user, Function0<Unit> function3) {
        this.$onOpenStats = function0;
        this.$onOpenHistory = function1;
        this.$uiState$delegate = state;
        this.$onOpenParameters = function2;
        this.$user = user;
        this.$onOpenAdmin = function3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$1$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$3$lambda$2(Function1 function1, State state) {
        String id;
        User user = ProfileScreenKt.ProfileScreen$lambda$4(state).getUser();
        if (user == null || (id = user.getId()) == null) {
            id = "";
        }
        function1.invoke(id);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$5$lambda$4(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7$lambda$6(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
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
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C184@7921L2025:ProfileScreen.kt#yfurbq");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(279413645, i, -1, "com.foodrankchallenge.ui.screens.profile.ProfileScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProfileScreen.kt:184)");
        }
        final Function0<Unit> function1 = this.$onOpenStats;
        final Function1<String, Unit> function2 = this.$onOpenHistory;
        final State<ProfileUiState> state = this.$uiState$delegate;
        final Function0<Unit> function3 = this.$onOpenParameters;
        User user = this.$user;
        final Function0<Unit> function4 = this.$onOpenAdmin;
        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
        Modifier.Companion companion = Modifier.INSTANCE;
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
        int i2 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
        int i4 = ((0 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart(composer, -1276039931, "C189@8282L17,185@7954L371,191@8350L19,196@8717L41,192@8394L390,198@8809L19,203@9185L22,199@8853L380:ProfileScreen.kt#yfurbq");
        Modifier.Companion companion2 = Modifier.INSTANCE;
        composer.startReplaceGroup(513035293);
        ComposerKt.sourceInformation(composer, "CC(remember):ProfileScreen.kt#9igjgp");
        boolean zChanged = composer.changed(function1);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$11$1$1$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProfileScreenKt$ProfileScreen$11$1$1$2.invoke$lambda$8$lambda$1$lambda$0(function1);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        ListItemKt.m2219ListItemHXNGIdc(ComposableSingletons$ProfileScreenKt.INSTANCE.m7377getLambda7$app_debug(), ClickableKt.m272clickableXHw0xAI$default(companion2, false, null, null, (Function0) obj, 7, null), null, null, ComposableSingletons$ProfileScreenKt.INSTANCE.m7378getLambda8$app_debug(), ComposableSingletons$ProfileScreenKt.INSTANCE.m7379getLambda9$app_debug(), null, 0.0f, 0.0f, composer, 221190, 460);
        DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
        Modifier.Companion companion3 = Modifier.INSTANCE;
        composer.startReplaceGroup(513049237);
        ComposerKt.sourceInformation(composer, "CC(remember):ProfileScreen.kt#9igjgp");
        boolean zChanged2 = composer.changed(function2) | composer.changed(state);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$11$1$1$2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProfileScreenKt$ProfileScreen$11$1$1$2.invoke$lambda$8$lambda$3$lambda$2(function2, state);
                }
            };
            composer.updateRememberedValue(obj2);
        } else {
            obj2 = objRememberedValue2;
        }
        composer.endReplaceGroup();
        ListItemKt.m2219ListItemHXNGIdc(ComposableSingletons$ProfileScreenKt.INSTANCE.m7361getLambda10$app_debug(), ClickableKt.m272clickableXHw0xAI$default(companion3, false, null, null, (Function0) obj2, 7, null), null, null, ComposableSingletons$ProfileScreenKt.INSTANCE.m7362getLambda11$app_debug(), ComposableSingletons$ProfileScreenKt.INSTANCE.m7363getLambda12$app_debug(), null, 0.0f, 0.0f, composer, 221190, 460);
        DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
        Modifier.Companion companion4 = Modifier.INSTANCE;
        composer.startReplaceGroup(513064194);
        ComposerKt.sourceInformation(composer, "CC(remember):ProfileScreen.kt#9igjgp");
        boolean zChanged3 = composer.changed(function3);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            obj3 = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$11$1$1$2$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProfileScreenKt$ProfileScreen$11$1$1$2.invoke$lambda$8$lambda$5$lambda$4(function3);
                }
            };
            composer.updateRememberedValue(obj3);
        } else {
            obj3 = objRememberedValue3;
        }
        composer.endReplaceGroup();
        ListItemKt.m2219ListItemHXNGIdc(ComposableSingletons$ProfileScreenKt.INSTANCE.m7364getLambda13$app_debug(), ClickableKt.m272clickableXHw0xAI$default(companion4, false, null, null, (Function0) obj3, 7, null), null, null, ComposableSingletons$ProfileScreenKt.INSTANCE.m7365getLambda14$app_debug(), ComposableSingletons$ProfileScreenKt.INSTANCE.m7366getLambda15$app_debug(), null, 0.0f, 0.0f, composer, 221190, 460);
        composer.startReplaceGroup(513067174);
        ComposerKt.sourceInformation(composer, "206@9306L19,211@9851L17,207@9354L544");
        if (user.isAdmin()) {
            DividerKt.m2096HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
            Modifier.Companion companion5 = Modifier.INSTANCE;
            composer.startReplaceGroup(513085501);
            ComposerKt.sourceInformation(composer, "CC(remember):ProfileScreen.kt#9igjgp");
            boolean zChanged4 = composer.changed(function4);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                obj4 = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$11$1$1$2$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProfileScreenKt$ProfileScreen$11$1$1$2.invoke$lambda$8$lambda$7$lambda$6(function4);
                    }
                };
                composer.updateRememberedValue(obj4);
            } else {
                obj4 = objRememberedValue4;
            }
            composer.endReplaceGroup();
            ListItemKt.m2219ListItemHXNGIdc(ComposableSingletons$ProfileScreenKt.INSTANCE.m7367getLambda16$app_debug(), ClickableKt.m272clickableXHw0xAI$default(companion5, false, null, null, (Function0) obj4, 7, null), null, null, ComposableSingletons$ProfileScreenKt.INSTANCE.m7368getLambda17$app_debug(), ComposableSingletons$ProfileScreenKt.INSTANCE.m7369getLambda18$app_debug(), null, 0.0f, 0.0f, composer, 221190, 460);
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
