package com.foodrankchallenge.ui.screens.rankings;

import com.foodrankchallenge.domain.model.RankingEntry;
import com.google.firebase.messaging.Constants;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RankingsViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003JW\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\nHÆ\u0001J\u0013\u0010$\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017¨\u0006)"}, d2 = {"Lcom/foodrankchallenge/ui/screens/rankings/RankingsUiState;", "", "selectedPeriod", "Lcom/foodrankchallenge/ui/screens/rankings/RankingPeriod;", "entries", "", "Lcom/foodrankchallenge/domain/model/RankingEntry;", "currentUserId", "", "isLoading", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "selectedDate", "Ljava/util/Date;", "canGoForward", "<init>", "(Lcom/foodrankchallenge/ui/screens/rankings/RankingPeriod;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Ljava/util/Date;Z)V", "getSelectedPeriod", "()Lcom/foodrankchallenge/ui/screens/rankings/RankingPeriod;", "getEntries", "()Ljava/util/List;", "getCurrentUserId", "()Ljava/lang/String;", "()Z", "getError", "getSelectedDate", "()Ljava/util/Date;", "getCanGoForward", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RankingsUiState {
    public static final int $stable = 8;
    private final boolean canGoForward;
    private final String currentUserId;
    private final List<RankingEntry> entries;
    private final String error;
    private final boolean isLoading;
    private final Date selectedDate;
    private final RankingPeriod selectedPeriod;

    public RankingsUiState() {
        this(null, null, null, false, null, null, false, 127, null);
    }

    public RankingsUiState(RankingPeriod selectedPeriod, List<RankingEntry> entries, String currentUserId, boolean z, String str, Date selectedDate, boolean z2) {
        Intrinsics.checkNotNullParameter(selectedPeriod, "selectedPeriod");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        this.selectedPeriod = selectedPeriod;
        this.entries = entries;
        this.currentUserId = currentUserId;
        this.isLoading = z;
        this.error = str;
        this.selectedDate = selectedDate;
        this.canGoForward = z2;
    }

    public /* synthetic */ RankingsUiState(RankingPeriod rankingPeriod, List list, String str, boolean z, String str2, Date date, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? RankingPeriod.DAILY : rankingPeriod, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? true : z, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? RankingsViewModelKt.yesterday() : date, (i & 64) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RankingsUiState copy$default(RankingsUiState rankingsUiState, RankingPeriod rankingPeriod, List list, String str, boolean z, String str2, Date date, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            rankingPeriod = rankingsUiState.selectedPeriod;
        }
        if ((i & 2) != 0) {
            list = rankingsUiState.entries;
        }
        List list2 = list;
        if ((i & 4) != 0) {
            str = rankingsUiState.currentUserId;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            z = rankingsUiState.isLoading;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            str2 = rankingsUiState.error;
        }
        String str4 = str2;
        if ((i & 32) != 0) {
            date = rankingsUiState.selectedDate;
        }
        Date date2 = date;
        if ((i & 64) != 0) {
            z2 = rankingsUiState.canGoForward;
        }
        return rankingsUiState.copy(rankingPeriod, list2, str3, z3, str4, date2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RankingPeriod getSelectedPeriod() {
        return this.selectedPeriod;
    }

    public final List<RankingEntry> component2() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCurrentUserId() {
        return this.currentUserId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getSelectedDate() {
        return this.selectedDate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getCanGoForward() {
        return this.canGoForward;
    }

    public final RankingsUiState copy(RankingPeriod selectedPeriod, List<RankingEntry> entries, String currentUserId, boolean isLoading, String error, Date selectedDate, boolean canGoForward) {
        Intrinsics.checkNotNullParameter(selectedPeriod, "selectedPeriod");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        return new RankingsUiState(selectedPeriod, entries, currentUserId, isLoading, error, selectedDate, canGoForward);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RankingsUiState)) {
            return false;
        }
        RankingsUiState rankingsUiState = (RankingsUiState) other;
        return this.selectedPeriod == rankingsUiState.selectedPeriod && Intrinsics.areEqual(this.entries, rankingsUiState.entries) && Intrinsics.areEqual(this.currentUserId, rankingsUiState.currentUserId) && this.isLoading == rankingsUiState.isLoading && Intrinsics.areEqual(this.error, rankingsUiState.error) && Intrinsics.areEqual(this.selectedDate, rankingsUiState.selectedDate) && this.canGoForward == rankingsUiState.canGoForward;
    }

    public final boolean getCanGoForward() {
        return this.canGoForward;
    }

    public final String getCurrentUserId() {
        return this.currentUserId;
    }

    public final List<RankingEntry> getEntries() {
        return this.entries;
    }

    public final String getError() {
        return this.error;
    }

    public final Date getSelectedDate() {
        return this.selectedDate;
    }

    public final RankingPeriod getSelectedPeriod() {
        return this.selectedPeriod;
    }

    public int hashCode() {
        return (((((((((((this.selectedPeriod.hashCode() * 31) + this.entries.hashCode()) * 31) + this.currentUserId.hashCode()) * 31) + Boolean.hashCode(this.isLoading)) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + this.selectedDate.hashCode()) * 31) + Boolean.hashCode(this.canGoForward);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "RankingsUiState(selectedPeriod=" + this.selectedPeriod + ", entries=" + this.entries + ", currentUserId=" + this.currentUserId + ", isLoading=" + this.isLoading + ", error=" + this.error + ", selectedDate=" + this.selectedDate + ", canGoForward=" + this.canGoForward + ")";
    }
}
