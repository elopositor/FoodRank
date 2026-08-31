package com.foodrankchallenge.ui.screens.feed;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.foodrankchallenge.domain.model.Meal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedScreen.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class FeedScreenKt$FeedScreen$2$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Meal $meal;
    final /* synthetic */ MutableState<Meal> $mealPendingDelete$delegate;
    final /* synthetic */ State<FeedUiState> $uiState$delegate;
    final /* synthetic */ FeedViewModel $viewModel;

    FeedScreenKt$FeedScreen$2$2(FeedViewModel feedViewModel, Meal meal, MutableState<Meal> mutableState, State<FeedUiState> state) {
        this.$viewModel = feedViewModel;
        this.$meal = meal;
        this.$mealPendingDelete$delegate = mutableState;
        this.$uiState$delegate = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(FeedViewModel feedViewModel, Meal meal, MutableState mutableState) {
        FeedViewModel.deleteMeal$default(feedViewModel, meal.getId(), null, 2, null);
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
        ComposerKt.sourceInformation(composer, "C41@1765L126,45@1981L11,45@1937L62,46@2018L264,40@1727L555:FeedScreen.kt#spoif7");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(398638013, i, -1, "com.foodrankchallenge.ui.screens.feed.FeedScreen.<anonymous>.<anonymous> (FeedScreen.kt:40)");
        }
        composer.startReplaceGroup(1557967223);
        ComposerKt.sourceInformation(composer, "CC(remember):FeedScreen.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(this.$viewModel) | composer.changedInstance(this.$meal);
        final FeedViewModel feedViewModel = this.$viewModel;
        final Meal meal = this.$meal;
        final MutableState<Meal> mutableState = this.$mealPendingDelete$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$2$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeedScreenKt$FeedScreen$2$2.invoke$lambda$1$lambda$0(feedViewModel, meal, mutableState);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        Function0 function0 = (Function0) obj;
        composer.endReplaceGroup();
        ButtonColors buttonColorsM1833buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m1833buttonColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError(), 0L, 0L, 0L, composer, ButtonDefaults.$stable << 12, 14);
        final Meal meal2 = this.$meal;
        final State<FeedUiState> state = this.$uiState$delegate;
        ButtonKt.Button(function0, null, false, null, buttonColorsM1833buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-683304499, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.feed.FeedScreenKt$FeedScreen$2$2.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                invoke(rowScope, composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(RowScope Button, Composer composer2, int i2) {
                Intrinsics.checkNotNullParameter(Button, "$this$Button");
                ComposerKt.sourceInformation(composer2, "C:FeedScreen.kt#spoif7");
                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                    composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-683304499, i2, -1, "com.foodrankchallenge.ui.screens.feed.FeedScreen.<anonymous>.<anonymous>.<anonymous> (FeedScreen.kt:47)");
                }
                if (Intrinsics.areEqual(FeedScreenKt.FeedScreen$lambda$2(state).getDeletingMealId(), meal2.getId())) {
                    composer2.startReplaceGroup(662063159);
                    ComposerKt.sourceInformation(composer2, "48@2105L67");
                    ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), 0L, Dp.m6666constructorimpl(2), 0L, 0, composer2, 390, 26);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(662181610);
                    ComposerKt.sourceInformation(composer2, "50@2226L16");
                    TextKt.m2717Text4IGK_g("Eliminar", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 6, 0, 131070);
                    composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }, composer, 54), composer, 805306368, 494);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
