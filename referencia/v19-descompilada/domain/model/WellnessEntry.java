package com.foodrankchallenge.domain.model;

import com.foodrankchallenge.data.notification.NotificationReceiver;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WellnessEntry.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u000fHÆ\u0003Jw\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0007HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00061"}, d2 = {"Lcom/foodrankchallenge/domain/model/WellnessEntry;", "", "id", "", "userId", "date", NotificationReceiver.TYPE_MOOD, "", "energy", "sleep", "notes", "anxietyMorning", "anxietyAfternoon", "anxietyNight", "createdAt", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIILjava/util/Date;)V", "getId", "()Ljava/lang/String;", "getUserId", "getDate", "getMood", "()I", "getEnergy", "getSleep", "getNotes", "getAnxietyMorning", "getAnxietyAfternoon", "getAnxietyNight", "getCreatedAt", "()Ljava/util/Date;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WellnessEntry {
    public static final int $stable = 8;
    private final int anxietyAfternoon;
    private final int anxietyMorning;
    private final int anxietyNight;
    private final Date createdAt;
    private final String date;
    private final int energy;
    private final String id;
    private final int mood;
    private final String notes;
    private final int sleep;
    private final String userId;

    public WellnessEntry() {
        this(null, null, null, 0, 0, 0, null, 0, 0, 0, null, 2047, null);
    }

    public WellnessEntry(String id, String userId, String date, int i, int i2, int i3, String notes, int i4, int i5, int i6, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        this.id = id;
        this.userId = userId;
        this.date = date;
        this.mood = i;
        this.energy = i2;
        this.sleep = i3;
        this.notes = notes;
        this.anxietyMorning = i4;
        this.anxietyAfternoon = i5;
        this.anxietyNight = i6;
        this.createdAt = createdAt;
    }

    public /* synthetic */ WellnessEntry(String str, String str2, String str3, int i, int i2, int i3, String str4, int i4, int i5, int i6, Date date, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? "" : str3, (i7 & 8) != 0 ? 3 : i, (i7 & 16) != 0 ? 5 : i2, (i7 & 32) == 0 ? i3 : 5, (i7 & 64) == 0 ? str4 : "", (i7 & 128) != 0 ? -1 : i4, (i7 & 256) != 0 ? -1 : i5, (i7 & 512) == 0 ? i6 : -1, (i7 & 1024) != 0 ? new Date() : date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getAnxietyNight() {
        return this.anxietyNight;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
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
    public final int getMood() {
        return this.mood;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getEnergy() {
        return this.energy;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSleep() {
        return this.sleep;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getAnxietyMorning() {
        return this.anxietyMorning;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getAnxietyAfternoon() {
        return this.anxietyAfternoon;
    }

    public final WellnessEntry copy(String id, String userId, String date, int mood, int energy, int sleep, String notes, int anxietyMorning, int anxietyAfternoon, int anxietyNight, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new WellnessEntry(id, userId, date, mood, energy, sleep, notes, anxietyMorning, anxietyAfternoon, anxietyNight, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WellnessEntry)) {
            return false;
        }
        WellnessEntry wellnessEntry = (WellnessEntry) other;
        return Intrinsics.areEqual(this.id, wellnessEntry.id) && Intrinsics.areEqual(this.userId, wellnessEntry.userId) && Intrinsics.areEqual(this.date, wellnessEntry.date) && this.mood == wellnessEntry.mood && this.energy == wellnessEntry.energy && this.sleep == wellnessEntry.sleep && Intrinsics.areEqual(this.notes, wellnessEntry.notes) && this.anxietyMorning == wellnessEntry.anxietyMorning && this.anxietyAfternoon == wellnessEntry.anxietyAfternoon && this.anxietyNight == wellnessEntry.anxietyNight && Intrinsics.areEqual(this.createdAt, wellnessEntry.createdAt);
    }

    public final int getAnxietyAfternoon() {
        return this.anxietyAfternoon;
    }

    public final int getAnxietyMorning() {
        return this.anxietyMorning;
    }

    public final int getAnxietyNight() {
        return this.anxietyNight;
    }

    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final String getDate() {
        return this.date;
    }

    public final int getEnergy() {
        return this.energy;
    }

    public final String getId() {
        return this.id;
    }

    public final int getMood() {
        return this.mood;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final int getSleep() {
        return this.sleep;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return (((((((((((((((((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.date.hashCode()) * 31) + Integer.hashCode(this.mood)) * 31) + Integer.hashCode(this.energy)) * 31) + Integer.hashCode(this.sleep)) * 31) + this.notes.hashCode()) * 31) + Integer.hashCode(this.anxietyMorning)) * 31) + Integer.hashCode(this.anxietyAfternoon)) * 31) + Integer.hashCode(this.anxietyNight)) * 31) + this.createdAt.hashCode();
    }

    public String toString() {
        return "WellnessEntry(id=" + this.id + ", userId=" + this.userId + ", date=" + this.date + ", mood=" + this.mood + ", energy=" + this.energy + ", sleep=" + this.sleep + ", notes=" + this.notes + ", anxietyMorning=" + this.anxietyMorning + ", anxietyAfternoon=" + this.anxietyAfternoon + ", anxietyNight=" + this.anxietyNight + ", createdAt=" + this.createdAt + ")";
    }
}
