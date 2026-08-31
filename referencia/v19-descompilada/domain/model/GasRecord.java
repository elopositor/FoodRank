package com.foodrankchallenge.domain.model;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GasRecord.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b6\b\u0087\b\u0018\u00002\u00020\u0001B¿\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\r\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\b\b\u0002\u0010\u0015\u001a\u00020\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\t\u0010=\u001a\u00020\bHÆ\u0003J\t\u0010>\u001a\u00020\u000bHÆ\u0003J\t\u0010?\u001a\u00020\rHÆ\u0003J\t\u0010@\u001a\u00020\u000fHÆ\u0003J\t\u0010A\u001a\u00020\u0011HÆ\u0003J\t\u0010B\u001a\u00020\rHÆ\u0003J\t\u0010C\u001a\u00020\rHÆ\u0003J\t\u0010D\u001a\u00020\rHÆ\u0003J\t\u0010E\u001a\u00020\rHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u00103J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u001aHÆ\u0003JÆ\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001aHÆ\u0001¢\u0006\u0002\u0010KJ\u0013\u0010L\u001a\u00020\r2\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020\bHÖ\u0001J\t\u0010O\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u0011\u0010\u0013\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010(R\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b/\u0010(R\u0011\u0010\u0015\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b0\u0010(R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001eR\u0015\u0010\u0017\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001eR\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006P"}, d2 = {"Lcom/foodrankchallenge/domain/model/GasRecord;", "", "id", "", "userId", "date", "time", "frequency", "", "intensity", "smell", "Lcom/foodrankchallenge/domain/model/GasSmell;", "hasSound", "", "volume", "Lcom/foodrankchallenge/domain/model/GasVolume;", "type", "Lcom/foodrankchallenge/domain/model/GasType;", "hasPain", "hasBloating", "hasRelief", "hasUrgency", "relatedMealId", "minutesAfterMeal", "notes", "createdAt", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/foodrankchallenge/domain/model/GasSmell;ZLcom/foodrankchallenge/domain/model/GasVolume;Lcom/foodrankchallenge/domain/model/GasType;ZZZZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Date;)V", "getId", "()Ljava/lang/String;", "getUserId", "getDate", "getTime", "getFrequency", "()I", "getIntensity", "getSmell", "()Lcom/foodrankchallenge/domain/model/GasSmell;", "getHasSound", "()Z", "getVolume", "()Lcom/foodrankchallenge/domain/model/GasVolume;", "getType", "()Lcom/foodrankchallenge/domain/model/GasType;", "getHasPain", "getHasBloating", "getHasRelief", "getHasUrgency", "getRelatedMealId", "getMinutesAfterMeal", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNotes", "getCreatedAt", "()Ljava/util/Date;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/foodrankchallenge/domain/model/GasSmell;ZLcom/foodrankchallenge/domain/model/GasVolume;Lcom/foodrankchallenge/domain/model/GasType;ZZZZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Date;)Lcom/foodrankchallenge/domain/model/GasRecord;", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GasRecord {
    public static final int $stable = 8;
    private final Date createdAt;
    private final String date;
    private final int frequency;
    private final boolean hasBloating;
    private final boolean hasPain;
    private final boolean hasRelief;
    private final boolean hasSound;
    private final boolean hasUrgency;
    private final String id;
    private final int intensity;
    private final Integer minutesAfterMeal;
    private final String notes;
    private final String relatedMealId;
    private final GasSmell smell;
    private final String time;
    private final GasType type;
    private final String userId;
    private final GasVolume volume;

    public GasRecord() {
        this(null, null, null, null, 0, 0, null, false, null, null, false, false, false, false, null, null, null, null, 262143, null);
    }

    public GasRecord(String id, String userId, String date, String time, int i, int i2, GasSmell smell, boolean z, GasVolume volume, GasType type, boolean z2, boolean z3, boolean z4, boolean z5, String str, Integer num, String notes, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(smell, "smell");
        Intrinsics.checkNotNullParameter(volume, "volume");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        this.id = id;
        this.userId = userId;
        this.date = date;
        this.time = time;
        this.frequency = i;
        this.intensity = i2;
        this.smell = smell;
        this.hasSound = z;
        this.volume = volume;
        this.type = type;
        this.hasPain = z2;
        this.hasBloating = z3;
        this.hasRelief = z4;
        this.hasUrgency = z5;
        this.relatedMealId = str;
        this.minutesAfterMeal = num;
        this.notes = notes;
        this.createdAt = createdAt;
    }

    public /* synthetic */ GasRecord(String str, String str2, String str3, String str4, int i, int i2, GasSmell gasSmell, boolean z, GasVolume gasVolume, GasType gasType, boolean z2, boolean z3, boolean z4, boolean z5, String str5, Integer num, String str6, Date date, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? 1 : i, (i3 & 32) != 0 ? 5 : i2, (i3 & 64) != 0 ? GasSmell.MILD : gasSmell, (i3 & 128) == 0 ? z : true, (i3 & 256) != 0 ? GasVolume.MEDIUM : gasVolume, (i3 & 512) != 0 ? GasType.LOUD_ODORLESS : gasType, (i3 & 1024) != 0 ? false : z2, (i3 & 2048) != 0 ? false : z3, (i3 & 4096) != 0 ? false : z4, (i3 & 8192) != 0 ? false : z5, (i3 & 16384) != 0 ? null : str5, (i3 & 32768) == 0 ? num : null, (i3 & 65536) != 0 ? "" : str6, (i3 & 131072) != 0 ? new Date() : date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final GasType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getHasPain() {
        return this.hasPain;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getHasBloating() {
        return this.hasBloating;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getHasRelief() {
        return this.hasRelief;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getHasUrgency() {
        return this.hasUrgency;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getRelatedMealId() {
        return this.relatedMealId;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getMinutesAfterMeal() {
        return this.minutesAfterMeal;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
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

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getIntensity() {
        return this.intensity;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GasSmell getSmell() {
        return this.smell;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHasSound() {
        return this.hasSound;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final GasVolume getVolume() {
        return this.volume;
    }

    public final GasRecord copy(String id, String userId, String date, String time, int frequency, int intensity, GasSmell smell, boolean hasSound, GasVolume volume, GasType type, boolean hasPain, boolean hasBloating, boolean hasRelief, boolean hasUrgency, String relatedMealId, Integer minutesAfterMeal, String notes, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(smell, "smell");
        Intrinsics.checkNotNullParameter(volume, "volume");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new GasRecord(id, userId, date, time, frequency, intensity, smell, hasSound, volume, type, hasPain, hasBloating, hasRelief, hasUrgency, relatedMealId, minutesAfterMeal, notes, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GasRecord)) {
            return false;
        }
        GasRecord gasRecord = (GasRecord) other;
        return Intrinsics.areEqual(this.id, gasRecord.id) && Intrinsics.areEqual(this.userId, gasRecord.userId) && Intrinsics.areEqual(this.date, gasRecord.date) && Intrinsics.areEqual(this.time, gasRecord.time) && this.frequency == gasRecord.frequency && this.intensity == gasRecord.intensity && this.smell == gasRecord.smell && this.hasSound == gasRecord.hasSound && this.volume == gasRecord.volume && this.type == gasRecord.type && this.hasPain == gasRecord.hasPain && this.hasBloating == gasRecord.hasBloating && this.hasRelief == gasRecord.hasRelief && this.hasUrgency == gasRecord.hasUrgency && Intrinsics.areEqual(this.relatedMealId, gasRecord.relatedMealId) && Intrinsics.areEqual(this.minutesAfterMeal, gasRecord.minutesAfterMeal) && Intrinsics.areEqual(this.notes, gasRecord.notes) && Intrinsics.areEqual(this.createdAt, gasRecord.createdAt);
    }

    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final String getDate() {
        return this.date;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public final boolean getHasBloating() {
        return this.hasBloating;
    }

    public final boolean getHasPain() {
        return this.hasPain;
    }

    public final boolean getHasRelief() {
        return this.hasRelief;
    }

    public final boolean getHasSound() {
        return this.hasSound;
    }

    public final boolean getHasUrgency() {
        return this.hasUrgency;
    }

    public final String getId() {
        return this.id;
    }

    public final int getIntensity() {
        return this.intensity;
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

    public final GasSmell getSmell() {
        return this.smell;
    }

    public final String getTime() {
        return this.time;
    }

    public final GasType getType() {
        return this.type;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final GasVolume getVolume() {
        return this.volume;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.date.hashCode()) * 31) + this.time.hashCode()) * 31) + Integer.hashCode(this.frequency)) * 31) + Integer.hashCode(this.intensity)) * 31) + this.smell.hashCode()) * 31) + Boolean.hashCode(this.hasSound)) * 31) + this.volume.hashCode()) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.hasPain)) * 31) + Boolean.hashCode(this.hasBloating)) * 31) + Boolean.hashCode(this.hasRelief)) * 31) + Boolean.hashCode(this.hasUrgency)) * 31) + (this.relatedMealId == null ? 0 : this.relatedMealId.hashCode())) * 31) + (this.minutesAfterMeal != null ? this.minutesAfterMeal.hashCode() : 0)) * 31) + this.notes.hashCode()) * 31) + this.createdAt.hashCode();
    }

    public String toString() {
        return "GasRecord(id=" + this.id + ", userId=" + this.userId + ", date=" + this.date + ", time=" + this.time + ", frequency=" + this.frequency + ", intensity=" + this.intensity + ", smell=" + this.smell + ", hasSound=" + this.hasSound + ", volume=" + this.volume + ", type=" + this.type + ", hasPain=" + this.hasPain + ", hasBloating=" + this.hasBloating + ", hasRelief=" + this.hasRelief + ", hasUrgency=" + this.hasUrgency + ", relatedMealId=" + this.relatedMealId + ", minutesAfterMeal=" + this.minutesAfterMeal + ", notes=" + this.notes + ", createdAt=" + this.createdAt + ")";
    }
}
