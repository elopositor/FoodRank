package com.foodrankchallenge.ui.screens.parameters;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.foodrankchallenge.domain.model.ParameterMergerKt;
import com.foodrankchallenge.domain.model.UserParameterPreference;
import com.foodrankchallenge.domain.repository.ParameterRepository;
import com.foodrankchallenge.domain.repository.UserParameterRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: UserParametersViewModel.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012J\u0006\u0010\u0018\u001a\u00020\u0014J\u0006\u0010\u0019\u001a\u00020\u0014J\u0006\u0010\u001a\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/foodrankchallenge/ui/screens/parameters/UserParametersViewModel;", "Landroidx/lifecycle/ViewModel;", "parameterRepository", "Lcom/foodrankchallenge/domain/repository/ParameterRepository;", "userParameterRepository", "Lcom/foodrankchallenge/domain/repository/UserParameterRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/ParameterRepository;Lcom/foodrankchallenge/domain/repository/UserParameterRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/parameters/UserParametersUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "userId", "", "toggleActive", "", "parameterId", "moveUp", "moveDown", "saveChanges", "resetToDefaults", "clearMessages", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UserParametersViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<UserParametersUiState> _uiState;
    private final ParameterRepository parameterRepository;
    private final StateFlow<UserParametersUiState> uiState;
    private final String userId;
    private final UserParameterRepository userParameterRepository;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.UserParametersViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserParametersViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.parameters.UserParametersViewModel$1", f = "UserParametersViewModel.kt", i = {}, l = {FirestoreIndexValueWriter.INDEX_TYPE_VECTOR}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.UserParametersViewModel$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: UserParametersViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "globalParams", "userPrefs", "Lcom/foodrankchallenge/domain/model/UserParameterPreference;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.foodrankchallenge.ui.screens.parameters.UserParametersViewModel$1$1", f = "UserParametersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01761 extends SuspendLambda implements Function3<List<? extends EvaluationParameter>, List<? extends UserParameterPreference>, Continuation<? super List<? extends EvaluationParameter>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            C01761(Continuation<? super C01761> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(List<? extends EvaluationParameter> list, List<? extends UserParameterPreference> list2, Continuation<? super List<? extends EvaluationParameter>> continuation) {
                return invoke2((List<EvaluationParameter>) list, (List<UserParameterPreference>) list2, (Continuation<? super List<EvaluationParameter>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(List<EvaluationParameter> list, List<UserParameterPreference> list2, Continuation<? super List<EvaluationParameter>> continuation) {
                C01761 c01761 = new C01761(continuation);
                c01761.L$0 = list;
                c01761.L$1 = list2;
                return c01761.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return ParameterMergerKt.mergeWithUserPreferences((List) this.L$0, (List) this.L$1);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.UserParametersViewModel$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: UserParametersViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "e", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.foodrankchallenge.ui.screens.parameters.UserParametersViewModel$1$2", f = "UserParametersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends EvaluationParameter>>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ UserParametersViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(UserParametersViewModel userParametersViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.this$0 = userParametersViewModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends EvaluationParameter>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<EvaluationParameter>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<EvaluationParameter>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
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
                        } while (!mutableStateFlow.compareAndSet(value, UserParametersUiState.copy$default((UserParametersUiState) value, null, false, false, false, th.getMessage(), null, 43, null)));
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
            return UserParametersViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Flow flowM9328catch = FlowKt.m9328catch(FlowKt.combine(UserParametersViewModel.this.parameterRepository.getAllParameters(), UserParametersViewModel.this.userParameterRepository.getPreferences(UserParametersViewModel.this.userId), new C01761(null)), new AnonymousClass2(UserParametersViewModel.this, null));
                    final UserParametersViewModel userParametersViewModel = UserParametersViewModel.this;
                    this.label = 1;
                    if (flowM9328catch.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.parameters.UserParametersViewModel.1.3
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((List<EvaluationParameter>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(List<EvaluationParameter> list, Continuation<? super Unit> continuation) {
                            Object value;
                            Object value2;
                            if (((UserParametersUiState) userParametersViewModel._uiState.getValue()).getHasUnsavedChanges()) {
                                MutableStateFlow mutableStateFlow = userParametersViewModel._uiState;
                                do {
                                    value = mutableStateFlow.getValue();
                                } while (!mutableStateFlow.compareAndSet(value, UserParametersUiState.copy$default((UserParametersUiState) value, null, false, false, false, null, null, 59, null)));
                            } else {
                                MutableStateFlow mutableStateFlow2 = userParametersViewModel._uiState;
                                do {
                                    value2 = mutableStateFlow2.getValue();
                                } while (!mutableStateFlow2.compareAndSet(value2, UserParametersUiState.copy$default((UserParametersUiState) value2, list, false, false, false, null, null, 58, null)));
                            }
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.UserParametersViewModel$resetToDefaults$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserParametersViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.parameters.UserParametersViewModel$resetToDefaults$1", f = "UserParametersViewModel.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
    static final class C07871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C07871(Continuation<? super C07871> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserParametersViewModel.this.new C07871(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objM7796unboximpl;
            Object value2;
            Object value3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = UserParametersViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value, UserParametersUiState.copy$default((UserParametersUiState) value, null, false, false, true, null, null, 39, null)));
                    this.label = 1;
                    Object objMo7128resetToDefaultsgIAlus = UserParametersViewModel.this.userParameterRepository.mo7128resetToDefaultsgIAlus(UserParametersViewModel.this.userId, this);
                    if (objMo7128resetToDefaultsgIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7128resetToDefaultsgIAlus;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            UserParametersViewModel userParametersViewModel = UserParametersViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                MutableStateFlow mutableStateFlow2 = userParametersViewModel._uiState;
                do {
                    value3 = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value3, UserParametersUiState.copy$default((UserParametersUiState) value3, null, false, false, false, null, "Restaurado al orden por defecto", 21, null)));
            }
            UserParametersViewModel userParametersViewModel2 = UserParametersViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow3 = userParametersViewModel2._uiState;
                do {
                    value2 = mutableStateFlow3.getValue();
                } while (!mutableStateFlow3.compareAndSet(value2, UserParametersUiState.copy$default((UserParametersUiState) value2, null, false, false, false, thM7790exceptionOrNullimpl.getMessage(), null, 39, null)));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.parameters.UserParametersViewModel$saveChanges$2, reason: invalid class name */
    /* JADX INFO: compiled from: UserParametersViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.parameters.UserParametersViewModel$saveChanges$2", f = "UserParametersViewModel.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<UserParameterPreference> $prefs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<UserParameterPreference> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$prefs = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserParametersViewModel.this.new AnonymousClass2(this.$prefs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objM7796unboximpl;
            Object value2;
            Object value3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = UserParametersViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value, UserParametersUiState.copy$default((UserParametersUiState) value, null, false, false, true, null, null, 39, null)));
                    this.label = 1;
                    Object objMo7129savePreferences0E7RQCE = UserParametersViewModel.this.userParameterRepository.mo7129savePreferences0E7RQCE(UserParametersViewModel.this.userId, this.$prefs, this);
                    if (objMo7129savePreferences0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7129savePreferences0E7RQCE;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            UserParametersViewModel userParametersViewModel = UserParametersViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                MutableStateFlow mutableStateFlow2 = userParametersViewModel._uiState;
                do {
                    value3 = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value3, UserParametersUiState.copy$default((UserParametersUiState) value3, null, false, false, false, null, "Preferencias guardadas", 21, null)));
            }
            UserParametersViewModel userParametersViewModel2 = UserParametersViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow3 = userParametersViewModel2._uiState;
                do {
                    value2 = mutableStateFlow3.getValue();
                } while (!mutableStateFlow3.compareAndSet(value2, UserParametersUiState.copy$default((UserParametersUiState) value2, null, false, false, false, thM7790exceptionOrNullimpl.getMessage(), null, 39, null)));
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public UserParametersViewModel(ParameterRepository parameterRepository, UserParameterRepository userParameterRepository, UserRepository userRepository) {
        Intrinsics.checkNotNullParameter(parameterRepository, "parameterRepository");
        Intrinsics.checkNotNullParameter(userParameterRepository, "userParameterRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.parameterRepository = parameterRepository;
        this.userParameterRepository = userParameterRepository;
        this.userRepository = userRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new UserParametersUiState(null, false, false, false, null, null, 63, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        String currentUserId = this.userRepository.getCurrentUserId();
        this.userId = currentUserId == null ? "" : currentUserId;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void clearMessages() {
        UserParametersUiState value;
        MutableStateFlow<UserParametersUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, UserParametersUiState.copy$default(value, null, false, false, false, null, null, 15, null)));
    }

    public final StateFlow<UserParametersUiState> getUiState() {
        return this.uiState;
    }

    public final void moveDown(String parameterId) {
        String parameterId2 = parameterId;
        Intrinsics.checkNotNullParameter(parameterId2, "parameterId");
        MutableStateFlow<UserParametersUiState> mutableStateFlow = this._uiState;
        while (true) {
            UserParametersUiState value = mutableStateFlow.getValue();
            UserParametersUiState userParametersUiStateCopy$default = value;
            List mutableList = CollectionsKt.toMutableList((Collection) userParametersUiStateCopy$default.getParameters());
            int i = 0;
            Iterator it = mutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(((EvaluationParameter) it.next()).getId(), parameterId2)) {
                    break;
                } else {
                    i++;
                }
            }
            int i2 = i;
            if (i2 < mutableList.size() - 1) {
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
                userParametersUiStateCopy$default = UserParametersUiState.copy$default(userParametersUiStateCopy$default, arrayList, true, false, false, null, null, 60, null);
            }
            if (mutableStateFlow.compareAndSet(value, userParametersUiStateCopy$default)) {
                return;
            } else {
                parameterId2 = parameterId;
            }
        }
    }

    public final void moveUp(String parameterId) {
        String parameterId2 = parameterId;
        Intrinsics.checkNotNullParameter(parameterId2, "parameterId");
        MutableStateFlow<UserParametersUiState> mutableStateFlow = this._uiState;
        while (true) {
            UserParametersUiState value = mutableStateFlow.getValue();
            UserParametersUiState userParametersUiStateCopy$default = value;
            List mutableList = CollectionsKt.toMutableList((Collection) userParametersUiStateCopy$default.getParameters());
            int i = 0;
            Iterator it = mutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(((EvaluationParameter) it.next()).getId(), parameterId2)) {
                    break;
                } else {
                    i++;
                }
            }
            int i2 = i;
            if (i2 > 0) {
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
                userParametersUiStateCopy$default = UserParametersUiState.copy$default(userParametersUiStateCopy$default, arrayList, true, false, false, null, null, 60, null);
            }
            if (mutableStateFlow.compareAndSet(value, userParametersUiStateCopy$default)) {
                return;
            } else {
                parameterId2 = parameterId;
            }
        }
    }

    public final void resetToDefaults() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07871(null), 3, null);
    }

    public final void saveChanges() {
        UserParametersUiState value;
        if (this._uiState.getValue().getAllInactive()) {
            MutableStateFlow<UserParametersUiState> mutableStateFlow = this._uiState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, UserParametersUiState.copy$default(value, null, false, false, false, "Debes tener al menos un parámetro activo", null, 47, null)));
            return;
        }
        List<EvaluationParameter> parameters = this._uiState.getValue().getParameters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(parameters, 10));
        int i = 0;
        for (Object obj : parameters) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            EvaluationParameter evaluationParameter = (EvaluationParameter) obj;
            arrayList.add(new UserParameterPreference(evaluationParameter.getId(), evaluationParameter.isActive(), i));
            i = i2;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(arrayList, null), 3, null);
    }

    public final void toggleActive(String parameterId) {
        UserParametersUiState value;
        UserParametersUiState userParametersUiState;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(parameterId, "parameterId");
        MutableStateFlow<UserParametersUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            userParametersUiState = value;
            List<EvaluationParameter> parameters = userParametersUiState.getParameters();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(parameters, 10));
            for (EvaluationParameter evaluationParameterCopy$default : parameters) {
                if (Intrinsics.areEqual(evaluationParameterCopy$default.getId(), parameterId)) {
                    evaluationParameterCopy$default = EvaluationParameter.copy$default(evaluationParameterCopy$default, null, null, null, !evaluationParameterCopy$default.isActive(), 0, 0.0f, 55, null);
                }
                arrayList.add(evaluationParameterCopy$default);
            }
        } while (!mutableStateFlow.compareAndSet(value, UserParametersUiState.copy$default(userParametersUiState, arrayList, true, false, false, null, null, 60, null)));
    }
}
