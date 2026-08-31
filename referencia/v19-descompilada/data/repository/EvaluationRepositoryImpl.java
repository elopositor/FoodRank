package com.foodrankchallenge.data.repository;

import com.foodrankchallenge.data.remote.model.EvaluationDto;
import com.foodrankchallenge.data.remote.model.MappersKt;
import com.foodrankchallenge.domain.model.Evaluation;
import com.foodrankchallenge.domain.model.RankingEntry;
import com.foodrankchallenge.domain.repository.EvaluationRepository;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Timestamp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.Transaction;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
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

/* JADX INFO: compiled from: EvaluationRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002JB\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001c\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\"J\u001c\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100$0\u001c2\u0006\u0010!\u001a\u00020\u0010H\u0016J\u0016\u0010%\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010&J$\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u001d0\u00122\u0006\u0010)\u001a\u00020*H\u0096@¢\u0006\u0004\b+\u0010,J\u001c\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u001d0\u0012H\u0096@¢\u0006\u0004\b.\u0010/J\u001c\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u001d0\u0012H\u0096@¢\u0006\u0004\b1\u0010/J\u001c\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u001d0\u0012H\u0096@¢\u0006\u0004\b3\u0010/J*\u00104\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002050\u00150\u00122\u0006\u0010!\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b6\u0010&J(\u00107\u001a\b\u0012\u0004\u0012\u00020(0\u001d2\b\u00108\u001a\u0004\u0018\u00010*2\b\u00109\u001a\u0004\u0018\u00010*H\u0082@¢\u0006\u0002\u0010:R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006;"}, d2 = {"Lcom/foodrankchallenge/data/repository/EvaluationRepositoryImpl;", "Lcom/foodrankchallenge/domain/repository/EvaluationRepository;", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "<init>", "(Lcom/google/firebase/auth/FirebaseAuth;Lcom/google/firebase/firestore/FirebaseFirestore;)V", "mealsCollection", "Lcom/google/firebase/firestore/CollectionReference;", "getMealsCollection", "()Lcom/google/firebase/firestore/CollectionReference;", "usersCollection", "getUsersCollection", "evaluationsCollection", "mealId", "", "submitEvaluation", "Lkotlin/Result;", "", "scores", "", "", "note", "evaluatorName", "submitEvaluation-yxL6bBk", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEvaluationsForMeal", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/foodrankchallenge/domain/model/Evaluation;", "hasUserEvaluated", "", "userId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEvaluatedMealIdsFlow", "", "getEvaluationsGivenCount", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDailyRanking", "Lcom/foodrankchallenge/domain/model/RankingEntry;", "date", "Ljava/util/Date;", "getDailyRanking-gIAlu-s", "(Ljava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWeeklyRanking", "getWeeklyRanking-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMonthlyRanking", "getMonthlyRanking-IoAF18A", "getGlobalRanking", "getGlobalRanking-IoAF18A", "getUserStats", "", "getUserStats-gIAlu-s", "computeRankingBetween", Constants.MessagePayloadKeys.FROM, "to", "(Ljava/util/Date;Ljava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EvaluationRepositoryImpl implements EvaluationRepository {
    public static final int $stable = 8;
    private final FirebaseAuth auth;
    private final FirebaseFirestore firestore;

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.EvaluationRepositoryImpl$computeRankingBetween$1, reason: invalid class name */
    /* JADX INFO: compiled from: EvaluationRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.EvaluationRepositoryImpl", f = "EvaluationRepositoryImpl.kt", i = {0, 0}, l = {157}, m = "computeRankingBetween", n = {Constants.MessagePayloadKeys.FROM, "to"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EvaluationRepositoryImpl.this.computeRankingBetween(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.EvaluationRepositoryImpl$getEvaluatedMealIdsFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EvaluationRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.EvaluationRepositoryImpl$getEvaluatedMealIdsFlow$1", f = "EvaluationRepositoryImpl.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    static final class C07551 extends SuspendLambda implements Function2<ProducerScope<? super Set<? extends String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07551(String str, Continuation<? super C07551> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:20:0x0057  */
        public static final void invokeSuspend$lambda$1(ProducerScope producerScope, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            Set setEmptySet;
            List<DocumentSnapshot> documents;
            if (firebaseFirestoreException != null) {
                producerScope.close(firebaseFirestoreException);
                return;
            }
            if (querySnapshot == null || (documents = querySnapshot.getDocuments()) == null) {
                setEmptySet = SetsKt.emptySet();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = documents.iterator();
                while (it.hasNext()) {
                    String string = ((DocumentSnapshot) it.next()).getString("mealId");
                    if (string != null) {
                        arrayList.add(string);
                    }
                }
                setEmptySet = CollectionsKt.toSet(arrayList);
                if (setEmptySet == null) {
                    setEmptySet = SetsKt.emptySet();
                }
            }
            producerScope.mo9292trySendJP2dKIU(setEmptySet);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07551 c07551 = EvaluationRepositoryImpl.this.new C07551(this.$userId, continuation);
            c07551.L$0 = obj;
            return c07551;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super Set<? extends String>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super Set<String>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super Set<String>> producerScope, Continuation<? super Unit> continuation) {
            return ((C07551) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = EvaluationRepositoryImpl.this.firestore.collectionGroup("evaluations").whereEqualTo("evaluatorId", this.$userId).addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.EvaluationRepositoryImpl$getEvaluatedMealIdsFlow$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            EvaluationRepositoryImpl.C07551.invokeSuspend$lambda$1(producerScope, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.EvaluationRepositoryImpl$getEvaluatedMealIdsFlow$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EvaluationRepositoryImpl.C07551.invokeSuspend$lambda$2(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.EvaluationRepositoryImpl$getEvaluationsForMeal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EvaluationRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/Evaluation;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.EvaluationRepositoryImpl$getEvaluationsForMeal$1", f = "EvaluationRepositoryImpl.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    static final class C07561 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends Evaluation>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mealId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07561(String str, Continuation<? super C07561> continuation) {
            super(2, continuation);
            this.$mealId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(ProducerScope producerScope, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List objects;
            if (firebaseFirestoreException != null) {
                producerScope.close(firebaseFirestoreException);
                return;
            }
            if (querySnapshot == null || (objects = querySnapshot.toObjects(EvaluationDto.class)) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<EvaluationDto> list = objects;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (EvaluationDto evaluationDto : list) {
                    Intrinsics.checkNotNull(evaluationDto);
                    arrayList.add(MappersKt.toDomain(evaluationDto));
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
            C07561 c07561 = EvaluationRepositoryImpl.this.new C07561(this.$mealId, continuation);
            c07561.L$0 = obj;
            return c07561;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends Evaluation>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<Evaluation>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<Evaluation>> producerScope, Continuation<? super Unit> continuation) {
            return ((C07561) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = EvaluationRepositoryImpl.this.evaluationsCollection(this.$mealId).addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.EvaluationRepositoryImpl$getEvaluationsForMeal$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            EvaluationRepositoryImpl.C07561.invokeSuspend$lambda$1(producerScope, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.EvaluationRepositoryImpl$getEvaluationsForMeal$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EvaluationRepositoryImpl.C07561.invokeSuspend$lambda$2(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.EvaluationRepositoryImpl$getEvaluationsGivenCount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EvaluationRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.EvaluationRepositoryImpl", f = "EvaluationRepositoryImpl.kt", i = {}, l = {110}, m = "getEvaluationsGivenCount", n = {}, s = {})
    static final class C07571 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07571(Continuation<? super C07571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EvaluationRepositoryImpl.this.getEvaluationsGivenCount(null, this);
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.EvaluationRepositoryImpl$hasUserEvaluated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EvaluationRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.EvaluationRepositoryImpl", f = "EvaluationRepositoryImpl.kt", i = {}, l = {89}, m = "hasUserEvaluated", n = {}, s = {})
    static final class C07581 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07581(Continuation<? super C07581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EvaluationRepositoryImpl.this.hasUserEvaluated(null, null, this);
        }
    }

    @Inject
    public EvaluationRepositoryImpl(FirebaseAuth auth, FirebaseFirestore firestore) {
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(firestore, "firestore");
        this.auth = auth;
        this.firestore = firestore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object computeRankingBetween(Date date, Date date2, Continuation<? super List<RankingEntry>> continuation) {
        AnonymousClass1 anonymousClass1;
        Date date3;
        Object objAwait;
        Date date4;
        Date date5;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                date3 = date;
                Task<QuerySnapshot> task = getMealsCollection().whereGreaterThan("averageScore", Boxing.boxDouble(0.0d)).get();
                Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                anonymousClass1.L$0 = date3;
                anonymousClass1.L$1 = date2;
                anonymousClass1.label = 1;
                objAwait = TasksKt.await(task, anonymousClass1);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                date4 = date2;
                break;
                break;
            case 1:
                date4 = (Date) anonymousClass1.L$1;
                Date date6 = (Date) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                date3 = date6;
                objAwait = obj;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List<DocumentSnapshot> documents = ((QuerySnapshot) objAwait).getDocuments();
        Intrinsics.checkNotNullExpressionValue(documents, "getDocuments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : documents) {
            Timestamp timestamp = ((DocumentSnapshot) obj2).getTimestamp("createdAt");
            if ((timestamp == null || (date5 = timestamp.toDate()) == null) ? date3 == null : (date3 == null || date5.after(date3)) && (date4 == null || date5.before(date4))) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            Double d = ((DocumentSnapshot) obj3).getDouble("averageScore");
            if ((d != null ? d.doubleValue() : 0.0d) > 0.0d) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj4 : arrayList3) {
            String string = ((DocumentSnapshot) obj4).getString("authorId");
            if (string == null) {
                string = "";
            }
            String str = string;
            Object arrayList4 = linkedHashMap.get(str);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(str, arrayList4);
            }
            ((List) arrayList4).add(obj4);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((CharSequence) entry.getKey()).length() > 0) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList5 = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            String str2 = (String) entry2.getKey();
            List list = (List) entry2.getValue();
            String string2 = ((DocumentSnapshot) CollectionsKt.first(list)).getString("authorName");
            if (string2 == null) {
                string2 = "Usuario";
            }
            String str3 = string2;
            String string3 = ((DocumentSnapshot) CollectionsKt.first(list)).getString("authorPhotoUrl");
            ArrayList arrayList6 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Double d2 = ((DocumentSnapshot) it.next()).getDouble("averageScore");
                if (d2 != null) {
                    arrayList6.add(d2);
                }
            }
            ArrayList arrayList7 = arrayList6;
            arrayList5.add(new RankingEntry(str2, str3, string3, arrayList7.isEmpty() ^ true ? CollectionsKt.averageOfDouble(arrayList7) : 0.0d, list.size(), 0));
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList5, new Comparator() { // from class: com.foodrankchallenge.data.repository.EvaluationRepositoryImpl$computeRankingBetween$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((RankingEntry) t2).getAverageScore()), Double.valueOf(((RankingEntry) t).getAverageScore()));
            }
        });
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        int i = 0;
        for (Object obj5 : listSortedWith) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList8.add(RankingEntry.copy$default((RankingEntry) obj5, null, null, null, 0.0d, 0, i + 1, 31, null));
            i = i2;
        }
        return arrayList8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionReference evaluationsCollection(String mealId) {
        CollectionReference collectionReferenceCollection = getMealsCollection().document(mealId).collection("evaluations");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    private final CollectionReference getMealsCollection() {
        CollectionReference collectionReferenceCollection = this.firestore.collection("meals");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    private final CollectionReference getUsersCollection() {
        CollectionReference collectionReferenceCollection = this.firestore.collection("users");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Transaction submitEvaluation_yxL6bBk$lambda$1$lambda$0(EvaluationRepositoryImpl evaluationRepositoryImpl, String str, String str2, Map map, EvaluationDto evaluationDto, Transaction transaction) throws FirebaseFirestoreException {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        DocumentReference documentReferenceDocument = evaluationRepositoryImpl.getMealsCollection().document(str);
        Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
        DocumentReference documentReferenceDocument2 = evaluationRepositoryImpl.evaluationsCollection(str).document(str2);
        Intrinsics.checkNotNullExpressionValue(documentReferenceDocument2, "document(...)");
        DocumentSnapshot documentSnapshot = transaction.get(documentReferenceDocument);
        Intrinsics.checkNotNullExpressionValue(documentSnapshot, "get(...)");
        Long l = documentSnapshot.getLong("evaluationCount");
        long jLongValue = l != null ? l.longValue() : 0L;
        Double d = documentSnapshot.getDouble("averageScore");
        double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
        double dAverageOfInt = map.isEmpty() ? 0.0d : CollectionsKt.averageOfInt(map.values());
        long j = jLongValue + 1;
        transaction.set(documentReferenceDocument2, evaluationDto);
        return transaction.update(documentReferenceDocument, MapsKt.mapOf(TuplesKt.to("evaluationCount", Long.valueOf(j)), TuplesKt.to("averageScore", Double.valueOf(((jLongValue * dDoubleValue) + dAverageOfInt) / j))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.EvaluationRepository
    /* JADX INFO: renamed from: getDailyRanking-gIAlu-s, reason: not valid java name */
    public Object mo7105getDailyRankinggIAlus(Date date, Continuation<? super Result<? extends List<RankingEntry>>> continuation) {
        EvaluationRepositoryImpl$getDailyRanking$1 evaluationRepositoryImpl$getDailyRanking$1;
        Object objComputeRankingBetween;
        if (continuation instanceof EvaluationRepositoryImpl$getDailyRanking$1) {
            evaluationRepositoryImpl$getDailyRanking$1 = (EvaluationRepositoryImpl$getDailyRanking$1) continuation;
            if ((evaluationRepositoryImpl$getDailyRanking$1.label & Integer.MIN_VALUE) != 0) {
                evaluationRepositoryImpl$getDailyRanking$1.label -= Integer.MIN_VALUE;
            } else {
                evaluationRepositoryImpl$getDailyRanking$1 = new EvaluationRepositoryImpl$getDailyRanking$1(this, continuation);
            }
        } else {
            evaluationRepositoryImpl$getDailyRanking$1 = new EvaluationRepositoryImpl$getDailyRanking$1(this, continuation);
        }
        Object obj = evaluationRepositoryImpl$getDailyRanking$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (evaluationRepositoryImpl$getDailyRanking$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date);
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                    Date time = calendar.getTime();
                    calendar.add(6, 1);
                    Date time2 = calendar.getTime();
                    evaluationRepositoryImpl$getDailyRanking$1.label = 1;
                    objComputeRankingBetween = computeRankingBetween(time, time2, evaluationRepositoryImpl$getDailyRanking$1);
                    if (objComputeRankingBetween == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objComputeRankingBetween = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Result.m7787constructorimpl((List) objComputeRankingBetween);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.foodrankchallenge.domain.repository.EvaluationRepository
    public Flow<Set<String>> getEvaluatedMealIdsFlow(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return FlowKt.callbackFlow(new C07551(userId, null));
    }

    @Override // com.foodrankchallenge.domain.repository.EvaluationRepository
    public Flow<List<Evaluation>> getEvaluationsForMeal(String mealId) {
        Intrinsics.checkNotNullParameter(mealId, "mealId");
        return FlowKt.callbackFlow(new C07561(mealId, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.EvaluationRepository
    public Object getEvaluationsGivenCount(String str, Continuation<? super Integer> continuation) {
        C07571 c07571;
        Object objM7787constructorimpl;
        Object objAwait;
        if (continuation instanceof C07571) {
            c07571 = (C07571) continuation;
            if ((c07571.label & Integer.MIN_VALUE) != 0) {
                c07571.label -= Integer.MIN_VALUE;
            } else {
                c07571 = new C07571(continuation);
            }
        } else {
            c07571 = new C07571(continuation);
        }
        Object obj = c07571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c07571.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<QuerySnapshot> task = this.firestore.collectionGroup("evaluations").whereEqualTo("evaluatorId", str).get();
                    Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                    c07571.label = 1;
                    objAwait = TasksKt.await(task, c07571);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objM7787constructorimpl = Result.m7787constructorimpl(Boxing.boxInt(((QuerySnapshot) objAwait).size()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m7793isFailureimpl(objM7787constructorimpl) ? Boxing.boxInt(0) : objM7787constructorimpl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.EvaluationRepository
    /* JADX INFO: renamed from: getGlobalRanking-IoAF18A, reason: not valid java name */
    public Object mo7106getGlobalRankingIoAF18A(Continuation<? super Result<? extends List<RankingEntry>>> continuation) {
        EvaluationRepositoryImpl$getGlobalRanking$1 evaluationRepositoryImpl$getGlobalRanking$1;
        Object objComputeRankingBetween;
        if (continuation instanceof EvaluationRepositoryImpl$getGlobalRanking$1) {
            evaluationRepositoryImpl$getGlobalRanking$1 = (EvaluationRepositoryImpl$getGlobalRanking$1) continuation;
            if ((evaluationRepositoryImpl$getGlobalRanking$1.label & Integer.MIN_VALUE) != 0) {
                evaluationRepositoryImpl$getGlobalRanking$1.label -= Integer.MIN_VALUE;
            } else {
                evaluationRepositoryImpl$getGlobalRanking$1 = new EvaluationRepositoryImpl$getGlobalRanking$1(this, continuation);
            }
        } else {
            evaluationRepositoryImpl$getGlobalRanking$1 = new EvaluationRepositoryImpl$getGlobalRanking$1(this, continuation);
        }
        Object obj = evaluationRepositoryImpl$getGlobalRanking$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (evaluationRepositoryImpl$getGlobalRanking$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    evaluationRepositoryImpl$getGlobalRanking$1.label = 1;
                    objComputeRankingBetween = computeRankingBetween(null, null, evaluationRepositoryImpl$getGlobalRanking$1);
                    if (objComputeRankingBetween == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objComputeRankingBetween = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Result.m7787constructorimpl((List) objComputeRankingBetween);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.EvaluationRepository
    /* JADX INFO: renamed from: getMonthlyRanking-IoAF18A, reason: not valid java name */
    public Object mo7107getMonthlyRankingIoAF18A(Continuation<? super Result<? extends List<RankingEntry>>> continuation) {
        EvaluationRepositoryImpl$getMonthlyRanking$1 evaluationRepositoryImpl$getMonthlyRanking$1;
        Object objComputeRankingBetween;
        if (continuation instanceof EvaluationRepositoryImpl$getMonthlyRanking$1) {
            evaluationRepositoryImpl$getMonthlyRanking$1 = (EvaluationRepositoryImpl$getMonthlyRanking$1) continuation;
            if ((evaluationRepositoryImpl$getMonthlyRanking$1.label & Integer.MIN_VALUE) != 0) {
                evaluationRepositoryImpl$getMonthlyRanking$1.label -= Integer.MIN_VALUE;
            } else {
                evaluationRepositoryImpl$getMonthlyRanking$1 = new EvaluationRepositoryImpl$getMonthlyRanking$1(this, continuation);
            }
        } else {
            evaluationRepositoryImpl$getMonthlyRanking$1 = new EvaluationRepositoryImpl$getMonthlyRanking$1(this, continuation);
        }
        Object obj = evaluationRepositoryImpl$getMonthlyRanking$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (evaluationRepositoryImpl$getMonthlyRanking$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(2, -1);
                    Date time = calendar.getTime();
                    evaluationRepositoryImpl$getMonthlyRanking$1.label = 1;
                    objComputeRankingBetween = computeRankingBetween(time, null, evaluationRepositoryImpl$getMonthlyRanking$1);
                    if (objComputeRankingBetween == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objComputeRankingBetween = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Result.m7787constructorimpl((List) objComputeRankingBetween);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.foodrankchallenge.domain.repository.EvaluationRepository
    /* JADX INFO: renamed from: getUserStats-gIAlu-s, reason: not valid java name */
    public Object mo7108getUserStatsgIAlus(String str, Continuation<? super Result<? extends Map<String, ? extends Object>>> continuation) {
        EvaluationRepositoryImpl$getUserStats$1 evaluationRepositoryImpl$getUserStats$1;
        Object objAwait;
        if (continuation instanceof EvaluationRepositoryImpl$getUserStats$1) {
            evaluationRepositoryImpl$getUserStats$1 = (EvaluationRepositoryImpl$getUserStats$1) continuation;
            if ((evaluationRepositoryImpl$getUserStats$1.label & Integer.MIN_VALUE) != 0) {
                evaluationRepositoryImpl$getUserStats$1.label -= Integer.MIN_VALUE;
            } else {
                evaluationRepositoryImpl$getUserStats$1 = new EvaluationRepositoryImpl$getUserStats$1(this, continuation);
            }
        } else {
            evaluationRepositoryImpl$getUserStats$1 = new EvaluationRepositoryImpl$getUserStats$1(this, continuation);
        }
        EvaluationRepositoryImpl$getUserStats$1 evaluationRepositoryImpl$getUserStats$2 = evaluationRepositoryImpl$getUserStats$1;
        Object obj = evaluationRepositoryImpl$getUserStats$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (evaluationRepositoryImpl$getUserStats$2.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<QuerySnapshot> task = getMealsCollection().whereEqualTo("authorId", str).get();
                    Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                    evaluationRepositoryImpl$getUserStats$2.label = 1;
                    objAwait = TasksKt.await(task, evaluationRepositoryImpl$getUserStats$2);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            QuerySnapshot querySnapshot = (QuerySnapshot) objAwait;
            int size = querySnapshot.size();
            List<DocumentSnapshot> documents = querySnapshot.getDocuments();
            Intrinsics.checkNotNullExpressionValue(documents, "getDocuments(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = documents.iterator();
            while (it.hasNext()) {
                Double d = ((DocumentSnapshot) it.next()).getDouble("averageScore");
                if (d != null) {
                    arrayList.add(d);
                }
            }
            ArrayList arrayList2 = arrayList;
            double dAverageOfDouble = arrayList2.isEmpty() ^ true ? CollectionsKt.averageOfDouble(arrayList2) : 0.0d;
            Double dMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Double>) arrayList2);
            double dDoubleValue = dMaxOrNull != null ? dMaxOrNull.doubleValue() : 0.0d;
            Double dMinOrNull = CollectionsKt.minOrNull((Iterable<? extends Double>) arrayList2);
            return Result.m7787constructorimpl(MapsKt.mapOf(TuplesKt.to("totalMeals", Boxing.boxInt(size)), TuplesKt.to("averageScore", Boxing.boxDouble(dAverageOfDouble)), TuplesKt.to("bestScore", Boxing.boxDouble(dDoubleValue)), TuplesKt.to("worstScore", Boxing.boxDouble(dMinOrNull != null ? dMinOrNull.doubleValue() : 0.0d))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.EvaluationRepository
    /* JADX INFO: renamed from: getWeeklyRanking-IoAF18A, reason: not valid java name */
    public Object mo7109getWeeklyRankingIoAF18A(Continuation<? super Result<? extends List<RankingEntry>>> continuation) {
        EvaluationRepositoryImpl$getWeeklyRanking$1 evaluationRepositoryImpl$getWeeklyRanking$1;
        Object objComputeRankingBetween;
        if (continuation instanceof EvaluationRepositoryImpl$getWeeklyRanking$1) {
            evaluationRepositoryImpl$getWeeklyRanking$1 = (EvaluationRepositoryImpl$getWeeklyRanking$1) continuation;
            if ((evaluationRepositoryImpl$getWeeklyRanking$1.label & Integer.MIN_VALUE) != 0) {
                evaluationRepositoryImpl$getWeeklyRanking$1.label -= Integer.MIN_VALUE;
            } else {
                evaluationRepositoryImpl$getWeeklyRanking$1 = new EvaluationRepositoryImpl$getWeeklyRanking$1(this, continuation);
            }
        } else {
            evaluationRepositoryImpl$getWeeklyRanking$1 = new EvaluationRepositoryImpl$getWeeklyRanking$1(this, continuation);
        }
        Object obj = evaluationRepositoryImpl$getWeeklyRanking$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (evaluationRepositoryImpl$getWeeklyRanking$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(6, -7);
                    Date time = calendar.getTime();
                    evaluationRepositoryImpl$getWeeklyRanking$1.label = 1;
                    objComputeRankingBetween = computeRankingBetween(time, null, evaluationRepositoryImpl$getWeeklyRanking$1);
                    if (objComputeRankingBetween == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objComputeRankingBetween = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Result.m7787constructorimpl((List) objComputeRankingBetween);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.EvaluationRepository
    public Object hasUserEvaluated(String str, String str2, Continuation<? super Boolean> continuation) {
        C07581 c07581;
        Object objAwait;
        if (continuation instanceof C07581) {
            c07581 = (C07581) continuation;
            if ((c07581.label & Integer.MIN_VALUE) != 0) {
                c07581.label -= Integer.MIN_VALUE;
            } else {
                c07581 = new C07581(continuation);
            }
        } else {
            c07581 = new C07581(continuation);
        }
        Object obj = c07581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c07581.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Task<QuerySnapshot> task = evaluationsCollection(str).whereEqualTo("evaluatorId", str2).get();
                Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                c07581.label = 1;
                objAwait = TasksKt.await(task, c07581);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                objAwait = obj;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxBoolean(((QuerySnapshot) objAwait).isEmpty() ? false : true);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c1 A[Catch: all -> 0x0148, TryCatch #0 {all -> 0x0148, blocks: (B:13:0x0034, B:35:0x011c, B:16:0x0052, B:29:0x00b8, B:31:0x00c1, B:36:0x0123, B:37:0x012f, B:19:0x006d, B:21:0x007b, B:23:0x0081, B:25:0x0087, B:38:0x0130, B:39:0x013b, B:40:0x013c, B:41:0x0147), top: B:45:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x011a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x011b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0123 A[Catch: all -> 0x0148, TryCatch #0 {all -> 0x0148, blocks: (B:13:0x0034, B:35:0x011c, B:16:0x0052, B:29:0x00b8, B:31:0x00c1, B:36:0x0123, B:37:0x012f, B:19:0x006d, B:21:0x007b, B:23:0x0081, B:25:0x0087, B:38:0x0130, B:39:0x013b, B:40:0x013c, B:41:0x0147), top: B:45:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.foodrankchallenge.domain.repository.EvaluationRepository
    /* JADX INFO: renamed from: submitEvaluation-yxL6bBk, reason: not valid java name */
    public Object mo7110submitEvaluationyxL6bBk(String str, Map<String, Integer> map, String str2, String str3, Continuation<? super Result<Unit>> continuation) {
        EvaluationRepositoryImpl$submitEvaluation$1 evaluationRepositoryImpl$submitEvaluation$1;
        boolean z;
        String uid;
        Object objAwait;
        EvaluationRepositoryImpl evaluationRepositoryImpl;
        String str4;
        Map<String, Integer> map2;
        String str5;
        String str6;
        String str7;
        Task taskRunTransaction;
        if (continuation instanceof EvaluationRepositoryImpl$submitEvaluation$1) {
            evaluationRepositoryImpl$submitEvaluation$1 = (EvaluationRepositoryImpl$submitEvaluation$1) continuation;
            if ((evaluationRepositoryImpl$submitEvaluation$1.label & Integer.MIN_VALUE) != 0) {
                evaluationRepositoryImpl$submitEvaluation$1.label -= Integer.MIN_VALUE;
            } else {
                evaluationRepositoryImpl$submitEvaluation$1 = new EvaluationRepositoryImpl$submitEvaluation$1(this, continuation);
            }
        } else {
            evaluationRepositoryImpl$submitEvaluation$1 = new EvaluationRepositoryImpl$submitEvaluation$1(this, continuation);
        }
        EvaluationRepositoryImpl$submitEvaluation$1 evaluationRepositoryImpl$submitEvaluation$2 = evaluationRepositoryImpl$submitEvaluation$1;
        Object obj = evaluationRepositoryImpl$submitEvaluation$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (evaluationRepositoryImpl$submitEvaluation$2.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    EvaluationRepositoryImpl evaluationRepositoryImpl2 = this;
                    z = false;
                    FirebaseUser currentUser = evaluationRepositoryImpl2.auth.getCurrentUser();
                    if (currentUser == null || (uid = currentUser.getUid()) == null) {
                        throw new IllegalStateException("No autenticado".toString());
                    }
                    if (map.isEmpty()) {
                        throw new IllegalStateException("No hay puntuaciones que enviar".toString());
                    }
                    Task<QuerySnapshot> task = evaluationRepositoryImpl2.evaluationsCollection(str).whereEqualTo("evaluatorId", uid).get();
                    Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                    evaluationRepositoryImpl$submitEvaluation$2.L$0 = str;
                    evaluationRepositoryImpl$submitEvaluation$2.L$1 = map;
                    evaluationRepositoryImpl$submitEvaluation$2.L$2 = str2;
                    evaluationRepositoryImpl$submitEvaluation$2.L$3 = str3;
                    evaluationRepositoryImpl$submitEvaluation$2.L$4 = evaluationRepositoryImpl2;
                    evaluationRepositoryImpl$submitEvaluation$2.L$5 = uid;
                    evaluationRepositoryImpl$submitEvaluation$2.label = 1;
                    objAwait = TasksKt.await(task, evaluationRepositoryImpl$submitEvaluation$2);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    evaluationRepositoryImpl = evaluationRepositoryImpl2;
                    str4 = str2;
                    map2 = map;
                    str5 = str;
                    str6 = uid;
                    str7 = str3;
                    if (((QuerySnapshot) objAwait).isEmpty()) {
                        throw new IllegalStateException("Ya has evaluado esta comida".toString());
                    }
                    final String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    final EvaluationRepositoryImpl evaluationRepositoryImpl3 = evaluationRepositoryImpl;
                    final EvaluationDto evaluationDto = new EvaluationDto(string, str5, str6, str7, map2, str4, null, 64, null);
                    final String str8 = str5;
                    final Map<String, Integer> map3 = map2;
                    taskRunTransaction = evaluationRepositoryImpl3.firestore.runTransaction(new Transaction.Function() { // from class: com.foodrankchallenge.data.repository.EvaluationRepositoryImpl$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.Transaction.Function
                        public final Object apply(Transaction transaction) {
                            return EvaluationRepositoryImpl.submitEvaluation_yxL6bBk$lambda$1$lambda$0(this.f$0, str8, string, map3, evaluationDto, transaction);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(taskRunTransaction, "runTransaction(...)");
                    evaluationRepositoryImpl$submitEvaluation$2.L$0 = null;
                    evaluationRepositoryImpl$submitEvaluation$2.L$1 = null;
                    evaluationRepositoryImpl$submitEvaluation$2.L$2 = null;
                    evaluationRepositoryImpl$submitEvaluation$2.L$3 = null;
                    evaluationRepositoryImpl$submitEvaluation$2.L$4 = null;
                    evaluationRepositoryImpl$submitEvaluation$2.L$5 = null;
                    evaluationRepositoryImpl$submitEvaluation$2.label = 2;
                    if (TasksKt.await(taskRunTransaction, evaluationRepositoryImpl$submitEvaluation$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Result.m7787constructorimpl(Unit.INSTANCE);
                case 1:
                    z = false;
                    String str9 = (String) evaluationRepositoryImpl$submitEvaluation$2.L$5;
                    EvaluationRepositoryImpl evaluationRepositoryImpl4 = (EvaluationRepositoryImpl) evaluationRepositoryImpl$submitEvaluation$2.L$4;
                    String str10 = (String) evaluationRepositoryImpl$submitEvaluation$2.L$3;
                    String str11 = (String) evaluationRepositoryImpl$submitEvaluation$2.L$2;
                    Map<String, Integer> map4 = (Map) evaluationRepositoryImpl$submitEvaluation$2.L$1;
                    String str12 = (String) evaluationRepositoryImpl$submitEvaluation$2.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    evaluationRepositoryImpl = evaluationRepositoryImpl4;
                    str4 = str11;
                    map2 = map4;
                    str5 = str12;
                    str6 = str9;
                    str7 = str10;
                    if (((QuerySnapshot) objAwait).isEmpty()) {
                        throw new IllegalStateException("Ya has evaluado esta comida".toString());
                    }
                    final String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    final EvaluationRepositoryImpl evaluationRepositoryImpl5 = evaluationRepositoryImpl;
                    final EvaluationDto evaluationDto2 = new EvaluationDto(string2, str5, str6, str7, map2, str4, null, 64, null);
                    final String str13 = str5;
                    final Map map5 = map2;
                    taskRunTransaction = evaluationRepositoryImpl5.firestore.runTransaction(new Transaction.Function() { // from class: com.foodrankchallenge.data.repository.EvaluationRepositoryImpl$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.Transaction.Function
                        public final Object apply(Transaction transaction) {
                            return EvaluationRepositoryImpl.submitEvaluation_yxL6bBk$lambda$1$lambda$0(this.f$0, str13, string2, map5, evaluationDto2, transaction);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(taskRunTransaction, "runTransaction(...)");
                    evaluationRepositoryImpl$submitEvaluation$2.L$0 = null;
                    evaluationRepositoryImpl$submitEvaluation$2.L$1 = null;
                    evaluationRepositoryImpl$submitEvaluation$2.L$2 = null;
                    evaluationRepositoryImpl$submitEvaluation$2.L$3 = null;
                    evaluationRepositoryImpl$submitEvaluation$2.L$4 = null;
                    evaluationRepositoryImpl$submitEvaluation$2.L$5 = null;
                    evaluationRepositoryImpl$submitEvaluation$2.label = 2;
                    if (TasksKt.await(taskRunTransaction, evaluationRepositoryImpl$submitEvaluation$2) == coroutine_suspended) {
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
