package com.foodrankchallenge.data.repository;

import com.foodrankchallenge.data.notification.NotificationReceiver;
import com.foodrankchallenge.domain.model.BodyEntry;
import com.foodrankchallenge.domain.model.WellnessEntry;
import com.foodrankchallenge.domain.repository.WellnessRepository;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import java.util.ArrayList;
import java.util.Date;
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

/* JADX INFO: compiled from: WellnessRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00180\u00172\u0006\u0010\b\u001a\u00020\tH\u0016J&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u001e\u0010\u0015J\u001c\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00180\u00172\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/foodrankchallenge/data/repository/WellnessRepositoryImpl;", "Lcom/foodrankchallenge/domain/repository/WellnessRepository;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "<init>", "(Lcom/google/firebase/firestore/FirebaseFirestore;)V", "wellnessCol", "Lcom/google/firebase/firestore/CollectionReference;", "userId", "", "bodyCol", "saveWellnessEntry", "Lkotlin/Result;", "", "entry", "Lcom/foodrankchallenge/domain/model/WellnessEntry;", "saveWellnessEntry-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/WellnessEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTodayWellness", "date", "getTodayWellness-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWellnessHistory", "Lkotlinx/coroutines/flow/Flow;", "", "saveBodyEntry", "Lcom/foodrankchallenge/domain/model/BodyEntry;", "saveBodyEntry-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/BodyEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTodayBody", "getTodayBody-0E7RQCE", "getBodyHistory", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WellnessRepositoryImpl implements WellnessRepository {
    public static final int $stable = 8;
    private final FirebaseFirestore firestore;

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.WellnessRepositoryImpl$getBodyHistory$1, reason: invalid class name */
    /* JADX INFO: compiled from: WellnessRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/BodyEntry;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.WellnessRepositoryImpl$getBodyHistory$1", f = "WellnessRepositoryImpl.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends BodyEntry>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:108:0x01bc  */
        /* JADX WARN: Code duplicated, block: B:109:0x01be  */
        /* JADX WARN: Code duplicated, block: B:112:0x01c3  */
        /* JADX WARN: Code duplicated, block: B:142:0x01c8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:69:0x011a A[Catch: all -> 0x017b, TryCatch #8 {all -> 0x017b, blocks: (B:67:0x0116, B:69:0x011a, B:72:0x0120, B:74:0x0129, B:76:0x0131), top: B:134:0x0116 }] */
        /* JADX WARN: Code duplicated, block: B:70:0x011d  */
        /* JADX WARN: Code duplicated, block: B:72:0x0120 A[Catch: all -> 0x017b, TryCatch #8 {all -> 0x017b, blocks: (B:67:0x0116, B:69:0x011a, B:72:0x0120, B:74:0x0129, B:76:0x0131), top: B:134:0x0116 }] */
        /* JADX WARN: Code duplicated, block: B:73:0x0127  */
        /* JADX WARN: Code duplicated, block: B:76:0x0131 A[Catch: all -> 0x017b, TRY_LEAVE, TryCatch #8 {all -> 0x017b, blocks: (B:67:0x0116, B:69:0x011a, B:72:0x0120, B:74:0x0129, B:76:0x0131), top: B:134:0x0116 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x0136  */
        /* JADX WARN: Code duplicated, block: B:82:0x0144  */
        /* JADX WARN: Code duplicated, block: B:83:0x0147  */
        /* JADX WARN: Code duplicated, block: B:88:0x0157 A[Catch: all -> 0x0179, TryCatch #6 {all -> 0x0179, blocks: (B:80:0x013c, B:84:0x0149, B:86:0x0151, B:89:0x015c, B:88:0x0157), top: B:130:0x013c }] */
        public static final void invokeSuspend$lambda$2(ProducerScope producerScope, String str, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List<DocumentSnapshot> documents;
            List<DocumentSnapshot> list;
            boolean z;
            boolean z2;
            Iterator it;
            Object objM7787constructorimpl;
            Object obj;
            BodyEntry bodyEntry;
            double dDoubleValue;
            double dDoubleValue2;
            boolean zBooleanValue;
            Object obj2;
            List list2;
            List listEmptyList;
            Long l;
            long jLongValue;
            String string;
            String str2;
            Timestamp timestamp;
            Date date;
            if (firebaseFirestoreException != null) {
                producerScope.close(firebaseFirestoreException);
                return;
            }
            if (querySnapshot == null || (documents = querySnapshot.getDocuments()) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<DocumentSnapshot> list3 = documents;
                boolean z3 = false;
                ArrayList arrayList = new ArrayList();
                List<DocumentSnapshot> list4 = list3;
                boolean z4 = false;
                List<DocumentSnapshot> list5 = list4;
                boolean z5 = false;
                Iterator it2 = list5.iterator();
                while (it2.hasNext()) {
                    DocumentSnapshot documentSnapshot = (DocumentSnapshot) it2.next();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        String id = documentSnapshot.getId();
                        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                        String string2 = documentSnapshot.getString("date");
                        String str3 = string2 == null ? "" : string2;
                        Double d = documentSnapshot.getDouble("weight");
                        if (d != null) {
                            try {
                                dDoubleValue = d.doubleValue();
                            } catch (Throwable th) {
                                th = th;
                                list3 = list3;
                                z3 = z3;
                                list = list4;
                                z = z4;
                                list5 = list5;
                                z2 = z5;
                                it = it2;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                    obj = null;
                                } else {
                                    obj = objM7787constructorimpl;
                                }
                                bodyEntry = (BodyEntry) obj;
                                if (bodyEntry != null) {
                                    arrayList.add(bodyEntry);
                                }
                                it2 = it;
                                list3 = list3;
                                z3 = z3;
                                z4 = z;
                                list5 = list5;
                                z5 = z2;
                                list4 = list;
                            }
                        } else {
                            dDoubleValue = 0.0d;
                        }
                        float f = (float) dDoubleValue;
                        try {
                            Double d2 = documentSnapshot.getDouble("waist");
                            if (d2 != null) {
                                try {
                                    dDoubleValue2 = d2.doubleValue();
                                } catch (Throwable th2) {
                                    th = th2;
                                    list = list4;
                                    z = z4;
                                    list5 = list5;
                                    z2 = z5;
                                    it = it2;
                                    Result.Companion companion3 = Result.INSTANCE;
                                    objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                    if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                        obj = null;
                                    } else {
                                        obj = objM7787constructorimpl;
                                    }
                                    bodyEntry = (BodyEntry) obj;
                                    if (bodyEntry != null) {
                                        arrayList.add(bodyEntry);
                                    }
                                    it2 = it;
                                    list3 = list3;
                                    z3 = z3;
                                    z4 = z;
                                    list5 = list5;
                                    z5 = z2;
                                    list4 = list;
                                }
                            } else {
                                dDoubleValue2 = 0.0d;
                            }
                            float f2 = (float) dDoubleValue2;
                            Double d3 = documentSnapshot.getDouble("height");
                            double dDoubleValue3 = d3 != null ? d3.doubleValue() : 0.0d;
                            List<DocumentSnapshot> list6 = list4;
                            z = z4;
                            float f3 = (float) dDoubleValue3;
                            try {
                                Boolean bool = documentSnapshot.getBoolean("menstruation");
                                if (bool != null) {
                                    try {
                                        zBooleanValue = bool.booleanValue();
                                    } catch (Throwable th3) {
                                        th = th3;
                                        list = list6;
                                        list5 = list5;
                                        z2 = z5;
                                        it = it2;
                                        Result.Companion companion4 = Result.INSTANCE;
                                        objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                            obj = null;
                                        } else {
                                            obj = objM7787constructorimpl;
                                        }
                                        bodyEntry = (BodyEntry) obj;
                                        if (bodyEntry != null) {
                                            arrayList.add(bodyEntry);
                                        }
                                        it2 = it;
                                        list3 = list3;
                                        z3 = z3;
                                        z4 = z;
                                        list5 = list5;
                                        z5 = z2;
                                        list4 = list;
                                    }
                                } else {
                                    zBooleanValue = false;
                                }
                                boolean z6 = zBooleanValue;
                                String string3 = documentSnapshot.getString("menstruationStartDate");
                                String str4 = string3 == null ? "" : string3;
                                Long l2 = documentSnapshot.getLong("periodPain");
                                long jLongValue2 = 0;
                                int iLongValue = (int) (l2 != null ? l2.longValue() : 0L);
                                try {
                                    Long l3 = documentSnapshot.getLong("periodBleeding");
                                    if (l3 != null) {
                                        try {
                                            jLongValue2 = l3.longValue();
                                            z2 = z5;
                                            int i = (int) jLongValue2;
                                            try {
                                                obj2 = documentSnapshot.get("periodSymptoms");
                                                list = list6;
                                                try {
                                                    if (obj2 instanceof List) {
                                                        list2 = (List) obj2;
                                                    } else {
                                                        list2 = null;
                                                    }
                                                    if (list2 == null) {
                                                        listEmptyList = CollectionsKt.emptyList();
                                                    } else {
                                                        listEmptyList = list2;
                                                    }
                                                    l = documentSnapshot.getLong("stress");
                                                    if (l != null) {
                                                        jLongValue = l.longValue();
                                                    } else {
                                                        jLongValue = 5;
                                                    }
                                                    it = it2;
                                                    int i2 = (int) jLongValue;
                                                    try {
                                                        string = documentSnapshot.getString("notes");
                                                        if (string == null) {
                                                            str2 = "";
                                                        } else {
                                                            str2 = string;
                                                        }
                                                        timestamp = documentSnapshot.getTimestamp("createdAt");
                                                        if (timestamp != null || (date = timestamp.toDate()) == null) {
                                                            date = new Date();
                                                        }
                                                        objM7787constructorimpl = Result.m7787constructorimpl(new BodyEntry(id, str, str3, f, f2, f3, z6, str4, iLongValue, i, listEmptyList, i2, str2, date));
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        Result.Companion companion5 = Result.INSTANCE;
                                                        objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    it = it2;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                list = list6;
                                                it = it2;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            list = list6;
                                            z2 = z5;
                                            it = it2;
                                            Result.Companion companion6 = Result.INSTANCE;
                                            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                            if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                                obj = null;
                                            } else {
                                                obj = objM7787constructorimpl;
                                            }
                                            bodyEntry = (BodyEntry) obj;
                                            if (bodyEntry != null) {
                                                arrayList.add(bodyEntry);
                                            }
                                            it2 = it;
                                            list3 = list3;
                                            z3 = z3;
                                            z4 = z;
                                            list5 = list5;
                                            z5 = z2;
                                            list4 = list;
                                        }
                                    } else {
                                        z2 = z5;
                                        int i3 = (int) jLongValue2;
                                        obj2 = documentSnapshot.get("periodSymptoms");
                                        list = list6;
                                        if (obj2 instanceof List) {
                                            list2 = (List) obj2;
                                        } else {
                                            list2 = null;
                                        }
                                        if (list2 == null) {
                                            listEmptyList = CollectionsKt.emptyList();
                                        } else {
                                            listEmptyList = list2;
                                        }
                                        l = documentSnapshot.getLong("stress");
                                        if (l != null) {
                                            jLongValue = l.longValue();
                                        } else {
                                            jLongValue = 5;
                                        }
                                        it = it2;
                                        int i4 = (int) jLongValue;
                                        string = documentSnapshot.getString("notes");
                                        if (string == null) {
                                            str2 = "";
                                        } else {
                                            str2 = string;
                                        }
                                        timestamp = documentSnapshot.getTimestamp("createdAt");
                                        if (timestamp != null) {
                                            date = new Date();
                                        } else {
                                            date = new Date();
                                        }
                                        objM7787constructorimpl = Result.m7787constructorimpl(new BodyEntry(id, str, str3, f, f2, f3, z6, str4, iLongValue, i3, listEmptyList, i4, str2, date));
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    list = list6;
                                    z2 = z5;
                                    it = it2;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                list = list6;
                                list5 = list5;
                                z2 = z5;
                                it = it2;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            list = list4;
                            z = z4;
                            list5 = list5;
                            z2 = z5;
                            it = it2;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        list3 = list3;
                        z3 = z3;
                        list = list4;
                        z = z4;
                        list5 = list5;
                        z2 = z5;
                        it = it2;
                    }
                    if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                        obj = null;
                    } else {
                        obj = objM7787constructorimpl;
                    }
                    bodyEntry = (BodyEntry) obj;
                    if (bodyEntry != null) {
                        arrayList.add(bodyEntry);
                    }
                    it2 = it;
                    list3 = list3;
                    z3 = z3;
                    z4 = z;
                    list5 = list5;
                    z5 = z2;
                    list4 = list;
                }
                arrayListEmptyList = arrayList;
            }
            producerScope.mo9292trySendJP2dKIU(arrayListEmptyList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = WellnessRepositoryImpl.this.new AnonymousClass1(this.$userId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends BodyEntry>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<BodyEntry>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<BodyEntry>> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    Query queryLimit = WellnessRepositoryImpl.this.bodyCol(this.$userId).orderBy("date", Query.Direction.DESCENDING).limit(30L);
                    final String str = this.$userId;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = queryLimit.addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.WellnessRepositoryImpl$getBodyHistory$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            WellnessRepositoryImpl.AnonymousClass1.invokeSuspend$lambda$2(producerScope, str, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.WellnessRepositoryImpl$getBodyHistory$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WellnessRepositoryImpl.AnonymousClass1.invokeSuspend$lambda$3(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.WellnessRepositoryImpl$getWellnessHistory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WellnessRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/WellnessEntry;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.WellnessRepositoryImpl$getWellnessHistory$1", f = "WellnessRepositoryImpl.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    static final class C07641 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends WellnessEntry>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07641(String str, Continuation<? super C07641> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:102:0x01b5  */
        /* JADX WARN: Code duplicated, block: B:112:0x00fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:114:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:134:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:138:0x01b9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
        /* JADX WARN: Code duplicated, block: B:55:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:63:0x010b  */
        /* JADX WARN: Code duplicated, block: B:76:0x0135 A[Catch: all -> 0x0158, TryCatch #10 {all -> 0x0158, blocks: (B:72:0x0127, B:74:0x012f, B:77:0x013a, B:76:0x0135), top: B:128:0x0127 }] */
        /* JADX WARN: Code duplicated, block: B:99:0x01b0  */
        public static final void invokeSuspend$lambda$2(ProducerScope producerScope, String str, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List<DocumentSnapshot> documents;
            List<DocumentSnapshot> list;
            boolean z;
            List<DocumentSnapshot> list2;
            Object objM7787constructorimpl;
            WellnessEntry wellnessEntry;
            long jLongValue;
            long jLongValue2;
            String string;
            String str2;
            Long l;
            long jLongValue3;
            Long l2;
            long jLongValue4;
            Timestamp timestamp;
            Date date;
            if (firebaseFirestoreException != null) {
                producerScope.close(firebaseFirestoreException);
                return;
            }
            if (querySnapshot == null || (documents = querySnapshot.getDocuments()) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<DocumentSnapshot> list3 = documents;
                boolean z2 = false;
                ArrayList arrayList = new ArrayList();
                List<DocumentSnapshot> list4 = list3;
                boolean z3 = false;
                List<DocumentSnapshot> list5 = list4;
                boolean z4 = false;
                Iterator it = list5.iterator();
                while (it.hasNext()) {
                    DocumentSnapshot documentSnapshot = (DocumentSnapshot) it.next();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        String id = documentSnapshot.getId();
                        list = list3;
                        try {
                            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                            String string2 = documentSnapshot.getString("date");
                            String str3 = string2 == null ? "" : string2;
                            Long l3 = documentSnapshot.getLong(NotificationReceiver.TYPE_MOOD);
                            if (l3 != null) {
                                try {
                                    jLongValue = l3.longValue();
                                } catch (Throwable th) {
                                    th = th;
                                    z = z2;
                                    list4 = list4;
                                    z3 = z3;
                                    list2 = list5;
                                    z4 = z4;
                                    it = it;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                    if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                        objM7787constructorimpl = null;
                                    }
                                    wellnessEntry = (WellnessEntry) objM7787constructorimpl;
                                    if (wellnessEntry != null) {
                                        arrayList.add(wellnessEntry);
                                    }
                                    list4 = list4;
                                    list3 = list;
                                    z2 = z;
                                    z3 = z3;
                                    list5 = list2;
                                    z4 = z4;
                                    it = it;
                                }
                            } else {
                                jLongValue = 3;
                            }
                            z = z2;
                            int i = (int) jLongValue;
                            try {
                                Long l4 = documentSnapshot.getLong("energy");
                                long jLongValue5 = 5;
                                if (l4 != null) {
                                    try {
                                        jLongValue2 = l4.longValue();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        list4 = list4;
                                        z3 = z3;
                                        list2 = list5;
                                        z4 = z4;
                                        it = it;
                                        Result.Companion companion3 = Result.INSTANCE;
                                        objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                            objM7787constructorimpl = null;
                                        }
                                        wellnessEntry = (WellnessEntry) objM7787constructorimpl;
                                        if (wellnessEntry != null) {
                                            arrayList.add(wellnessEntry);
                                        }
                                        list4 = list4;
                                        list3 = list;
                                        z2 = z;
                                        z3 = z3;
                                        list5 = list2;
                                        z4 = z4;
                                        it = it;
                                    }
                                } else {
                                    jLongValue2 = 5;
                                }
                                int i2 = (int) jLongValue2;
                                try {
                                    Long l5 = documentSnapshot.getLong("sleep");
                                    if (l5 != null) {
                                        try {
                                            jLongValue5 = l5.longValue();
                                            list2 = list5;
                                            int i3 = (int) jLongValue5;
                                            try {
                                                string = documentSnapshot.getString("notes");
                                                if (string == null) {
                                                    str2 = "";
                                                } else {
                                                    str2 = string;
                                                }
                                                l = documentSnapshot.getLong("anxietyMorning");
                                                if (l != null) {
                                                    try {
                                                        jLongValue3 = l.longValue();
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        z4 = z4;
                                                        it = it;
                                                        Result.Companion companion4 = Result.INSTANCE;
                                                        objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                                        if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                                            objM7787constructorimpl = null;
                                                        }
                                                        wellnessEntry = (WellnessEntry) objM7787constructorimpl;
                                                        if (wellnessEntry != null) {
                                                            arrayList.add(wellnessEntry);
                                                        }
                                                        list4 = list4;
                                                        list3 = list;
                                                        z2 = z;
                                                        z3 = z3;
                                                        list5 = list2;
                                                        z4 = z4;
                                                        it = it;
                                                    }
                                                } else {
                                                    jLongValue3 = -1;
                                                }
                                                int i4 = (int) jLongValue3;
                                                try {
                                                    l2 = documentSnapshot.getLong("anxietyAfternoon");
                                                    if (l2 != null) {
                                                        try {
                                                            jLongValue4 = l2.longValue();
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            it = it;
                                                            Result.Companion companion5 = Result.INSTANCE;
                                                            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                                            if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                                                objM7787constructorimpl = null;
                                                            }
                                                            wellnessEntry = (WellnessEntry) objM7787constructorimpl;
                                                            if (wellnessEntry != null) {
                                                                arrayList.add(wellnessEntry);
                                                            }
                                                            list4 = list4;
                                                            list3 = list;
                                                            z2 = z;
                                                            z3 = z3;
                                                            list5 = list2;
                                                            z4 = z4;
                                                            it = it;
                                                        }
                                                    } else {
                                                        jLongValue4 = -1;
                                                    }
                                                    int i5 = (int) jLongValue4;
                                                    try {
                                                        Long l6 = documentSnapshot.getLong("anxietyNight");
                                                        if (l6 != null) {
                                                            try {
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                Result.Companion companion6 = Result.INSTANCE;
                                                                objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                                                if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                                                    objM7787constructorimpl = null;
                                                                }
                                                                wellnessEntry = (WellnessEntry) objM7787constructorimpl;
                                                                if (wellnessEntry != null) {
                                                                    arrayList.add(wellnessEntry);
                                                                }
                                                                list4 = list4;
                                                                list3 = list;
                                                                z2 = z;
                                                                z3 = z3;
                                                                list5 = list2;
                                                                z4 = z4;
                                                                it = it;
                                                            }
                                                        }
                                                        int iLongValue = (int) (l6 != null ? l6.longValue() : -1L);
                                                        try {
                                                            timestamp = documentSnapshot.getTimestamp("createdAt");
                                                            if (timestamp != null || (date = timestamp.toDate()) == null) {
                                                                date = new Date();
                                                            }
                                                            objM7787constructorimpl = Result.m7787constructorimpl(new WellnessEntry(id, str, str3, i, i2, i3, str2, i4, i5, iLongValue, date));
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            Result.Companion companion7 = Result.INSTANCE;
                                                            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                                        }
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        Result.Companion companion8 = Result.INSTANCE;
                                                        objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                                        if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                                            objM7787constructorimpl = null;
                                                        }
                                                        wellnessEntry = (WellnessEntry) objM7787constructorimpl;
                                                        if (wellnessEntry != null) {
                                                            arrayList.add(wellnessEntry);
                                                        }
                                                        list4 = list4;
                                                        list3 = list;
                                                        z2 = z;
                                                        z3 = z3;
                                                        list5 = list2;
                                                        z4 = z4;
                                                        it = it;
                                                    }
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    it = it;
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                z4 = z4;
                                                it = it;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            list2 = list5;
                                            z4 = z4;
                                            it = it;
                                            Result.Companion companion9 = Result.INSTANCE;
                                            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                            if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                                objM7787constructorimpl = null;
                                            }
                                            wellnessEntry = (WellnessEntry) objM7787constructorimpl;
                                            if (wellnessEntry != null) {
                                                arrayList.add(wellnessEntry);
                                            }
                                            list4 = list4;
                                            list3 = list;
                                            z2 = z;
                                            z3 = z3;
                                            list5 = list2;
                                            z4 = z4;
                                            it = it;
                                        }
                                    } else {
                                        list2 = list5;
                                        int i6 = (int) jLongValue5;
                                        string = documentSnapshot.getString("notes");
                                        if (string == null) {
                                            str2 = "";
                                        } else {
                                            str2 = string;
                                        }
                                        l = documentSnapshot.getLong("anxietyMorning");
                                        if (l != null) {
                                            jLongValue3 = l.longValue();
                                        } else {
                                            jLongValue3 = -1;
                                        }
                                        int i7 = (int) jLongValue3;
                                        l2 = documentSnapshot.getLong("anxietyAfternoon");
                                        if (l2 != null) {
                                            jLongValue4 = l2.longValue();
                                        } else {
                                            jLongValue4 = -1;
                                        }
                                        int i8 = (int) jLongValue4;
                                        Long l7 = documentSnapshot.getLong("anxietyNight");
                                        int iLongValue2 = (int) (l7 != null ? l7.longValue() : -1L);
                                        timestamp = documentSnapshot.getTimestamp("createdAt");
                                        if (timestamp != null) {
                                            date = new Date();
                                        } else {
                                            date = new Date();
                                        }
                                        objM7787constructorimpl = Result.m7787constructorimpl(new WellnessEntry(id, str, str3, i, i2, i6, str2, i7, i8, iLongValue2, date));
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    list2 = list5;
                                    z4 = z4;
                                    it = it;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                list4 = list4;
                                z3 = z3;
                                list2 = list5;
                                z4 = z4;
                                it = it;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            z = z2;
                            list4 = list4;
                            z3 = z3;
                            list2 = list5;
                            z4 = z4;
                            it = it;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        list = list3;
                        z = z2;
                        list4 = list4;
                        z3 = z3;
                        list2 = list5;
                        z4 = z4;
                        it = it;
                    }
                    if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                        objM7787constructorimpl = null;
                    }
                    wellnessEntry = (WellnessEntry) objM7787constructorimpl;
                    if (wellnessEntry != null) {
                        arrayList.add(wellnessEntry);
                    }
                    list4 = list4;
                    list3 = list;
                    z2 = z;
                    z3 = z3;
                    list5 = list2;
                    z4 = z4;
                    it = it;
                }
                arrayListEmptyList = arrayList;
            }
            producerScope.mo9292trySendJP2dKIU(arrayListEmptyList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07641 c07641 = WellnessRepositoryImpl.this.new C07641(this.$userId, continuation);
            c07641.L$0 = obj;
            return c07641;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends WellnessEntry>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<WellnessEntry>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<WellnessEntry>> producerScope, Continuation<? super Unit> continuation) {
            return ((C07641) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    Query queryLimit = WellnessRepositoryImpl.this.wellnessCol(this.$userId).orderBy("date", Query.Direction.DESCENDING).limit(30L);
                    final String str = this.$userId;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = queryLimit.addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.WellnessRepositoryImpl$getWellnessHistory$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            WellnessRepositoryImpl.C07641.invokeSuspend$lambda$2(producerScope, str, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.WellnessRepositoryImpl$getWellnessHistory$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WellnessRepositoryImpl.C07641.invokeSuspend$lambda$3(listenerRegistrationAddSnapshotListener);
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
    public WellnessRepositoryImpl(FirebaseFirestore firestore) {
        Intrinsics.checkNotNullParameter(firestore, "firestore");
        this.firestore = firestore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionReference bodyCol(String userId) {
        CollectionReference collectionReferenceCollection = this.firestore.collection("users").document(userId).collection("body");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionReference wellnessCol(String userId) {
        CollectionReference collectionReferenceCollection = this.firestore.collection("users").document(userId).collection(NotificationReceiver.TYPE_WELLNESS);
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    @Override // com.foodrankchallenge.domain.repository.WellnessRepository
    public Flow<List<BodyEntry>> getBodyHistory(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return FlowKt.callbackFlow(new AnonymousClass1(userId, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.foodrankchallenge.domain.repository.WellnessRepository
    /* JADX INFO: renamed from: getTodayBody-0E7RQCE, reason: not valid java name */
    public Object mo7137getTodayBody0E7RQCE(String str, String str2, Continuation<? super Result<BodyEntry>> continuation) {
        WellnessRepositoryImpl$getTodayBody$1 wellnessRepositoryImpl$getTodayBody$1;
        String str3;
        Object objAwait;
        String str4;
        Date date;
        BodyEntry bodyEntry;
        if (continuation instanceof WellnessRepositoryImpl$getTodayBody$1) {
            wellnessRepositoryImpl$getTodayBody$1 = (WellnessRepositoryImpl$getTodayBody$1) continuation;
            if ((wellnessRepositoryImpl$getTodayBody$1.label & Integer.MIN_VALUE) != 0) {
                wellnessRepositoryImpl$getTodayBody$1.label -= Integer.MIN_VALUE;
            } else {
                wellnessRepositoryImpl$getTodayBody$1 = new WellnessRepositoryImpl$getTodayBody$1(this, continuation);
            }
        } else {
            wellnessRepositoryImpl$getTodayBody$1 = new WellnessRepositoryImpl$getTodayBody$1(this, continuation);
        }
        WellnessRepositoryImpl$getTodayBody$1 wellnessRepositoryImpl$getTodayBody$2 = wellnessRepositoryImpl$getTodayBody$1;
        Object obj = wellnessRepositoryImpl$getTodayBody$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (wellnessRepositoryImpl$getTodayBody$2.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    str3 = str2;
                    Result.Companion companion = Result.INSTANCE;
                    Task<DocumentSnapshot> task = bodyCol(str).document(str3).get();
                    Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                    wellnessRepositoryImpl$getTodayBody$2.L$0 = str;
                    wellnessRepositoryImpl$getTodayBody$2.L$1 = str3;
                    wellnessRepositoryImpl$getTodayBody$2.label = 1;
                    objAwait = TasksKt.await(task, wellnessRepositoryImpl$getTodayBody$2);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str4 = str;
                    break;
                case 1:
                    String str5 = (String) wellnessRepositoryImpl$getTodayBody$2.L$1;
                    String str6 = (String) wellnessRepositoryImpl$getTodayBody$2.L$0;
                    ResultKt.throwOnFailure(obj);
                    str4 = str6;
                    str3 = str5;
                    objAwait = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            DocumentSnapshot documentSnapshot = (DocumentSnapshot) objAwait;
            if (documentSnapshot.exists()) {
                String id = documentSnapshot.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                String string = documentSnapshot.getString("date");
                if (string != null) {
                    str3 = string;
                }
                Double d = documentSnapshot.getDouble("weight");
                float fDoubleValue = (float) (d != null ? d.doubleValue() : 0.0d);
                Double d2 = documentSnapshot.getDouble("waist");
                float fDoubleValue2 = (float) (d2 != null ? d2.doubleValue() : 0.0d);
                Double d3 = documentSnapshot.getDouble("height");
                float fDoubleValue3 = (float) (d3 != null ? d3.doubleValue() : 0.0d);
                Boolean bool = documentSnapshot.getBoolean("menstruation");
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                String string2 = documentSnapshot.getString("menstruationStartDate");
                String str7 = string2 == null ? "" : string2;
                Long l = documentSnapshot.getLong("periodPain");
                int iLongValue = (int) (l != null ? l.longValue() : 0L);
                Long l2 = documentSnapshot.getLong("periodBleeding");
                int iLongValue2 = (int) (l2 != null ? l2.longValue() : 0L);
                Object obj2 = documentSnapshot.get("periodSymptoms");
                List list = obj2 instanceof List ? (List) obj2 : null;
                List listEmptyList = list == null ? CollectionsKt.emptyList() : list;
                Long l3 = documentSnapshot.getLong("stress");
                int iLongValue3 = (int) (l3 != null ? l3.longValue() : 5L);
                String string3 = documentSnapshot.getString("notes");
                String str8 = string3 == null ? "" : string3;
                Timestamp timestamp = documentSnapshot.getTimestamp("createdAt");
                if (timestamp == null || (date = timestamp.toDate()) == null) {
                    date = new Date();
                }
                bodyEntry = new BodyEntry(id, str4, str3, fDoubleValue, fDoubleValue2, fDoubleValue3, zBooleanValue, str7, iLongValue, iLongValue2, listEmptyList, iLongValue3, str8, date);
            } else {
                bodyEntry = null;
            }
            return Result.m7787constructorimpl(bodyEntry);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0084 A[Catch: all -> 0x0135, TryCatch #2 {all -> 0x0135, blocks: (B:22:0x0077, B:25:0x0084, B:29:0x009b, B:35:0x00ab, B:42:0x00bc, B:46:0x00c9, B:50:0x00d4, B:57:0x00eb, B:63:0x00fc, B:18:0x0051), top: B:85:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0098  */
    /* JADX WARN: Code duplicated, block: B:28:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a3 A[Catch: all -> 0x0043, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0043, blocks: (B:13:0x003c, B:31:0x00a3, B:38:0x00b5, B:44:0x00c4, B:53:0x00de, B:59:0x00f3, B:65:0x0104), top: B:83:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5 A[Catch: all -> 0x0043, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0043, blocks: (B:13:0x003c, B:31:0x00a3, B:38:0x00b5, B:44:0x00c4, B:53:0x00de, B:59:0x00f3, B:65:0x0104), top: B:83:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4 A[Catch: all -> 0x0043, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0043, blocks: (B:13:0x003c, B:31:0x00a3, B:38:0x00b5, B:44:0x00c4, B:53:0x00de, B:59:0x00f3, B:65:0x0104), top: B:83:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00de A[Catch: all -> 0x0043, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0043, blocks: (B:13:0x003c, B:31:0x00a3, B:38:0x00b5, B:44:0x00c4, B:53:0x00de, B:59:0x00f3, B:65:0x0104), top: B:83:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f3 A[Catch: all -> 0x0043, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0043, blocks: (B:13:0x003c, B:31:0x00a3, B:38:0x00b5, B:44:0x00c4, B:53:0x00de, B:59:0x00f3, B:65:0x0104), top: B:83:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:65:0x0104 A[Catch: all -> 0x0043, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0043, blocks: (B:13:0x003c, B:31:0x00a3, B:38:0x00b5, B:44:0x00c4, B:53:0x00de, B:59:0x00f3, B:65:0x0104), top: B:83:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:71:0x011a A[Catch: all -> 0x0133, TryCatch #0 {all -> 0x0133, blocks: (B:73:0x012e, B:67:0x010c, B:69:0x0114, B:72:0x011f, B:71:0x011a), top: B:81:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.foodrankchallenge.domain.repository.WellnessRepository
    /* JADX INFO: renamed from: getTodayWellness-0E7RQCE, reason: not valid java name */
    public Object mo7138getTodayWellness0E7RQCE(String str, String str2, Continuation<? super Result<WellnessEntry>> continuation) {
        WellnessRepositoryImpl$getTodayWellness$1 wellnessRepositoryImpl$getTodayWellness$1;
        String str3;
        Object objAwait;
        String str4;
        boolean z;
        DocumentSnapshot documentSnapshot;
        String string;
        String str5;
        Long l;
        long jLongValue;
        Long l2;
        long jLongValue2;
        String string2;
        Long l3;
        long jLongValue3;
        Long l4;
        long jLongValue4;
        Timestamp timestamp;
        Date date;
        WellnessEntry wellnessEntry;
        if (continuation instanceof WellnessRepositoryImpl$getTodayWellness$1) {
            wellnessRepositoryImpl$getTodayWellness$1 = (WellnessRepositoryImpl$getTodayWellness$1) continuation;
            if ((wellnessRepositoryImpl$getTodayWellness$1.label & Integer.MIN_VALUE) != 0) {
                wellnessRepositoryImpl$getTodayWellness$1.label -= Integer.MIN_VALUE;
            } else {
                wellnessRepositoryImpl$getTodayWellness$1 = new WellnessRepositoryImpl$getTodayWellness$1(this, continuation);
            }
        } else {
            wellnessRepositoryImpl$getTodayWellness$1 = new WellnessRepositoryImpl$getTodayWellness$1(this, continuation);
        }
        WellnessRepositoryImpl$getTodayWellness$1 wellnessRepositoryImpl$getTodayWellness$2 = wellnessRepositoryImpl$getTodayWellness$1;
        Object obj = wellnessRepositoryImpl$getTodayWellness$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (wellnessRepositoryImpl$getTodayWellness$2.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                str3 = str2;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Task<DocumentSnapshot> task = wellnessCol(str).document(str3).get();
                    Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                    wellnessRepositoryImpl$getTodayWellness$2.L$0 = str;
                    wellnessRepositoryImpl$getTodayWellness$2.L$1 = str3;
                    wellnessRepositoryImpl$getTodayWellness$2.label = 1;
                    objAwait = TasksKt.await(task, wellnessRepositoryImpl$getTodayWellness$2);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str4 = str;
                    z = false;
                    documentSnapshot = (DocumentSnapshot) objAwait;
                    if (!documentSnapshot.exists()) {
                        String id = documentSnapshot.getId();
                        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                        string = documentSnapshot.getString("date");
                        if (string == null) {
                            str5 = str3;
                        } else {
                            str5 = string;
                        }
                        l = documentSnapshot.getLong(NotificationReceiver.TYPE_MOOD);
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 3;
                        }
                        int i = (int) jLongValue;
                        l2 = documentSnapshot.getLong("energy");
                        if (l2 != null) {
                            jLongValue2 = l2.longValue();
                        } else {
                            jLongValue2 = 5;
                        }
                        int i2 = (int) jLongValue2;
                        Long l5 = documentSnapshot.getLong("sleep");
                        int iLongValue = (int) (l5 != null ? l5.longValue() : 5L);
                        string2 = documentSnapshot.getString("notes");
                        if (string2 == null) {
                            string2 = "";
                        }
                        String str6 = string2;
                        l3 = documentSnapshot.getLong("anxietyMorning");
                        if (l3 != null) {
                            jLongValue3 = l3.longValue();
                        } else {
                            jLongValue3 = -1;
                        }
                        int i3 = (int) jLongValue3;
                        l4 = documentSnapshot.getLong("anxietyAfternoon");
                        if (l4 != null) {
                            jLongValue4 = l4.longValue();
                        } else {
                            jLongValue4 = -1;
                        }
                        int i4 = (int) jLongValue4;
                        Long l6 = documentSnapshot.getLong("anxietyNight");
                        int iLongValue2 = (int) (l6 != null ? l6.longValue() : -1L);
                        try {
                            timestamp = documentSnapshot.getTimestamp("createdAt");
                            if (timestamp != null || (date = timestamp.toDate()) == null) {
                                date = new Date();
                            }
                            wellnessEntry = new WellnessEntry(id, str4, str5, i, i2, iLongValue, str6, i3, i4, iLongValue2, date);
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion2 = Result.INSTANCE;
                            return Result.m7787constructorimpl(ResultKt.createFailure(th));
                        }
                        break;
                    } else {
                        wellnessEntry = null;
                    }
                    return Result.m7787constructorimpl(wellnessEntry);
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = Result.INSTANCE;
                    return Result.m7787constructorimpl(ResultKt.createFailure(th));
                }
            case 1:
                z = false;
                String str7 = (String) wellnessRepositoryImpl$getTodayWellness$2.L$1;
                String str8 = (String) wellnessRepositoryImpl$getTodayWellness$2.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    str4 = str8;
                    str3 = str7;
                    objAwait = obj;
                    documentSnapshot = (DocumentSnapshot) objAwait;
                    if (!documentSnapshot.exists()) {
                        String id2 = documentSnapshot.getId();
                        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                        string = documentSnapshot.getString("date");
                        if (string == null) {
                            str5 = str3;
                        } else {
                            str5 = string;
                        }
                        l = documentSnapshot.getLong(NotificationReceiver.TYPE_MOOD);
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 3;
                        }
                        int i5 = (int) jLongValue;
                        l2 = documentSnapshot.getLong("energy");
                        if (l2 != null) {
                            jLongValue2 = l2.longValue();
                        } else {
                            jLongValue2 = 5;
                        }
                        int i6 = (int) jLongValue2;
                        Long l7 = documentSnapshot.getLong("sleep");
                        int iLongValue3 = (int) (l7 != null ? l7.longValue() : 5L);
                        string2 = documentSnapshot.getString("notes");
                        if (string2 == null) {
                            string2 = "";
                        }
                        String str9 = string2;
                        l3 = documentSnapshot.getLong("anxietyMorning");
                        if (l3 != null) {
                            jLongValue3 = l3.longValue();
                        } else {
                            jLongValue3 = -1;
                        }
                        int i7 = (int) jLongValue3;
                        l4 = documentSnapshot.getLong("anxietyAfternoon");
                        if (l4 != null) {
                            jLongValue4 = l4.longValue();
                        } else {
                            jLongValue4 = -1;
                        }
                        int i8 = (int) jLongValue4;
                        Long l8 = documentSnapshot.getLong("anxietyNight");
                        if (l8 != null) {
                        }
                        int iLongValue4 = (int) (l8 != null ? l8.longValue() : -1L);
                        timestamp = documentSnapshot.getTimestamp("createdAt");
                        if (timestamp != null) {
                            date = new Date();
                        } else {
                            date = new Date();
                        }
                        wellnessEntry = new WellnessEntry(id2, str4, str5, i5, i6, iLongValue3, str9, i7, i8, iLongValue4, date);
                        break;
                    } else {
                        wellnessEntry = null;
                    }
                    return Result.m7787constructorimpl(wellnessEntry);
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion4 = Result.INSTANCE;
                    return Result.m7787constructorimpl(ResultKt.createFailure(th));
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.foodrankchallenge.domain.repository.WellnessRepository
    public Flow<List<WellnessEntry>> getWellnessHistory(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return FlowKt.callbackFlow(new C07641(userId, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.WellnessRepository
    /* JADX INFO: renamed from: saveBodyEntry-0E7RQCE, reason: not valid java name */
    public Object mo7139saveBodyEntry0E7RQCE(String str, BodyEntry bodyEntry, Continuation<? super Result<Unit>> continuation) {
        WellnessRepositoryImpl$saveBodyEntry$1 wellnessRepositoryImpl$saveBodyEntry$1;
        if (continuation instanceof WellnessRepositoryImpl$saveBodyEntry$1) {
            wellnessRepositoryImpl$saveBodyEntry$1 = (WellnessRepositoryImpl$saveBodyEntry$1) continuation;
            if ((wellnessRepositoryImpl$saveBodyEntry$1.label & Integer.MIN_VALUE) != 0) {
                wellnessRepositoryImpl$saveBodyEntry$1.label -= Integer.MIN_VALUE;
            } else {
                wellnessRepositoryImpl$saveBodyEntry$1 = new WellnessRepositoryImpl$saveBodyEntry$1(this, continuation);
            }
        } else {
            wellnessRepositoryImpl$saveBodyEntry$1 = new WellnessRepositoryImpl$saveBodyEntry$1(this, continuation);
        }
        Object obj = wellnessRepositoryImpl$saveBodyEntry$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (wellnessRepositoryImpl$saveBodyEntry$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<Void> task = bodyCol(str).document(bodyEntry.getDate()).set(MapsKt.mapOf(TuplesKt.to("userId", str), TuplesKt.to("date", bodyEntry.getDate()), TuplesKt.to("weight", Boxing.boxDouble(bodyEntry.getWeight())), TuplesKt.to("waist", Boxing.boxDouble(bodyEntry.getWaist())), TuplesKt.to("height", Boxing.boxDouble(bodyEntry.getHeight())), TuplesKt.to("menstruation", Boxing.boxBoolean(bodyEntry.getMenstruation())), TuplesKt.to("menstruationStartDate", bodyEntry.getMenstruationStartDate()), TuplesKt.to("periodPain", Boxing.boxInt(bodyEntry.getPeriodPain())), TuplesKt.to("periodBleeding", Boxing.boxInt(bodyEntry.getPeriodBleeding())), TuplesKt.to("periodSymptoms", bodyEntry.getPeriodSymptoms()), TuplesKt.to("stress", Boxing.boxInt(bodyEntry.getStress())), TuplesKt.to("notes", bodyEntry.getNotes()), TuplesKt.to("createdAt", Timestamp.INSTANCE.now())));
                    Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                    wellnessRepositoryImpl$saveBodyEntry$1.label = 1;
                    if (TasksKt.await(task, wellnessRepositoryImpl$saveBodyEntry$1) == coroutine_suspended) {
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
    @Override // com.foodrankchallenge.domain.repository.WellnessRepository
    /* JADX INFO: renamed from: saveWellnessEntry-0E7RQCE, reason: not valid java name */
    public Object mo7140saveWellnessEntry0E7RQCE(String str, WellnessEntry wellnessEntry, Continuation<? super Result<Unit>> continuation) {
        WellnessRepositoryImpl$saveWellnessEntry$1 wellnessRepositoryImpl$saveWellnessEntry$1;
        if (continuation instanceof WellnessRepositoryImpl$saveWellnessEntry$1) {
            wellnessRepositoryImpl$saveWellnessEntry$1 = (WellnessRepositoryImpl$saveWellnessEntry$1) continuation;
            if ((wellnessRepositoryImpl$saveWellnessEntry$1.label & Integer.MIN_VALUE) != 0) {
                wellnessRepositoryImpl$saveWellnessEntry$1.label -= Integer.MIN_VALUE;
            } else {
                wellnessRepositoryImpl$saveWellnessEntry$1 = new WellnessRepositoryImpl$saveWellnessEntry$1(this, continuation);
            }
        } else {
            wellnessRepositoryImpl$saveWellnessEntry$1 = new WellnessRepositoryImpl$saveWellnessEntry$1(this, continuation);
        }
        Object obj = wellnessRepositoryImpl$saveWellnessEntry$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (wellnessRepositoryImpl$saveWellnessEntry$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<Void> task = wellnessCol(str).document(wellnessEntry.getDate()).set(MapsKt.mapOf(TuplesKt.to("userId", str), TuplesKt.to("date", wellnessEntry.getDate()), TuplesKt.to(NotificationReceiver.TYPE_MOOD, Boxing.boxInt(wellnessEntry.getMood())), TuplesKt.to("energy", Boxing.boxInt(wellnessEntry.getEnergy())), TuplesKt.to("sleep", Boxing.boxInt(wellnessEntry.getSleep())), TuplesKt.to("notes", wellnessEntry.getNotes()), TuplesKt.to("anxietyMorning", Boxing.boxInt(wellnessEntry.getAnxietyMorning())), TuplesKt.to("anxietyAfternoon", Boxing.boxInt(wellnessEntry.getAnxietyAfternoon())), TuplesKt.to("anxietyNight", Boxing.boxInt(wellnessEntry.getAnxietyNight())), TuplesKt.to("createdAt", Timestamp.INSTANCE.now())));
                    Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                    wellnessRepositoryImpl$saveWellnessEntry$1.label = 1;
                    if (TasksKt.await(task, wellnessRepositoryImpl$saveWellnessEntry$1) == coroutine_suspended) {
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
