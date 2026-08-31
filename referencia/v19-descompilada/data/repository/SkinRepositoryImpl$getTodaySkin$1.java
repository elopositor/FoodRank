package com.foodrankchallenge.data.repository;

import androidx.core.view.MotionEventCompat;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SkinRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.data.repository.SkinRepositoryImpl", f = "SkinRepositoryImpl.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "getTodaySkin-0E7RQCE", n = {"userId", "date", "$this$getTodaySkin_0E7RQCE_u24lambda_u243"}, s = {"L$0", "L$1", "L$2"})
final class SkinRepositoryImpl$getTodaySkin$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SkinRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SkinRepositoryImpl$getTodaySkin$1(SkinRepositoryImpl skinRepositoryImpl, Continuation<? super SkinRepositoryImpl$getTodaySkin$1> continuation) {
        super(continuation);
        this.this$0 = skinRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo7124getTodaySkin0E7RQCE = this.this$0.mo7124getTodaySkin0E7RQCE(null, null, this);
        return objMo7124getTodaySkin0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7124getTodaySkin0E7RQCE : Result.m7786boximpl(objMo7124getTodaySkin0E7RQCE);
    }
}
