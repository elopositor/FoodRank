package com.foodrankchallenge.data.remote.model;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.DocumentId;
import com.google.firebase.firestore.ServerTimestamp;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirestoreModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003J]\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\tHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/foodrankchallenge/data/remote/model/EvaluationDto;", "", "id", "", "mealId", "evaluatorId", "evaluatorName", "scores", "", "", "note", "createdAt", "Lcom/google/firebase/Timestamp;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/google/firebase/Timestamp;)V", "getId", "()Ljava/lang/String;", "getMealId", "getEvaluatorId", "getEvaluatorName", "getScores", "()Ljava/util/Map;", "getNote", "getCreatedAt", "()Lcom/google/firebase/Timestamp;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EvaluationDto {
    public static final int $stable = 8;

    @ServerTimestamp
    private final Timestamp createdAt;
    private final String evaluatorId;
    private final String evaluatorName;

    @DocumentId
    private final String id;
    private final String mealId;
    private final String note;
    private final Map<String, Integer> scores;

    public EvaluationDto() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public EvaluationDto(String id, String mealId, String evaluatorId, String evaluatorName, Map<String, Integer> scores, String note, Timestamp timestamp) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(mealId, "mealId");
        Intrinsics.checkNotNullParameter(evaluatorId, "evaluatorId");
        Intrinsics.checkNotNullParameter(evaluatorName, "evaluatorName");
        Intrinsics.checkNotNullParameter(scores, "scores");
        Intrinsics.checkNotNullParameter(note, "note");
        this.id = id;
        this.mealId = mealId;
        this.evaluatorId = evaluatorId;
        this.evaluatorName = evaluatorName;
        this.scores = scores;
        this.note = note;
        this.createdAt = timestamp;
    }

    public /* synthetic */ EvaluationDto(String str, String str2, String str3, String str4, Map map, String str5, Timestamp timestamp, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? MapsKt.emptyMap() : map, (i & 32) == 0 ? str5 : "", (i & 64) != 0 ? null : timestamp);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EvaluationDto copy$default(EvaluationDto evaluationDto, String str, String str2, String str3, String str4, Map map, String str5, Timestamp timestamp, int i, Object obj) {
        if ((i & 1) != 0) {
            str = evaluationDto.id;
        }
        if ((i & 2) != 0) {
            str2 = evaluationDto.mealId;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = evaluationDto.evaluatorId;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = evaluationDto.evaluatorName;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            map = evaluationDto.scores;
        }
        Map map2 = map;
        if ((i & 32) != 0) {
            str5 = evaluationDto.note;
        }
        String str9 = str5;
        if ((i & 64) != 0) {
            timestamp = evaluationDto.createdAt;
        }
        return evaluationDto.copy(str, str6, str7, str8, map2, str9, timestamp);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMealId() {
        return this.mealId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEvaluatorId() {
        return this.evaluatorId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEvaluatorName() {
        return this.evaluatorName;
    }

    public final Map<String, Integer> component5() {
        return this.scores;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    public final EvaluationDto copy(String id, String mealId, String evaluatorId, String evaluatorName, Map<String, Integer> scores, String note, Timestamp createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(mealId, "mealId");
        Intrinsics.checkNotNullParameter(evaluatorId, "evaluatorId");
        Intrinsics.checkNotNullParameter(evaluatorName, "evaluatorName");
        Intrinsics.checkNotNullParameter(scores, "scores");
        Intrinsics.checkNotNullParameter(note, "note");
        return new EvaluationDto(id, mealId, evaluatorId, evaluatorName, scores, note, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvaluationDto)) {
            return false;
        }
        EvaluationDto evaluationDto = (EvaluationDto) other;
        return Intrinsics.areEqual(this.id, evaluationDto.id) && Intrinsics.areEqual(this.mealId, evaluationDto.mealId) && Intrinsics.areEqual(this.evaluatorId, evaluationDto.evaluatorId) && Intrinsics.areEqual(this.evaluatorName, evaluationDto.evaluatorName) && Intrinsics.areEqual(this.scores, evaluationDto.scores) && Intrinsics.areEqual(this.note, evaluationDto.note) && Intrinsics.areEqual(this.createdAt, evaluationDto.createdAt);
    }

    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    public final String getEvaluatorId() {
        return this.evaluatorId;
    }

    public final String getEvaluatorName() {
        return this.evaluatorName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMealId() {
        return this.mealId;
    }

    public final String getNote() {
        return this.note;
    }

    public final Map<String, Integer> getScores() {
        return this.scores;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.mealId.hashCode()) * 31) + this.evaluatorId.hashCode()) * 31) + this.evaluatorName.hashCode()) * 31) + this.scores.hashCode()) * 31) + this.note.hashCode()) * 31) + (this.createdAt == null ? 0 : this.createdAt.hashCode());
    }

    public String toString() {
        return "EvaluationDto(id=" + this.id + ", mealId=" + this.mealId + ", evaluatorId=" + this.evaluatorId + ", evaluatorName=" + this.evaluatorName + ", scores=" + this.scores + ", note=" + this.note + ", createdAt=" + this.createdAt + ")";
    }
}
