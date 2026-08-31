package com.foodrankchallenge.ui.screens.digestive;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogSymptomScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class LogSymptomScreenKt$LogSymptomScreen$3$1$1$4$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    LogSymptomScreenKt$LogSymptomScreen$3$1$1$4$1$1(Object obj) {
        super(1, obj, LogSymptomViewModel.class, "onDurationChange", "onDurationChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) throws IOException {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((LogSymptomViewModel) this.receiver).onDurationChange(p0);
    }
}
