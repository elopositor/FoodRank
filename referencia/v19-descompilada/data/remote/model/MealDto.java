package com.foodrankchallenge.data.remote.model;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.DocumentId;
import com.google.firebase.firestore.ServerTimestamp;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirestoreModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00101\u001a\u00020\u000fHÆ\u0003J\t\u00102\u001a\u00020\u0011HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J¡\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0011HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001e¨\u0006;"}, d2 = {"Lcom/foodrankchallenge/data/remote/model/MealDto;", "", "id", "", "authorId", "authorName", "authorPhotoUrl", "type", "photoUrl", "photoUrls", "", "comment", "createdAt", "Lcom/google/firebase/Timestamp;", "averageScore", "", "evaluationCount", "", "eatingWith", "eatingWithNames", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/google/firebase/Timestamp;DILjava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getAuthorId", "getAuthorName", "getAuthorPhotoUrl", "getType", "getPhotoUrl", "getPhotoUrls", "()Ljava/util/List;", "getComment", "getCreatedAt", "()Lcom/google/firebase/Timestamp;", "getAverageScore", "()D", "getEvaluationCount", "()I", "getEatingWith", "getEatingWithNames", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MealDto {
    public static final int $stable = 8;
    private final String authorId;
    private final String authorName;
    private final String authorPhotoUrl;
    private final double averageScore;
    private final String comment;

    @ServerTimestamp
    private final Timestamp createdAt;
    private final List<String> eatingWith;
    private final List<String> eatingWithNames;
    private final int evaluationCount;

    @DocumentId
    private final String id;
    private final String photoUrl;
    private final List<String> photoUrls;
    private final String type;

    public MealDto() {
        this(null, null, null, null, null, null, null, null, null, 0.0d, 0, null, null, 8191, null);
    }

    public MealDto(String id, String authorId, String authorName, String str, String type, String photoUrl, List<String> photoUrls, String comment, Timestamp timestamp, double d, int i, List<String> eatingWith, List<String> eatingWithNames) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(authorName, "authorName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(photoUrl, "photoUrl");
        Intrinsics.checkNotNullParameter(photoUrls, "photoUrls");
        Intrinsics.checkNotNullParameter(comment, "comment");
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
        this.createdAt = timestamp;
        this.averageScore = d;
        this.evaluationCount = i;
        this.eatingWith = eatingWith;
        this.eatingWithNames = eatingWithNames;
    }

    public /* synthetic */ MealDto(String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, Timestamp timestamp, double d, int i, List list2, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? "LUNCH" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? CollectionsKt.emptyList() : list, (i2 & 128) == 0 ? str7 : "", (i2 & 256) == 0 ? timestamp : null, (i2 & 512) != 0 ? 0.0d : d, (i2 & 1024) != 0 ? 0 : i, (i2 & 2048) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 4096) != 0 ? CollectionsKt.emptyList() : list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getAverageScore() {
        return this.averageScore;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getEvaluationCount() {
        return this.evaluationCount;
    }

    public final List<String> component12() {
        return this.eatingWith;
    }

    public final List<String> component13() {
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
    public final String getType() {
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
    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    public final MealDto copy(String id, String authorId, String authorName, String authorPhotoUrl, String type, String photoUrl, List<String> photoUrls, String comment, Timestamp createdAt, double averageScore, int evaluationCount, List<String> eatingWith, List<String> eatingWithNames) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(authorName, "authorName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(photoUrl, "photoUrl");
        Intrinsics.checkNotNullParameter(photoUrls, "photoUrls");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(eatingWith, "eatingWith");
        Intrinsics.checkNotNullParameter(eatingWithNames, "eatingWithNames");
        return new MealDto(id, authorId, authorName, authorPhotoUrl, type, photoUrl, photoUrls, comment, createdAt, averageScore, evaluationCount, eatingWith, eatingWithNames);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MealDto)) {
            return false;
        }
        MealDto mealDto = (MealDto) other;
        return Intrinsics.areEqual(this.id, mealDto.id) && Intrinsics.areEqual(this.authorId, mealDto.authorId) && Intrinsics.areEqual(this.authorName, mealDto.authorName) && Intrinsics.areEqual(this.authorPhotoUrl, mealDto.authorPhotoUrl) && Intrinsics.areEqual(this.type, mealDto.type) && Intrinsics.areEqual(this.photoUrl, mealDto.photoUrl) && Intrinsics.areEqual(this.photoUrls, mealDto.photoUrls) && Intrinsics.areEqual(this.comment, mealDto.comment) && Intrinsics.areEqual(this.createdAt, mealDto.createdAt) && Double.compare(this.averageScore, mealDto.averageScore) == 0 && this.evaluationCount == mealDto.evaluationCount && Intrinsics.areEqual(this.eatingWith, mealDto.eatingWith) && Intrinsics.areEqual(this.eatingWithNames, mealDto.eatingWithNames);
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

    public final Timestamp getCreatedAt() {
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

    public final String getId() {
        return this.id;
    }

    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    public final List<String> getPhotoUrls() {
        return this.photoUrls;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.id.hashCode() * 31) + this.authorId.hashCode()) * 31) + this.authorName.hashCode()) * 31) + (this.authorPhotoUrl == null ? 0 : this.authorPhotoUrl.hashCode())) * 31) + this.type.hashCode()) * 31) + this.photoUrl.hashCode()) * 31) + this.photoUrls.hashCode()) * 31) + this.comment.hashCode()) * 31) + (this.createdAt != null ? this.createdAt.hashCode() : 0)) * 31) + Double.hashCode(this.averageScore)) * 31) + Integer.hashCode(this.evaluationCount)) * 31) + this.eatingWith.hashCode()) * 31) + this.eatingWithNames.hashCode();
    }

    public String toString() {
        return "MealDto(id=" + this.id + ", authorId=" + this.authorId + ", authorName=" + this.authorName + ", authorPhotoUrl=" + this.authorPhotoUrl + ", type=" + this.type + ", photoUrl=" + this.photoUrl + ", photoUrls=" + this.photoUrls + ", comment=" + this.comment + ", createdAt=" + this.createdAt + ", averageScore=" + this.averageScore + ", evaluationCount=" + this.evaluationCount + ", eatingWith=" + this.eatingWith + ", eatingWithNames=" + this.eatingWithNames + ")";
    }
}
