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
@DebugMetadata(c = "com.foodrankchallenge.data.repository.UserParameterRepositoryImpl", f = "UserParameterRepositoryImpl.kt", i = {0}, l = {69, 70}, m = "resetToDefaults-gIAlu-s", n = {"batch"}, s = {"L$0"})
final class UserParameterRepositoryImpl$resetToDefaults$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserParameterRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserParameterRepositoryImpl$resetToDefaults$1(UserParameterRepositoryImpl userParameterRepositoryImpl, Continuation<? super UserParameterRepositoryImpl$resetToDefaults$1> continuation) {
        super(continuation);
        this.this$0 = userParameterRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo7128resetToDefaultsgIAlus = this.this$0.mo7128resetToDefaultsgIAlus(null, this);
        return objMo7128resetToDefaultsgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7128resetToDefaultsgIAlus : Result.m7786boximpl(objMo7128resetToDefaultsgIAlus);
    }
}
