package com.foodrankchallenge.domain.model;

import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MealDigestiveData.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010+\u001a\u00020\u000bHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\u0010HÆ\u0003J\u0080\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u000bHÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00065"}, d2 = {"Lcom/foodrankchallenge/domain/model/MealDigestiveData;", "", "mealId", "", "userId", "tagIds", "", "customTagNames", "quantity", "Lcom/foodrankchallenge/domain/model/MealQuantity;", "satiety", "", "perceivedDigestion", "inflammatoryIndex", "digestiveIndex", "updatedAt", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/foodrankchallenge/domain/model/MealQuantity;ILjava/lang/Integer;IILjava/util/Date;)V", "getMealId", "()Ljava/lang/String;", "getUserId", "getTagIds", "()Ljava/util/List;", "getCustomTagNames", "getQuantity", "()Lcom/foodrankchallenge/domain/model/MealQuantity;", "getSatiety", "()I", "getPerceivedDigestion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInflammatoryIndex", "getDigestiveIndex", "getUpdatedAt", "()Ljava/util/Date;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/foodrankchallenge/domain/model/MealQuantity;ILjava/lang/Integer;IILjava/util/Date;)Lcom/foodrankchallenge/domain/model/MealDigestiveData;", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MealDigestiveData {
    public static final int $stable = 8;
    private final List<String> customTagNames;
    private final int digestiveIndex;
    private final int inflammatoryIndex;
    private final String mealId;
    private final Integer perceivedDigestion;
    private final MealQuantity quantity;
    private final int satiety;
    private final List<String> tagIds;
    private final Date updatedAt;
    private final String userId;

    public MealDigestiveData() {
        this(null, null, null, null, null, 0, null, 0, 0, null, 1023, null);
    }

    public MealDigestiveData(String mealId, String userId, List<String> tagIds, List<String> customTagNames, MealQuantity quantity, int i, Integer num, int i2, int i3, Date updatedAt) {
        Intrinsics.checkNotNullParameter(mealId, "mealId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(tagIds, "tagIds");
        Intrinsics.checkNotNullParameter(customTagNames, "customTagNames");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.mealId = mealId;
        this.userId = userId;
        this.tagIds = tagIds;
        this.customTagNames = customTagNames;
        this.quantity = quantity;
        this.satiety = i;
        this.perceivedDigestion = num;
        this.inflammatoryIndex = i2;
        this.digestiveIndex = i3;
        this.updatedAt = updatedAt;
    }

    public /* synthetic */ MealDigestiveData(String str, String str2, List list, List list2, MealQuantity mealQuantity, int i, Integer num, int i2, int i3, Date date, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) == 0 ? str2 : "", (i4 & 4) != 0 ? CollectionsKt.emptyList() : list, (i4 & 8) != 0 ? CollectionsKt.emptyList() : list2, (i4 & 16) != 0 ? MealQuantity.NORMAL : mealQuantity, (i4 & 32) != 0 ? 5 : i, (i4 & 64) != 0 ? null : num, (i4 & 128) != 0 ? 0 : i2, (i4 & 256) == 0 ? i3 : 0, (i4 & 512) != 0 ? new Date() : date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMealId() {
        return this.mealId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Date getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    public final List<String> component3() {
        return this.tagIds;
    }

    public final List<String> component4() {
        return this.customTagNames;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MealQuantity getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSatiety() {
        return this.satiety;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getPerceivedDigestion() {
        return this.perceivedDigestion;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getInflammatoryIndex() {
        return this.inflammatoryIndex;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getDigestiveIndex() {
        return this.digestiveIndex;
    }

    public final MealDigestiveData copy(String mealId, String userId, List<String> tagIds, List<String> customTagNames, MealQuantity quantity, int satiety, Integer perceivedDigestion, int inflammatoryIndex, int digestiveIndex, Date updatedAt) {
        Intrinsics.checkNotNullParameter(mealId, "mealId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(tagIds, "tagIds");
        Intrinsics.checkNotNullParameter(customTagNames, "customTagNames");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new MealDigestiveData(mealId, userId, tagIds, customTagNames, quantity, satiety, perceivedDigestion, inflammatoryIndex, digestiveIndex, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MealDigestiveData)) {
            return false;
        }
        MealDigestiveData mealDigestiveData = (MealDigestiveData) other;
        return Intrinsics.areEqual(this.mealId, mealDigestiveData.mealId) && Intrinsics.areEqual(this.userId, mealDigestiveData.userId) && Intrinsics.areEqual(this.tagIds, mealDigestiveData.tagIds) && Intrinsics.areEqual(this.customTagNames, mealDigestiveData.customTagNames) && this.quantity == mealDigestiveData.quantity && this.satiety == mealDigestiveData.satiety && Intrinsics.areEqual(this.perceivedDigestion, mealDigestiveData.perceivedDigestion) && this.inflammatoryIndex == mealDigestiveData.inflammatoryIndex && this.digestiveIndex == mealDigestiveData.digestiveIndex && Intrinsics.areEqual(this.updatedAt, mealDigestiveData.updatedAt);
    }

    public final List<String> getCustomTagNames() {
        return this.customTagNames;
    }

    public final int getDigestiveIndex() {
        return this.digestiveIndex;
    }

    public final int getInflammatoryIndex() {
        return this.inflammatoryIndex;
    }

    public final String getMealId() {
        return this.mealId;
    }

    public final Integer getPerceivedDigestion() {
        return this.perceivedDigestion;
    }

    public final MealQuantity getQuantity() {
        return this.quantity;
    }

    public final int getSatiety() {
        return this.satiety;
    }

    public final List<String> getTagIds() {
        return this.tagIds;
    }

    public final Date getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return (((((((((((((((((this.mealId.hashCode() * 31) + this.userId.hashCode()) * 31) + this.tagIds.hashCode()) * 31) + this.customTagNames.hashCode()) * 31) + this.quantity.hashCode()) * 31) + Integer.hashCode(this.satiety)) * 31) + (this.perceivedDigestion == null ? 0 : this.perceivedDigestion.hashCode())) * 31) + Integer.hashCode(this.inflammatoryIndex)) * 31) + Integer.hashCode(this.digestiveIndex)) * 31) + this.updatedAt.hashCode();
    }

    public String toString() {
        return "MealDigestiveData(mealId=" + this.mealId + ", userId=" + this.userId + ", tagIds=" + this.tagIds + ", customTagNames=" + this.customTagNames + ", quantity=" + this.quantity + ", satiety=" + this.satiety + ", perceivedDigestion=" + this.perceivedDigestion + ", inflammatoryIndex=" + this.inflammatoryIndex + ", digestiveIndex=" + this.digestiveIndex + ", updatedAt=" + this.updatedAt + ")";
    }
}
