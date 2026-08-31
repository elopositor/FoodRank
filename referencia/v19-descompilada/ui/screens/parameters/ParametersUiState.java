package com.foodrankchallenge.ui.screens.parameters;

import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParametersViewModel.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/foodrankchallenge/ui/screens/parameters/ParametersUiState;", "", "parameters", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "isLoading", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "successMessage", "<init>", "(Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)V", "getParameters", "()Ljava/util/List;", "()Z", "getError", "()Ljava/lang/String;", "getSuccessMessage", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ParametersUiState {
    public static final int $stable = 8;
    private final String error;
    private final boolean isLoading;
    private final List<EvaluationParameter> parameters;
    private final String successMessage;

    public ParametersUiState() {
        this(null, false, null, null, 15, null);
    }

    public ParametersUiState(List<EvaluationParameter> parameters, boolean z, String str, String str2) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.parameters = parameters;
        this.isLoading = z;
        this.error = str;
        this.successMessage = str2;
    }

    public /* synthetic */ ParametersUiState(List list, boolean z, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParametersUiState copy$default(ParametersUiState parametersUiState, List list, boolean z, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = parametersUiState.parameters;
        }
        if ((i & 2) != 0) {
            z = parametersUiState.isLoading;
        }
        if ((i & 4) != 0) {
            str = parametersUiState.error;
        }
        if ((i & 8) != 0) {
            str2 = parametersUiState.successMessage;
        }
        return parametersUiState.copy(list, z, str, str2);
    }

    public final List<EvaluationParameter> component1() {
        return this.parameters;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSuccessMessage() {
        return this.successMessage;
    }

    public final ParametersUiState copy(List<EvaluationParameter> parameters, boolean isLoading, String error, String successMessage) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return new ParametersUiState(parameters, isLoading, error, successMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParametersUiState)) {
            return false;
        }
        ParametersUiState parametersUiState = (ParametersUiState) other;
        return Intrinsics.areEqual(this.parameters, parametersUiState.parameters) && this.isLoading == parametersUiState.isLoading && Intrinsics.areEqual(this.error, parametersUiState.error) && Intrinsics.areEqual(this.successMessage, parametersUiState.successMessage);
    }

    public final String getError() {
        return this.error;
    }

    public final List<EvaluationParameter> getParameters() {
        return this.parameters;
    }

    public final String getSuccessMessage() {
        return this.successMessage;
    }

    public int hashCode() {
        return (((((this.parameters.hashCode() * 31) + Boolean.hashCode(this.isLoading)) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + (this.successMessage != null ? this.successMessage.hashCode() : 0);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "ParametersUiState(parameters=" + this.parameters + ", isLoading=" + this.isLoading + ", error=" + this.error + ", successMessage=" + this.successMessage + ")";
    }
}
