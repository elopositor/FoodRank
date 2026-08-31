package com.foodrankchallenge.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserParameterRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.data.repository.UserParameterRepositoryImpl", f = "UserParameterRepositoryImpl.kt", i = {0, 0, 0, 0}, l = {51, 63}, m = "savePreferences-0E7RQCE", n = {"userId", "prefs", "$this$savePreferences_0E7RQCE_u24lambda_u242", "batch"}, s = {"L$0", "L$1", "L$2", "L$3"})
final class UserParameterRepositoryImpl$savePreferences$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserParameterRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserParameterRepositoryImpl$savePreferences$1(UserParameterRepositoryImpl userParameterRepositoryImpl, Continuation<? super UserParameterRepositoryImpl$savePreferences$1> continuation) {
        super(continuation);
        this.this$0 = userParameterRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo7129savePreferences0E7RQCE = this.this$0.mo7129savePreferences0E7RQCE(null, null, this);
        return objMo7129savePreferences0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7129savePreferences0E7RQCE : Result.m7786boximpl(objMo7129savePreferences0E7RQCE);
    }
}
