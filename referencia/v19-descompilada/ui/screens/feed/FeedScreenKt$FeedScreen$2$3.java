package com.foodrankchallenge.ui.screens.feed;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.foodrankchallenge.domain.model.Meal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FeedScreen.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class FeedScreenKt$FeedScreen$2$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Meal> $mealPendingDelete$delegate;

    FeedScreenKt$FeedScreen$2$3(MutableState<Meal> mutableState) {
        this.$mealPendingDelete$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        Object obj;
        ComposerKt.sourceInformation(composer, "C55@2365L28,55@2344L71:FeedScreen.kt#spoif7");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-469289349, i, -1, "com.foodrankchallenge.ui.screens.feed.FeedScreen.<anonymous>.<anonymous> (FeedScreen.kt:55)");
        }
        composer.startReplaceGroup(1557986325);
        ComposerKt.sourceInformation(composer, "CC(remember):FeedScreen.kt#9igjgp");
        final MutableState<Meal> mutableState = this.$mealPendingDelete$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$2$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeedScreenKt$FeedScreen$2$3.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) obj, null, false, null, null, null, null, null, null, ComposableSingletons$FeedScreenKt.INSTANCE.m7288getLambda1$app_debug(), composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
