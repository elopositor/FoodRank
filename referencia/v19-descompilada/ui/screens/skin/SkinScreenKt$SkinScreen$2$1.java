package com.foodrankchallenge.ui.screens.skin;

import com.foodrankchallenge.domain.model.PimpleType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SkinScreen.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class SkinScreenKt$SkinScreen$2$1 extends FunctionReferenceImpl implements Function1<PimpleType, Unit> {
    SkinScreenKt$SkinScreen$2$1(Object obj) {
        super(1, obj, SkinViewModel.class, "onPendingTypeToggle", "onPendingTypeToggle(Lcom/foodrankchallenge/domain/model/PimpleType;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PimpleType pimpleType) {
        invoke2(pimpleType);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(PimpleType p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((SkinViewModel) this.receiver).onPendingTypeToggle(p0);
    }
}
