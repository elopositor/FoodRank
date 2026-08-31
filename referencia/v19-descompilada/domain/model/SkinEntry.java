package com.foodrankchallenge.domain.model;

import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SkinEntry.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003JU\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0007HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0015¨\u0006*"}, d2 = {"Lcom/foodrankchallenge/domain/model/SkinEntry;", "", "id", "", "userId", "date", "severity", "", "notes", "markers", "", "Lcom/foodrankchallenge/domain/model/PimpleMarker;", "createdAt", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/util/Date;)V", "getId", "()Ljava/lang/String;", "getUserId", "getDate", "getSeverity", "()I", "getNotes", "getMarkers", "()Ljava/util/List;", "getCreatedAt", "()Ljava/util/Date;", "pimpleCount", "getPimpleCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SkinEntry {
    public static final int $stable = 8;
    private final Date createdAt;
    private final String date;
    private final String id;
    private final List<PimpleMarker> markers;
    private final String notes;
    private final int severity;
    private final String userId;

    public SkinEntry() {
        this(null, null, null, 0, null, null, null, 127, null);
    }

    public SkinEntry(String id, String userId, String date, int i, String notes, List<PimpleMarker> markers, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(markers, "markers");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        this.id = id;
        this.userId = userId;
        this.date = date;
        this.severity = i;
        this.notes = notes;
        this.markers = markers;
        this.createdAt = createdAt;
    }

    public /* synthetic */ SkinEntry(String str, String str2, String str3, int i, String str4, List list, Date date, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? 1 : i, (i2 & 16) == 0 ? str4 : "", (i2 & 32) != 0 ? CollectionsKt.emptyList() : list, (i2 & 64) != 0 ? new Date() : date);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SkinEntry copy$default(SkinEntry skinEntry, String str, String str2, String str3, int i, String str4, List list, Date date, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = skinEntry.id;
        }
        if ((i2 & 2) != 0) {
            str2 = skinEntry.userId;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = skinEntry.date;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            i = skinEntry.severity;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str4 = skinEntry.notes;
        }
        String str7 = str4;
        if ((i2 & 32) != 0) {
            list = skinEntry.markers;
        }
        List list2 = list;
        if ((i2 & 64) != 0) {
            date = skinEntry.createdAt;
        }
        return skinEntry.copy(str, str5, str6, i3, str7, list2, date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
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
    public final int getSeverity() {
        return this.severity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    public final List<PimpleMarker> component6() {
        return this.markers;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final SkinEntry copy(String id, String userId, String date, int severity, String notes, List<PimpleMarker> markers, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(markers, "markers");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new SkinEntry(id, userId, date, severity, notes, markers, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkinEntry)) {
            return false;
        }
        SkinEntry skinEntry = (SkinEntry) other;
        return Intrinsics.areEqual(this.id, skinEntry.id) && Intrinsics.areEqual(this.userId, skinEntry.userId) && Intrinsics.areEqual(this.date, skinEntry.date) && this.severity == skinEntry.severity && Intrinsics.areEqual(this.notes, skinEntry.notes) && Intrinsics.areEqual(this.markers, skinEntry.markers) && Intrinsics.areEqual(this.createdAt, skinEntry.createdAt);
    }

    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getId() {
        return this.id;
    }

    public final List<PimpleMarker> getMarkers() {
        return this.markers;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final int getPimpleCount() {
        return this.markers.size();
    }

    public final int getSeverity() {
        return this.severity;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.date.hashCode()) * 31) + Integer.hashCode(this.severity)) * 31) + this.notes.hashCode()) * 31) + this.markers.hashCode()) * 31) + this.createdAt.hashCode();
    }

    public String toString() {
        return "SkinEntry(id=" + this.id + ", userId=" + this.userId + ", date=" + this.date + ", severity=" + this.severity + ", notes=" + this.notes + ", markers=" + this.markers + ", createdAt=" + this.createdAt + ")";
    }
}
