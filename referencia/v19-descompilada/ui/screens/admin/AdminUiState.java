package com.foodrankchallenge.ui.screens.admin;

import com.foodrankchallenge.domain.model.User;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdminViewModel.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003Jg\u0010$\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0006HÖ\u0001J\t\u0010(\u001a\u00020\u000bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017¨\u0006)"}, d2 = {"Lcom/foodrankchallenge/ui/screens/admin/AdminUiState;", "", "users", "", "Lcom/foodrankchallenge/domain/model/User;", "totalMeals", "", "totalEvaluations", "isLoading", "", "isDeletingUserId", "", "confirmDeleteUser", "successMessage", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Ljava/util/List;IIZLjava/lang/String;Lcom/foodrankchallenge/domain/model/User;Ljava/lang/String;Ljava/lang/String;)V", "getUsers", "()Ljava/util/List;", "getTotalMeals", "()I", "getTotalEvaluations", "()Z", "()Ljava/lang/String;", "getConfirmDeleteUser", "()Lcom/foodrankchallenge/domain/model/User;", "getSuccessMessage", "getError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AdminUiState {
    public static final int $stable = 8;
    private final User confirmDeleteUser;
    private final String error;
    private final String isDeletingUserId;
    private final boolean isLoading;
    private final String successMessage;
    private final int totalEvaluations;
    private final int totalMeals;
    private final List<User> users;

    public AdminUiState() {
        this(null, 0, 0, false, null, null, null, null, 255, null);
    }

    public AdminUiState(List<User> users, int i, int i2, boolean z, String str, User user, String str2, String str3) {
        Intrinsics.checkNotNullParameter(users, "users");
        this.users = users;
        this.totalMeals = i;
        this.totalEvaluations = i2;
        this.isLoading = z;
        this.isDeletingUserId = str;
        this.confirmDeleteUser = user;
        this.successMessage = str2;
        this.error = str3;
    }

    public /* synthetic */ AdminUiState(List list, int i, int i2, boolean z, String str, User user, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? CollectionsKt.emptyList() : list, (i3 & 2) != 0 ? 0 : i, (i3 & 4) == 0 ? i2 : 0, (i3 & 8) != 0 ? true : z, (i3 & 16) != 0 ? null : str, (i3 & 32) != 0 ? null : user, (i3 & 64) != 0 ? null : str2, (i3 & 128) == 0 ? str3 : null);
    }

    public final List<User> component1() {
        return this.users;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalMeals() {
        return this.totalMeals;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalEvaluations() {
        return this.totalEvaluations;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIsDeletingUserId() {
        return this.isDeletingUserId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final User getConfirmDeleteUser() {
        return this.confirmDeleteUser;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSuccessMessage() {
        return this.successMessage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final AdminUiState copy(List<User> users, int totalMeals, int totalEvaluations, boolean isLoading, String isDeletingUserId, User confirmDeleteUser, String successMessage, String error) {
        Intrinsics.checkNotNullParameter(users, "users");
        return new AdminUiState(users, totalMeals, totalEvaluations, isLoading, isDeletingUserId, confirmDeleteUser, successMessage, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdminUiState)) {
            return false;
        }
        AdminUiState adminUiState = (AdminUiState) other;
        return Intrinsics.areEqual(this.users, adminUiState.users) && this.totalMeals == adminUiState.totalMeals && this.totalEvaluations == adminUiState.totalEvaluations && this.isLoading == adminUiState.isLoading && Intrinsics.areEqual(this.isDeletingUserId, adminUiState.isDeletingUserId) && Intrinsics.areEqual(this.confirmDeleteUser, adminUiState.confirmDeleteUser) && Intrinsics.areEqual(this.successMessage, adminUiState.successMessage) && Intrinsics.areEqual(this.error, adminUiState.error);
    }

    public final User getConfirmDeleteUser() {
        return this.confirmDeleteUser;
    }

    public final String getError() {
        return this.error;
    }

    public final String getSuccessMessage() {
        return this.successMessage;
    }

    public final int getTotalEvaluations() {
        return this.totalEvaluations;
    }

    public final int getTotalMeals() {
        return this.totalMeals;
    }

    public final List<User> getUsers() {
        return this.users;
    }

    public int hashCode() {
        return (((((((((((((this.users.hashCode() * 31) + Integer.hashCode(this.totalMeals)) * 31) + Integer.hashCode(this.totalEvaluations)) * 31) + Boolean.hashCode(this.isLoading)) * 31) + (this.isDeletingUserId == null ? 0 : this.isDeletingUserId.hashCode())) * 31) + (this.confirmDeleteUser == null ? 0 : this.confirmDeleteUser.hashCode())) * 31) + (this.successMessage == null ? 0 : this.successMessage.hashCode())) * 31) + (this.error != null ? this.error.hashCode() : 0);
    }

    public final String isDeletingUserId() {
        return this.isDeletingUserId;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "AdminUiState(users=" + this.users + ", totalMeals=" + this.totalMeals + ", totalEvaluations=" + this.totalEvaluations + ", isLoading=" + this.isLoading + ", isDeletingUserId=" + this.isDeletingUserId + ", confirmDeleteUser=" + this.confirmDeleteUser + ", successMessage=" + this.successMessage + ", error=" + this.error + ")";
    }
}
