package com.foodrankchallenge.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: EvaluationRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.data.repository.EvaluationRepositoryImpl", f = "EvaluationRepositoryImpl.kt", i = {}, l = {132}, m = "getMonthlyRanking-IoAF18A", n = {}, s = {})
final class EvaluationRepositoryImpl$getMonthlyRanking$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EvaluationRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EvaluationRepositoryImpl$getMonthlyRanking$1(EvaluationRepositoryImpl evaluationRepositoryImpl, Continuation<? super EvaluationRepositoryImpl$getMonthlyRanking$1> continuation) {
        super(continuation);
        this.this$0 = evaluationRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo7107getMonthlyRankingIoAF18A = this.this$0.mo7107getMonthlyRankingIoAF18A(this);
        return objMo7107getMonthlyRankingIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7107getMonthlyRankingIoAF18A : Result.m7786boximpl(objMo7107getMonthlyRankingIoAF18A);
    }
}
