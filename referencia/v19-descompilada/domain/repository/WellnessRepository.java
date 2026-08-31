package com.foodrankchallenge.domain.repository;

import com.foodrankchallenge.domain.model.BodyEntry;
import com.foodrankchallenge.domain.model.WellnessEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: WellnessRepository.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H¦@¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00110\u00102\u0006\u0010\u0005\u001a\u00020\u0006H&J&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u0014\u0010\u0015J(\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0017\u0010\u000eJ\u001c\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00110\u00102\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0019"}, d2 = {"Lcom/foodrankchallenge/domain/repository/WellnessRepository;", "", "saveWellnessEntry", "Lkotlin/Result;", "", "userId", "", "entry", "Lcom/foodrankchallenge/domain/model/WellnessEntry;", "saveWellnessEntry-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/WellnessEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTodayWellness", "date", "getTodayWellness-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWellnessHistory", "Lkotlinx/coroutines/flow/Flow;", "", "saveBodyEntry", "Lcom/foodrankchallenge/domain/model/BodyEntry;", "saveBodyEntry-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/BodyEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTodayBody", "getTodayBody-0E7RQCE", "getBodyHistory", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WellnessRepository {
    Flow<List<BodyEntry>> getBodyHistory(String userId);

    /* JADX INFO: renamed from: getTodayBody-0E7RQCE */
    Object mo7137getTodayBody0E7RQCE(String str, String str2, Continuation<? super Result<BodyEntry>> continuation);

    /* JADX INFO: renamed from: getTodayWellness-0E7RQCE */
    Object mo7138getTodayWellness0E7RQCE(String str, String str2, Continuation<? super Result<WellnessEntry>> continuation);

    Flow<List<WellnessEntry>> getWellnessHistory(String userId);

    /* JADX INFO: renamed from: saveBodyEntry-0E7RQCE */
    Object mo7139saveBodyEntry0E7RQCE(String str, BodyEntry bodyEntry, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: saveWellnessEntry-0E7RQCE */
    Object mo7140saveWellnessEntry0E7RQCE(String str, WellnessEntry wellnessEntry, Continuation<? super Result<Unit>> continuation);
}
