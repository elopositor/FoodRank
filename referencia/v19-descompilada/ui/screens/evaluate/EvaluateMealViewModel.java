package com.foodrankchallenge.ui.screens.evaluate;

import androidx.core.app.FrameMetricsAggregator;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.model.DefaultParameters;
import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.domain.model.ParameterMergerKt;
import com.foodrankchallenge.domain.model.User;
import com.foodrankchallenge.domain.model.UserParameterPreference;
import com.foodrankchallenge.domain.repository.EvaluationRepository;
import com.foodrankchallenge.domain.repository.MealRepository;
import com.foodrankchallenge.domain.repository.ParameterRepository;
import com.foodrankchallenge.domain.repository.UserParameterRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: EvaluateMealViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0018J\u0006\u0010\u001f\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/foodrankchallenge/ui/screens/evaluate/EvaluateMealViewModel;", "Landroidx/lifecycle/ViewModel;", "mealRepository", "Lcom/foodrankchallenge/domain/repository/MealRepository;", "evaluationRepository", "Lcom/foodrankchallenge/domain/repository/EvaluationRepository;", "parameterRepository", "Lcom/foodrankchallenge/domain/repository/ParameterRepository;", "userParameterRepository", "Lcom/foodrankchallenge/domain/repository/UserParameterRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/MealRepository;Lcom/foodrankchallenge/domain/repository/EvaluationRepository;Lcom/foodrankchallenge/domain/repository/ParameterRepository;Lcom/foodrankchallenge/domain/repository/UserParameterRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/evaluate/EvaluateMealUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadMeal", "", "mealId", "", "onScoreChanged", "parameterId", "score", "", "onNoteChanged", "note", "submitEvaluation", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EvaluateMealViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<EvaluateMealUiState> _uiState;
    private final EvaluationRepository evaluationRepository;
    private final MealRepository mealRepository;
    private final ParameterRepository parameterRepository;
    private final StateFlow<EvaluateMealUiState> uiState;
    private final UserParameterRepository userParameterRepository;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealViewModel$loadMeal$1, reason: invalid class name */
    /* JADX INFO: compiled from: EvaluateMealViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealViewModel$loadMeal$1", f = "EvaluateMealViewModel.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mealId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mealId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EvaluateMealViewModel.this.new AnonymousClass1(this.$mealId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            EvaluateMealUiState evaluateMealUiState;
            Object objM7796unboximpl;
            Object value2;
            EvaluateMealUiState evaluateMealUiState2;
            Object value3;
            EvaluateMealUiState evaluateMealUiState3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = EvaluateMealViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                        evaluateMealUiState = (EvaluateMealUiState) value;
                    } while (!mutableStateFlow.compareAndSet(value, evaluateMealUiState.copy((494 & 1) != 0 ? evaluateMealUiState.meal : null, (494 & 2) != 0 ? evaluateMealUiState.parameters : null, (494 & 4) != 0 ? evaluateMealUiState.scores : null, (494 & 8) != 0 ? evaluateMealUiState.note : null, (494 & 16) != 0 ? evaluateMealUiState.isMealLoading : true, (494 & 32) != 0 ? evaluateMealUiState.isParamsLoading : false, (494 & 64) != 0 ? evaluateMealUiState.isSubmitting : false, (494 & 128) != 0 ? evaluateMealUiState.success : false, (494 & 256) != 0 ? evaluateMealUiState.error : null)));
                    this.label = 1;
                    Object objMo7113getMealByIdgIAlus = EvaluateMealViewModel.this.mealRepository.mo7113getMealByIdgIAlus(this.$mealId, this);
                    if (objMo7113getMealByIdgIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7113getMealByIdgIAlus;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            EvaluateMealViewModel evaluateMealViewModel = EvaluateMealViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                Meal meal = (Meal) objM7796unboximpl;
                MutableStateFlow mutableStateFlow2 = evaluateMealViewModel._uiState;
                do {
                    value3 = mutableStateFlow2.getValue();
                    evaluateMealUiState3 = (EvaluateMealUiState) value3;
                } while (!mutableStateFlow2.compareAndSet(value3, evaluateMealUiState3.copy((494 & 1) != 0 ? evaluateMealUiState3.meal : meal, (494 & 2) != 0 ? evaluateMealUiState3.parameters : null, (494 & 4) != 0 ? evaluateMealUiState3.scores : null, (494 & 8) != 0 ? evaluateMealUiState3.note : null, (494 & 16) != 0 ? evaluateMealUiState3.isMealLoading : false, (494 & 32) != 0 ? evaluateMealUiState3.isParamsLoading : false, (494 & 64) != 0 ? evaluateMealUiState3.isSubmitting : false, (494 & 128) != 0 ? evaluateMealUiState3.success : false, (494 & 256) != 0 ? evaluateMealUiState3.error : null)));
            }
            EvaluateMealViewModel evaluateMealViewModel2 = EvaluateMealViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow3 = evaluateMealViewModel2._uiState;
                do {
                    value2 = mutableStateFlow3.getValue();
                    evaluateMealUiState2 = (EvaluateMealUiState) value2;
                } while (!mutableStateFlow3.compareAndSet(value2, evaluateMealUiState2.copy((494 & 1) != 0 ? evaluateMealUiState2.meal : null, (494 & 2) != 0 ? evaluateMealUiState2.parameters : null, (494 & 4) != 0 ? evaluateMealUiState2.scores : null, (494 & 8) != 0 ? evaluateMealUiState2.note : null, (494 & 16) != 0 ? evaluateMealUiState2.isMealLoading : false, (494 & 32) != 0 ? evaluateMealUiState2.isParamsLoading : false, (494 & 64) != 0 ? evaluateMealUiState2.isSubmitting : false, (494 & 128) != 0 ? evaluateMealUiState2.success : false, (494 & 256) != 0 ? evaluateMealUiState2.error : thM7790exceptionOrNullimpl.getMessage())));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealViewModel$loadMeal$2, reason: invalid class name */
    /* JADX INFO: compiled from: EvaluateMealViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealViewModel$loadMeal$2", f = "EvaluateMealViewModel.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealViewModel$loadMeal$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: EvaluateMealViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "globalParams", "userPrefs", "Lcom/foodrankchallenge/domain/model/UserParameterPreference;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealViewModel$loadMeal$2$1", f = "EvaluateMealViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function3<List<? extends EvaluationParameter>, List<? extends UserParameterPreference>, Continuation<? super List<? extends EvaluationParameter>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(List<? extends EvaluationParameter> list, List<? extends UserParameterPreference> list2, Continuation<? super List<? extends EvaluationParameter>> continuation) {
                return invoke2((List<EvaluationParameter>) list, (List<UserParameterPreference>) list2, (Continuation<? super List<EvaluationParameter>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(List<EvaluationParameter> list, List<UserParameterPreference> list2, Continuation<? super List<EvaluationParameter>> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = list;
                anonymousClass1.L$1 = list2;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        List<EvaluationParameter> listMergeWithUserPreferences = ParameterMergerKt.mergeWithUserPreferences((List) this.L$0, (List) this.L$1);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listMergeWithUserPreferences) {
                            if (((EvaluationParameter) obj2).isActive()) {
                                arrayList.add(obj2);
                            }
                        }
                        return arrayList;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealViewModel$loadMeal$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: EvaluateMealViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "<unused var>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealViewModel$loadMeal$2$2", f = "EvaluateMealViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01672 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends EvaluationParameter>>, Throwable, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EvaluateMealViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01672(EvaluateMealViewModel evaluateMealViewModel, Continuation<? super C01672> continuation) {
                super(3, continuation);
                this.this$0 = evaluateMealViewModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends EvaluationParameter>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<EvaluationParameter>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<EvaluationParameter>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return new C01672(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object value;
                EvaluateMealUiState evaluateMealUiState;
                LinkedHashMap linkedHashMap;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        List<EvaluationParameter> defaults = DefaultParameters.INSTANCE.getDefaults();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : defaults) {
                            if (((EvaluationParameter) obj2).isActive()) {
                                arrayList.add(obj2);
                            }
                        }
                        ArrayList arrayList2 = arrayList;
                        MutableStateFlow mutableStateFlow = this.this$0._uiState;
                        do {
                            value = mutableStateFlow.getValue();
                            evaluateMealUiState = (EvaluateMealUiState) value;
                            ArrayList<EvaluationParameter> arrayList3 = arrayList2;
                            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList3, 10)), 16));
                            for (EvaluationParameter evaluationParameter : arrayList3) {
                                String id = evaluationParameter.getId();
                                Integer num = evaluateMealUiState.getScores().get(evaluationParameter.getId());
                                Pair pair = TuplesKt.to(id, Boxing.boxInt(num != null ? num.intValue() : 5));
                                linkedHashMap.put(pair.getFirst(), pair.getSecond());
                            }
                        } while (!mutableStateFlow.compareAndSet(value, evaluateMealUiState.copy((494 & 1) != 0 ? evaluateMealUiState.meal : null, (494 & 2) != 0 ? evaluateMealUiState.parameters : arrayList2, (494 & 4) != 0 ? evaluateMealUiState.scores : linkedHashMap, (494 & 8) != 0 ? evaluateMealUiState.note : null, (494 & 16) != 0 ? evaluateMealUiState.isMealLoading : false, (494 & 32) != 0 ? evaluateMealUiState.isParamsLoading : false, (494 & 64) != 0 ? evaluateMealUiState.isSubmitting : false, (494 & 128) != 0 ? evaluateMealUiState.success : false, (494 & 256) != 0 ? evaluateMealUiState.error : null)));
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EvaluateMealViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String currentUserId = EvaluateMealViewModel.this.userRepository.getCurrentUserId();
                    if (currentUserId == null) {
                        currentUserId = "";
                    }
                    Flow flowM9328catch = FlowKt.m9328catch(FlowKt.combine(EvaluateMealViewModel.this.parameterRepository.getAllParameters(), EvaluateMealViewModel.this.userParameterRepository.getPreferences(currentUserId), new AnonymousClass1(null)), new C01672(EvaluateMealViewModel.this, null));
                    final EvaluateMealViewModel evaluateMealViewModel = EvaluateMealViewModel.this;
                    this.label = 1;
                    if (flowM9328catch.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealViewModel.loadMeal.2.3
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((List<EvaluationParameter>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(List<EvaluationParameter> list, Continuation<? super Unit> continuation) {
                            List<EvaluationParameter> list2 = list;
                            if (list2.isEmpty()) {
                                List<EvaluationParameter> defaults = DefaultParameters.INSTANCE.getDefaults();
                                ArrayList arrayList = new ArrayList();
                                for (T t : defaults) {
                                    if (((EvaluationParameter) t).isActive()) {
                                        arrayList.add(t);
                                    }
                                }
                                list2 = arrayList;
                            }
                            List<EvaluationParameter> list3 = list2;
                            MutableStateFlow mutableStateFlow = evaluateMealViewModel._uiState;
                            while (true) {
                                Object value = mutableStateFlow.getValue();
                                EvaluateMealUiState evaluateMealUiState = (EvaluateMealUiState) value;
                                List<EvaluationParameter> list4 = list3;
                                boolean z = false;
                                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list4, 10)), 16));
                                for (EvaluationParameter evaluationParameter : list4) {
                                    String id = evaluationParameter.getId();
                                    List<EvaluationParameter> list5 = list4;
                                    boolean z2 = z;
                                    Integer num = evaluateMealUiState.getScores().get(evaluationParameter.getId());
                                    Pair pair = TuplesKt.to(id, Boxing.boxInt(num != null ? num.intValue() : 5));
                                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                                    list4 = list5;
                                    z = z2;
                                }
                                List<EvaluationParameter> list6 = list3;
                                if (mutableStateFlow.compareAndSet(value, evaluateMealUiState.copy((494 & 1) != 0 ? evaluateMealUiState.meal : null, (494 & 2) != 0 ? evaluateMealUiState.parameters : list3, (494 & 4) != 0 ? evaluateMealUiState.scores : linkedHashMap, (494 & 8) != 0 ? evaluateMealUiState.note : null, (494 & 16) != 0 ? evaluateMealUiState.isMealLoading : false, (494 & 32) != 0 ? evaluateMealUiState.isParamsLoading : false, (494 & 64) != 0 ? evaluateMealUiState.isSubmitting : false, (494 & 128) != 0 ? evaluateMealUiState.success : false, (494 & 256) != 0 ? evaluateMealUiState.error : null))) {
                                    return Unit.INSTANCE;
                                }
                                list3 = list6;
                            }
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.evaluate.EvaluateMealViewModel$submitEvaluation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EvaluateMealViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.evaluate.EvaluateMealViewModel$submitEvaluation$1", f = "EvaluateMealViewModel.kt", i = {}, l = {114, 118}, m = "invokeSuspend", n = {}, s = {})
    static final class C07721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mealId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07721(String str, Continuation<? super C07721> continuation) {
            super(2, continuation);
            this.$mealId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EvaluateMealViewModel.this.new C07721(this.$mealId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07721) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x007e  */
        /* JADX WARN: Code duplicated, block: B:22:0x008a  */
        /* JADX WARN: Code duplicated, block: B:23:0x0091  */
        /* JADX WARN: Code duplicated, block: B:26:0x00d4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:30:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:36:0x011a  */
        /* JADX WARN: Code duplicated, block: B:39:0x0130  */
        /* JADX WARN: Code duplicated, block: B:40:0x0135  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object value;
            EvaluateMealUiState evaluateMealUiState;
            Object objFirstOrNull;
            User user;
            String currentUserId;
            String strTake;
            Object objMo7110submitEvaluationyxL6bBk;
            Object objM7796unboximpl;
            String name;
            EvaluateMealViewModel evaluateMealViewModel;
            EvaluateMealViewModel evaluateMealViewModel2;
            Throwable thM7790exceptionOrNullimpl;
            MutableStateFlow mutableStateFlow;
            Object value2;
            EvaluateMealUiState evaluateMealUiState2;
            String message;
            String str;
            MutableStateFlow mutableStateFlow2;
            Object value3;
            EvaluateMealUiState evaluateMealUiState3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    obj2 = obj;
                    MutableStateFlow mutableStateFlow3 = EvaluateMealViewModel.this._uiState;
                    do {
                        value = mutableStateFlow3.getValue();
                        evaluateMealUiState = (EvaluateMealUiState) value;
                    } while (!mutableStateFlow3.compareAndSet(value, evaluateMealUiState.copy((494 & 1) != 0 ? evaluateMealUiState.meal : null, (494 & 2) != 0 ? evaluateMealUiState.parameters : null, (494 & 4) != 0 ? evaluateMealUiState.scores : null, (494 & 8) != 0 ? evaluateMealUiState.note : null, (494 & 16) != 0 ? evaluateMealUiState.isMealLoading : false, (494 & 32) != 0 ? evaluateMealUiState.isParamsLoading : false, (494 & 64) != 0 ? evaluateMealUiState.isSubmitting : true, (494 & 128) != 0 ? evaluateMealUiState.success : false, (494 & 256) != 0 ? evaluateMealUiState.error : null)));
                    this.label = 1;
                    objFirstOrNull = FlowKt.firstOrNull(EvaluateMealViewModel.this.userRepository.getCurrentUser(), this);
                    if (objFirstOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user = (User) objFirstOrNull;
                    if (user != null || (name = user.getName()) == null) {
                        currentUserId = EvaluateMealViewModel.this.userRepository.getCurrentUserId();
                        if (currentUserId != null) {
                            strTake = StringsKt.take(currentUserId, 6);
                        } else {
                            strTake = "Usuario";
                        }
                    } else {
                        strTake = name;
                    }
                    this.label = 2;
                    objMo7110submitEvaluationyxL6bBk = EvaluateMealViewModel.this.evaluationRepository.mo7110submitEvaluationyxL6bBk(this.$mealId, ((EvaluateMealUiState) EvaluateMealViewModel.this._uiState.getValue()).getScores(), StringsKt.trim((CharSequence) ((EvaluateMealUiState) EvaluateMealViewModel.this._uiState.getValue()).getNote()).toString(), strTake, this);
                    if (objMo7110submitEvaluationyxL6bBk == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7110submitEvaluationyxL6bBk;
                    evaluateMealViewModel = EvaluateMealViewModel.this;
                    if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                        mutableStateFlow2 = evaluateMealViewModel._uiState;
                        do {
                            value3 = mutableStateFlow2.getValue();
                            evaluateMealUiState3 = (EvaluateMealUiState) value3;
                        } while (!mutableStateFlow2.compareAndSet(value3, evaluateMealUiState3.copy((494 & 1) != 0 ? evaluateMealUiState3.meal : null, (494 & 2) != 0 ? evaluateMealUiState3.parameters : null, (494 & 4) != 0 ? evaluateMealUiState3.scores : null, (494 & 8) != 0 ? evaluateMealUiState3.note : null, (494 & 16) != 0 ? evaluateMealUiState3.isMealLoading : false, (494 & 32) != 0 ? evaluateMealUiState3.isParamsLoading : false, (494 & 64) != 0 ? evaluateMealUiState3.isSubmitting : false, (494 & 128) != 0 ? evaluateMealUiState3.success : true, (494 & 256) != 0 ? evaluateMealUiState3.error : null)));
                    }
                    evaluateMealViewModel2 = EvaluateMealViewModel.this;
                    thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                    if (thM7790exceptionOrNullimpl != null) {
                        mutableStateFlow = evaluateMealViewModel2._uiState;
                        do {
                            value2 = mutableStateFlow.getValue();
                            evaluateMealUiState2 = (EvaluateMealUiState) value2;
                            message = thM7790exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                str = "Error al enviar la evaluacion";
                            } else {
                                str = message;
                            }
                        } while (!mutableStateFlow.compareAndSet(value2, evaluateMealUiState2.copy((494 & 1) != 0 ? evaluateMealUiState2.meal : null, (494 & 2) != 0 ? evaluateMealUiState2.parameters : null, (494 & 4) != 0 ? evaluateMealUiState2.scores : null, (494 & 8) != 0 ? evaluateMealUiState2.note : null, (494 & 16) != 0 ? evaluateMealUiState2.isMealLoading : false, (494 & 32) != 0 ? evaluateMealUiState2.isParamsLoading : false, (494 & 64) != 0 ? evaluateMealUiState2.isSubmitting : false, (494 & 128) != 0 ? evaluateMealUiState2.success : false, (494 & 256) != 0 ? evaluateMealUiState2.error : str)));
                    }
                    return Unit.INSTANCE;
                case 1:
                    obj2 = obj;
                    ResultKt.throwOnFailure(obj2);
                    objFirstOrNull = obj2;
                    user = (User) objFirstOrNull;
                    if (user != null) {
                        currentUserId = EvaluateMealViewModel.this.userRepository.getCurrentUserId();
                        if (currentUserId != null) {
                            strTake = StringsKt.take(currentUserId, 6);
                        } else {
                            strTake = "Usuario";
                        }
                    } else {
                        currentUserId = EvaluateMealViewModel.this.userRepository.getCurrentUserId();
                        if (currentUserId != null) {
                            strTake = StringsKt.take(currentUserId, 6);
                        } else {
                            strTake = "Usuario";
                        }
                    }
                    this.label = 2;
                    objMo7110submitEvaluationyxL6bBk = EvaluateMealViewModel.this.evaluationRepository.mo7110submitEvaluationyxL6bBk(this.$mealId, ((EvaluateMealUiState) EvaluateMealViewModel.this._uiState.getValue()).getScores(), StringsKt.trim((CharSequence) ((EvaluateMealUiState) EvaluateMealViewModel.this._uiState.getValue()).getNote()).toString(), strTake, this);
                    if (objMo7110submitEvaluationyxL6bBk == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7110submitEvaluationyxL6bBk;
                    evaluateMealViewModel = EvaluateMealViewModel.this;
                    if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                        mutableStateFlow2 = evaluateMealViewModel._uiState;
                        do {
                            value3 = mutableStateFlow2.getValue();
                            evaluateMealUiState3 = (EvaluateMealUiState) value3;
                        } while (!mutableStateFlow2.compareAndSet(value3, evaluateMealUiState3.copy((494 & 1) != 0 ? evaluateMealUiState3.meal : null, (494 & 2) != 0 ? evaluateMealUiState3.parameters : null, (494 & 4) != 0 ? evaluateMealUiState3.scores : null, (494 & 8) != 0 ? evaluateMealUiState3.note : null, (494 & 16) != 0 ? evaluateMealUiState3.isMealLoading : false, (494 & 32) != 0 ? evaluateMealUiState3.isParamsLoading : false, (494 & 64) != 0 ? evaluateMealUiState3.isSubmitting : false, (494 & 128) != 0 ? evaluateMealUiState3.success : true, (494 & 256) != 0 ? evaluateMealUiState3.error : null)));
                    }
                    evaluateMealViewModel2 = EvaluateMealViewModel.this;
                    thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                    if (thM7790exceptionOrNullimpl != null) {
                        mutableStateFlow = evaluateMealViewModel2._uiState;
                        do {
                            value2 = mutableStateFlow.getValue();
                            evaluateMealUiState2 = (EvaluateMealUiState) value2;
                            message = thM7790exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                str = "Error al enviar la evaluacion";
                            } else {
                                str = message;
                            }
                        } while (!mutableStateFlow.compareAndSet(value2, evaluateMealUiState2.copy((494 & 1) != 0 ? evaluateMealUiState2.meal : null, (494 & 2) != 0 ? evaluateMealUiState2.parameters : null, (494 & 4) != 0 ? evaluateMealUiState2.scores : null, (494 & 8) != 0 ? evaluateMealUiState2.note : null, (494 & 16) != 0 ? evaluateMealUiState2.isMealLoading : false, (494 & 32) != 0 ? evaluateMealUiState2.isParamsLoading : false, (494 & 64) != 0 ? evaluateMealUiState2.isSubmitting : false, (494 & 128) != 0 ? evaluateMealUiState2.success : false, (494 & 256) != 0 ? evaluateMealUiState2.error : str)));
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    evaluateMealViewModel = EvaluateMealViewModel.this;
                    if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                        mutableStateFlow2 = evaluateMealViewModel._uiState;
                        do {
                            value3 = mutableStateFlow2.getValue();
                            evaluateMealUiState3 = (EvaluateMealUiState) value3;
                        } while (!mutableStateFlow2.compareAndSet(value3, evaluateMealUiState3.copy((494 & 1) != 0 ? evaluateMealUiState3.meal : null, (494 & 2) != 0 ? evaluateMealUiState3.parameters : null, (494 & 4) != 0 ? evaluateMealUiState3.scores : null, (494 & 8) != 0 ? evaluateMealUiState3.note : null, (494 & 16) != 0 ? evaluateMealUiState3.isMealLoading : false, (494 & 32) != 0 ? evaluateMealUiState3.isParamsLoading : false, (494 & 64) != 0 ? evaluateMealUiState3.isSubmitting : false, (494 & 128) != 0 ? evaluateMealUiState3.success : true, (494 & 256) != 0 ? evaluateMealUiState3.error : null)));
                    }
                    evaluateMealViewModel2 = EvaluateMealViewModel.this;
                    thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                    if (thM7790exceptionOrNullimpl != null) {
                        mutableStateFlow = evaluateMealViewModel2._uiState;
                        do {
                            value2 = mutableStateFlow.getValue();
                            evaluateMealUiState2 = (EvaluateMealUiState) value2;
                            message = thM7790exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                str = "Error al enviar la evaluacion";
                            } else {
                                str = message;
                            }
                        } while (!mutableStateFlow.compareAndSet(value2, evaluateMealUiState2.copy((494 & 1) != 0 ? evaluateMealUiState2.meal : null, (494 & 2) != 0 ? evaluateMealUiState2.parameters : null, (494 & 4) != 0 ? evaluateMealUiState2.scores : null, (494 & 8) != 0 ? evaluateMealUiState2.note : null, (494 & 16) != 0 ? evaluateMealUiState2.isMealLoading : false, (494 & 32) != 0 ? evaluateMealUiState2.isParamsLoading : false, (494 & 64) != 0 ? evaluateMealUiState2.isSubmitting : false, (494 & 128) != 0 ? evaluateMealUiState2.success : false, (494 & 256) != 0 ? evaluateMealUiState2.error : str)));
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Inject
    public EvaluateMealViewModel(MealRepository mealRepository, EvaluationRepository evaluationRepository, ParameterRepository parameterRepository, UserParameterRepository userParameterRepository, UserRepository userRepository) {
        Intrinsics.checkNotNullParameter(mealRepository, "mealRepository");
        Intrinsics.checkNotNullParameter(evaluationRepository, "evaluationRepository");
        Intrinsics.checkNotNullParameter(parameterRepository, "parameterRepository");
        Intrinsics.checkNotNullParameter(userParameterRepository, "userParameterRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.mealRepository = mealRepository;
        this.evaluationRepository = evaluationRepository;
        this.parameterRepository = parameterRepository;
        this.userParameterRepository = userParameterRepository;
        this.userRepository = userRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new EvaluateMealUiState(null, null, null, null, false, false, false, false, null, FrameMetricsAggregator.EVERY_DURATION, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
    }

    public final StateFlow<EvaluateMealUiState> getUiState() {
        return this.uiState;
    }

    public final void loadMeal(String mealId) {
        Intrinsics.checkNotNullParameter(mealId, "mealId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(mealId, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(null), 3, null);
    }

    public final void onNoteChanged(String note) {
        EvaluateMealUiState value;
        EvaluateMealUiState evaluateMealUiState;
        Intrinsics.checkNotNullParameter(note, "note");
        MutableStateFlow<EvaluateMealUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            evaluateMealUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, evaluateMealUiState.copy((494 & 1) != 0 ? evaluateMealUiState.meal : null, (494 & 2) != 0 ? evaluateMealUiState.parameters : null, (494 & 4) != 0 ? evaluateMealUiState.scores : null, (494 & 8) != 0 ? evaluateMealUiState.note : note, (494 & 16) != 0 ? evaluateMealUiState.isMealLoading : false, (494 & 32) != 0 ? evaluateMealUiState.isParamsLoading : false, (494 & 64) != 0 ? evaluateMealUiState.isSubmitting : false, (494 & 128) != 0 ? evaluateMealUiState.success : false, (494 & 256) != 0 ? evaluateMealUiState.error : null)));
    }

    public final void onScoreChanged(String parameterId, int score) {
        EvaluateMealUiState value;
        EvaluateMealUiState evaluateMealUiState;
        Intrinsics.checkNotNullParameter(parameterId, "parameterId");
        MutableStateFlow<EvaluateMealUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            evaluateMealUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, evaluateMealUiState.copy((494 & 1) != 0 ? evaluateMealUiState.meal : null, (494 & 2) != 0 ? evaluateMealUiState.parameters : null, (494 & 4) != 0 ? evaluateMealUiState.scores : MapsKt.plus(evaluateMealUiState.getScores(), TuplesKt.to(parameterId, Integer.valueOf(RangesKt.coerceIn(score, 1, 10)))), (494 & 8) != 0 ? evaluateMealUiState.note : null, (494 & 16) != 0 ? evaluateMealUiState.isMealLoading : false, (494 & 32) != 0 ? evaluateMealUiState.isParamsLoading : false, (494 & 64) != 0 ? evaluateMealUiState.isSubmitting : false, (494 & 128) != 0 ? evaluateMealUiState.success : false, (494 & 256) != 0 ? evaluateMealUiState.error : null)));
    }

    public final void submitEvaluation() {
        String id;
        Meal meal = this._uiState.getValue().getMeal();
        if (meal == null || (id = meal.getId()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07721(id, null), 3, null);
    }
}
