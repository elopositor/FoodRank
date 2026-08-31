package com.foodrankchallenge.ui.screens.skin;

import com.foodrankchallenge.domain.model.Cream;
import com.foodrankchallenge.domain.model.PimpleMarker;
import com.foodrankchallenge.domain.model.PimpleType;
import com.foodrankchallenge.domain.model.SkinEntry;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SkinViewModel.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b@\b\u0087\b\u0018\u00002\u00020\u0001Bû\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b \u0010!J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0006HÆ\u0003J\t\u0010@\u001a\u00020\bHÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bHÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bHÆ\u0003J\t\u0010E\u001a\u00020\u0006HÆ\u0003J\t\u0010F\u001a\u00020\u0006HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010I\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00100J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00180\u000bHÆ\u0003J\t\u0010K\u001a\u00020\u0006HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0006HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\u0082\u0002\u0010R\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010SJ\u0013\u0010T\u001a\u00020\u00062\b\u0010U\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010V\u001a\u00020\bHÖ\u0001J\t\u0010W\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010%R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010%R\u0011\u0010\u0012\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010#R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u00101\u001a\u0004\b2\u00100R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010*R\u0011\u0010\u0019\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010#R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010#R\u0011\u0010\u001c\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b7\u0010%R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010#R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010#R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010#R\u0011\u0010;\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b<\u0010'¨\u0006X"}, d2 = {"Lcom/foodrankchallenge/ui/screens/skin/SkinUiState;", "", "today", "", "selectedDate", "isToday", "", "severity", "", "notes", "markers", "", "Lcom/foodrankchallenge/domain/model/PimpleMarker;", "history", "Lcom/foodrankchallenge/domain/model/SkinEntry;", "creams", "Lcom/foodrankchallenge/domain/model/Cream;", "isSaving", "savedToday", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "pendingX", "", "pendingY", "pendingTypes", "Lcom/foodrankchallenge/domain/model/PimpleType;", "showTypeSelector", "markerToDelete", "facePhotoPath", "showAddCream", "newCreamName", "newCreamTime", "newCreamNotes", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getToday", "()Ljava/lang/String;", "getSelectedDate", "()Z", "getSeverity", "()I", "getNotes", "getMarkers", "()Ljava/util/List;", "getHistory", "getCreams", "getSavedToday", "getError", "getPendingX", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getPendingY", "getPendingTypes", "getShowTypeSelector", "getMarkerToDelete", "getFacePhotoPath", "getShowAddCream", "getNewCreamName", "getNewCreamTime", "getNewCreamNotes", "pimpleCount", "getPimpleCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/foodrankchallenge/ui/screens/skin/SkinUiState;", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SkinUiState {
    public static final int $stable = 8;
    private final List<Cream> creams;
    private final String error;
    private final String facePhotoPath;
    private final List<SkinEntry> history;
    private final boolean isSaving;
    private final boolean isToday;
    private final String markerToDelete;
    private final List<PimpleMarker> markers;
    private final String newCreamName;
    private final String newCreamNotes;
    private final String newCreamTime;
    private final String notes;
    private final List<PimpleType> pendingTypes;
    private final Float pendingX;
    private final Float pendingY;
    private final boolean savedToday;
    private final String selectedDate;
    private final int severity;
    private final boolean showAddCream;
    private final boolean showTypeSelector;
    private final String today;

    public SkinUiState() {
        this(null, null, false, 0, null, null, null, null, false, false, null, null, null, null, false, null, null, false, null, null, null, 2097151, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkinUiState(String today, String selectedDate, boolean z, int i, String notes, List<PimpleMarker> markers, List<SkinEntry> history, List<Cream> creams, boolean z2, boolean z3, String str, Float f, Float f2, List<? extends PimpleType> pendingTypes, boolean z4, String str2, String str3, boolean z5, String newCreamName, String newCreamTime, String newCreamNotes) {
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(markers, "markers");
        Intrinsics.checkNotNullParameter(history, "history");
        Intrinsics.checkNotNullParameter(creams, "creams");
        Intrinsics.checkNotNullParameter(pendingTypes, "pendingTypes");
        Intrinsics.checkNotNullParameter(newCreamName, "newCreamName");
        Intrinsics.checkNotNullParameter(newCreamTime, "newCreamTime");
        Intrinsics.checkNotNullParameter(newCreamNotes, "newCreamNotes");
        this.today = today;
        this.selectedDate = selectedDate;
        this.isToday = z;
        this.severity = i;
        this.notes = notes;
        this.markers = markers;
        this.history = history;
        this.creams = creams;
        this.isSaving = z2;
        this.savedToday = z3;
        this.error = str;
        this.pendingX = f;
        this.pendingY = f2;
        this.pendingTypes = pendingTypes;
        this.showTypeSelector = z4;
        this.markerToDelete = str2;
        this.facePhotoPath = str3;
        this.showAddCream = z5;
        this.newCreamName = newCreamName;
        this.newCreamTime = newCreamTime;
        this.newCreamNotes = newCreamNotes;
    }

    public /* synthetic */ SkinUiState(String str, String str2, boolean z, int i, String str3, List list, List list2, List list3, boolean z2, boolean z3, String str4, Float f, Float f2, List list4, boolean z4, String str5, String str6, boolean z5, String str7, String str8, String str9, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? true : z, (i2 & 8) == 0 ? i : 1, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list, (i2 & 64) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 128) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 256) != 0 ? false : z2, (i2 & 512) != 0 ? false : z3, (i2 & 1024) != 0 ? null : str4, (i2 & 2048) != 0 ? null : f, (i2 & 4096) != 0 ? null : f2, (i2 & 8192) != 0 ? CollectionsKt.listOf(PimpleType.SMALL) : list4, (i2 & 16384) != 0 ? false : z4, (i2 & 32768) != 0 ? null : str5, (i2 & 65536) != 0 ? null : str6, (i2 & 131072) != 0 ? false : z5, (i2 & 262144) != 0 ? "" : str7, (i2 & 524288) != 0 ? "both" : str8, (i2 & 1048576) != 0 ? "" : str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToday() {
        return this.today;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getSavedToday() {
        return this.savedToday;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Float getPendingX() {
        return this.pendingX;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Float getPendingY() {
        return this.pendingY;
    }

    public final List<PimpleType> component14() {
        return this.pendingTypes;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getShowTypeSelector() {
        return this.showTypeSelector;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getMarkerToDelete() {
        return this.markerToDelete;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getFacePhotoPath() {
        return this.facePhotoPath;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getShowAddCream() {
        return this.showAddCream;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getNewCreamName() {
        return this.newCreamName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSelectedDate() {
        return this.selectedDate;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getNewCreamTime() {
        return this.newCreamTime;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getNewCreamNotes() {
        return this.newCreamNotes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsToday() {
        return this.isToday;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSeverity() {
        return this.severity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    public final List<PimpleMarker> component6() {
        return this.markers;
    }

    public final List<SkinEntry> component7() {
        return this.history;
    }

    public final List<Cream> component8() {
        return this.creams;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsSaving() {
        return this.isSaving;
    }

    public final SkinUiState copy(String today, String selectedDate, boolean isToday, int severity, String notes, List<PimpleMarker> markers, List<SkinEntry> history, List<Cream> creams, boolean isSaving, boolean savedToday, String error, Float pendingX, Float pendingY, List<? extends PimpleType> pendingTypes, boolean showTypeSelector, String markerToDelete, String facePhotoPath, boolean showAddCream, String newCreamName, String newCreamTime, String newCreamNotes) {
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(markers, "markers");
        Intrinsics.checkNotNullParameter(history, "history");
        Intrinsics.checkNotNullParameter(creams, "creams");
        Intrinsics.checkNotNullParameter(pendingTypes, "pendingTypes");
        Intrinsics.checkNotNullParameter(newCreamName, "newCreamName");
        Intrinsics.checkNotNullParameter(newCreamTime, "newCreamTime");
        Intrinsics.checkNotNullParameter(newCreamNotes, "newCreamNotes");
        return new SkinUiState(today, selectedDate, isToday, severity, notes, markers, history, creams, isSaving, savedToday, error, pendingX, pendingY, pendingTypes, showTypeSelector, markerToDelete, facePhotoPath, showAddCream, newCreamName, newCreamTime, newCreamNotes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkinUiState)) {
            return false;
        }
        SkinUiState skinUiState = (SkinUiState) other;
        return Intrinsics.areEqual(this.today, skinUiState.today) && Intrinsics.areEqual(this.selectedDate, skinUiState.selectedDate) && this.isToday == skinUiState.isToday && this.severity == skinUiState.severity && Intrinsics.areEqual(this.notes, skinUiState.notes) && Intrinsics.areEqual(this.markers, skinUiState.markers) && Intrinsics.areEqual(this.history, skinUiState.history) && Intrinsics.areEqual(this.creams, skinUiState.creams) && this.isSaving == skinUiState.isSaving && this.savedToday == skinUiState.savedToday && Intrinsics.areEqual(this.error, skinUiState.error) && Intrinsics.areEqual((Object) this.pendingX, (Object) skinUiState.pendingX) && Intrinsics.areEqual((Object) this.pendingY, (Object) skinUiState.pendingY) && Intrinsics.areEqual(this.pendingTypes, skinUiState.pendingTypes) && this.showTypeSelector == skinUiState.showTypeSelector && Intrinsics.areEqual(this.markerToDelete, skinUiState.markerToDelete) && Intrinsics.areEqual(this.facePhotoPath, skinUiState.facePhotoPath) && this.showAddCream == skinUiState.showAddCream && Intrinsics.areEqual(this.newCreamName, skinUiState.newCreamName) && Intrinsics.areEqual(this.newCreamTime, skinUiState.newCreamTime) && Intrinsics.areEqual(this.newCreamNotes, skinUiState.newCreamNotes);
    }

    public final List<Cream> getCreams() {
        return this.creams;
    }

    public final String getError() {
        return this.error;
    }

    public final String getFacePhotoPath() {
        return this.facePhotoPath;
    }

    public final List<SkinEntry> getHistory() {
        return this.history;
    }

    public final String getMarkerToDelete() {
        return this.markerToDelete;
    }

    public final List<PimpleMarker> getMarkers() {
        return this.markers;
    }

    public final String getNewCreamName() {
        return this.newCreamName;
    }

    public final String getNewCreamNotes() {
        return this.newCreamNotes;
    }

    public final String getNewCreamTime() {
        return this.newCreamTime;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final List<PimpleType> getPendingTypes() {
        return this.pendingTypes;
    }

    public final Float getPendingX() {
        return this.pendingX;
    }

    public final Float getPendingY() {
        return this.pendingY;
    }

    public final int getPimpleCount() {
        return this.markers.size();
    }

    public final boolean getSavedToday() {
        return this.savedToday;
    }

    public final String getSelectedDate() {
        return this.selectedDate;
    }

    public final int getSeverity() {
        return this.severity;
    }

    public final boolean getShowAddCream() {
        return this.showAddCream;
    }

    public final boolean getShowTypeSelector() {
        return this.showTypeSelector;
    }

    public final String getToday() {
        return this.today;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((this.today.hashCode() * 31) + this.selectedDate.hashCode()) * 31) + Boolean.hashCode(this.isToday)) * 31) + Integer.hashCode(this.severity)) * 31) + this.notes.hashCode()) * 31) + this.markers.hashCode()) * 31) + this.history.hashCode()) * 31) + this.creams.hashCode()) * 31) + Boolean.hashCode(this.isSaving)) * 31) + Boolean.hashCode(this.savedToday)) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + (this.pendingX == null ? 0 : this.pendingX.hashCode())) * 31) + (this.pendingY == null ? 0 : this.pendingY.hashCode())) * 31) + this.pendingTypes.hashCode()) * 31) + Boolean.hashCode(this.showTypeSelector)) * 31) + (this.markerToDelete == null ? 0 : this.markerToDelete.hashCode())) * 31) + (this.facePhotoPath != null ? this.facePhotoPath.hashCode() : 0)) * 31) + Boolean.hashCode(this.showAddCream)) * 31) + this.newCreamName.hashCode()) * 31) + this.newCreamTime.hashCode()) * 31) + this.newCreamNotes.hashCode();
    }

    public final boolean isSaving() {
        return this.isSaving;
    }

    public final boolean isToday() {
        return this.isToday;
    }

    public String toString() {
        return "SkinUiState(today=" + this.today + ", selectedDate=" + this.selectedDate + ", isToday=" + this.isToday + ", severity=" + this.severity + ", notes=" + this.notes + ", markers=" + this.markers + ", history=" + this.history + ", creams=" + this.creams + ", isSaving=" + this.isSaving + ", savedToday=" + this.savedToday + ", error=" + this.error + ", pendingX=" + this.pendingX + ", pendingY=" + this.pendingY + ", pendingTypes=" + this.pendingTypes + ", showTypeSelector=" + this.showTypeSelector + ", markerToDelete=" + this.markerToDelete + ", facePhotoPath=" + this.facePhotoPath + ", showAddCream=" + this.showAddCream + ", newCreamName=" + this.newCreamName + ", newCreamTime=" + this.newCreamTime + ", newCreamNotes=" + this.newCreamNotes + ")";
    }
}
