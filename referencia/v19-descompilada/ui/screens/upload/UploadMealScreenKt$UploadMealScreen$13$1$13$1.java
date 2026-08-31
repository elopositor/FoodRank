package com.foodrankchallenge.ui.screens.upload;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: UploadMealScreen.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class UploadMealScreenKt$UploadMealScreen$13$1$13$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    UploadMealScreenKt$UploadMealScreen$13$1$13$1(Object obj) {
        super(1, obj, UploadMealViewModel.class, "onSatietyChanged", "onSatietyChanged(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((UploadMealViewModel) this.receiver).onSatietyChanged(i);
    }
}
