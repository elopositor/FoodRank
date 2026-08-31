package com.foodrankchallenge.domain.repository;

import android.net.Uri;
import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.domain.model.MealType;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: MealRepository.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u001c\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u001c\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\n\u001a\u00020\bH&Jh\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H¦@¢\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\u001a\u001a\u00020\bH¦@¢\u0006\u0004\b\u001b\u0010\u001cJ\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\f2\u0006\u0010\u001a\u001a\u00020\bH¦@¢\u0006\u0004\b\u001f\u0010\u001c¨\u0006 "}, d2 = {"Lcom/foodrankchallenge/domain/repository/MealRepository;", "", "getMealFeed", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/foodrankchallenge/domain/model/Meal;", "getUserMeals", "userId", "", "getPendingEvaluations", "currentUserId", "uploadMeal", "Lkotlin/Result;", "photoUris", "Landroid/net/Uri;", "type", "Lcom/foodrankchallenge/domain/model/MealType;", "comment", "authorName", "customDate", "Ljava/util/Date;", "eatingWith", "eatingWithNames", "uploadMeal-eH_QyT8", "(Ljava/util/List;Lcom/foodrankchallenge/domain/model/MealType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMealById", "mealId", "getMealById-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMeal", "", "deleteMeal-gIAlu-s", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface MealRepository {

    /* JADX INFO: compiled from: MealRepository.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: uploadMeal-eH_QyT8$default, reason: not valid java name */
        public static /* synthetic */ Object m7146uploadMealeH_QyT8$default(MealRepository mealRepository, List list, MealType mealType, String str, String str2, Date date, List list2, List list3, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return mealRepository.mo7114uploadMealeH_QyT8(list, mealType, str, str2, (i & 16) != 0 ? null : date, (i & 32) != 0 ? CollectionsKt.emptyList() : list2, (i & 64) != 0 ? CollectionsKt.emptyList() : list3, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uploadMeal-eH_QyT8");
        }
    }

    /* JADX INFO: renamed from: deleteMeal-gIAlu-s */
    Object mo7112deleteMealgIAlus(String str, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: getMealById-gIAlu-s */
    Object mo7113getMealByIdgIAlus(String str, Continuation<? super Result<Meal>> continuation);

    Flow<List<Meal>> getMealFeed();

    Flow<List<Meal>> getPendingEvaluations(String currentUserId);

    Flow<List<Meal>> getUserMeals(String userId);

    /* JADX INFO: renamed from: uploadMeal-eH_QyT8 */
    Object mo7114uploadMealeH_QyT8(List<? extends Uri> list, MealType mealType, String str, String str2, Date date, List<String> list2, List<String> list3, Continuation<? super Result<Meal>> continuation);
}
