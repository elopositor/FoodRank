package com.foodrankchallenge.ui.screens.auth;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthViewModel.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/foodrankchallenge/ui/screens/auth/AuthUiState;", "", "isLoading", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "success", "<init>", "(ZLjava/lang/String;Z)V", "()Z", "getError", "()Ljava/lang/String;", "getSuccess", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AuthUiState {
    public static final int $stable = 0;
    private final String error;
    private final boolean isLoading;
    private final boolean success;

    public AuthUiState() {
        this(false, null, false, 7, null);
    }

    public AuthUiState(boolean z, String str, boolean z2) {
        this.isLoading = z;
        this.error = str;
        this.success = z2;
    }

    public /* synthetic */ AuthUiState(boolean z, String str, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z2);
    }

    public static /* synthetic */ AuthUiState copy$default(AuthUiState authUiState, boolean z, String str, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = authUiState.isLoading;
        }
        if ((i & 2) != 0) {
            str = authUiState.error;
        }
        if ((i & 4) != 0) {
            z2 = authUiState.success;
        }
        return authUiState.copy(z, str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public final AuthUiState copy(boolean isLoading, String error, boolean success) {
        return new AuthUiState(isLoading, error, success);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthUiState)) {
            return false;
        }
        AuthUiState authUiState = (AuthUiState) other;
        return this.isLoading == authUiState.isLoading && Intrinsics.areEqual(this.error, authUiState.error) && this.success == authUiState.success;
    }

    public final String getError() {
        return this.error;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isLoading) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + Boolean.hashCode(this.success);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "AuthUiState(isLoading=" + this.isLoading + ", error=" + this.error + ", success=" + this.success + ")";
    }
}
