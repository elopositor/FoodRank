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
@DebugMetadata(c = "com.foodrankchallenge.data.repository.UserRepositoryImpl", f = "UserRepositoryImpl.kt", i = {}, l = {182}, m = "deleteUserData-gIAlu-s", n = {}, s = {})
final class UserRepositoryImpl$deleteUserData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserRepositoryImpl$deleteUserData$1(UserRepositoryImpl userRepositoryImpl, Continuation<? super UserRepositoryImpl$deleteUserData$1> continuation) {
        super(continuation);
        this.this$0 = userRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo7131deleteUserDatagIAlus = this.this$0.mo7131deleteUserDatagIAlus(null, this);
        return objMo7131deleteUserDatagIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7131deleteUserDatagIAlus : Result.m7786boximpl(objMo7131deleteUserDatagIAlus);
    }
}
