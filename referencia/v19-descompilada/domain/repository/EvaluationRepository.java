package com.foodrankchallenge.domain.repository;

import com.foodrankchallenge.domain.model.Evaluation;
import com.foodrankchallenge.domain.model.RankingEntry;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: EvaluationRepository.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001JB\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H¦@¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00170\u000f2\u0006\u0010\u0014\u001a\u00020\u0006H&J$\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00100\u00032\u0006\u0010\u001a\u001a\u00020\u001bH¦@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00100\u0003H¦@¢\u0006\u0004\b\u001f\u0010 J\u001c\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00100\u0003H¦@¢\u0006\u0004\b\"\u0010 J\u001c\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00100\u0003H¦@¢\u0006\u0004\b$\u0010 J*\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\b0\u00032\u0006\u0010\u0014\u001a\u00020\u0006H¦@¢\u0006\u0004\b&\u0010'J\u0016\u0010(\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010'¨\u0006)"}, d2 = {"Lcom/foodrankchallenge/domain/repository/EvaluationRepository;", "", "submitEvaluation", "Lkotlin/Result;", "", "mealId", "", "scores", "", "", "note", "evaluatorName", "submitEvaluation-yxL6bBk", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEvaluationsForMeal", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/foodrankchallenge/domain/model/Evaluation;", "hasUserEvaluated", "", "userId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEvaluatedMealIdsFlow", "", "getDailyRanking", "Lcom/foodrankchallenge/domain/model/RankingEntry;", "date", "Ljava/util/Date;", "getDailyRanking-gIAlu-s", "(Ljava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWeeklyRanking", "getWeeklyRanking-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMonthlyRanking", "getMonthlyRanking-IoAF18A", "getGlobalRanking", "getGlobalRanking-IoAF18A", "getUserStats", "getUserStats-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEvaluationsGivenCount", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface EvaluationRepository {
    /* JADX INFO: renamed from: getDailyRanking-gIAlu-s */
    Object mo7105getDailyRankinggIAlus(Date date, Continuation<? super Result<? extends List<RankingEntry>>> continuation);

    Flow<Set<String>> getEvaluatedMealIdsFlow(String userId);

    Flow<List<Evaluation>> getEvaluationsForMeal(String mealId);

    Object getEvaluationsGivenCount(String str, Continuation<? super Integer> continuation);

    /* JADX INFO: renamed from: getGlobalRanking-IoAF18A */
    Object mo7106getGlobalRankingIoAF18A(Continuation<? super Result<? extends List<RankingEntry>>> continuation);

    /* JADX INFO: renamed from: getMonthlyRanking-IoAF18A */
    Object mo7107getMonthlyRankingIoAF18A(Continuation<? super Result<? extends List<RankingEntry>>> continuation);

    /* JADX INFO: renamed from: getUserStats-gIAlu-s */
    Object mo7108getUserStatsgIAlus(String str, Continuation<? super Result<? extends Map<String, ? extends Object>>> continuation);

    /* JADX INFO: renamed from: getWeeklyRanking-IoAF18A */
    Object mo7109getWeeklyRankingIoAF18A(Continuation<? super Result<? extends List<RankingEntry>>> continuation);

    Object hasUserEvaluated(String str, String str2, Continuation<? super Boolean> continuation);

    /* JADX INFO: renamed from: submitEvaluation-yxL6bBk */
    Object mo7110submitEvaluationyxL6bBk(String str, Map<String, Integer> map, String str2, String str3, Continuation<? super Result<Unit>> continuation);
}
