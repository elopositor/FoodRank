package com.foodrankchallenge.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ParameterRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.data.repository.ParameterRepositoryImpl", f = "ParameterRepositoryImpl.kt", i = {}, l = {97}, m = "reorderParameters-gIAlu-s", n = {}, s = {})
final class ParameterRepositoryImpl$reorderParameters$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ParameterRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ParameterRepositoryImpl$reorderParameters$1(ParameterRepositoryImpl parameterRepositoryImpl, Continuation<? super ParameterRepositoryImpl$reorderParameters$1> continuation) {
        super(continuation);
        this.this$0 = parameterRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo7120reorderParametersgIAlus = this.this$0.mo7120reorderParametersgIAlus(null, this);
        return objMo7120reorderParametersgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7120reorderParametersgIAlus : Result.m7786boximpl(objMo7120reorderParametersgIAlus);
    }
}
