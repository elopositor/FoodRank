package com.foodrankchallenge.ui.screens.stats;

import androidx.compose.material3.TabKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: StatsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class StatsScreenKt$StatsScreen$2$2$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableIntState $selectedTab$delegate;

    StatsScreenKt$StatsScreen$2$2$1(MutableIntState mutableIntState) {
        this.$selectedTab$delegate = mutableIntState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(2);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        Object obj;
        Object obj2;
        Object obj3;
        ComposerKt.sourceInformation(composer, "C66@2629L19,66@2586L113,68@2759L19,68@2716L112,70@2888L19,70@2845L120:StatsScreen.kt#xhrom8");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1872542708, i, -1, "com.foodrankchallenge.ui.screens.stats.StatsScreen.<anonymous>.<anonymous>.<anonymous> (StatsScreen.kt:66)");
        }
        boolean z = StatsScreenKt.StatsScreen$lambda$2(this.$selectedTab$delegate) == 0;
        composer.startReplaceGroup(1132657837);
        ComposerKt.sourceInformation(composer, "CC(remember):StatsScreen.kt#9igjgp");
        final MutableIntState mutableIntState = this.$selectedTab$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.stats.StatsScreenKt$StatsScreen$2$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StatsScreenKt$StatsScreen$2$2$1.invoke$lambda$1$lambda$0(mutableIntState);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        TabKt.m2603TabwqdebIU(z, (Function0) obj, null, false, ComposableSingletons$StatsScreenKt.INSTANCE.m7428getLambda3$app_debug(), null, 0L, 0L, null, composer, 24624, 492);
        boolean z2 = StatsScreenKt.StatsScreen$lambda$2(this.$selectedTab$delegate) == 1;
        composer.startReplaceGroup(1132661997);
        ComposerKt.sourceInformation(composer, "CC(remember):StatsScreen.kt#9igjgp");
        final MutableIntState mutableIntState2 = this.$selectedTab$delegate;
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.stats.StatsScreenKt$StatsScreen$2$2$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StatsScreenKt$StatsScreen$2$2$1.invoke$lambda$3$lambda$2(mutableIntState2);
                }
            };
            composer.updateRememberedValue(obj2);
        } else {
            obj2 = objRememberedValue2;
        }
        composer.endReplaceGroup();
        TabKt.m2603TabwqdebIU(z2, (Function0) obj2, null, false, ComposableSingletons$StatsScreenKt.INSTANCE.m7429getLambda4$app_debug(), null, 0L, 0L, null, composer, 24624, 492);
        boolean z3 = StatsScreenKt.StatsScreen$lambda$2(this.$selectedTab$delegate) == 2;
        composer.startReplaceGroup(1132666125);
        ComposerKt.sourceInformation(composer, "CC(remember):StatsScreen.kt#9igjgp");
        final MutableIntState mutableIntState3 = this.$selectedTab$delegate;
        Object objRememberedValue3 = composer.rememberedValue();
        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            obj3 = new Function0() { // from class: com.foodrankchallenge.ui.screens.stats.StatsScreenKt$StatsScreen$2$2$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StatsScreenKt$StatsScreen$2$2$1.invoke$lambda$5$lambda$4(mutableIntState3);
                }
            };
            composer.updateRememberedValue(obj3);
        } else {
            obj3 = objRememberedValue3;
        }
        composer.endReplaceGroup();
        TabKt.m2603TabwqdebIU(z3, (Function0) obj3, null, false, ComposableSingletons$StatsScreenKt.INSTANCE.m7430getLambda5$app_debug(), null, 0L, 0L, null, composer, 24624, 492);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
