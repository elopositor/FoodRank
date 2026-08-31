package com.foodrankchallenge.data.repository;

import androidx.autofill.HintConstants;
import androidx.core.view.PointerIconCompat;
import com.foodrankchallenge.domain.model.BowelColor;
import com.foodrankchallenge.domain.model.BowelMovementRecord;
import com.foodrankchallenge.domain.model.BowelQuantity;
import com.foodrankchallenge.domain.model.CustomFoodTag;
import com.foodrankchallenge.domain.model.DigestivePrivacySettings;
import com.foodrankchallenge.domain.model.DigestiveSymptomRecord;
import com.foodrankchallenge.domain.model.DigestiveSymptomType;
import com.foodrankchallenge.domain.model.GasRecord;
import com.foodrankchallenge.domain.model.GasSmell;
import com.foodrankchallenge.domain.model.GasType;
import com.foodrankchallenge.domain.model.GasVolume;
import com.foodrankchallenge.domain.model.MealDigestiveData;
import com.foodrankchallenge.domain.model.MealQuantity;
import com.foodrankchallenge.domain.model.SmellIntensity;
import com.foodrankchallenge.domain.repository.DigestiveRepository;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.tasks.TasksKt;

/* JADX INFO: compiled from: DigestiveRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0002J\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\b\u001a\u00020\tH\u0016J$\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0016J&\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ&\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001c\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00120\u00112\u0006\u0010\b\u001a\u00020\tH\u0016J$\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00120\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0016J&\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020!H\u0096@¢\u0006\u0004\b$\u0010%J&\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\b\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0096@¢\u0006\u0004\b(\u0010\u001fJ\u001c\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00120\u00112\u0006\u0010\b\u001a\u00020\tH\u0016J$\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00120\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0016J&\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020*H\u0096@¢\u0006\u0004\b-\u0010.J&\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\b\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0096@¢\u0006\u0004\b0\u0010\u001fJ(\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u00172\u0006\u0010\b\u001a\u00020\t2\u0006\u00103\u001a\u00020\tH\u0096@¢\u0006\u0004\b4\u0010\u001fJ \u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u00103\u001a\u00020\tH\u0016J&\u00106\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\b\u001a\u00020\t2\u0006\u00107\u001a\u000202H\u0096@¢\u0006\u0004\b8\u00109J\u001c\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0\u00120\u00112\u0006\u0010\b\u001a\u00020\tH\u0016J&\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\b\u001a\u00020\t2\u0006\u0010=\u001a\u00020;H\u0096@¢\u0006\u0004\b>\u0010?J&\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\b\u001a\u00020\t2\u0006\u0010A\u001a\u00020\tH\u0096@¢\u0006\u0004\bB\u0010\u001fJ\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020D0\u00112\u0006\u0010\b\u001a\u00020\tH\u0016J&\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\b\u001a\u00020\t2\u0006\u0010F\u001a\u00020DH\u0096@¢\u0006\u0004\bG\u0010HJ\u0016\u0010I\u001a\u0004\u0018\u00010\u0013*\u00020J2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0016\u0010K\u001a\u0004\u0018\u00010!*\u00020J2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0016\u0010L\u001a\u0004\u0018\u00010**\u00020J2\u0006\u0010\b\u001a\u00020\tH\u0002J\u001c\u0010M\u001a\u000202*\u00020J2\u0006\u0010\b\u001a\u00020\t2\u0006\u00103\u001a\u00020\tH\u0002J\f\u0010N\u001a\u00020D*\u00020JH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/foodrankchallenge/data/repository/DigestiveRepositoryImpl;", "Lcom/foodrankchallenge/domain/repository/DigestiveRepository;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "<init>", "(Lcom/google/firebase/firestore/FirebaseFirestore;)V", "symptomsCol", "Lcom/google/firebase/firestore/CollectionReference;", "userId", "", "bowelCol", "gasCol", "mealDigestiveCol", "customTagsCol", "privacyDoc", "Lcom/google/firebase/firestore/DocumentReference;", "getSymptomsFlow", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/foodrankchallenge/domain/model/DigestiveSymptomRecord;", "getSymptomsForDate", "date", "saveSymptom", "Lkotlin/Result;", "", "record", "saveSymptom-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/DigestiveSymptomRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSymptom", "symptomId", "deleteSymptom-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBowelMovementsFlow", "Lcom/foodrankchallenge/domain/model/BowelMovementRecord;", "getBowelForDate", "saveBowelMovement", "saveBowelMovement-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/BowelMovementRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBowelMovement", "id", "deleteBowelMovement-0E7RQCE", "getGasRecordsFlow", "Lcom/foodrankchallenge/domain/model/GasRecord;", "getGasForDate", "saveGasRecord", "saveGasRecord-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/GasRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteGasRecord", "deleteGasRecord-0E7RQCE", "getMealDigestiveData", "Lcom/foodrankchallenge/domain/model/MealDigestiveData;", "mealId", "getMealDigestiveData-0E7RQCE", "getMealDigestiveDataFlow", "saveMealDigestiveData", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "saveMealDigestiveData-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/MealDigestiveData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCustomTagsFlow", "Lcom/foodrankchallenge/domain/model/CustomFoodTag;", "saveCustomTag", "tag", "saveCustomTag-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/CustomFoodTag;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCustomTag", "tagId", "deleteCustomTag-0E7RQCE", "getPrivacySettings", "Lcom/foodrankchallenge/domain/model/DigestivePrivacySettings;", "savePrivacySettings", "settings", "savePrivacySettings-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/DigestivePrivacySettings;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toSymptomRecord", "Lcom/google/firebase/firestore/DocumentSnapshot;", "toBowelRecord", "toGasRecord", "toMealDigestiveData", "toPrivacySettings", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigestiveRepositoryImpl implements DigestiveRepository {
    public static final int $stable = 8;
    private final FirebaseFirestore firestore;

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getBowelForDate$1, reason: invalid class name */
    /* JADX INFO: compiled from: DigestiveRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/BowelMovementRecord;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getBowelForDate$1", f = "DigestiveRepositoryImpl.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends BowelMovementRecord>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $date;
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$date = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(ProducerScope producerScope, DigestiveRepositoryImpl digestiveRepositoryImpl, String str, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List<DocumentSnapshot> documents;
            if (firebaseFirestoreException != null) {
                producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                return;
            }
            if (querySnapshot == null || (documents = querySnapshot.getDocuments()) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                ArrayList arrayList = new ArrayList();
                for (DocumentSnapshot documentSnapshot : documents) {
                    Intrinsics.checkNotNull(documentSnapshot);
                    BowelMovementRecord bowelRecord = digestiveRepositoryImpl.toBowelRecord(documentSnapshot, str);
                    if (bowelRecord != null) {
                        arrayList.add(bowelRecord);
                    }
                }
                arrayListEmptyList = arrayList;
            }
            producerScope.mo9292trySendJP2dKIU(arrayListEmptyList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = DigestiveRepositoryImpl.this.new AnonymousClass1(this.$userId, this.$date, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends BowelMovementRecord>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<BowelMovementRecord>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<BowelMovementRecord>> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                    Query queryOrderBy = DigestiveRepositoryImpl.this.bowelCol(this.$userId).whereEqualTo("date", this.$date).orderBy("time", Query.Direction.ASCENDING);
                    final DigestiveRepositoryImpl digestiveRepositoryImpl = DigestiveRepositoryImpl.this;
                    final String str = this.$userId;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = queryOrderBy.addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getBowelForDate$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            DigestiveRepositoryImpl.AnonymousClass1.invokeSuspend$lambda$1(producerScope, digestiveRepositoryImpl, str, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getBowelForDate$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DigestiveRepositoryImpl.AnonymousClass1.invokeSuspend$lambda$2(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getBowelMovementsFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DigestiveRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/BowelMovementRecord;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getBowelMovementsFlow$1", f = "DigestiveRepositoryImpl.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
    static final class C07471 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends BowelMovementRecord>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07471(String str, Continuation<? super C07471> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(ProducerScope producerScope, DigestiveRepositoryImpl digestiveRepositoryImpl, String str, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List<DocumentSnapshot> documents;
            if (firebaseFirestoreException != null) {
                producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                return;
            }
            if (querySnapshot == null || (documents = querySnapshot.getDocuments()) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                ArrayList arrayList = new ArrayList();
                for (DocumentSnapshot documentSnapshot : documents) {
                    Intrinsics.checkNotNull(documentSnapshot);
                    BowelMovementRecord bowelRecord = digestiveRepositoryImpl.toBowelRecord(documentSnapshot, str);
                    if (bowelRecord != null) {
                        arrayList.add(bowelRecord);
                    }
                }
                arrayListEmptyList = arrayList;
            }
            producerScope.mo9292trySendJP2dKIU(arrayListEmptyList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07471 c07471 = DigestiveRepositoryImpl.this.new C07471(this.$userId, continuation);
            c07471.L$0 = obj;
            return c07471;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends BowelMovementRecord>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<BowelMovementRecord>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<BowelMovementRecord>> producerScope, Continuation<? super Unit> continuation) {
            return ((C07471) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                    Query queryLimit = DigestiveRepositoryImpl.this.bowelCol(this.$userId).orderBy("createdAt", Query.Direction.DESCENDING).limit(200L);
                    final DigestiveRepositoryImpl digestiveRepositoryImpl = DigestiveRepositoryImpl.this;
                    final String str = this.$userId;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = queryLimit.addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getBowelMovementsFlow$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            DigestiveRepositoryImpl.C07471.invokeSuspend$lambda$1(producerScope, digestiveRepositoryImpl, str, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getBowelMovementsFlow$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DigestiveRepositoryImpl.C07471.invokeSuspend$lambda$2(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getCustomTagsFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DigestiveRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/CustomFoodTag;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getCustomTagsFlow$1", f = "DigestiveRepositoryImpl.kt", i = {}, l = {266}, m = "invokeSuspend", n = {}, s = {})
    static final class C07481 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends CustomFoodTag>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07481(String str, Continuation<? super C07481> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
        public static final void invokeSuspend$lambda$2(ProducerScope producerScope, String str, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List<DocumentSnapshot> documents;
            List<DocumentSnapshot> list;
            boolean z;
            List<DocumentSnapshot> list2;
            Object objM7787constructorimpl;
            if (firebaseFirestoreException != null) {
                producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                return;
            }
            if (querySnapshot == null || (documents = querySnapshot.getDocuments()) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<DocumentSnapshot> list3 = documents;
                boolean z2 = false;
                ArrayList arrayList = new ArrayList();
                List<DocumentSnapshot> list4 = list3;
                for (DocumentSnapshot documentSnapshot : list4) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        list = list3;
                        try {
                            String id = documentSnapshot.getId();
                            z = z2;
                            try {
                                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                                String string = documentSnapshot.getString(HintConstants.AUTOFILL_HINT_NAME);
                                if (string == null) {
                                    string = "";
                                }
                                list2 = list4;
                                try {
                                    objM7787constructorimpl = Result.m7787constructorimpl(new CustomFoodTag(id, str, string));
                                } catch (Throwable th) {
                                    th = th;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                list2 = list4;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            z = z2;
                            list2 = list4;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        list = list3;
                        z = z2;
                        list2 = list4;
                    }
                    if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
                        objM7787constructorimpl = null;
                    }
                    CustomFoodTag customFoodTag = (CustomFoodTag) objM7787constructorimpl;
                    if (customFoodTag != null) {
                        arrayList.add(customFoodTag);
                    }
                    list3 = list;
                    z2 = z;
                    list4 = list2;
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
            C07481 c07481 = DigestiveRepositoryImpl.this.new C07481(this.$userId, continuation);
            c07481.L$0 = obj;
            return c07481;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends CustomFoodTag>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<CustomFoodTag>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<CustomFoodTag>> producerScope, Continuation<? super Unit> continuation) {
            return ((C07481) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                    CollectionReference collectionReferenceCustomTagsCol = DigestiveRepositoryImpl.this.customTagsCol(this.$userId);
                    final String str = this.$userId;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = collectionReferenceCustomTagsCol.addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getCustomTagsFlow$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            DigestiveRepositoryImpl.C07481.invokeSuspend$lambda$2(producerScope, str, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getCustomTagsFlow$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DigestiveRepositoryImpl.C07481.invokeSuspend$lambda$3(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getGasForDate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DigestiveRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/GasRecord;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getGasForDate$1", f = "DigestiveRepositoryImpl.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
    static final class C07491 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends GasRecord>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $date;
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07491(String str, String str2, Continuation<? super C07491> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$date = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(ProducerScope producerScope, DigestiveRepositoryImpl digestiveRepositoryImpl, String str, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List<DocumentSnapshot> documents;
            if (firebaseFirestoreException != null) {
                producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                return;
            }
            if (querySnapshot == null || (documents = querySnapshot.getDocuments()) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                ArrayList arrayList = new ArrayList();
                for (DocumentSnapshot documentSnapshot : documents) {
                    Intrinsics.checkNotNull(documentSnapshot);
                    GasRecord gasRecord = digestiveRepositoryImpl.toGasRecord(documentSnapshot, str);
                    if (gasRecord != null) {
                        arrayList.add(gasRecord);
                    }
                }
                arrayListEmptyList = arrayList;
            }
            producerScope.mo9292trySendJP2dKIU(arrayListEmptyList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07491 c07491 = DigestiveRepositoryImpl.this.new C07491(this.$userId, this.$date, continuation);
            c07491.L$0 = obj;
            return c07491;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends GasRecord>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<GasRecord>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<GasRecord>> producerScope, Continuation<? super Unit> continuation) {
            return ((C07491) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                    Query queryOrderBy = DigestiveRepositoryImpl.this.gasCol(this.$userId).whereEqualTo("date", this.$date).orderBy("time", Query.Direction.ASCENDING);
                    final DigestiveRepositoryImpl digestiveRepositoryImpl = DigestiveRepositoryImpl.this;
                    final String str = this.$userId;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = queryOrderBy.addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getGasForDate$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            DigestiveRepositoryImpl.C07491.invokeSuspend$lambda$1(producerScope, digestiveRepositoryImpl, str, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getGasForDate$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DigestiveRepositoryImpl.C07491.invokeSuspend$lambda$2(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getGasRecordsFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DigestiveRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/GasRecord;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getGasRecordsFlow$1", f = "DigestiveRepositoryImpl.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
    static final class C07501 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends GasRecord>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07501(String str, Continuation<? super C07501> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(ProducerScope producerScope, DigestiveRepositoryImpl digestiveRepositoryImpl, String str, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List<DocumentSnapshot> documents;
            if (firebaseFirestoreException != null) {
                producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                return;
            }
            if (querySnapshot == null || (documents = querySnapshot.getDocuments()) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                ArrayList arrayList = new ArrayList();
                for (DocumentSnapshot documentSnapshot : documents) {
                    Intrinsics.checkNotNull(documentSnapshot);
                    GasRecord gasRecord = digestiveRepositoryImpl.toGasRecord(documentSnapshot, str);
                    if (gasRecord != null) {
                        arrayList.add(gasRecord);
                    }
                }
                arrayListEmptyList = arrayList;
            }
            producerScope.mo9292trySendJP2dKIU(arrayListEmptyList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07501 c07501 = DigestiveRepositoryImpl.this.new C07501(this.$userId, continuation);
            c07501.L$0 = obj;
            return c07501;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends GasRecord>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<GasRecord>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<GasRecord>> producerScope, Continuation<? super Unit> continuation) {
            return ((C07501) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                    Query queryLimit = DigestiveRepositoryImpl.this.gasCol(this.$userId).orderBy("createdAt", Query.Direction.DESCENDING).limit(200L);
                    final DigestiveRepositoryImpl digestiveRepositoryImpl = DigestiveRepositoryImpl.this;
                    final String str = this.$userId;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = queryLimit.addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getGasRecordsFlow$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            DigestiveRepositoryImpl.C07501.invokeSuspend$lambda$1(producerScope, digestiveRepositoryImpl, str, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getGasRecordsFlow$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DigestiveRepositoryImpl.C07501.invokeSuspend$lambda$2(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getMealDigestiveDataFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DigestiveRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/foodrankchallenge/domain/model/MealDigestiveData;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getMealDigestiveDataFlow$1", f = "DigestiveRepositoryImpl.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
    static final class C07511 extends SuspendLambda implements Function2<ProducerScope<? super MealDigestiveData>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mealId;
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07511(String str, String str2, Continuation<? super C07511> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$mealId = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, DigestiveRepositoryImpl digestiveRepositoryImpl, String str, String str2, DocumentSnapshot documentSnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            if (firebaseFirestoreException != null) {
                producerScope.mo9292trySendJP2dKIU(null);
                return;
            }
            boolean z = false;
            if (documentSnapshot != null && documentSnapshot.exists()) {
                z = true;
            }
            producerScope.mo9292trySendJP2dKIU(z ? digestiveRepositoryImpl.toMealDigestiveData(documentSnapshot, str, str2) : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07511 c07511 = DigestiveRepositoryImpl.this.new C07511(this.$userId, this.$mealId, continuation);
            c07511.L$0 = obj;
            return c07511;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super MealDigestiveData> producerScope, Continuation<? super Unit> continuation) {
            return ((C07511) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    producerScope.mo9292trySendJP2dKIU(null);
                    DocumentReference documentReferenceDocument = DigestiveRepositoryImpl.this.mealDigestiveCol(this.$userId).document(this.$mealId);
                    final DigestiveRepositoryImpl digestiveRepositoryImpl = DigestiveRepositoryImpl.this;
                    final String str = this.$userId;
                    final String str2 = this.$mealId;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = documentReferenceDocument.addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getMealDigestiveDataFlow$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            DigestiveRepositoryImpl.C07511.invokeSuspend$lambda$0(producerScope, digestiveRepositoryImpl, str, str2, (DocumentSnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getMealDigestiveDataFlow$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DigestiveRepositoryImpl.C07511.invokeSuspend$lambda$1(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getPrivacySettings$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DigestiveRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/foodrankchallenge/domain/model/DigestivePrivacySettings;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getPrivacySettings$1", f = "DigestiveRepositoryImpl.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {})
    static final class C07521 extends SuspendLambda implements Function2<ProducerScope<? super DigestivePrivacySettings>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07521(String str, Continuation<? super C07521> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, DigestiveRepositoryImpl digestiveRepositoryImpl, DocumentSnapshot documentSnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            if (firebaseFirestoreException != null) {
                producerScope.mo9292trySendJP2dKIU(new DigestivePrivacySettings(false, null, false, false, false, false, false, false, false, false, false, 2047, null));
                return;
            }
            boolean z = false;
            if (documentSnapshot != null && documentSnapshot.exists()) {
                z = true;
            }
            if (z) {
                producerScope.mo9292trySendJP2dKIU(digestiveRepositoryImpl.toPrivacySettings(documentSnapshot));
            } else {
                producerScope.mo9292trySendJP2dKIU(new DigestivePrivacySettings(false, null, false, false, false, false, false, false, false, false, false, 2047, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07521 c07521 = DigestiveRepositoryImpl.this.new C07521(this.$userId, continuation);
            c07521.L$0 = obj;
            return c07521;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super DigestivePrivacySettings> producerScope, Continuation<? super Unit> continuation) {
            return ((C07521) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    producerScope.mo9292trySendJP2dKIU(new DigestivePrivacySettings(false, null, false, false, false, false, false, false, false, false, false, 2047, null));
                    DocumentReference documentReferencePrivacyDoc = DigestiveRepositoryImpl.this.privacyDoc(this.$userId);
                    final DigestiveRepositoryImpl digestiveRepositoryImpl = DigestiveRepositoryImpl.this;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = documentReferencePrivacyDoc.addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getPrivacySettings$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            DigestiveRepositoryImpl.C07521.invokeSuspend$lambda$0(producerScope, digestiveRepositoryImpl, (DocumentSnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getPrivacySettings$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DigestiveRepositoryImpl.C07521.invokeSuspend$lambda$1(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getSymptomsFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DigestiveRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/DigestiveSymptomRecord;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getSymptomsFlow$1", f = "DigestiveRepositoryImpl.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    static final class C07531 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends DigestiveSymptomRecord>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07531(String str, Continuation<? super C07531> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(ProducerScope producerScope, DigestiveRepositoryImpl digestiveRepositoryImpl, String str, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List<DocumentSnapshot> documents;
            if (firebaseFirestoreException != null) {
                producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                return;
            }
            if (querySnapshot == null || (documents = querySnapshot.getDocuments()) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                ArrayList arrayList = new ArrayList();
                for (DocumentSnapshot documentSnapshot : documents) {
                    Intrinsics.checkNotNull(documentSnapshot);
                    DigestiveSymptomRecord symptomRecord = digestiveRepositoryImpl.toSymptomRecord(documentSnapshot, str);
                    if (symptomRecord != null) {
                        arrayList.add(symptomRecord);
                    }
                }
                arrayListEmptyList = arrayList;
            }
            producerScope.mo9292trySendJP2dKIU(arrayListEmptyList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07531 c07531 = DigestiveRepositoryImpl.this.new C07531(this.$userId, continuation);
            c07531.L$0 = obj;
            return c07531;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends DigestiveSymptomRecord>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<DigestiveSymptomRecord>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<DigestiveSymptomRecord>> producerScope, Continuation<? super Unit> continuation) {
            return ((C07531) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                    Query queryLimit = DigestiveRepositoryImpl.this.symptomsCol(this.$userId).orderBy("createdAt", Query.Direction.DESCENDING).limit(200L);
                    final DigestiveRepositoryImpl digestiveRepositoryImpl = DigestiveRepositoryImpl.this;
                    final String str = this.$userId;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = queryLimit.addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getSymptomsFlow$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            DigestiveRepositoryImpl.C07531.invokeSuspend$lambda$1(producerScope, digestiveRepositoryImpl, str, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getSymptomsFlow$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DigestiveRepositoryImpl.C07531.invokeSuspend$lambda$2(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getSymptomsForDate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DigestiveRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/DigestiveSymptomRecord;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getSymptomsForDate$1", f = "DigestiveRepositoryImpl.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    static final class C07541 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends DigestiveSymptomRecord>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $date;
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07541(String str, String str2, Continuation<? super C07541> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$date = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(ProducerScope producerScope, DigestiveRepositoryImpl digestiveRepositoryImpl, String str, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List<DocumentSnapshot> documents;
            if (firebaseFirestoreException != null) {
                producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                return;
            }
            if (querySnapshot == null || (documents = querySnapshot.getDocuments()) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                ArrayList arrayList = new ArrayList();
                for (DocumentSnapshot documentSnapshot : documents) {
                    Intrinsics.checkNotNull(documentSnapshot);
                    DigestiveSymptomRecord symptomRecord = digestiveRepositoryImpl.toSymptomRecord(documentSnapshot, str);
                    if (symptomRecord != null) {
                        arrayList.add(symptomRecord);
                    }
                }
                arrayListEmptyList = arrayList;
            }
            producerScope.mo9292trySendJP2dKIU(arrayListEmptyList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07541 c07541 = DigestiveRepositoryImpl.this.new C07541(this.$userId, this.$date, continuation);
            c07541.L$0 = obj;
            return c07541;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends DigestiveSymptomRecord>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<DigestiveSymptomRecord>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<DigestiveSymptomRecord>> producerScope, Continuation<? super Unit> continuation) {
            return ((C07541) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    producerScope.mo9292trySendJP2dKIU(CollectionsKt.emptyList());
                    Query queryOrderBy = DigestiveRepositoryImpl.this.symptomsCol(this.$userId).whereEqualTo("date", this.$date).orderBy("time", Query.Direction.ASCENDING);
                    final DigestiveRepositoryImpl digestiveRepositoryImpl = DigestiveRepositoryImpl.this;
                    final String str = this.$userId;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = queryOrderBy.addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getSymptomsForDate$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            DigestiveRepositoryImpl.C07541.invokeSuspend$lambda$1(producerScope, digestiveRepositoryImpl, str, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.DigestiveRepositoryImpl$getSymptomsForDate$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DigestiveRepositoryImpl.C07541.invokeSuspend$lambda$2(listenerRegistrationAddSnapshotListener);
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
    public DigestiveRepositoryImpl(FirebaseFirestore firestore) {
        Intrinsics.checkNotNullParameter(firestore, "firestore");
        this.firestore = firestore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionReference bowelCol(String userId) {
        CollectionReference collectionReferenceCollection = this.firestore.collection("users").document(userId).collection("bowelMovements");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionReference customTagsCol(String userId) {
        CollectionReference collectionReferenceCollection = this.firestore.collection("users").document(userId).collection("customFoodTags");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionReference gasCol(String userId) {
        CollectionReference collectionReferenceCollection = this.firestore.collection("users").document(userId).collection("gasRecords");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionReference mealDigestiveCol(String userId) {
        CollectionReference collectionReferenceCollection = this.firestore.collection("users").document(userId).collection("mealDigestiveData");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DocumentReference privacyDoc(String userId) {
        DocumentReference documentReferenceDocument = this.firestore.collection("users").document(userId).collection("digestivePrivacy").document("settings");
        Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
        return documentReferenceDocument;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionReference symptomsCol(String userId) {
        CollectionReference collectionReferenceCollection = this.firestore.collection("users").document(userId).collection("digestiveSymptoms");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BowelMovementRecord toBowelRecord(DocumentSnapshot documentSnapshot, String str) {
        Object objM7787constructorimpl;
        Object objM7787constructorimpl2;
        Object objM7787constructorimpl3;
        Object objM7787constructorimpl4;
        Date date;
        try {
            Result.Companion companion = Result.INSTANCE;
            String id = documentSnapshot.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String string = documentSnapshot.getString("date");
            String str2 = string == null ? "" : string;
            String string2 = documentSnapshot.getString("time");
            String str3 = string2 == null ? "" : string2;
            Long l = documentSnapshot.getLong("bristolType");
            int iLongValue = (int) (l != null ? l.longValue() : 4L);
            try {
                Result.Companion companion2 = Result.INSTANCE;
                String string3 = documentSnapshot.getString("quantity");
                if (string3 == null) {
                    string3 = "";
                }
                objM7787constructorimpl2 = Result.m7787constructorimpl(BowelQuantity.valueOf(string3));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM7787constructorimpl2 = Result.m7787constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m7790exceptionOrNullimpl(objM7787constructorimpl2) != null) {
                objM7787constructorimpl2 = BowelQuantity.NORMAL;
            }
            BowelQuantity bowelQuantity = (BowelQuantity) objM7787constructorimpl2;
            try {
                Result.Companion companion4 = Result.INSTANCE;
                String string4 = documentSnapshot.getString("color");
                if (string4 == null) {
                    string4 = "";
                }
                objM7787constructorimpl3 = Result.m7787constructorimpl(BowelColor.valueOf(string4));
            } catch (Throwable th2) {
                Result.Companion companion5 = Result.INSTANCE;
                objM7787constructorimpl3 = Result.m7787constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m7790exceptionOrNullimpl(objM7787constructorimpl3) != null) {
                objM7787constructorimpl3 = BowelColor.BROWN;
            }
            BowelColor bowelColor = (BowelColor) objM7787constructorimpl3;
            try {
                Result.Companion companion6 = Result.INSTANCE;
                String string5 = documentSnapshot.getString("smell");
                if (string5 == null) {
                    string5 = "";
                }
                objM7787constructorimpl4 = Result.m7787constructorimpl(SmellIntensity.valueOf(string5));
            } catch (Throwable th3) {
                Result.Companion companion7 = Result.INSTANCE;
                objM7787constructorimpl4 = Result.m7787constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m7790exceptionOrNullimpl(objM7787constructorimpl4) != null) {
                objM7787constructorimpl4 = SmellIntensity.NORMAL;
            }
            SmellIntensity smellIntensity = (SmellIntensity) objM7787constructorimpl4;
            Boolean bool = documentSnapshot.getBoolean("urgency");
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Long l2 = documentSnapshot.getLong("pain");
            int iLongValue2 = (int) (l2 != null ? l2.longValue() : 0L);
            Long l3 = documentSnapshot.getLong("straining");
            int iLongValue3 = (int) (l3 != null ? l3.longValue() : 0L);
            Boolean bool2 = documentSnapshot.getBoolean("incomplete");
            boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
            Boolean bool3 = documentSnapshot.getBoolean("blood");
            boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
            Boolean bool4 = documentSnapshot.getBoolean("mucus");
            boolean zBooleanValue4 = bool4 != null ? bool4.booleanValue() : false;
            String string6 = documentSnapshot.getString("photoPath");
            Boolean bool5 = documentSnapshot.getBoolean("photoUploaded");
            boolean zBooleanValue5 = bool5 != null ? bool5.booleanValue() : false;
            String string7 = documentSnapshot.getString("notes");
            String str4 = string7 == null ? "" : string7;
            Timestamp timestamp = documentSnapshot.getTimestamp("createdAt");
            if (timestamp == null || (date = timestamp.toDate()) == null) {
                date = new Date();
            }
            objM7787constructorimpl = Result.m7787constructorimpl(new BowelMovementRecord(id, str, str2, str3, iLongValue, bowelQuantity, bowelColor, smellIntensity, zBooleanValue, iLongValue2, iLongValue3, zBooleanValue2, zBooleanValue3, zBooleanValue4, string6, zBooleanValue5, str4, date));
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th4));
        }
        if (Result.m7793isFailureimpl(objM7787constructorimpl)) {
            objM7787constructorimpl = null;
        }
        return (BowelMovementRecord) objM7787constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GasRecord toGasRecord(DocumentSnapshot documentSnapshot, String str) {
        Object objM7787constructorimpl;
        Object objM7787constructorimpl2;
        Object objM7787constructorimpl3;
        Object objM7787constructorimpl4;
        Date date;
        try {
            Result.Companion companion = Result.INSTANCE;
            String id = documentSnapshot.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String string = documentSnapshot.getString("date");
            String str2 = string == null ? "" : string;
            String string2 = documentSnapshot.getString("time");
            String str3 = string2 == null ? "" : string2;
            Long l = documentSnapshot.getLong("frequency");
            int iLongValue = (int) (l != null ? l.longValue() : 1L);
            Long l2 = documentSnapshot.getLong("intensity");
            int iLongValue2 = (int) (l2 != null ? l2.longValue() : 5L);
            try {
                Result.Companion companion2 = Result.INSTANCE;
                String string3 = documentSnapshot.getString("smell");
                if (string3 == null) {
                    string3 = "";
                }
                objM7787constructorimpl2 = Result.m7787constructorimpl(GasSmell.valueOf(string3));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM7787constructorimpl2 = Result.m7787constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m7790exceptionOrNullimpl(objM7787constructorimpl2) != null) {
                objM7787constructorimpl2 = GasSmell.MILD;
            }
            GasSmell gasSmell = (GasSmell) objM7787constructorimpl2;
            Boolean bool = documentSnapshot.getBoolean("hasSound");
            boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
            try {
                Result.Companion companion4 = Result.INSTANCE;
                String string4 = documentSnapshot.getString("volume");
                if (string4 == null) {
                    string4 = "";
                }
                objM7787constructorimpl3 = Result.m7787constructorimpl(GasVolume.valueOf(string4));
            } catch (Throwable th2) {
                Result.Companion companion5 = Result.INSTANCE;
                objM7787constructorimpl3 = Result.m7787constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m7790exceptionOrNullimpl(objM7787constructorimpl3) != null) {
                objM7787constructorimpl3 = GasVolume.MEDIUM;
            }
            GasVolume gasVolume = (GasVolume) objM7787constructorimpl3;
            try {
                Result.Companion companion6 = Result.INSTANCE;
                String string5 = documentSnapshot.getString("type");
                if (string5 == null) {
                    string5 = "";
                }
                objM7787constructorimpl4 = Result.m7787constructorimpl(GasType.valueOf(string5));
            } catch (Throwable th3) {
                Result.Companion companion7 = Result.INSTANCE;
                objM7787constructorimpl4 = Result.m7787constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m7790exceptionOrNullimpl(objM7787constructorimpl4) != null) {
                objM7787constructorimpl4 = GasType.LOUD_ODORLESS;
            }
            GasType gasType = (GasType) objM7787constructorimpl4;
            Boolean bool2 = documentSnapshot.getBoolean("hasPain");
            boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
            Boolean bool3 = documentSnapshot.getBoolean("hasBloating");
            boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
            Boolean bool4 = documentSnapshot.getBoolean("hasRelief");
            boolean zBooleanValue4 = bool4 != null ? bool4.booleanValue() : false;
            Boolean bool5 = documentSnapshot.getBoolean("hasUrgency");
            boolean zBooleanValue5 = bool5 != null ? bool5.booleanValue() : false;
            String string6 = documentSnapshot.getString("relatedMealId");
            Long l3 = documentSnapshot.getLong("minutesAfterMeal");
            Integer numValueOf = l3 != null ? Integer.valueOf((int) l3.longValue()) : null;
            String string7 = documentSnapshot.getString("notes");
            String str4 = string7 == null ? "" : string7;
            Timestamp timestamp = documentSnapshot.getTimestamp("createdAt");
            if (timestamp == null || (date = timestamp.toDate()) == null) {
                date = new Date();
            }
            objM7787constructorimpl = Result.m7787constructorimpl(new GasRecord(id, str, str2, str3, iLongValue, iLongValue2, gasSmell, zBooleanValue, gasVolume, gasType, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, string6, numValueOf, str4, date));
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th4));
        }
        return (GasRecord) (Result.m7793isFailureimpl(objM7787constructorimpl) ? null : objM7787constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MealDigestiveData toMealDigestiveData(DocumentSnapshot documentSnapshot, String str, String str2) {
        Object objM7787constructorimpl;
        Object objM7787constructorimpl2;
        Date date;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object obj = documentSnapshot.get("tagIds");
            List listEmptyList = obj instanceof List ? (List) obj : null;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list = listEmptyList;
            Object obj2 = documentSnapshot.get("customTagNames");
            List listEmptyList2 = obj2 instanceof List ? (List) obj2 : null;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            List list2 = listEmptyList2;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                String string = documentSnapshot.getString("quantity");
                if (string == null) {
                    string = "";
                }
                objM7787constructorimpl2 = Result.m7787constructorimpl(MealQuantity.valueOf(string));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM7787constructorimpl2 = Result.m7787constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m7790exceptionOrNullimpl(objM7787constructorimpl2) != null) {
                objM7787constructorimpl2 = MealQuantity.NORMAL;
            }
            MealQuantity mealQuantity = (MealQuantity) objM7787constructorimpl2;
            Long l = documentSnapshot.getLong("satiety");
            int iLongValue = (int) (l != null ? l.longValue() : 5L);
            Long l2 = documentSnapshot.getLong("perceivedDigestion");
            Integer numValueOf = l2 != null ? Integer.valueOf((int) l2.longValue()) : null;
            Long l3 = documentSnapshot.getLong("inflammatoryIndex");
            int iLongValue2 = (int) (l3 != null ? l3.longValue() : 0L);
            Long l4 = documentSnapshot.getLong("digestiveIndex");
            int iLongValue3 = (int) (l4 != null ? l4.longValue() : 0L);
            Timestamp timestamp = documentSnapshot.getTimestamp("updatedAt");
            if (timestamp == null || (date = timestamp.toDate()) == null) {
                date = new Date();
            }
            objM7787constructorimpl = Result.m7787constructorimpl(new MealDigestiveData(str2, str, list, list2, mealQuantity, iLongValue, numValueOf, iLongValue2, iLongValue3, date));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m7790exceptionOrNullimpl(objM7787constructorimpl) != null) {
            objM7787constructorimpl = new MealDigestiveData(str2, str, null, null, null, 0, null, 0, 0, null, PointerIconCompat.TYPE_GRAB, null);
        }
        return (MealDigestiveData) objM7787constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DigestivePrivacySettings toPrivacySettings(DocumentSnapshot documentSnapshot) {
        Object objM7787constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Boolean bool = documentSnapshot.getBoolean("shareWithPartner");
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            String string = documentSnapshot.getString("partnerUserId");
            Boolean bool2 = documentSnapshot.getBoolean("shareMeals");
            boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
            Boolean bool3 = documentSnapshot.getBoolean("shareMealPhotos");
            boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
            Boolean bool4 = documentSnapshot.getBoolean("shareSymptoms");
            boolean zBooleanValue4 = bool4 != null ? bool4.booleanValue() : false;
            Boolean bool5 = documentSnapshot.getBoolean("shareBowelCount");
            boolean zBooleanValue5 = bool5 != null ? bool5.booleanValue() : false;
            Boolean bool6 = documentSnapshot.getBoolean("shareBristol");
            boolean zBooleanValue6 = bool6 != null ? bool6.booleanValue() : false;
            Boolean bool7 = documentSnapshot.getBoolean("shareBowelPhotos");
            boolean zBooleanValue7 = bool7 != null ? bool7.booleanValue() : false;
            Boolean bool8 = documentSnapshot.getBoolean("shareGas");
            boolean zBooleanValue8 = bool8 != null ? bool8.booleanValue() : false;
            Boolean bool9 = documentSnapshot.getBoolean("shareStatistics");
            boolean zBooleanValue9 = bool9 != null ? bool9.booleanValue() : false;
            Boolean bool10 = documentSnapshot.getBoolean("shareComments");
            objM7787constructorimpl = Result.m7787constructorimpl(new DigestivePrivacySettings(zBooleanValue, string, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, zBooleanValue6, zBooleanValue7, zBooleanValue8, zBooleanValue9, bool10 != null ? bool10.booleanValue() : false));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m7790exceptionOrNullimpl(objM7787constructorimpl) != null) {
            objM7787constructorimpl = new DigestivePrivacySettings(false, null, false, false, false, false, false, false, false, false, false, 2047, null);
        }
        return (DigestivePrivacySettings) objM7787constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DigestiveSymptomRecord toSymptomRecord(DocumentSnapshot documentSnapshot, String str) {
        Object objM7787constructorimpl;
        List listEmptyList;
        String str2;
        LinkedHashMap linkedHashMapEmptyMap;
        Date date;
        Object objM7787constructorimpl2;
        try {
            Result.Companion companion = Result.INSTANCE;
            boolean z = false;
            String id = documentSnapshot.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String string = documentSnapshot.getString("date");
            String str3 = "";
            String str4 = string == null ? "" : string;
            String string2 = documentSnapshot.getString("time");
            String str5 = string2 == null ? "" : string2;
            Object obj = documentSnapshot.get("symptoms");
            List list = obj instanceof List ? (List) obj : null;
            if (list != null) {
                List<String> list2 = list;
                ArrayList arrayList = new ArrayList();
                for (String str6 : list2) {
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM7787constructorimpl2 = Result.m7787constructorimpl(DigestiveSymptomType.valueOf(str6));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM7787constructorimpl2 = Result.m7787constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m7793isFailureimpl(objM7787constructorimpl2)) {
                        objM7787constructorimpl2 = null;
                    }
                    DigestiveSymptomType digestiveSymptomType = (DigestiveSymptomType) objM7787constructorimpl2;
                    if (digestiveSymptomType != null) {
                        arrayList.add(digestiveSymptomType);
                    }
                }
                listEmptyList = arrayList;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            Object obj2 = documentSnapshot.get("intensities");
            Map map = obj2 instanceof Map ? (Map) obj2 : null;
            if (map != null) {
                linkedHashMapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                for (Object obj3 : map.entrySet()) {
                    linkedHashMapEmptyMap.put(((Map.Entry) obj3).getKey(), Integer.valueOf((int) ((Number) ((Map.Entry) obj3).getValue()).longValue()));
                    z = z;
                    str3 = str3;
                }
                str2 = str3;
            } else {
                str2 = "";
                linkedHashMapEmptyMap = MapsKt.emptyMap();
            }
            Long l = documentSnapshot.getLong("durationMinutes");
            Integer numValueOf = l != null ? Integer.valueOf((int) l.longValue()) : null;
            String string3 = documentSnapshot.getString("relatedMealId");
            Long l2 = documentSnapshot.getLong("minutesAfterMeal");
            Integer numValueOf2 = l2 != null ? Integer.valueOf((int) l2.longValue()) : null;
            Long l3 = documentSnapshot.getLong("stressLevel");
            Integer numValueOf3 = l3 != null ? Integer.valueOf((int) l3.longValue()) : null;
            String string4 = documentSnapshot.getString("medication");
            String str7 = string4 == null ? str2 : string4;
            String string5 = documentSnapshot.getString("notes");
            String str8 = string5 == null ? str2 : string5;
            Timestamp timestamp = documentSnapshot.getTimestamp("createdAt");
            if (timestamp == null || (date = timestamp.toDate()) == null) {
                date = new Date();
            }
            objM7787constructorimpl = Result.m7787constructorimpl(new DigestiveSymptomRecord(id, str, str4, str5, listEmptyList, linkedHashMapEmptyMap, numValueOf, string3, numValueOf2, numValueOf3, str7, str8, date));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th2));
        }
        return (DigestiveSymptomRecord) (Result.m7793isFailureimpl(objM7787constructorimpl) ? null : objM7787constructorimpl);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    /* JADX INFO: renamed from: deleteBowelMovement-0E7RQCE, reason: not valid java name */
    public Object mo7085deleteBowelMovement0E7RQCE(String str, String str2, Continuation<? super Result<Unit>> continuation) {
        DigestiveRepositoryImpl$deleteBowelMovement$1 digestiveRepositoryImpl$deleteBowelMovement$1;
        if (continuation instanceof DigestiveRepositoryImpl$deleteBowelMovement$1) {
            digestiveRepositoryImpl$deleteBowelMovement$1 = (DigestiveRepositoryImpl$deleteBowelMovement$1) continuation;
            if ((digestiveRepositoryImpl$deleteBowelMovement$1.label & Integer.MIN_VALUE) != 0) {
                digestiveRepositoryImpl$deleteBowelMovement$1.label -= Integer.MIN_VALUE;
            } else {
                digestiveRepositoryImpl$deleteBowelMovement$1 = new DigestiveRepositoryImpl$deleteBowelMovement$1(this, continuation);
            }
        } else {
            digestiveRepositoryImpl$deleteBowelMovement$1 = new DigestiveRepositoryImpl$deleteBowelMovement$1(this, continuation);
        }
        Object obj = digestiveRepositoryImpl$deleteBowelMovement$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (digestiveRepositoryImpl$deleteBowelMovement$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<Void> taskDelete = bowelCol(str).document(str2).delete();
                    Intrinsics.checkNotNullExpressionValue(taskDelete, "delete(...)");
                    digestiveRepositoryImpl$deleteBowelMovement$1.label = 1;
                    if (TasksKt.await(taskDelete, digestiveRepositoryImpl$deleteBowelMovement$1) == coroutine_suspended) {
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
    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    /* JADX INFO: renamed from: deleteCustomTag-0E7RQCE, reason: not valid java name */
    public Object mo7086deleteCustomTag0E7RQCE(String str, String str2, Continuation<? super Result<Unit>> continuation) {
        DigestiveRepositoryImpl$deleteCustomTag$1 digestiveRepositoryImpl$deleteCustomTag$1;
        if (continuation instanceof DigestiveRepositoryImpl$deleteCustomTag$1) {
            digestiveRepositoryImpl$deleteCustomTag$1 = (DigestiveRepositoryImpl$deleteCustomTag$1) continuation;
            if ((digestiveRepositoryImpl$deleteCustomTag$1.label & Integer.MIN_VALUE) != 0) {
                digestiveRepositoryImpl$deleteCustomTag$1.label -= Integer.MIN_VALUE;
            } else {
                digestiveRepositoryImpl$deleteCustomTag$1 = new DigestiveRepositoryImpl$deleteCustomTag$1(this, continuation);
            }
        } else {
            digestiveRepositoryImpl$deleteCustomTag$1 = new DigestiveRepositoryImpl$deleteCustomTag$1(this, continuation);
        }
        Object obj = digestiveRepositoryImpl$deleteCustomTag$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (digestiveRepositoryImpl$deleteCustomTag$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<Void> taskDelete = customTagsCol(str).document(str2).delete();
                    Intrinsics.checkNotNullExpressionValue(taskDelete, "delete(...)");
                    digestiveRepositoryImpl$deleteCustomTag$1.label = 1;
                    if (TasksKt.await(taskDelete, digestiveRepositoryImpl$deleteCustomTag$1) == coroutine_suspended) {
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
    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    /* JADX INFO: renamed from: deleteGasRecord-0E7RQCE, reason: not valid java name */
    public Object mo7087deleteGasRecord0E7RQCE(String str, String str2, Continuation<? super Result<Unit>> continuation) {
        DigestiveRepositoryImpl$deleteGasRecord$1 digestiveRepositoryImpl$deleteGasRecord$1;
        if (continuation instanceof DigestiveRepositoryImpl$deleteGasRecord$1) {
            digestiveRepositoryImpl$deleteGasRecord$1 = (DigestiveRepositoryImpl$deleteGasRecord$1) continuation;
            if ((digestiveRepositoryImpl$deleteGasRecord$1.label & Integer.MIN_VALUE) != 0) {
                digestiveRepositoryImpl$deleteGasRecord$1.label -= Integer.MIN_VALUE;
            } else {
                digestiveRepositoryImpl$deleteGasRecord$1 = new DigestiveRepositoryImpl$deleteGasRecord$1(this, continuation);
            }
        } else {
            digestiveRepositoryImpl$deleteGasRecord$1 = new DigestiveRepositoryImpl$deleteGasRecord$1(this, continuation);
        }
        Object obj = digestiveRepositoryImpl$deleteGasRecord$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (digestiveRepositoryImpl$deleteGasRecord$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<Void> taskDelete = gasCol(str).document(str2).delete();
                    Intrinsics.checkNotNullExpressionValue(taskDelete, "delete(...)");
                    digestiveRepositoryImpl$deleteGasRecord$1.label = 1;
                    if (TasksKt.await(taskDelete, digestiveRepositoryImpl$deleteGasRecord$1) == coroutine_suspended) {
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
    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    /* JADX INFO: renamed from: deleteSymptom-0E7RQCE, reason: not valid java name */
    public Object mo7088deleteSymptom0E7RQCE(String str, String str2, Continuation<? super Result<Unit>> continuation) {
        DigestiveRepositoryImpl$deleteSymptom$1 digestiveRepositoryImpl$deleteSymptom$1;
        if (continuation instanceof DigestiveRepositoryImpl$deleteSymptom$1) {
            digestiveRepositoryImpl$deleteSymptom$1 = (DigestiveRepositoryImpl$deleteSymptom$1) continuation;
            if ((digestiveRepositoryImpl$deleteSymptom$1.label & Integer.MIN_VALUE) != 0) {
                digestiveRepositoryImpl$deleteSymptom$1.label -= Integer.MIN_VALUE;
            } else {
                digestiveRepositoryImpl$deleteSymptom$1 = new DigestiveRepositoryImpl$deleteSymptom$1(this, continuation);
            }
        } else {
            digestiveRepositoryImpl$deleteSymptom$1 = new DigestiveRepositoryImpl$deleteSymptom$1(this, continuation);
        }
        Object obj = digestiveRepositoryImpl$deleteSymptom$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (digestiveRepositoryImpl$deleteSymptom$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<Void> taskDelete = symptomsCol(str).document(str2).delete();
                    Intrinsics.checkNotNullExpressionValue(taskDelete, "delete(...)");
                    digestiveRepositoryImpl$deleteSymptom$1.label = 1;
                    if (TasksKt.await(taskDelete, digestiveRepositoryImpl$deleteSymptom$1) == coroutine_suspended) {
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

    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    public Flow<List<BowelMovementRecord>> getBowelForDate(String userId, String date) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        return FlowKt.callbackFlow(new AnonymousClass1(userId, date, null));
    }

    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    public Flow<List<BowelMovementRecord>> getBowelMovementsFlow(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return FlowKt.callbackFlow(new C07471(userId, null));
    }

    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    public Flow<List<CustomFoodTag>> getCustomTagsFlow(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return FlowKt.callbackFlow(new C07481(userId, null));
    }

    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    public Flow<List<GasRecord>> getGasForDate(String userId, String date) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        return FlowKt.callbackFlow(new C07491(userId, date, null));
    }

    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    public Flow<List<GasRecord>> getGasRecordsFlow(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return FlowKt.callbackFlow(new C07501(userId, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    /* JADX INFO: renamed from: getMealDigestiveData-0E7RQCE, reason: not valid java name */
    public Object mo7089getMealDigestiveData0E7RQCE(String str, String str2, Continuation<? super Result<MealDigestiveData>> continuation) {
        DigestiveRepositoryImpl$getMealDigestiveData$1 digestiveRepositoryImpl$getMealDigestiveData$1;
        Object objAwait;
        String str3;
        DigestiveRepositoryImpl digestiveRepositoryImpl;
        String str4;
        MealDigestiveData mealDigestiveData;
        if (continuation instanceof DigestiveRepositoryImpl$getMealDigestiveData$1) {
            digestiveRepositoryImpl$getMealDigestiveData$1 = (DigestiveRepositoryImpl$getMealDigestiveData$1) continuation;
            if ((digestiveRepositoryImpl$getMealDigestiveData$1.label & Integer.MIN_VALUE) != 0) {
                digestiveRepositoryImpl$getMealDigestiveData$1.label -= Integer.MIN_VALUE;
            } else {
                digestiveRepositoryImpl$getMealDigestiveData$1 = new DigestiveRepositoryImpl$getMealDigestiveData$1(this, continuation);
            }
        } else {
            digestiveRepositoryImpl$getMealDigestiveData$1 = new DigestiveRepositoryImpl$getMealDigestiveData$1(this, continuation);
        }
        Object obj = digestiveRepositoryImpl$getMealDigestiveData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (digestiveRepositoryImpl$getMealDigestiveData$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    DigestiveRepositoryImpl digestiveRepositoryImpl2 = this;
                    Task<DocumentSnapshot> task = digestiveRepositoryImpl2.mealDigestiveCol(str).document(str2).get();
                    Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                    digestiveRepositoryImpl$getMealDigestiveData$1.L$0 = str;
                    digestiveRepositoryImpl$getMealDigestiveData$1.L$1 = str2;
                    digestiveRepositoryImpl$getMealDigestiveData$1.L$2 = digestiveRepositoryImpl2;
                    digestiveRepositoryImpl$getMealDigestiveData$1.label = 1;
                    objAwait = TasksKt.await(task, digestiveRepositoryImpl$getMealDigestiveData$1);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str3 = str2;
                    digestiveRepositoryImpl = digestiveRepositoryImpl2;
                    str4 = str;
                    break;
                case 1:
                    digestiveRepositoryImpl = (DigestiveRepositoryImpl) digestiveRepositoryImpl$getMealDigestiveData$1.L$2;
                    str3 = (String) digestiveRepositoryImpl$getMealDigestiveData$1.L$1;
                    str4 = (String) digestiveRepositoryImpl$getMealDigestiveData$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            DocumentSnapshot documentSnapshot = (DocumentSnapshot) objAwait;
            if (documentSnapshot.exists()) {
                Intrinsics.checkNotNull(documentSnapshot);
                mealDigestiveData = digestiveRepositoryImpl.toMealDigestiveData(documentSnapshot, str4, str3);
            } else {
                mealDigestiveData = null;
            }
            return Result.m7787constructorimpl(mealDigestiveData);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    public Flow<MealDigestiveData> getMealDigestiveDataFlow(String userId, String mealId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(mealId, "mealId");
        return FlowKt.callbackFlow(new C07511(userId, mealId, null));
    }

    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    public Flow<DigestivePrivacySettings> getPrivacySettings(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return FlowKt.callbackFlow(new C07521(userId, null));
    }

    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    public Flow<List<DigestiveSymptomRecord>> getSymptomsFlow(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return FlowKt.callbackFlow(new C07531(userId, null));
    }

    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    public Flow<List<DigestiveSymptomRecord>> getSymptomsForDate(String userId, String date) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(date, "date");
        return FlowKt.callbackFlow(new C07541(userId, date, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    /* JADX INFO: renamed from: saveBowelMovement-0E7RQCE, reason: not valid java name */
    public Object mo7090saveBowelMovement0E7RQCE(String str, BowelMovementRecord bowelMovementRecord, Continuation<? super Result<Unit>> continuation) {
        DigestiveRepositoryImpl$saveBowelMovement$1 digestiveRepositoryImpl$saveBowelMovement$1;
        if (continuation instanceof DigestiveRepositoryImpl$saveBowelMovement$1) {
            digestiveRepositoryImpl$saveBowelMovement$1 = (DigestiveRepositoryImpl$saveBowelMovement$1) continuation;
            if ((digestiveRepositoryImpl$saveBowelMovement$1.label & Integer.MIN_VALUE) != 0) {
                digestiveRepositoryImpl$saveBowelMovement$1.label -= Integer.MIN_VALUE;
            } else {
                digestiveRepositoryImpl$saveBowelMovement$1 = new DigestiveRepositoryImpl$saveBowelMovement$1(this, continuation);
            }
        } else {
            digestiveRepositoryImpl$saveBowelMovement$1 = new DigestiveRepositoryImpl$saveBowelMovement$1(this, continuation);
        }
        Object obj = digestiveRepositoryImpl$saveBowelMovement$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (digestiveRepositoryImpl$saveBowelMovement$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    DigestiveRepositoryImpl digestiveRepositoryImpl = this;
                    String id = bowelMovementRecord.getId();
                    if (id.length() == 0) {
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        id = string;
                    }
                    String str2 = id;
                    Task<Void> task = digestiveRepositoryImpl.bowelCol(str).document(str2).set(MapsKt.mapOf(TuplesKt.to("id", str2), TuplesKt.to("userId", str), TuplesKt.to("date", bowelMovementRecord.getDate()), TuplesKt.to("time", bowelMovementRecord.getTime()), TuplesKt.to("bristolType", Boxing.boxInt(bowelMovementRecord.getBristolType())), TuplesKt.to("quantity", bowelMovementRecord.getQuantity().name()), TuplesKt.to("color", bowelMovementRecord.getColor().name()), TuplesKt.to("smell", bowelMovementRecord.getSmell().name()), TuplesKt.to("urgency", Boxing.boxBoolean(bowelMovementRecord.getUrgency())), TuplesKt.to("pain", Boxing.boxInt(bowelMovementRecord.getPain())), TuplesKt.to("straining", Boxing.boxInt(bowelMovementRecord.getStraining())), TuplesKt.to("incomplete", Boxing.boxBoolean(bowelMovementRecord.getIncomplete())), TuplesKt.to("blood", Boxing.boxBoolean(bowelMovementRecord.getBlood())), TuplesKt.to("mucus", Boxing.boxBoolean(bowelMovementRecord.getMucus())), TuplesKt.to("photoPath", bowelMovementRecord.getPhotoPath()), TuplesKt.to("photoUploaded", Boxing.boxBoolean(bowelMovementRecord.getPhotoUploaded())), TuplesKt.to("notes", bowelMovementRecord.getNotes()), TuplesKt.to("createdAt", Timestamp.INSTANCE.now())));
                    Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                    digestiveRepositoryImpl$saveBowelMovement$1.label = 1;
                    if (TasksKt.await(task, digestiveRepositoryImpl$saveBowelMovement$1) == coroutine_suspended) {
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
    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    /* JADX INFO: renamed from: saveCustomTag-0E7RQCE, reason: not valid java name */
    public Object mo7091saveCustomTag0E7RQCE(String str, CustomFoodTag customFoodTag, Continuation<? super Result<Unit>> continuation) {
        DigestiveRepositoryImpl$saveCustomTag$1 digestiveRepositoryImpl$saveCustomTag$1;
        if (continuation instanceof DigestiveRepositoryImpl$saveCustomTag$1) {
            digestiveRepositoryImpl$saveCustomTag$1 = (DigestiveRepositoryImpl$saveCustomTag$1) continuation;
            if ((digestiveRepositoryImpl$saveCustomTag$1.label & Integer.MIN_VALUE) != 0) {
                digestiveRepositoryImpl$saveCustomTag$1.label -= Integer.MIN_VALUE;
            } else {
                digestiveRepositoryImpl$saveCustomTag$1 = new DigestiveRepositoryImpl$saveCustomTag$1(this, continuation);
            }
        } else {
            digestiveRepositoryImpl$saveCustomTag$1 = new DigestiveRepositoryImpl$saveCustomTag$1(this, continuation);
        }
        Object obj = digestiveRepositoryImpl$saveCustomTag$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (digestiveRepositoryImpl$saveCustomTag$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    DigestiveRepositoryImpl digestiveRepositoryImpl = this;
                    if (!StringsKt.isBlank(customFoodTag.getName())) {
                        String id = customFoodTag.getId();
                        if (id.length() == 0) {
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            id = string;
                        }
                        String str2 = id;
                        Task<Void> task = digestiveRepositoryImpl.customTagsCol(str).document(str2).set(MapsKt.mapOf(TuplesKt.to("id", str2), TuplesKt.to(HintConstants.AUTOFILL_HINT_NAME, StringsKt.trim((CharSequence) customFoodTag.getName()).toString())));
                        Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                        digestiveRepositoryImpl$saveCustomTag$1.label = 1;
                        if (TasksKt.await(task, digestiveRepositoryImpl$saveCustomTag$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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
    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    /* JADX INFO: renamed from: saveGasRecord-0E7RQCE, reason: not valid java name */
    public Object mo7092saveGasRecord0E7RQCE(String str, GasRecord gasRecord, Continuation<? super Result<Unit>> continuation) {
        DigestiveRepositoryImpl$saveGasRecord$1 digestiveRepositoryImpl$saveGasRecord$1;
        if (continuation instanceof DigestiveRepositoryImpl$saveGasRecord$1) {
            digestiveRepositoryImpl$saveGasRecord$1 = (DigestiveRepositoryImpl$saveGasRecord$1) continuation;
            if ((digestiveRepositoryImpl$saveGasRecord$1.label & Integer.MIN_VALUE) != 0) {
                digestiveRepositoryImpl$saveGasRecord$1.label -= Integer.MIN_VALUE;
            } else {
                digestiveRepositoryImpl$saveGasRecord$1 = new DigestiveRepositoryImpl$saveGasRecord$1(this, continuation);
            }
        } else {
            digestiveRepositoryImpl$saveGasRecord$1 = new DigestiveRepositoryImpl$saveGasRecord$1(this, continuation);
        }
        Object obj = digestiveRepositoryImpl$saveGasRecord$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (digestiveRepositoryImpl$saveGasRecord$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    DigestiveRepositoryImpl digestiveRepositoryImpl = this;
                    String id = gasRecord.getId();
                    if (id.length() == 0) {
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        id = string;
                    }
                    String str2 = id;
                    Task<Void> task = digestiveRepositoryImpl.gasCol(str).document(str2).set(MapsKt.mapOf(TuplesKt.to("id", str2), TuplesKt.to("userId", str), TuplesKt.to("date", gasRecord.getDate()), TuplesKt.to("time", gasRecord.getTime()), TuplesKt.to("frequency", Boxing.boxInt(gasRecord.getFrequency())), TuplesKt.to("intensity", Boxing.boxInt(gasRecord.getIntensity())), TuplesKt.to("smell", gasRecord.getSmell().name()), TuplesKt.to("hasSound", Boxing.boxBoolean(gasRecord.getHasSound())), TuplesKt.to("volume", gasRecord.getVolume().name()), TuplesKt.to("type", gasRecord.getType().name()), TuplesKt.to("hasPain", Boxing.boxBoolean(gasRecord.getHasPain())), TuplesKt.to("hasBloating", Boxing.boxBoolean(gasRecord.getHasBloating())), TuplesKt.to("hasRelief", Boxing.boxBoolean(gasRecord.getHasRelief())), TuplesKt.to("hasUrgency", Boxing.boxBoolean(gasRecord.getHasUrgency())), TuplesKt.to("relatedMealId", gasRecord.getRelatedMealId()), TuplesKt.to("minutesAfterMeal", gasRecord.getMinutesAfterMeal()), TuplesKt.to("notes", gasRecord.getNotes()), TuplesKt.to("createdAt", Timestamp.INSTANCE.now())));
                    Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                    digestiveRepositoryImpl$saveGasRecord$1.label = 1;
                    if (TasksKt.await(task, digestiveRepositoryImpl$saveGasRecord$1) == coroutine_suspended) {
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
    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    /* JADX INFO: renamed from: saveMealDigestiveData-0E7RQCE, reason: not valid java name */
    public Object mo7093saveMealDigestiveData0E7RQCE(String str, MealDigestiveData mealDigestiveData, Continuation<? super Result<Unit>> continuation) {
        DigestiveRepositoryImpl$saveMealDigestiveData$1 digestiveRepositoryImpl$saveMealDigestiveData$1;
        if (continuation instanceof DigestiveRepositoryImpl$saveMealDigestiveData$1) {
            digestiveRepositoryImpl$saveMealDigestiveData$1 = (DigestiveRepositoryImpl$saveMealDigestiveData$1) continuation;
            if ((digestiveRepositoryImpl$saveMealDigestiveData$1.label & Integer.MIN_VALUE) != 0) {
                digestiveRepositoryImpl$saveMealDigestiveData$1.label -= Integer.MIN_VALUE;
            } else {
                digestiveRepositoryImpl$saveMealDigestiveData$1 = new DigestiveRepositoryImpl$saveMealDigestiveData$1(this, continuation);
            }
        } else {
            digestiveRepositoryImpl$saveMealDigestiveData$1 = new DigestiveRepositoryImpl$saveMealDigestiveData$1(this, continuation);
        }
        Object obj = digestiveRepositoryImpl$saveMealDigestiveData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (digestiveRepositoryImpl$saveMealDigestiveData$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<Void> task = mealDigestiveCol(str).document(mealDigestiveData.getMealId()).set(MapsKt.mapOf(TuplesKt.to("mealId", mealDigestiveData.getMealId()), TuplesKt.to("userId", str), TuplesKt.to("tagIds", mealDigestiveData.getTagIds()), TuplesKt.to("customTagNames", mealDigestiveData.getCustomTagNames()), TuplesKt.to("quantity", mealDigestiveData.getQuantity().name()), TuplesKt.to("satiety", Boxing.boxInt(mealDigestiveData.getSatiety())), TuplesKt.to("perceivedDigestion", mealDigestiveData.getPerceivedDigestion()), TuplesKt.to("inflammatoryIndex", Boxing.boxInt(mealDigestiveData.getInflammatoryIndex())), TuplesKt.to("digestiveIndex", Boxing.boxInt(mealDigestiveData.getDigestiveIndex())), TuplesKt.to("updatedAt", Timestamp.INSTANCE.now())));
                    Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                    digestiveRepositoryImpl$saveMealDigestiveData$1.label = 1;
                    if (TasksKt.await(task, digestiveRepositoryImpl$saveMealDigestiveData$1) == coroutine_suspended) {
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
    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    /* JADX INFO: renamed from: savePrivacySettings-0E7RQCE, reason: not valid java name */
    public Object mo7094savePrivacySettings0E7RQCE(String str, DigestivePrivacySettings digestivePrivacySettings, Continuation<? super Result<Unit>> continuation) {
        DigestiveRepositoryImpl$savePrivacySettings$1 digestiveRepositoryImpl$savePrivacySettings$1;
        if (continuation instanceof DigestiveRepositoryImpl$savePrivacySettings$1) {
            digestiveRepositoryImpl$savePrivacySettings$1 = (DigestiveRepositoryImpl$savePrivacySettings$1) continuation;
            if ((digestiveRepositoryImpl$savePrivacySettings$1.label & Integer.MIN_VALUE) != 0) {
                digestiveRepositoryImpl$savePrivacySettings$1.label -= Integer.MIN_VALUE;
            } else {
                digestiveRepositoryImpl$savePrivacySettings$1 = new DigestiveRepositoryImpl$savePrivacySettings$1(this, continuation);
            }
        } else {
            digestiveRepositoryImpl$savePrivacySettings$1 = new DigestiveRepositoryImpl$savePrivacySettings$1(this, continuation);
        }
        Object obj = digestiveRepositoryImpl$savePrivacySettings$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (digestiveRepositoryImpl$savePrivacySettings$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<Void> task = privacyDoc(str).set(MapsKt.mapOf(TuplesKt.to("shareWithPartner", Boxing.boxBoolean(digestivePrivacySettings.getShareWithPartner())), TuplesKt.to("partnerUserId", digestivePrivacySettings.getPartnerUserId()), TuplesKt.to("shareMeals", Boxing.boxBoolean(digestivePrivacySettings.getShareMeals())), TuplesKt.to("shareMealPhotos", Boxing.boxBoolean(digestivePrivacySettings.getShareMealPhotos())), TuplesKt.to("shareSymptoms", Boxing.boxBoolean(digestivePrivacySettings.getShareSymptoms())), TuplesKt.to("shareBowelCount", Boxing.boxBoolean(digestivePrivacySettings.getShareBowelCount())), TuplesKt.to("shareBristol", Boxing.boxBoolean(digestivePrivacySettings.getShareBristol())), TuplesKt.to("shareBowelPhotos", Boxing.boxBoolean(digestivePrivacySettings.getShareBowelPhotos())), TuplesKt.to("shareGas", Boxing.boxBoolean(digestivePrivacySettings.getShareGas())), TuplesKt.to("shareStatistics", Boxing.boxBoolean(digestivePrivacySettings.getShareStatistics())), TuplesKt.to("shareComments", Boxing.boxBoolean(digestivePrivacySettings.getShareComments()))));
                    Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                    digestiveRepositoryImpl$savePrivacySettings$1.label = 1;
                    if (TasksKt.await(task, digestiveRepositoryImpl$savePrivacySettings$1) == coroutine_suspended) {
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
    @Override // com.foodrankchallenge.domain.repository.DigestiveRepository
    /* JADX INFO: renamed from: saveSymptom-0E7RQCE, reason: not valid java name */
    public Object mo7095saveSymptom0E7RQCE(String str, DigestiveSymptomRecord digestiveSymptomRecord, Continuation<? super Result<Unit>> continuation) {
        DigestiveRepositoryImpl$saveSymptom$1 digestiveRepositoryImpl$saveSymptom$1;
        if (continuation instanceof DigestiveRepositoryImpl$saveSymptom$1) {
            digestiveRepositoryImpl$saveSymptom$1 = (DigestiveRepositoryImpl$saveSymptom$1) continuation;
            if ((digestiveRepositoryImpl$saveSymptom$1.label & Integer.MIN_VALUE) != 0) {
                digestiveRepositoryImpl$saveSymptom$1.label -= Integer.MIN_VALUE;
            } else {
                digestiveRepositoryImpl$saveSymptom$1 = new DigestiveRepositoryImpl$saveSymptom$1(this, continuation);
            }
        } else {
            digestiveRepositoryImpl$saveSymptom$1 = new DigestiveRepositoryImpl$saveSymptom$1(this, continuation);
        }
        DigestiveRepositoryImpl$saveSymptom$1 digestiveRepositoryImpl$saveSymptom$2 = digestiveRepositoryImpl$saveSymptom$1;
        Object obj = digestiveRepositoryImpl$saveSymptom$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (digestiveRepositoryImpl$saveSymptom$2.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    DigestiveRepositoryImpl digestiveRepositoryImpl = this;
                    String id = digestiveSymptomRecord.getId();
                    if (id.length() == 0) {
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        id = string;
                    }
                    String str2 = id;
                    DocumentReference documentReferenceDocument = digestiveRepositoryImpl.symptomsCol(str).document(str2);
                    Pair[] pairArr = new Pair[13];
                    pairArr[0] = TuplesKt.to("id", str2);
                    pairArr[1] = TuplesKt.to("userId", str);
                    pairArr[2] = TuplesKt.to("date", digestiveSymptomRecord.getDate());
                    pairArr[3] = TuplesKt.to("time", digestiveSymptomRecord.getTime());
                    List<DigestiveSymptomType> symptoms = digestiveSymptomRecord.getSymptoms();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(symptoms, 10));
                    Iterator<T> it = symptoms.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((DigestiveSymptomType) it.next()).name());
                    }
                    pairArr[4] = TuplesKt.to("symptoms", arrayList);
                    pairArr[5] = TuplesKt.to("intensities", digestiveSymptomRecord.getIntensities());
                    pairArr[6] = TuplesKt.to("durationMinutes", digestiveSymptomRecord.getDurationMinutes());
                    pairArr[7] = TuplesKt.to("relatedMealId", digestiveSymptomRecord.getRelatedMealId());
                    pairArr[8] = TuplesKt.to("minutesAfterMeal", digestiveSymptomRecord.getMinutesAfterMeal());
                    pairArr[9] = TuplesKt.to("stressLevel", digestiveSymptomRecord.getStressLevel());
                    pairArr[10] = TuplesKt.to("medication", digestiveSymptomRecord.getMedication());
                    pairArr[11] = TuplesKt.to("notes", digestiveSymptomRecord.getNotes());
                    pairArr[12] = TuplesKt.to("createdAt", Timestamp.INSTANCE.now());
                    Task<Void> task = documentReferenceDocument.set(MapsKt.mapOf(pairArr));
                    Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                    digestiveRepositoryImpl$saveSymptom$2.label = 1;
                    if (TasksKt.await(task, digestiveRepositoryImpl$saveSymptom$2) == coroutine_suspended) {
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
