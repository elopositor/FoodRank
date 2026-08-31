package com.foodrankchallenge.ui.screens.history;

import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.domain.model.MealType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserHistoryViewModel.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\fHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0017¨\u0006$"}, d2 = {"Lcom/foodrankchallenge/ui/screens/history/UserHistoryUiState;", "", "meals", "", "Lcom/foodrankchallenge/domain/model/Meal;", "userName", "", "currentUserId", "selectedFilter", "Lcom/foodrankchallenge/domain/model/MealType;", "selectedDateFilter", "isLoading", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/foodrankchallenge/domain/model/MealType;Ljava/lang/String;Z)V", "getMeals", "()Ljava/util/List;", "getUserName", "()Ljava/lang/String;", "getCurrentUserId", "getSelectedFilter", "()Lcom/foodrankchallenge/domain/model/MealType;", "getSelectedDateFilter", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserHistoryUiState {
    public static final int $stable = 8;
    private final String currentUserId;
    private final boolean isLoading;
    private final List<Meal> meals;
    private final String selectedDateFilter;
    private final MealType selectedFilter;
    private final String userName;

    public UserHistoryUiState() {
        this(null, null, null, null, null, false, 63, null);
    }

    public UserHistoryUiState(List<Meal> meals, String userName, String currentUserId, MealType mealType, String str, boolean z) {
        Intrinsics.checkNotNullParameter(meals, "meals");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        this.meals = meals;
        this.userName = userName;
        this.currentUserId = currentUserId;
        this.selectedFilter = mealType;
        this.selectedDateFilter = str;
        this.isLoading = z;
    }

    public /* synthetic */ UserHistoryUiState(List list, String str, String str2, MealType mealType, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? "" : str, (i & 4) == 0 ? str2 : "", (i & 8) != 0 ? null : mealType, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? true : z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserHistoryUiState copy$default(UserHistoryUiState userHistoryUiState, List list, String str, String str2, MealType mealType, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = userHistoryUiState.meals;
        }
        if ((i & 2) != 0) {
            str = userHistoryUiState.userName;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = userHistoryUiState.currentUserId;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            mealType = userHistoryUiState.selectedFilter;
        }
        MealType mealType2 = mealType;
        if ((i & 16) != 0) {
            str3 = userHistoryUiState.selectedDateFilter;
        }
        String str6 = str3;
        if ((i & 32) != 0) {
            z = userHistoryUiState.isLoading;
        }
        return userHistoryUiState.copy(list, str4, str5, mealType2, str6, z);
    }

    public final List<Meal> component1() {
        return this.meals;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCurrentUserId() {
        return this.currentUserId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MealType getSelectedFilter() {
        return this.selectedFilter;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSelectedDateFilter() {
        return this.selectedDateFilter;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public final UserHistoryUiState copy(List<Meal> meals, String userName, String currentUserId, MealType selectedFilter, String selectedDateFilter, boolean isLoading) {
        Intrinsics.checkNotNullParameter(meals, "meals");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        return new UserHistoryUiState(meals, userName, currentUserId, selectedFilter, selectedDateFilter, isLoading);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserHistoryUiState)) {
            return false;
        }
        UserHistoryUiState userHistoryUiState = (UserHistoryUiState) other;
        return Intrinsics.areEqual(this.meals, userHistoryUiState.meals) && Intrinsics.areEqual(this.userName, userHistoryUiState.userName) && Intrinsics.areEqual(this.currentUserId, userHistoryUiState.currentUserId) && this.selectedFilter == userHistoryUiState.selectedFilter && Intrinsics.areEqual(this.selectedDateFilter, userHistoryUiState.selectedDateFilter) && this.isLoading == userHistoryUiState.isLoading;
    }

    public final String getCurrentUserId() {
        return this.currentUserId;
    }

    public final List<Meal> getMeals() {
        return this.meals;
    }

    public final String getSelectedDateFilter() {
        return this.selectedDateFilter;
    }

    public final MealType getSelectedFilter() {
        return this.selectedFilter;
    }

    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        return (((((((((this.meals.hashCode() * 31) + this.userName.hashCode()) * 31) + this.currentUserId.hashCode()) * 31) + (this.selectedFilter == null ? 0 : this.selectedFilter.hashCode())) * 31) + (this.selectedDateFilter != null ? this.selectedDateFilter.hashCode() : 0)) * 31) + Boolean.hashCode(this.isLoading);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "UserHistoryUiState(meals=" + this.meals + ", userName=" + this.userName + ", currentUserId=" + this.currentUserId + ", selectedFilter=" + this.selectedFilter + ", selectedDateFilter=" + this.selectedDateFilter + ", isLoading=" + this.isLoading + ")";
    }
}
