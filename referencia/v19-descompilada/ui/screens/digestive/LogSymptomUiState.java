package com.foodrankchallenge.ui.screens.digestive;

import com.foodrankchallenge.domain.model.DigestiveSymptomType;
import com.google.firebase.messaging.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogSymptomViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u0015\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\t\u0010.\u001a\u00020\u000eHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u000eHÆ\u0003J\t\u00102\u001a\u00020\u000eHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0095\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00105\u001a\u00020\u000e2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\nHÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010!R\u0011\u0010\u0012\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0011\u0010&\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b'\u0010!¨\u00069"}, d2 = {"Lcom/foodrankchallenge/ui/screens/digestive/LogSymptomUiState;", "", "date", "", "time", "selectedSymptoms", "", "Lcom/foodrankchallenge/domain/model/DigestiveSymptomType;", "intensities", "", "", "durationMinutes", "stressLevel", "hasStress", "", "medication", "notes", "isSaving", "success", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V", "getDate", "()Ljava/lang/String;", "getTime", "getSelectedSymptoms", "()Ljava/util/List;", "getIntensities", "()Ljava/util/Map;", "getDurationMinutes", "getStressLevel", "()I", "getHasStress", "()Z", "getMedication", "getNotes", "getSuccess", "getError", "canSave", "getCanSave", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LogSymptomUiState {
    public static final int $stable = 8;
    private final String date;
    private final String durationMinutes;
    private final String error;
    private final boolean hasStress;
    private final Map<String, Integer> intensities;
    private final boolean isSaving;
    private final String medication;
    private final String notes;
    private final List<DigestiveSymptomType> selectedSymptoms;
    private final int stressLevel;
    private final boolean success;
    private final String time;

    public LogSymptomUiState() {
        this(null, null, null, null, null, 0, false, null, null, false, false, null, 4095, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LogSymptomUiState(String date, String time, List<? extends DigestiveSymptomType> selectedSymptoms, Map<String, Integer> intensities, String durationMinutes, int i, boolean z, String medication, String notes, boolean z2, boolean z3, String str) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(selectedSymptoms, "selectedSymptoms");
        Intrinsics.checkNotNullParameter(intensities, "intensities");
        Intrinsics.checkNotNullParameter(durationMinutes, "durationMinutes");
        Intrinsics.checkNotNullParameter(medication, "medication");
        Intrinsics.checkNotNullParameter(notes, "notes");
        this.date = date;
        this.time = time;
        this.selectedSymptoms = selectedSymptoms;
        this.intensities = intensities;
        this.durationMinutes = durationMinutes;
        this.stressLevel = i;
        this.hasStress = z;
        this.medication = medication;
        this.notes = notes;
        this.isSaving = z2;
        this.success = z3;
        this.error = str;
    }

    public /* synthetic */ LogSymptomUiState(String str, String str2, List list, Map map, String str3, int i, boolean z, String str4, String str5, boolean z2, boolean z3, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list, (i2 & 8) != 0 ? MapsKt.emptyMap() : map, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? 5 : i, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? "" : str4, (i2 & 256) == 0 ? str5 : "", (i2 & 512) != 0 ? false : z2, (i2 & 1024) == 0 ? z3 : false, (i2 & 2048) != 0 ? null : str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsSaving() {
        return this.isSaving;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    public final List<DigestiveSymptomType> component3() {
        return this.selectedSymptoms;
    }

    public final Map<String, Integer> component4() {
        return this.intensities;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDurationMinutes() {
        return this.durationMinutes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getStressLevel() {
        return this.stressLevel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHasStress() {
        return this.hasStress;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMedication() {
        return this.medication;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    public final LogSymptomUiState copy(String date, String time, List<? extends DigestiveSymptomType> selectedSymptoms, Map<String, Integer> intensities, String durationMinutes, int stressLevel, boolean hasStress, String medication, String notes, boolean isSaving, boolean success, String error) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(selectedSymptoms, "selectedSymptoms");
        Intrinsics.checkNotNullParameter(intensities, "intensities");
        Intrinsics.checkNotNullParameter(durationMinutes, "durationMinutes");
        Intrinsics.checkNotNullParameter(medication, "medication");
        Intrinsics.checkNotNullParameter(notes, "notes");
        return new LogSymptomUiState(date, time, selectedSymptoms, intensities, durationMinutes, stressLevel, hasStress, medication, notes, isSaving, success, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogSymptomUiState)) {
            return false;
        }
        LogSymptomUiState logSymptomUiState = (LogSymptomUiState) other;
        return Intrinsics.areEqual(this.date, logSymptomUiState.date) && Intrinsics.areEqual(this.time, logSymptomUiState.time) && Intrinsics.areEqual(this.selectedSymptoms, logSymptomUiState.selectedSymptoms) && Intrinsics.areEqual(this.intensities, logSymptomUiState.intensities) && Intrinsics.areEqual(this.durationMinutes, logSymptomUiState.durationMinutes) && this.stressLevel == logSymptomUiState.stressLevel && this.hasStress == logSymptomUiState.hasStress && Intrinsics.areEqual(this.medication, logSymptomUiState.medication) && Intrinsics.areEqual(this.notes, logSymptomUiState.notes) && this.isSaving == logSymptomUiState.isSaving && this.success == logSymptomUiState.success && Intrinsics.areEqual(this.error, logSymptomUiState.error);
    }

    public final boolean getCanSave() {
        return !this.selectedSymptoms.isEmpty();
    }

    public final String getDate() {
        return this.date;
    }

    public final String getDurationMinutes() {
        return this.durationMinutes;
    }

    public final String getError() {
        return this.error;
    }

    public final boolean getHasStress() {
        return this.hasStress;
    }

    public final Map<String, Integer> getIntensities() {
        return this.intensities;
    }

    public final String getMedication() {
        return this.medication;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final List<DigestiveSymptomType> getSelectedSymptoms() {
        return this.selectedSymptoms;
    }

    public final int getStressLevel() {
        return this.stressLevel;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getTime() {
        return this.time;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.date.hashCode() * 31) + this.time.hashCode()) * 31) + this.selectedSymptoms.hashCode()) * 31) + this.intensities.hashCode()) * 31) + this.durationMinutes.hashCode()) * 31) + Integer.hashCode(this.stressLevel)) * 31) + Boolean.hashCode(this.hasStress)) * 31) + this.medication.hashCode()) * 31) + this.notes.hashCode()) * 31) + Boolean.hashCode(this.isSaving)) * 31) + Boolean.hashCode(this.success)) * 31) + (this.error == null ? 0 : this.error.hashCode());
    }

    public final boolean isSaving() {
        return this.isSaving;
    }

    public String toString() {
        return "LogSymptomUiState(date=" + this.date + ", time=" + this.time + ", selectedSymptoms=" + this.selectedSymptoms + ", intensities=" + this.intensities + ", durationMinutes=" + this.durationMinutes + ", stressLevel=" + this.stressLevel + ", hasStress=" + this.hasStress + ", medication=" + this.medication + ", notes=" + this.notes + ", isSaving=" + this.isSaving + ", success=" + this.success + ", error=" + this.error + ")";
    }
}
