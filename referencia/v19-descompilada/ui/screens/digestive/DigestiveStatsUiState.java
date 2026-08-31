package com.foodrankchallenge.ui.screens.digestive;

import com.foodrankchallenge.domain.model.DigestiveSymptomType;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigestiveStatsViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\f0\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0015\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u001b\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\f0\u000bHÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0013HÆ\u0003J\u009c\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\f0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\u00132\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0003HÖ\u0001J\t\u00107\u001a\u000208HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010&¨\u00069"}, d2 = {"Lcom/foodrankchallenge/ui/screens/digestive/DigestiveStatsUiState;", "", "periodDays", "", "avgBowelPerDay", "", "mostCommonBristol", "bristolDistribution", "", "bloodCount", "topSymptoms", "", "Lkotlin/Pair;", "Lcom/foodrankchallenge/domain/model/DigestiveSymptomType;", "avgSymptomIntensity", "totalSymptomEpisodes", "avgGasPerDay", "avgGasIntensity", "isLoading", "", "<init>", "(IFLjava/lang/Integer;Ljava/util/Map;ILjava/util/List;FIFFZ)V", "getPeriodDays", "()I", "getAvgBowelPerDay", "()F", "getMostCommonBristol", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBristolDistribution", "()Ljava/util/Map;", "getBloodCount", "getTopSymptoms", "()Ljava/util/List;", "getAvgSymptomIntensity", "getTotalSymptomEpisodes", "getAvgGasPerDay", "getAvgGasIntensity", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(IFLjava/lang/Integer;Ljava/util/Map;ILjava/util/List;FIFFZ)Lcom/foodrankchallenge/ui/screens/digestive/DigestiveStatsUiState;", "equals", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigestiveStatsUiState {
    public static final int $stable = 8;
    private final float avgBowelPerDay;
    private final float avgGasIntensity;
    private final float avgGasPerDay;
    private final float avgSymptomIntensity;
    private final int bloodCount;
    private final Map<Integer, Integer> bristolDistribution;
    private final boolean isLoading;
    private final Integer mostCommonBristol;
    private final int periodDays;
    private final List<Pair<DigestiveSymptomType, Integer>> topSymptoms;
    private final int totalSymptomEpisodes;

    public DigestiveStatsUiState() {
        this(0, 0.0f, null, null, 0, null, 0.0f, 0, 0.0f, 0.0f, false, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DigestiveStatsUiState(int i, float f, Integer num, Map<Integer, Integer> bristolDistribution, int i2, List<? extends Pair<? extends DigestiveSymptomType, Integer>> topSymptoms, float f2, int i3, float f3, float f4, boolean z) {
        Intrinsics.checkNotNullParameter(bristolDistribution, "bristolDistribution");
        Intrinsics.checkNotNullParameter(topSymptoms, "topSymptoms");
        this.periodDays = i;
        this.avgBowelPerDay = f;
        this.mostCommonBristol = num;
        this.bristolDistribution = bristolDistribution;
        this.bloodCount = i2;
        this.topSymptoms = topSymptoms;
        this.avgSymptomIntensity = f2;
        this.totalSymptomEpisodes = i3;
        this.avgGasPerDay = f3;
        this.avgGasIntensity = f4;
        this.isLoading = z;
    }

    public /* synthetic */ DigestiveStatsUiState(int i, float f, Integer num, Map map, int i2, List list, float f2, int i3, float f3, float f4, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 30 : i, (i4 & 2) != 0 ? 0.0f : f, (i4 & 4) != 0 ? null : num, (i4 & 8) != 0 ? MapsKt.emptyMap() : map, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? CollectionsKt.emptyList() : list, (i4 & 64) != 0 ? 0.0f : f2, (i4 & 128) == 0 ? i3 : 0, (i4 & 256) != 0 ? 0.0f : f3, (i4 & 512) == 0 ? f4 : 0.0f, (i4 & 1024) != 0 ? true : z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPeriodDays() {
        return this.periodDays;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final float getAvgGasIntensity() {
        return this.avgGasIntensity;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getAvgBowelPerDay() {
        return this.avgBowelPerDay;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMostCommonBristol() {
        return this.mostCommonBristol;
    }

    public final Map<Integer, Integer> component4() {
        return this.bristolDistribution;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getBloodCount() {
        return this.bloodCount;
    }

    public final List<Pair<DigestiveSymptomType, Integer>> component6() {
        return this.topSymptoms;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getAvgSymptomIntensity() {
        return this.avgSymptomIntensity;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getTotalSymptomEpisodes() {
        return this.totalSymptomEpisodes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getAvgGasPerDay() {
        return this.avgGasPerDay;
    }

    public final DigestiveStatsUiState copy(int periodDays, float avgBowelPerDay, Integer mostCommonBristol, Map<Integer, Integer> bristolDistribution, int bloodCount, List<? extends Pair<? extends DigestiveSymptomType, Integer>> topSymptoms, float avgSymptomIntensity, int totalSymptomEpisodes, float avgGasPerDay, float avgGasIntensity, boolean isLoading) {
        Intrinsics.checkNotNullParameter(bristolDistribution, "bristolDistribution");
        Intrinsics.checkNotNullParameter(topSymptoms, "topSymptoms");
        return new DigestiveStatsUiState(periodDays, avgBowelPerDay, mostCommonBristol, bristolDistribution, bloodCount, topSymptoms, avgSymptomIntensity, totalSymptomEpisodes, avgGasPerDay, avgGasIntensity, isLoading);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigestiveStatsUiState)) {
            return false;
        }
        DigestiveStatsUiState digestiveStatsUiState = (DigestiveStatsUiState) other;
        return this.periodDays == digestiveStatsUiState.periodDays && Float.compare(this.avgBowelPerDay, digestiveStatsUiState.avgBowelPerDay) == 0 && Intrinsics.areEqual(this.mostCommonBristol, digestiveStatsUiState.mostCommonBristol) && Intrinsics.areEqual(this.bristolDistribution, digestiveStatsUiState.bristolDistribution) && this.bloodCount == digestiveStatsUiState.bloodCount && Intrinsics.areEqual(this.topSymptoms, digestiveStatsUiState.topSymptoms) && Float.compare(this.avgSymptomIntensity, digestiveStatsUiState.avgSymptomIntensity) == 0 && this.totalSymptomEpisodes == digestiveStatsUiState.totalSymptomEpisodes && Float.compare(this.avgGasPerDay, digestiveStatsUiState.avgGasPerDay) == 0 && Float.compare(this.avgGasIntensity, digestiveStatsUiState.avgGasIntensity) == 0 && this.isLoading == digestiveStatsUiState.isLoading;
    }

    public final float getAvgBowelPerDay() {
        return this.avgBowelPerDay;
    }

    public final float getAvgGasIntensity() {
        return this.avgGasIntensity;
    }

    public final float getAvgGasPerDay() {
        return this.avgGasPerDay;
    }

    public final float getAvgSymptomIntensity() {
        return this.avgSymptomIntensity;
    }

    public final int getBloodCount() {
        return this.bloodCount;
    }

    public final Map<Integer, Integer> getBristolDistribution() {
        return this.bristolDistribution;
    }

    public final Integer getMostCommonBristol() {
        return this.mostCommonBristol;
    }

    public final int getPeriodDays() {
        return this.periodDays;
    }

    public final List<Pair<DigestiveSymptomType, Integer>> getTopSymptoms() {
        return this.topSymptoms;
    }

    public final int getTotalSymptomEpisodes() {
        return this.totalSymptomEpisodes;
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.periodDays) * 31) + Float.hashCode(this.avgBowelPerDay)) * 31) + (this.mostCommonBristol == null ? 0 : this.mostCommonBristol.hashCode())) * 31) + this.bristolDistribution.hashCode()) * 31) + Integer.hashCode(this.bloodCount)) * 31) + this.topSymptoms.hashCode()) * 31) + Float.hashCode(this.avgSymptomIntensity)) * 31) + Integer.hashCode(this.totalSymptomEpisodes)) * 31) + Float.hashCode(this.avgGasPerDay)) * 31) + Float.hashCode(this.avgGasIntensity)) * 31) + Boolean.hashCode(this.isLoading);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "DigestiveStatsUiState(periodDays=" + this.periodDays + ", avgBowelPerDay=" + this.avgBowelPerDay + ", mostCommonBristol=" + this.mostCommonBristol + ", bristolDistribution=" + this.bristolDistribution + ", bloodCount=" + this.bloodCount + ", topSymptoms=" + this.topSymptoms + ", avgSymptomIntensity=" + this.avgSymptomIntensity + ", totalSymptomEpisodes=" + this.totalSymptomEpisodes + ", avgGasPerDay=" + this.avgGasPerDay + ", avgGasIntensity=" + this.avgGasIntensity + ", isLoading=" + this.isLoading + ")";
    }
}
