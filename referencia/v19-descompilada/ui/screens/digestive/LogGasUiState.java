package com.foodrankchallenge.ui.screens.digestive;

import com.foodrankchallenge.domain.model.GasSmell;
import com.foodrankchallenge.domain.model.GasType;
import com.foodrankchallenge.domain.model.GasVolume;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogGasViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b5\b\u0087\b\u0018\u00002\u00020\u0001B©\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\t\u00102\u001a\u00020\u0006HÆ\u0003J\t\u00103\u001a\u00020\tHÆ\u0003J\t\u00104\u001a\u00020\u000bHÆ\u0003J\t\u00105\u001a\u00020\rHÆ\u0003J\t\u00106\u001a\u00020\u000fHÆ\u0003J\t\u00107\u001a\u00020\u000bHÆ\u0003J\t\u00108\u001a\u00020\u000bHÆ\u0003J\t\u00109\u001a\u00020\u000bHÆ\u0003J\t\u0010:\u001a\u00020\u000bHÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u000bHÆ\u0003J\t\u0010=\u001a\u00020\u000bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J«\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010@\u001a\u00020\u000b2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\u0006HÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0011\u0010\u0011\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010#R\u0011\u0010\u0013\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0011\u0010\u0015\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010#R\u0011\u0010\u0016\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001b¨\u0006D"}, d2 = {"Lcom/foodrankchallenge/ui/screens/digestive/LogGasUiState;", "", "date", "", "time", "frequency", "", "intensity", "smell", "Lcom/foodrankchallenge/domain/model/GasSmell;", "hasSound", "", "volume", "Lcom/foodrankchallenge/domain/model/GasVolume;", "type", "Lcom/foodrankchallenge/domain/model/GasType;", "hasPain", "hasBloating", "hasRelief", "hasUrgency", "notes", "isSaving", "success", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Ljava/lang/String;Ljava/lang/String;IILcom/foodrankchallenge/domain/model/GasSmell;ZLcom/foodrankchallenge/domain/model/GasVolume;Lcom/foodrankchallenge/domain/model/GasType;ZZZZLjava/lang/String;ZZLjava/lang/String;)V", "getDate", "()Ljava/lang/String;", "getTime", "getFrequency", "()I", "getIntensity", "getSmell", "()Lcom/foodrankchallenge/domain/model/GasSmell;", "getHasSound", "()Z", "getVolume", "()Lcom/foodrankchallenge/domain/model/GasVolume;", "getType", "()Lcom/foodrankchallenge/domain/model/GasType;", "getHasPain", "getHasBloating", "getHasRelief", "getHasUrgency", "getNotes", "getSuccess", "getError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LogGasUiState {
    public static final int $stable = 0;
    private final String date;
    private final String error;
    private final int frequency;
    private final boolean hasBloating;
    private final boolean hasPain;
    private final boolean hasRelief;
    private final boolean hasSound;
    private final boolean hasUrgency;
    private final int intensity;
    private final boolean isSaving;
    private final String notes;
    private final GasSmell smell;
    private final boolean success;
    private final String time;
    private final GasType type;
    private final GasVolume volume;

    public LogGasUiState() {
        this(null, null, 0, 0, null, false, null, null, false, false, false, false, null, false, false, null, 65535, null);
    }

    public LogGasUiState(String date, String time, int i, int i2, GasSmell smell, boolean z, GasVolume volume, GasType type, boolean z2, boolean z3, boolean z4, boolean z5, String notes, boolean z6, boolean z7, String str) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(smell, "smell");
        Intrinsics.checkNotNullParameter(volume, "volume");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(notes, "notes");
        this.date = date;
        this.time = time;
        this.frequency = i;
        this.intensity = i2;
        this.smell = smell;
        this.hasSound = z;
        this.volume = volume;
        this.type = type;
        this.hasPain = z2;
        this.hasBloating = z3;
        this.hasRelief = z4;
        this.hasUrgency = z5;
        this.notes = notes;
        this.isSaving = z6;
        this.success = z7;
        this.error = str;
    }

    public /* synthetic */ LogGasUiState(String str, String str2, int i, int i2, GasSmell gasSmell, boolean z, GasVolume gasVolume, GasType gasType, boolean z2, boolean z3, boolean z4, boolean z5, String str3, boolean z6, boolean z7, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 1 : i, (i3 & 8) != 0 ? 5 : i2, (i3 & 16) != 0 ? GasSmell.MILD : gasSmell, (i3 & 32) == 0 ? z : true, (i3 & 64) != 0 ? GasVolume.MEDIUM : gasVolume, (i3 & 128) != 0 ? GasType.LOUD_ODORLESS : gasType, (i3 & 256) != 0 ? false : z2, (i3 & 512) != 0 ? false : z3, (i3 & 1024) != 0 ? false : z4, (i3 & 2048) != 0 ? false : z5, (i3 & 4096) == 0 ? str3 : "", (i3 & 8192) != 0 ? false : z6, (i3 & 16384) != 0 ? false : z7, (i3 & 32768) != 0 ? null : str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getHasBloating() {
        return this.hasBloating;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getHasRelief() {
        return this.hasRelief;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getHasUrgency() {
        return this.hasUrgency;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsSaving() {
        return this.isSaving;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getIntensity() {
        return this.intensity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GasSmell getSmell() {
        return this.smell;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getHasSound() {
        return this.hasSound;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GasVolume getVolume() {
        return this.volume;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final GasType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getHasPain() {
        return this.hasPain;
    }

    public final LogGasUiState copy(String date, String time, int frequency, int intensity, GasSmell smell, boolean hasSound, GasVolume volume, GasType type, boolean hasPain, boolean hasBloating, boolean hasRelief, boolean hasUrgency, String notes, boolean isSaving, boolean success, String error) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(smell, "smell");
        Intrinsics.checkNotNullParameter(volume, "volume");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(notes, "notes");
        return new LogGasUiState(date, time, frequency, intensity, smell, hasSound, volume, type, hasPain, hasBloating, hasRelief, hasUrgency, notes, isSaving, success, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogGasUiState)) {
            return false;
        }
        LogGasUiState logGasUiState = (LogGasUiState) other;
        return Intrinsics.areEqual(this.date, logGasUiState.date) && Intrinsics.areEqual(this.time, logGasUiState.time) && this.frequency == logGasUiState.frequency && this.intensity == logGasUiState.intensity && this.smell == logGasUiState.smell && this.hasSound == logGasUiState.hasSound && this.volume == logGasUiState.volume && this.type == logGasUiState.type && this.hasPain == logGasUiState.hasPain && this.hasBloating == logGasUiState.hasBloating && this.hasRelief == logGasUiState.hasRelief && this.hasUrgency == logGasUiState.hasUrgency && Intrinsics.areEqual(this.notes, logGasUiState.notes) && this.isSaving == logGasUiState.isSaving && this.success == logGasUiState.success && Intrinsics.areEqual(this.error, logGasUiState.error);
    }

    public final String getDate() {
        return this.date;
    }

    public final String getError() {
        return this.error;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public final boolean getHasBloating() {
        return this.hasBloating;
    }

    public final boolean getHasPain() {
        return this.hasPain;
    }

    public final boolean getHasRelief() {
        return this.hasRelief;
    }

    public final boolean getHasSound() {
        return this.hasSound;
    }

    public final boolean getHasUrgency() {
        return this.hasUrgency;
    }

    public final int getIntensity() {
        return this.intensity;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final GasSmell getSmell() {
        return this.smell;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getTime() {
        return this.time;
    }

    public final GasType getType() {
        return this.type;
    }

    public final GasVolume getVolume() {
        return this.volume;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.date.hashCode() * 31) + this.time.hashCode()) * 31) + Integer.hashCode(this.frequency)) * 31) + Integer.hashCode(this.intensity)) * 31) + this.smell.hashCode()) * 31) + Boolean.hashCode(this.hasSound)) * 31) + this.volume.hashCode()) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.hasPain)) * 31) + Boolean.hashCode(this.hasBloating)) * 31) + Boolean.hashCode(this.hasRelief)) * 31) + Boolean.hashCode(this.hasUrgency)) * 31) + this.notes.hashCode()) * 31) + Boolean.hashCode(this.isSaving)) * 31) + Boolean.hashCode(this.success)) * 31) + (this.error == null ? 0 : this.error.hashCode());
    }

    public final boolean isSaving() {
        return this.isSaving;
    }

    public String toString() {
        return "LogGasUiState(date=" + this.date + ", time=" + this.time + ", frequency=" + this.frequency + ", intensity=" + this.intensity + ", smell=" + this.smell + ", hasSound=" + this.hasSound + ", volume=" + this.volume + ", type=" + this.type + ", hasPain=" + this.hasPain + ", hasBloating=" + this.hasBloating + ", hasRelief=" + this.hasRelief + ", hasUrgency=" + this.hasUrgency + ", notes=" + this.notes + ", isSaving=" + this.isSaving + ", success=" + this.success + ", error=" + this.error + ")";
    }
}
