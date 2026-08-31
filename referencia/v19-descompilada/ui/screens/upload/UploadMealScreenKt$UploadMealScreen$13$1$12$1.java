package com.foodrankchallenge.ui.screens.upload;

import com.foodrankchallenge.domain.model.MealQuantity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadMealScreen.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class UploadMealScreenKt$UploadMealScreen$13$1$12$1 extends FunctionReferenceImpl implements Function1<MealQuantity, Unit> {
    UploadMealScreenKt$UploadMealScreen$13$1$12$1(Object obj) {
        super(1, obj, UploadMealViewModel.class, "onQuantityChanged", "onQuantityChanged(Lcom/foodrankchallenge/domain/model/MealQuantity;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(MealQuantity mealQuantity) {
        invoke2(mealQuantity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(MealQuantity p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((UploadMealViewModel) this.receiver).onQuantityChanged(p0);
    }
}
