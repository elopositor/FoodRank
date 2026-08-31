package com.foodrankchallenge.domain.repository;

import com.foodrankchallenge.domain.model.AiEvaluation;
import com.foodrankchallenge.domain.model.EvaluationParameter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AiEvaluationRepository.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001JF\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH¦@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/foodrankchallenge/domain/repository/AiEvaluationRepository;", "", "evaluateMeal", "Lkotlin/Result;", "Lcom/foodrankchallenge/domain/model/AiEvaluation;", "mealId", "", "photoUrl", "mealType", "comment", "parameters", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "evaluateMeal-hUnOzRk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAiEvaluation", "getAiEvaluation-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AiEvaluationRepository {

    /* JADX INFO: compiled from: AiEvaluationRepository.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: evaluateMeal-hUnOzRk$default, reason: not valid java name */
        public static /* synthetic */ Object m7145evaluateMealhUnOzRk$default(AiEvaluationRepository aiEvaluationRepository, String str, String str2, String str3, String str4, List list, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return aiEvaluationRepository.mo7077evaluateMealhUnOzRk(str, str2, str3, (i & 8) != 0 ? "" : str4, list, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: evaluateMeal-hUnOzRk");
        }
    }

    /* JADX INFO: renamed from: evaluateMeal-hUnOzRk */
    Object mo7077evaluateMealhUnOzRk(String str, String str2, String str3, String str4, List<EvaluationParameter> list, Continuation<? super Result<AiEvaluation>> continuation);

    /* JADX INFO: renamed from: getAiEvaluation-gIAlu-s */
    Object mo7078getAiEvaluationgIAlus(String str, Continuation<? super Result<AiEvaluation>> continuation);
}
