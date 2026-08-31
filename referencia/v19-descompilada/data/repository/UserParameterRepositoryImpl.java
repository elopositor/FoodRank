package com.foodrankchallenge.data.repository;

import com.foodrankchallenge.domain.model.UserParameterPreference;
import com.foodrankchallenge.domain.repository.UserParameterRepository;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.WriteBatch;
import java.util.ArrayList;
import java.util.Iterator;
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

/* JADX INFO: compiled from: UserParameterRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\b\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/foodrankchallenge/data/repository/UserParameterRepositoryImpl;", "Lcom/foodrankchallenge/domain/repository/UserParameterRepository;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "<init>", "(Lcom/google/firebase/firestore/FirebaseFirestore;)V", "prefsCol", "Lcom/google/firebase/firestore/CollectionReference;", "userId", "", "getPreferences", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/foodrankchallenge/domain/model/UserParameterPreference;", "savePreferences", "Lkotlin/Result;", "", "prefs", "savePreferences-0E7RQCE", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetToDefaults", "resetToDefaults-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UserParameterRepositoryImpl implements UserParameterRepository {
    public static final int $stable = 8;
    private final FirebaseFirestore firestore;

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.UserParameterRepositoryImpl$getPreferences$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserParameterRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/UserParameterPreference;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.UserParameterRepositoryImpl$getPreferences$1", f = "UserParameterRepositoryImpl.kt", i = {}, l = {24, 41}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends UserParameterPreference>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UserParameterRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, UserParameterRepositoryImpl userParameterRepositoryImpl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.this$0 = userParameterRepositoryImpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:55:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:58:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:82:0x00d8 A[SYNTHETIC] */
        public static final void invokeSuspend$lambda$3(ProducerScope producerScope, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List<DocumentSnapshot> documents;
            List<DocumentSnapshot> list;
            boolean z;
            List<DocumentSnapshot> list2;
            boolean z2;
            List<DocumentSnapshot> list3;
            Object objM7787constructorimpl;
            UserParameterPreference userParameterPreference;
            long jLongValue;
            if (firebaseFirestoreException != null) {
                producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                return;
            }
            if (querySnapshot == null || (documents = querySnapshot.getDocuments()) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<DocumentSnapshot> list4 = documents;
                boolean z3 = false;
                ArrayList arrayList = new ArrayList();
                List<DocumentSnapshot> list5 = list4;
                boolean z4 = false;
                List<DocumentSnapshot> list6 = list5;
                for (DocumentSnapshot documentSnapshot : list6) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        list = list4;
                        try {
                            String string = documentSnapshot.getString("parameterId");
                            if (string == null) {
                                try {
                                    string = documentSnapshot.getId();
                                    z = z3;
                                    try {
                                        Intrinsics.checkNotNullExpressionValue(string, "getId(...)");
                                    } catch (Throwable th) {
                                        th = th;
                                        list2 = list5;
                                        z2 = z4;
                                        list3 = list6;
                                        Result.Companion companion2 = Result.INSTANCE;
                                        objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                            objM7787constructorimpl = null;
                                        }
                                        userParameterPreference = (UserParameterPreference) objM7787constructorimpl;
                                        if (userParameterPreference != null) {
                                            arrayList.add(userParameterPreference);
                                        }
                                        z4 = z2;
                                        list4 = list;
                                        z3 = z;
                                        list5 = list2;
                                        list6 = list3;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    z = z3;
                                    list2 = list5;
                                    z2 = z4;
                                    list3 = list6;
                                }
                            } else {
                                z = z3;
                            }
                            try {
                                Boolean bool = documentSnapshot.getBoolean("isActive");
                                boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                                list2 = list5;
                                try {
                                    Long l = documentSnapshot.getLong("order");
                                    if (l != null) {
                                        try {
                                            jLongValue = l.longValue();
                                        } catch (Throwable th3) {
                                            th = th3;
                                            z2 = z4;
                                            list3 = list6;
                                            Result.Companion companion3 = Result.INSTANCE;
                                            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                            if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                                objM7787constructorimpl = null;
                                            }
                                            userParameterPreference = (UserParameterPreference) objM7787constructorimpl;
                                            if (userParameterPreference != null) {
                                                arrayList.add(userParameterPreference);
                                            }
                                            z4 = z2;
                                            list4 = list;
                                            z3 = z;
                                            list5 = list2;
                                            list6 = list3;
                                        }
                                    } else {
                                        jLongValue = 0;
                                    }
                                    z2 = z4;
                                    list3 = list6;
                                    try {
                                        objM7787constructorimpl = Result.m7787constructorimpl(new UserParameterPreference(string, zBooleanValue, (int) jLongValue));
                                    } catch (Throwable th4) {
                                        th = th4;
                                        Result.Companion companion4 = Result.INSTANCE;
                                        objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    z2 = z4;
                                    list3 = list6;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                list2 = list5;
                                z2 = z4;
                                list3 = list6;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            z = z3;
                            list2 = list5;
                            z2 = z4;
                            list3 = list6;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        list = list4;
                        z = z3;
                        list2 = list5;
                        z2 = z4;
                        list3 = list6;
                    }
                    if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                        objM7787constructorimpl = null;
                    }
                    userParameterPreference = (UserParameterPreference) objM7787constructorimpl;
                    if (userParameterPreference != null) {
                        arrayList.add(userParameterPreference);
                    }
                    z4 = z2;
                    list4 = list;
                    z3 = z;
                    list5 = list2;
                    list6 = list3;
                }
                arrayListEmptyList = arrayList;
            }
            producerScope.mo9292trySendJP2dKIU(arrayListEmptyList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$4(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$userId, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends UserParameterPreference>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<UserParameterPreference>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<UserParameterPreference>> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    if (this.$userId.length() == 0) {
                        producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                        this.label = 1;
                        if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.UserParameterRepositoryImpl$getPreferences$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        }, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = this.this$0.prefsCol(this.$userId).addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.UserParameterRepositoryImpl$getPreferences$1$$ExternalSyntheticLambda1
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            UserParameterRepositoryImpl.AnonymousClass1.invokeSuspend$lambda$3(producerScope, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 2;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.UserParameterRepositoryImpl$getPreferences$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UserParameterRepositoryImpl.AnonymousClass1.invokeSuspend$lambda$4(listenerRegistrationAddSnapshotListener);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Inject
    public UserParameterRepositoryImpl(FirebaseFirestore firestore) {
        Intrinsics.checkNotNullParameter(firestore, "firestore");
        this.firestore = firestore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionReference prefsCol(String userId) {
        CollectionReference collectionReferenceCollection = this.firestore.collection("users").document(userId).collection("parameterPrefs");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    @Override // com.foodrankchallenge.domain.repository.UserParameterRepository
    public Flow<List<UserParameterPreference>> getPreferences(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return FlowKt.callbackFlow(new AnonymousClass1(userId, this, null));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0091 A[Catch: all -> 0x00c2, LOOP:0: B:29:0x008b->B:31:0x0091, LOOP_END, TryCatch #0 {all -> 0x00c2, blocks: (B:13:0x002d, B:37:0x00bb, B:16:0x0037, B:28:0x0079, B:29:0x008b, B:31:0x0091, B:32:0x00a2, B:19:0x0041, B:24:0x0055), top: B:42:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.UserParameterRepository
    /* JADX INFO: renamed from: resetToDefaults-gIAlu-s, reason: not valid java name */
    public Object mo7128resetToDefaultsgIAlus(String str, Continuation<? super Result<Unit>> continuation) {
        UserParameterRepositoryImpl$resetToDefaults$1 userParameterRepositoryImpl$resetToDefaults$1;
        boolean z;
        Object objAwait;
        WriteBatch writeBatch;
        Iterator<T> it;
        Task<Void> taskCommit;
        if (continuation instanceof UserParameterRepositoryImpl$resetToDefaults$1) {
            userParameterRepositoryImpl$resetToDefaults$1 = (UserParameterRepositoryImpl$resetToDefaults$1) continuation;
            if ((userParameterRepositoryImpl$resetToDefaults$1.label & Integer.MIN_VALUE) != 0) {
                userParameterRepositoryImpl$resetToDefaults$1.label -= Integer.MIN_VALUE;
            } else {
                userParameterRepositoryImpl$resetToDefaults$1 = new UserParameterRepositoryImpl$resetToDefaults$1(this, continuation);
            }
        } else {
            userParameterRepositoryImpl$resetToDefaults$1 = new UserParameterRepositoryImpl$resetToDefaults$1(this, continuation);
        }
        Object obj = userParameterRepositoryImpl$resetToDefaults$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (userParameterRepositoryImpl$resetToDefaults$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    UserParameterRepositoryImpl userParameterRepositoryImpl = this;
                    z = false;
                    if (!(str.length() == 0)) {
                        WriteBatch writeBatchBatch = userParameterRepositoryImpl.firestore.batch();
                        Intrinsics.checkNotNullExpressionValue(writeBatchBatch, "batch(...)");
                        Task<QuerySnapshot> task = userParameterRepositoryImpl.prefsCol(str).get();
                        Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                        userParameterRepositoryImpl$resetToDefaults$1.L$0 = writeBatchBatch;
                        userParameterRepositoryImpl$resetToDefaults$1.label = 1;
                        objAwait = TasksKt.await(task, userParameterRepositoryImpl$resetToDefaults$1);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        writeBatch = writeBatchBatch;
                        List<DocumentSnapshot> documents = ((QuerySnapshot) objAwait).getDocuments();
                        Intrinsics.checkNotNullExpressionValue(documents, "getDocuments(...)");
                        it = documents.iterator();
                        while (it.hasNext()) {
                            writeBatch.delete(((DocumentSnapshot) it.next()).getReference());
                        }
                        taskCommit = writeBatch.commit();
                        Intrinsics.checkNotNullExpressionValue(taskCommit, "commit(...)");
                        userParameterRepositoryImpl$resetToDefaults$1.L$0 = null;
                        userParameterRepositoryImpl$resetToDefaults$1.label = 2;
                        if (TasksKt.await(taskCommit, userParameterRepositoryImpl$resetToDefaults$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Result.m7787constructorimpl(Unit.INSTANCE);
                case 1:
                    writeBatch = (WriteBatch) userParameterRepositoryImpl$resetToDefaults$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    z = false;
                    objAwait = obj;
                    List<DocumentSnapshot> documents2 = ((QuerySnapshot) objAwait).getDocuments();
                    Intrinsics.checkNotNullExpressionValue(documents2, "getDocuments(...)");
                    it = documents2.iterator();
                    while (it.hasNext()) {
                        writeBatch.delete(((DocumentSnapshot) it.next()).getReference());
                    }
                    taskCommit = writeBatch.commit();
                    Intrinsics.checkNotNullExpressionValue(taskCommit, "commit(...)");
                    userParameterRepositoryImpl$resetToDefaults$1.L$0 = null;
                    userParameterRepositoryImpl$resetToDefaults$1.label = 2;
                    if (TasksKt.await(taskCommit, userParameterRepositoryImpl$resetToDefaults$1) == coroutine_suspended) {
                        return coroutine_suspended;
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

    /* JADX WARN: Code duplicated, block: B:30:0x00af A[Catch: all -> 0x014c, LOOP:0: B:28:0x00a9->B:30:0x00af, LOOP_END, TryCatch #0 {all -> 0x014c, blocks: (B:13:0x0035, B:40:0x0145, B:16:0x004b, B:27:0x0097, B:28:0x00a9, B:30:0x00af, B:31:0x00c1, B:32:0x00ca, B:34:0x00d0, B:35:0x0126, B:19:0x005a, B:24:0x006e), top: B:45:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0 A[Catch: all -> 0x014c, LOOP:1: B:32:0x00ca->B:34:0x00d0, LOOP_END, TryCatch #0 {all -> 0x014c, blocks: (B:13:0x0035, B:40:0x0145, B:16:0x004b, B:27:0x0097, B:28:0x00a9, B:30:0x00af, B:31:0x00c1, B:32:0x00ca, B:34:0x00d0, B:35:0x0126, B:19:0x005a, B:24:0x006e), top: B:45:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0142 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0143  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.foodrankchallenge.domain.repository.UserParameterRepository
    /* JADX INFO: renamed from: savePreferences-0E7RQCE, reason: not valid java name */
    public Object mo7129savePreferences0E7RQCE(String str, List<UserParameterPreference> list, Continuation<? super Result<Unit>> continuation) {
        UserParameterRepositoryImpl$savePreferences$1 userParameterRepositoryImpl$savePreferences$1;
        List<UserParameterPreference> list2;
        String str2;
        UserParameterRepositoryImpl userParameterRepositoryImpl;
        boolean z;
        WriteBatch writeBatchBatch;
        Object objAwait;
        Iterator<T> it;
        Task<Void> taskCommit;
        if (continuation instanceof UserParameterRepositoryImpl$savePreferences$1) {
            userParameterRepositoryImpl$savePreferences$1 = (UserParameterRepositoryImpl$savePreferences$1) continuation;
            if ((userParameterRepositoryImpl$savePreferences$1.label & Integer.MIN_VALUE) != 0) {
                userParameterRepositoryImpl$savePreferences$1.label -= Integer.MIN_VALUE;
            } else {
                userParameterRepositoryImpl$savePreferences$1 = new UserParameterRepositoryImpl$savePreferences$1(this, continuation);
            }
        } else {
            userParameterRepositoryImpl$savePreferences$1 = new UserParameterRepositoryImpl$savePreferences$1(this, continuation);
        }
        UserParameterRepositoryImpl$savePreferences$1 userParameterRepositoryImpl$savePreferences$2 = userParameterRepositoryImpl$savePreferences$1;
        Object obj = userParameterRepositoryImpl$savePreferences$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (userParameterRepositoryImpl$savePreferences$2.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    list2 = list;
                    str2 = str;
                    Result.Companion companion = Result.INSTANCE;
                    userParameterRepositoryImpl = this;
                    z = false;
                    if (!(str2.length() == 0)) {
                        writeBatchBatch = userParameterRepositoryImpl.firestore.batch();
                        Intrinsics.checkNotNullExpressionValue(writeBatchBatch, "batch(...)");
                        Task<QuerySnapshot> task = userParameterRepositoryImpl.prefsCol(str2).get();
                        Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                        userParameterRepositoryImpl$savePreferences$2.L$0 = str2;
                        userParameterRepositoryImpl$savePreferences$2.L$1 = list2;
                        userParameterRepositoryImpl$savePreferences$2.L$2 = userParameterRepositoryImpl;
                        userParameterRepositoryImpl$savePreferences$2.L$3 = writeBatchBatch;
                        userParameterRepositoryImpl$savePreferences$2.label = 1;
                        objAwait = TasksKt.await(task, userParameterRepositoryImpl$savePreferences$2);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        List<DocumentSnapshot> documents = ((QuerySnapshot) objAwait).getDocuments();
                        Intrinsics.checkNotNullExpressionValue(documents, "getDocuments(...)");
                        it = documents.iterator();
                        while (it.hasNext()) {
                            writeBatchBatch.delete(((DocumentSnapshot) it.next()).getReference());
                        }
                        for (UserParameterPreference userParameterPreference : list2) {
                            writeBatchBatch.set(userParameterRepositoryImpl.prefsCol(str2).document(userParameterPreference.getParameterId()), MapsKt.mapOf(TuplesKt.to("parameterId", userParameterPreference.getParameterId()), TuplesKt.to("isActive", Boxing.boxBoolean(userParameterPreference.isActive())), TuplesKt.to("order", Boxing.boxInt(userParameterPreference.getOrder()))));
                        }
                        taskCommit = writeBatchBatch.commit();
                        Intrinsics.checkNotNullExpressionValue(taskCommit, "commit(...)");
                        userParameterRepositoryImpl$savePreferences$2.L$0 = null;
                        userParameterRepositoryImpl$savePreferences$2.L$1 = null;
                        userParameterRepositoryImpl$savePreferences$2.L$2 = null;
                        userParameterRepositoryImpl$savePreferences$2.L$3 = null;
                        userParameterRepositoryImpl$savePreferences$2.label = 2;
                        if (TasksKt.await(taskCommit, userParameterRepositoryImpl$savePreferences$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Result.m7787constructorimpl(Unit.INSTANCE);
                case 1:
                    z = false;
                    writeBatchBatch = (WriteBatch) userParameterRepositoryImpl$savePreferences$2.L$3;
                    userParameterRepositoryImpl = (UserParameterRepositoryImpl) userParameterRepositoryImpl$savePreferences$2.L$2;
                    list2 = (List) userParameterRepositoryImpl$savePreferences$2.L$1;
                    str2 = (String) userParameterRepositoryImpl$savePreferences$2.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    List<DocumentSnapshot> documents2 = ((QuerySnapshot) objAwait).getDocuments();
                    Intrinsics.checkNotNullExpressionValue(documents2, "getDocuments(...)");
                    it = documents2.iterator();
                    while (it.hasNext()) {
                        writeBatchBatch.delete(((DocumentSnapshot) it.next()).getReference());
                    }
                    while (r12.hasNext()) {
                        writeBatchBatch.set(userParameterRepositoryImpl.prefsCol(str2).document(userParameterPreference.getParameterId()), MapsKt.mapOf(TuplesKt.to("parameterId", userParameterPreference.getParameterId()), TuplesKt.to("isActive", Boxing.boxBoolean(userParameterPreference.isActive())), TuplesKt.to("order", Boxing.boxInt(userParameterPreference.getOrder()))));
                    }
                    taskCommit = writeBatchBatch.commit();
                    Intrinsics.checkNotNullExpressionValue(taskCommit, "commit(...)");
                    userParameterRepositoryImpl$savePreferences$2.L$0 = null;
                    userParameterRepositoryImpl$savePreferences$2.L$1 = null;
                    userParameterRepositoryImpl$savePreferences$2.L$2 = null;
                    userParameterRepositoryImpl$savePreferences$2.L$3 = null;
                    userParameterRepositoryImpl$savePreferences$2.label = 2;
                    if (TasksKt.await(taskCommit, userParameterRepositoryImpl$savePreferences$2) == coroutine_suspended) {
                        return coroutine_suspended;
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
}
