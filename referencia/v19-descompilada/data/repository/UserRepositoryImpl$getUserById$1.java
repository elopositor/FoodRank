package com.foodrankchallenge.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.data.repository.UserRepositoryImpl", f = "UserRepositoryImpl.kt", i = {}, l = {68}, m = "getUserById-gIAlu-s", n = {}, s = {})
final class UserRepositoryImpl$getUserById$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserRepositoryImpl$getUserById$1(UserRepositoryImpl userRepositoryImpl, Continuation<? super UserRepositoryImpl$getUserById$1> continuation) {
        super(continuation);
        this.this$0 = userRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo7133getUserByIdgIAlus = this.this$0.mo7133getUserByIdgIAlus(null, this);
        return objMo7133getUserByIdgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7133getUserByIdgIAlus : Result.m7786boximpl(objMo7133getUserByIdgIAlus);
    }
}
