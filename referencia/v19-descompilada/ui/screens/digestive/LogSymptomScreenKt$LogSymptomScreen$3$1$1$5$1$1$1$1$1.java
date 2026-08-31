package com.foodrankchallenge.ui.screens.digestive;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: LogSymptomScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class LogSymptomScreenKt$LogSymptomScreen$3$1$1$5$1$1$1$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    LogSymptomScreenKt$LogSymptomScreen$3$1$1$5$1$1$1$1$1(Object obj) {
        super(1, obj, LogSymptomViewModel.class, "onStressToggle", "onStressToggle(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ((LogSymptomViewModel) this.receiver).onStressToggle(z);
    }
}
