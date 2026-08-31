package com.foodrankchallenge.domain.model;

import com.google.firebase.firestore.model.Values;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DigestiveIndices.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u0010\f\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0005J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0011\u001a\u00020\u0012J\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\nJ*\u0010\u0015\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00190\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/foodrankchallenge/domain/model/DigestiveIndices;", "", "<init>", "()V", "BASE_SCORE", "", "MAX_SCORE", "MIN_SCORE", "computeInflammatory", "tagIds", "", "", "computeDigestive", "indexLabel", Values.VECTOR_MAP_VECTORS_KEY, "checkWarnings", "Lcom/foodrankchallenge/domain/model/HealthWarning;", "record", "Lcom/foodrankchallenge/domain/model/BowelMovementRecord;", "checkPatternWarnings", "recentRecords", "consecutiveDaysWithCondition", "records", "condition", "Lkotlin/Function1;", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigestiveIndices {
    public static final int $stable = 0;
    private static final int BASE_SCORE = 30;
    public static final DigestiveIndices INSTANCE = new DigestiveIndices();
    private static final int MAX_SCORE = 100;
    private static final int MIN_SCORE = 0;

    private DigestiveIndices() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean checkPatternWarnings$lambda$2(BowelMovementRecord it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBristolType() >= 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean checkPatternWarnings$lambda$3(BowelMovementRecord it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBristolType() <= 2;
    }

    private final int consecutiveDaysWithCondition(List<BowelMovementRecord> records, Function1<? super BowelMovementRecord, Boolean> condition) {
        Object arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : records) {
            String date = ((BowelMovementRecord) obj).getDate();
            Object obj2 = linkedHashMap.get(date);
            if (obj2 == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(date, arrayList);
            } else {
                arrayList = obj2;
            }
            ((List) arrayList).add(obj);
        }
        int i = 0;
        Iterator it = MapsKt.toSortedMap(linkedHashMap, ComparisonsKt.reverseOrder()).entrySet().iterator();
        while (it.hasNext()) {
            List list = (List) ((Map.Entry) it.next()).getValue();
            Intrinsics.checkNotNull(list);
            List list2 = list;
            boolean z = false;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (condition.invoke(it2.next()).booleanValue()) {
                        z = true;
                        break;
                    }
                }
            }
            if (!z) {
                break;
            }
            i++;
        }
        return i;
    }

    public final List<HealthWarning> checkPatternWarnings(List<BowelMovementRecord> recentRecords) {
        Intrinsics.checkNotNullParameter(recentRecords, "recentRecords");
        if (recentRecords.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int iConsecutiveDaysWithCondition = consecutiveDaysWithCondition(recentRecords, new Function1() { // from class: com.foodrankchallenge.domain.model.DigestiveIndices$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DigestiveIndices.checkPatternWarnings$lambda$2((BowelMovementRecord) obj));
            }
        });
        if (iConsecutiveDaysWithCondition >= 3) {
            arrayList.add(HealthWarningFactory.INSTANCE.persistentDiarrhea(iConsecutiveDaysWithCondition));
        }
        int iConsecutiveDaysWithCondition2 = consecutiveDaysWithCondition(recentRecords, new Function1() { // from class: com.foodrankchallenge.domain.model.DigestiveIndices$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DigestiveIndices.checkPatternWarnings$lambda$3((BowelMovementRecord) obj));
            }
        });
        if (iConsecutiveDaysWithCondition2 >= 3) {
            arrayList.add(HealthWarningFactory.INSTANCE.severeConstipation(iConsecutiveDaysWithCondition2));
        }
        return arrayList;
    }

    public final List<HealthWarning> checkWarnings(BowelMovementRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        ArrayList arrayList = new ArrayList();
        if (record.getBlood()) {
            arrayList.add(HealthWarningFactory.INSTANCE.bloodInStool());
        }
        if (record.getPain() >= 8) {
            arrayList.add(HealthWarningFactory.INSTANCE.severePain());
        }
        return arrayList;
    }

    public final int computeDigestive(List<String> tagIds) {
        Intrinsics.checkNotNullParameter(tagIds, "tagIds");
        Iterator<T> it = tagIds.iterator();
        int digestiveWeight = 0;
        while (it.hasNext()) {
            FoodTagId foodTagIdFromId = FoodTagId.INSTANCE.fromId((String) it.next());
            digestiveWeight += foodTagIdFromId != null ? foodTagIdFromId.getDigestiveWeight() : 0;
        }
        return RangesKt.coerceIn(30 + digestiveWeight, 0, 100);
    }

    public final int computeInflammatory(List<String> tagIds) {
        Intrinsics.checkNotNullParameter(tagIds, "tagIds");
        Iterator<T> it = tagIds.iterator();
        int inflammatoryWeight = 0;
        while (it.hasNext()) {
            FoodTagId foodTagIdFromId = FoodTagId.INSTANCE.fromId((String) it.next());
            inflammatoryWeight += foodTagIdFromId != null ? foodTagIdFromId.getInflammatoryWeight() : 0;
        }
        return RangesKt.coerceIn(30 + inflammatoryWeight, 0, 100);
    }

    public final String indexLabel(int value) {
        if (value < 20) {
            return "Muy bajo";
        }
        if (value < 40) {
            return "Bajo";
        }
        if (value < 60) {
            return "Moderado";
        }
        return value < 75 ? "Elevado" : "Alto";
    }
}
