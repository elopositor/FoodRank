package com.foodrankchallenge.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PimpleMarker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/foodrankchallenge/domain/model/PimpleMarker;", "", "id", "", "x", "", "y", "types", "", "Lcom/foodrankchallenge/domain/model/PimpleType;", "<init>", "(Ljava/lang/String;FFLjava/util/List;)V", "getId", "()Ljava/lang/String;", "getX", "()F", "getY", "getTypes", "()Ljava/util/List;", "primaryType", "getPrimaryType", "()Lcom/foodrankchallenge/domain/model/PimpleType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PimpleMarker {
    public static final int $stable = 8;
    private final String id;
    private final List<PimpleType> types;
    private final float x;
    private final float y;

    public PimpleMarker() {
        this(null, 0.0f, 0.0f, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PimpleMarker(String id, float f, float f2, List<? extends PimpleType> types) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(types, "types");
        this.id = id;
        this.x = f;
        this.y = f2;
        this.types = types;
    }

    public /* synthetic */ PimpleMarker(String str, float f, float f2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2, (i & 8) != 0 ? CollectionsKt.listOf(PimpleType.SMALL) : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PimpleMarker copy$default(PimpleMarker pimpleMarker, String str, float f, float f2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pimpleMarker.id;
        }
        if ((i & 2) != 0) {
            f = pimpleMarker.x;
        }
        if ((i & 4) != 0) {
            f2 = pimpleMarker.y;
        }
        if ((i & 8) != 0) {
            list = pimpleMarker.types;
        }
        return pimpleMarker.copy(str, f, f2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getY() {
        return this.y;
    }

    public final List<PimpleType> component4() {
        return this.types;
    }

    public final PimpleMarker copy(String id, float x, float y, List<? extends PimpleType> types) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(types, "types");
        return new PimpleMarker(id, x, y, types);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PimpleMarker)) {
            return false;
        }
        PimpleMarker pimpleMarker = (PimpleMarker) other;
        return Intrinsics.areEqual(this.id, pimpleMarker.id) && Float.compare(this.x, pimpleMarker.x) == 0 && Float.compare(this.y, pimpleMarker.y) == 0 && Intrinsics.areEqual(this.types, pimpleMarker.types);
    }

    public final String getId() {
        return this.id;
    }

    public final PimpleType getPrimaryType() {
        PimpleType pimpleType = (PimpleType) CollectionsKt.firstOrNull((List) this.types);
        return pimpleType == null ? PimpleType.SMALL : pimpleType;
    }

    public final List<PimpleType> getTypes() {
        return this.types;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + Float.hashCode(this.x)) * 31) + Float.hashCode(this.y)) * 31) + this.types.hashCode();
    }

    public String toString() {
        return "PimpleMarker(id=" + this.id + ", x=" + this.x + ", y=" + this.y + ", types=" + this.types + ")";
    }
}
