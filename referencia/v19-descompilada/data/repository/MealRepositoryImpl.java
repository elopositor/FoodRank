package com.foodrankchallenge.data.repository;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.core.view.MotionEventCompat;
import com.foodrankchallenge.data.remote.model.MappersKt;
import com.foodrankchallenge.data.remote.model.MealDto;
import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.domain.repository.MealRepository;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.encoding.Base64;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.tasks.TasksKt;

/* JADX INFO: compiled from: MealRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fH\u0016J\u001c\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001c\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0016\u001a\u00020\u0014H\u0016Jb\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010H\u0096@¢\u0006\u0004\b#\u0010$J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110\u00182\u0006\u0010&\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b'\u0010(J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00182\u0006\u0010&\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b+\u0010(J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006/"}, d2 = {"Lcom/foodrankchallenge/data/repository/MealRepositoryImpl;", "Lcom/foodrankchallenge/domain/repository/MealRepository;", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "context", "Landroid/content/Context;", "<init>", "(Lcom/google/firebase/auth/FirebaseAuth;Lcom/google/firebase/firestore/FirebaseFirestore;Landroid/content/Context;)V", "mealsCollection", "Lcom/google/firebase/firestore/CollectionReference;", "getMealsCollection", "()Lcom/google/firebase/firestore/CollectionReference;", "getMealFeed", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/foodrankchallenge/domain/model/Meal;", "getUserMeals", "userId", "", "getPendingEvaluations", "currentUserId", "uploadMeal", "Lkotlin/Result;", "photoUris", "Landroid/net/Uri;", "type", "Lcom/foodrankchallenge/domain/model/MealType;", "comment", "authorName", "customDate", "Ljava/util/Date;", "eatingWith", "eatingWithNames", "uploadMeal-eH_QyT8", "(Ljava/util/List;Lcom/foodrankchallenge/domain/model/MealType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMealById", "mealId", "getMealById-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMeal", "", "deleteMeal-gIAlu-s", "uriToJpegBytes", "", "uri", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MealRepositoryImpl implements MealRepository {
    public static final int $stable = 8;
    private final FirebaseAuth auth;
    private final Context context;
    private final FirebaseFirestore firestore;

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.MealRepositoryImpl$getMealFeed$1, reason: invalid class name */
    /* JADX INFO: compiled from: MealRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/Meal;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.MealRepositoryImpl$getMealFeed$1", f = "MealRepositoryImpl.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends Meal>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(ProducerScope producerScope, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List objects;
            if (firebaseFirestoreException != null) {
                producerScope.close(firebaseFirestoreException);
                return;
            }
            if (querySnapshot == null || (objects = querySnapshot.toObjects(MealDto.class)) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<MealDto> list = objects;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (MealDto mealDto : list) {
                    Intrinsics.checkNotNull(mealDto);
                    arrayList.add(MappersKt.toDomain$default(mealDto, null, 1, null));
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
            AnonymousClass1 anonymousClass1 = MealRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends Meal>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<Meal>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<Meal>> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = MealRepositoryImpl.this.getMealsCollection().orderBy("createdAt", Query.Direction.DESCENDING).limit(50L).addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.MealRepositoryImpl$getMealFeed$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            MealRepositoryImpl.AnonymousClass1.invokeSuspend$lambda$1(producerScope, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.MealRepositoryImpl$getMealFeed$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MealRepositoryImpl.AnonymousClass1.invokeSuspend$lambda$2(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.MealRepositoryImpl$getPendingEvaluations$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MealRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/Meal;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.MealRepositoryImpl$getPendingEvaluations$1", f = "MealRepositoryImpl.kt", i = {}, l = {Base64.mimeLineLength}, m = "invokeSuspend", n = {}, s = {})
    static final class C07591 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends Meal>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $currentUserId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07591(String str, Continuation<? super C07591> continuation) {
            super(2, continuation);
            this.$currentUserId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(ProducerScope producerScope, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List objects;
            if (firebaseFirestoreException != null) {
                producerScope.close(firebaseFirestoreException);
                return;
            }
            if (querySnapshot == null || (objects = querySnapshot.toObjects(MealDto.class)) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<MealDto> list = objects;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (MealDto mealDto : list) {
                    Intrinsics.checkNotNull(mealDto);
                    arrayList.add(MappersKt.toDomain$default(mealDto, null, 1, null));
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
            C07591 c07591 = MealRepositoryImpl.this.new C07591(this.$currentUserId, continuation);
            c07591.L$0 = obj;
            return c07591;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends Meal>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<Meal>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<Meal>> producerScope, Continuation<? super Unit> continuation) {
            return ((C07591) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = MealRepositoryImpl.this.getMealsCollection().whereNotEqualTo("authorId", this.$currentUserId).orderBy("authorId").orderBy("createdAt", Query.Direction.DESCENDING).addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.MealRepositoryImpl$getPendingEvaluations$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            MealRepositoryImpl.C07591.invokeSuspend$lambda$1(producerScope, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.MealRepositoryImpl$getPendingEvaluations$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MealRepositoryImpl.C07591.invokeSuspend$lambda$2(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.MealRepositoryImpl$getUserMeals$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MealRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/foodrankchallenge/domain/model/Meal;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.MealRepositoryImpl$getUserMeals$1", f = "MealRepositoryImpl.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    static final class C07601 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends Meal>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07601(String str, Continuation<? super C07601> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(ProducerScope producerScope, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            ArrayList arrayListEmptyList;
            List objects;
            if (firebaseFirestoreException != null) {
                producerScope.close(firebaseFirestoreException);
                return;
            }
            if (querySnapshot == null || (objects = querySnapshot.toObjects(MealDto.class)) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<MealDto> list = objects;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (MealDto mealDto : list) {
                    Intrinsics.checkNotNull(mealDto);
                    arrayList.add(MappersKt.toDomain$default(mealDto, null, 1, null));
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
            C07601 c07601 = MealRepositoryImpl.this.new C07601(this.$userId, continuation);
            c07601.L$0 = obj;
            return c07601;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends Meal>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<Meal>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<Meal>> producerScope, Continuation<? super Unit> continuation) {
            return ((C07601) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = MealRepositoryImpl.this.getMealsCollection().whereEqualTo("authorId", this.$userId).orderBy("createdAt", Query.Direction.DESCENDING).addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.MealRepositoryImpl$getUserMeals$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            MealRepositoryImpl.C07601.invokeSuspend$lambda$1(producerScope, (QuerySnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.MealRepositoryImpl$getUserMeals$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MealRepositoryImpl.C07601.invokeSuspend$lambda$2(listenerRegistrationAddSnapshotListener);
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
    public MealRepositoryImpl(FirebaseAuth auth, FirebaseFirestore firestore, @ApplicationContext Context context) {
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(firestore, "firestore");
        Intrinsics.checkNotNullParameter(context, "context");
        this.auth = auth;
        this.firestore = firestore;
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionReference getMealsCollection() {
        CollectionReference collectionReferenceCollection = this.firestore.collection("meals");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    private final byte[] uriToJpegBytes(Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream = this.context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            throw new IllegalStateException(("No se pudo abrir la imagen: " + uri).toString());
        }
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
        inputStreamOpenInputStream.close();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapDecodeStream.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
        bitmapDecodeStream.recycle();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.MealRepository
    /* JADX INFO: renamed from: deleteMeal-gIAlu-s, reason: not valid java name */
    public Object mo7112deleteMealgIAlus(String str, Continuation<? super Result<Unit>> continuation) {
        MealRepositoryImpl$deleteMeal$1 mealRepositoryImpl$deleteMeal$1;
        if (continuation instanceof MealRepositoryImpl$deleteMeal$1) {
            mealRepositoryImpl$deleteMeal$1 = (MealRepositoryImpl$deleteMeal$1) continuation;
            if ((mealRepositoryImpl$deleteMeal$1.label & Integer.MIN_VALUE) != 0) {
                mealRepositoryImpl$deleteMeal$1.label -= Integer.MIN_VALUE;
            } else {
                mealRepositoryImpl$deleteMeal$1 = new MealRepositoryImpl$deleteMeal$1(this, continuation);
            }
        } else {
            mealRepositoryImpl$deleteMeal$1 = new MealRepositoryImpl$deleteMeal$1(this, continuation);
        }
        Object obj = mealRepositoryImpl$deleteMeal$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (mealRepositoryImpl$deleteMeal$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<Void> taskDelete = getMealsCollection().document(str).delete();
                    Intrinsics.checkNotNullExpressionValue(taskDelete, "delete(...)");
                    mealRepositoryImpl$deleteMeal$1.label = 1;
                    if (TasksKt.await(taskDelete, mealRepositoryImpl$deleteMeal$1) == coroutine_suspended) {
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
    @Override // com.foodrankchallenge.domain.repository.MealRepository
    /* JADX INFO: renamed from: getMealById-gIAlu-s, reason: not valid java name */
    public Object mo7113getMealByIdgIAlus(String str, Continuation<? super Result<Meal>> continuation) {
        MealRepositoryImpl$getMealById$1 mealRepositoryImpl$getMealById$1;
        Object objAwait;
        Meal domain$default;
        if (continuation instanceof MealRepositoryImpl$getMealById$1) {
            mealRepositoryImpl$getMealById$1 = (MealRepositoryImpl$getMealById$1) continuation;
            if ((mealRepositoryImpl$getMealById$1.label & Integer.MIN_VALUE) != 0) {
                mealRepositoryImpl$getMealById$1.label -= Integer.MIN_VALUE;
            } else {
                mealRepositoryImpl$getMealById$1 = new MealRepositoryImpl$getMealById$1(this, continuation);
            }
        } else {
            mealRepositoryImpl$getMealById$1 = new MealRepositoryImpl$getMealById$1(this, continuation);
        }
        Object obj = mealRepositoryImpl$getMealById$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (mealRepositoryImpl$getMealById$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<DocumentSnapshot> task = getMealsCollection().document(str).get();
                    Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                    mealRepositoryImpl$getMealById$1.label = 1;
                    objAwait = TasksKt.await(task, mealRepositoryImpl$getMealById$1);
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
            MealDto mealDto = (MealDto) ((DocumentSnapshot) objAwait).toObject(MealDto.class);
            if (mealDto == null || (domain$default = MappersKt.toDomain$default(mealDto, null, 1, null)) == null) {
                throw new IllegalStateException("Comida no encontrada".toString());
            }
            return Result.m7787constructorimpl(domain$default);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.foodrankchallenge.domain.repository.MealRepository
    public Flow<List<Meal>> getMealFeed() {
        return FlowKt.callbackFlow(new AnonymousClass1(null));
    }

    @Override // com.foodrankchallenge.domain.repository.MealRepository
    public Flow<List<Meal>> getPendingEvaluations(String currentUserId) {
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        return FlowKt.callbackFlow(new C07591(currentUserId, null));
    }

    @Override // com.foodrankchallenge.domain.repository.MealRepository
    public Flow<List<Meal>> getUserMeals(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return FlowKt.callbackFlow(new C07601(userId, null));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0183 A[Catch: all -> 0x02a1, TRY_LEAVE, TryCatch #0 {all -> 0x02a1, blocks: (B:40:0x017d, B:42:0x0183, B:52:0x0213, B:54:0x022f, B:56:0x0239), top: B:73:0x017d }] */
    /* JADX WARN: Code duplicated, block: B:45:0x01c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x01c9 -> B:78:0x01e8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.foodrankchallenge.domain.repository.MealRepository
    /* JADX INFO: renamed from: uploadMeal-eH_QyT8, reason: not valid java name */
    public java.lang.Object mo7114uploadMealeH_QyT8(java.util.List<? extends android.net.Uri> r35, com.foodrankchallenge.domain.model.MealType r36, java.lang.String r37, java.lang.String r38, java.util.Date r39, java.util.List<java.lang.String> r40, java.util.List<java.lang.String> r41, kotlin.coroutines.Continuation<? super kotlin.Result<com.foodrankchallenge.domain.model.Meal>> r42) {
        /*
            Method dump skipped, instruction units count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.foodrankchallenge.data.repository.MealRepositoryImpl.mo7114uploadMealeH_QyT8(java.util.List, com.foodrankchallenge.domain.model.MealType, java.lang.String, java.lang.String, java.util.Date, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
