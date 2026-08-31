package com.foodrankchallenge.ui.screens.digestive;

import com.foodrankchallenge.domain.model.BowelColor;
import com.foodrankchallenge.domain.model.BowelQuantity;
import com.foodrankchallenge.domain.model.HealthWarning;
import com.foodrankchallenge.domain.model.SmellIntensity;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogBowelViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b0\b\u0087\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0006HÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003J\t\u00107\u001a\u00020\nHÆ\u0003J\t\u00108\u001a\u00020\fHÆ\u0003J\t\u00109\u001a\u00020\u000eHÆ\u0003J\t\u0010:\u001a\u00020\u0006HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\t\u0010<\u001a\u00020\u000eHÆ\u0003J\t\u0010=\u001a\u00020\u000eHÆ\u0003J\t\u0010>\u001a\u00020\u000eHÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u000eHÆ\u0003J\t\u0010A\u001a\u00020\u000eHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0019HÆ\u0003J·\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÆ\u0001J\u0013\u0010E\u001a\u00020\u000e2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020\u0006HÖ\u0001J\t\u0010H\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010(R\u0011\u0010\u0012\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010(R\u0011\u0010\u0013\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001dR\u0011\u0010\u0015\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010(R\u0011\u0010\u0016\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010(R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001dR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b1\u00102¨\u0006I"}, d2 = {"Lcom/foodrankchallenge/ui/screens/digestive/LogBowelUiState;", "", "date", "", "time", "bristolType", "", "quantity", "Lcom/foodrankchallenge/domain/model/BowelQuantity;", "color", "Lcom/foodrankchallenge/domain/model/BowelColor;", "smell", "Lcom/foodrankchallenge/domain/model/SmellIntensity;", "urgency", "", "pain", "straining", "incomplete", "blood", "mucus", "notes", "isSaving", "success", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "bloodWarning", "Lcom/foodrankchallenge/domain/model/HealthWarning;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/foodrankchallenge/domain/model/BowelQuantity;Lcom/foodrankchallenge/domain/model/BowelColor;Lcom/foodrankchallenge/domain/model/SmellIntensity;ZIIZZZLjava/lang/String;ZZLjava/lang/String;Lcom/foodrankchallenge/domain/model/HealthWarning;)V", "getDate", "()Ljava/lang/String;", "getTime", "getBristolType", "()I", "getQuantity", "()Lcom/foodrankchallenge/domain/model/BowelQuantity;", "getColor", "()Lcom/foodrankchallenge/domain/model/BowelColor;", "getSmell", "()Lcom/foodrankchallenge/domain/model/SmellIntensity;", "getUrgency", "()Z", "getPain", "getStraining", "getIncomplete", "getBlood", "getMucus", "getNotes", "getSuccess", "getError", "getBloodWarning", "()Lcom/foodrankchallenge/domain/model/HealthWarning;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LogBowelUiState {
    public static final int $stable = 0;
    private final boolean blood;
    private final HealthWarning bloodWarning;
    private final int bristolType;
    private final BowelColor color;
    private final String date;
    private final String error;
    private final boolean incomplete;
    private final boolean isSaving;
    private final boolean mucus;
    private final String notes;
    private final int pain;
    private final BowelQuantity quantity;
    private final SmellIntensity smell;
    private final int straining;
    private final boolean success;
    private final String time;
    private final boolean urgency;

    public LogBowelUiState() {
        this(null, null, 0, null, null, null, false, 0, 0, false, false, false, null, false, false, null, null, 131071, null);
    }

    public LogBowelUiState(String date, String time, int i, BowelQuantity quantity, BowelColor color, SmellIntensity smell, boolean z, int i2, int i3, boolean z2, boolean z3, boolean z4, String notes, boolean z5, boolean z6, String str, HealthWarning healthWarning) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(smell, "smell");
        Intrinsics.checkNotNullParameter(notes, "notes");
        this.date = date;
        this.time = time;
        this.bristolType = i;
        this.quantity = quantity;
        this.color = color;
        this.smell = smell;
        this.urgency = z;
        this.pain = i2;
        this.straining = i3;
        this.incomplete = z2;
        this.blood = z3;
        this.mucus = z4;
        this.notes = notes;
        this.isSaving = z5;
        this.success = z6;
        this.error = str;
        this.bloodWarning = healthWarning;
    }

    public /* synthetic */ LogBowelUiState(String str, String str2, int i, BowelQuantity bowelQuantity, BowelColor bowelColor, SmellIntensity smellIntensity, boolean z, int i2, int i3, boolean z2, boolean z3, boolean z4, String str3, boolean z5, boolean z6, String str4, HealthWarning healthWarning, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? 4 : i, (i4 & 8) != 0 ? BowelQuantity.NORMAL : bowelQuantity, (i4 & 16) != 0 ? BowelColor.BROWN : bowelColor, (i4 & 32) != 0 ? SmellIntensity.NORMAL : smellIntensity, (i4 & 64) != 0 ? false : z, (i4 & 128) != 0 ? 0 : i2, (i4 & 256) != 0 ? 0 : i3, (i4 & 512) != 0 ? false : z2, (i4 & 1024) != 0 ? false : z3, (i4 & 2048) != 0 ? false : z4, (i4 & 4096) == 0 ? str3 : "", (i4 & 8192) != 0 ? false : z5, (i4 & 16384) != 0 ? false : z6, (i4 & 32768) != 0 ? null : str4, (i4 & 65536) == 0 ? healthWarning : null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIncomplete() {
        return this.incomplete;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getBlood() {
        return this.blood;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getMucus() {
        return this.mucus;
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

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final HealthWarning getBloodWarning() {
        return this.bloodWarning;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBristolType() {
        return this.bristolType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BowelQuantity getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BowelColor getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SmellIntensity getSmell() {
        return this.smell;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getUrgency() {
        return this.urgency;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getPain() {
        return this.pain;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getStraining() {
        return this.straining;
    }

    public final LogBowelUiState copy(String date, String time, int bristolType, BowelQuantity quantity, BowelColor color, SmellIntensity smell, boolean urgency, int pain, int straining, boolean incomplete, boolean blood, boolean mucus, String notes, boolean isSaving, boolean success, String error, HealthWarning bloodWarning) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(smell, "smell");
        Intrinsics.checkNotNullParameter(notes, "notes");
        return new LogBowelUiState(date, time, bristolType, quantity, color, smell, urgency, pain, straining, incomplete, blood, mucus, notes, isSaving, success, error, bloodWarning);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogBowelUiState)) {
            return false;
        }
        LogBowelUiState logBowelUiState = (LogBowelUiState) other;
        return Intrinsics.areEqual(this.date, logBowelUiState.date) && Intrinsics.areEqual(this.time, logBowelUiState.time) && this.bristolType == logBowelUiState.bristolType && this.quantity == logBowelUiState.quantity && this.color == logBowelUiState.color && this.smell == logBowelUiState.smell && this.urgency == logBowelUiState.urgency && this.pain == logBowelUiState.pain && this.straining == logBowelUiState.straining && this.incomplete == logBowelUiState.incomplete && this.blood == logBowelUiState.blood && this.mucus == logBowelUiState.mucus && Intrinsics.areEqual(this.notes, logBowelUiState.notes) && this.isSaving == logBowelUiState.isSaving && this.success == logBowelUiState.success && Intrinsics.areEqual(this.error, logBowelUiState.error) && Intrinsics.areEqual(this.bloodWarning, logBowelUiState.bloodWarning);
    }

    public final boolean getBlood() {
        return this.blood;
    }

    public final HealthWarning getBloodWarning() {
        return this.bloodWarning;
    }

    public final int getBristolType() {
        return this.bristolType;
    }

    public final BowelColor getColor() {
        return this.color;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getError() {
        return this.error;
    }

    public final boolean getIncomplete() {
        return this.incomplete;
    }

    public final boolean getMucus() {
        return this.mucus;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final int getPain() {
        return this.pain;
    }

    public final BowelQuantity getQuantity() {
        return this.quantity;
    }

    public final SmellIntensity getSmell() {
        return this.smell;
    }

    public final int getStraining() {
        return this.straining;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getTime() {
        return this.time;
    }

    public final boolean getUrgency() {
        return this.urgency;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((this.date.hashCode() * 31) + this.time.hashCode()) * 31) + Integer.hashCode(this.bristolType)) * 31) + this.quantity.hashCode()) * 31) + this.color.hashCode()) * 31) + this.smell.hashCode()) * 31) + Boolean.hashCode(this.urgency)) * 31) + Integer.hashCode(this.pain)) * 31) + Integer.hashCode(this.straining)) * 31) + Boolean.hashCode(this.incomplete)) * 31) + Boolean.hashCode(this.blood)) * 31) + Boolean.hashCode(this.mucus)) * 31) + this.notes.hashCode()) * 31) + Boolean.hashCode(this.isSaving)) * 31) + Boolean.hashCode(this.success)) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + (this.bloodWarning != null ? this.bloodWarning.hashCode() : 0);
    }

    public final boolean isSaving() {
        return this.isSaving;
    }

    public String toString() {
        return "LogBowelUiState(date=" + this.date + ", time=" + this.time + ", bristolType=" + this.bristolType + ", quantity=" + this.quantity + ", color=" + this.color + ", smell=" + this.smell + ", urgency=" + this.urgency + ", pain=" + this.pain + ", straining=" + this.straining + ", incomplete=" + this.incomplete + ", blood=" + this.blood + ", mucus=" + this.mucus + ", notes=" + this.notes + ", isSaving=" + this.isSaving + ", success=" + this.success + ", error=" + this.error + ", bloodWarning=" + this.bloodWarning + ")";
    }
}
