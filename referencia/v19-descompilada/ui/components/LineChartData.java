package com.foodrankchallenge.ui.components;

import androidx.compose.ui.graphics.Color;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LineChart.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003JD\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u00020\b¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/foodrankchallenge/ui/components/LineChartData;", "", "values", "", "", "labels", "", "color", "Landroidx/compose/ui/graphics/Color;", "fillAlpha", "<init>", "(Ljava/util/List;Ljava/util/List;JFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getValues", "()Ljava/util/List;", "getLabels", "getColor-0d7_KjU", "()J", "J", "getFillAlpha", "()F", "component1", "component2", "component3", "component3-0d7_KjU", "component4", "copy", "copy-9LQNqLg", "(Ljava/util/List;Ljava/util/List;JF)Lcom/foodrankchallenge/ui/components/LineChartData;", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LineChartData {
    public static final int $stable = 8;
    private final long color;
    private final float fillAlpha;
    private final List<String> labels;
    private final List<Float> values;

    private LineChartData(List<Float> values, List<String> labels, long j, float f) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(labels, "labels");
        this.values = values;
        this.labels = labels;
        this.color = j;
        this.fillAlpha = f;
    }

    public /* synthetic */ LineChartData(List list, List list2, long j, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, j, (i & 8) != 0 ? 0.15f : f, null);
    }

    public /* synthetic */ LineChartData(List list, List list2, long j, float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, j, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-9LQNqLg$default, reason: not valid java name */
    public static /* synthetic */ LineChartData m7151copy9LQNqLg$default(LineChartData lineChartData, List list, List list2, long j, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lineChartData.values;
        }
        if ((i & 2) != 0) {
            list2 = lineChartData.labels;
        }
        List list3 = list2;
        if ((i & 4) != 0) {
            j = lineChartData.color;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            f = lineChartData.fillAlpha;
        }
        return lineChartData.m7153copy9LQNqLg(list, list3, j2, f);
    }

    public final List<Float> component1() {
        return this.values;
    }

    public final List<String> component2() {
        return this.labels;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getFillAlpha() {
        return this.fillAlpha;
    }

    /* JADX INFO: renamed from: copy-9LQNqLg, reason: not valid java name */
    public final LineChartData m7153copy9LQNqLg(List<Float> values, List<String> labels, long color, float fillAlpha) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(labels, "labels");
        return new LineChartData(values, labels, color, fillAlpha, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LineChartData)) {
            return false;
        }
        LineChartData lineChartData = (LineChartData) other;
        return Intrinsics.areEqual(this.values, lineChartData.values) && Intrinsics.areEqual(this.labels, lineChartData.labels) && Color.m4185equalsimpl0(this.color, lineChartData.color) && Float.compare(this.fillAlpha, lineChartData.fillAlpha) == 0;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m7154getColor0d7_KjU() {
        return this.color;
    }

    public final float getFillAlpha() {
        return this.fillAlpha;
    }

    public final List<String> getLabels() {
        return this.labels;
    }

    public final List<Float> getValues() {
        return this.values;
    }

    public int hashCode() {
        return (((((this.values.hashCode() * 31) + this.labels.hashCode()) * 31) + Color.m4191hashCodeimpl(this.color)) * 31) + Float.hashCode(this.fillAlpha);
    }

    public String toString() {
        return "LineChartData(values=" + this.values + ", labels=" + this.labels + ", color=" + Color.m4192toStringimpl(this.color) + ", fillAlpha=" + this.fillAlpha + ")";
    }
}
