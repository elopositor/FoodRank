package com.foodrankchallenge.ui.screens.upload;

import android.net.Uri;
import androidx.compose.ui.layout.LayoutKt;
import com.foodrankchallenge.domain.model.CustomFoodTag;
import com.foodrankchallenge.domain.model.DigestiveIndices;
import com.foodrankchallenge.domain.model.MealQuantity;
import com.foodrankchallenge.domain.model.MealType;
import com.foodrankchallenge.domain.model.User;
import com.google.firebase.messaging.Constants;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadMealViewModel.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b2\b\u0087\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0006HÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010<\u001a\u00020\fHÆ\u0003J\t\u0010=\u001a\u00020\fHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0012HÆ\u0003J\t\u0010B\u001a\u00020\u0014HÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00160\u0003HÆ\u0003J\t\u0010D\u001a\u00020\fHÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003HÆ\u0003JÇ\u0001\u0010G\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\b\b\u0002\u0010\u0017\u001a\u00020\f2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003HÆ\u0001J\u0013\u0010H\u001a\u00020\f2\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010J\u001a\u00020\u0014HÖ\u0001J\t\u0010K\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010%R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0011\u0010\u0017\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001eR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001eR\u0011\u00102\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b3\u0010-R\u0011\u00104\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b5\u0010-R\u0011\u00106\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b7\u0010-¨\u0006L"}, d2 = {"Lcom/foodrankchallenge/ui/screens/upload/UploadUiState;", "", "selectedPhotoUris", "", "Landroid/net/Uri;", "selectedType", "Lcom/foodrankchallenge/domain/model/MealType;", "comment", "", "customDate", "Ljava/util/Date;", "isLoading", "", "success", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "selectedTagIds", "customTagNames", "quantity", "Lcom/foodrankchallenge/domain/model/MealQuantity;", "satiety", "", "userCustomTags", "Lcom/foodrankchallenge/domain/model/CustomFoodTag;", "showNewTagDialog", "eatingWithUserIds", "availableUsers", "Lcom/foodrankchallenge/domain/model/User;", "<init>", "(Ljava/util/List;Lcom/foodrankchallenge/domain/model/MealType;Ljava/lang/String;Ljava/util/Date;ZZLjava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/foodrankchallenge/domain/model/MealQuantity;ILjava/util/List;ZLjava/util/List;Ljava/util/List;)V", "getSelectedPhotoUris", "()Ljava/util/List;", "getSelectedType", "()Lcom/foodrankchallenge/domain/model/MealType;", "getComment", "()Ljava/lang/String;", "getCustomDate", "()Ljava/util/Date;", "()Z", "getSuccess", "getError", "getSelectedTagIds", "getCustomTagNames", "getQuantity", "()Lcom/foodrankchallenge/domain/model/MealQuantity;", "getSatiety", "()I", "getUserCustomTags", "getShowNewTagDialog", "getEatingWithUserIds", "getAvailableUsers", "inflammatoryIndex", "getInflammatoryIndex", "digestiveIndex", "getDigestiveIndex", "selectedTagCount", "getSelectedTagCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UploadUiState {
    public static final int $stable = 8;
    private final List<User> availableUsers;
    private final String comment;
    private final Date customDate;
    private final List<String> customTagNames;
    private final List<String> eatingWithUserIds;
    private final String error;
    private final boolean isLoading;
    private final MealQuantity quantity;
    private final int satiety;
    private final List<Uri> selectedPhotoUris;
    private final List<String> selectedTagIds;
    private final MealType selectedType;
    private final boolean showNewTagDialog;
    private final boolean success;
    private final List<CustomFoodTag> userCustomTags;

    public UploadUiState() {
        this(null, null, null, null, false, false, null, null, null, null, 0, null, false, null, null, LayoutKt.LargeDimension, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UploadUiState(List<? extends Uri> selectedPhotoUris, MealType selectedType, String comment, Date date, boolean z, boolean z2, String str, List<String> selectedTagIds, List<String> customTagNames, MealQuantity quantity, int i, List<CustomFoodTag> userCustomTags, boolean z3, List<String> eatingWithUserIds, List<User> availableUsers) {
        Intrinsics.checkNotNullParameter(selectedPhotoUris, "selectedPhotoUris");
        Intrinsics.checkNotNullParameter(selectedType, "selectedType");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(selectedTagIds, "selectedTagIds");
        Intrinsics.checkNotNullParameter(customTagNames, "customTagNames");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        Intrinsics.checkNotNullParameter(userCustomTags, "userCustomTags");
        Intrinsics.checkNotNullParameter(eatingWithUserIds, "eatingWithUserIds");
        Intrinsics.checkNotNullParameter(availableUsers, "availableUsers");
        this.selectedPhotoUris = selectedPhotoUris;
        this.selectedType = selectedType;
        this.comment = comment;
        this.customDate = date;
        this.isLoading = z;
        this.success = z2;
        this.error = str;
        this.selectedTagIds = selectedTagIds;
        this.customTagNames = customTagNames;
        this.quantity = quantity;
        this.satiety = i;
        this.userCustomTags = userCustomTags;
        this.showNewTagDialog = z3;
        this.eatingWithUserIds = eatingWithUserIds;
        this.availableUsers = availableUsers;
    }

    public /* synthetic */ UploadUiState(List list, MealType mealType, String str, Date date, boolean z, boolean z2, String str2, List list2, List list3, MealQuantity mealQuantity, int i, List list4, boolean z3, List list5, List list6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CollectionsKt.emptyList() : list, (i2 & 2) != 0 ? MealType.LUNCH : mealType, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : date, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? false : z2, (i2 & 64) == 0 ? str2 : null, (i2 & 128) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 256) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 512) != 0 ? MealQuantity.NORMAL : mealQuantity, (i2 & 1024) != 0 ? 5 : i, (i2 & 2048) != 0 ? CollectionsKt.emptyList() : list4, (i2 & 4096) == 0 ? z3 : false, (i2 & 8192) != 0 ? CollectionsKt.emptyList() : list5, (i2 & 16384) != 0 ? CollectionsKt.emptyList() : list6);
    }

    public final List<Uri> component1() {
        return this.selectedPhotoUris;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final MealQuantity getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getSatiety() {
        return this.satiety;
    }

    public final List<CustomFoodTag> component12() {
        return this.userCustomTags;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getShowNewTagDialog() {
        return this.showNewTagDialog;
    }

    public final List<String> component14() {
        return this.eatingWithUserIds;
    }

    public final List<User> component15() {
        return this.availableUsers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MealType getSelectedType() {
        return this.selectedType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getCustomDate() {
        return this.customDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final List<String> component8() {
        return this.selectedTagIds;
    }

    public final List<String> component9() {
        return this.customTagNames;
    }

    public final UploadUiState copy(List<? extends Uri> selectedPhotoUris, MealType selectedType, String comment, Date customDate, boolean isLoading, boolean success, String error, List<String> selectedTagIds, List<String> customTagNames, MealQuantity quantity, int satiety, List<CustomFoodTag> userCustomTags, boolean showNewTagDialog, List<String> eatingWithUserIds, List<User> availableUsers) {
        Intrinsics.checkNotNullParameter(selectedPhotoUris, "selectedPhotoUris");
        Intrinsics.checkNotNullParameter(selectedType, "selectedType");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(selectedTagIds, "selectedTagIds");
        Intrinsics.checkNotNullParameter(customTagNames, "customTagNames");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        Intrinsics.checkNotNullParameter(userCustomTags, "userCustomTags");
        Intrinsics.checkNotNullParameter(eatingWithUserIds, "eatingWithUserIds");
        Intrinsics.checkNotNullParameter(availableUsers, "availableUsers");
        return new UploadUiState(selectedPhotoUris, selectedType, comment, customDate, isLoading, success, error, selectedTagIds, customTagNames, quantity, satiety, userCustomTags, showNewTagDialog, eatingWithUserIds, availableUsers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadUiState)) {
            return false;
        }
        UploadUiState uploadUiState = (UploadUiState) other;
        return Intrinsics.areEqual(this.selectedPhotoUris, uploadUiState.selectedPhotoUris) && this.selectedType == uploadUiState.selectedType && Intrinsics.areEqual(this.comment, uploadUiState.comment) && Intrinsics.areEqual(this.customDate, uploadUiState.customDate) && this.isLoading == uploadUiState.isLoading && this.success == uploadUiState.success && Intrinsics.areEqual(this.error, uploadUiState.error) && Intrinsics.areEqual(this.selectedTagIds, uploadUiState.selectedTagIds) && Intrinsics.areEqual(this.customTagNames, uploadUiState.customTagNames) && this.quantity == uploadUiState.quantity && this.satiety == uploadUiState.satiety && Intrinsics.areEqual(this.userCustomTags, uploadUiState.userCustomTags) && this.showNewTagDialog == uploadUiState.showNewTagDialog && Intrinsics.areEqual(this.eatingWithUserIds, uploadUiState.eatingWithUserIds) && Intrinsics.areEqual(this.availableUsers, uploadUiState.availableUsers);
    }

    public final List<User> getAvailableUsers() {
        return this.availableUsers;
    }

    public final String getComment() {
        return this.comment;
    }

    public final Date getCustomDate() {
        return this.customDate;
    }

    public final List<String> getCustomTagNames() {
        return this.customTagNames;
    }

    public final int getDigestiveIndex() {
        return DigestiveIndices.INSTANCE.computeDigestive(this.selectedTagIds);
    }

    public final List<String> getEatingWithUserIds() {
        return this.eatingWithUserIds;
    }

    public final String getError() {
        return this.error;
    }

    public final int getInflammatoryIndex() {
        return DigestiveIndices.INSTANCE.computeInflammatory(this.selectedTagIds);
    }

    public final MealQuantity getQuantity() {
        return this.quantity;
    }

    public final int getSatiety() {
        return this.satiety;
    }

    public final List<Uri> getSelectedPhotoUris() {
        return this.selectedPhotoUris;
    }

    public final int getSelectedTagCount() {
        return this.selectedTagIds.size() + this.customTagNames.size();
    }

    public final List<String> getSelectedTagIds() {
        return this.selectedTagIds;
    }

    public final MealType getSelectedType() {
        return this.selectedType;
    }

    public final boolean getShowNewTagDialog() {
        return this.showNewTagDialog;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final List<CustomFoodTag> getUserCustomTags() {
        return this.userCustomTags;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.selectedPhotoUris.hashCode() * 31) + this.selectedType.hashCode()) * 31) + this.comment.hashCode()) * 31) + (this.customDate == null ? 0 : this.customDate.hashCode())) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.success)) * 31) + (this.error != null ? this.error.hashCode() : 0)) * 31) + this.selectedTagIds.hashCode()) * 31) + this.customTagNames.hashCode()) * 31) + this.quantity.hashCode()) * 31) + Integer.hashCode(this.satiety)) * 31) + this.userCustomTags.hashCode()) * 31) + Boolean.hashCode(this.showNewTagDialog)) * 31) + this.eatingWithUserIds.hashCode()) * 31) + this.availableUsers.hashCode();
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "UploadUiState(selectedPhotoUris=" + this.selectedPhotoUris + ", selectedType=" + this.selectedType + ", comment=" + this.comment + ", customDate=" + this.customDate + ", isLoading=" + this.isLoading + ", success=" + this.success + ", error=" + this.error + ", selectedTagIds=" + this.selectedTagIds + ", customTagNames=" + this.customTagNames + ", quantity=" + this.quantity + ", satiety=" + this.satiety + ", userCustomTags=" + this.userCustomTags + ", showNewTagDialog=" + this.showNewTagDialog + ", eatingWithUserIds=" + this.eatingWithUserIds + ", availableUsers=" + this.availableUsers + ")";
    }
}
