package com.foodrankchallenge.data.repository;

import androidx.autofill.HintConstants;
import com.foodrankchallenge.data.remote.model.MappersKt;
import com.foodrankchallenge.data.remote.model.ParameterDto;
import com.foodrankchallenge.domain.model.DefaultParameters;
import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.foodrankchallenge.domain.repository.ParameterRepository;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.WriteBatch;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.tasks.TasksKt;

/* JADX INFO: compiled from: ParameterRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bH\u0016J\u0014\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bH\u0016J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0016\u0010\u0014J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ$\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0096@¢\u0006\u0004\b!\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006#"}, d2 = {"Lcom/foodrankchallenge/data/repository/ParameterRepositoryImpl;", "Lcom/foodrankchallenge/domain/repository/ParameterRepository;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "<init>", "(Lcom/google/firebase/firestore/FirebaseFirestore;)V", "parametersCollection", "Lcom/google/firebase/firestore/CollectionReference;", "getParametersCollection", "()Lcom/google/firebase/firestore/CollectionReference;", "getActiveParameters", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "getAllParameters", "createParameter", "Lkotlin/Result;", "", "parameter", "createParameter-gIAlu-s", "(Lcom/foodrankchallenge/domain/model/EvaluationParameter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateParameter", "updateParameter-gIAlu-s", "deleteParameter", "parameterId", "", "deleteParameter-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reorderParameters", "parameters", "reorderParameters-gIAlu-s", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initializeDefaultsIfNeeded", "initializeDefaultsIfNeeded-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ParameterRepositoryImpl implements ParameterRepository {
    public static final int $stable = 8;
    private final FirebaseFirestore firestore;

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.ParameterRepositoryImpl$getActiveParameters$1, reason: invalid class name */
    /* JADX INFO: compiled from: ParameterRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.ParameterRepositoryImpl$getActiveParameters$1", f = "ParameterRepositoryImpl.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends EvaluationParameter>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:22:0x008e  */
        public static final void invokeSuspend$lambda$4(ProducerScope producerScope, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            List listEmptyList;
            List objects;
            if (firebaseFirestoreException != null) {
                List<EvaluationParameter> defaults = DefaultParameters.INSTANCE.getDefaults();
                ArrayList arrayList = new ArrayList();
                for (Object obj : defaults) {
                    if (((EvaluationParameter) obj).isActive()) {
                        arrayList.add(obj);
                    }
                }
                producerScope.mo9292trySendJP2dKIU(arrayList);
                return;
            }
            if (querySnapshot == null || (objects = querySnapshot.toObjects(ParameterDto.class)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                List<ParameterDto> list = objects;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (ParameterDto parameterDto : list) {
                    Intrinsics.checkNotNull(parameterDto);
                    arrayList2.add(MappersKt.toDomain(parameterDto));
                }
                listEmptyList = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.foodrankchallenge.data.repository.ParameterRepositoryImpl$getActiveParameters$1$invokeSuspend$lambda$4$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(((EvaluationParameter) t).getOrder()), Integer.valueOf(((EvaluationParameter) t2).getOrder()));
                    }
                });
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
            }
            producerScope.mo9292trySendJP2dKIU(listEmptyList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$5(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ParameterRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends EvaluationParameter>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<EvaluationParameter>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<EvaluationParameter>> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    List<EvaluationParameter> defaults = DefaultParameters.INSTANCE.getDefaults();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : defaults) {
                        if (((EvaluationParameter) obj2).isActive()) {
                            arrayList.add(obj2);
                        }
                    }
                    producerScope.mo9292trySendJP2dKIU(arrayList);
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = ParameterRepositoryImpl.this.getParametersCollection().whereEqualTo("isActive", Boxing.boxBoolean(true)).addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.ParameterRepositoryImpl$getActiveParameters$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj3, FirebaseFirestoreException firebaseFirestoreException) {
                            ParameterRepositoryImpl.AnonymousClass1.invokeSuspend$lambda$4(producerScope, (QuerySnapshot) obj3, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.ParameterRepositoryImpl$getActiveParameters$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ParameterRepositoryImpl.AnonymousClass1.invokeSuspend$lambda$5(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.ParameterRepositoryImpl$getAllParameters$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ParameterRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.ParameterRepositoryImpl$getAllParameters$1", f = "ParameterRepositoryImpl.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
    static final class C07611 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends EvaluationParameter>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07611(Continuation<? super C07611> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:16:0x0062  */
        public static final void invokeSuspend$lambda$2(ProducerScope producerScope, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            List listEmptyList;
            List objects;
            if (firebaseFirestoreException != null) {
                producerScope.mo9292trySendJP2dKIU(DefaultParameters.INSTANCE.getDefaults());
                return;
            }
            if (querySnapshot == null || (objects = querySnapshot.toObjects(ParameterDto.class)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                List<ParameterDto> list = objects;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (ParameterDto parameterDto : list) {
                    Intrinsics.checkNotNull(parameterDto);
                    arrayList.add(MappersKt.toDomain(parameterDto));
                }
                listEmptyList = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.foodrankchallenge.data.repository.ParameterRepositoryImpl$getAllParameters$1$invokeSuspend$lambda$2$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(((EvaluationParameter) t).getOrder()), Integer.valueOf(((EvaluationParameter) t2).getOrder()));
                    }
                });
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
            }
            if (!listEmptyList.isEmpty()) {
                producerScope.mo9292trySendJP2dKIU(listEmptyList);
            } else {
                producerScope.mo9292trySendJP2dKIU(DefaultParameters.INSTANCE.getDefaults());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07611 c07611 = ParameterRepositoryImpl.this.new C07611(continuation);
            c07611.L$0 = obj;
            return c07611;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends EvaluationParameter>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<EvaluationParameter>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<EvaluationParameter>> producerScope, Continuation<? super Unit> continuation) {
            return ((C07611) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    producerScope.mo9292trySendJP2dKIU(DefaultParameters.INSTANCE.getDefaults());
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = ParameterRepositoryImpl.this.getParametersCollection().addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.ParameterRepositoryImpl$getAllParameters$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            ParameterRepositoryImpl.C07611.invokeSuspend$lambda$2(producerScope, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.ParameterRepositoryImpl$getAllParameters$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ParameterRepositoryImpl.C07611.invokeSuspend$lambda$3(listenerRegistrationAddSnapshotListener);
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

    @Inject
    public ParameterRepositoryImpl(FirebaseFirestore firestore) {
        Intrinsics.checkNotNullParameter(firestore, "firestore");
        this.firestore = firestore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionReference getParametersCollection() {
        CollectionReference collectionReferenceCollection = this.firestore.collection("parameters");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.ParameterRepository
    /* JADX INFO: renamed from: createParameter-gIAlu-s, reason: not valid java name */
    public Object mo7117createParametergIAlus(EvaluationParameter evaluationParameter, Continuation<? super Result<Unit>> continuation) {
        ParameterRepositoryImpl$createParameter$1 parameterRepositoryImpl$createParameter$1;
        if (continuation instanceof ParameterRepositoryImpl$createParameter$1) {
            parameterRepositoryImpl$createParameter$1 = (ParameterRepositoryImpl$createParameter$1) continuation;
            if ((parameterRepositoryImpl$createParameter$1.label & Integer.MIN_VALUE) != 0) {
                parameterRepositoryImpl$createParameter$1.label -= Integer.MIN_VALUE;
            } else {
                parameterRepositoryImpl$createParameter$1 = new ParameterRepositoryImpl$createParameter$1(this, continuation);
            }
        } else {
            parameterRepositoryImpl$createParameter$1 = new ParameterRepositoryImpl$createParameter$1(this, continuation);
        }
        Object obj = parameterRepositoryImpl$createParameter$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (parameterRepositoryImpl$createParameter$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    ParameterRepositoryImpl parameterRepositoryImpl = this;
                    ParameterDto dto = MappersKt.toDto(evaluationParameter);
                    CollectionReference parametersCollection = parameterRepositoryImpl.getParametersCollection();
                    String id = evaluationParameter.getId();
                    if (id.length() == 0) {
                        id = parameterRepositoryImpl.getParametersCollection().document().getId();
                        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    }
                    Task<Void> task = parametersCollection.document(id).set(dto);
                    Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                    parameterRepositoryImpl$createParameter$1.label = 1;
                    if (TasksKt.await(task, parameterRepositoryImpl$createParameter$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Result.m7787constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.ParameterRepository
    /* JADX INFO: renamed from: deleteParameter-gIAlu-s, reason: not valid java name */
    public Object mo7118deleteParametergIAlus(String str, Continuation<? super Result<Unit>> continuation) {
        ParameterRepositoryImpl$deleteParameter$1 parameterRepositoryImpl$deleteParameter$1;
        if (continuation instanceof ParameterRepositoryImpl$deleteParameter$1) {
            parameterRepositoryImpl$deleteParameter$1 = (ParameterRepositoryImpl$deleteParameter$1) continuation;
            if ((parameterRepositoryImpl$deleteParameter$1.label & Integer.MIN_VALUE) != 0) {
                parameterRepositoryImpl$deleteParameter$1.label -= Integer.MIN_VALUE;
            } else {
                parameterRepositoryImpl$deleteParameter$1 = new ParameterRepositoryImpl$deleteParameter$1(this, continuation);
            }
        } else {
            parameterRepositoryImpl$deleteParameter$1 = new ParameterRepositoryImpl$deleteParameter$1(this, continuation);
        }
        Object obj = parameterRepositoryImpl$deleteParameter$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (parameterRepositoryImpl$deleteParameter$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<Void> taskDelete = getParametersCollection().document(str).delete();
                    Intrinsics.checkNotNullExpressionValue(taskDelete, "delete(...)");
                    parameterRepositoryImpl$deleteParameter$1.label = 1;
                    if (TasksKt.await(taskDelete, parameterRepositoryImpl$deleteParameter$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Result.m7787constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.foodrankchallenge.domain.repository.ParameterRepository
    public Flow<List<EvaluationParameter>> getActiveParameters() {
        return FlowKt.callbackFlow(new AnonymousClass1(null));
    }

    @Override // com.foodrankchallenge.domain.repository.ParameterRepository
    public Flow<List<EvaluationParameter>> getAllParameters() {
        return FlowKt.callbackFlow(new C07611(null));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0067 A[Catch: all -> 0x00c7, TryCatch #0 {all -> 0x00c7, blocks: (B:13:0x002d, B:33:0x00c0, B:16:0x0037, B:22:0x005f, B:24:0x0067, B:25:0x007f, B:27:0x0085, B:28:0x00a7, B:19:0x0040), top: B:38:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0085 A[Catch: all -> 0x00c7, LOOP:0: B:25:0x007f->B:27:0x0085, LOOP_END, TryCatch #0 {all -> 0x00c7, blocks: (B:13:0x002d, B:33:0x00c0, B:16:0x0037, B:22:0x005f, B:24:0x0067, B:25:0x007f, B:27:0x0085, B:28:0x00a7, B:19:0x0040), top: B:38:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.ParameterRepository
    /* JADX INFO: renamed from: initializeDefaultsIfNeeded-IoAF18A, reason: not valid java name */
    public Object mo7119initializeDefaultsIfNeededIoAF18A(Continuation<? super Result<Unit>> continuation) {
        ParameterRepositoryImpl$initializeDefaultsIfNeeded$1 parameterRepositoryImpl$initializeDefaultsIfNeeded$1;
        ParameterRepositoryImpl parameterRepositoryImpl;
        boolean z;
        Object objAwait;
        WriteBatch writeBatchBatch;
        Task<Void> taskCommit;
        if (continuation instanceof ParameterRepositoryImpl$initializeDefaultsIfNeeded$1) {
            parameterRepositoryImpl$initializeDefaultsIfNeeded$1 = (ParameterRepositoryImpl$initializeDefaultsIfNeeded$1) continuation;
            if ((parameterRepositoryImpl$initializeDefaultsIfNeeded$1.label & Integer.MIN_VALUE) != 0) {
                parameterRepositoryImpl$initializeDefaultsIfNeeded$1.label -= Integer.MIN_VALUE;
            } else {
                parameterRepositoryImpl$initializeDefaultsIfNeeded$1 = new ParameterRepositoryImpl$initializeDefaultsIfNeeded$1(this, continuation);
            }
        } else {
            parameterRepositoryImpl$initializeDefaultsIfNeeded$1 = new ParameterRepositoryImpl$initializeDefaultsIfNeeded$1(this, continuation);
        }
        Object obj = parameterRepositoryImpl$initializeDefaultsIfNeeded$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (parameterRepositoryImpl$initializeDefaultsIfNeeded$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    parameterRepositoryImpl = this;
                    z = false;
                    Task<QuerySnapshot> task = parameterRepositoryImpl.getParametersCollection().get();
                    Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                    parameterRepositoryImpl$initializeDefaultsIfNeeded$1.L$0 = parameterRepositoryImpl;
                    parameterRepositoryImpl$initializeDefaultsIfNeeded$1.label = 1;
                    objAwait = TasksKt.await(task, parameterRepositoryImpl$initializeDefaultsIfNeeded$1);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((QuerySnapshot) objAwait).isEmpty()) {
                        writeBatchBatch = parameterRepositoryImpl.firestore.batch();
                        Intrinsics.checkNotNullExpressionValue(writeBatchBatch, "batch(...)");
                        for (EvaluationParameter evaluationParameter : DefaultParameters.INSTANCE.getDefaults()) {
                            DocumentReference documentReferenceDocument = parameterRepositoryImpl.getParametersCollection().document(evaluationParameter.getId());
                            Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                            writeBatchBatch.set(documentReferenceDocument, MappersKt.toDto(evaluationParameter));
                        }
                        taskCommit = writeBatchBatch.commit();
                        Intrinsics.checkNotNullExpressionValue(taskCommit, "commit(...)");
                        parameterRepositoryImpl$initializeDefaultsIfNeeded$1.L$0 = null;
                        parameterRepositoryImpl$initializeDefaultsIfNeeded$1.label = 2;
                        if (TasksKt.await(taskCommit, parameterRepositoryImpl$initializeDefaultsIfNeeded$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Result.m7787constructorimpl(Unit.INSTANCE);
                case 1:
                    z = false;
                    parameterRepositoryImpl = (ParameterRepositoryImpl) parameterRepositoryImpl$initializeDefaultsIfNeeded$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    if (((QuerySnapshot) objAwait).isEmpty()) {
                        writeBatchBatch = parameterRepositoryImpl.firestore.batch();
                        Intrinsics.checkNotNullExpressionValue(writeBatchBatch, "batch(...)");
                        while (r8.hasNext()) {
                            DocumentReference documentReferenceDocument2 = parameterRepositoryImpl.getParametersCollection().document(evaluationParameter.getId());
                            Intrinsics.checkNotNullExpressionValue(documentReferenceDocument2, "document(...)");
                            writeBatchBatch.set(documentReferenceDocument2, MappersKt.toDto(evaluationParameter));
                        }
                        taskCommit = writeBatchBatch.commit();
                        Intrinsics.checkNotNullExpressionValue(taskCommit, "commit(...)");
                        parameterRepositoryImpl$initializeDefaultsIfNeeded$1.L$0 = null;
                        parameterRepositoryImpl$initializeDefaultsIfNeeded$1.label = 2;
                        if (TasksKt.await(taskCommit, parameterRepositoryImpl$initializeDefaultsIfNeeded$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Result.m7787constructorimpl(Unit.INSTANCE);
                case 2:
                    ResultKt.throwOnFailure(obj);
                    return Result.m7787constructorimpl(Unit.INSTANCE);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.foodrankchallenge.domain.repository.ParameterRepository
    /* JADX INFO: renamed from: reorderParameters-gIAlu-s, reason: not valid java name */
    public Object mo7120reorderParametersgIAlus(List<EvaluationParameter> list, Continuation<? super Result<Unit>> continuation) {
        ParameterRepositoryImpl$reorderParameters$1 parameterRepositoryImpl$reorderParameters$1;
        if (continuation instanceof ParameterRepositoryImpl$reorderParameters$1) {
            parameterRepositoryImpl$reorderParameters$1 = (ParameterRepositoryImpl$reorderParameters$1) continuation;
            if ((parameterRepositoryImpl$reorderParameters$1.label & Integer.MIN_VALUE) != 0) {
                parameterRepositoryImpl$reorderParameters$1.label -= Integer.MIN_VALUE;
            } else {
                parameterRepositoryImpl$reorderParameters$1 = new ParameterRepositoryImpl$reorderParameters$1(this, continuation);
            }
        } else {
            parameterRepositoryImpl$reorderParameters$1 = new ParameterRepositoryImpl$reorderParameters$1(this, continuation);
        }
        ParameterRepositoryImpl$reorderParameters$1 parameterRepositoryImpl$reorderParameters$2 = parameterRepositoryImpl$reorderParameters$1;
        Object obj = parameterRepositoryImpl$reorderParameters$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (parameterRepositoryImpl$reorderParameters$2.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        ParameterRepositoryImpl parameterRepositoryImpl = this;
                        WriteBatch writeBatchBatch = parameterRepositoryImpl.firestore.batch();
                        Intrinsics.checkNotNullExpressionValue(writeBatchBatch, "batch(...)");
                        int i = 0;
                        for (Object obj2 : list) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            DocumentReference documentReferenceDocument = parameterRepositoryImpl.getParametersCollection().document(((EvaluationParameter) obj2).getId());
                            Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                            Object obj3 = obj;
                            try {
                                writeBatchBatch.update(documentReferenceDocument, "order", Boxing.boxInt(i), new Object[0]);
                                i = i2;
                                obj = obj3;
                            } catch (Throwable th) {
                                th = th;
                                Result.Companion companion2 = Result.INSTANCE;
                                return Result.m7787constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        Task<Void> taskCommit = writeBatchBatch.commit();
                        Intrinsics.checkNotNullExpressionValue(taskCommit, "commit(...)");
                        parameterRepositoryImpl$reorderParameters$2.label = 1;
                        return TasksKt.await(taskCommit, parameterRepositoryImpl$reorderParameters$2) == coroutine_suspended ? coroutine_suspended : Result.m7787constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion3 = Result.INSTANCE;
                        return Result.m7787constructorimpl(ResultKt.createFailure(th));
                    }
                case 1:
                    ResultKt.throwOnFailure(obj);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.ParameterRepository
    /* JADX INFO: renamed from: updateParameter-gIAlu-s, reason: not valid java name */
    public Object mo7121updateParametergIAlus(EvaluationParameter evaluationParameter, Continuation<? super Result<Unit>> continuation) {
        ParameterRepositoryImpl$updateParameter$1 parameterRepositoryImpl$updateParameter$1;
        if (continuation instanceof ParameterRepositoryImpl$updateParameter$1) {
            parameterRepositoryImpl$updateParameter$1 = (ParameterRepositoryImpl$updateParameter$1) continuation;
            if ((parameterRepositoryImpl$updateParameter$1.label & Integer.MIN_VALUE) != 0) {
                parameterRepositoryImpl$updateParameter$1.label -= Integer.MIN_VALUE;
            } else {
                parameterRepositoryImpl$updateParameter$1 = new ParameterRepositoryImpl$updateParameter$1(this, continuation);
            }
        } else {
            parameterRepositoryImpl$updateParameter$1 = new ParameterRepositoryImpl$updateParameter$1(this, continuation);
        }
        Object obj = parameterRepositoryImpl$updateParameter$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (parameterRepositoryImpl$updateParameter$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<Void> taskUpdate = getParametersCollection().document(evaluationParameter.getId()).update(MapsKt.mapOf(TuplesKt.to(HintConstants.AUTOFILL_HINT_NAME, evaluationParameter.getName()), TuplesKt.to("description", evaluationParameter.getDescription()), TuplesKt.to("isActive", Boxing.boxBoolean(evaluationParameter.isActive())), TuplesKt.to("order", Boxing.boxInt(evaluationParameter.getOrder())), TuplesKt.to("weight", Boxing.boxFloat(evaluationParameter.getWeight()))));
                    Intrinsics.checkNotNullExpressionValue(taskUpdate, "update(...)");
                    parameterRepositoryImpl$updateParameter$1.label = 1;
                    if (TasksKt.await(taskUpdate, parameterRepositoryImpl$updateParameter$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Result.m7787constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }
}
