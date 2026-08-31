package com.foodrankchallenge.ui.screens.evaluate;

import com.foodrankchallenge.domain.model.Meal;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingEvaluationsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/foodrankchallenge/ui/screens/evaluate/PendingEvaluationsUiState;", "", "pendingMeals", "", "Lcom/foodrankchallenge/domain/model/Meal;", "currentUserId", "", "isLoading", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;)V", "getPendingMeals", "()Ljava/util/List;", "getCurrentUserId", "()Ljava/lang/String;", "()Z", "getError", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PendingEvaluationsUiState {
    public static final int $stable = 8;
    private final String currentUserId;
    private final String error;
    private final boolean isLoading;
    private final List<Meal> pendingMeals;

    public PendingEvaluationsUiState() {
        this(null, null, false, null, 15, null);
    }

    public PendingEvaluationsUiState(List<Meal> pendingMeals, String currentUserId, boolean z, String str) {
        Intrinsics.checkNotNullParameter(pendingMeals, "pendingMeals");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        this.pendingMeals = pendingMeals;
        this.currentUserId = currentUserId;
        this.isLoading = z;
        this.error = str;
    }

    public /* synthetic */ PendingEvaluationsUiState(List list, String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PendingEvaluationsUiState copy$default(PendingEvaluationsUiState pendingEvaluationsUiState, List list, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = pendingEvaluationsUiState.pendingMeals;
        }
        if ((i & 2) != 0) {
            str = pendingEvaluationsUiState.currentUserId;
        }
        if ((i & 4) != 0) {
            z = pendingEvaluationsUiState.isLoading;
        }
        if ((i & 8) != 0) {
            str2 = pendingEvaluationsUiState.error;
        }
        return pendingEvaluationsUiState.copy(list, str, z, str2);
    }

    public final List<Meal> component1() {
        return this.pendingMeals;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentUserId() {
        return this.currentUserId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final PendingEvaluationsUiState copy(List<Meal> pendingMeals, String currentUserId, boolean isLoading, String error) {
        Intrinsics.checkNotNullParameter(pendingMeals, "pendingMeals");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        return new PendingEvaluationsUiState(pendingMeals, currentUserId, isLoading, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingEvaluationsUiState)) {
            return false;
        }
        PendingEvaluationsUiState pendingEvaluationsUiState = (PendingEvaluationsUiState) other;
        return Intrinsics.areEqual(this.pendingMeals, pendingEvaluationsUiState.pendingMeals) && Intrinsics.areEqual(this.currentUserId, pendingEvaluationsUiState.currentUserId) && this.isLoading == pendingEvaluationsUiState.isLoading && Intrinsics.areEqual(this.error, pendingEvaluationsUiState.error);
    }

    public final String getCurrentUserId() {
        return this.currentUserId;
    }

    public final String getError() {
        return this.error;
    }

    public final List<Meal> getPendingMeals() {
        return this.pendingMeals;
    }

    public int hashCode() {
        return (((((this.pendingMeals.hashCode() * 31) + this.currentUserId.hashCode()) * 31) + Boolean.hashCode(this.isLoading)) * 31) + (this.error == null ? 0 : this.error.hashCode());
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "PendingEvaluationsUiState(pendingMeals=" + this.pendingMeals + ", currentUserId=" + this.currentUserId + ", isLoading=" + this.isLoading + ", error=" + this.error + ")";
    }
}
