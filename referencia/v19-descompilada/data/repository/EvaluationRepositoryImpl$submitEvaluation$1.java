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
@DebugMetadata(c = "com.foodrankchallenge.data.repository.EvaluationRepositoryImpl", f = "EvaluationRepositoryImpl.kt", i = {0, 0, 0, 0, 0, 0}, l = {42, 73}, m = "submitEvaluation-yxL6bBk", n = {"mealId", "scores", "note", "evaluatorName", "$this$submitEvaluation_yxL6bBk_u24lambda_u241", "uid"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
final class EvaluationRepositoryImpl$submitEvaluation$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EvaluationRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EvaluationRepositoryImpl$submitEvaluation$1(EvaluationRepositoryImpl evaluationRepositoryImpl, Continuation<? super EvaluationRepositoryImpl$submitEvaluation$1> continuation) {
        super(continuation);
        this.this$0 = evaluationRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo7110submitEvaluationyxL6bBk = this.this$0.mo7110submitEvaluationyxL6bBk(null, null, null, null, this);
        return objMo7110submitEvaluationyxL6bBk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7110submitEvaluationyxL6bBk : Result.m7786boximpl(objMo7110submitEvaluationyxL6bBk);
    }
}
