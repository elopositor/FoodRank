package com.foodrankchallenge.ui.screens.digestive;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TabKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: DigestiveHistoryScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class DigestiveHistoryScreenKt$DigestiveHistoryScreen$2$2$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableIntState $selectedTab$delegate;
    final /* synthetic */ List<String> $tabs;

    DigestiveHistoryScreenKt$DigestiveHistoryScreen$2$2$1(List<String> list, MutableIntState mutableIntState) {
        this.$tabs = list;
        this.$selectedTab$delegate = mutableIntState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(int i, MutableIntState mutableIntState) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        Object obj;
        ComposerKt.sourceInformation(composer, "C*67@3136L19,67@3164L56,67@3093L128:DigestiveHistoryScreen.kt#f9gjzf");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-184555504, i, -1, "com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryScreen.<anonymous>.<anonymous>.<anonymous> (DigestiveHistoryScreen.kt:67)");
        }
        List<String> list = this.$tabs;
        final MutableIntState mutableIntState = this.$selectedTab$delegate;
        int i2 = 0;
        for (Object obj2 : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final String str = (String) obj2;
            final int i4 = i2;
            boolean z = DigestiveHistoryScreenKt.DigestiveHistoryScreen$lambda$2(mutableIntState) == i4;
            composer.startReplaceGroup(-155316204);
            ComposerKt.sourceInformation(composer, "CC(remember):DigestiveHistoryScreen.kt#9igjgp");
            boolean zChanged = composer.changed(i4);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryScreenKt$DigestiveHistoryScreen$2$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DigestiveHistoryScreenKt$DigestiveHistoryScreen$2$2$1.invoke$lambda$2$lambda$1$lambda$0(i4, mutableIntState);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            TabKt.m2603TabwqdebIU(z, (Function0) obj, null, false, ComposableLambdaKt.rememberComposableLambda(1934226244, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryScreenKt$DigestiveHistoryScreen$2$2$1$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i5) {
                    ComposerKt.sourceInformation(composer2, "C67@3196L10,67@3166L52:DigestiveHistoryScreen.kt#f9gjzf");
                    if ((i5 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1934226244, i5, -1, "com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigestiveHistoryScreen.kt:67)");
                    }
                    TextKt.m2717Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), null, 0L, 0L, null, composer, 24576, 492);
            i2 = i3;
            mutableIntState = mutableIntState;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
