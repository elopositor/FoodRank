package com.foodrankchallenge.ui.screens.mealdetail;

import androidx.compose.ui.layout.LayoutKt;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.model.AiEvaluation;
import com.foodrankchallenge.domain.model.Evaluation;
import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.domain.model.MealDigestiveData;
import com.foodrankchallenge.domain.repository.AiEvaluationRepository;
import com.foodrankchallenge.domain.repository.DigestiveRepository;
import com.foodrankchallenge.domain.repository.EvaluationRepository;
import com.foodrankchallenge.domain.repository.MealRepository;
import com.foodrankchallenge.domain.repository.ParameterRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import com.google.firebase.firestore.model.Values;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: MealDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0018\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002J\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010!\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0006\u0010\"\u001a\u00020\u0018J\u0010\u0010#\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0006\u0010$\u001a\u00020\u0018J\u0014\u0010%\u001a\u00020\u00182\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006("}, d2 = {"Lcom/foodrankchallenge/ui/screens/mealdetail/MealDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "mealRepository", "Lcom/foodrankchallenge/domain/repository/MealRepository;", "evaluationRepository", "Lcom/foodrankchallenge/domain/repository/EvaluationRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "aiEvaluationRepository", "Lcom/foodrankchallenge/domain/repository/AiEvaluationRepository;", "parameterRepository", "Lcom/foodrankchallenge/domain/repository/ParameterRepository;", "digestiveRepository", "Lcom/foodrankchallenge/domain/repository/DigestiveRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/MealRepository;Lcom/foodrankchallenge/domain/repository/EvaluationRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;Lcom/foodrankchallenge/domain/repository/AiEvaluationRepository;Lcom/foodrankchallenge/domain/repository/ParameterRepository;Lcom/foodrankchallenge/domain/repository/DigestiveRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/mealdetail/MealDetailUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadMeal", "", "mealId", "", "loadDigestiveData", "userId", "updatePerceivedDigestion", Values.VECTOR_MAP_VECTORS_KEY, "", "loadAiEvaluation", "triggerAiEvaluation", "retryAiEvaluation", "loadEvaluations", "toggleEvaluations", "deleteMeal", "onSuccess", "Lkotlin/Function0;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MealDetailViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<MealDetailUiState> _uiState;
    private final AiEvaluationRepository aiEvaluationRepository;
    private final DigestiveRepository digestiveRepository;
    private final EvaluationRepository evaluationRepository;
    private final MealRepository mealRepository;
    private final ParameterRepository parameterRepository;
    private final StateFlow<MealDetailUiState> uiState;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel$deleteMeal$1, reason: invalid class name */
    /* JADX INFO: compiled from: MealDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel$deleteMeal$1", f = "MealDetailViewModel.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mealId;
        final /* synthetic */ Function0<Unit> $onSuccess;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mealId = str;
            this.$onSuccess = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MealDetailViewModel.this.new AnonymousClass1(this.$mealId, this.$onSuccess, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            MealDetailUiState mealDetailUiState;
            Object objM7796unboximpl;
            Object value2;
            MealDetailUiState mealDetailUiState2;
            Object value3;
            MealDetailUiState mealDetailUiState3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = MealDetailViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                        mealDetailUiState = (MealDetailUiState) value;
                    } while (!mutableStateFlow.compareAndSet(value, mealDetailUiState.copy((32719 & 1) != 0 ? mealDetailUiState.meal : null, (32719 & 2) != 0 ? mealDetailUiState.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState.isDeleting : true, (32719 & 32) != 0 ? mealDetailUiState.deleted : false, (32719 & 64) != 0 ? mealDetailUiState.error : null, (32719 & 128) != 0 ? mealDetailUiState.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState.digestiveData : null)));
                    this.label = 1;
                    Object objMo7112deleteMealgIAlus = MealDetailViewModel.this.mealRepository.mo7112deleteMealgIAlus(this.$mealId, this);
                    if (objMo7112deleteMealgIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7112deleteMealgIAlus;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MealDetailViewModel mealDetailViewModel = MealDetailViewModel.this;
            Function0<Unit> function0 = this.$onSuccess;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                MutableStateFlow mutableStateFlow2 = mealDetailViewModel._uiState;
                do {
                    value3 = mutableStateFlow2.getValue();
                    mealDetailUiState3 = (MealDetailUiState) value3;
                } while (!mutableStateFlow2.compareAndSet(value3, mealDetailUiState3.copy((32719 & 1) != 0 ? mealDetailUiState3.meal : null, (32719 & 2) != 0 ? mealDetailUiState3.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState3.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState3.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState3.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState3.deleted : true, (32719 & 64) != 0 ? mealDetailUiState3.error : null, (32719 & 128) != 0 ? mealDetailUiState3.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState3.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState3.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState3.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState3.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState3.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState3.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState3.digestiveData : null)));
                function0.invoke();
            }
            MealDetailViewModel mealDetailViewModel2 = MealDetailViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow3 = mealDetailViewModel2._uiState;
                do {
                    value2 = mutableStateFlow3.getValue();
                    mealDetailUiState2 = (MealDetailUiState) value2;
                } while (!mutableStateFlow3.compareAndSet(value2, mealDetailUiState2.copy((32719 & 1) != 0 ? mealDetailUiState2.meal : null, (32719 & 2) != 0 ? mealDetailUiState2.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState2.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState2.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState2.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState2.deleted : false, (32719 & 64) != 0 ? mealDetailUiState2.error : thM7790exceptionOrNullimpl.getMessage(), (32719 & 128) != 0 ? mealDetailUiState2.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState2.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState2.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState2.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState2.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState2.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState2.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState2.digestiveData : null)));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel$loadAiEvaluation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MealDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel$loadAiEvaluation$1", f = "MealDetailViewModel.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
    static final class C07751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mealId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07751(String str, Continuation<? super C07751> continuation) {
            super(2, continuation);
            this.$mealId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MealDetailViewModel.this.new C07751(this.$mealId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            MealDetailUiState mealDetailUiState;
            Object obj2;
            Object objM7796unboximpl;
            Object value2;
            MealDetailUiState mealDetailUiState2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = MealDetailViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                        mealDetailUiState = (MealDetailUiState) value;
                    } while (!mutableStateFlow.compareAndSet(value, mealDetailUiState.copy((32719 & 1) != 0 ? mealDetailUiState.meal : null, (32719 & 2) != 0 ? mealDetailUiState.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState.deleted : false, (32719 & 64) != 0 ? mealDetailUiState.error : null, (32719 & 128) != 0 ? mealDetailUiState.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState.isAiLoading : true, (32719 & 512) != 0 ? mealDetailUiState.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState.digestiveData : null)));
                    this.label = 1;
                    Object objMo7078getAiEvaluationgIAlus = MealDetailViewModel.this.aiEvaluationRepository.mo7078getAiEvaluationgIAlus(this.$mealId, this);
                    if (objMo7078getAiEvaluationgIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = obj;
                    objM7796unboximpl = objMo7078getAiEvaluationgIAlus;
                    break;
                case 1:
                    obj2 = obj;
                    ResultKt.throwOnFailure(obj2);
                    objM7796unboximpl = ((Result) obj2).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MealDetailViewModel mealDetailViewModel = MealDetailViewModel.this;
            String str = this.$mealId;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                AiEvaluation aiEvaluation = (AiEvaluation) objM7796unboximpl;
                if (aiEvaluation == null) {
                    mealDetailViewModel.triggerAiEvaluation(str);
                } else {
                    MutableStateFlow mutableStateFlow2 = mealDetailViewModel._uiState;
                    while (true) {
                        Object value3 = mutableStateFlow2.getValue();
                        MealDetailUiState mealDetailUiState3 = (MealDetailUiState) value3;
                        Object obj3 = obj2;
                        if (!mutableStateFlow2.compareAndSet(value3, mealDetailUiState3.copy((32719 & 1) != 0 ? mealDetailUiState3.meal : null, (32719 & 2) != 0 ? mealDetailUiState3.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState3.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState3.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState3.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState3.deleted : false, (32719 & 64) != 0 ? mealDetailUiState3.error : null, (32719 & 128) != 0 ? mealDetailUiState3.aiEvaluation : aiEvaluation, (32719 & 256) != 0 ? mealDetailUiState3.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState3.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState3.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState3.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState3.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState3.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState3.digestiveData : null))) {
                            obj2 = obj3;
                        }
                    }
                }
            }
            MealDetailViewModel mealDetailViewModel2 = MealDetailViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow3 = mealDetailViewModel2._uiState;
                do {
                    value2 = mutableStateFlow3.getValue();
                    mealDetailUiState2 = (MealDetailUiState) value2;
                } while (!mutableStateFlow3.compareAndSet(value2, mealDetailUiState2.copy((32719 & 1) != 0 ? mealDetailUiState2.meal : null, (32719 & 2) != 0 ? mealDetailUiState2.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState2.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState2.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState2.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState2.deleted : false, (32719 & 64) != 0 ? mealDetailUiState2.error : null, (32719 & 128) != 0 ? mealDetailUiState2.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState2.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState2.aiError : thM7790exceptionOrNullimpl.getMessage(), (32719 & 1024) != 0 ? mealDetailUiState2.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState2.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState2.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState2.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState2.digestiveData : null)));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel$loadDigestiveData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MealDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel$loadDigestiveData$1", f = "MealDetailViewModel.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
    static final class C07761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mealId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07761(String str, String str2, Continuation<? super C07761> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$mealId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MealDetailViewModel.this.new C07761(this.$userId, this.$mealId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Flow<MealDigestiveData> mealDigestiveDataFlow = MealDetailViewModel.this.digestiveRepository.getMealDigestiveDataFlow(this.$userId, this.$mealId);
                    final MealDetailViewModel mealDetailViewModel = MealDetailViewModel.this;
                    this.label = 1;
                    if (mealDigestiveDataFlow.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel.loadDigestiveData.1.1
                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(MealDigestiveData mealDigestiveData, Continuation<? super Unit> continuation) {
                            Object value;
                            MealDetailUiState mealDetailUiState;
                            MutableStateFlow mutableStateFlow = mealDetailViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                                mealDetailUiState = (MealDetailUiState) value;
                            } while (!mutableStateFlow.compareAndSet(value, mealDetailUiState.copy((32719 & 1) != 0 ? mealDetailUiState.meal : null, (32719 & 2) != 0 ? mealDetailUiState.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState.deleted : false, (32719 & 64) != 0 ? mealDetailUiState.error : null, (32719 & 128) != 0 ? mealDetailUiState.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState.digestiveData : mealDigestiveData)));
                            return Unit.INSTANCE;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((MealDigestiveData) obj2, (Continuation<? super Unit>) continuation);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel$loadEvaluations$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MealDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel$loadEvaluations$1", f = "MealDetailViewModel.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
    static final class C07771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mealId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07771(String str, Continuation<? super C07771> continuation) {
            super(2, continuation);
            this.$mealId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MealDetailViewModel.this.new C07771(this.$mealId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            MealDetailUiState mealDetailUiState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = MealDetailViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                        mealDetailUiState = (MealDetailUiState) value;
                    } while (!mutableStateFlow.compareAndSet(value, mealDetailUiState.copy((32719 & 1) != 0 ? mealDetailUiState.meal : null, (32719 & 2) != 0 ? mealDetailUiState.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState.deleted : false, (32719 & 64) != 0 ? mealDetailUiState.error : null, (32719 & 128) != 0 ? mealDetailUiState.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState.isEvaluationsLoading : true, (32719 & 16384) != 0 ? mealDetailUiState.digestiveData : null)));
                    Flow<List<Evaluation>> evaluationsForMeal = MealDetailViewModel.this.evaluationRepository.getEvaluationsForMeal(this.$mealId);
                    final MealDetailViewModel mealDetailViewModel = MealDetailViewModel.this;
                    this.label = 1;
                    if (evaluationsForMeal.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel.loadEvaluations.1.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((List<Evaluation>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(List<Evaluation> list, Continuation<? super Unit> continuation) {
                            Object value2;
                            MealDetailUiState mealDetailUiState2;
                            MutableStateFlow mutableStateFlow2 = mealDetailViewModel._uiState;
                            do {
                                value2 = mutableStateFlow2.getValue();
                                mealDetailUiState2 = (MealDetailUiState) value2;
                            } while (!mutableStateFlow2.compareAndSet(value2, mealDetailUiState2.copy((32719 & 1) != 0 ? mealDetailUiState2.meal : null, (32719 & 2) != 0 ? mealDetailUiState2.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState2.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState2.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState2.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState2.deleted : false, (32719 & 64) != 0 ? mealDetailUiState2.error : null, (32719 & 128) != 0 ? mealDetailUiState2.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState2.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState2.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState2.evaluations : list, (32719 & 2048) != 0 ? mealDetailUiState2.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState2.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState2.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState2.digestiveData : null)));
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel$loadMeal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MealDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel$loadMeal$1", f = "MealDetailViewModel.kt", i = {0, 1, 2, 2}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT, 64, 67}, m = "invokeSuspend", n = {"currentUserId", "currentUserId", "currentUserId", "meal"}, s = {"L$0", "L$0", "L$0", "L$3"})
    static final class C07781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mealId;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07781(String str, Continuation<? super C07781> continuation) {
            super(2, continuation);
            this.$mealId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MealDetailViewModel.this.new C07781(this.$mealId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:31:0x0123 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x0124  */
        /* JADX WARN: Code duplicated, block: B:35:0x0134  */
        /* JADX WARN: Code duplicated, block: B:37:0x0142  */
        /* JADX WARN: Code duplicated, block: B:39:0x014b  */
        /* JADX WARN: Code duplicated, block: B:40:0x014d  */
        /* JADX WARN: Code duplicated, block: B:44:0x0165 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:45:0x0166  */
        /* JADX WARN: Code duplicated, block: B:57:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:58:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:62:0x01d3 A[LOOP:0: B:55:0x0194->B:62:0x01d3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:65:0x01de  */
        /* JADX WARN: Code duplicated, block: B:70:0x0233 A[LOOP:2: B:27:0x00d6->B:70:0x0233, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:74:0x0150 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:78:0x01ce A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x010d A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object obj2;
            Object obj3;
            String str;
            List listEmptyList;
            List list;
            MutableStateFlow mutableStateFlow;
            Object value;
            MealDetailUiState mealDetailUiState;
            Object objMo7113getMealByIdgIAlus;
            Object objM7796unboximpl;
            Object obj4;
            MealDetailViewModel mealDetailViewModel;
            String str2;
            Meal meal;
            Object obj5;
            String str3;
            boolean zBooleanValue;
            Object obj6;
            MealDetailViewModel mealDetailViewModel2;
            boolean z2;
            Object objHasUserEvaluated;
            Object obj7;
            MealDetailViewModel mealDetailViewModel3;
            MealDetailViewModel mealDetailViewModel4;
            Throwable thM7790exceptionOrNullimpl;
            MutableStateFlow mutableStateFlow2;
            Object value2;
            MealDetailUiState mealDetailUiState2;
            MutableStateFlow mutableStateFlow3;
            Object value3;
            MealDetailUiState mealDetailUiState3;
            boolean z3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String currentUserId = MealDetailViewModel.this.userRepository.getCurrentUserId();
                    if (currentUserId == null) {
                        currentUserId = "";
                    }
                    MutableStateFlow mutableStateFlow4 = MealDetailViewModel.this._uiState;
                    while (true) {
                        Object value4 = mutableStateFlow4.getValue();
                        MealDetailUiState mealDetailUiState4 = (MealDetailUiState) value4;
                        MutableStateFlow mutableStateFlow5 = mutableStateFlow4;
                        if (mutableStateFlow5.compareAndSet(value4, mealDetailUiState4.copy((32719 & 1) != 0 ? mealDetailUiState4.meal : null, (32719 & 2) != 0 ? mealDetailUiState4.currentUserId : currentUserId, (32719 & 4) != 0 ? mealDetailUiState4.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState4.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState4.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState4.deleted : false, (32719 & 64) != 0 ? mealDetailUiState4.error : null, (32719 & 128) != 0 ? mealDetailUiState4.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState4.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState4.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState4.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState4.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState4.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState4.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState4.digestiveData : null))) {
                            this.L$0 = currentUserId;
                            z = true;
                            this.label = 1;
                            Object objFirstOrNull = FlowKt.firstOrNull(MealDetailViewModel.this.parameterRepository.getActiveParameters(), this);
                            if (objFirstOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj2 = obj;
                            obj3 = objFirstOrNull;
                            str = currentUserId;
                            listEmptyList = (List) obj3;
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            list = listEmptyList;
                            mutableStateFlow = MealDetailViewModel.this._uiState;
                            while (true) {
                                value = mutableStateFlow.getValue();
                                mealDetailUiState = (MealDetailUiState) value;
                                if (mutableStateFlow.compareAndSet(value, mealDetailUiState.copy((32719 & 1) != 0 ? mealDetailUiState.meal : null, (32719 & 2) != 0 ? mealDetailUiState.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState.deleted : false, (32719 & 64) != 0 ? mealDetailUiState.error : null, (32719 & 128) != 0 ? mealDetailUiState.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState.parameters : list, (32719 & 4096) != 0 ? mealDetailUiState.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState.digestiveData : null))) {
                                    this.L$0 = str;
                                    this.label = 2;
                                    objMo7113getMealByIdgIAlus = MealDetailViewModel.this.mealRepository.mo7113getMealByIdgIAlus(this.$mealId, this);
                                    if (objMo7113getMealByIdgIAlus == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    Object obj8 = obj2;
                                    objM7796unboximpl = objMo7113getMealByIdgIAlus;
                                    obj4 = obj8;
                                    mealDetailViewModel = MealDetailViewModel.this;
                                    str2 = this.$mealId;
                                    if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                                        meal = (Meal) objM7796unboximpl;
                                        if (!Intrinsics.areEqual(meal.getAuthorId(), str)) {
                                            if (str.length() > 0) {
                                                z2 = z;
                                            } else {
                                                z2 = false;
                                            }
                                            if (z2) {
                                                try {
                                                    EvaluationRepository evaluationRepository = mealDetailViewModel.evaluationRepository;
                                                    this.L$0 = str;
                                                    this.L$1 = objM7796unboximpl;
                                                    this.L$2 = mealDetailViewModel;
                                                    this.L$3 = meal;
                                                    this.label = 3;
                                                    objHasUserEvaluated = evaluationRepository.hasUserEvaluated(str2, str, this);
                                                    if (objHasUserEvaluated == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    obj7 = obj4;
                                                    obj4 = objHasUserEvaluated;
                                                    mealDetailViewModel3 = mealDetailViewModel;
                                                    try {
                                                        zBooleanValue = ((Boolean) obj4).booleanValue();
                                                        obj4 = obj7;
                                                        mealDetailViewModel = mealDetailViewModel3;
                                                    } catch (Exception e) {
                                                        obj4 = obj7;
                                                        mealDetailViewModel = mealDetailViewModel3;
                                                        zBooleanValue = false;
                                                    }
                                                    obj5 = objM7796unboximpl;
                                                    str3 = str;
                                                    MealDetailViewModel mealDetailViewModel5 = mealDetailViewModel;
                                                    obj6 = obj4;
                                                    mealDetailViewModel2 = mealDetailViewModel5;
                                                } catch (Exception e2) {
                                                    zBooleanValue = false;
                                                    obj5 = objM7796unboximpl;
                                                    str3 = str;
                                                    MealDetailViewModel mealDetailViewModel6 = mealDetailViewModel;
                                                    obj6 = obj4;
                                                    mealDetailViewModel2 = mealDetailViewModel6;
                                                    mutableStateFlow3 = mealDetailViewModel2._uiState;
                                                    while (true) {
                                                        value3 = mutableStateFlow3.getValue();
                                                        mealDetailUiState3 = (MealDetailUiState) value3;
                                                        if (zBooleanValue) {
                                                            z3 = z;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                        if (mutableStateFlow3.compareAndSet(value3, mealDetailUiState3.copy((32719 & 1) != 0 ? mealDetailUiState3.meal : meal, (32719 & 2) != 0 ? mealDetailUiState3.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState3.hasEvaluated : z3, (32719 & 8) != 0 ? mealDetailUiState3.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState3.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState3.deleted : false, (32719 & 64) != 0 ? mealDetailUiState3.error : null, (32719 & 128) != 0 ? mealDetailUiState3.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState3.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState3.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState3.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState3.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState3.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState3.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState3.digestiveData : null))) {
                                                            objM7796unboximpl = obj5;
                                                            str = str3;
                                                            mealDetailViewModel4 = MealDetailViewModel.this;
                                                            thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                                                            if (thM7790exceptionOrNullimpl != null) {
                                                                mutableStateFlow2 = mealDetailViewModel4._uiState;
                                                                do {
                                                                    value2 = mutableStateFlow2.getValue();
                                                                    mealDetailUiState2 = (MealDetailUiState) value2;
                                                                } while (!mutableStateFlow2.compareAndSet(value2, mealDetailUiState2.copy((32719 & 1) != 0 ? mealDetailUiState2.meal : null, (32719 & 2) != 0 ? mealDetailUiState2.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState2.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState2.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState2.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState2.deleted : false, (32719 & 64) != 0 ? mealDetailUiState2.error : thM7790exceptionOrNullimpl.getMessage(), (32719 & 128) != 0 ? mealDetailUiState2.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState2.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState2.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState2.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState2.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState2.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState2.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState2.digestiveData : null)));
                                                            }
                                                            MealDetailViewModel.this.loadAiEvaluation(this.$mealId);
                                                            MealDetailViewModel.this.loadEvaluations(this.$mealId);
                                                            MealDetailViewModel.this.loadDigestiveData(this.$mealId, str);
                                                            return Unit.INSTANCE;
                                                        }
                                                        z = true;
                                                    }
                                                }
                                            }
                                            mutableStateFlow3 = mealDetailViewModel2._uiState;
                                            while (true) {
                                                value3 = mutableStateFlow3.getValue();
                                                mealDetailUiState3 = (MealDetailUiState) value3;
                                                if (zBooleanValue) {
                                                    z3 = z;
                                                } else {
                                                    z3 = false;
                                                }
                                                if (mutableStateFlow3.compareAndSet(value3, mealDetailUiState3.copy((32719 & 1) != 0 ? mealDetailUiState3.meal : meal, (32719 & 2) != 0 ? mealDetailUiState3.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState3.hasEvaluated : z3, (32719 & 8) != 0 ? mealDetailUiState3.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState3.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState3.deleted : false, (32719 & 64) != 0 ? mealDetailUiState3.error : null, (32719 & 128) != 0 ? mealDetailUiState3.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState3.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState3.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState3.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState3.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState3.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState3.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState3.digestiveData : null))) {
                                                    objM7796unboximpl = obj5;
                                                    str = str3;
                                                } else {
                                                    z = true;
                                                }
                                            }
                                        }
                                        obj5 = objM7796unboximpl;
                                        str3 = str;
                                        zBooleanValue = false;
                                        obj6 = obj4;
                                        mealDetailViewModel2 = mealDetailViewModel;
                                        mutableStateFlow3 = mealDetailViewModel2._uiState;
                                        while (true) {
                                            value3 = mutableStateFlow3.getValue();
                                            mealDetailUiState3 = (MealDetailUiState) value3;
                                            if (zBooleanValue) {
                                                z3 = z;
                                            } else {
                                                z3 = false;
                                            }
                                            if (mutableStateFlow3.compareAndSet(value3, mealDetailUiState3.copy((32719 & 1) != 0 ? mealDetailUiState3.meal : meal, (32719 & 2) != 0 ? mealDetailUiState3.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState3.hasEvaluated : z3, (32719 & 8) != 0 ? mealDetailUiState3.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState3.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState3.deleted : false, (32719 & 64) != 0 ? mealDetailUiState3.error : null, (32719 & 128) != 0 ? mealDetailUiState3.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState3.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState3.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState3.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState3.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState3.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState3.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState3.digestiveData : null))) {
                                                objM7796unboximpl = obj5;
                                                str = str3;
                                            } else {
                                                z = true;
                                            }
                                        }
                                    }
                                    mealDetailViewModel4 = MealDetailViewModel.this;
                                    thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                                    if (thM7790exceptionOrNullimpl != null) {
                                        mutableStateFlow2 = mealDetailViewModel4._uiState;
                                        do {
                                            value2 = mutableStateFlow2.getValue();
                                            mealDetailUiState2 = (MealDetailUiState) value2;
                                        } while (!mutableStateFlow2.compareAndSet(value2, mealDetailUiState2.copy((32719 & 1) != 0 ? mealDetailUiState2.meal : null, (32719 & 2) != 0 ? mealDetailUiState2.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState2.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState2.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState2.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState2.deleted : false, (32719 & 64) != 0 ? mealDetailUiState2.error : thM7790exceptionOrNullimpl.getMessage(), (32719 & 128) != 0 ? mealDetailUiState2.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState2.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState2.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState2.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState2.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState2.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState2.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState2.digestiveData : null)));
                                    }
                                    MealDetailViewModel.this.loadAiEvaluation(this.$mealId);
                                    MealDetailViewModel.this.loadEvaluations(this.$mealId);
                                    MealDetailViewModel.this.loadDigestiveData(this.$mealId, str);
                                    return Unit.INSTANCE;
                                }
                                z = true;
                            }
                        } else {
                            mutableStateFlow4 = mutableStateFlow5;
                        }
                    }
                    break;
                case 1:
                    obj3 = obj;
                    String str4 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj3);
                    obj2 = obj3;
                    str = str4;
                    z = true;
                    listEmptyList = (List) obj3;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    list = listEmptyList;
                    mutableStateFlow = MealDetailViewModel.this._uiState;
                    while (true) {
                        value = mutableStateFlow.getValue();
                        mealDetailUiState = (MealDetailUiState) value;
                        if (mutableStateFlow.compareAndSet(value, mealDetailUiState.copy((32719 & 1) != 0 ? mealDetailUiState.meal : null, (32719 & 2) != 0 ? mealDetailUiState.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState.deleted : false, (32719 & 64) != 0 ? mealDetailUiState.error : null, (32719 & 128) != 0 ? mealDetailUiState.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState.parameters : list, (32719 & 4096) != 0 ? mealDetailUiState.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState.digestiveData : null))) {
                            this.L$0 = str;
                            this.label = 2;
                            objMo7113getMealByIdgIAlus = MealDetailViewModel.this.mealRepository.mo7113getMealByIdgIAlus(this.$mealId, this);
                            if (objMo7113getMealByIdgIAlus == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Object obj9 = obj2;
                            objM7796unboximpl = objMo7113getMealByIdgIAlus;
                            obj4 = obj9;
                            mealDetailViewModel = MealDetailViewModel.this;
                            str2 = this.$mealId;
                            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                                meal = (Meal) objM7796unboximpl;
                                if (!Intrinsics.areEqual(meal.getAuthorId(), str)) {
                                    if (str.length() > 0) {
                                        z2 = z;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        EvaluationRepository evaluationRepository2 = mealDetailViewModel.evaluationRepository;
                                        this.L$0 = str;
                                        this.L$1 = objM7796unboximpl;
                                        this.L$2 = mealDetailViewModel;
                                        this.L$3 = meal;
                                        this.label = 3;
                                        objHasUserEvaluated = evaluationRepository2.hasUserEvaluated(str2, str, this);
                                        if (objHasUserEvaluated == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        obj7 = obj4;
                                        obj4 = objHasUserEvaluated;
                                        mealDetailViewModel3 = mealDetailViewModel;
                                        zBooleanValue = ((Boolean) obj4).booleanValue();
                                        obj4 = obj7;
                                        mealDetailViewModel = mealDetailViewModel3;
                                        obj5 = objM7796unboximpl;
                                        str3 = str;
                                        MealDetailViewModel mealDetailViewModel7 = mealDetailViewModel;
                                        obj6 = obj4;
                                        mealDetailViewModel2 = mealDetailViewModel7;
                                    }
                                    mutableStateFlow3 = mealDetailViewModel2._uiState;
                                    while (true) {
                                        value3 = mutableStateFlow3.getValue();
                                        mealDetailUiState3 = (MealDetailUiState) value3;
                                        if (zBooleanValue) {
                                            z3 = z;
                                        } else {
                                            z3 = false;
                                        }
                                        if (mutableStateFlow3.compareAndSet(value3, mealDetailUiState3.copy((32719 & 1) != 0 ? mealDetailUiState3.meal : meal, (32719 & 2) != 0 ? mealDetailUiState3.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState3.hasEvaluated : z3, (32719 & 8) != 0 ? mealDetailUiState3.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState3.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState3.deleted : false, (32719 & 64) != 0 ? mealDetailUiState3.error : null, (32719 & 128) != 0 ? mealDetailUiState3.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState3.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState3.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState3.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState3.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState3.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState3.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState3.digestiveData : null))) {
                                            objM7796unboximpl = obj5;
                                            str = str3;
                                        } else {
                                            z = true;
                                        }
                                    }
                                }
                                obj5 = objM7796unboximpl;
                                str3 = str;
                                zBooleanValue = false;
                                obj6 = obj4;
                                mealDetailViewModel2 = mealDetailViewModel;
                                mutableStateFlow3 = mealDetailViewModel2._uiState;
                                while (true) {
                                    value3 = mutableStateFlow3.getValue();
                                    mealDetailUiState3 = (MealDetailUiState) value3;
                                    if (zBooleanValue) {
                                        z3 = z;
                                    } else {
                                        z3 = false;
                                    }
                                    if (mutableStateFlow3.compareAndSet(value3, mealDetailUiState3.copy((32719 & 1) != 0 ? mealDetailUiState3.meal : meal, (32719 & 2) != 0 ? mealDetailUiState3.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState3.hasEvaluated : z3, (32719 & 8) != 0 ? mealDetailUiState3.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState3.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState3.deleted : false, (32719 & 64) != 0 ? mealDetailUiState3.error : null, (32719 & 128) != 0 ? mealDetailUiState3.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState3.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState3.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState3.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState3.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState3.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState3.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState3.digestiveData : null))) {
                                        objM7796unboximpl = obj5;
                                        str = str3;
                                    } else {
                                        z = true;
                                    }
                                }
                            }
                            mealDetailViewModel4 = MealDetailViewModel.this;
                            thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                            if (thM7790exceptionOrNullimpl != null) {
                                mutableStateFlow2 = mealDetailViewModel4._uiState;
                                do {
                                    value2 = mutableStateFlow2.getValue();
                                    mealDetailUiState2 = (MealDetailUiState) value2;
                                } while (!mutableStateFlow2.compareAndSet(value2, mealDetailUiState2.copy((32719 & 1) != 0 ? mealDetailUiState2.meal : null, (32719 & 2) != 0 ? mealDetailUiState2.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState2.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState2.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState2.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState2.deleted : false, (32719 & 64) != 0 ? mealDetailUiState2.error : thM7790exceptionOrNullimpl.getMessage(), (32719 & 128) != 0 ? mealDetailUiState2.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState2.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState2.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState2.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState2.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState2.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState2.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState2.digestiveData : null)));
                            }
                            MealDetailViewModel.this.loadAiEvaluation(this.$mealId);
                            MealDetailViewModel.this.loadEvaluations(this.$mealId);
                            MealDetailViewModel.this.loadDigestiveData(this.$mealId, str);
                            return Unit.INSTANCE;
                        }
                        z = true;
                    }
                    break;
                case 2:
                    obj4 = obj;
                    String str5 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj4);
                    str = str5;
                    objM7796unboximpl = ((Result) obj4).getValue();
                    z = true;
                    mealDetailViewModel = MealDetailViewModel.this;
                    str2 = this.$mealId;
                    if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                        meal = (Meal) objM7796unboximpl;
                        if (!Intrinsics.areEqual(meal.getAuthorId(), str)) {
                            if (str.length() > 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                EvaluationRepository evaluationRepository3 = mealDetailViewModel.evaluationRepository;
                                this.L$0 = str;
                                this.L$1 = objM7796unboximpl;
                                this.L$2 = mealDetailViewModel;
                                this.L$3 = meal;
                                this.label = 3;
                                objHasUserEvaluated = evaluationRepository3.hasUserEvaluated(str2, str, this);
                                if (objHasUserEvaluated == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                obj7 = obj4;
                                obj4 = objHasUserEvaluated;
                                mealDetailViewModel3 = mealDetailViewModel;
                                zBooleanValue = ((Boolean) obj4).booleanValue();
                                obj4 = obj7;
                                mealDetailViewModel = mealDetailViewModel3;
                                obj5 = objM7796unboximpl;
                                str3 = str;
                                MealDetailViewModel mealDetailViewModel8 = mealDetailViewModel;
                                obj6 = obj4;
                                mealDetailViewModel2 = mealDetailViewModel8;
                            }
                            mutableStateFlow3 = mealDetailViewModel2._uiState;
                            while (true) {
                                value3 = mutableStateFlow3.getValue();
                                mealDetailUiState3 = (MealDetailUiState) value3;
                                if (zBooleanValue) {
                                    z3 = z;
                                } else {
                                    z3 = false;
                                }
                                if (mutableStateFlow3.compareAndSet(value3, mealDetailUiState3.copy((32719 & 1) != 0 ? mealDetailUiState3.meal : meal, (32719 & 2) != 0 ? mealDetailUiState3.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState3.hasEvaluated : z3, (32719 & 8) != 0 ? mealDetailUiState3.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState3.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState3.deleted : false, (32719 & 64) != 0 ? mealDetailUiState3.error : null, (32719 & 128) != 0 ? mealDetailUiState3.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState3.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState3.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState3.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState3.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState3.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState3.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState3.digestiveData : null))) {
                                    objM7796unboximpl = obj5;
                                    str = str3;
                                } else {
                                    z = true;
                                }
                            }
                        }
                        obj5 = objM7796unboximpl;
                        str3 = str;
                        zBooleanValue = false;
                        obj6 = obj4;
                        mealDetailViewModel2 = mealDetailViewModel;
                        mutableStateFlow3 = mealDetailViewModel2._uiState;
                        while (true) {
                            value3 = mutableStateFlow3.getValue();
                            mealDetailUiState3 = (MealDetailUiState) value3;
                            if (zBooleanValue) {
                                z3 = z;
                            } else {
                                z3 = false;
                            }
                            if (mutableStateFlow3.compareAndSet(value3, mealDetailUiState3.copy((32719 & 1) != 0 ? mealDetailUiState3.meal : meal, (32719 & 2) != 0 ? mealDetailUiState3.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState3.hasEvaluated : z3, (32719 & 8) != 0 ? mealDetailUiState3.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState3.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState3.deleted : false, (32719 & 64) != 0 ? mealDetailUiState3.error : null, (32719 & 128) != 0 ? mealDetailUiState3.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState3.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState3.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState3.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState3.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState3.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState3.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState3.digestiveData : null))) {
                                objM7796unboximpl = obj5;
                                str = str3;
                            } else {
                                z = true;
                            }
                        }
                    }
                    mealDetailViewModel4 = MealDetailViewModel.this;
                    thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                    if (thM7790exceptionOrNullimpl != null) {
                        mutableStateFlow2 = mealDetailViewModel4._uiState;
                        do {
                            value2 = mutableStateFlow2.getValue();
                            mealDetailUiState2 = (MealDetailUiState) value2;
                        } while (!mutableStateFlow2.compareAndSet(value2, mealDetailUiState2.copy((32719 & 1) != 0 ? mealDetailUiState2.meal : null, (32719 & 2) != 0 ? mealDetailUiState2.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState2.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState2.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState2.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState2.deleted : false, (32719 & 64) != 0 ? mealDetailUiState2.error : thM7790exceptionOrNullimpl.getMessage(), (32719 & 128) != 0 ? mealDetailUiState2.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState2.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState2.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState2.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState2.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState2.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState2.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState2.digestiveData : null)));
                    }
                    MealDetailViewModel.this.loadAiEvaluation(this.$mealId);
                    MealDetailViewModel.this.loadEvaluations(this.$mealId);
                    MealDetailViewModel.this.loadDigestiveData(this.$mealId, str);
                    return Unit.INSTANCE;
                case 3:
                    obj4 = obj;
                    meal = (Meal) this.L$3;
                    MealDetailViewModel mealDetailViewModel9 = (MealDetailViewModel) this.L$2;
                    objM7796unboximpl = this.L$1;
                    str = (String) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj4);
                        obj7 = obj4;
                        mealDetailViewModel3 = mealDetailViewModel9;
                        z = true;
                        zBooleanValue = ((Boolean) obj4).booleanValue();
                        obj4 = obj7;
                        mealDetailViewModel = mealDetailViewModel3;
                        while (true) {
                            value3 = mutableStateFlow3.getValue();
                            mealDetailUiState3 = (MealDetailUiState) value3;
                            if (zBooleanValue) {
                                z3 = z;
                            } else {
                                z3 = false;
                            }
                            if (mutableStateFlow3.compareAndSet(value3, mealDetailUiState3.copy((32719 & 1) != 0 ? mealDetailUiState3.meal : meal, (32719 & 2) != 0 ? mealDetailUiState3.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState3.hasEvaluated : z3, (32719 & 8) != 0 ? mealDetailUiState3.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState3.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState3.deleted : false, (32719 & 64) != 0 ? mealDetailUiState3.error : null, (32719 & 128) != 0 ? mealDetailUiState3.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState3.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState3.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState3.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState3.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState3.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState3.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState3.digestiveData : null))) {
                                objM7796unboximpl = obj5;
                                str = str3;
                                mealDetailViewModel4 = MealDetailViewModel.this;
                                thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                                if (thM7790exceptionOrNullimpl != null) {
                                    mutableStateFlow2 = mealDetailViewModel4._uiState;
                                    do {
                                        value2 = mutableStateFlow2.getValue();
                                        mealDetailUiState2 = (MealDetailUiState) value2;
                                    } while (!mutableStateFlow2.compareAndSet(value2, mealDetailUiState2.copy((32719 & 1) != 0 ? mealDetailUiState2.meal : null, (32719 & 2) != 0 ? mealDetailUiState2.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState2.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState2.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState2.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState2.deleted : false, (32719 & 64) != 0 ? mealDetailUiState2.error : thM7790exceptionOrNullimpl.getMessage(), (32719 & 128) != 0 ? mealDetailUiState2.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState2.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState2.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState2.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState2.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState2.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState2.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState2.digestiveData : null)));
                                }
                                MealDetailViewModel.this.loadAiEvaluation(this.$mealId);
                                MealDetailViewModel.this.loadEvaluations(this.$mealId);
                                MealDetailViewModel.this.loadDigestiveData(this.$mealId, str);
                                return Unit.INSTANCE;
                            }
                            z = true;
                        }
                    } catch (Exception e3) {
                        mealDetailViewModel = mealDetailViewModel9;
                        z = true;
                        zBooleanValue = false;
                        obj5 = objM7796unboximpl;
                        str3 = str;
                        MealDetailViewModel mealDetailViewModel10 = mealDetailViewModel;
                        obj6 = obj4;
                        mealDetailViewModel2 = mealDetailViewModel10;
                        mutableStateFlow3 = mealDetailViewModel2._uiState;
                        while (true) {
                            value3 = mutableStateFlow3.getValue();
                            mealDetailUiState3 = (MealDetailUiState) value3;
                            if (zBooleanValue) {
                                z3 = z;
                            } else {
                                z3 = false;
                            }
                            if (mutableStateFlow3.compareAndSet(value3, mealDetailUiState3.copy((32719 & 1) != 0 ? mealDetailUiState3.meal : meal, (32719 & 2) != 0 ? mealDetailUiState3.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState3.hasEvaluated : z3, (32719 & 8) != 0 ? mealDetailUiState3.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState3.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState3.deleted : false, (32719 & 64) != 0 ? mealDetailUiState3.error : null, (32719 & 128) != 0 ? mealDetailUiState3.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState3.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState3.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState3.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState3.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState3.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState3.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState3.digestiveData : null))) {
                                objM7796unboximpl = obj5;
                                str = str3;
                                mealDetailViewModel4 = MealDetailViewModel.this;
                                thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                                if (thM7790exceptionOrNullimpl != null) {
                                    mutableStateFlow2 = mealDetailViewModel4._uiState;
                                    do {
                                        value2 = mutableStateFlow2.getValue();
                                        mealDetailUiState2 = (MealDetailUiState) value2;
                                    } while (!mutableStateFlow2.compareAndSet(value2, mealDetailUiState2.copy((32719 & 1) != 0 ? mealDetailUiState2.meal : null, (32719 & 2) != 0 ? mealDetailUiState2.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState2.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState2.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState2.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState2.deleted : false, (32719 & 64) != 0 ? mealDetailUiState2.error : thM7790exceptionOrNullimpl.getMessage(), (32719 & 128) != 0 ? mealDetailUiState2.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState2.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState2.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState2.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState2.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState2.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState2.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState2.digestiveData : null)));
                                }
                                MealDetailViewModel.this.loadAiEvaluation(this.$mealId);
                                MealDetailViewModel.this.loadEvaluations(this.$mealId);
                                MealDetailViewModel.this.loadDigestiveData(this.$mealId, str);
                                return Unit.INSTANCE;
                            }
                            z = true;
                        }
                    }
                    obj5 = objM7796unboximpl;
                    str3 = str;
                    MealDetailViewModel mealDetailViewModel11 = mealDetailViewModel;
                    obj6 = obj4;
                    mealDetailViewModel2 = mealDetailViewModel11;
                    mutableStateFlow3 = mealDetailViewModel2._uiState;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel$triggerAiEvaluation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MealDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel$triggerAiEvaluation$1", f = "MealDetailViewModel.kt", i = {0, 0}, l = {130, 132}, m = "invokeSuspend", n = {"meal", "photoUrl"}, s = {"L$0", "L$1"})
    static final class C07791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mealId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07791(String str, Continuation<? super C07791> continuation) {
            super(2, continuation);
            this.$mealId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MealDetailViewModel.this.new C07791(this.$mealId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:37:0x0121 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:38:0x0122  */
        /* JADX WARN: Code duplicated, block: B:41:0x012d  */
        /* JADX WARN: Code duplicated, block: B:45:0x016d A[LOOP:0: B:42:0x0138->B:45:0x016d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:46:0x0170  */
        /* JADX WARN: Code duplicated, block: B:49:0x017b  */
        /* JADX WARN: Code duplicated, block: B:52:0x0191  */
        /* JADX WARN: Code duplicated, block: B:53:0x0196  */
        /* JADX WARN: Code duplicated, block: B:58:0x0172 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Meal meal;
            String photoUrl;
            List<EvaluationParameter> parameters;
            String str;
            Object obj3;
            Object obj4;
            Meal meal2;
            String str2;
            Object value;
            MealDetailUiState mealDetailUiState;
            List<String> photoUrls;
            Object objMo7077evaluateMealhUnOzRk;
            Object obj5;
            Object objM7796unboximpl;
            List<EvaluationParameter> listEmptyList;
            MealDetailViewModel mealDetailViewModel;
            MealDetailViewModel mealDetailViewModel2;
            Throwable thM7790exceptionOrNullimpl;
            MutableStateFlow mutableStateFlow;
            Object value2;
            MealDetailUiState mealDetailUiState2;
            String message;
            String str3;
            AiEvaluation aiEvaluation;
            MutableStateFlow mutableStateFlow2;
            Object value3;
            MealDetailUiState mealDetailUiState3;
            Object obj6;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    obj2 = obj;
                    meal = ((MealDetailUiState) MealDetailViewModel.this._uiState.getValue()).getMeal();
                    if (meal == null || (photoUrls = meal.getPhotoUrls()) == null || (photoUrl = (String) CollectionsKt.firstOrNull((List) photoUrls)) == null) {
                        photoUrl = meal != null ? meal.getPhotoUrl() : "";
                    }
                    String str4 = photoUrl;
                    if (StringsKt.isBlank(str4)) {
                        MutableStateFlow mutableStateFlow3 = MealDetailViewModel.this._uiState;
                        do {
                            value = mutableStateFlow3.getValue();
                            mealDetailUiState = (MealDetailUiState) value;
                        } while (!mutableStateFlow3.compareAndSet(value, mealDetailUiState.copy((32719 & 1) != 0 ? mealDetailUiState.meal : null, (32719 & 2) != 0 ? mealDetailUiState.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState.deleted : false, (32719 & 64) != 0 ? mealDetailUiState.error : null, (32719 & 128) != 0 ? mealDetailUiState.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState.aiError : "Sin URL de foto", (32719 & 1024) != 0 ? mealDetailUiState.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState.digestiveData : null)));
                        return Unit.INSTANCE;
                    }
                    parameters = ((MealDetailUiState) MealDetailViewModel.this._uiState.getValue()).getParameters();
                    MealDetailViewModel mealDetailViewModel3 = MealDetailViewModel.this;
                    if (parameters.isEmpty()) {
                        Flow<List<EvaluationParameter>> activeParameters = mealDetailViewModel3.parameterRepository.getActiveParameters();
                        this.L$0 = meal;
                        this.L$1 = str4;
                        this.label = 1;
                        Object objFirstOrNull = FlowKt.firstOrNull(activeParameters, this);
                        if (objFirstOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj3 = obj2;
                        obj4 = objFirstOrNull;
                        meal2 = meal;
                        str2 = str4;
                        listEmptyList = (List) obj4;
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        Object obj7 = obj3;
                        parameters = listEmptyList;
                        obj2 = obj7;
                        Meal meal3 = meal2;
                        str = str2;
                        meal = meal3;
                    } else {
                        str = str4;
                    }
                    List<EvaluationParameter> list = parameters;
                    AiEvaluationRepository aiEvaluationRepository = MealDetailViewModel.this.aiEvaluationRepository;
                    String str5 = this.$mealId;
                    Intrinsics.checkNotNull(meal);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    objMo7077evaluateMealhUnOzRk = aiEvaluationRepository.mo7077evaluateMealhUnOzRk(str5, str, meal.getType().getDisplayName(), meal.getComment(), list, this);
                    if (objMo7077evaluateMealhUnOzRk == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj5 = obj2;
                    objM7796unboximpl = objMo7077evaluateMealhUnOzRk;
                    mealDetailViewModel = MealDetailViewModel.this;
                    if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                        aiEvaluation = (AiEvaluation) objM7796unboximpl;
                        mutableStateFlow2 = mealDetailViewModel._uiState;
                        while (true) {
                            value3 = mutableStateFlow2.getValue();
                            mealDetailUiState3 = (MealDetailUiState) value3;
                            obj6 = obj5;
                            if (!mutableStateFlow2.compareAndSet(value3, mealDetailUiState3.copy((32719 & 1) != 0 ? mealDetailUiState3.meal : null, (32719 & 2) != 0 ? mealDetailUiState3.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState3.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState3.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState3.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState3.deleted : false, (32719 & 64) != 0 ? mealDetailUiState3.error : null, (32719 & 128) != 0 ? mealDetailUiState3.aiEvaluation : aiEvaluation, (32719 & 256) != 0 ? mealDetailUiState3.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState3.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState3.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState3.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState3.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState3.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState3.digestiveData : null))) {
                                obj5 = obj6;
                            }
                        }
                    }
                    mealDetailViewModel2 = MealDetailViewModel.this;
                    thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                    if (thM7790exceptionOrNullimpl != null) {
                        mutableStateFlow = mealDetailViewModel2._uiState;
                        do {
                            value2 = mutableStateFlow.getValue();
                            mealDetailUiState2 = (MealDetailUiState) value2;
                            message = thM7790exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                str3 = "Error desconocido";
                            } else {
                                str3 = message;
                            }
                        } while (!mutableStateFlow.compareAndSet(value2, mealDetailUiState2.copy((32719 & 1) != 0 ? mealDetailUiState2.meal : null, (32719 & 2) != 0 ? mealDetailUiState2.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState2.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState2.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState2.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState2.deleted : false, (32719 & 64) != 0 ? mealDetailUiState2.error : null, (32719 & 128) != 0 ? mealDetailUiState2.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState2.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState2.aiError : str3, (32719 & 1024) != 0 ? mealDetailUiState2.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState2.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState2.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState2.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState2.digestiveData : null)));
                    }
                    return Unit.INSTANCE;
                case 1:
                    obj4 = obj;
                    String str6 = (String) this.L$1;
                    Meal meal4 = (Meal) this.L$0;
                    ResultKt.throwOnFailure(obj4);
                    meal2 = meal4;
                    str2 = str6;
                    obj3 = obj4;
                    listEmptyList = (List) obj4;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    Object obj8 = obj3;
                    parameters = listEmptyList;
                    obj2 = obj8;
                    Meal meal5 = meal2;
                    str = str2;
                    meal = meal5;
                    List<EvaluationParameter> list2 = parameters;
                    AiEvaluationRepository aiEvaluationRepository2 = MealDetailViewModel.this.aiEvaluationRepository;
                    String str7 = this.$mealId;
                    Intrinsics.checkNotNull(meal);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    objMo7077evaluateMealhUnOzRk = aiEvaluationRepository2.mo7077evaluateMealhUnOzRk(str7, str, meal.getType().getDisplayName(), meal.getComment(), list2, this);
                    if (objMo7077evaluateMealhUnOzRk == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj5 = obj2;
                    objM7796unboximpl = objMo7077evaluateMealhUnOzRk;
                    mealDetailViewModel = MealDetailViewModel.this;
                    if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                        aiEvaluation = (AiEvaluation) objM7796unboximpl;
                        mutableStateFlow2 = mealDetailViewModel._uiState;
                        while (true) {
                            value3 = mutableStateFlow2.getValue();
                            mealDetailUiState3 = (MealDetailUiState) value3;
                            obj6 = obj5;
                            if (!mutableStateFlow2.compareAndSet(value3, mealDetailUiState3.copy((32719 & 1) != 0 ? mealDetailUiState3.meal : null, (32719 & 2) != 0 ? mealDetailUiState3.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState3.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState3.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState3.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState3.deleted : false, (32719 & 64) != 0 ? mealDetailUiState3.error : null, (32719 & 128) != 0 ? mealDetailUiState3.aiEvaluation : aiEvaluation, (32719 & 256) != 0 ? mealDetailUiState3.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState3.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState3.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState3.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState3.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState3.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState3.digestiveData : null))) {
                                obj5 = obj6;
                            }
                        }
                    }
                    mealDetailViewModel2 = MealDetailViewModel.this;
                    thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                    if (thM7790exceptionOrNullimpl != null) {
                        mutableStateFlow = mealDetailViewModel2._uiState;
                        do {
                            value2 = mutableStateFlow.getValue();
                            mealDetailUiState2 = (MealDetailUiState) value2;
                            message = thM7790exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                str3 = "Error desconocido";
                            } else {
                                str3 = message;
                            }
                        } while (!mutableStateFlow.compareAndSet(value2, mealDetailUiState2.copy((32719 & 1) != 0 ? mealDetailUiState2.meal : null, (32719 & 2) != 0 ? mealDetailUiState2.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState2.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState2.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState2.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState2.deleted : false, (32719 & 64) != 0 ? mealDetailUiState2.error : null, (32719 & 128) != 0 ? mealDetailUiState2.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState2.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState2.aiError : str3, (32719 & 1024) != 0 ? mealDetailUiState2.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState2.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState2.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState2.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState2.digestiveData : null)));
                    }
                    return Unit.INSTANCE;
                case 2:
                    obj5 = obj;
                    ResultKt.throwOnFailure(obj5);
                    objM7796unboximpl = ((Result) obj5).getValue();
                    mealDetailViewModel = MealDetailViewModel.this;
                    if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                        aiEvaluation = (AiEvaluation) objM7796unboximpl;
                        mutableStateFlow2 = mealDetailViewModel._uiState;
                        while (true) {
                            value3 = mutableStateFlow2.getValue();
                            mealDetailUiState3 = (MealDetailUiState) value3;
                            obj6 = obj5;
                            if (!mutableStateFlow2.compareAndSet(value3, mealDetailUiState3.copy((32719 & 1) != 0 ? mealDetailUiState3.meal : null, (32719 & 2) != 0 ? mealDetailUiState3.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState3.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState3.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState3.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState3.deleted : false, (32719 & 64) != 0 ? mealDetailUiState3.error : null, (32719 & 128) != 0 ? mealDetailUiState3.aiEvaluation : aiEvaluation, (32719 & 256) != 0 ? mealDetailUiState3.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState3.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState3.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState3.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState3.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState3.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState3.digestiveData : null))) {
                                obj5 = obj6;
                            }
                        }
                    }
                    mealDetailViewModel2 = MealDetailViewModel.this;
                    thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                    if (thM7790exceptionOrNullimpl != null) {
                        mutableStateFlow = mealDetailViewModel2._uiState;
                        do {
                            value2 = mutableStateFlow.getValue();
                            mealDetailUiState2 = (MealDetailUiState) value2;
                            message = thM7790exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                str3 = "Error desconocido";
                            } else {
                                str3 = message;
                            }
                        } while (!mutableStateFlow.compareAndSet(value2, mealDetailUiState2.copy((32719 & 1) != 0 ? mealDetailUiState2.meal : null, (32719 & 2) != 0 ? mealDetailUiState2.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState2.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState2.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState2.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState2.deleted : false, (32719 & 64) != 0 ? mealDetailUiState2.error : null, (32719 & 128) != 0 ? mealDetailUiState2.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState2.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState2.aiError : str3, (32719 & 1024) != 0 ? mealDetailUiState2.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState2.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState2.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState2.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState2.digestiveData : null)));
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel$updatePerceivedDigestion$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MealDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.mealdetail.MealDetailViewModel$updatePerceivedDigestion$1", f = "MealDetailViewModel.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    static final class C07801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MealDigestiveData $current;
        final /* synthetic */ String $mealId;
        final /* synthetic */ String $userId;
        final /* synthetic */ int $value;
        int label;
        final /* synthetic */ MealDetailViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07801(MealDigestiveData mealDigestiveData, String str, String str2, int i, MealDetailViewModel mealDetailViewModel, Continuation<? super C07801> continuation) {
            super(2, continuation);
            this.$current = mealDigestiveData;
            this.$mealId = str;
            this.$userId = str2;
            this.$value = i;
            this.this$0 = mealDetailViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C07801(this.$current, this.$mealId, this.$userId, this.$value, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MealDigestiveData mealDigestiveData = this.$current;
                    if (mealDigestiveData == null) {
                        mealDigestiveData = new MealDigestiveData(this.$mealId, this.$userId, null, null, null, 0, null, 0, 0, null, PointerIconCompat.TYPE_GRAB, null);
                    }
                    MealDigestiveData mealDigestiveData2 = mealDigestiveData;
                    MealDigestiveData mealDigestiveDataCopy = mealDigestiveData2.copy((959 & 1) != 0 ? mealDigestiveData2.mealId : null, (959 & 2) != 0 ? mealDigestiveData2.userId : null, (959 & 4) != 0 ? mealDigestiveData2.tagIds : null, (959 & 8) != 0 ? mealDigestiveData2.customTagNames : null, (959 & 16) != 0 ? mealDigestiveData2.quantity : null, (959 & 32) != 0 ? mealDigestiveData2.satiety : 0, (959 & 64) != 0 ? mealDigestiveData2.perceivedDigestion : Boxing.boxInt(this.$value), (959 & 128) != 0 ? mealDigestiveData2.inflammatoryIndex : 0, (959 & 256) != 0 ? mealDigestiveData2.digestiveIndex : 0, (959 & 512) != 0 ? mealDigestiveData2.updatedAt : null);
                    this.label = 1;
                    if (this.this$0.digestiveRepository.mo7093saveMealDigestiveData0E7RQCE(this.$userId, mealDigestiveDataCopy, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public MealDetailViewModel(MealRepository mealRepository, EvaluationRepository evaluationRepository, UserRepository userRepository, AiEvaluationRepository aiEvaluationRepository, ParameterRepository parameterRepository, DigestiveRepository digestiveRepository) {
        Intrinsics.checkNotNullParameter(mealRepository, "mealRepository");
        Intrinsics.checkNotNullParameter(evaluationRepository, "evaluationRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(aiEvaluationRepository, "aiEvaluationRepository");
        Intrinsics.checkNotNullParameter(parameterRepository, "parameterRepository");
        Intrinsics.checkNotNullParameter(digestiveRepository, "digestiveRepository");
        this.mealRepository = mealRepository;
        this.evaluationRepository = evaluationRepository;
        this.userRepository = userRepository;
        this.aiEvaluationRepository = aiEvaluationRepository;
        this.parameterRepository = parameterRepository;
        this.digestiveRepository = digestiveRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new MealDetailUiState(null, null, false, false, false, false, null, null, false, null, null, null, false, false, null, LayoutKt.LargeDimension, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadAiEvaluation(String mealId) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07751(mealId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadDigestiveData(String mealId, String userId) {
        if (userId.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07761(userId, mealId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadEvaluations(String mealId) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07771(mealId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void triggerAiEvaluation(String mealId) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07791(mealId, null), 3, null);
    }

    public final void deleteMeal(Function0<Unit> onSuccess) {
        String id;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Meal meal = this._uiState.getValue().getMeal();
        if (meal == null || (id = meal.getId()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(id, onSuccess, null), 3, null);
    }

    public final StateFlow<MealDetailUiState> getUiState() {
        return this.uiState;
    }

    public final void loadMeal(String mealId) {
        Intrinsics.checkNotNullParameter(mealId, "mealId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07781(mealId, null), 3, null);
    }

    public final void retryAiEvaluation() {
        String id;
        MealDetailUiState value;
        MealDetailUiState mealDetailUiState;
        Meal meal = this._uiState.getValue().getMeal();
        if (meal == null || (id = meal.getId()) == null) {
            return;
        }
        MutableStateFlow<MealDetailUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            mealDetailUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, mealDetailUiState.copy((32719 & 1) != 0 ? mealDetailUiState.meal : null, (32719 & 2) != 0 ? mealDetailUiState.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState.deleted : false, (32719 & 64) != 0 ? mealDetailUiState.error : null, (32719 & 128) != 0 ? mealDetailUiState.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState.isAiLoading : true, (32719 & 512) != 0 ? mealDetailUiState.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState.showEvaluations : false, (32719 & 8192) != 0 ? mealDetailUiState.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState.digestiveData : null)));
        triggerAiEvaluation(id);
    }

    public final void toggleEvaluations() {
        MealDetailUiState value;
        MealDetailUiState mealDetailUiState;
        MutableStateFlow<MealDetailUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            mealDetailUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, mealDetailUiState.copy((32719 & 1) != 0 ? mealDetailUiState.meal : null, (32719 & 2) != 0 ? mealDetailUiState.currentUserId : null, (32719 & 4) != 0 ? mealDetailUiState.hasEvaluated : false, (32719 & 8) != 0 ? mealDetailUiState.isLoading : false, (32719 & 16) != 0 ? mealDetailUiState.isDeleting : false, (32719 & 32) != 0 ? mealDetailUiState.deleted : false, (32719 & 64) != 0 ? mealDetailUiState.error : null, (32719 & 128) != 0 ? mealDetailUiState.aiEvaluation : null, (32719 & 256) != 0 ? mealDetailUiState.isAiLoading : false, (32719 & 512) != 0 ? mealDetailUiState.aiError : null, (32719 & 1024) != 0 ? mealDetailUiState.evaluations : null, (32719 & 2048) != 0 ? mealDetailUiState.parameters : null, (32719 & 4096) != 0 ? mealDetailUiState.showEvaluations : !mealDetailUiState.getShowEvaluations(), (32719 & 8192) != 0 ? mealDetailUiState.isEvaluationsLoading : false, (32719 & 16384) != 0 ? mealDetailUiState.digestiveData : null)));
    }

    public final void updatePerceivedDigestion(int value) {
        String id;
        Meal meal = this._uiState.getValue().getMeal();
        if (meal == null || (id = meal.getId()) == null) {
            return;
        }
        String currentUserId = this._uiState.getValue().getCurrentUserId();
        if (currentUserId.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07801(this._uiState.getValue().getDigestiveData(), id, currentUserId, value, this, null), 3, null);
    }
}
