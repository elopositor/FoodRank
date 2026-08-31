package com.foodrankchallenge.ui.screens.stats;

import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.domain.model.MealType;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StatsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003J9\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u00106\u001a\u00020\u00032\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\bHÖ\u0001J\t\u00109\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0016\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0018\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u001a\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001fR\u0011\u0010\"\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001fR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b%\u0010\u000fR\u001d\u0010&\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u001d0'8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b,\u0010\u000fR\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b.\u0010\u000fR\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b0\u0010\u000f¨\u0006:"}, d2 = {"Lcom/foodrankchallenge/ui/screens/stats/StatsUiState;", "", "isLoading", "", "meals", "", "Lcom/foodrankchallenge/domain/model/Meal;", "evaluationsGiven", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "<init>", "(ZLjava/util/List;ILjava/lang/String;)V", "()Z", "getMeals", "()Ljava/util/List;", "getEvaluationsGiven", "()I", "getError", "()Ljava/lang/String;", "evaluatedMeals", "getEvaluatedMeals", "totalMeals", "getTotalMeals", "totalEvaluated", "getTotalEvaluated", "evaluationsReceived", "getEvaluationsReceived", "overallAverage", "", "getOverallAverage", "()D", "bestScore", "getBestScore", "worstScore", "getWorstScore", "mealsChronological", "getMealsChronological", "scoreByType", "", "Lcom/foodrankchallenge/domain/model/MealType;", "getScoreByType", "()Ljava/util/Map;", "top5Best", "getTop5Best", "top5Worst", "getTop5Worst", "recentTrend", "getRecentTrend", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StatsUiState {
    public static final int $stable = 8;
    private final String error;
    private final int evaluationsGiven;
    private final boolean isLoading;
    private final List<Meal> meals;

    public StatsUiState() {
        this(false, null, 0, null, 15, null);
    }

    public StatsUiState(boolean z, List<Meal> meals, int i, String str) {
        Intrinsics.checkNotNullParameter(meals, "meals");
        this.isLoading = z;
        this.meals = meals;
        this.evaluationsGiven = i;
        this.error = str;
    }

    public /* synthetic */ StatsUiState(boolean z, List list, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StatsUiState copy$default(StatsUiState statsUiState, boolean z, List list, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = statsUiState.isLoading;
        }
        if ((i2 & 2) != 0) {
            list = statsUiState.meals;
        }
        if ((i2 & 4) != 0) {
            i = statsUiState.evaluationsGiven;
        }
        if ((i2 & 8) != 0) {
            str = statsUiState.error;
        }
        return statsUiState.copy(z, list, i, str);
    }

    private final List<Meal> getEvaluatedMeals() {
        List<Meal> list = this.meals;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Meal) obj).getAverageScore() > 0.0d) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public final List<Meal> component2() {
        return this.meals;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getEvaluationsGiven() {
        return this.evaluationsGiven;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final StatsUiState copy(boolean isLoading, List<Meal> meals, int evaluationsGiven, String error) {
        Intrinsics.checkNotNullParameter(meals, "meals");
        return new StatsUiState(isLoading, meals, evaluationsGiven, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatsUiState)) {
            return false;
        }
        StatsUiState statsUiState = (StatsUiState) other;
        return this.isLoading == statsUiState.isLoading && Intrinsics.areEqual(this.meals, statsUiState.meals) && this.evaluationsGiven == statsUiState.evaluationsGiven && Intrinsics.areEqual(this.error, statsUiState.error);
    }

    public final double getBestScore() {
        Double dValueOf;
        Iterator<T> it = getEvaluatedMeals().iterator();
        if (it.hasNext()) {
            double averageScore = ((Meal) it.next()).getAverageScore();
            while (it.hasNext()) {
                averageScore = Math.max(averageScore, ((Meal) it.next()).getAverageScore());
            }
            dValueOf = Double.valueOf(averageScore);
        } else {
            dValueOf = null;
        }
        if (dValueOf != null) {
            return dValueOf.doubleValue();
        }
        return 0.0d;
    }

    public final String getError() {
        return this.error;
    }

    public final int getEvaluationsGiven() {
        return this.evaluationsGiven;
    }

    public final int getEvaluationsReceived() {
        Iterator<T> it = this.meals.iterator();
        int evaluationCount = 0;
        while (it.hasNext()) {
            evaluationCount += ((Meal) it.next()).getEvaluationCount();
        }
        return evaluationCount;
    }

    public final List<Meal> getMeals() {
        return this.meals;
    }

    public final List<Meal> getMealsChronological() {
        return CollectionsKt.sortedWith(getEvaluatedMeals(), new Comparator() { // from class: com.foodrankchallenge.ui.screens.stats.StatsUiState$special$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((Meal) t).getCreatedAt(), ((Meal) t2).getCreatedAt());
            }
        });
    }

    public final double getOverallAverage() {
        if (getEvaluatedMeals().isEmpty()) {
            return 0.0d;
        }
        List<Meal> evaluatedMeals = getEvaluatedMeals();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(evaluatedMeals, 10));
        Iterator<T> it = evaluatedMeals.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((Meal) it.next()).getAverageScore()));
        }
        return CollectionsKt.averageOfDouble(arrayList);
    }

    public final List<Meal> getRecentTrend() {
        return CollectionsKt.takeLast(getMealsChronological(), 20);
    }

    public final Map<MealType, Double> getScoreByType() {
        Object arrayList;
        List<Meal> evaluatedMeals = getEvaluatedMeals();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : evaluatedMeals) {
            MealType type = ((Meal) obj).getType();
            Object obj2 = linkedHashMap.get(type);
            if (obj2 == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(type, arrayList);
            } else {
                arrayList = obj2;
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap2.size()));
        for (Object obj3 : linkedHashMap2.entrySet()) {
            Object key = ((Map.Entry) obj3).getKey();
            List list = (List) ((Map.Entry) obj3).getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(Double.valueOf(((Meal) it.next()).getAverageScore()));
                linkedHashMap2 = linkedHashMap2;
            }
            linkedHashMap3.put(key, Double.valueOf(CollectionsKt.averageOfDouble(arrayList2)));
            linkedHashMap2 = linkedHashMap2;
        }
        return linkedHashMap3;
    }

    public final List<Meal> getTop5Best() {
        return CollectionsKt.take(CollectionsKt.sortedWith(getEvaluatedMeals(), new Comparator() { // from class: com.foodrankchallenge.ui.screens.stats.StatsUiState$special$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((Meal) t2).getAverageScore()), Double.valueOf(((Meal) t).getAverageScore()));
            }
        }), 5);
    }

    public final List<Meal> getTop5Worst() {
        return CollectionsKt.take(CollectionsKt.sortedWith(getEvaluatedMeals(), new Comparator() { // from class: com.foodrankchallenge.ui.screens.stats.StatsUiState$special$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((Meal) t).getAverageScore()), Double.valueOf(((Meal) t2).getAverageScore()));
            }
        }), 5);
    }

    public final int getTotalEvaluated() {
        return getEvaluatedMeals().size();
    }

    public final int getTotalMeals() {
        return this.meals.size();
    }

    public final double getWorstScore() {
        Double dValueOf;
        Iterator<T> it = getEvaluatedMeals().iterator();
        if (it.hasNext()) {
            double averageScore = ((Meal) it.next()).getAverageScore();
            while (it.hasNext()) {
                averageScore = Math.min(averageScore, ((Meal) it.next()).getAverageScore());
            }
            dValueOf = Double.valueOf(averageScore);
        } else {
            dValueOf = null;
        }
        if (dValueOf != null) {
            return dValueOf.doubleValue();
        }
        return 0.0d;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isLoading) * 31) + this.meals.hashCode()) * 31) + Integer.hashCode(this.evaluationsGiven)) * 31) + (this.error == null ? 0 : this.error.hashCode());
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "StatsUiState(isLoading=" + this.isLoading + ", meals=" + this.meals + ", evaluationsGiven=" + this.evaluationsGiven + ", error=" + this.error + ")";
    }
}
