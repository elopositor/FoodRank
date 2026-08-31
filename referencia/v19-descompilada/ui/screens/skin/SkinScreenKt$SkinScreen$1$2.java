package com.foodrankchallenge.ui.screens.skin;

import androidx.compose.material3.TabKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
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

/* JADX INFO: compiled from: SkinScreen.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SkinScreenKt$SkinScreen$1$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableIntState $selectedTab$delegate;

    SkinScreenKt$SkinScreen$1$2(MutableIntState mutableIntState) {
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
        ComposerKt.sourceInformation(composer, "C*119@5830L19,119@5858L11,119@5787L83:SkinScreen.kt#spg31g");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1886486821, i, -1, "com.foodrankchallenge.ui.screens.skin.SkinScreen.<anonymous>.<anonymous> (SkinScreen.kt:118)");
        }
        boolean z = true;
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"Granitos", "Cremas"});
        final MutableIntState mutableIntState = this.$selectedTab$delegate;
        int i2 = 0;
        for (Object obj2 : listListOf) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final String str = (String) obj2;
            final int i4 = i2;
            boolean z2 = SkinScreenKt.SkinScreen$lambda$2(mutableIntState) == i4 ? z : false;
            composer.startReplaceGroup(492811531);
            ComposerKt.sourceInformation(composer, "CC(remember):SkinScreen.kt#9igjgp");
            boolean zChanged = composer.changed(i4);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$SkinScreen$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkinScreenKt$SkinScreen$1$2.invoke$lambda$2$lambda$1$lambda$0(i4, mutableIntState);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            TabKt.m2603TabwqdebIU(z2, (Function0) obj, null, false, ComposableLambdaKt.rememberComposableLambda(-1711756529, z, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.skin.SkinScreenKt$SkinScreen$1$2$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i5) {
                    ComposerKt.sourceInformation(composer2, "C119@5860L7:SkinScreen.kt#spg31g");
                    if ((i5 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1711756529, i5, -1, "com.foodrankchallenge.ui.screens.skin.SkinScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkinScreen.kt:119)");
                    }
                    TextKt.m2717Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), null, 0L, 0L, null, composer, 24576, 492);
            i2 = i3;
            z = z;
            mutableIntState = mutableIntState;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
