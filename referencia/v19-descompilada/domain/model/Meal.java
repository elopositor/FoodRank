package com.foodrankchallenge.domain.model;

import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Meal.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u000eHÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bHÆ\u0003J\t\u00107\u001a\u00020\u0012HÆ\u0003J\t\u00108\u001a\u00020\u0014HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J¯\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0014HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"¨\u0006A"}, d2 = {"Lcom/foodrankchallenge/domain/model/Meal;", "", "id", "", "authorId", "authorName", "authorPhotoUrl", "type", "Lcom/foodrankchallenge/domain/model/MealType;", "photoUrl", "photoUrls", "", "comment", "createdAt", "Ljava/util/Date;", "evaluations", "Lcom/foodrankchallenge/domain/model/Evaluation;", "averageScore", "", "evaluationCount", "", "eatingWith", "eatingWithNames", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/foodrankchallenge/domain/model/MealType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Date;Ljava/util/List;DILjava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getAuthorId", "getAuthorName", "getAuthorPhotoUrl", "getType", "()Lcom/foodrankchallenge/domain/model/MealType;", "getPhotoUrl", "getPhotoUrls", "()Ljava/util/List;", "getComment", "getCreatedAt", "()Ljava/util/Date;", "getEvaluations", "getAverageScore", "()D", "getEvaluationCount", "()I", "getEatingWith", "getEatingWithNames", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Meal {
    public static final int $stable = 8;
    private final String authorId;
    private final String authorName;
    private final String authorPhotoUrl;
    private final double averageScore;
    private final String comment;
    private final Date createdAt;
    private final List<String> eatingWith;
    private final List<String> eatingWithNames;
    private final int evaluationCount;
    private final List<Evaluation> evaluations;
    private final String id;
    private final String photoUrl;
    private final List<String> photoUrls;
    private final MealType type;

    public Meal() {
        this(null, null, null, null, null, null, null, null, null, null, 0.0d, 0, null, null, 16383, null);
    }

    public Meal(String id, String authorId, String authorName, String str, MealType type, String photoUrl, List<String> photoUrls, String comment, Date createdAt, List<Evaluation> evaluations, double d, int i, List<String> eatingWith, List<String> eatingWithNames) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(authorName, "authorName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(photoUrl, "photoUrl");
        Intrinsics.checkNotNullParameter(photoUrls, "photoUrls");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(evaluations, "evaluations");
        Intrinsics.checkNotNullParameter(eatingWith, "eatingWith");
        Intrinsics.checkNotNullParameter(eatingWithNames, "eatingWithNames");
        this.id = id;
        this.authorId = authorId;
        this.authorName = authorName;
        this.authorPhotoUrl = str;
        this.type = type;
        this.photoUrl = photoUrl;
        this.photoUrls = photoUrls;
        this.comment = comment;
        this.createdAt = createdAt;
        this.evaluations = evaluations;
        this.averageScore = d;
        this.evaluationCount = i;
        this.eatingWith = eatingWith;
        this.eatingWithNames = eatingWithNames;
    }

    public /* synthetic */ Meal(String str, String str2, String str3, String str4, MealType mealType, String str5, List list, String str6, Date date, List list2, double d, int i, List list3, List list4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? MealType.LUNCH : mealType, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? CollectionsKt.emptyList() : list, (i2 & 128) == 0 ? str6 : "", (i2 & 256) != 0 ? new Date() : date, (i2 & 512) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 1024) != 0 ? 0.0d : d, (i2 & 2048) != 0 ? 0 : i, (i2 & 4096) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 8192) != 0 ? CollectionsKt.emptyList() : list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<Evaluation> component10() {
        return this.evaluations;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getAverageScore() {
        return this.averageScore;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getEvaluationCount() {
        return this.evaluationCount;
    }

    public final List<String> component13() {
        return this.eatingWith;
    }

    public final List<String> component14() {
        return this.eatingWithNames;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAuthorId() {
        return this.authorId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuthorName() {
        return this.authorName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAuthorPhotoUrl() {
        return this.authorPhotoUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MealType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    public final List<String> component7() {
        return this.photoUrls;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final Meal copy(String id, String authorId, String authorName, String authorPhotoUrl, MealType type, String photoUrl, List<String> photoUrls, String comment, Date createdAt, List<Evaluation> evaluations, double averageScore, int evaluationCount, List<String> eatingWith, List<String> eatingWithNames) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(authorName, "authorName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(photoUrl, "photoUrl");
        Intrinsics.checkNotNullParameter(photoUrls, "photoUrls");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(evaluations, "evaluations");
        Intrinsics.checkNotNullParameter(eatingWith, "eatingWith");
        Intrinsics.checkNotNullParameter(eatingWithNames, "eatingWithNames");
        return new Meal(id, authorId, authorName, authorPhotoUrl, type, photoUrl, photoUrls, comment, createdAt, evaluations, averageScore, evaluationCount, eatingWith, eatingWithNames);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Meal)) {
            return false;
        }
        Meal meal = (Meal) other;
        return Intrinsics.areEqual(this.id, meal.id) && Intrinsics.areEqual(this.authorId, meal.authorId) && Intrinsics.areEqual(this.authorName, meal.authorName) && Intrinsics.areEqual(this.authorPhotoUrl, meal.authorPhotoUrl) && this.type == meal.type && Intrinsics.areEqual(this.photoUrl, meal.photoUrl) && Intrinsics.areEqual(this.photoUrls, meal.photoUrls) && Intrinsics.areEqual(this.comment, meal.comment) && Intrinsics.areEqual(this.createdAt, meal.createdAt) && Intrinsics.areEqual(this.evaluations, meal.evaluations) && Double.compare(this.averageScore, meal.averageScore) == 0 && this.evaluationCount == meal.evaluationCount && Intrinsics.areEqual(this.eatingWith, meal.eatingWith) && Intrinsics.areEqual(this.eatingWithNames, meal.eatingWithNames);
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAuthorName() {
        return this.authorName;
    }

    public final String getAuthorPhotoUrl() {
        return this.authorPhotoUrl;
    }

    public final double getAverageScore() {
        return this.averageScore;
    }

    public final String getComment() {
        return this.comment;
    }

    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final List<String> getEatingWith() {
        return this.eatingWith;
    }

    public final List<String> getEatingWithNames() {
        return this.eatingWithNames;
    }

    public final int getEvaluationCount() {
        return this.evaluationCount;
    }

    public final List<Evaluation> getEvaluations() {
        return this.evaluations;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    public final List<String> getPhotoUrls() {
        return this.photoUrls;
    }

    public final MealType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.id.hashCode() * 31) + this.authorId.hashCode()) * 31) + this.authorName.hashCode()) * 31) + (this.authorPhotoUrl == null ? 0 : this.authorPhotoUrl.hashCode())) * 31) + this.type.hashCode()) * 31) + this.photoUrl.hashCode()) * 31) + this.photoUrls.hashCode()) * 31) + this.comment.hashCode()) * 31) + this.createdAt.hashCode()) * 31) + this.evaluations.hashCode()) * 31) + Double.hashCode(this.averageScore)) * 31) + Integer.hashCode(this.evaluationCount)) * 31) + this.eatingWith.hashCode()) * 31) + this.eatingWithNames.hashCode();
    }

    public String toString() {
        return "Meal(id=" + this.id + ", authorId=" + this.authorId + ", authorName=" + this.authorName + ", authorPhotoUrl=" + this.authorPhotoUrl + ", type=" + this.type + ", photoUrl=" + this.photoUrl + ", photoUrls=" + this.photoUrls + ", comment=" + this.comment + ", createdAt=" + this.createdAt + ", evaluations=" + this.evaluations + ", averageScore=" + this.averageScore + ", evaluationCount=" + this.evaluationCount + ", eatingWith=" + this.eatingWith + ", eatingWithNames=" + this.eatingWithNames + ")";
    }
}
