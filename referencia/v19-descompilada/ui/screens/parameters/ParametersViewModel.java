package com.foodrankchallenge.ui.screens.parameters;

import androidx.autofill.HintConstants;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.foodrankchallenge.domain.repository.ParameterRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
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

/* JADX INFO: compiled from: ParametersViewModel.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0010J\u000e\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u001a\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/foodrankchallenge/ui/screens/parameters/ParametersViewModel;", "Landroidx/lifecycle/ViewModel;", "parameterRepository", "Lcom/foodrankchallenge/domain/repository/ParameterRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/ParameterRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/parameters/ParametersUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "createParameter", "", HintConstants.AUTOFILL_HINT_NAME, "", "description", "updateParameter", "parameter", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "toggleActive", "deleteParameter", "parameterId", "moveUp", "moveDown", "clearMessages", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ParametersViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<ParametersUiState> _uiState;
    private final ParameterRepository parameterRepository;
    private final StateFlow<ParametersUiState> uiState;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.ParametersViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: ParametersViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.parameters.ParametersViewModel$1", f = "ParametersViewModel.kt", i = {}, l = {30, 33}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.ParametersViewModel$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ParametersViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "e", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.foodrankchallenge.ui.screens.parameters.ParametersViewModel$1$1", f = "ParametersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01751 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends EvaluationParameter>>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ParametersViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01751(ParametersViewModel parametersViewModel, Continuation<? super C01751> continuation) {
                super(3, continuation);
                this.this$0 = parametersViewModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends EvaluationParameter>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<EvaluationParameter>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<EvaluationParameter>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                C01751 c01751 = new C01751(this.this$0, continuation);
                c01751.L$0 = th;
                return c01751.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object value;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Throwable th = (Throwable) this.L$0;
                        MutableStateFlow mutableStateFlow = this.this$0._uiState;
                        do {
                            value = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value, ParametersUiState.copy$default((ParametersUiState) value, null, false, th.getMessage(), null, 9, null)));
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ParametersViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0063 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Flow flowM9328catch;
            final ParametersViewModel parametersViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (ParametersViewModel.this.parameterRepository.mo7119initializeDefaultsIfNeededIoAF18A(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    flowM9328catch = FlowKt.m9328catch(ParametersViewModel.this.parameterRepository.getAllParameters(), new C01751(ParametersViewModel.this, null));
                    parametersViewModel = ParametersViewModel.this;
                    this.label = 2;
                    if (flowM9328catch.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersViewModel.1.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((List<EvaluationParameter>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(List<EvaluationParameter> list, Continuation<? super Unit> continuation) {
                            Object value;
                            MutableStateFlow mutableStateFlow = parametersViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value, ParametersUiState.copy$default((ParametersUiState) value, list, false, null, null, 12, null)));
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).getValue();
                    flowM9328catch = FlowKt.m9328catch(ParametersViewModel.this.parameterRepository.getAllParameters(), new C01751(ParametersViewModel.this, null));
                    parametersViewModel = ParametersViewModel.this;
                    this.label = 2;
                    if (flowM9328catch.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.parameters.ParametersViewModel.1.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((List<EvaluationParameter>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(List<EvaluationParameter> list, Continuation<? super Unit> continuation) {
                            Object value;
                            MutableStateFlow mutableStateFlow = parametersViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value, ParametersUiState.copy$default((ParametersUiState) value, list, false, null, null, 12, null)));
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.ParametersViewModel$createParameter$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ParametersViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.parameters.ParametersViewModel$createParameter$1", f = "ParametersViewModel.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    static final class C07821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $description;
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07821(String str, String str2, Continuation<? super C07821> continuation) {
            super(2, continuation);
            this.$name = str;
            this.$description = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ParametersViewModel.this.new C07821(this.$name, this.$description, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer num;
            Object objM7796unboximpl;
            Object value;
            Object value2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Iterator<T> it = ((ParametersUiState) ParametersViewModel.this._uiState.getValue()).getParameters().iterator();
                    if (it.hasNext()) {
                        Integer numBoxInt = Boxing.boxInt(((EvaluationParameter) it.next()).getOrder());
                        while (it.hasNext()) {
                            Integer numBoxInt2 = Boxing.boxInt(((EvaluationParameter) it.next()).getOrder());
                            if (numBoxInt.compareTo(numBoxInt2) < 0) {
                                numBoxInt = numBoxInt2;
                            }
                        }
                        num = numBoxInt;
                    } else {
                        num = null;
                    }
                    Integer num2 = num;
                    EvaluationParameter evaluationParameter = new EvaluationParameter("param_" + UUID.randomUUID(), StringsKt.trim((CharSequence) this.$name).toString(), StringsKt.trim((CharSequence) this.$description).toString(), true, (num2 != null ? num2.intValue() : -1) + 1, 0.0f, 32, null);
                    this.label = 1;
                    Object objMo7117createParametergIAlus = ParametersViewModel.this.parameterRepository.mo7117createParametergIAlus(evaluationParameter, this);
                    if (objMo7117createParametergIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7117createParametergIAlus;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ParametersViewModel parametersViewModel = ParametersViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                MutableStateFlow mutableStateFlow = parametersViewModel._uiState;
                do {
                    value2 = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value2, ParametersUiState.copy$default((ParametersUiState) value2, null, false, null, "Parámetro creado", 7, null)));
            }
            ParametersViewModel parametersViewModel2 = ParametersViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow2 = parametersViewModel2._uiState;
                do {
                    value = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value, ParametersUiState.copy$default((ParametersUiState) value, null, false, thM7790exceptionOrNullimpl.getMessage(), null, 11, null)));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.ParametersViewModel$deleteParameter$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ParametersViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.parameters.ParametersViewModel$deleteParameter$1", f = "ParametersViewModel.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
    static final class C07831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $parameterId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07831(String str, Continuation<? super C07831> continuation) {
            super(2, continuation);
            this.$parameterId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ParametersViewModel.this.new C07831(this.$parameterId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM7796unboximpl;
            Object value;
            Object value2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objMo7118deleteParametergIAlus = ParametersViewModel.this.parameterRepository.mo7118deleteParametergIAlus(this.$parameterId, this);
                    if (objMo7118deleteParametergIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7118deleteParametergIAlus;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ParametersViewModel parametersViewModel = ParametersViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                MutableStateFlow mutableStateFlow = parametersViewModel._uiState;
                do {
                    value2 = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value2, ParametersUiState.copy$default((ParametersUiState) value2, null, false, null, "Parámetro eliminado", 7, null)));
            }
            ParametersViewModel parametersViewModel2 = ParametersViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow2 = parametersViewModel2._uiState;
                do {
                    value = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value, ParametersUiState.copy$default((ParametersUiState) value, null, false, thM7790exceptionOrNullimpl.getMessage(), null, 11, null)));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.ParametersViewModel$moveDown$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ParametersViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.parameters.ParametersViewModel$moveDown$1", f = "ParametersViewModel.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    static final class C07841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<EvaluationParameter> $reordered;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07841(List<EvaluationParameter> list, Continuation<? super C07841> continuation) {
            super(2, continuation);
            this.$reordered = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ParametersViewModel.this.new C07841(this.$reordered, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07841) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (ParametersViewModel.this.parameterRepository.mo7120reorderParametersgIAlus(this.$reordered, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.ParametersViewModel$moveUp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ParametersViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.parameters.ParametersViewModel$moveUp$1", f = "ParametersViewModel.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
    static final class C07851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<EvaluationParameter> $reordered;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07851(List<EvaluationParameter> list, Continuation<? super C07851> continuation) {
            super(2, continuation);
            this.$reordered = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ParametersViewModel.this.new C07851(this.$reordered, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07851) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (ParametersViewModel.this.parameterRepository.mo7120reorderParametersgIAlus(this.$reordered, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.ParametersViewModel$updateParameter$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ParametersViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.parameters.ParametersViewModel$updateParameter$1", f = "ParametersViewModel.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    static final class C07861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ EvaluationParameter $parameter;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07861(EvaluationParameter evaluationParameter, Continuation<? super C07861> continuation) {
            super(2, continuation);
            this.$parameter = evaluationParameter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ParametersViewModel.this.new C07861(this.$parameter, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM7796unboximpl;
            Object value;
            Object value2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objMo7121updateParametergIAlus = ParametersViewModel.this.parameterRepository.mo7121updateParametergIAlus(this.$parameter, this);
                    if (objMo7121updateParametergIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7121updateParametergIAlus;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ParametersViewModel parametersViewModel = ParametersViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                MutableStateFlow mutableStateFlow = parametersViewModel._uiState;
                do {
                    value2 = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value2, ParametersUiState.copy$default((ParametersUiState) value2, null, false, null, "Parámetro actualizado", 7, null)));
            }
            ParametersViewModel parametersViewModel2 = ParametersViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow2 = parametersViewModel2._uiState;
                do {
                    value = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value, ParametersUiState.copy$default((ParametersUiState) value, null, false, thM7790exceptionOrNullimpl.getMessage(), null, 11, null)));
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public ParametersViewModel(ParameterRepository parameterRepository) {
        Intrinsics.checkNotNullParameter(parameterRepository, "parameterRepository");
        this.parameterRepository = parameterRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new ParametersUiState(null, false, null, null, 15, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void clearMessages() {
        ParametersUiState value;
        MutableStateFlow<ParametersUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, ParametersUiState.copy$default(value, null, false, null, null, 3, null)));
    }

    public final void createParameter(String name, String description) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        if (StringsKt.isBlank(name)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07821(name, description, null), 3, null);
    }

    public final void deleteParameter(String parameterId) {
        Intrinsics.checkNotNullParameter(parameterId, "parameterId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07831(parameterId, null), 3, null);
    }

    public final StateFlow<ParametersUiState> getUiState() {
        return this.uiState;
    }

    public final void moveDown(EvaluationParameter parameter) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        List mutableList = CollectionsKt.toMutableList((Collection) this._uiState.getValue().getParameters());
        int i = 0;
        Iterator it = mutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(((EvaluationParameter) it.next()).getId(), parameter.getId())) {
                break;
            } else {
                i++;
            }
        }
        int i2 = i;
        if (i2 >= mutableList.size() - 1) {
            return;
        }
        EvaluationParameter evaluationParameter = (EvaluationParameter) mutableList.get(i2 + 1);
        mutableList.set(i2 + 1, mutableList.get(i2));
        mutableList.set(i2, evaluationParameter);
        List list = mutableList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(EvaluationParameter.copy$default((EvaluationParameter) obj, null, null, null, false, i3, 0.0f, 47, null));
            i3 = i4;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07841(arrayList, null), 3, null);
    }

    public final void moveUp(EvaluationParameter parameter) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        List mutableList = CollectionsKt.toMutableList((Collection) this._uiState.getValue().getParameters());
        int i = 0;
        Iterator it = mutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(((EvaluationParameter) it.next()).getId(), parameter.getId())) {
                break;
            } else {
                i++;
            }
        }
        int i2 = i;
        if (i2 <= 0) {
            return;
        }
        EvaluationParameter evaluationParameter = (EvaluationParameter) mutableList.get(i2 - 1);
        mutableList.set(i2 - 1, mutableList.get(i2));
        mutableList.set(i2, evaluationParameter);
        List list = mutableList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(EvaluationParameter.copy$default((EvaluationParameter) obj, null, null, null, false, i3, 0.0f, 47, null));
            i3 = i4;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07851(arrayList, null), 3, null);
    }

    public final void toggleActive(EvaluationParameter parameter) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        updateParameter(EvaluationParameter.copy$default(parameter, null, null, null, !parameter.isActive(), 0, 0.0f, 55, null));
    }

    public final void updateParameter(EvaluationParameter parameter) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07861(parameter, null), 3, null);
    }
}
