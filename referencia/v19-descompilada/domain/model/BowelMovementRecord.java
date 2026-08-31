package com.foodrankchallenge.domain.model;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BowelMovementRecord.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b3\b\u0087\b\u0018\u00002\u00020\u0001B½\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\t\u0010;\u001a\u00020\nHÆ\u0003J\t\u0010<\u001a\u00020\fHÆ\u0003J\t\u0010=\u001a\u00020\u000eHÆ\u0003J\t\u0010>\u001a\u00020\u0010HÆ\u0003J\t\u0010?\u001a\u00020\bHÆ\u0003J\t\u0010@\u001a\u00020\bHÆ\u0003J\t\u0010A\u001a\u00020\u0010HÆ\u0003J\t\u0010B\u001a\u00020\u0010HÆ\u0003J\t\u0010C\u001a\u00020\u0010HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0010HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u001aHÆ\u0003J¿\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001aHÆ\u0001J\u0013\u0010I\u001a\u00020\u00102\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020\bHÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0011\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0011\u0010\u0012\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0011\u0010\u0013\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b.\u0010+R\u0011\u0010\u0014\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b/\u0010+R\u0011\u0010\u0015\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u0010+R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001eR\u0011\u0010\u0017\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b2\u0010+R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001eR\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b4\u00105¨\u0006M"}, d2 = {"Lcom/foodrankchallenge/domain/model/BowelMovementRecord;", "", "id", "", "userId", "date", "time", "bristolType", "", "quantity", "Lcom/foodrankchallenge/domain/model/BowelQuantity;", "color", "Lcom/foodrankchallenge/domain/model/BowelColor;", "smell", "Lcom/foodrankchallenge/domain/model/SmellIntensity;", "urgency", "", "pain", "straining", "incomplete", "blood", "mucus", "photoPath", "photoUploaded", "notes", "createdAt", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/foodrankchallenge/domain/model/BowelQuantity;Lcom/foodrankchallenge/domain/model/BowelColor;Lcom/foodrankchallenge/domain/model/SmellIntensity;ZIIZZZLjava/lang/String;ZLjava/lang/String;Ljava/util/Date;)V", "getId", "()Ljava/lang/String;", "getUserId", "getDate", "getTime", "getBristolType", "()I", "getQuantity", "()Lcom/foodrankchallenge/domain/model/BowelQuantity;", "getColor", "()Lcom/foodrankchallenge/domain/model/BowelColor;", "getSmell", "()Lcom/foodrankchallenge/domain/model/SmellIntensity;", "getUrgency", "()Z", "getPain", "getStraining", "getIncomplete", "getBlood", "getMucus", "getPhotoPath", "getPhotoUploaded", "getNotes", "getCreatedAt", "()Ljava/util/Date;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BowelMovementRecord {
    public static final int $stable = 8;
    private final boolean blood;
    private final int bristolType;
    private final BowelColor color;
    private final Date createdAt;
    private final String date;
    private final String id;
    private final boolean incomplete;
    private final boolean mucus;
    private final String notes;
    private final int pain;
    private final String photoPath;
    private final boolean photoUploaded;
    private final BowelQuantity quantity;
    private final SmellIntensity smell;
    private final int straining;
    private final String time;
    private final boolean urgency;
    private final String userId;

    public BowelMovementRecord() {
        this(null, null, null, null, 0, null, null, null, false, 0, 0, false, false, false, null, false, null, null, 262143, null);
    }

    public BowelMovementRecord(String id, String userId, String date, String time, int i, BowelQuantity quantity, BowelColor color, SmellIntensity smell, boolean z, int i2, int i3, boolean z2, boolean z3, boolean z4, String str, boolean z5, String notes, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(smell, "smell");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        this.id = id;
        this.userId = userId;
        this.date = date;
        this.time = time;
        this.bristolType = i;
        this.quantity = quantity;
        this.color = color;
        this.smell = smell;
        this.urgency = z;
        this.pain = i2;
        this.straining = i3;
        this.incomplete = z2;
        this.blood = z3;
        this.mucus = z4;
        this.photoPath = str;
        this.photoUploaded = z5;
        this.notes = notes;
        this.createdAt = createdAt;
    }

    public /* synthetic */ BowelMovementRecord(String str, String str2, String str3, String str4, int i, BowelQuantity bowelQuantity, BowelColor bowelColor, SmellIntensity smellIntensity, boolean z, int i2, int i3, boolean z2, boolean z3, boolean z4, String str5, boolean z5, String str6, Date date, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? "" : str4, (i4 & 16) != 0 ? 4 : i, (i4 & 32) != 0 ? BowelQuantity.NORMAL : bowelQuantity, (i4 & 64) != 0 ? BowelColor.BROWN : bowelColor, (i4 & 128) != 0 ? SmellIntensity.NORMAL : smellIntensity, (i4 & 256) != 0 ? false : z, (i4 & 512) != 0 ? 0 : i2, (i4 & 1024) != 0 ? 0 : i3, (i4 & 2048) != 0 ? false : z2, (i4 & 4096) != 0 ? false : z3, (i4 & 8192) != 0 ? false : z4, (i4 & 16384) != 0 ? null : str5, (i4 & 32768) != 0 ? false : z5, (i4 & 65536) != 0 ? "" : str6, (i4 & 131072) != 0 ? new Date() : date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getPain() {
        return this.pain;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getStraining() {
        return this.straining;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIncomplete() {
        return this.incomplete;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getBlood() {
        return this.blood;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getMucus() {
        return this.mucus;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPhotoPath() {
        return this.photoPath;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getPhotoUploaded() {
        return this.photoUploaded;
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
    public final int getBristolType() {
        return this.bristolType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BowelQuantity getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BowelColor getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final SmellIntensity getSmell() {
        return this.smell;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getUrgency() {
        return this.urgency;
    }

    public final BowelMovementRecord copy(String id, String userId, String date, String time, int bristolType, BowelQuantity quantity, BowelColor color, SmellIntensity smell, boolean urgency, int pain, int straining, boolean incomplete, boolean blood, boolean mucus, String photoPath, boolean photoUploaded, String notes, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(smell, "smell");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new BowelMovementRecord(id, userId, date, time, bristolType, quantity, color, smell, urgency, pain, straining, incomplete, blood, mucus, photoPath, photoUploaded, notes, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BowelMovementRecord)) {
            return false;
        }
        BowelMovementRecord bowelMovementRecord = (BowelMovementRecord) other;
        return Intrinsics.areEqual(this.id, bowelMovementRecord.id) && Intrinsics.areEqual(this.userId, bowelMovementRecord.userId) && Intrinsics.areEqual(this.date, bowelMovementRecord.date) && Intrinsics.areEqual(this.time, bowelMovementRecord.time) && this.bristolType == bowelMovementRecord.bristolType && this.quantity == bowelMovementRecord.quantity && this.color == bowelMovementRecord.color && this.smell == bowelMovementRecord.smell && this.urgency == bowelMovementRecord.urgency && this.pain == bowelMovementRecord.pain && this.straining == bowelMovementRecord.straining && this.incomplete == bowelMovementRecord.incomplete && this.blood == bowelMovementRecord.blood && this.mucus == bowelMovementRecord.mucus && Intrinsics.areEqual(this.photoPath, bowelMovementRecord.photoPath) && this.photoUploaded == bowelMovementRecord.photoUploaded && Intrinsics.areEqual(this.notes, bowelMovementRecord.notes) && Intrinsics.areEqual(this.createdAt, bowelMovementRecord.createdAt);
    }

    public final boolean getBlood() {
        return this.blood;
    }

    public final int getBristolType() {
        return this.bristolType;
    }

    public final BowelColor getColor() {
        return this.color;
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

    public final boolean getIncomplete() {
        return this.incomplete;
    }

    public final boolean getMucus() {
        return this.mucus;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final int getPain() {
        return this.pain;
    }

    public final String getPhotoPath() {
        return this.photoPath;
    }

    public final boolean getPhotoUploaded() {
        return this.photoUploaded;
    }

    public final BowelQuantity getQuantity() {
        return this.quantity;
    }

    public final SmellIntensity getSmell() {
        return this.smell;
    }

    public final int getStraining() {
        return this.straining;
    }

    public final String getTime() {
        return this.time;
    }

    public final boolean getUrgency() {
        return this.urgency;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.date.hashCode()) * 31) + this.time.hashCode()) * 31) + Integer.hashCode(this.bristolType)) * 31) + this.quantity.hashCode()) * 31) + this.color.hashCode()) * 31) + this.smell.hashCode()) * 31) + Boolean.hashCode(this.urgency)) * 31) + Integer.hashCode(this.pain)) * 31) + Integer.hashCode(this.straining)) * 31) + Boolean.hashCode(this.incomplete)) * 31) + Boolean.hashCode(this.blood)) * 31) + Boolean.hashCode(this.mucus)) * 31) + (this.photoPath == null ? 0 : this.photoPath.hashCode())) * 31) + Boolean.hashCode(this.photoUploaded)) * 31) + this.notes.hashCode()) * 31) + this.createdAt.hashCode();
    }

    public String toString() {
        return "BowelMovementRecord(id=" + this.id + ", userId=" + this.userId + ", date=" + this.date + ", time=" + this.time + ", bristolType=" + this.bristolType + ", quantity=" + this.quantity + ", color=" + this.color + ", smell=" + this.smell + ", urgency=" + this.urgency + ", pain=" + this.pain + ", straining=" + this.straining + ", incomplete=" + this.incomplete + ", blood=" + this.blood + ", mucus=" + this.mucus + ", photoPath=" + this.photoPath + ", photoUploaded=" + this.photoUploaded + ", notes=" + this.notes + ", createdAt=" + this.createdAt + ")";
    }
}
