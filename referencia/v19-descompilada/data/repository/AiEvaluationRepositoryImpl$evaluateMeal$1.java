package com.foodrankchallenge.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AiEvaluationRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.data.repository.AiEvaluationRepositoryImpl", f = "AiEvaluationRepositoryImpl.kt", i = {}, l = {42}, m = "evaluateMeal-hUnOzRk", n = {}, s = {})
final class AiEvaluationRepositoryImpl$evaluateMeal$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AiEvaluationRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiEvaluationRepositoryImpl$evaluateMeal$1(AiEvaluationRepositoryImpl aiEvaluationRepositoryImpl, Continuation<? super AiEvaluationRepositoryImpl$evaluateMeal$1> continuation) {
        super(continuation);
        this.this$0 = aiEvaluationRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo7077evaluateMealhUnOzRk = this.this$0.mo7077evaluateMealhUnOzRk(null, null, null, null, null, this);
        return objMo7077evaluateMealhUnOzRk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7077evaluateMealhUnOzRk : Result.m7786boximpl(objMo7077evaluateMealhUnOzRk);
    }
}
