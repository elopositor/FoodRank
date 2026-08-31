package com.foodrankchallenge.domain.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ParameterMerger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001¨\u0006\u0006"}, d2 = {"mergeWithUserPreferences", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "globalParams", "userPrefs", "Lcom/foodrankchallenge/domain/model/UserParameterPreference;", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ParameterMergerKt {
    public static final List<EvaluationParameter> mergeWithUserPreferences(List<EvaluationParameter> globalParams, List<UserParameterPreference> userPrefs) {
        Intrinsics.checkNotNullParameter(globalParams, "globalParams");
        Intrinsics.checkNotNullParameter(userPrefs, "userPrefs");
        if (userPrefs.isEmpty()) {
            return CollectionsKt.sortedWith(globalParams, new Comparator() { // from class: com.foodrankchallenge.domain.model.ParameterMergerKt$mergeWithUserPreferences$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((EvaluationParameter) t).getOrder()), Integer.valueOf(((EvaluationParameter) t2).getOrder()));
                }
            });
        }
        List<UserParameterPreference> list = userPrefs;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((UserParameterPreference) obj).getParameterId(), obj);
        }
        Iterator<T> it = userPrefs.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int order = ((UserParameterPreference) it.next()).getOrder();
        while (it.hasNext()) {
            int order2 = ((UserParameterPreference) it.next()).getOrder();
            if (order < order2) {
                order = order2;
            }
        }
        int i = order;
        List<EvaluationParameter> list2 = globalParams;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i2 = 0;
        for (Object obj2 : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            EvaluationParameter evaluationParameter = (EvaluationParameter) obj2;
            UserParameterPreference userParameterPreference = (UserParameterPreference) linkedHashMap.get(evaluationParameter.getId());
            arrayList.add(userParameterPreference != null ? EvaluationParameter.copy$default(evaluationParameter, null, null, null, userParameterPreference.isActive(), userParameterPreference.getOrder(), 0.0f, 39, null) : EvaluationParameter.copy$default(evaluationParameter, null, null, null, false, i + 1 + i2, 0.0f, 47, null));
            i2 = i3;
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.foodrankchallenge.domain.model.ParameterMergerKt$mergeWithUserPreferences$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((EvaluationParameter) t).getOrder()), Integer.valueOf(((EvaluationParameter) t2).getOrder()));
            }
        });
    }
}
