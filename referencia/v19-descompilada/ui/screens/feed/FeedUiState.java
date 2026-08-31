package com.foodrankchallenge.ui.screens.feed;

import com.foodrankchallenge.domain.model.Meal;
import com.google.firebase.messaging.Constants;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedViewModel.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003Ji\u0010*\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000f\u001a\u00020\tHÆ\u0001J\u0013\u0010+\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\tHÖ\u0001J\t\u0010.\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0013R\u0011\u0010 \u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001a¨\u0006/"}, d2 = {"Lcom/foodrankchallenge/ui/screens/feed/FeedUiState;", "", "allMeals", "", "Lcom/foodrankchallenge/domain/model/Meal;", "evaluatedMealIds", "", "", "pendingCount", "", "currentUserId", "isLoading", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "deletingMealId", "displayedCount", "<init>", "(Ljava/util/List;Ljava/util/Set;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;I)V", "getAllMeals", "()Ljava/util/List;", "getEvaluatedMealIds", "()Ljava/util/Set;", "getPendingCount", "()I", "getCurrentUserId", "()Ljava/lang/String;", "()Z", "getError", "getDeletingMealId", "getDisplayedCount", "meals", "getMeals", "hasMore", "getHasMore", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeedUiState {
    public static final int $stable = 8;
    private final List<Meal> allMeals;
    private final String currentUserId;
    private final String deletingMealId;
    private final int displayedCount;
    private final String error;
    private final Set<String> evaluatedMealIds;
    private final boolean isLoading;
    private final int pendingCount;

    public FeedUiState() {
        this(null, null, 0, null, false, null, null, 0, 255, null);
    }

    public FeedUiState(List<Meal> allMeals, Set<String> evaluatedMealIds, int i, String currentUserId, boolean z, String str, String str2, int i2) {
        Intrinsics.checkNotNullParameter(allMeals, "allMeals");
        Intrinsics.checkNotNullParameter(evaluatedMealIds, "evaluatedMealIds");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        this.allMeals = allMeals;
        this.evaluatedMealIds = evaluatedMealIds;
        this.pendingCount = i;
        this.currentUserId = currentUserId;
        this.isLoading = z;
        this.error = str;
        this.deletingMealId = str2;
        this.displayedCount = i2;
    }

    public /* synthetic */ FeedUiState(List list, Set set, int i, String str, boolean z, String str2, String str3, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? CollectionsKt.emptyList() : list, (i3 & 2) != 0 ? SetsKt.emptySet() : set, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? "" : str, (i3 & 16) != 0 ? true : z, (i3 & 32) != 0 ? null : str2, (i3 & 64) == 0 ? str3 : null, (i3 & 128) != 0 ? 5 : i2);
    }

    public final List<Meal> component1() {
        return this.allMeals;
    }

    public final Set<String> component2() {
        return this.evaluatedMealIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPendingCount() {
        return this.pendingCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCurrentUserId() {
        return this.currentUserId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDeletingMealId() {
        return this.deletingMealId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getDisplayedCount() {
        return this.displayedCount;
    }

    public final FeedUiState copy(List<Meal> allMeals, Set<String> evaluatedMealIds, int pendingCount, String currentUserId, boolean isLoading, String error, String deletingMealId, int displayedCount) {
        Intrinsics.checkNotNullParameter(allMeals, "allMeals");
        Intrinsics.checkNotNullParameter(evaluatedMealIds, "evaluatedMealIds");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        return new FeedUiState(allMeals, evaluatedMealIds, pendingCount, currentUserId, isLoading, error, deletingMealId, displayedCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedUiState)) {
            return false;
        }
        FeedUiState feedUiState = (FeedUiState) other;
        return Intrinsics.areEqual(this.allMeals, feedUiState.allMeals) && Intrinsics.areEqual(this.evaluatedMealIds, feedUiState.evaluatedMealIds) && this.pendingCount == feedUiState.pendingCount && Intrinsics.areEqual(this.currentUserId, feedUiState.currentUserId) && this.isLoading == feedUiState.isLoading && Intrinsics.areEqual(this.error, feedUiState.error) && Intrinsics.areEqual(this.deletingMealId, feedUiState.deletingMealId) && this.displayedCount == feedUiState.displayedCount;
    }

    public final List<Meal> getAllMeals() {
        return this.allMeals;
    }

    public final String getCurrentUserId() {
        return this.currentUserId;
    }

    public final String getDeletingMealId() {
        return this.deletingMealId;
    }

    public final int getDisplayedCount() {
        return this.displayedCount;
    }

    public final String getError() {
        return this.error;
    }

    public final Set<String> getEvaluatedMealIds() {
        return this.evaluatedMealIds;
    }

    public final boolean getHasMore() {
        return this.displayedCount < this.allMeals.size();
    }

    public final List<Meal> getMeals() {
        return CollectionsKt.take(this.allMeals, this.displayedCount);
    }

    public final int getPendingCount() {
        return this.pendingCount;
    }

    public int hashCode() {
        return (((((((((((((this.allMeals.hashCode() * 31) + this.evaluatedMealIds.hashCode()) * 31) + Integer.hashCode(this.pendingCount)) * 31) + this.currentUserId.hashCode()) * 31) + Boolean.hashCode(this.isLoading)) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + (this.deletingMealId != null ? this.deletingMealId.hashCode() : 0)) * 31) + Integer.hashCode(this.displayedCount);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "FeedUiState(allMeals=" + this.allMeals + ", evaluatedMealIds=" + this.evaluatedMealIds + ", pendingCount=" + this.pendingCount + ", currentUserId=" + this.currentUserId + ", isLoading=" + this.isLoading + ", error=" + this.error + ", deletingMealId=" + this.deletingMealId + ", displayedCount=" + this.displayedCount + ")";
    }
}
