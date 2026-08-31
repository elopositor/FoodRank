package com.foodrankchallenge.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: User.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006!"}, d2 = {"Lcom/foodrankchallenge/domain/model/UserStats;", "", "totalMeals", "", "totalEvaluationsGiven", "totalEvaluationsReceived", "averageScore", "", "bestScore", "weeklyAverage", "<init>", "(IIIDDD)V", "getTotalMeals", "()I", "getTotalEvaluationsGiven", "getTotalEvaluationsReceived", "getAverageScore", "()D", "getBestScore", "getWeeklyAverage", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserStats {
    public static final int $stable = 0;
    private final double averageScore;
    private final double bestScore;
    private final int totalEvaluationsGiven;
    private final int totalEvaluationsReceived;
    private final int totalMeals;
    private final double weeklyAverage;

    public UserStats() {
        this(0, 0, 0, 0.0d, 0.0d, 0.0d, 63, null);
    }

    public UserStats(int i, int i2, int i3, double d, double d2, double d3) {
        this.totalMeals = i;
        this.totalEvaluationsGiven = i2;
        this.totalEvaluationsReceived = i3;
        this.averageScore = d;
        this.bestScore = d2;
        this.weeklyAverage = d3;
    }

    public /* synthetic */ UserStats(int i, int i2, int i3, double d, double d2, double d3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) == 0 ? i3 : 0, (i4 & 8) != 0 ? 0.0d : d, (i4 & 16) != 0 ? 0.0d : d2, (i4 & 32) == 0 ? d3 : 0.0d);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotalMeals() {
        return this.totalMeals;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalEvaluationsGiven() {
        return this.totalEvaluationsGiven;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalEvaluationsReceived() {
        return this.totalEvaluationsReceived;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getAverageScore() {
        return this.averageScore;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getBestScore() {
        return this.bestScore;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getWeeklyAverage() {
        return this.weeklyAverage;
    }

    public final UserStats copy(int totalMeals, int totalEvaluationsGiven, int totalEvaluationsReceived, double averageScore, double bestScore, double weeklyAverage) {
        return new UserStats(totalMeals, totalEvaluationsGiven, totalEvaluationsReceived, averageScore, bestScore, weeklyAverage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserStats)) {
            return false;
        }
        UserStats userStats = (UserStats) other;
        return this.totalMeals == userStats.totalMeals && this.totalEvaluationsGiven == userStats.totalEvaluationsGiven && this.totalEvaluationsReceived == userStats.totalEvaluationsReceived && Double.compare(this.averageScore, userStats.averageScore) == 0 && Double.compare(this.bestScore, userStats.bestScore) == 0 && Double.compare(this.weeklyAverage, userStats.weeklyAverage) == 0;
    }

    public final double getAverageScore() {
        return this.averageScore;
    }

    public final double getBestScore() {
        return this.bestScore;
    }

    public final int getTotalEvaluationsGiven() {
        return this.totalEvaluationsGiven;
    }

    public final int getTotalEvaluationsReceived() {
        return this.totalEvaluationsReceived;
    }

    public final int getTotalMeals() {
        return this.totalMeals;
    }

    public final double getWeeklyAverage() {
        return this.weeklyAverage;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.totalMeals) * 31) + Integer.hashCode(this.totalEvaluationsGiven)) * 31) + Integer.hashCode(this.totalEvaluationsReceived)) * 31) + Double.hashCode(this.averageScore)) * 31) + Double.hashCode(this.bestScore)) * 31) + Double.hashCode(this.weeklyAverage);
    }

    public String toString() {
        return "UserStats(totalMeals=" + this.totalMeals + ", totalEvaluationsGiven=" + this.totalEvaluationsGiven + ", totalEvaluationsReceived=" + this.totalEvaluationsReceived + ", averageScore=" + this.averageScore + ", bestScore=" + this.bestScore + ", weeklyAverage=" + this.weeklyAverage + ")";
    }
}
