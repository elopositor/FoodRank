package com.foodrankchallenge.ui.screens.digestive;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: LogGasScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class LogGasScreenKt$LogGasScreen$3$1$1$6$1$1$3$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    LogGasScreenKt$LogGasScreen$3$1$1$6$1$1$3$1(Object obj) {
        super(1, obj, LogGasViewModel.class, "onBloatingChange", "onBloatingChange(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ((LogGasViewModel) this.receiver).onBloatingChange(z);
    }
}
