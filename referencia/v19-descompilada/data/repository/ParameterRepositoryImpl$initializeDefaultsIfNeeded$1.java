package com.foodrankchallenge.data.repository;

import com.google.api.Endpoint;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ParameterRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.data.repository.ParameterRepositoryImpl", f = "ParameterRepositoryImpl.kt", i = {0}, l = {Endpoint.TARGET_FIELD_NUMBER, 108}, m = "initializeDefaultsIfNeeded-IoAF18A", n = {"$this$initializeDefaultsIfNeeded_IoAF18A_u24lambda_u247"}, s = {"L$0"})
final class ParameterRepositoryImpl$initializeDefaultsIfNeeded$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ParameterRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ParameterRepositoryImpl$initializeDefaultsIfNeeded$1(ParameterRepositoryImpl parameterRepositoryImpl, Continuation<? super ParameterRepositoryImpl$initializeDefaultsIfNeeded$1> continuation) {
        super(continuation);
        this.this$0 = parameterRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo7119initializeDefaultsIfNeededIoAF18A = this.this$0.mo7119initializeDefaultsIfNeededIoAF18A(this);
        return objMo7119initializeDefaultsIfNeededIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7119initializeDefaultsIfNeededIoAF18A : Result.m7786boximpl(objMo7119initializeDefaultsIfNeededIoAF18A);
    }
}
