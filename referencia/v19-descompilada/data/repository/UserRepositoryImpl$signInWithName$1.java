package com.foodrankchallenge.data.repository;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.data.repository.UserRepositoryImpl", f = "UserRepositoryImpl.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 3, 4, 4, 5, 5}, l = {100, 105, 108, 119, 121, 123}, m = "signInWithName-gIAlu-s", n = {HintConstants.AUTOFILL_HINT_NAME, "$this$signInWithName_gIAlu_s_u24lambda_u247", HintConstants.AUTOFILL_HINT_NAME, "$this$signInWithName_gIAlu_s_u24lambda_u247", HintConstants.AUTOFILL_HINT_NAME, "$this$signInWithName_gIAlu_s_u24lambda_u247", HintConstants.AUTOFILL_HINT_NAME, "$this$signInWithName_gIAlu_s_u24lambda_u247", "uid", HintConstants.AUTOFILL_HINT_NAME, "uid", HintConstants.AUTOFILL_HINT_NAME, "uid"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1"})
final class UserRepositoryImpl$signInWithName$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserRepositoryImpl$signInWithName$1(UserRepositoryImpl userRepositoryImpl, Continuation<? super UserRepositoryImpl$signInWithName$1> continuation) {
        super(continuation);
        this.this$0 = userRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo7134signInWithNamegIAlus = this.this$0.mo7134signInWithNamegIAlus(null, this);
        return objMo7134signInWithNamegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7134signInWithNamegIAlus : Result.m7786boximpl(objMo7134signInWithNamegIAlus);
    }
}
