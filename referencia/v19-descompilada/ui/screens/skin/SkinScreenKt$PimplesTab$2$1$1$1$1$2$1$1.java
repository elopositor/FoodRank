package com.foodrankchallenge.ui.screens.skin;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SkinScreen.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class SkinScreenKt$PimplesTab$2$1$1$1$1$2$1$1 extends FunctionReferenceImpl implements Function2<Float, Float, Unit> {
    SkinScreenKt$PimplesTab$2$1$1$1$1$2$1$1(Object obj) {
        super(2, obj, SkinViewModel.class, "onFaceTap", "onFaceTap(FF)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
        invoke(f.floatValue(), f2.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f, float f2) {
        ((SkinViewModel) this.receiver).onFaceTap(f, f2);
    }
}
