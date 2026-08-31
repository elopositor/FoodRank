package com.foodrankchallenge.domain.model;

import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WellnessEntry.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u000eHÆ\u0003J\t\u00105\u001a\u00020\u000eHÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011HÆ\u0003J\t\u00107\u001a\u00020\u000eHÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0015HÆ\u0003J\u009b\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0013\u0010;\u001a\u00020\u000b2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\u000eHÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0012\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006?"}, d2 = {"Lcom/foodrankchallenge/domain/model/BodyEntry;", "", "id", "", "userId", "date", "weight", "", "waist", "height", "menstruation", "", "menstruationStartDate", "periodPain", "", "periodBleeding", "periodSymptoms", "", "stress", "notes", "createdAt", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FFFZLjava/lang/String;IILjava/util/List;ILjava/lang/String;Ljava/util/Date;)V", "getId", "()Ljava/lang/String;", "getUserId", "getDate", "getWeight", "()F", "getWaist", "getHeight", "getMenstruation", "()Z", "getMenstruationStartDate", "getPeriodPain", "()I", "getPeriodBleeding", "getPeriodSymptoms", "()Ljava/util/List;", "getStress", "getNotes", "getCreatedAt", "()Ljava/util/Date;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BodyEntry {
    public static final int $stable = 8;
    private final Date createdAt;
    private final String date;
    private final float height;
    private final String id;
    private final boolean menstruation;
    private final String menstruationStartDate;
    private final String notes;
    private final int periodBleeding;
    private final int periodPain;
    private final List<String> periodSymptoms;
    private final int stress;
    private final String userId;
    private final float waist;
    private final float weight;

    public BodyEntry() {
        this(null, null, null, 0.0f, 0.0f, 0.0f, false, null, 0, 0, null, 0, null, null, 16383, null);
    }

    public BodyEntry(String id, String userId, String date, float f, float f2, float f3, boolean z, String menstruationStartDate, int i, int i2, List<String> periodSymptoms, int i3, String notes, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(menstruationStartDate, "menstruationStartDate");
        Intrinsics.checkNotNullParameter(periodSymptoms, "periodSymptoms");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        this.id = id;
        this.userId = userId;
        this.date = date;
        this.weight = f;
        this.waist = f2;
        this.height = f3;
        this.menstruation = z;
        this.menstruationStartDate = menstruationStartDate;
        this.periodPain = i;
        this.periodBleeding = i2;
        this.periodSymptoms = periodSymptoms;
        this.stress = i3;
        this.notes = notes;
        this.createdAt = createdAt;
    }

    public /* synthetic */ BodyEntry(String str, String str2, String str3, float f, float f2, float f3, boolean z, String str4, int i, int i2, List list, int i3, String str5, Date date, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? 0.0f : f, (i4 & 16) != 0 ? 0.0f : f2, (i4 & 32) == 0 ? f3 : 0.0f, (i4 & 64) != 0 ? false : z, (i4 & 128) != 0 ? "" : str4, (i4 & 256) != 0 ? 0 : i, (i4 & 512) == 0 ? i2 : 0, (i4 & 1024) != 0 ? CollectionsKt.emptyList() : list, (i4 & 2048) != 0 ? 5 : i3, (i4 & 4096) == 0 ? str5 : "", (i4 & 8192) != 0 ? new Date() : date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getPeriodBleeding() {
        return this.periodBleeding;
    }

    public final List<String> component11() {
        return this.periodSymptoms;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getStress() {
        return this.stress;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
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
    public final float getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getWaist() {
        return this.waist;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getMenstruation() {
        return this.menstruation;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMenstruationStartDate() {
        return this.menstruationStartDate;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getPeriodPain() {
        return this.periodPain;
    }

    public final BodyEntry copy(String id, String userId, String date, float weight, float waist, float height, boolean menstruation, String menstruationStartDate, int periodPain, int periodBleeding, List<String> periodSymptoms, int stress, String notes, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(menstruationStartDate, "menstruationStartDate");
        Intrinsics.checkNotNullParameter(periodSymptoms, "periodSymptoms");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new BodyEntry(id, userId, date, weight, waist, height, menstruation, menstruationStartDate, periodPain, periodBleeding, periodSymptoms, stress, notes, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BodyEntry)) {
            return false;
        }
        BodyEntry bodyEntry = (BodyEntry) other;
        return Intrinsics.areEqual(this.id, bodyEntry.id) && Intrinsics.areEqual(this.userId, bodyEntry.userId) && Intrinsics.areEqual(this.date, bodyEntry.date) && Float.compare(this.weight, bodyEntry.weight) == 0 && Float.compare(this.waist, bodyEntry.waist) == 0 && Float.compare(this.height, bodyEntry.height) == 0 && this.menstruation == bodyEntry.menstruation && Intrinsics.areEqual(this.menstruationStartDate, bodyEntry.menstruationStartDate) && this.periodPain == bodyEntry.periodPain && this.periodBleeding == bodyEntry.periodBleeding && Intrinsics.areEqual(this.periodSymptoms, bodyEntry.periodSymptoms) && this.stress == bodyEntry.stress && Intrinsics.areEqual(this.notes, bodyEntry.notes) && Intrinsics.areEqual(this.createdAt, bodyEntry.createdAt);
    }

    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final String getDate() {
        return this.date;
    }

    public final float getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getMenstruation() {
        return this.menstruation;
    }

    public final String getMenstruationStartDate() {
        return this.menstruationStartDate;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final int getPeriodBleeding() {
        return this.periodBleeding;
    }

    public final int getPeriodPain() {
        return this.periodPain;
    }

    public final List<String> getPeriodSymptoms() {
        return this.periodSymptoms;
    }

    public final int getStress() {
        return this.stress;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final float getWaist() {
        return this.waist;
    }

    public final float getWeight() {
        return this.weight;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.date.hashCode()) * 31) + Float.hashCode(this.weight)) * 31) + Float.hashCode(this.waist)) * 31) + Float.hashCode(this.height)) * 31) + Boolean.hashCode(this.menstruation)) * 31) + this.menstruationStartDate.hashCode()) * 31) + Integer.hashCode(this.periodPain)) * 31) + Integer.hashCode(this.periodBleeding)) * 31) + this.periodSymptoms.hashCode()) * 31) + Integer.hashCode(this.stress)) * 31) + this.notes.hashCode()) * 31) + this.createdAt.hashCode();
    }

    public String toString() {
        return "BodyEntry(id=" + this.id + ", userId=" + this.userId + ", date=" + this.date + ", weight=" + this.weight + ", waist=" + this.waist + ", height=" + this.height + ", menstruation=" + this.menstruation + ", menstruationStartDate=" + this.menstruationStartDate + ", periodPain=" + this.periodPain + ", periodBleeding=" + this.periodBleeding + ", periodSymptoms=" + this.periodSymptoms + ", stress=" + this.stress + ", notes=" + this.notes + ", createdAt=" + this.createdAt + ")";
    }
}
