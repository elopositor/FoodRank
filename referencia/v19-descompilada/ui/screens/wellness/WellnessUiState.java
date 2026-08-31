package com.foodrankchallenge.ui.screens.wellness;

import com.foodrankchallenge.data.notification.NotificationReceiver;
import com.foodrankchallenge.domain.model.BodyEntry;
import com.foodrankchallenge.domain.model.WellnessEntry;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WellnessViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b@\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0018\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0018\u0012\b\b\u0002\u0010 \u001a\u00020\u0007\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\"\u0010#J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0007HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0007HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u0005HÆ\u0003J\t\u0010N\u001a\u00020\u0007HÆ\u0003J\t\u0010O\u001a\u00020\u0005HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\u000f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0005HÆ\u0003J\t\u0010U\u001a\u00020\u0007HÆ\u0003J\u000f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0018HÆ\u0003J\u000f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0018HÆ\u0003J\t\u0010X\u001a\u00020\u0007HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0005HÆ\u0003J¡\u0002\u0010Z\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00072\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00182\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00182\b\b\u0002\u0010 \u001a\u00020\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010[\u001a\u00020\u00072\b\u0010\\\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010]\u001a\u00020\u0003HÖ\u0001J\t\u0010^\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010(R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010'R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010%R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010'R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010'R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'R\u0011\u0010\u0013\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b4\u0010(R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010'R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010%R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010%R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010%R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010'R\u0011\u0010\u001b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b<\u0010(R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0018¢\u0006\b\n\u0000\u001a\u0004\b=\u00109R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0018¢\u0006\b\n\u0000\u001a\u0004\b>\u00109R\u0011\u0010 \u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010(R\u0013\u0010!\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010'¨\u0006_"}, d2 = {"Lcom/foodrankchallenge/ui/screens/wellness/WellnessUiState;", "", "tab", "", "selectedDate", "", "isToday", "", NotificationReceiver.TYPE_MOOD, "energy", "sleep", "wellnessNotes", "wellnessSaved", "anxietyMorning", "anxietyAfternoon", "anxietyNight", "weightStr", "waistStr", "heightStr", "menstruation", "menstruationStartDate", "periodPain", "periodBleeding", "periodSymptoms", "", "stress", "bodyNotes", "bodySaved", "wellnessHistory", "Lcom/foodrankchallenge/domain/model/WellnessEntry;", "bodyHistory", "Lcom/foodrankchallenge/domain/model/BodyEntry;", "isLoading", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(ILjava/lang/String;ZIIILjava/lang/String;ZIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/util/List;ILjava/lang/String;ZLjava/util/List;Ljava/util/List;ZLjava/lang/String;)V", "getTab", "()I", "getSelectedDate", "()Ljava/lang/String;", "()Z", "getMood", "getEnergy", "getSleep", "getWellnessNotes", "getWellnessSaved", "getAnxietyMorning", "getAnxietyAfternoon", "getAnxietyNight", "getWeightStr", "getWaistStr", "getHeightStr", "getMenstruation", "getMenstruationStartDate", "getPeriodPain", "getPeriodBleeding", "getPeriodSymptoms", "()Ljava/util/List;", "getStress", "getBodyNotes", "getBodySaved", "getWellnessHistory", "getBodyHistory", "getError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WellnessUiState {
    public static final int $stable = 8;
    private final int anxietyAfternoon;
    private final int anxietyMorning;
    private final int anxietyNight;
    private final List<BodyEntry> bodyHistory;
    private final String bodyNotes;
    private final boolean bodySaved;
    private final int energy;
    private final String error;
    private final String heightStr;
    private final boolean isLoading;
    private final boolean isToday;
    private final boolean menstruation;
    private final String menstruationStartDate;
    private final int mood;
    private final int periodBleeding;
    private final int periodPain;
    private final List<String> periodSymptoms;
    private final String selectedDate;
    private final int sleep;
    private final int stress;
    private final int tab;
    private final String waistStr;
    private final String weightStr;
    private final List<WellnessEntry> wellnessHistory;
    private final String wellnessNotes;
    private final boolean wellnessSaved;

    public WellnessUiState() {
        this(0, null, false, 0, 0, 0, null, false, 0, 0, 0, null, null, null, false, null, 0, 0, null, 0, null, false, null, null, false, null, 67108863, null);
    }

    public WellnessUiState(int i, String selectedDate, boolean z, int i2, int i3, int i4, String wellnessNotes, boolean z2, int i5, int i6, int i7, String weightStr, String waistStr, String heightStr, boolean z3, String menstruationStartDate, int i8, int i9, List<String> periodSymptoms, int i10, String bodyNotes, boolean z4, List<WellnessEntry> wellnessHistory, List<BodyEntry> bodyHistory, boolean z5, String str) {
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        Intrinsics.checkNotNullParameter(wellnessNotes, "wellnessNotes");
        Intrinsics.checkNotNullParameter(weightStr, "weightStr");
        Intrinsics.checkNotNullParameter(waistStr, "waistStr");
        Intrinsics.checkNotNullParameter(heightStr, "heightStr");
        Intrinsics.checkNotNullParameter(menstruationStartDate, "menstruationStartDate");
        Intrinsics.checkNotNullParameter(periodSymptoms, "periodSymptoms");
        Intrinsics.checkNotNullParameter(bodyNotes, "bodyNotes");
        Intrinsics.checkNotNullParameter(wellnessHistory, "wellnessHistory");
        Intrinsics.checkNotNullParameter(bodyHistory, "bodyHistory");
        this.tab = i;
        this.selectedDate = selectedDate;
        this.isToday = z;
        this.mood = i2;
        this.energy = i3;
        this.sleep = i4;
        this.wellnessNotes = wellnessNotes;
        this.wellnessSaved = z2;
        this.anxietyMorning = i5;
        this.anxietyAfternoon = i6;
        this.anxietyNight = i7;
        this.weightStr = weightStr;
        this.waistStr = waistStr;
        this.heightStr = heightStr;
        this.menstruation = z3;
        this.menstruationStartDate = menstruationStartDate;
        this.periodPain = i8;
        this.periodBleeding = i9;
        this.periodSymptoms = periodSymptoms;
        this.stress = i10;
        this.bodyNotes = bodyNotes;
        this.bodySaved = z4;
        this.wellnessHistory = wellnessHistory;
        this.bodyHistory = bodyHistory;
        this.isLoading = z5;
        this.error = str;
    }

    public /* synthetic */ WellnessUiState(int i, String str, boolean z, int i2, int i3, int i4, String str2, boolean z2, int i5, int i6, int i7, String str3, String str4, String str5, boolean z3, String str6, int i8, int i9, List list, int i10, String str7, boolean z4, List list2, List list3, boolean z5, String str8, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i, (i11 & 2) != 0 ? WellnessViewModelKt.todayStr() : str, (i11 & 4) != 0 ? true : z, (i11 & 8) != 0 ? 3 : i2, (i11 & 16) != 0 ? 5 : i3, (i11 & 32) != 0 ? 5 : i4, (i11 & 64) != 0 ? "" : str2, (i11 & 128) != 0 ? false : z2, (i11 & 256) != 0 ? -1 : i5, (i11 & 512) != 0 ? -1 : i6, (i11 & 1024) == 0 ? i7 : -1, (i11 & 2048) != 0 ? "" : str3, (i11 & 4096) != 0 ? "" : str4, (i11 & 8192) != 0 ? "" : str5, (i11 & 16384) != 0 ? false : z3, (i11 & 32768) != 0 ? "" : str6, (i11 & 65536) != 0 ? 0 : i8, (i11 & 131072) != 0 ? 0 : i9, (i11 & 262144) != 0 ? CollectionsKt.emptyList() : list, (i11 & 524288) != 0 ? 5 : i10, (i11 & 1048576) != 0 ? "" : str7, (i11 & 2097152) != 0 ? false : z4, (i11 & 4194304) != 0 ? CollectionsKt.emptyList() : list2, (i11 & 8388608) != 0 ? CollectionsKt.emptyList() : list3, (i11 & 16777216) != 0 ? true : z5, (i11 & 33554432) != 0 ? null : str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTab() {
        return this.tab;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getAnxietyAfternoon() {
        return this.anxietyAfternoon;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getAnxietyNight() {
        return this.anxietyNight;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getWeightStr() {
        return this.weightStr;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getWaistStr() {
        return this.waistStr;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getHeightStr() {
        return this.heightStr;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getMenstruation() {
        return this.menstruation;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getMenstruationStartDate() {
        return this.menstruationStartDate;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getPeriodPain() {
        return this.periodPain;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getPeriodBleeding() {
        return this.periodBleeding;
    }

    public final List<String> component19() {
        return this.periodSymptoms;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSelectedDate() {
        return this.selectedDate;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getStress() {
        return this.stress;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getBodyNotes() {
        return this.bodyNotes;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getBodySaved() {
        return this.bodySaved;
    }

    public final List<WellnessEntry> component23() {
        return this.wellnessHistory;
    }

    public final List<BodyEntry> component24() {
        return this.bodyHistory;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsToday() {
        return this.isToday;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMood() {
        return this.mood;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getEnergy() {
        return this.energy;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSleep() {
        return this.sleep;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getWellnessNotes() {
        return this.wellnessNotes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getWellnessSaved() {
        return this.wellnessSaved;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getAnxietyMorning() {
        return this.anxietyMorning;
    }

    public final WellnessUiState copy(int tab, String selectedDate, boolean isToday, int mood, int energy, int sleep, String wellnessNotes, boolean wellnessSaved, int anxietyMorning, int anxietyAfternoon, int anxietyNight, String weightStr, String waistStr, String heightStr, boolean menstruation, String menstruationStartDate, int periodPain, int periodBleeding, List<String> periodSymptoms, int stress, String bodyNotes, boolean bodySaved, List<WellnessEntry> wellnessHistory, List<BodyEntry> bodyHistory, boolean isLoading, String error) {
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        Intrinsics.checkNotNullParameter(wellnessNotes, "wellnessNotes");
        Intrinsics.checkNotNullParameter(weightStr, "weightStr");
        Intrinsics.checkNotNullParameter(waistStr, "waistStr");
        Intrinsics.checkNotNullParameter(heightStr, "heightStr");
        Intrinsics.checkNotNullParameter(menstruationStartDate, "menstruationStartDate");
        Intrinsics.checkNotNullParameter(periodSymptoms, "periodSymptoms");
        Intrinsics.checkNotNullParameter(bodyNotes, "bodyNotes");
        Intrinsics.checkNotNullParameter(wellnessHistory, "wellnessHistory");
        Intrinsics.checkNotNullParameter(bodyHistory, "bodyHistory");
        return new WellnessUiState(tab, selectedDate, isToday, mood, energy, sleep, wellnessNotes, wellnessSaved, anxietyMorning, anxietyAfternoon, anxietyNight, weightStr, waistStr, heightStr, menstruation, menstruationStartDate, periodPain, periodBleeding, periodSymptoms, stress, bodyNotes, bodySaved, wellnessHistory, bodyHistory, isLoading, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WellnessUiState)) {
            return false;
        }
        WellnessUiState wellnessUiState = (WellnessUiState) other;
        return this.tab == wellnessUiState.tab && Intrinsics.areEqual(this.selectedDate, wellnessUiState.selectedDate) && this.isToday == wellnessUiState.isToday && this.mood == wellnessUiState.mood && this.energy == wellnessUiState.energy && this.sleep == wellnessUiState.sleep && Intrinsics.areEqual(this.wellnessNotes, wellnessUiState.wellnessNotes) && this.wellnessSaved == wellnessUiState.wellnessSaved && this.anxietyMorning == wellnessUiState.anxietyMorning && this.anxietyAfternoon == wellnessUiState.anxietyAfternoon && this.anxietyNight == wellnessUiState.anxietyNight && Intrinsics.areEqual(this.weightStr, wellnessUiState.weightStr) && Intrinsics.areEqual(this.waistStr, wellnessUiState.waistStr) && Intrinsics.areEqual(this.heightStr, wellnessUiState.heightStr) && this.menstruation == wellnessUiState.menstruation && Intrinsics.areEqual(this.menstruationStartDate, wellnessUiState.menstruationStartDate) && this.periodPain == wellnessUiState.periodPain && this.periodBleeding == wellnessUiState.periodBleeding && Intrinsics.areEqual(this.periodSymptoms, wellnessUiState.periodSymptoms) && this.stress == wellnessUiState.stress && Intrinsics.areEqual(this.bodyNotes, wellnessUiState.bodyNotes) && this.bodySaved == wellnessUiState.bodySaved && Intrinsics.areEqual(this.wellnessHistory, wellnessUiState.wellnessHistory) && Intrinsics.areEqual(this.bodyHistory, wellnessUiState.bodyHistory) && this.isLoading == wellnessUiState.isLoading && Intrinsics.areEqual(this.error, wellnessUiState.error);
    }

    public final int getAnxietyAfternoon() {
        return this.anxietyAfternoon;
    }

    public final int getAnxietyMorning() {
        return this.anxietyMorning;
    }

    public final int getAnxietyNight() {
        return this.anxietyNight;
    }

    public final List<BodyEntry> getBodyHistory() {
        return this.bodyHistory;
    }

    public final String getBodyNotes() {
        return this.bodyNotes;
    }

    public final boolean getBodySaved() {
        return this.bodySaved;
    }

    public final int getEnergy() {
        return this.energy;
    }

    public final String getError() {
        return this.error;
    }

    public final String getHeightStr() {
        return this.heightStr;
    }

    public final boolean getMenstruation() {
        return this.menstruation;
    }

    public final String getMenstruationStartDate() {
        return this.menstruationStartDate;
    }

    public final int getMood() {
        return this.mood;
    }

    public final int getPeriodBleeding() {
        return this.periodBleeding;
    }

    public final int getPeriodPain() {
        return this.periodPain;
    }

    public final List<String> getPeriodSymptoms() {
        return this.periodSymptoms;
    }

    public final String getSelectedDate() {
        return this.selectedDate;
    }

    public final int getSleep() {
        return this.sleep;
    }

    public final int getStress() {
        return this.stress;
    }

    public final int getTab() {
        return this.tab;
    }

    public final String getWaistStr() {
        return this.waistStr;
    }

    public final String getWeightStr() {
        return this.weightStr;
    }

    public final List<WellnessEntry> getWellnessHistory() {
        return this.wellnessHistory;
    }

    public final String getWellnessNotes() {
        return this.wellnessNotes;
    }

    public final boolean getWellnessSaved() {
        return this.wellnessSaved;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((Integer.hashCode(this.tab) * 31) + this.selectedDate.hashCode()) * 31) + Boolean.hashCode(this.isToday)) * 31) + Integer.hashCode(this.mood)) * 31) + Integer.hashCode(this.energy)) * 31) + Integer.hashCode(this.sleep)) * 31) + this.wellnessNotes.hashCode()) * 31) + Boolean.hashCode(this.wellnessSaved)) * 31) + Integer.hashCode(this.anxietyMorning)) * 31) + Integer.hashCode(this.anxietyAfternoon)) * 31) + Integer.hashCode(this.anxietyNight)) * 31) + this.weightStr.hashCode()) * 31) + this.waistStr.hashCode()) * 31) + this.heightStr.hashCode()) * 31) + Boolean.hashCode(this.menstruation)) * 31) + this.menstruationStartDate.hashCode()) * 31) + Integer.hashCode(this.periodPain)) * 31) + Integer.hashCode(this.periodBleeding)) * 31) + this.periodSymptoms.hashCode()) * 31) + Integer.hashCode(this.stress)) * 31) + this.bodyNotes.hashCode()) * 31) + Boolean.hashCode(this.bodySaved)) * 31) + this.wellnessHistory.hashCode()) * 31) + this.bodyHistory.hashCode()) * 31) + Boolean.hashCode(this.isLoading)) * 31) + (this.error == null ? 0 : this.error.hashCode());
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isToday() {
        return this.isToday;
    }

    public String toString() {
        return "WellnessUiState(tab=" + this.tab + ", selectedDate=" + this.selectedDate + ", isToday=" + this.isToday + ", mood=" + this.mood + ", energy=" + this.energy + ", sleep=" + this.sleep + ", wellnessNotes=" + this.wellnessNotes + ", wellnessSaved=" + this.wellnessSaved + ", anxietyMorning=" + this.anxietyMorning + ", anxietyAfternoon=" + this.anxietyAfternoon + ", anxietyNight=" + this.anxietyNight + ", weightStr=" + this.weightStr + ", waistStr=" + this.waistStr + ", heightStr=" + this.heightStr + ", menstruation=" + this.menstruation + ", menstruationStartDate=" + this.menstruationStartDate + ", periodPain=" + this.periodPain + ", periodBleeding=" + this.periodBleeding + ", periodSymptoms=" + this.periodSymptoms + ", stress=" + this.stress + ", bodyNotes=" + this.bodyNotes + ", bodySaved=" + this.bodySaved + ", wellnessHistory=" + this.wellnessHistory + ", bodyHistory=" + this.bodyHistory + ", isLoading=" + this.isLoading + ", error=" + this.error + ")";
    }
}
