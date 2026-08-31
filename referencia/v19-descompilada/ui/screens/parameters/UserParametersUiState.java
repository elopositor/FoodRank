package com.foodrankchallenge.ui.screens.parameters;

import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.google.firebase.messaging.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserParametersViewModel.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\nHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u0017\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0011¨\u0006%"}, d2 = {"Lcom/foodrankchallenge/ui/screens/parameters/UserParametersUiState;", "", "parameters", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "hasUnsavedChanges", "", "isLoading", "isSaving", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "successMessage", "<init>", "(Ljava/util/List;ZZZLjava/lang/String;Ljava/lang/String;)V", "getParameters", "()Ljava/util/List;", "getHasUnsavedChanges", "()Z", "getError", "()Ljava/lang/String;", "getSuccessMessage", "hasActiveParameters", "getHasActiveParameters", "allInactive", "getAllInactive", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserParametersUiState {
    public static final int $stable = 8;
    private final String error;
    private final boolean hasUnsavedChanges;
    private final boolean isLoading;
    private final boolean isSaving;
    private final List<EvaluationParameter> parameters;
    private final String successMessage;

    public UserParametersUiState() {
        this(null, false, false, false, null, null, 63, null);
    }

    public UserParametersUiState(List<EvaluationParameter> parameters, boolean z, boolean z2, boolean z3, String str, String str2) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.parameters = parameters;
        this.hasUnsavedChanges = z;
        this.isLoading = z2;
        this.isSaving = z3;
        this.error = str;
        this.successMessage = str2;
    }

    public /* synthetic */ UserParametersUiState(List list, boolean z, boolean z2, boolean z3, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? false : z, (i & 4) != 0 ? true : z2, (i & 8) == 0 ? z3 : false, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserParametersUiState copy$default(UserParametersUiState userParametersUiState, List list, boolean z, boolean z2, boolean z3, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = userParametersUiState.parameters;
        }
        if ((i & 2) != 0) {
            z = userParametersUiState.hasUnsavedChanges;
        }
        boolean z4 = z;
        if ((i & 4) != 0) {
            z2 = userParametersUiState.isLoading;
        }
        boolean z5 = z2;
        if ((i & 8) != 0) {
            z3 = userParametersUiState.isSaving;
        }
        boolean z6 = z3;
        if ((i & 16) != 0) {
            str = userParametersUiState.error;
        }
        String str3 = str;
        if ((i & 32) != 0) {
            str2 = userParametersUiState.successMessage;
        }
        return userParametersUiState.copy(list, z4, z5, z6, str3, str2);
    }

    public final List<EvaluationParameter> component1() {
        return this.parameters;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasUnsavedChanges() {
        return this.hasUnsavedChanges;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSaving() {
        return this.isSaving;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSuccessMessage() {
        return this.successMessage;
    }

    public final UserParametersUiState copy(List<EvaluationParameter> parameters, boolean hasUnsavedChanges, boolean isLoading, boolean isSaving, String error, String successMessage) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return new UserParametersUiState(parameters, hasUnsavedChanges, isLoading, isSaving, error, successMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserParametersUiState)) {
            return false;
        }
        UserParametersUiState userParametersUiState = (UserParametersUiState) other;
        return Intrinsics.areEqual(this.parameters, userParametersUiState.parameters) && this.hasUnsavedChanges == userParametersUiState.hasUnsavedChanges && this.isLoading == userParametersUiState.isLoading && this.isSaving == userParametersUiState.isSaving && Intrinsics.areEqual(this.error, userParametersUiState.error) && Intrinsics.areEqual(this.successMessage, userParametersUiState.successMessage);
    }

    public final boolean getAllInactive() {
        return (this.parameters.isEmpty() ^ true) && !getHasActiveParameters();
    }

    public final String getError() {
        return this.error;
    }

    public final boolean getHasActiveParameters() {
        List<EvaluationParameter> list = this.parameters;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((EvaluationParameter) it.next()).isActive()) {
                return true;
            }
        }
        return false;
    }

    public final boolean getHasUnsavedChanges() {
        return this.hasUnsavedChanges;
    }

    public final List<EvaluationParameter> getParameters() {
        return this.parameters;
    }

    public final String getSuccessMessage() {
        return this.successMessage;
    }

    public int hashCode() {
        return (((((((((this.parameters.hashCode() * 31) + Boolean.hashCode(this.hasUnsavedChanges)) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.isSaving)) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + (this.successMessage != null ? this.successMessage.hashCode() : 0);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isSaving() {
        return this.isSaving;
    }

    public String toString() {
        return "UserParametersUiState(parameters=" + this.parameters + ", hasUnsavedChanges=" + this.hasUnsavedChanges + ", isLoading=" + this.isLoading + ", isSaving=" + this.isSaving + ", error=" + this.error + ", successMessage=" + this.successMessage + ")";
    }
}
