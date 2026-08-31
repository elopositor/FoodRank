package com.foodrankchallenge.domain.model;

import com.google.firebase.messaging.Constants;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AiEvaluation.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J]\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\nHÖ\u0001J\t\u0010(\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u0006)"}, d2 = {"Lcom/foodrankchallenge/domain/model/AiEvaluation;", "", "overallScore", "", "parameterScores", "", "", "feedback", "emoji", "estimatedKcal", "", "createdAt", "Ljava/util/Date;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(DLjava/util/Map;Ljava/lang/String;Ljava/lang/String;ILjava/util/Date;Ljava/lang/String;)V", "getOverallScore", "()D", "getParameterScores", "()Ljava/util/Map;", "getFeedback", "()Ljava/lang/String;", "getEmoji", "getEstimatedKcal", "()I", "getCreatedAt", "()Ljava/util/Date;", "getError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AiEvaluation {
    public static final int $stable = 8;
    private final Date createdAt;
    private final String emoji;
    private final String error;
    private final int estimatedKcal;
    private final String feedback;
    private final double overallScore;
    private final Map<String, Double> parameterScores;

    public AiEvaluation() {
        this(0.0d, null, null, null, 0, null, null, 127, null);
    }

    public AiEvaluation(double d, Map<String, Double> parameterScores, String feedback, String emoji, int i, Date createdAt, String str) {
        Intrinsics.checkNotNullParameter(parameterScores, "parameterScores");
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        this.overallScore = d;
        this.parameterScores = parameterScores;
        this.feedback = feedback;
        this.emoji = emoji;
        this.estimatedKcal = i;
        this.createdAt = createdAt;
        this.error = str;
    }

    public /* synthetic */ AiEvaluation(double d, Map map, String str, String str2, int i, Date date, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0d : d, (i2 & 2) != 0 ? MapsKt.emptyMap() : map, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "🤖" : str2, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? new Date() : date, (i2 & 64) != 0 ? null : str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getOverallScore() {
        return this.overallScore;
    }

    public final Map<String, Double> component2() {
        return this.parameterScores;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFeedback() {
        return this.feedback;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmoji() {
        return this.emoji;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getEstimatedKcal() {
        return this.estimatedKcal;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final AiEvaluation copy(double overallScore, Map<String, Double> parameterScores, String feedback, String emoji, int estimatedKcal, Date createdAt, String error) {
        Intrinsics.checkNotNullParameter(parameterScores, "parameterScores");
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new AiEvaluation(overallScore, parameterScores, feedback, emoji, estimatedKcal, createdAt, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiEvaluation)) {
            return false;
        }
        AiEvaluation aiEvaluation = (AiEvaluation) other;
        return Double.compare(this.overallScore, aiEvaluation.overallScore) == 0 && Intrinsics.areEqual(this.parameterScores, aiEvaluation.parameterScores) && Intrinsics.areEqual(this.feedback, aiEvaluation.feedback) && Intrinsics.areEqual(this.emoji, aiEvaluation.emoji) && this.estimatedKcal == aiEvaluation.estimatedKcal && Intrinsics.areEqual(this.createdAt, aiEvaluation.createdAt) && Intrinsics.areEqual(this.error, aiEvaluation.error);
    }

    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final String getEmoji() {
        return this.emoji;
    }

    public final String getError() {
        return this.error;
    }

    public final int getEstimatedKcal() {
        return this.estimatedKcal;
    }

    public final String getFeedback() {
        return this.feedback;
    }

    public final double getOverallScore() {
        return this.overallScore;
    }

    public final Map<String, Double> getParameterScores() {
        return this.parameterScores;
    }

    public int hashCode() {
        return (((((((((((Double.hashCode(this.overallScore) * 31) + this.parameterScores.hashCode()) * 31) + this.feedback.hashCode()) * 31) + this.emoji.hashCode()) * 31) + Integer.hashCode(this.estimatedKcal)) * 31) + this.createdAt.hashCode()) * 31) + (this.error == null ? 0 : this.error.hashCode());
    }

    public String toString() {
        return "AiEvaluation(overallScore=" + this.overallScore + ", parameterScores=" + this.parameterScores + ", feedback=" + this.feedback + ", emoji=" + this.emoji + ", estimatedKcal=" + this.estimatedKcal + ", createdAt=" + this.createdAt + ", error=" + this.error + ")";
    }
}
