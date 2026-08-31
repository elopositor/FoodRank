package com.foodrankchallenge.ui.screens.history;

import androidx.compose.material3.TabKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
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
import com.foodrankchallenge.domain.model.MealType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: UserHistoryScreen.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class UserHistoryScreenKt$UserHistoryScreen$3$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ State<UserHistoryUiState> $uiState$delegate;
    final /* synthetic */ UserHistoryViewModel $viewModel;

    UserHistoryScreenKt$UserHistoryScreen$3$1$1(UserHistoryViewModel userHistoryViewModel, State<UserHistoryUiState> state) {
        this.$viewModel = userHistoryViewModel;
        this.$uiState$delegate = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(UserHistoryViewModel userHistoryViewModel) {
        userHistoryViewModel.setFilter(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3$lambda$2(UserHistoryViewModel userHistoryViewModel, MealType mealType) {
        userHistoryViewModel.setFilter(mealType);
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
        ComposerKt.sourceInformation(composer, "C53@2104L29,52@2027L153,*57@2333L29,58@2395L45,56@2252L189:UserHistoryScreen.kt#dzr9wr");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1885934082, i, -1, "com.foodrankchallenge.ui.screens.history.UserHistoryScreen.<anonymous>.<anonymous>.<anonymous> (UserHistoryScreen.kt:52)");
        }
        boolean z = UserHistoryScreenKt.UserHistoryScreen$lambda$0(this.$uiState$delegate).getSelectedFilter() == null;
        composer.startReplaceGroup(832950518);
        ComposerKt.sourceInformation(composer, "CC(remember):UserHistoryScreen.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(this.$viewModel);
        final UserHistoryViewModel userHistoryViewModel = this.$viewModel;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UserHistoryScreenKt$UserHistoryScreen$3$1$1.invoke$lambda$1$lambda$0(userHistoryViewModel);
                }
            };
            composer.updateRememberedValue(obj);
        } else {
            obj = objRememberedValue;
        }
        composer.endReplaceGroup();
        String str = "CC(remember):UserHistoryScreen.kt#9igjgp";
        TabKt.m2603TabwqdebIU(z, (Function0) obj, null, false, ComposableSingletons$UserHistoryScreenKt.INSTANCE.m7303getLambda2$app_debug(), null, 0L, 0L, null, composer, 24576, 492);
        EnumEntries<MealType> entries = MealType.getEntries();
        final UserHistoryViewModel userHistoryViewModel2 = this.$viewModel;
        State<UserHistoryUiState> state = this.$uiState$delegate;
        Iterator<MealType> it = entries.iterator();
        while (it.hasNext()) {
            final MealType next = it.next();
            boolean z2 = UserHistoryScreenKt.UserHistoryScreen$lambda$0(state).getSelectedFilter() == next;
            composer.startReplaceGroup(1320825365);
            String str2 = str;
            ComposerKt.sourceInformation(composer, str2);
            boolean zChangedInstance2 = composer.changedInstance(userHistoryViewModel2) | composer.changed(next);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UserHistoryScreenKt$UserHistoryScreen$3$1$1.invoke$lambda$4$lambda$3$lambda$2(userHistoryViewModel2, next);
                    }
                };
                composer.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue2;
            }
            composer.endReplaceGroup();
            str = str2;
            TabKt.m2603TabwqdebIU(z2, (Function0) obj2, null, false, ComposableLambdaKt.rememberComposableLambda(-2037508408, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryScreenKt$UserHistoryScreen$3$1$1$2$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    ComposerKt.sourceInformation(composer2, "C58@2397L41:UserHistoryScreen.kt#dzr9wr");
                    if ((i2 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2037508408, i2, -1, "com.foodrankchallenge.ui.screens.history.UserHistoryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UserHistoryScreen.kt:58)");
                    }
                    TextKt.m2717Text4IGK_g(next.getEmoji() + " " + next.getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), null, 0L, 0L, null, composer, 24576, 492);
            state = state;
            userHistoryViewModel2 = userHistoryViewModel2;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
