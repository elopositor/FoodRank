package com.foodrankchallenge.ui.screens.wellness;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: WellnessScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class WellnessScreenKt$WellnessTab$1$1$4$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    WellnessScreenKt$WellnessTab$1$1$4$1$1(Object obj) {
        super(1, obj, WellnessViewModel.class, "setAnxietyMorning", "setAnxietyMorning(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((WellnessViewModel) this.receiver).setAnxietyMorning(i);
    }
}
