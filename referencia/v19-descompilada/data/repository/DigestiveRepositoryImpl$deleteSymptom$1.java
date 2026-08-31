package com.foodrankchallenge.data.repository;

import androidx.core.location.LocationRequestCompat;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DigestiveRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.data.repository.DigestiveRepositoryImpl", f = "DigestiveRepositoryImpl.kt", i = {}, l = {LocationRequestCompat.QUALITY_LOW_POWER}, m = "deleteSymptom-0E7RQCE", n = {}, s = {})
final class DigestiveRepositoryImpl$deleteSymptom$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DigestiveRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DigestiveRepositoryImpl$deleteSymptom$1(DigestiveRepositoryImpl digestiveRepositoryImpl, Continuation<? super DigestiveRepositoryImpl$deleteSymptom$1> continuation) {
        super(continuation);
        this.this$0 = digestiveRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo7088deleteSymptom0E7RQCE = this.this$0.mo7088deleteSymptom0E7RQCE(null, null, this);
        return objMo7088deleteSymptom0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7088deleteSymptom0E7RQCE : Result.m7786boximpl(objMo7088deleteSymptom0E7RQCE);
    }
}
