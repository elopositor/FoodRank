package com.foodrankchallenge.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HealthWarning.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/foodrankchallenge/domain/model/HealthWarning;", "", "type", "Lcom/foodrankchallenge/domain/model/HealthWarningType;", "message", "", "severity", "Lcom/foodrankchallenge/domain/model/WarningSeverity;", "<init>", "(Lcom/foodrankchallenge/domain/model/HealthWarningType;Ljava/lang/String;Lcom/foodrankchallenge/domain/model/WarningSeverity;)V", "getType", "()Lcom/foodrankchallenge/domain/model/HealthWarningType;", "getMessage", "()Ljava/lang/String;", "getSeverity", "()Lcom/foodrankchallenge/domain/model/WarningSeverity;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HealthWarning {
    public static final int $stable = 0;
    private final String message;
    private final WarningSeverity severity;
    private final HealthWarningType type;

    public HealthWarning(HealthWarningType type, String message, WarningSeverity severity) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(severity, "severity");
        this.type = type;
        this.message = message;
        this.severity = severity;
    }

    public static /* synthetic */ HealthWarning copy$default(HealthWarning healthWarning, HealthWarningType healthWarningType, String str, WarningSeverity warningSeverity, int i, Object obj) {
        if ((i & 1) != 0) {
            healthWarningType = healthWarning.type;
        }
        if ((i & 2) != 0) {
            str = healthWarning.message;
        }
        if ((i & 4) != 0) {
            warningSeverity = healthWarning.severity;
        }
        return healthWarning.copy(healthWarningType, str, warningSeverity);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HealthWarningType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WarningSeverity getSeverity() {
        return this.severity;
    }

    public final HealthWarning copy(HealthWarningType type, String message, WarningSeverity severity) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(severity, "severity");
        return new HealthWarning(type, message, severity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthWarning)) {
            return false;
        }
        HealthWarning healthWarning = (HealthWarning) other;
        return this.type == healthWarning.type && Intrinsics.areEqual(this.message, healthWarning.message) && this.severity == healthWarning.severity;
    }

    public final String getMessage() {
        return this.message;
    }

    public final WarningSeverity getSeverity() {
        return this.severity;
    }

    public final HealthWarningType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.message.hashCode()) * 31) + this.severity.hashCode();
    }

    public String toString() {
        return "HealthWarning(type=" + this.type + ", message=" + this.message + ", severity=" + this.severity + ")";
    }
}
