package com.foodrankchallenge.ui.screens.digestive;

import com.foodrankchallenge.domain.model.BowelMovementRecord;
import com.foodrankchallenge.domain.model.DigestiveSymptomRecord;
import com.foodrankchallenge.domain.model.GasRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigestiveHistoryViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\nHÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/foodrankchallenge/ui/screens/digestive/DigestiveHistoryUiState;", "", "symptoms", "", "Lcom/foodrankchallenge/domain/model/DigestiveSymptomRecord;", "bowel", "Lcom/foodrankchallenge/domain/model/BowelMovementRecord;", "gas", "Lcom/foodrankchallenge/domain/model/GasRecord;", "isLoading", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "getSymptoms", "()Ljava/util/List;", "getBowel", "getGas", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigestiveHistoryUiState {
    public static final int $stable = 8;
    private final List<BowelMovementRecord> bowel;
    private final List<GasRecord> gas;
    private final boolean isLoading;
    private final List<DigestiveSymptomRecord> symptoms;

    public DigestiveHistoryUiState() {
        this(null, null, null, false, 15, null);
    }

    public DigestiveHistoryUiState(List<DigestiveSymptomRecord> symptoms, List<BowelMovementRecord> bowel, List<GasRecord> gas, boolean z) {
        Intrinsics.checkNotNullParameter(symptoms, "symptoms");
        Intrinsics.checkNotNullParameter(bowel, "bowel");
        Intrinsics.checkNotNullParameter(gas, "gas");
        this.symptoms = symptoms;
        this.bowel = bowel;
        this.gas = gas;
        this.isLoading = z;
    }

    public /* synthetic */ DigestiveHistoryUiState(List list, List list2, List list3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? CollectionsKt.emptyList() : list3, (i & 8) != 0 ? true : z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DigestiveHistoryUiState copy$default(DigestiveHistoryUiState digestiveHistoryUiState, List list, List list2, List list3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = digestiveHistoryUiState.symptoms;
        }
        if ((i & 2) != 0) {
            list2 = digestiveHistoryUiState.bowel;
        }
        if ((i & 4) != 0) {
            list3 = digestiveHistoryUiState.gas;
        }
        if ((i & 8) != 0) {
            z = digestiveHistoryUiState.isLoading;
        }
        return digestiveHistoryUiState.copy(list, list2, list3, z);
    }

    public final List<DigestiveSymptomRecord> component1() {
        return this.symptoms;
    }

    public final List<BowelMovementRecord> component2() {
        return this.bowel;
    }

    public final List<GasRecord> component3() {
        return this.gas;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public final DigestiveHistoryUiState copy(List<DigestiveSymptomRecord> symptoms, List<BowelMovementRecord> bowel, List<GasRecord> gas, boolean isLoading) {
        Intrinsics.checkNotNullParameter(symptoms, "symptoms");
        Intrinsics.checkNotNullParameter(bowel, "bowel");
        Intrinsics.checkNotNullParameter(gas, "gas");
        return new DigestiveHistoryUiState(symptoms, bowel, gas, isLoading);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigestiveHistoryUiState)) {
            return false;
        }
        DigestiveHistoryUiState digestiveHistoryUiState = (DigestiveHistoryUiState) other;
        return Intrinsics.areEqual(this.symptoms, digestiveHistoryUiState.symptoms) && Intrinsics.areEqual(this.bowel, digestiveHistoryUiState.bowel) && Intrinsics.areEqual(this.gas, digestiveHistoryUiState.gas) && this.isLoading == digestiveHistoryUiState.isLoading;
    }

    public final List<BowelMovementRecord> getBowel() {
        return this.bowel;
    }

    public final List<GasRecord> getGas() {
        return this.gas;
    }

    public final List<DigestiveSymptomRecord> getSymptoms() {
        return this.symptoms;
    }

    public int hashCode() {
        return (((((this.symptoms.hashCode() * 31) + this.bowel.hashCode()) * 31) + this.gas.hashCode()) * 31) + Boolean.hashCode(this.isLoading);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "DigestiveHistoryUiState(symptoms=" + this.symptoms + ", bowel=" + this.bowel + ", gas=" + this.gas + ", isLoading=" + this.isLoading + ")";
    }
}
