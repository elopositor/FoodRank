package com.foodrankchallenge.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DigestiveRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.data.repository.DigestiveRepositoryImpl", f = "DigestiveRepositoryImpl.kt", i = {0, 0, 0}, l = {223}, m = "getMealDigestiveData-0E7RQCE", n = {"userId", "mealId", "$this$getMealDigestiveData_0E7RQCE_u24lambda_u2410"}, s = {"L$0", "L$1", "L$2"})
final class DigestiveRepositoryImpl$getMealDigestiveData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DigestiveRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DigestiveRepositoryImpl$getMealDigestiveData$1(DigestiveRepositoryImpl digestiveRepositoryImpl, Continuation<? super DigestiveRepositoryImpl$getMealDigestiveData$1> continuation) {
        super(continuation);
        this.this$0 = digestiveRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo7089getMealDigestiveData0E7RQCE = this.this$0.mo7089getMealDigestiveData0E7RQCE(null, null, this);
        return objMo7089getMealDigestiveData0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7089getMealDigestiveData0E7RQCE : Result.m7786boximpl(objMo7089getMealDigestiveData0E7RQCE);
    }
}
