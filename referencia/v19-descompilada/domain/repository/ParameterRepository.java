package com.foodrankchallenge.domain.repository;

import com.foodrankchallenge.domain.model.EvaluationParameter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ParameterRepository.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u001e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u000e\u0010\fJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0004\b\u0012\u0010\u0013J$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H¦@¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\bH¦@¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/foodrankchallenge/domain/repository/ParameterRepository;", "", "getActiveParameters", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "getAllParameters", "createParameter", "Lkotlin/Result;", "", "parameter", "createParameter-gIAlu-s", "(Lcom/foodrankchallenge/domain/model/EvaluationParameter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateParameter", "updateParameter-gIAlu-s", "deleteParameter", "parameterId", "", "deleteParameter-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reorderParameters", "parameters", "reorderParameters-gIAlu-s", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initializeDefaultsIfNeeded", "initializeDefaultsIfNeeded-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ParameterRepository {
    /* JADX INFO: renamed from: createParameter-gIAlu-s */
    Object mo7117createParametergIAlus(EvaluationParameter evaluationParameter, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: deleteParameter-gIAlu-s */
    Object mo7118deleteParametergIAlus(String str, Continuation<? super Result<Unit>> continuation);

    Flow<List<EvaluationParameter>> getActiveParameters();

    Flow<List<EvaluationParameter>> getAllParameters();

    /* JADX INFO: renamed from: initializeDefaultsIfNeeded-IoAF18A */
    Object mo7119initializeDefaultsIfNeededIoAF18A(Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: reorderParameters-gIAlu-s */
    Object mo7120reorderParametersgIAlus(List<EvaluationParameter> list, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: updateParameter-gIAlu-s */
    Object mo7121updateParametergIAlus(EvaluationParameter evaluationParameter, Continuation<? super Result<Unit>> continuation);
}
