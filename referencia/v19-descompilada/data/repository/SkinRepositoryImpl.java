package com.foodrankchallenge.data.repository;

import androidx.autofill.HintConstants;
import com.foodrankchallenge.domain.model.Cream;
import com.foodrankchallenge.domain.model.PimpleMarker;
import com.foodrankchallenge.domain.model.PimpleType;
import com.foodrankchallenge.domain.model.SkinEntry;
import com.foodrankchallenge.domain.repository.SkinRepository;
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
import java.util.Map;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Singleton;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.tasks.TasksKt;

/* JADX INFO: compiled from: SkinRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00180\u00172\u0006\u0010\b\u001a\u00020\tH\u0016J&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0096@¢\u0006\u0004\b \u0010\u0015J\u001c\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00180\u00172\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\"\u001a\u00020\u000f*\u00020#2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/foodrankchallenge/data/repository/SkinRepositoryImpl;", "Lcom/foodrankchallenge/domain/repository/SkinRepository;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "<init>", "(Lcom/google/firebase/firestore/FirebaseFirestore;)V", "skinCol", "Lcom/google/firebase/firestore/CollectionReference;", "userId", "", "creamsCol", "saveSkinEntry", "Lkotlin/Result;", "", "entry", "Lcom/foodrankchallenge/domain/model/SkinEntry;", "saveSkinEntry-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/SkinEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTodaySkin", "date", "getTodaySkin-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSkinHistory", "Lkotlinx/coroutines/flow/Flow;", "", "saveCream", "cream", "Lcom/foodrankchallenge/domain/model/Cream;", "saveCream-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/Cream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCream", "creamId", "deleteCream-0E7RQCE", "getCreams", "toSkinEntry", "Lcom/google/firebase/firestore/DocumentSnapshot;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SkinRepositoryImpl implements SkinRepository {
    public static final int $stable = 8;
    private final FirebaseFirestore firestore;

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.SkinRepositoryImpl$getCreams$1, reason: invalid class name */
    /* JADX INFO: compiled from: SkinRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/Cream;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.SkinRepositoryImpl$getCreams$1", f = "SkinRepositoryImpl.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends Cream>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2(ProducerScope producerScope, String str, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List<DocumentSnapshot> documents;
            List<DocumentSnapshot> list;
            Object objM7787constructorimpl;
            if (firebaseFirestoreException != null) {
                producerScope.close(firebaseFirestoreException);
                return;
            }
            if (querySnapshot == null || (documents = querySnapshot.getDocuments()) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<DocumentSnapshot> list2 = documents;
                ArrayList arrayList = new ArrayList();
                for (DocumentSnapshot documentSnapshot : list2) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        String id = documentSnapshot.getId();
                        list = list2;
                        try {
                            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                            String string = documentSnapshot.getString(HintConstants.AUTOFILL_HINT_NAME);
                            String str2 = string == null ? "" : string;
                            String string2 = documentSnapshot.getString("timeOfDay");
                            if (string2 == null) {
                                string2 = "both";
                            }
                            String str3 = string2;
                            String string3 = documentSnapshot.getString("notes");
                            objM7787constructorimpl = Result.m7787constructorimpl(new Cream(id, str, str2, str3, string3 == null ? "" : string3));
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        list = list2;
                    }
                    if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                        objM7787constructorimpl = null;
                    }
                    Cream cream = (Cream) objM7787constructorimpl;
                    if (cream != null) {
                        arrayList.add(cream);
                    }
                    list2 = list;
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
            AnonymousClass1 anonymousClass1 = SkinRepositoryImpl.this.new AnonymousClass1(this.$userId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends Cream>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<Cream>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<Cream>> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    CollectionReference collectionReferenceCreamsCol = SkinRepositoryImpl.this.creamsCol(this.$userId);
                    final String str = this.$userId;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = collectionReferenceCreamsCol.addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.SkinRepositoryImpl$getCreams$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            SkinRepositoryImpl.AnonymousClass1.invokeSuspend$lambda$2(producerScope, str, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.SkinRepositoryImpl$getCreams$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkinRepositoryImpl.AnonymousClass1.invokeSuspend$lambda$3(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.SkinRepositoryImpl$getSkinHistory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkinRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/SkinEntry;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.SkinRepositoryImpl$getSkinHistory$1", f = "SkinRepositoryImpl.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
    static final class C07621 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends SkinEntry>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07621(String str, Continuation<? super C07621> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2(ProducerScope producerScope, SkinRepositoryImpl skinRepositoryImpl, String str, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List<DocumentSnapshot> documents;
            List<DocumentSnapshot> list;
            boolean z;
            Object objM7787constructorimpl;
            if (firebaseFirestoreException != null) {
                producerScope.close(firebaseFirestoreException);
                return;
            }
            if (querySnapshot == null || (documents = querySnapshot.getDocuments()) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<DocumentSnapshot> list2 = documents;
                boolean z2 = false;
                ArrayList arrayList = new ArrayList();
                for (DocumentSnapshot documentSnapshot : list2) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Intrinsics.checkNotNull(documentSnapshot);
                        String id = documentSnapshot.getId();
                        list = list2;
                        try {
                            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                            z = z2;
                            try {
                                objM7787constructorimpl = Result.m7787constructorimpl(skinRepositoryImpl.toSkinEntry(documentSnapshot, str, id));
                            } catch (Throwable th) {
                                th = th;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z = z2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        list = list2;
                        z = z2;
                    }
                    if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                        objM7787constructorimpl = null;
                    }
                    SkinEntry skinEntry = (SkinEntry) objM7787constructorimpl;
                    if (skinEntry != null) {
                        arrayList.add(skinEntry);
                    }
                    list2 = list;
                    z2 = z;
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
            C07621 c07621 = SkinRepositoryImpl.this.new C07621(this.$userId, continuation);
            c07621.L$0 = obj;
            return c07621;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends SkinEntry>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<SkinEntry>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<SkinEntry>> producerScope, Continuation<? super Unit> continuation) {
            return ((C07621) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    Query queryLimit = SkinRepositoryImpl.this.skinCol(this.$userId).orderBy("date", Query.Direction.DESCENDING).limit(30L);
                    final SkinRepositoryImpl skinRepositoryImpl = SkinRepositoryImpl.this;
                    final String str = this.$userId;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = queryLimit.addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.SkinRepositoryImpl$getSkinHistory$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            SkinRepositoryImpl.C07621.invokeSuspend$lambda$2(producerScope, skinRepositoryImpl, str, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.SkinRepositoryImpl$getSkinHistory$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkinRepositoryImpl.C07621.invokeSuspend$lambda$3(listenerRegistrationAddSnapshotListener);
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
    public SkinRepositoryImpl(FirebaseFirestore firestore) {
        Intrinsics.checkNotNullParameter(firestore, "firestore");
        this.firestore = firestore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionReference creamsCol(String userId) {
        CollectionReference collectionReferenceCollection = this.firestore.collection("users").document(userId).collection("creams");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionReference skinCol(String userId) {
        CollectionReference collectionReferenceCollection = this.firestore.collection("users").document(userId).collection("skin");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:130:0x0217  */
    /* JADX WARN: Code duplicated, block: B:133:0x021c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0220 A[SYNTHETIC] */
    public final SkinEntry toSkinEntry(DocumentSnapshot documentSnapshot, String str, String str2) {
        Date date;
        String str3;
        List list;
        List list2;
        boolean z;
        List list3;
        String str4;
        Object objM7787constructorimpl;
        PimpleMarker pimpleMarker;
        List list4;
        Object objM7787constructorimpl2;
        List listListOf;
        String string;
        double dDoubleValue;
        Object objM7787constructorimpl3;
        ArrayList arrayList;
        String str5 = "y";
        String str6 = "x";
        Object obj = documentSnapshot.get("markers");
        List listEmptyList = obj instanceof List ? (List) obj : null;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list5 = listEmptyList;
        List list6 = list5;
        boolean z2 = false;
        ArrayList arrayList2 = new ArrayList();
        List<Map> list7 = list6;
        for (Map map : list7) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Object obj2 = map.get("types");
                list = list5;
                try {
                    if (obj2 instanceof List) {
                        try {
                            list4 = (List) obj2;
                        } catch (Throwable th) {
                            th = th;
                            str3 = str6;
                            list2 = list6;
                            z = z2;
                            list3 = list7;
                            str4 = str5;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                            if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                objM7787constructorimpl = null;
                            }
                            pimpleMarker = (PimpleMarker) objM7787constructorimpl;
                            if (pimpleMarker != null) {
                                arrayList2.add(pimpleMarker);
                            }
                            str5 = str4;
                            list5 = list;
                            list6 = list2;
                            z2 = z;
                            list7 = list3;
                            str6 = str3;
                        }
                    } else {
                        list4 = null;
                    }
                    List<String> list8 = list4;
                    if (list8 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (String str7 : list8) {
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM7787constructorimpl3 = Result.m7787constructorimpl(PimpleType.valueOf(str7));
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.INSTANCE;
                                objM7787constructorimpl3 = Result.m7787constructorimpl(ResultKt.createFailure(th2));
                            }
                            if (Result.m7793isFailureimpl(objM7787constructorimpl3)) {
                                objM7787constructorimpl3 = null;
                            }
                            PimpleType pimpleType = (PimpleType) objM7787constructorimpl3;
                            if (pimpleType != null) {
                                arrayList = arrayList3;
                                arrayList.add(pimpleType);
                            } else {
                                arrayList = arrayList3;
                            }
                            arrayList3 = arrayList;
                            list8 = list8;
                        }
                        ArrayList arrayListListOf = arrayList3;
                        if (arrayListListOf.isEmpty()) {
                            arrayListListOf = CollectionsKt.listOf(PimpleType.SMALL);
                        }
                        listListOf = arrayListListOf;
                    } else {
                        try {
                            Result.Companion companion5 = Result.INSTANCE;
                            Object obj3 = map.get("type");
                            String str8 = obj3 instanceof String ? (String) obj3 : null;
                            if (str8 == null) {
                                str8 = "SMALL";
                            }
                            objM7787constructorimpl2 = Result.m7787constructorimpl(PimpleType.valueOf(str8));
                        } catch (Throwable th3) {
                            Result.Companion companion6 = Result.INSTANCE;
                            objM7787constructorimpl2 = Result.m7787constructorimpl(ResultKt.createFailure(th3));
                        }
                        if (Result.m7790exceptionOrNullimpl(objM7787constructorimpl2) != null) {
                            objM7787constructorimpl2 = PimpleType.SMALL;
                        }
                        listListOf = CollectionsKt.listOf((PimpleType) objM7787constructorimpl2);
                    }
                    list2 = list6;
                    try {
                        Object obj4 = map.get("id");
                        z = z2;
                        try {
                            if (obj4 instanceof String) {
                                try {
                                    string = (String) obj4;
                                } catch (Throwable th4) {
                                    th = th4;
                                    str3 = str6;
                                    list3 = list7;
                                    str4 = str5;
                                    Result.Companion companion7 = Result.INSTANCE;
                                    objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                    if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                                        objM7787constructorimpl = null;
                                    }
                                    pimpleMarker = (PimpleMarker) objM7787constructorimpl;
                                    if (pimpleMarker != null) {
                                        arrayList2.add(pimpleMarker);
                                    }
                                    str5 = str4;
                                    list5 = list;
                                    list6 = list2;
                                    z2 = z;
                                    list7 = list3;
                                    str6 = str3;
                                }
                            } else {
                                string = null;
                            }
                            if (string == null) {
                                string = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            }
                            Object obj5 = map.get(str6);
                            list3 = list7;
                            try {
                                Double dValueOf = obj5 instanceof Double ? (Double) obj5 : null;
                                double dDoubleValue2 = 0.0d;
                                if (dValueOf == null) {
                                    Object obj6 = map.get(str6);
                                    Number number = obj6 instanceof Number ? (Number) obj6 : null;
                                    dValueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
                                    dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : 0.0d;
                                }
                                float f = (float) dDoubleValue;
                                Object obj7 = map.get(str5);
                                str3 = str6;
                                try {
                                    Double d = obj7 instanceof Double ? (Double) obj7 : null;
                                    if (d != null) {
                                        dDoubleValue2 = d.doubleValue();
                                    } else {
                                        Object obj8 = map.get(str5);
                                        Number number2 = obj8 instanceof Number ? (Number) obj8 : null;
                                        Double dValueOf2 = number2 != null ? Double.valueOf(number2.doubleValue()) : null;
                                        if (dValueOf2 != null) {
                                            dDoubleValue2 = dValueOf2.doubleValue();
                                        }
                                    }
                                    str4 = str5;
                                    try {
                                        objM7787constructorimpl = Result.m7787constructorimpl(new PimpleMarker(string, f, (float) dDoubleValue2, listListOf));
                                    } catch (Throwable th5) {
                                        th = th5;
                                        Result.Companion companion8 = Result.INSTANCE;
                                        objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    str4 = str5;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                str4 = str5;
                                str3 = str6;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            str3 = str6;
                            list3 = list7;
                            str4 = str5;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        str3 = str6;
                        z = z2;
                        list3 = list7;
                        str4 = str5;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    str3 = str6;
                    list2 = list6;
                    z = z2;
                    list3 = list7;
                    str4 = str5;
                }
            } catch (Throwable th11) {
                th = th11;
                str3 = str6;
                list = list5;
                list2 = list6;
                z = z2;
                list3 = list7;
                str4 = str5;
            }
            if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                objM7787constructorimpl = null;
            }
            pimpleMarker = (PimpleMarker) objM7787constructorimpl;
            if (pimpleMarker != null) {
                arrayList2.add(pimpleMarker);
            }
            str5 = str4;
            list5 = list;
            list6 = list2;
            z2 = z;
            list7 = list3;
            str6 = str3;
        }
        ArrayList arrayList4 = arrayList2;
        String id = documentSnapshot.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String string2 = documentSnapshot.getString("date");
        String str9 = string2 == null ? str2 : string2;
        Long l = documentSnapshot.getLong("severity");
        int iLongValue = (int) (l != null ? l.longValue() : 1L);
        String string3 = documentSnapshot.getString("notes");
        if (string3 == null) {
            string3 = "";
        }
        String str10 = string3;
        Timestamp timestamp = documentSnapshot.getTimestamp("createdAt");
        if (timestamp == null || (date = timestamp.toDate()) == null) {
            date = new Date();
        }
        return new SkinEntry(id, str, str9, iLongValue, str10, arrayList4, date);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.SkinRepository
    /* JADX INFO: renamed from: deleteCream-0E7RQCE, reason: not valid java name */
    public Object mo7123deleteCream0E7RQCE(String str, String str2, Continuation<? super Result<Unit>> continuation) {
        SkinRepositoryImpl$deleteCream$1 skinRepositoryImpl$deleteCream$1;
        if (continuation instanceof SkinRepositoryImpl$deleteCream$1) {
            skinRepositoryImpl$deleteCream$1 = (SkinRepositoryImpl$deleteCream$1) continuation;
            if ((skinRepositoryImpl$deleteCream$1.label & Integer.MIN_VALUE) != 0) {
                skinRepositoryImpl$deleteCream$1.label -= Integer.MIN_VALUE;
            } else {
                skinRepositoryImpl$deleteCream$1 = new SkinRepositoryImpl$deleteCream$1(this, continuation);
            }
        } else {
            skinRepositoryImpl$deleteCream$1 = new SkinRepositoryImpl$deleteCream$1(this, continuation);
        }
        Object obj = skinRepositoryImpl$deleteCream$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (skinRepositoryImpl$deleteCream$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<Void> taskDelete = creamsCol(str).document(str2).delete();
                    Intrinsics.checkNotNullExpressionValue(taskDelete, "delete(...)");
                    skinRepositoryImpl$deleteCream$1.label = 1;
                    if (TasksKt.await(taskDelete, skinRepositoryImpl$deleteCream$1) == coroutine_suspended) {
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

    @Override // com.foodrankchallenge.domain.repository.SkinRepository
    public Flow<List<Cream>> getCreams(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return FlowKt.callbackFlow(new AnonymousClass1(userId, null));
    }

    @Override // com.foodrankchallenge.domain.repository.SkinRepository
    public Flow<List<SkinEntry>> getSkinHistory(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return FlowKt.callbackFlow(new C07621(userId, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.SkinRepository
    /* JADX INFO: renamed from: getTodaySkin-0E7RQCE, reason: not valid java name */
    public Object mo7124getTodaySkin0E7RQCE(String str, String str2, Continuation<? super Result<SkinEntry>> continuation) {
        SkinRepositoryImpl$getTodaySkin$1 skinRepositoryImpl$getTodaySkin$1;
        Object objAwait;
        String str3;
        SkinRepositoryImpl skinRepositoryImpl;
        String str4;
        SkinEntry skinEntry;
        if (continuation instanceof SkinRepositoryImpl$getTodaySkin$1) {
            skinRepositoryImpl$getTodaySkin$1 = (SkinRepositoryImpl$getTodaySkin$1) continuation;
            if ((skinRepositoryImpl$getTodaySkin$1.label & Integer.MIN_VALUE) != 0) {
                skinRepositoryImpl$getTodaySkin$1.label -= Integer.MIN_VALUE;
            } else {
                skinRepositoryImpl$getTodaySkin$1 = new SkinRepositoryImpl$getTodaySkin$1(this, continuation);
            }
        } else {
            skinRepositoryImpl$getTodaySkin$1 = new SkinRepositoryImpl$getTodaySkin$1(this, continuation);
        }
        Object obj = skinRepositoryImpl$getTodaySkin$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (skinRepositoryImpl$getTodaySkin$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    SkinRepositoryImpl skinRepositoryImpl2 = this;
                    Task<DocumentSnapshot> task = skinRepositoryImpl2.skinCol(str).document(str2).get();
                    Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                    skinRepositoryImpl$getTodaySkin$1.L$0 = str;
                    skinRepositoryImpl$getTodaySkin$1.L$1 = str2;
                    skinRepositoryImpl$getTodaySkin$1.L$2 = skinRepositoryImpl2;
                    skinRepositoryImpl$getTodaySkin$1.label = 1;
                    objAwait = TasksKt.await(task, skinRepositoryImpl$getTodaySkin$1);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str3 = str2;
                    skinRepositoryImpl = skinRepositoryImpl2;
                    str4 = str;
                    break;
                case 1:
                    skinRepositoryImpl = (SkinRepositoryImpl) skinRepositoryImpl$getTodaySkin$1.L$2;
                    str3 = (String) skinRepositoryImpl$getTodaySkin$1.L$1;
                    str4 = (String) skinRepositoryImpl$getTodaySkin$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            DocumentSnapshot documentSnapshot = (DocumentSnapshot) objAwait;
            if (documentSnapshot.exists()) {
                Intrinsics.checkNotNull(documentSnapshot);
                skinEntry = skinRepositoryImpl.toSkinEntry(documentSnapshot, str4, str3);
            } else {
                skinEntry = null;
            }
            return Result.m7787constructorimpl(skinEntry);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.SkinRepository
    /* JADX INFO: renamed from: saveCream-0E7RQCE, reason: not valid java name */
    public Object mo7125saveCream0E7RQCE(String str, Cream cream, Continuation<? super Result<Unit>> continuation) {
        SkinRepositoryImpl$saveCream$1 skinRepositoryImpl$saveCream$1;
        if (continuation instanceof SkinRepositoryImpl$saveCream$1) {
            skinRepositoryImpl$saveCream$1 = (SkinRepositoryImpl$saveCream$1) continuation;
            if ((skinRepositoryImpl$saveCream$1.label & Integer.MIN_VALUE) != 0) {
                skinRepositoryImpl$saveCream$1.label -= Integer.MIN_VALUE;
            } else {
                skinRepositoryImpl$saveCream$1 = new SkinRepositoryImpl$saveCream$1(this, continuation);
            }
        } else {
            skinRepositoryImpl$saveCream$1 = new SkinRepositoryImpl$saveCream$1(this, continuation);
        }
        Object obj = skinRepositoryImpl$saveCream$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (skinRepositoryImpl$saveCream$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    SkinRepositoryImpl skinRepositoryImpl = this;
                    String string = cream.getId().length() == 0 ? UUID.randomUUID().toString() : cream.getId();
                    Intrinsics.checkNotNull(string);
                    Task<Void> task = skinRepositoryImpl.creamsCol(str).document(string).set(MapsKt.mapOf(TuplesKt.to("id", string), TuplesKt.to("userId", str), TuplesKt.to(HintConstants.AUTOFILL_HINT_NAME, cream.getName()), TuplesKt.to("timeOfDay", cream.getTimeOfDay()), TuplesKt.to("notes", cream.getNotes())));
                    Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                    skinRepositoryImpl$saveCream$1.label = 1;
                    if (TasksKt.await(task, skinRepositoryImpl$saveCream$1) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.foodrankchallenge.domain.repository.SkinRepository
    /* JADX INFO: renamed from: saveSkinEntry-0E7RQCE, reason: not valid java name */
    public Object mo7126saveSkinEntry0E7RQCE(String str, SkinEntry skinEntry, Continuation<? super Result<Unit>> continuation) {
        SkinRepositoryImpl$saveSkinEntry$1 skinRepositoryImpl$saveSkinEntry$1;
        if (continuation instanceof SkinRepositoryImpl$saveSkinEntry$1) {
            skinRepositoryImpl$saveSkinEntry$1 = (SkinRepositoryImpl$saveSkinEntry$1) continuation;
            if ((skinRepositoryImpl$saveSkinEntry$1.label & Integer.MIN_VALUE) != 0) {
                skinRepositoryImpl$saveSkinEntry$1.label -= Integer.MIN_VALUE;
            } else {
                skinRepositoryImpl$saveSkinEntry$1 = new SkinRepositoryImpl$saveSkinEntry$1(this, continuation);
            }
        } else {
            skinRepositoryImpl$saveSkinEntry$1 = new SkinRepositoryImpl$saveSkinEntry$1(this, continuation);
        }
        SkinRepositoryImpl$saveSkinEntry$1 skinRepositoryImpl$saveSkinEntry$2 = skinRepositoryImpl$saveSkinEntry$1;
        Object obj = skinRepositoryImpl$saveSkinEntry$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (skinRepositoryImpl$saveSkinEntry$2.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    SkinRepositoryImpl skinRepositoryImpl = this;
                    List<PimpleMarker> markers = skinEntry.getMarkers();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(markers, 10));
                    boolean z = false;
                    for (PimpleMarker pimpleMarker : markers) {
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("id", pimpleMarker.getId());
                        boolean z2 = z;
                        pairArr[1] = TuplesKt.to("x", Boxing.boxDouble(pimpleMarker.getX()));
                        pairArr[2] = TuplesKt.to("y", Boxing.boxDouble(pimpleMarker.getY()));
                        List<PimpleType> types = pimpleMarker.getTypes();
                        Object obj2 = obj;
                        try {
                            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(types, 10));
                            Iterator<T> it = types.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(((PimpleType) it.next()).name());
                            }
                            pairArr[3] = TuplesKt.to("types", arrayList2);
                            arrayList.add(MapsKt.mapOf(pairArr));
                            z = z2;
                            obj = obj2;
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion2 = Result.INSTANCE;
                            return Result.m7787constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    Task<Void> task = skinRepositoryImpl.skinCol(str).document(skinEntry.getDate()).set(MapsKt.mapOf(TuplesKt.to("userId", str), TuplesKt.to("date", skinEntry.getDate()), TuplesKt.to("severity", Boxing.boxInt(skinEntry.getSeverity())), TuplesKt.to("notes", skinEntry.getNotes()), TuplesKt.to("markers", arrayList), TuplesKt.to("createdAt", Timestamp.INSTANCE.now())));
                    Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                    skinRepositoryImpl$saveSkinEntry$2.label = 1;
                    return TasksKt.await(task, skinRepositoryImpl$saveSkinEntry$2) == coroutine_suspended ? coroutine_suspended : Result.m7787constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = Result.INSTANCE;
                    return Result.m7787constructorimpl(ResultKt.createFailure(th));
                }
            case 1:
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion4 = Result.INSTANCE;
                    return Result.m7787constructorimpl(ResultKt.createFailure(th));
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
