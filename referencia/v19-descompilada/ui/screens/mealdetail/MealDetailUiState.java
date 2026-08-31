package com.foodrankchallenge.ui.screens.mealdetail;

import androidx.compose.ui.layout.LayoutKt;
import com.foodrankchallenge.domain.model.AiEvaluation;
import com.foodrankchallenge.domain.model.Evaluation;
import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.domain.model.MealDigestiveData;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MealDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B³\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0018HÆ\u0003Jµ\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÆ\u0001J\u0013\u0010<\u001a\u00020\u00072\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010 R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010 R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\u0015\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010 R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006A"}, d2 = {"Lcom/foodrankchallenge/ui/screens/mealdetail/MealDetailUiState;", "", "meal", "Lcom/foodrankchallenge/domain/model/Meal;", "currentUserId", "", "hasEvaluated", "", "isLoading", "isDeleting", "deleted", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "aiEvaluation", "Lcom/foodrankchallenge/domain/model/AiEvaluation;", "isAiLoading", "aiError", "evaluations", "", "Lcom/foodrankchallenge/domain/model/Evaluation;", "parameters", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "showEvaluations", "isEvaluationsLoading", "digestiveData", "Lcom/foodrankchallenge/domain/model/MealDigestiveData;", "<init>", "(Lcom/foodrankchallenge/domain/model/Meal;Ljava/lang/String;ZZZZLjava/lang/String;Lcom/foodrankchallenge/domain/model/AiEvaluation;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;ZZLcom/foodrankchallenge/domain/model/MealDigestiveData;)V", "getMeal", "()Lcom/foodrankchallenge/domain/model/Meal;", "getCurrentUserId", "()Ljava/lang/String;", "getHasEvaluated", "()Z", "getDeleted", "getError", "getAiEvaluation", "()Lcom/foodrankchallenge/domain/model/AiEvaluation;", "getAiError", "getEvaluations", "()Ljava/util/List;", "getParameters", "getShowEvaluations", "getDigestiveData", "()Lcom/foodrankchallenge/domain/model/MealDigestiveData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MealDetailUiState {
    public static final int $stable = 8;
    private final String aiError;
    private final AiEvaluation aiEvaluation;
    private final String currentUserId;
    private final boolean deleted;
    private final MealDigestiveData digestiveData;
    private final String error;
    private final List<Evaluation> evaluations;
    private final boolean hasEvaluated;
    private final boolean isAiLoading;
    private final boolean isDeleting;
    private final boolean isEvaluationsLoading;
    private final boolean isLoading;
    private final Meal meal;
    private final List<EvaluationParameter> parameters;
    private final boolean showEvaluations;

    public MealDetailUiState() {
        this(null, null, false, false, false, false, null, null, false, null, null, null, false, false, null, LayoutKt.LargeDimension, null);
    }

    public MealDetailUiState(Meal meal, String currentUserId, boolean z, boolean z2, boolean z3, boolean z4, String str, AiEvaluation aiEvaluation, boolean z5, String str2, List<Evaluation> evaluations, List<EvaluationParameter> parameters, boolean z6, boolean z7, MealDigestiveData mealDigestiveData) {
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        Intrinsics.checkNotNullParameter(evaluations, "evaluations");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.meal = meal;
        this.currentUserId = currentUserId;
        this.hasEvaluated = z;
        this.isLoading = z2;
        this.isDeleting = z3;
        this.deleted = z4;
        this.error = str;
        this.aiEvaluation = aiEvaluation;
        this.isAiLoading = z5;
        this.aiError = str2;
        this.evaluations = evaluations;
        this.parameters = parameters;
        this.showEvaluations = z6;
        this.isEvaluationsLoading = z7;
        this.digestiveData = mealDigestiveData;
    }

    public /* synthetic */ MealDetailUiState(Meal meal, String str, boolean z, boolean z2, boolean z3, boolean z4, String str2, AiEvaluation aiEvaluation, boolean z5, String str3, List list, List list2, boolean z6, boolean z7, MealDigestiveData mealDigestiveData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : meal, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? false : z, (i & 8) != 0 ? true : z2, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? null : aiEvaluation, (i & 256) != 0 ? true : z5, (i & 512) != 0 ? null : str3, (i & 1024) != 0 ? CollectionsKt.emptyList() : list, (i & 2048) != 0 ? CollectionsKt.emptyList() : list2, (i & 4096) == 0 ? z6 : true, (i & 8192) == 0 ? z7 : false, (i & 16384) != 0 ? null : mealDigestiveData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Meal getMeal() {
        return this.meal;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAiError() {
        return this.aiError;
    }

    public final List<Evaluation> component11() {
        return this.evaluations;
    }

    public final List<EvaluationParameter> component12() {
        return this.parameters;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getShowEvaluations() {
        return this.showEvaluations;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsEvaluationsLoading() {
        return this.isEvaluationsLoading;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final MealDigestiveData getDigestiveData() {
        return this.digestiveData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentUserId() {
        return this.currentUserId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasEvaluated() {
        return this.hasEvaluated;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsDeleting() {
        return this.isDeleting;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getDeleted() {
        return this.deleted;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AiEvaluation getAiEvaluation() {
        return this.aiEvaluation;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsAiLoading() {
        return this.isAiLoading;
    }

    public final MealDetailUiState copy(Meal meal, String currentUserId, boolean hasEvaluated, boolean isLoading, boolean isDeleting, boolean deleted, String error, AiEvaluation aiEvaluation, boolean isAiLoading, String aiError, List<Evaluation> evaluations, List<EvaluationParameter> parameters, boolean showEvaluations, boolean isEvaluationsLoading, MealDigestiveData digestiveData) {
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        Intrinsics.checkNotNullParameter(evaluations, "evaluations");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return new MealDetailUiState(meal, currentUserId, hasEvaluated, isLoading, isDeleting, deleted, error, aiEvaluation, isAiLoading, aiError, evaluations, parameters, showEvaluations, isEvaluationsLoading, digestiveData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MealDetailUiState)) {
            return false;
        }
        MealDetailUiState mealDetailUiState = (MealDetailUiState) other;
        return Intrinsics.areEqual(this.meal, mealDetailUiState.meal) && Intrinsics.areEqual(this.currentUserId, mealDetailUiState.currentUserId) && this.hasEvaluated == mealDetailUiState.hasEvaluated && this.isLoading == mealDetailUiState.isLoading && this.isDeleting == mealDetailUiState.isDeleting && this.deleted == mealDetailUiState.deleted && Intrinsics.areEqual(this.error, mealDetailUiState.error) && Intrinsics.areEqual(this.aiEvaluation, mealDetailUiState.aiEvaluation) && this.isAiLoading == mealDetailUiState.isAiLoading && Intrinsics.areEqual(this.aiError, mealDetailUiState.aiError) && Intrinsics.areEqual(this.evaluations, mealDetailUiState.evaluations) && Intrinsics.areEqual(this.parameters, mealDetailUiState.parameters) && this.showEvaluations == mealDetailUiState.showEvaluations && this.isEvaluationsLoading == mealDetailUiState.isEvaluationsLoading && Intrinsics.areEqual(this.digestiveData, mealDetailUiState.digestiveData);
    }

    public final String getAiError() {
        return this.aiError;
    }

    public final AiEvaluation getAiEvaluation() {
        return this.aiEvaluation;
    }

    public final String getCurrentUserId() {
        return this.currentUserId;
    }

    public final boolean getDeleted() {
        return this.deleted;
    }

    public final MealDigestiveData getDigestiveData() {
        return this.digestiveData;
    }

    public final String getError() {
        return this.error;
    }

    public final List<Evaluation> getEvaluations() {
        return this.evaluations;
    }

    public final boolean getHasEvaluated() {
        return this.hasEvaluated;
    }

    public final Meal getMeal() {
        return this.meal;
    }

    public final List<EvaluationParameter> getParameters() {
        return this.parameters;
    }

    public final boolean getShowEvaluations() {
        return this.showEvaluations;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((this.meal == null ? 0 : this.meal.hashCode()) * 31) + this.currentUserId.hashCode()) * 31) + Boolean.hashCode(this.hasEvaluated)) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.isDeleting)) * 31) + Boolean.hashCode(this.deleted)) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + (this.aiEvaluation == null ? 0 : this.aiEvaluation.hashCode())) * 31) + Boolean.hashCode(this.isAiLoading)) * 31) + (this.aiError == null ? 0 : this.aiError.hashCode())) * 31) + this.evaluations.hashCode()) * 31) + this.parameters.hashCode()) * 31) + Boolean.hashCode(this.showEvaluations)) * 31) + Boolean.hashCode(this.isEvaluationsLoading)) * 31) + (this.digestiveData != null ? this.digestiveData.hashCode() : 0);
    }

    public final boolean isAiLoading() {
        return this.isAiLoading;
    }

    public final boolean isDeleting() {
        return this.isDeleting;
    }

    public final boolean isEvaluationsLoading() {
        return this.isEvaluationsLoading;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "MealDetailUiState(meal=" + this.meal + ", currentUserId=" + this.currentUserId + ", hasEvaluated=" + this.hasEvaluated + ", isLoading=" + this.isLoading + ", isDeleting=" + this.isDeleting + ", deleted=" + this.deleted + ", error=" + this.error + ", aiEvaluation=" + this.aiEvaluation + ", isAiLoading=" + this.isAiLoading + ", aiError=" + this.aiError + ", evaluations=" + this.evaluations + ", parameters=" + this.parameters + ", showEvaluations=" + this.showEvaluations + ", isEvaluationsLoading=" + this.isEvaluationsLoading + ", digestiveData=" + this.digestiveData + ")";
    }
}
