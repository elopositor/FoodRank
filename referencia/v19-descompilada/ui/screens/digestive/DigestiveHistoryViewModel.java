package com.foodrankchallenge.ui.screens.digestive;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.model.BowelMovementRecord;
import com.foodrankchallenge.domain.model.DigestiveSymptomRecord;
import com.foodrankchallenge.domain.model.GasRecord;
import com.foodrankchallenge.domain.repository.DigestiveRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DigestiveHistoryViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/foodrankchallenge/ui/screens/digestive/DigestiveHistoryViewModel;", "Landroidx/lifecycle/ViewModel;", "digestiveRepository", "Lcom/foodrankchallenge/domain/repository/DigestiveRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/DigestiveRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/digestive/DigestiveHistoryUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "userId", "", "deleteSymptom", "", "id", "deleteBowel", "deleteGas", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigestiveHistoryViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<DigestiveHistoryUiState> _uiState;
    private final DigestiveRepository digestiveRepository;
    private final StateFlow<DigestiveHistoryUiState> uiState;
    private final String userId;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: DigestiveHistoryViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryViewModel$1", f = "DigestiveHistoryViewModel.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryViewModel$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DigestiveHistoryViewModel.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002H\n"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "", "Lcom/foodrankchallenge/domain/model/DigestiveSymptomRecord;", "Lcom/foodrankchallenge/domain/model/BowelMovementRecord;", "Lcom/foodrankchallenge/domain/model/GasRecord;", "s", "b", "g"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryViewModel$1$1", f = "DigestiveHistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01621 extends SuspendLambda implements Function4<List<? extends DigestiveSymptomRecord>, List<? extends BowelMovementRecord>, List<? extends GasRecord>, Continuation<? super Triple<? extends List<? extends DigestiveSymptomRecord>, ? extends List<? extends BowelMovementRecord>, ? extends List<? extends GasRecord>>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            /* synthetic */ Object L$2;
            int label;

            C01621(Continuation<? super C01621> continuation) {
                super(4, continuation);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Object invoke(List<? extends DigestiveSymptomRecord> list, List<? extends BowelMovementRecord> list2, List<? extends GasRecord> list3, Continuation<? super Triple<? extends List<? extends DigestiveSymptomRecord>, ? extends List<? extends BowelMovementRecord>, ? extends List<? extends GasRecord>>> continuation) {
                return invoke2((List<DigestiveSymptomRecord>) list, (List<BowelMovementRecord>) list2, (List<GasRecord>) list3, (Continuation<? super Triple<? extends List<DigestiveSymptomRecord>, ? extends List<BowelMovementRecord>, ? extends List<GasRecord>>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(List<DigestiveSymptomRecord> list, List<BowelMovementRecord> list2, List<GasRecord> list3, Continuation<? super Triple<? extends List<DigestiveSymptomRecord>, ? extends List<BowelMovementRecord>, ? extends List<GasRecord>>> continuation) {
                C01621 c01621 = new C01621(continuation);
                c01621.L$0 = list;
                c01621.L$1 = list2;
                c01621.L$2 = list3;
                return c01621.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return new Triple((List) this.L$0, (List) this.L$1, (List) this.L$2);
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
            return DigestiveHistoryViewModel.this.new AnonymousClass1(continuation);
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
                    Flow flowCombine = FlowKt.combine(DigestiveHistoryViewModel.this.digestiveRepository.getSymptomsFlow(DigestiveHistoryViewModel.this.userId), DigestiveHistoryViewModel.this.digestiveRepository.getBowelMovementsFlow(DigestiveHistoryViewModel.this.userId), DigestiveHistoryViewModel.this.digestiveRepository.getGasRecordsFlow(DigestiveHistoryViewModel.this.userId), new C01621(null));
                    final DigestiveHistoryViewModel digestiveHistoryViewModel = DigestiveHistoryViewModel.this;
                    this.label = 1;
                    if (flowCombine.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryViewModel.1.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((Triple<? extends List<DigestiveSymptomRecord>, ? extends List<BowelMovementRecord>, ? extends List<GasRecord>>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(Triple<? extends List<DigestiveSymptomRecord>, ? extends List<BowelMovementRecord>, ? extends List<GasRecord>> triple, Continuation<? super Unit> continuation) {
                            Object value;
                            List<DigestiveSymptomRecord> listComponent1 = triple.component1();
                            List<BowelMovementRecord> listComponent2 = triple.component2();
                            List<GasRecord> listComponent3 = triple.component3();
                            MutableStateFlow mutableStateFlow = digestiveHistoryViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value, ((DigestiveHistoryUiState) value).copy(listComponent1, listComponent2, listComponent3, false)));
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryViewModel$deleteBowel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DigestiveHistoryViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryViewModel$deleteBowel$1", f = "DigestiveHistoryViewModel.kt", i = {}, l = {FirestoreIndexValueWriter.INDEX_TYPE_MAP}, m = "invokeSuspend", n = {}, s = {})
    static final class C07671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07671(String str, Continuation<? super C07671> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DigestiveHistoryViewModel.this.new C07671(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DigestiveHistoryViewModel.this.digestiveRepository.mo7085deleteBowelMovement0E7RQCE(DigestiveHistoryViewModel.this.userId, this.$id, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryViewModel$deleteGas$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DigestiveHistoryViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryViewModel$deleteGas$1", f = "DigestiveHistoryViewModel.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    static final class C07681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07681(String str, Continuation<? super C07681> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DigestiveHistoryViewModel.this.new C07681(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DigestiveHistoryViewModel.this.digestiveRepository.mo7087deleteGasRecord0E7RQCE(DigestiveHistoryViewModel.this.userId, this.$id, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryViewModel$deleteSymptom$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DigestiveHistoryViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.digestive.DigestiveHistoryViewModel$deleteSymptom$1", f = "DigestiveHistoryViewModel.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    static final class C07691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07691(String str, Continuation<? super C07691> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DigestiveHistoryViewModel.this.new C07691(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DigestiveHistoryViewModel.this.digestiveRepository.mo7088deleteSymptom0E7RQCE(DigestiveHistoryViewModel.this.userId, this.$id, this) == coroutine_suspended) {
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
    public DigestiveHistoryViewModel(DigestiveRepository digestiveRepository, UserRepository userRepository) {
        DigestiveHistoryUiState value;
        Intrinsics.checkNotNullParameter(digestiveRepository, "digestiveRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.digestiveRepository = digestiveRepository;
        this.userRepository = userRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new DigestiveHistoryUiState(null, null, null, false, 15, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        String currentUserId = this.userRepository.getCurrentUserId();
        this.userId = currentUserId == null ? "" : currentUserId;
        if (this.userId.length() > 0) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
            return;
        }
        MutableStateFlow<DigestiveHistoryUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, DigestiveHistoryUiState.copy$default(value, null, null, null, false, 7, null)));
    }

    public final void deleteBowel(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (this.userId.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07671(id, null), 3, null);
    }

    public final void deleteGas(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (this.userId.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07681(id, null), 3, null);
    }

    public final void deleteSymptom(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (this.userId.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07691(id, null), 3, null);
    }

    public final StateFlow<DigestiveHistoryUiState> getUiState() {
        return this.uiState;
    }
}
