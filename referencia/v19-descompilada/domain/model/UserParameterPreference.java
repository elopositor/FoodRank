package com.foodrankchallenge.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserParameterPreference.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/foodrankchallenge/domain/model/UserParameterPreference;", "", "parameterId", "", "isActive", "", "order", "", "<init>", "(Ljava/lang/String;ZI)V", "getParameterId", "()Ljava/lang/String;", "()Z", "getOrder", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserParameterPreference {
    public static final int $stable = 0;
    private final boolean isActive;
    private final int order;
    private final String parameterId;

    public UserParameterPreference() {
        this(null, false, 0, 7, null);
    }

    public UserParameterPreference(String parameterId, boolean z, int i) {
        Intrinsics.checkNotNullParameter(parameterId, "parameterId");
        this.parameterId = parameterId;
        this.isActive = z;
        this.order = i;
    }

    public /* synthetic */ UserParameterPreference(String str, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? true : z, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ UserParameterPreference copy$default(UserParameterPreference userParameterPreference, String str, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = userParameterPreference.parameterId;
        }
        if ((i2 & 2) != 0) {
            z = userParameterPreference.isActive;
        }
        if ((i2 & 4) != 0) {
            i = userParameterPreference.order;
        }
        return userParameterPreference.copy(str, z, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParameterId() {
        return this.parameterId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    public final UserParameterPreference copy(String parameterId, boolean isActive, int order) {
        Intrinsics.checkNotNullParameter(parameterId, "parameterId");
        return new UserParameterPreference(parameterId, isActive, order);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserParameterPreference)) {
            return false;
        }
        UserParameterPreference userParameterPreference = (UserParameterPreference) other;
        return Intrinsics.areEqual(this.parameterId, userParameterPreference.parameterId) && this.isActive == userParameterPreference.isActive && this.order == userParameterPreference.order;
    }

    public final int getOrder() {
        return this.order;
    }

    public final String getParameterId() {
        return this.parameterId;
    }

    public int hashCode() {
        return (((this.parameterId.hashCode() * 31) + Boolean.hashCode(this.isActive)) * 31) + Integer.hashCode(this.order);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public String toString() {
        return "UserParameterPreference(parameterId=" + this.parameterId + ", isActive=" + this.isActive + ", order=" + this.order + ")";
    }
}
