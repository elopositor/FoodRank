package com.foodrankchallenge.domain.model;

import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigestiveSymptomRecord.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u0015\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010!J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0014HÆ\u0003Jª\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001¢\u0006\u0002\u00108J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\fHÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b$\u0010!R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b%\u0010!R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006>"}, d2 = {"Lcom/foodrankchallenge/domain/model/DigestiveSymptomRecord;", "", "id", "", "userId", "date", "time", "symptoms", "", "Lcom/foodrankchallenge/domain/model/DigestiveSymptomType;", "intensities", "", "", "durationMinutes", "relatedMealId", "minutesAfterMeal", "stressLevel", "medication", "notes", "createdAt", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)V", "getId", "()Ljava/lang/String;", "getUserId", "getDate", "getTime", "getSymptoms", "()Ljava/util/List;", "getIntensities", "()Ljava/util/Map;", "getDurationMinutes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRelatedMealId", "getMinutesAfterMeal", "getStressLevel", "getMedication", "getNotes", "getCreatedAt", "()Ljava/util/Date;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)Lcom/foodrankchallenge/domain/model/DigestiveSymptomRecord;", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigestiveSymptomRecord {
    public static final int $stable = 8;
    private final Date createdAt;
    private final String date;
    private final Integer durationMinutes;
    private final String id;
    private final Map<String, Integer> intensities;
    private final String medication;
    private final Integer minutesAfterMeal;
    private final String notes;
    private final String relatedMealId;
    private final Integer stressLevel;
    private final List<DigestiveSymptomType> symptoms;
    private final String time;
    private final String userId;

    public DigestiveSymptomRecord() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DigestiveSymptomRecord(String id, String userId, String date, String time, List<? extends DigestiveSymptomType> symptoms, Map<String, Integer> intensities, Integer num, String str, Integer num2, Integer num3, String medication, String notes, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(symptoms, "symptoms");
        Intrinsics.checkNotNullParameter(intensities, "intensities");
        Intrinsics.checkNotNullParameter(medication, "medication");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        this.id = id;
        this.userId = userId;
        this.date = date;
        this.time = time;
        this.symptoms = symptoms;
        this.intensities = intensities;
        this.durationMinutes = num;
        this.relatedMealId = str;
        this.minutesAfterMeal = num2;
        this.stressLevel = num3;
        this.medication = medication;
        this.notes = notes;
        this.createdAt = createdAt;
    }

    public /* synthetic */ DigestiveSymptomRecord(String str, String str2, String str3, String str4, List list, Map map, Integer num, String str5, Integer num2, Integer num3, String str6, String str7, Date date, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? MapsKt.emptyMap() : map, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : num2, (i & 512) == 0 ? num3 : null, (i & 1024) != 0 ? "" : str6, (i & 2048) == 0 ? str7 : "", (i & 4096) != 0 ? new Date() : date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getStressLevel() {
        return this.stressLevel;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMedication() {
        return this.medication;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Date getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    public final List<DigestiveSymptomType> component5() {
        return this.symptoms;
    }

    public final Map<String, Integer> component6() {
        return this.intensities;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getDurationMinutes() {
        return this.durationMinutes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRelatedMealId() {
        return this.relatedMealId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getMinutesAfterMeal() {
        return this.minutesAfterMeal;
    }

    public final DigestiveSymptomRecord copy(String id, String userId, String date, String time, List<? extends DigestiveSymptomType> symptoms, Map<String, Integer> intensities, Integer durationMinutes, String relatedMealId, Integer minutesAfterMeal, Integer stressLevel, String medication, String notes, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(symptoms, "symptoms");
        Intrinsics.checkNotNullParameter(intensities, "intensities");
        Intrinsics.checkNotNullParameter(medication, "medication");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new DigestiveSymptomRecord(id, userId, date, time, symptoms, intensities, durationMinutes, relatedMealId, minutesAfterMeal, stressLevel, medication, notes, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigestiveSymptomRecord)) {
            return false;
        }
        DigestiveSymptomRecord digestiveSymptomRecord = (DigestiveSymptomRecord) other;
        return Intrinsics.areEqual(this.id, digestiveSymptomRecord.id) && Intrinsics.areEqual(this.userId, digestiveSymptomRecord.userId) && Intrinsics.areEqual(this.date, digestiveSymptomRecord.date) && Intrinsics.areEqual(this.time, digestiveSymptomRecord.time) && Intrinsics.areEqual(this.symptoms, digestiveSymptomRecord.symptoms) && Intrinsics.areEqual(this.intensities, digestiveSymptomRecord.intensities) && Intrinsics.areEqual(this.durationMinutes, digestiveSymptomRecord.durationMinutes) && Intrinsics.areEqual(this.relatedMealId, digestiveSymptomRecord.relatedMealId) && Intrinsics.areEqual(this.minutesAfterMeal, digestiveSymptomRecord.minutesAfterMeal) && Intrinsics.areEqual(this.stressLevel, digestiveSymptomRecord.stressLevel) && Intrinsics.areEqual(this.medication, digestiveSymptomRecord.medication) && Intrinsics.areEqual(this.notes, digestiveSymptomRecord.notes) && Intrinsics.areEqual(this.createdAt, digestiveSymptomRecord.createdAt);
    }

    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final String getDate() {
        return this.date;
    }

    public final Integer getDurationMinutes() {
        return this.durationMinutes;
    }

    public final String getId() {
        return this.id;
    }

    public final Map<String, Integer> getIntensities() {
        return this.intensities;
    }

    public final String getMedication() {
        return this.medication;
    }

    public final Integer getMinutesAfterMeal() {
        return this.minutesAfterMeal;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final String getRelatedMealId() {
        return this.relatedMealId;
    }

    public final Integer getStressLevel() {
        return this.stressLevel;
    }

    public final List<DigestiveSymptomType> getSymptoms() {
        return this.symptoms;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.date.hashCode()) * 31) + this.time.hashCode()) * 31) + this.symptoms.hashCode()) * 31) + this.intensities.hashCode()) * 31) + (this.durationMinutes == null ? 0 : this.durationMinutes.hashCode())) * 31) + (this.relatedMealId == null ? 0 : this.relatedMealId.hashCode())) * 31) + (this.minutesAfterMeal == null ? 0 : this.minutesAfterMeal.hashCode())) * 31) + (this.stressLevel != null ? this.stressLevel.hashCode() : 0)) * 31) + this.medication.hashCode()) * 31) + this.notes.hashCode()) * 31) + this.createdAt.hashCode();
    }

    public String toString() {
        return "DigestiveSymptomRecord(id=" + this.id + ", userId=" + this.userId + ", date=" + this.date + ", time=" + this.time + ", symptoms=" + this.symptoms + ", intensities=" + this.intensities + ", durationMinutes=" + this.durationMinutes + ", relatedMealId=" + this.relatedMealId + ", minutesAfterMeal=" + this.minutesAfterMeal + ", stressLevel=" + this.stressLevel + ", medication=" + this.medication + ", notes=" + this.notes + ", createdAt=" + this.createdAt + ")";
    }
}
