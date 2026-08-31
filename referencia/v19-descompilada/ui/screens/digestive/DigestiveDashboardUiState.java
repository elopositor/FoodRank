package com.foodrankchallenge.ui.screens.digestive;

import com.foodrankchallenge.domain.model.BowelMovementRecord;
import com.foodrankchallenge.domain.model.DigestiveSymptomRecord;
import com.foodrankchallenge.domain.model.GasRecord;
import com.foodrankchallenge.domain.model.HealthWarning;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigestiveDashboardViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003J]\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010(\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u001aHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b \u0010\u001c¨\u0006,"}, d2 = {"Lcom/foodrankchallenge/ui/screens/digestive/DigestiveDashboardUiState;", "", "todayDate", "", "todaySymptoms", "", "Lcom/foodrankchallenge/domain/model/DigestiveSymptomRecord;", "todayBowel", "Lcom/foodrankchallenge/domain/model/BowelMovementRecord;", "todayGas", "Lcom/foodrankchallenge/domain/model/GasRecord;", "recentWarnings", "Lcom/foodrankchallenge/domain/model/HealthWarning;", "isLoading", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "getTodayDate", "()Ljava/lang/String;", "getTodaySymptoms", "()Ljava/util/List;", "getTodayBowel", "getTodayGas", "getRecentWarnings", "()Z", "totalSymptomsToday", "", "getTotalSymptomsToday", "()I", "totalBowelToday", "getTotalBowelToday", "totalGasToday", "getTotalGasToday", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigestiveDashboardUiState {
    public static final int $stable = 8;
    private final boolean isLoading;
    private final List<HealthWarning> recentWarnings;
    private final List<BowelMovementRecord> todayBowel;
    private final String todayDate;
    private final List<GasRecord> todayGas;
    private final List<DigestiveSymptomRecord> todaySymptoms;

    public DigestiveDashboardUiState() {
        this(null, null, null, null, null, false, 63, null);
    }

    public DigestiveDashboardUiState(String todayDate, List<DigestiveSymptomRecord> todaySymptoms, List<BowelMovementRecord> todayBowel, List<GasRecord> todayGas, List<HealthWarning> recentWarnings, boolean z) {
        Intrinsics.checkNotNullParameter(todayDate, "todayDate");
        Intrinsics.checkNotNullParameter(todaySymptoms, "todaySymptoms");
        Intrinsics.checkNotNullParameter(todayBowel, "todayBowel");
        Intrinsics.checkNotNullParameter(todayGas, "todayGas");
        Intrinsics.checkNotNullParameter(recentWarnings, "recentWarnings");
        this.todayDate = todayDate;
        this.todaySymptoms = todaySymptoms;
        this.todayBowel = todayBowel;
        this.todayGas = todayGas;
        this.recentWarnings = recentWarnings;
        this.isLoading = z;
    }

    public /* synthetic */ DigestiveDashboardUiState(String str, List list, List list2, List list3, List list4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2, (i & 8) != 0 ? CollectionsKt.emptyList() : list3, (i & 16) != 0 ? CollectionsKt.emptyList() : list4, (i & 32) != 0 ? true : z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DigestiveDashboardUiState copy$default(DigestiveDashboardUiState digestiveDashboardUiState, String str, List list, List list2, List list3, List list4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = digestiveDashboardUiState.todayDate;
        }
        if ((i & 2) != 0) {
            list = digestiveDashboardUiState.todaySymptoms;
        }
        List list5 = list;
        if ((i & 4) != 0) {
            list2 = digestiveDashboardUiState.todayBowel;
        }
        List list6 = list2;
        if ((i & 8) != 0) {
            list3 = digestiveDashboardUiState.todayGas;
        }
        List list7 = list3;
        if ((i & 16) != 0) {
            list4 = digestiveDashboardUiState.recentWarnings;
        }
        List list8 = list4;
        if ((i & 32) != 0) {
            z = digestiveDashboardUiState.isLoading;
        }
        return digestiveDashboardUiState.copy(str, list5, list6, list7, list8, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTodayDate() {
        return this.todayDate;
    }

    public final List<DigestiveSymptomRecord> component2() {
        return this.todaySymptoms;
    }

    public final List<BowelMovementRecord> component3() {
        return this.todayBowel;
    }

    public final List<GasRecord> component4() {
        return this.todayGas;
    }

    public final List<HealthWarning> component5() {
        return this.recentWarnings;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public final DigestiveDashboardUiState copy(String todayDate, List<DigestiveSymptomRecord> todaySymptoms, List<BowelMovementRecord> todayBowel, List<GasRecord> todayGas, List<HealthWarning> recentWarnings, boolean isLoading) {
        Intrinsics.checkNotNullParameter(todayDate, "todayDate");
        Intrinsics.checkNotNullParameter(todaySymptoms, "todaySymptoms");
        Intrinsics.checkNotNullParameter(todayBowel, "todayBowel");
        Intrinsics.checkNotNullParameter(todayGas, "todayGas");
        Intrinsics.checkNotNullParameter(recentWarnings, "recentWarnings");
        return new DigestiveDashboardUiState(todayDate, todaySymptoms, todayBowel, todayGas, recentWarnings, isLoading);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigestiveDashboardUiState)) {
            return false;
        }
        DigestiveDashboardUiState digestiveDashboardUiState = (DigestiveDashboardUiState) other;
        return Intrinsics.areEqual(this.todayDate, digestiveDashboardUiState.todayDate) && Intrinsics.areEqual(this.todaySymptoms, digestiveDashboardUiState.todaySymptoms) && Intrinsics.areEqual(this.todayBowel, digestiveDashboardUiState.todayBowel) && Intrinsics.areEqual(this.todayGas, digestiveDashboardUiState.todayGas) && Intrinsics.areEqual(this.recentWarnings, digestiveDashboardUiState.recentWarnings) && this.isLoading == digestiveDashboardUiState.isLoading;
    }

    public final List<HealthWarning> getRecentWarnings() {
        return this.recentWarnings;
    }

    public final List<BowelMovementRecord> getTodayBowel() {
        return this.todayBowel;
    }

    public final String getTodayDate() {
        return this.todayDate;
    }

    public final List<GasRecord> getTodayGas() {
        return this.todayGas;
    }

    public final List<DigestiveSymptomRecord> getTodaySymptoms() {
        return this.todaySymptoms;
    }

    public final int getTotalBowelToday() {
        return this.todayBowel.size();
    }

    public final int getTotalGasToday() {
        return this.todayGas.size();
    }

    public final int getTotalSymptomsToday() {
        return this.todaySymptoms.size();
    }

    public int hashCode() {
        return (((((((((this.todayDate.hashCode() * 31) + this.todaySymptoms.hashCode()) * 31) + this.todayBowel.hashCode()) * 31) + this.todayGas.hashCode()) * 31) + this.recentWarnings.hashCode()) * 31) + Boolean.hashCode(this.isLoading);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "DigestiveDashboardUiState(todayDate=" + this.todayDate + ", todaySymptoms=" + this.todaySymptoms + ", todayBowel=" + this.todayBowel + ", todayGas=" + this.todayGas + ", recentWarnings=" + this.recentWarnings + ", isLoading=" + this.isLoading + ")";
    }
}
