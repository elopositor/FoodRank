package com.foodrankchallenge.domain.model;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvaluationParameter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\tHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "description", "isActive", "", "order", "", "weight", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIF)V", "getId", "()Ljava/lang/String;", "getName", "getDescription", "()Z", "getOrder", "()I", "getWeight", "()F", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EvaluationParameter {
    public static final int $stable = 0;
    private final String description;
    private final String id;
    private final boolean isActive;
    private final String name;
    private final int order;
    private final float weight;

    public EvaluationParameter() {
        this(null, null, null, false, 0, 0.0f, 63, null);
    }

    public EvaluationParameter(String id, String name, String description, boolean z, int i, float f) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        this.id = id;
        this.name = name;
        this.description = description;
        this.isActive = z;
        this.order = i;
        this.weight = f;
    }

    public /* synthetic */ EvaluationParameter(String str, String str2, String str3, boolean z, int i, float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) == 0 ? str3 : "", (i2 & 8) != 0 ? true : z, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? 1.0f : f);
    }

    public static /* synthetic */ EvaluationParameter copy$default(EvaluationParameter evaluationParameter, String str, String str2, String str3, boolean z, int i, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = evaluationParameter.id;
        }
        if ((i2 & 2) != 0) {
            str2 = evaluationParameter.name;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            str3 = evaluationParameter.description;
        }
        String str5 = str3;
        if ((i2 & 8) != 0) {
            z = evaluationParameter.isActive;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            i = evaluationParameter.order;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            f = evaluationParameter.weight;
        }
        return evaluationParameter.copy(str, str4, str5, z2, i3, f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getWeight() {
        return this.weight;
    }

    public final EvaluationParameter copy(String id, String name, String description, boolean isActive, int order, float weight) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        return new EvaluationParameter(id, name, description, isActive, order, weight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvaluationParameter)) {
            return false;
        }
        EvaluationParameter evaluationParameter = (EvaluationParameter) other;
        return Intrinsics.areEqual(this.id, evaluationParameter.id) && Intrinsics.areEqual(this.name, evaluationParameter.name) && Intrinsics.areEqual(this.description, evaluationParameter.description) && this.isActive == evaluationParameter.isActive && this.order == evaluationParameter.order && Float.compare(this.weight, evaluationParameter.weight) == 0;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getOrder() {
        return this.order;
    }

    public final float getWeight() {
        return this.weight;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + Boolean.hashCode(this.isActive)) * 31) + Integer.hashCode(this.order)) * 31) + Float.hashCode(this.weight);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public String toString() {
        return "EvaluationParameter(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", isActive=" + this.isActive + ", order=" + this.order + ", weight=" + this.weight + ")";
    }
}
