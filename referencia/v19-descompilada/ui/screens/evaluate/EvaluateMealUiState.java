package com.foodrankchallenge.ui.screens.evaluate;

import androidx.core.app.FrameMetricsAggregator;
import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.foodrankchallenge.domain.model.Meal;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvaluateMealViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0006\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0015\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003Jy\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u00100\u001a\u00020\r2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\nHÖ\u0001J\t\u00103\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001cR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u001f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010 \u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b%\u0010\u001c¨\u00064"}, d2 = {"Lcom/foodrankchallenge/ui/screens/evaluate/EvaluateMealUiState;", "", "meal", "Lcom/foodrankchallenge/domain/model/Meal;", "parameters", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "scores", "", "", "", "note", "isMealLoading", "", "isParamsLoading", "isSubmitting", "success", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Lcom/foodrankchallenge/domain/model/Meal;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;ZZZZLjava/lang/String;)V", "getMeal", "()Lcom/foodrankchallenge/domain/model/Meal;", "getParameters", "()Ljava/util/List;", "getScores", "()Ljava/util/Map;", "getNote", "()Ljava/lang/String;", "()Z", "getSuccess", "getError", "isLoading", "averageScore", "", "getAverageScore", "()D", "canSubmit", "getCanSubmit", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EvaluateMealUiState {
    public static final int $stable = 8;
    private final String error;
    private final boolean isMealLoading;
    private final boolean isParamsLoading;
    private final boolean isSubmitting;
    private final Meal meal;
    private final String note;
    private final List<EvaluationParameter> parameters;
    private final Map<String, Integer> scores;
    private final boolean success;

    public EvaluateMealUiState() {
        this(null, null, null, null, false, false, false, false, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public EvaluateMealUiState(Meal meal, List<EvaluationParameter> parameters, Map<String, Integer> scores, String note, boolean z, boolean z2, boolean z3, boolean z4, String str) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(scores, "scores");
        Intrinsics.checkNotNullParameter(note, "note");
        this.meal = meal;
        this.parameters = parameters;
        this.scores = scores;
        this.note = note;
        this.isMealLoading = z;
        this.isParamsLoading = z2;
        this.isSubmitting = z3;
        this.success = z4;
        this.error = str;
    }

    public /* synthetic */ EvaluateMealUiState(Meal meal, List list, Map map, String str, boolean z, boolean z2, boolean z3, boolean z4, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : meal, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? MapsKt.emptyMap() : map, (i & 8) != 0 ? "" : str, (i & 16) != 0 ? true : z, (i & 32) == 0 ? z2 : true, (i & 64) != 0 ? false : z3, (i & 128) == 0 ? z4 : false, (i & 256) == 0 ? str2 : null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Meal getMeal() {
        return this.meal;
    }

    public final List<EvaluationParameter> component2() {
        return this.parameters;
    }

    public final Map<String, Integer> component3() {
        return this.scores;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsMealLoading() {
        return this.isMealLoading;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsParamsLoading() {
        return this.isParamsLoading;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsSubmitting() {
        return this.isSubmitting;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final EvaluateMealUiState copy(Meal meal, List<EvaluationParameter> parameters, Map<String, Integer> scores, String note, boolean isMealLoading, boolean isParamsLoading, boolean isSubmitting, boolean success, String error) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(scores, "scores");
        Intrinsics.checkNotNullParameter(note, "note");
        return new EvaluateMealUiState(meal, parameters, scores, note, isMealLoading, isParamsLoading, isSubmitting, success, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvaluateMealUiState)) {
            return false;
        }
        EvaluateMealUiState evaluateMealUiState = (EvaluateMealUiState) other;
        return Intrinsics.areEqual(this.meal, evaluateMealUiState.meal) && Intrinsics.areEqual(this.parameters, evaluateMealUiState.parameters) && Intrinsics.areEqual(this.scores, evaluateMealUiState.scores) && Intrinsics.areEqual(this.note, evaluateMealUiState.note) && this.isMealLoading == evaluateMealUiState.isMealLoading && this.isParamsLoading == evaluateMealUiState.isParamsLoading && this.isSubmitting == evaluateMealUiState.isSubmitting && this.success == evaluateMealUiState.success && Intrinsics.areEqual(this.error, evaluateMealUiState.error);
    }

    public final double getAverageScore() {
        if (this.scores.isEmpty()) {
            return 0.0d;
        }
        List<EvaluationParameter> list = this.parameters;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            EvaluationParameter evaluationParameter = (EvaluationParameter) obj;
            if (evaluationParameter.isActive() && this.scores.containsKey(evaluationParameter.getId())) {
                arrayList.add(obj);
            }
        }
        ArrayList<EvaluationParameter> arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return 0.0d;
        }
        Iterator it = arrayList2.iterator();
        double weight = 0.0d;
        while (it.hasNext()) {
            weight += (double) ((EvaluationParameter) it.next()).getWeight();
        }
        double d = weight;
        double dIntValue = 0.0d;
        for (EvaluationParameter evaluationParameter2 : arrayList2) {
            Integer num = this.scores.get(evaluationParameter2.getId());
            dIntValue += ((double) (num != null ? num.intValue() : 5)) * ((double) evaluationParameter2.getWeight());
        }
        double d2 = dIntValue;
        if (d > 0.0d) {
            return d2 / d;
        }
        return 0.0d;
    }

    public final boolean getCanSubmit() {
        boolean z;
        List<EvaluationParameter> list = this.parameters;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((EvaluationParameter) obj).isActive()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = arrayList2;
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                Iterator it = arrayList3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    if (!this.scores.containsKey(((EvaluationParameter) it.next()).getId())) {
                        z = false;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final String getError() {
        return this.error;
    }

    public final Meal getMeal() {
        return this.meal;
    }

    public final String getNote() {
        return this.note;
    }

    public final List<EvaluationParameter> getParameters() {
        return this.parameters;
    }

    public final Map<String, Integer> getScores() {
        return this.scores;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return ((((((((((((((((this.meal == null ? 0 : this.meal.hashCode()) * 31) + this.parameters.hashCode()) * 31) + this.scores.hashCode()) * 31) + this.note.hashCode()) * 31) + Boolean.hashCode(this.isMealLoading)) * 31) + Boolean.hashCode(this.isParamsLoading)) * 31) + Boolean.hashCode(this.isSubmitting)) * 31) + Boolean.hashCode(this.success)) * 31) + (this.error != null ? this.error.hashCode() : 0);
    }

    public final boolean isLoading() {
        return this.isMealLoading || this.isParamsLoading;
    }

    public final boolean isMealLoading() {
        return this.isMealLoading;
    }

    public final boolean isParamsLoading() {
        return this.isParamsLoading;
    }

    public final boolean isSubmitting() {
        return this.isSubmitting;
    }

    public String toString() {
        return "EvaluateMealUiState(meal=" + this.meal + ", parameters=" + this.parameters + ", scores=" + this.scores + ", note=" + this.note + ", isMealLoading=" + this.isMealLoading + ", isParamsLoading=" + this.isParamsLoading + ", isSubmitting=" + this.isSubmitting + ", success=" + this.success + ", error=" + this.error + ")";
    }
}
