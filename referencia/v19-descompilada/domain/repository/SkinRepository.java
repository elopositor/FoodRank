package com.foodrankchallenge.domain.repository;

import com.foodrankchallenge.domain.model.Cream;
import com.foodrankchallenge.domain.model.SkinEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: SkinRepository.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H¦@¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00110\u00102\u0006\u0010\u0005\u001a\u00020\u0006H&J&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0004\b\u0015\u0010\u0016J&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0019\u0010\u000eJ\u001c\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00110\u00102\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u001b"}, d2 = {"Lcom/foodrankchallenge/domain/repository/SkinRepository;", "", "saveSkinEntry", "Lkotlin/Result;", "", "userId", "", "entry", "Lcom/foodrankchallenge/domain/model/SkinEntry;", "saveSkinEntry-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/SkinEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTodaySkin", "date", "getTodaySkin-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSkinHistory", "Lkotlinx/coroutines/flow/Flow;", "", "saveCream", "cream", "Lcom/foodrankchallenge/domain/model/Cream;", "saveCream-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/Cream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCream", "creamId", "deleteCream-0E7RQCE", "getCreams", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SkinRepository {
    /* JADX INFO: renamed from: deleteCream-0E7RQCE */
    Object mo7123deleteCream0E7RQCE(String str, String str2, Continuation<? super Result<Unit>> continuation);

    Flow<List<Cream>> getCreams(String userId);

    Flow<List<SkinEntry>> getSkinHistory(String userId);

    /* JADX INFO: renamed from: getTodaySkin-0E7RQCE */
    Object mo7124getTodaySkin0E7RQCE(String str, String str2, Continuation<? super Result<SkinEntry>> continuation);

    /* JADX INFO: renamed from: saveCream-0E7RQCE */
    Object mo7125saveCream0E7RQCE(String str, Cream cream, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: saveSkinEntry-0E7RQCE */
    Object mo7126saveSkinEntry0E7RQCE(String str, SkinEntry skinEntry, Continuation<? super Result<Unit>> continuation);
}
