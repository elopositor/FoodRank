package com.foodrankchallenge.ui.screens.digestive;

import com.foodrankchallenge.domain.model.DigestivePrivacySettings;
import com.foodrankchallenge.domain.model.User;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigestivePrivacyViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013¨\u0006&"}, d2 = {"Lcom/foodrankchallenge/ui/screens/digestive/DigestivePrivacyUiState;", "", "settings", "Lcom/foodrankchallenge/domain/model/DigestivePrivacySettings;", "partnerIdInput", "", "availableUsers", "", "Lcom/foodrankchallenge/domain/model/User;", "isLoading", "", "isSaving", "successMessage", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Lcom/foodrankchallenge/domain/model/DigestivePrivacySettings;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/String;)V", "getSettings", "()Lcom/foodrankchallenge/domain/model/DigestivePrivacySettings;", "getPartnerIdInput", "()Ljava/lang/String;", "getAvailableUsers", "()Ljava/util/List;", "()Z", "getSuccessMessage", "getError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigestivePrivacyUiState {
    public static final int $stable = 8;
    private final List<User> availableUsers;
    private final String error;
    private final boolean isLoading;
    private final boolean isSaving;
    private final String partnerIdInput;
    private final DigestivePrivacySettings settings;
    private final String successMessage;

    public DigestivePrivacyUiState() {
        this(null, null, null, false, false, null, null, 127, null);
    }

    public DigestivePrivacyUiState(DigestivePrivacySettings settings, String partnerIdInput, List<User> availableUsers, boolean z, boolean z2, String str, String str2) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(partnerIdInput, "partnerIdInput");
        Intrinsics.checkNotNullParameter(availableUsers, "availableUsers");
        this.settings = settings;
        this.partnerIdInput = partnerIdInput;
        this.availableUsers = availableUsers;
        this.isLoading = z;
        this.isSaving = z2;
        this.successMessage = str;
        this.error = str2;
    }

    public /* synthetic */ DigestivePrivacyUiState(DigestivePrivacySettings digestivePrivacySettings, String str, List list, boolean z, boolean z2, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        DigestivePrivacySettings digestivePrivacySettings2;
        if ((i & 1) != 0) {
            digestivePrivacySettings2 = new DigestivePrivacySettings(false, null, false, false, false, false, false, false, false, false, false, 2047, null);
        } else {
            digestivePrivacySettings2 = digestivePrivacySettings;
        }
        this(digestivePrivacySettings2, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? true : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? null : str2, (i & 64) == 0 ? str3 : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DigestivePrivacyUiState copy$default(DigestivePrivacyUiState digestivePrivacyUiState, DigestivePrivacySettings digestivePrivacySettings, String str, List list, boolean z, boolean z2, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            digestivePrivacySettings = digestivePrivacyUiState.settings;
        }
        if ((i & 2) != 0) {
            str = digestivePrivacyUiState.partnerIdInput;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            list = digestivePrivacyUiState.availableUsers;
        }
        List list2 = list;
        if ((i & 8) != 0) {
            z = digestivePrivacyUiState.isLoading;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = digestivePrivacyUiState.isSaving;
        }
        boolean z4 = z2;
        if ((i & 32) != 0) {
            str2 = digestivePrivacyUiState.successMessage;
        }
        String str5 = str2;
        if ((i & 64) != 0) {
            str3 = digestivePrivacyUiState.error;
        }
        return digestivePrivacyUiState.copy(digestivePrivacySettings, str4, list2, z3, z4, str5, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DigestivePrivacySettings getSettings() {
        return this.settings;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPartnerIdInput() {
        return this.partnerIdInput;
    }

    public final List<User> component3() {
        return this.availableUsers;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsSaving() {
        return this.isSaving;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSuccessMessage() {
        return this.successMessage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final DigestivePrivacyUiState copy(DigestivePrivacySettings settings, String partnerIdInput, List<User> availableUsers, boolean isLoading, boolean isSaving, String successMessage, String error) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(partnerIdInput, "partnerIdInput");
        Intrinsics.checkNotNullParameter(availableUsers, "availableUsers");
        return new DigestivePrivacyUiState(settings, partnerIdInput, availableUsers, isLoading, isSaving, successMessage, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigestivePrivacyUiState)) {
            return false;
        }
        DigestivePrivacyUiState digestivePrivacyUiState = (DigestivePrivacyUiState) other;
        return Intrinsics.areEqual(this.settings, digestivePrivacyUiState.settings) && Intrinsics.areEqual(this.partnerIdInput, digestivePrivacyUiState.partnerIdInput) && Intrinsics.areEqual(this.availableUsers, digestivePrivacyUiState.availableUsers) && this.isLoading == digestivePrivacyUiState.isLoading && this.isSaving == digestivePrivacyUiState.isSaving && Intrinsics.areEqual(this.successMessage, digestivePrivacyUiState.successMessage) && Intrinsics.areEqual(this.error, digestivePrivacyUiState.error);
    }

    public final List<User> getAvailableUsers() {
        return this.availableUsers;
    }

    public final String getError() {
        return this.error;
    }

    public final String getPartnerIdInput() {
        return this.partnerIdInput;
    }

    public final DigestivePrivacySettings getSettings() {
        return this.settings;
    }

    public final String getSuccessMessage() {
        return this.successMessage;
    }

    public int hashCode() {
        return (((((((((((this.settings.hashCode() * 31) + this.partnerIdInput.hashCode()) * 31) + this.availableUsers.hashCode()) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.isSaving)) * 31) + (this.successMessage == null ? 0 : this.successMessage.hashCode())) * 31) + (this.error != null ? this.error.hashCode() : 0);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isSaving() {
        return this.isSaving;
    }

    public String toString() {
        return "DigestivePrivacyUiState(settings=" + this.settings + ", partnerIdInput=" + this.partnerIdInput + ", availableUsers=" + this.availableUsers + ", isLoading=" + this.isLoading + ", isSaving=" + this.isSaving + ", successMessage=" + this.successMessage + ", error=" + this.error + ")";
    }
}
