package com.foodrankchallenge.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Evaluation.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\tHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, d2 = {"Lcom/foodrankchallenge/domain/model/RankingEntry;", "", "userId", "", "userName", "userPhotoUrl", "averageScore", "", "totalMeals", "", "position", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DII)V", "getUserId", "()Ljava/lang/String;", "getUserName", "getUserPhotoUrl", "getAverageScore", "()D", "getTotalMeals", "()I", "getPosition", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RankingEntry {
    public static final int $stable = 0;
    private final double averageScore;
    private final int position;
    private final int totalMeals;
    private final String userId;
    private final String userName;
    private final String userPhotoUrl;

    public RankingEntry() {
        this(null, null, null, 0.0d, 0, 0, 63, null);
    }

    public RankingEntry(String userId, String userName, String str, double d, int i, int i2) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(userName, "userName");
        this.userId = userId;
        this.userName = userName;
        this.userPhotoUrl = str;
        this.averageScore = d;
        this.totalMeals = i;
        this.position = i2;
    }

    public /* synthetic */ RankingEntry(String str, String str2, String str3, double d, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) == 0 ? str2 : "", (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? 0.0d : d, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? 0 : i2);
    }

    public static /* synthetic */ RankingEntry copy$default(RankingEntry rankingEntry, String str, String str2, String str3, double d, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = rankingEntry.userId;
        }
        if ((i3 & 2) != 0) {
            str2 = rankingEntry.userName;
        }
        String str4 = str2;
        if ((i3 & 4) != 0) {
            str3 = rankingEntry.userPhotoUrl;
        }
        String str5 = str3;
        if ((i3 & 8) != 0) {
            d = rankingEntry.averageScore;
        }
        double d2 = d;
        if ((i3 & 16) != 0) {
            i = rankingEntry.totalMeals;
        }
        int i4 = i;
        if ((i3 & 32) != 0) {
            i2 = rankingEntry.position;
        }
        return rankingEntry.copy(str, str4, str5, d2, i4, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserPhotoUrl() {
        return this.userPhotoUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getAverageScore() {
        return this.averageScore;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTotalMeals() {
        return this.totalMeals;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    public final RankingEntry copy(String userId, String userName, String userPhotoUrl, double averageScore, int totalMeals, int position) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(userName, "userName");
        return new RankingEntry(userId, userName, userPhotoUrl, averageScore, totalMeals, position);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RankingEntry)) {
            return false;
        }
        RankingEntry rankingEntry = (RankingEntry) other;
        return Intrinsics.areEqual(this.userId, rankingEntry.userId) && Intrinsics.areEqual(this.userName, rankingEntry.userName) && Intrinsics.areEqual(this.userPhotoUrl, rankingEntry.userPhotoUrl) && Double.compare(this.averageScore, rankingEntry.averageScore) == 0 && this.totalMeals == rankingEntry.totalMeals && this.position == rankingEntry.position;
    }

    public final double getAverageScore() {
        return this.averageScore;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getTotalMeals() {
        return this.totalMeals;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getUserPhotoUrl() {
        return this.userPhotoUrl;
    }

    public int hashCode() {
        return (((((((((this.userId.hashCode() * 31) + this.userName.hashCode()) * 31) + (this.userPhotoUrl == null ? 0 : this.userPhotoUrl.hashCode())) * 31) + Double.hashCode(this.averageScore)) * 31) + Integer.hashCode(this.totalMeals)) * 31) + Integer.hashCode(this.position);
    }

    public String toString() {
        return "RankingEntry(userId=" + this.userId + ", userName=" + this.userName + ", userPhotoUrl=" + this.userPhotoUrl + ", averageScore=" + this.averageScore + ", totalMeals=" + this.totalMeals + ", position=" + this.position + ")";
    }
}
