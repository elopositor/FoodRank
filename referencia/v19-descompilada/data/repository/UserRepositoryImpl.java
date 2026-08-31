package com.foodrankchallenge.data.repository;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.autofill.HintConstants;
import com.foodrankchallenge.data.remote.CloudinaryUploader;
import com.foodrankchallenge.data.remote.model.MappersKt;
import com.foodrankchallenge.data.remote.model.UserDto;
import com.foodrankchallenge.domain.model.User;
import com.foodrankchallenge.domain.repository.UserRepository;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GetTokenResult;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.QuerySnapshot;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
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
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.coroutines.tasks.TasksKt;

/* JADX INFO: compiled from: UserRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016H\u0016J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001f0\u0019H\u0096@¢\u0006\u0004\b \u0010!J(\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00192\u0006\u0010$\u001a\u00020\u001b2\b\u0010%\u001a\u0004\u0018\u00010\u001bH\u0096@¢\u0006\u0004\b&\u0010'J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\u00192\u0006\u0010$\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b)\u0010\u001dJ\u0010\u0010*\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0002\u0010!J\u000e\u0010+\u001a\u00020#H\u0096@¢\u0006\u0002\u0010!J\b\u0010,\u001a\u00020-H\u0016J\n\u0010.\u001a\u0004\u0018\u00010\u001bH\u0016J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00020#0\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b0\u0010\u001dJ\n\u00101\u001a\u0004\u0018\u00010\u0017H\u0002J\u001e\u00102\u001a\u00020\u001b2\u0006\u00103\u001a\u00020\u001b2\u0006\u00104\u001a\u000205H\u0082@¢\u0006\u0002\u00106J\u0010\u00107\u001a\u0002082\u0006\u00104\u001a\u000205H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u00069"}, d2 = {"Lcom/foodrankchallenge/data/repository/UserRepositoryImpl;", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "context", "Landroid/content/Context;", "<init>", "(Lcom/google/firebase/auth/FirebaseAuth;Lcom/google/firebase/firestore/FirebaseFirestore;Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getPrefs", "()Landroid/content/SharedPreferences;", "prefs$delegate", "Lkotlin/Lazy;", "usersCollection", "Lcom/google/firebase/firestore/CollectionReference;", "getUsersCollection", "()Lcom/google/firebase/firestore/CollectionReference;", "getCurrentUser", "Lkotlinx/coroutines/flow/Flow;", "Lcom/foodrankchallenge/domain/model/User;", "getUserById", "Lkotlin/Result;", "userId", "", "getUserById-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllUsers", "", "getAllUsers-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProfile", "", HintConstants.AUTOFILL_HINT_NAME, "photoUri", "updateProfile-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signInWithName", "signInWithName-gIAlu-s", "getExistingSession", "signOut", "isSignedIn", "", "getCurrentUserId", "deleteUserData", "deleteUserData-gIAlu-s", "getLocalUser", "uploadProfilePhoto", "uid", "uri", "Landroid/net/Uri;", "(Ljava/lang/String;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uriToJpegBytes", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UserRepositoryImpl implements UserRepository {
    public static final int $stable = 8;
    private final FirebaseAuth auth;
    private final Context context;
    private final FirebaseFirestore firestore;

    /* JADX INFO: renamed from: prefs$delegate, reason: from kotlin metadata */
    private final Lazy prefs;

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.UserRepositoryImpl$getCurrentUser$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/foodrankchallenge/domain/model/User;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.UserRepositoryImpl$getCurrentUser$1", f = "UserRepositoryImpl.kt", i = {}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super User>, Continuation<? super Unit>, Object> {
        final /* synthetic */ User $localUser;
        final /* synthetic */ String $uid;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UserRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(User user, UserRepositoryImpl userRepositoryImpl, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$localUser = user;
            this.this$0 = userRepositoryImpl;
            this.$uid = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(UserRepositoryImpl userRepositoryImpl, ProducerScope producerScope, User user, DocumentSnapshot documentSnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            UserDto userDto = documentSnapshot != null ? (UserDto) documentSnapshot.toObject(UserDto.class) : null;
            if (userDto == null) {
                producerScope.mo9292trySendJP2dKIU(user);
                return;
            }
            SharedPreferences prefs = userRepositoryImpl.getPrefs();
            Intrinsics.checkNotNullExpressionValue(prefs, "access$getPrefs(...)");
            SharedPreferences.Editor editorEdit = prefs.edit();
            editorEdit.putString("user_name", userDto.getName());
            editorEdit.apply();
            producerScope.mo9292trySendJP2dKIU(MappersKt.toDomain(userDto));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$localUser, this.this$0, this.$uid, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super User> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    final ProducerScope producerScope = (ProducerScope) this.L$0;
                    producerScope.mo9292trySendJP2dKIU(this.$localUser);
                    DocumentReference documentReferenceDocument = this.this$0.getUsersCollection().document(this.$uid);
                    final UserRepositoryImpl userRepositoryImpl = this.this$0;
                    final User user = this.$localUser;
                    final ListenerRegistration listenerRegistrationAddSnapshotListener = documentReferenceDocument.addSnapshotListener(new EventListener() { // from class: com.foodrankchallenge.data.repository.UserRepositoryImpl$getCurrentUser$1$$ExternalSyntheticLambda0
                        @Override // com.google.firebase.firestore.EventListener
                        public final void onEvent(Object obj2, FirebaseFirestoreException firebaseFirestoreException) {
                            UserRepositoryImpl.AnonymousClass1.invokeSuspend$lambda$1(userRepositoryImpl, producerScope, user, (DocumentSnapshot) obj2, firebaseFirestoreException);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "addSnapshotListener(...)");
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.foodrankchallenge.data.repository.UserRepositoryImpl$getCurrentUser$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UserRepositoryImpl.AnonymousClass1.invokeSuspend$lambda$2(listenerRegistrationAddSnapshotListener);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.data.repository.UserRepositoryImpl$getExistingSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.data.repository.UserRepositoryImpl", f = "UserRepositoryImpl.kt", i = {0, 0, 1, 1}, l = {143, 156}, m = "getExistingSession", n = {"this", "firebaseUser", "this", "firebaseUser"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C07631 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C07631(Continuation<? super C07631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserRepositoryImpl.this.getExistingSession(this);
        }
    }

    @Inject
    public UserRepositoryImpl(FirebaseAuth auth, FirebaseFirestore firestore, @ApplicationContext Context context) {
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(firestore, "firestore");
        Intrinsics.checkNotNullParameter(context, "context");
        this.auth = auth;
        this.firestore = firestore;
        this.context = context;
        this.prefs = LazyKt.lazy(new Function0() { // from class: com.foodrankchallenge.data.repository.UserRepositoryImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UserRepositoryImpl.prefs_delegate$lambda$0(this.f$0);
            }
        });
    }

    private final User getLocalUser() {
        String string;
        String string2 = getPrefs().getString("user_id", null);
        if (string2 == null || (string = getPrefs().getString("user_name", null)) == null) {
            return null;
        }
        return new User(string2, string, null, null, null, false, 60, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences getPrefs() {
        return (SharedPreferences) this.prefs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionReference getUsersCollection() {
        CollectionReference collectionReferenceCollection = this.firestore.collection("users");
        Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
        return collectionReferenceCollection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences prefs_delegate$lambda$0(UserRepositoryImpl userRepositoryImpl) {
        return userRepositoryImpl.context.getSharedPreferences("food_rank_session", 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object uploadProfilePhoto(String str, Uri uri, Continuation<? super String> continuation) throws IOException {
        return CloudinaryUploader.INSTANCE.uploadImage(uriToJpegBytes(uri), "foodrank/profiles/" + str, continuation);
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
    @Override // com.foodrankchallenge.domain.repository.UserRepository
    /* JADX INFO: renamed from: deleteUserData-gIAlu-s, reason: not valid java name */
    public Object mo7131deleteUserDatagIAlus(String str, Continuation<? super Result<Unit>> continuation) {
        UserRepositoryImpl$deleteUserData$1 userRepositoryImpl$deleteUserData$1;
        if (continuation instanceof UserRepositoryImpl$deleteUserData$1) {
            userRepositoryImpl$deleteUserData$1 = (UserRepositoryImpl$deleteUserData$1) continuation;
            if ((userRepositoryImpl$deleteUserData$1.label & Integer.MIN_VALUE) != 0) {
                userRepositoryImpl$deleteUserData$1.label -= Integer.MIN_VALUE;
            } else {
                userRepositoryImpl$deleteUserData$1 = new UserRepositoryImpl$deleteUserData$1(this, continuation);
            }
        } else {
            userRepositoryImpl$deleteUserData$1 = new UserRepositoryImpl$deleteUserData$1(this, continuation);
        }
        Object obj = userRepositoryImpl$deleteUserData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (userRepositoryImpl$deleteUserData$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<Void> taskDelete = getUsersCollection().document(str).delete();
                    Intrinsics.checkNotNullExpressionValue(taskDelete, "delete(...)");
                    userRepositoryImpl$deleteUserData$1.label = 1;
                    if (TasksKt.await(taskDelete, userRepositoryImpl$deleteUserData$1) == coroutine_suspended) {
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
    @Override // com.foodrankchallenge.domain.repository.UserRepository
    /* JADX INFO: renamed from: getAllUsers-IoAF18A, reason: not valid java name */
    public Object mo7132getAllUsersIoAF18A(Continuation<? super Result<? extends List<User>>> continuation) {
        UserRepositoryImpl$getAllUsers$1 userRepositoryImpl$getAllUsers$1;
        Object objAwait;
        if (continuation instanceof UserRepositoryImpl$getAllUsers$1) {
            userRepositoryImpl$getAllUsers$1 = (UserRepositoryImpl$getAllUsers$1) continuation;
            if ((userRepositoryImpl$getAllUsers$1.label & Integer.MIN_VALUE) != 0) {
                userRepositoryImpl$getAllUsers$1.label -= Integer.MIN_VALUE;
            } else {
                userRepositoryImpl$getAllUsers$1 = new UserRepositoryImpl$getAllUsers$1(this, continuation);
            }
        } else {
            userRepositoryImpl$getAllUsers$1 = new UserRepositoryImpl$getAllUsers$1(this, continuation);
        }
        Object obj = userRepositoryImpl$getAllUsers$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (userRepositoryImpl$getAllUsers$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<QuerySnapshot> task = getUsersCollection().get();
                    Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                    userRepositoryImpl$getAllUsers$1.label = 1;
                    objAwait = TasksKt.await(task, userRepositoryImpl$getAllUsers$1);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List objects = ((QuerySnapshot) objAwait).toObjects(UserDto.class);
            Intrinsics.checkNotNullExpressionValue(objects, "toObjects(...)");
            List<UserDto> list = objects;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (UserDto userDto : list) {
                Intrinsics.checkNotNull(userDto);
                arrayList.add(MappersKt.toDomain(userDto));
            }
            return Result.m7787constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.foodrankchallenge.domain.repository.UserRepository
    public Flow<User> getCurrentUser() {
        User localUser = getLocalUser();
        return localUser != null ? FlowKt.callbackFlow(new AnonymousClass1(localUser, this, localUser.getId(), null)) : FlowKt.flowOf((Object) null);
    }

    @Override // com.foodrankchallenge.domain.repository.UserRepository
    public String getCurrentUserId() {
        String string = getPrefs().getString("user_id", null);
        if (string != null) {
            return string;
        }
        FirebaseUser currentUser = this.auth.getCurrentUser();
        if (currentUser != null) {
            return currentUser.getUid();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008f A[Catch: Exception -> 0x003d, TRY_ENTER, TryCatch #1 {Exception -> 0x003d, blocks: (B:13:0x0037, B:40:0x00b4, B:43:0x00c2, B:36:0x008f), top: B:48:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2 A[Catch: Exception -> 0x003d, TRY_LEAVE, TryCatch #1 {Exception -> 0x003d, blocks: (B:13:0x0037, B:40:0x00b4, B:43:0x00c2, B:36:0x008f), top: B:48:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.UserRepository
    public Object getExistingSession(Continuation<? super User> continuation) {
        C07631 c07631;
        UserRepositoryImpl userRepositoryImpl;
        FirebaseUser currentUser;
        Object objAwait;
        User localUser;
        Object objAwait2;
        FirebaseUser firebaseUser;
        UserRepositoryImpl userRepositoryImpl2;
        UserDto userDto;
        if (continuation instanceof C07631) {
            c07631 = (C07631) continuation;
            if ((c07631.label & Integer.MIN_VALUE) != 0) {
                c07631.label -= Integer.MIN_VALUE;
            } else {
                c07631 = new C07631(continuation);
            }
        } else {
            c07631 = new C07631(continuation);
        }
        Object obj = c07631.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (c07631.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        userRepositoryImpl = this;
                        currentUser = userRepositoryImpl.auth.getCurrentUser();
                        if (currentUser == null) {
                            return null;
                        }
                        Task<GetTokenResult> idToken = currentUser.getIdToken(true);
                        Intrinsics.checkNotNullExpressionValue(idToken, "getIdToken(...)");
                        c07631.L$0 = userRepositoryImpl;
                        c07631.L$1 = currentUser;
                        c07631.label = 1;
                        objAwait = TasksKt.await(idToken, c07631);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        localUser = userRepositoryImpl.getLocalUser();
                        if (localUser == null && Intrinsics.areEqual(localUser.getId(), currentUser.getUid())) {
                            return localUser;
                        }
                        if (localUser == null) {
                            return null;
                        }
                        Task<DocumentSnapshot> task = userRepositoryImpl.getUsersCollection().document(currentUser.getUid()).get();
                        Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                        c07631.L$0 = userRepositoryImpl;
                        c07631.L$1 = currentUser;
                        c07631.label = 2;
                        objAwait2 = TasksKt.await(task, c07631);
                        if (objAwait2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        firebaseUser = currentUser;
                        userRepositoryImpl2 = userRepositoryImpl;
                        userDto = (UserDto) ((DocumentSnapshot) objAwait2).toObject(UserDto.class);
                        if (userDto == null) {
                            return null;
                        }
                        SharedPreferences prefs = userRepositoryImpl2.getPrefs();
                        Intrinsics.checkNotNullExpressionValue(prefs, "<get-prefs>(...)");
                        SharedPreferences.Editor editorEdit = prefs.edit();
                        editorEdit.putString("user_id", firebaseUser.getUid());
                        editorEdit.putString("user_name", userDto.getName());
                        editorEdit.apply();
                        return MappersKt.toDomain(userDto);
                    case 1:
                        currentUser = (FirebaseUser) c07631.L$1;
                        userRepositoryImpl = (UserRepositoryImpl) c07631.L$0;
                        ResultKt.throwOnFailure(obj);
                        objAwait = obj;
                        localUser = userRepositoryImpl.getLocalUser();
                        if (localUser == null) {
                            break;
                        }
                        if (localUser == null) {
                            return null;
                        }
                        Task<DocumentSnapshot> task2 = userRepositoryImpl.getUsersCollection().document(currentUser.getUid()).get();
                        Intrinsics.checkNotNullExpressionValue(task2, "get(...)");
                        c07631.L$0 = userRepositoryImpl;
                        c07631.L$1 = currentUser;
                        c07631.label = 2;
                        objAwait2 = TasksKt.await(task2, c07631);
                        if (objAwait2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        firebaseUser = currentUser;
                        userRepositoryImpl2 = userRepositoryImpl;
                        userDto = (UserDto) ((DocumentSnapshot) objAwait2).toObject(UserDto.class);
                        if (userDto == null) {
                            return null;
                        }
                        SharedPreferences prefs2 = userRepositoryImpl2.getPrefs();
                        Intrinsics.checkNotNullExpressionValue(prefs2, "<get-prefs>(...)");
                        SharedPreferences.Editor editorEdit2 = prefs2.edit();
                        editorEdit2.putString("user_id", firebaseUser.getUid());
                        editorEdit2.putString("user_name", userDto.getName());
                        editorEdit2.apply();
                        return MappersKt.toDomain(userDto);
                    case 2:
                        firebaseUser = (FirebaseUser) c07631.L$1;
                        userRepositoryImpl2 = (UserRepositoryImpl) c07631.L$0;
                        ResultKt.throwOnFailure(obj);
                        objAwait2 = obj;
                        userDto = (UserDto) ((DocumentSnapshot) objAwait2).toObject(UserDto.class);
                        if (userDto == null) {
                            return null;
                        }
                        SharedPreferences prefs3 = userRepositoryImpl2.getPrefs();
                        Intrinsics.checkNotNullExpressionValue(prefs3, "<get-prefs>(...)");
                        SharedPreferences.Editor editorEdit3 = prefs3.edit();
                        editorEdit3.putString("user_id", firebaseUser.getUid());
                        editorEdit3.putString("user_name", userDto.getName());
                        editorEdit3.apply();
                        return MappersKt.toDomain(userDto);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e) {
                userRepositoryImpl.auth.signOut();
                SharedPreferences prefs4 = userRepositoryImpl.getPrefs();
                Intrinsics.checkNotNullExpressionValue(prefs4, "<get-prefs>(...)");
                SharedPreferences.Editor editorEdit4 = prefs4.edit();
                editorEdit4.clear();
                editorEdit4.apply();
                return null;
            }
        } catch (Exception e2) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.foodrankchallenge.domain.repository.UserRepository
    /* JADX INFO: renamed from: getUserById-gIAlu-s, reason: not valid java name */
    public Object mo7133getUserByIdgIAlus(String str, Continuation<? super Result<User>> continuation) {
        UserRepositoryImpl$getUserById$1 userRepositoryImpl$getUserById$1;
        Object objAwait;
        User domain;
        if (continuation instanceof UserRepositoryImpl$getUserById$1) {
            userRepositoryImpl$getUserById$1 = (UserRepositoryImpl$getUserById$1) continuation;
            if ((userRepositoryImpl$getUserById$1.label & Integer.MIN_VALUE) != 0) {
                userRepositoryImpl$getUserById$1.label -= Integer.MIN_VALUE;
            } else {
                userRepositoryImpl$getUserById$1 = new UserRepositoryImpl$getUserById$1(this, continuation);
            }
        } else {
            userRepositoryImpl$getUserById$1 = new UserRepositoryImpl$getUserById$1(this, continuation);
        }
        Object obj = userRepositoryImpl$getUserById$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (userRepositoryImpl$getUserById$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<DocumentSnapshot> task = getUsersCollection().document(str).get();
                    Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                    userRepositoryImpl$getUserById$1.label = 1;
                    objAwait = TasksKt.await(task, userRepositoryImpl$getUserById$1);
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
            UserDto userDto = (UserDto) ((DocumentSnapshot) objAwait).toObject(UserDto.class);
            if (userDto == null || (domain = MappersKt.toDomain(userDto)) == null) {
                throw new IllegalStateException("Usuario no encontrado".toString());
            }
            return Result.m7787constructorimpl(domain);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.foodrankchallenge.domain.repository.UserRepository
    public boolean isSignedIn() {
        return this.auth.getCurrentUser() != null && getPrefs().contains("user_id");
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0112 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x011b A[Catch: all -> 0x0288, TryCatch #4 {all -> 0x0288, blocks: (B:13:0x0042, B:91:0x024a, B:100:0x0260, B:16:0x0053, B:79:0x01f1, B:21:0x006a, B:72:0x01b4, B:75:0x01bd, B:83:0x01fa, B:85:0x0226, B:87:0x0236, B:26:0x0082, B:62:0x0148, B:64:0x0150, B:67:0x015b, B:68:0x0190, B:101:0x027e, B:102:0x0287, B:29:0x0092, B:50:0x0113, B:52:0x011b, B:56:0x0126, B:57:0x012f, B:32:0x00a4, B:43:0x00e7, B:47:0x00f7, B:37:0x00b3, B:39:0x00c2, B:58:0x0130), top: B:110:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fa A[Catch: Exception -> 0x0255, all -> 0x0288, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0288, blocks: (B:13:0x0042, B:91:0x024a, B:100:0x0260, B:16:0x0053, B:79:0x01f1, B:21:0x006a, B:72:0x01b4, B:75:0x01bd, B:83:0x01fa, B:85:0x0226, B:87:0x0236, B:26:0x0082, B:62:0x0148, B:64:0x0150, B:67:0x015b, B:68:0x0190, B:101:0x027e, B:102:0x0287, B:29:0x0092, B:50:0x0113, B:52:0x011b, B:56:0x0126, B:57:0x012f, B:32:0x00a4, B:43:0x00e7, B:47:0x00f7, B:37:0x00b3, B:39:0x00c2, B:58:0x0130), top: B:110:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0246 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x0247  */
    @Override // com.foodrankchallenge.domain.repository.UserRepository
    /* JADX INFO: renamed from: signInWithName-gIAlu-s, reason: not valid java name */
    public Object mo7134signInWithNamegIAlus(String str, Continuation<? super Result<User>> continuation) {
        UserRepositoryImpl$signInWithName$1 userRepositoryImpl$signInWithName$1;
        String str2;
        String str3;
        UserRepositoryImpl userRepositoryImpl;
        boolean z;
        boolean z2;
        String str4;
        boolean z3;
        Object objAwait;
        UserRepositoryImpl userRepositoryImpl2;
        Object objAwait2;
        String uid;
        FirebaseUser user;
        String uid2;
        Object objAwait3;
        String str5;
        boolean z4;
        String str6;
        FirebaseUser user2;
        String str7;
        String str8;
        Object objAwait4;
        String str9;
        String str10;
        Object objAwait5;
        if (continuation instanceof UserRepositoryImpl$signInWithName$1) {
            userRepositoryImpl$signInWithName$1 = (UserRepositoryImpl$signInWithName$1) continuation;
            if ((userRepositoryImpl$signInWithName$1.label & Integer.MIN_VALUE) != 0) {
                userRepositoryImpl$signInWithName$1.label -= Integer.MIN_VALUE;
            } else {
                userRepositoryImpl$signInWithName$1 = new UserRepositoryImpl$signInWithName$1(this, continuation);
            }
        } else {
            userRepositoryImpl$signInWithName$1 = new UserRepositoryImpl$signInWithName$1(this, continuation);
        }
        UserRepositoryImpl$signInWithName$1 userRepositoryImpl$signInWithName$2 = userRepositoryImpl$signInWithName$1;
        Object obj = userRepositoryImpl$signInWithName$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str11 = "No se pudo crear sesión";
        String str12 = "signInAnonymously(...)";
        try {
            try {
                switch (userRepositoryImpl$signInWithName$2.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        str3 = str;
                        Result.Companion companion = Result.INSTANCE;
                        userRepositoryImpl = this;
                        z = false;
                        if (userRepositoryImpl.auth.getCurrentUser() == null) {
                            Task<AuthResult> taskSignInAnonymously = userRepositoryImpl.auth.signInAnonymously();
                            Intrinsics.checkNotNullExpressionValue(taskSignInAnonymously, "signInAnonymously(...)");
                            userRepositoryImpl$signInWithName$2.L$0 = str3;
                            userRepositoryImpl$signInWithName$2.L$1 = userRepositoryImpl;
                            userRepositoryImpl$signInWithName$2.label = 3;
                            objAwait = TasksKt.await(taskSignInAnonymously, userRepositoryImpl$signInWithName$2);
                            if (objAwait == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            userRepositoryImpl2 = userRepositoryImpl;
                            user2 = ((AuthResult) objAwait).getUser();
                            if (user2 != null || (uid = user2.getUid()) == null) {
                                throw new IllegalStateException("No se pudo crear sesión".toString());
                            }
                            boolean z5 = z;
                            str4 = str3;
                            z3 = z5;
                            Intrinsics.checkNotNull(uid);
                            str11 = uid;
                            SharedPreferences prefs = userRepositoryImpl2.getPrefs();
                            Intrinsics.checkNotNullExpressionValue(prefs, "<get-prefs>(...)");
                            SharedPreferences.Editor editorEdit = prefs.edit();
                            editorEdit.putString("user_id", str11);
                            editorEdit.putString("user_name", StringsKt.trim((CharSequence) str4).toString());
                            editorEdit.apply();
                            Task<DocumentSnapshot> task = userRepositoryImpl2.getUsersCollection().document(str11).get();
                            Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                            userRepositoryImpl$signInWithName$2.L$0 = str4;
                            userRepositoryImpl$signInWithName$2.L$1 = userRepositoryImpl2;
                            userRepositoryImpl$signInWithName$2.L$2 = str11;
                            userRepositoryImpl$signInWithName$2.label = 4;
                            objAwait3 = TasksKt.await(task, userRepositoryImpl$signInWithName$2);
                            if (objAwait3 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str5 = str11;
                            z4 = z3;
                            str6 = str4;
                            if (((DocumentSnapshot) objAwait3).exists()) {
                                Task<Void> taskUpdate = userRepositoryImpl2.getUsersCollection().document(str5).update(HintConstants.AUTOFILL_HINT_NAME, StringsKt.trim((CharSequence) str6).toString(), new Object[0]);
                                Intrinsics.checkNotNullExpressionValue(taskUpdate, "update(...)");
                                userRepositoryImpl$signInWithName$2.L$0 = str6;
                                userRepositoryImpl$signInWithName$2.L$1 = str5;
                                userRepositoryImpl$signInWithName$2.L$2 = null;
                                userRepositoryImpl$signInWithName$2.label = 5;
                                objAwait4 = TasksKt.await(taskUpdate, userRepositoryImpl$signInWithName$2);
                                if (objAwait4 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str12 = str6;
                                str9 = str5;
                                str2 = str9;
                                return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                            }
                            DocumentReference documentReferenceDocument = userRepositoryImpl2.getUsersCollection().document(str5);
                            str10 = str6;
                            str8 = str5;
                            Task<Void> task2 = documentReferenceDocument.set(new UserDto(str5, StringsKt.trim((CharSequence) str6).toString(), null, false, null, 28, null));
                            Intrinsics.checkNotNullExpressionValue(task2, "set(...)");
                            str7 = str10;
                            userRepositoryImpl$signInWithName$2.L$0 = str7;
                            userRepositoryImpl$signInWithName$2.L$1 = str8;
                            userRepositoryImpl$signInWithName$2.L$2 = null;
                            userRepositoryImpl$signInWithName$2.label = 6;
                            objAwait5 = TasksKt.await(task2, userRepositoryImpl$signInWithName$2);
                            if (objAwait5 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str9 = str8;
                            str12 = str7;
                            str2 = str9;
                            return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                            str2 = str11;
                            return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                        }
                        try {
                            FirebaseUser currentUser = userRepositoryImpl.auth.getCurrentUser();
                            Intrinsics.checkNotNull(currentUser);
                            Task<GetTokenResult> idToken = currentUser.getIdToken(true);
                            Intrinsics.checkNotNullExpressionValue(idToken, "getIdToken(...)");
                            userRepositoryImpl$signInWithName$2.L$0 = str3;
                            userRepositoryImpl$signInWithName$2.L$1 = userRepositoryImpl;
                            userRepositoryImpl$signInWithName$2.label = 1;
                            if (TasksKt.await(idToken, userRepositoryImpl$signInWithName$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str4 = str3;
                            z3 = false;
                            FirebaseUser currentUser2 = userRepositoryImpl.auth.getCurrentUser();
                            Intrinsics.checkNotNull(currentUser2);
                            uid = currentUser2.getUid();
                            userRepositoryImpl2 = userRepositoryImpl;
                            Intrinsics.checkNotNull(uid);
                            str11 = uid;
                            SharedPreferences prefs2 = userRepositoryImpl2.getPrefs();
                            Intrinsics.checkNotNullExpressionValue(prefs2, "<get-prefs>(...)");
                            SharedPreferences.Editor editorEdit2 = prefs2.edit();
                            editorEdit2.putString("user_id", str11);
                            editorEdit2.putString("user_name", StringsKt.trim((CharSequence) str4).toString());
                            editorEdit2.apply();
                            try {
                                Task<DocumentSnapshot> task3 = userRepositoryImpl2.getUsersCollection().document(str11).get();
                                Intrinsics.checkNotNullExpressionValue(task3, "get(...)");
                                userRepositoryImpl$signInWithName$2.L$0 = str4;
                                userRepositoryImpl$signInWithName$2.L$1 = userRepositoryImpl2;
                                userRepositoryImpl$signInWithName$2.L$2 = str11;
                                userRepositoryImpl$signInWithName$2.label = 4;
                                objAwait3 = TasksKt.await(task3, userRepositoryImpl$signInWithName$2);
                                if (objAwait3 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str5 = str11;
                                z4 = z3;
                                str6 = str4;
                                try {
                                    if (((DocumentSnapshot) objAwait3).exists()) {
                                        try {
                                            Task<Void> taskUpdate2 = userRepositoryImpl2.getUsersCollection().document(str5).update(HintConstants.AUTOFILL_HINT_NAME, StringsKt.trim((CharSequence) str6).toString(), new Object[0]);
                                            Intrinsics.checkNotNullExpressionValue(taskUpdate2, "update(...)");
                                            userRepositoryImpl$signInWithName$2.L$0 = str6;
                                            userRepositoryImpl$signInWithName$2.L$1 = str5;
                                            userRepositoryImpl$signInWithName$2.L$2 = null;
                                            userRepositoryImpl$signInWithName$2.label = 5;
                                            objAwait4 = TasksKt.await(taskUpdate2, userRepositoryImpl$signInWithName$2);
                                            if (objAwait4 == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            str12 = str6;
                                            str9 = str5;
                                            str2 = str9;
                                            return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                                        } catch (Exception e) {
                                            str12 = str6;
                                            str11 = str5;
                                            str2 = str11;
                                        }
                                    } else {
                                        DocumentReference documentReferenceDocument2 = userRepositoryImpl2.getUsersCollection().document(str5);
                                        str10 = str6;
                                        str8 = str5;
                                        try {
                                            Task<Void> task4 = documentReferenceDocument2.set(new UserDto(str5, StringsKt.trim((CharSequence) str6).toString(), null, false, null, 28, null));
                                            Intrinsics.checkNotNullExpressionValue(task4, "set(...)");
                                            str7 = str10;
                                            userRepositoryImpl$signInWithName$2.L$0 = str7;
                                            userRepositoryImpl$signInWithName$2.L$1 = str8;
                                            userRepositoryImpl$signInWithName$2.L$2 = null;
                                            userRepositoryImpl$signInWithName$2.label = 6;
                                            objAwait5 = TasksKt.await(task4, userRepositoryImpl$signInWithName$2);
                                            if (objAwait5 == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            str9 = str8;
                                            str12 = str7;
                                            str2 = str9;
                                            return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                                        } catch (Exception e2) {
                                            str11 = str8;
                                            str12 = str10;
                                            str2 = str11;
                                        }
                                    }
                                } catch (Exception e3) {
                                    str11 = str5;
                                    str12 = str6;
                                }
                                str2 = str11;
                                return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                            } catch (Exception e4) {
                                str12 = str4;
                            }
                        } catch (Exception e5) {
                            z2 = false;
                            userRepositoryImpl.auth.signOut();
                            Task<AuthResult> taskSignInAnonymously2 = userRepositoryImpl.auth.signInAnonymously();
                            Intrinsics.checkNotNullExpressionValue(taskSignInAnonymously2, "signInAnonymously(...)");
                            userRepositoryImpl$signInWithName$2.L$0 = str3;
                            userRepositoryImpl$signInWithName$2.L$1 = userRepositoryImpl;
                            userRepositoryImpl$signInWithName$2.label = 2;
                            objAwait2 = TasksKt.await(taskSignInAnonymously2, userRepositoryImpl$signInWithName$2);
                            if (objAwait2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            user = ((AuthResult) objAwait2).getUser();
                            if (user != null) {
                                break;
                            }
                            throw new IllegalStateException("No se pudo crear sesión".toString());
                        }
                        break;
                    case 1:
                        z3 = false;
                        userRepositoryImpl = (UserRepositoryImpl) userRepositoryImpl$signInWithName$2.L$1;
                        str4 = (String) userRepositoryImpl$signInWithName$2.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            FirebaseUser currentUser3 = userRepositoryImpl.auth.getCurrentUser();
                            Intrinsics.checkNotNull(currentUser3);
                            uid = currentUser3.getUid();
                            break;
                        } catch (Exception e6) {
                            z2 = z3;
                            str3 = str4;
                            userRepositoryImpl.auth.signOut();
                            Task<AuthResult> taskSignInAnonymously3 = userRepositoryImpl.auth.signInAnonymously();
                            Intrinsics.checkNotNullExpressionValue(taskSignInAnonymously3, "signInAnonymously(...)");
                            userRepositoryImpl$signInWithName$2.L$0 = str3;
                            userRepositoryImpl$signInWithName$2.L$1 = userRepositoryImpl;
                            userRepositoryImpl$signInWithName$2.label = 2;
                            objAwait2 = TasksKt.await(taskSignInAnonymously3, userRepositoryImpl$signInWithName$2);
                            if (objAwait2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            user = ((AuthResult) objAwait2).getUser();
                            if (user != null) {
                                break;
                            }
                            throw new IllegalStateException("No se pudo crear sesión".toString());
                        }
                        userRepositoryImpl2 = userRepositoryImpl;
                        Intrinsics.checkNotNull(uid);
                        str11 = uid;
                        SharedPreferences prefs3 = userRepositoryImpl2.getPrefs();
                        Intrinsics.checkNotNullExpressionValue(prefs3, "<get-prefs>(...)");
                        SharedPreferences.Editor editorEdit3 = prefs3.edit();
                        editorEdit3.putString("user_id", str11);
                        editorEdit3.putString("user_name", StringsKt.trim((CharSequence) str4).toString());
                        editorEdit3.apply();
                        Task<DocumentSnapshot> task5 = userRepositoryImpl2.getUsersCollection().document(str11).get();
                        Intrinsics.checkNotNullExpressionValue(task5, "get(...)");
                        userRepositoryImpl$signInWithName$2.L$0 = str4;
                        userRepositoryImpl$signInWithName$2.L$1 = userRepositoryImpl2;
                        userRepositoryImpl$signInWithName$2.L$2 = str11;
                        userRepositoryImpl$signInWithName$2.label = 4;
                        objAwait3 = TasksKt.await(task5, userRepositoryImpl$signInWithName$2);
                        if (objAwait3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str5 = str11;
                        z4 = z3;
                        str6 = str4;
                        if (((DocumentSnapshot) objAwait3).exists()) {
                            Task<Void> taskUpdate3 = userRepositoryImpl2.getUsersCollection().document(str5).update(HintConstants.AUTOFILL_HINT_NAME, StringsKt.trim((CharSequence) str6).toString(), new Object[0]);
                            Intrinsics.checkNotNullExpressionValue(taskUpdate3, "update(...)");
                            userRepositoryImpl$signInWithName$2.L$0 = str6;
                            userRepositoryImpl$signInWithName$2.L$1 = str5;
                            userRepositoryImpl$signInWithName$2.L$2 = null;
                            userRepositoryImpl$signInWithName$2.label = 5;
                            objAwait4 = TasksKt.await(taskUpdate3, userRepositoryImpl$signInWithName$2);
                            if (objAwait4 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str12 = str6;
                            str9 = str5;
                            str2 = str9;
                            return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                        }
                        DocumentReference documentReferenceDocument3 = userRepositoryImpl2.getUsersCollection().document(str5);
                        str10 = str6;
                        str8 = str5;
                        Task<Void> task6 = documentReferenceDocument3.set(new UserDto(str5, StringsKt.trim((CharSequence) str6).toString(), null, false, null, 28, null));
                        Intrinsics.checkNotNullExpressionValue(task6, "set(...)");
                        str7 = str10;
                        userRepositoryImpl$signInWithName$2.L$0 = str7;
                        userRepositoryImpl$signInWithName$2.L$1 = str8;
                        userRepositoryImpl$signInWithName$2.L$2 = null;
                        userRepositoryImpl$signInWithName$2.label = 6;
                        objAwait5 = TasksKt.await(task6, userRepositoryImpl$signInWithName$2);
                        if (objAwait5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str9 = str8;
                        str12 = str7;
                        str2 = str9;
                        return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                        str2 = str11;
                        return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                    case 2:
                        z2 = false;
                        UserRepositoryImpl userRepositoryImpl3 = (UserRepositoryImpl) userRepositoryImpl$signInWithName$2.L$1;
                        str3 = (String) userRepositoryImpl$signInWithName$2.L$0;
                        ResultKt.throwOnFailure(obj);
                        userRepositoryImpl = userRepositoryImpl3;
                        objAwait2 = obj;
                        user = ((AuthResult) objAwait2).getUser();
                        if (user != null || (uid2 = user.getUid()) == null) {
                            throw new IllegalStateException("No se pudo crear sesión".toString());
                        }
                        str4 = str3;
                        z3 = z2;
                        uid = uid2;
                        userRepositoryImpl2 = userRepositoryImpl;
                        Intrinsics.checkNotNull(uid);
                        str11 = uid;
                        SharedPreferences prefs4 = userRepositoryImpl2.getPrefs();
                        Intrinsics.checkNotNullExpressionValue(prefs4, "<get-prefs>(...)");
                        SharedPreferences.Editor editorEdit4 = prefs4.edit();
                        editorEdit4.putString("user_id", str11);
                        editorEdit4.putString("user_name", StringsKt.trim((CharSequence) str4).toString());
                        editorEdit4.apply();
                        Task<DocumentSnapshot> task7 = userRepositoryImpl2.getUsersCollection().document(str11).get();
                        Intrinsics.checkNotNullExpressionValue(task7, "get(...)");
                        userRepositoryImpl$signInWithName$2.L$0 = str4;
                        userRepositoryImpl$signInWithName$2.L$1 = userRepositoryImpl2;
                        userRepositoryImpl$signInWithName$2.L$2 = str11;
                        userRepositoryImpl$signInWithName$2.label = 4;
                        objAwait3 = TasksKt.await(task7, userRepositoryImpl$signInWithName$2);
                        if (objAwait3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str5 = str11;
                        z4 = z3;
                        str6 = str4;
                        if (((DocumentSnapshot) objAwait3).exists()) {
                            Task<Void> taskUpdate4 = userRepositoryImpl2.getUsersCollection().document(str5).update(HintConstants.AUTOFILL_HINT_NAME, StringsKt.trim((CharSequence) str6).toString(), new Object[0]);
                            Intrinsics.checkNotNullExpressionValue(taskUpdate4, "update(...)");
                            userRepositoryImpl$signInWithName$2.L$0 = str6;
                            userRepositoryImpl$signInWithName$2.L$1 = str5;
                            userRepositoryImpl$signInWithName$2.L$2 = null;
                            userRepositoryImpl$signInWithName$2.label = 5;
                            objAwait4 = TasksKt.await(taskUpdate4, userRepositoryImpl$signInWithName$2);
                            if (objAwait4 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str12 = str6;
                            str9 = str5;
                            str2 = str9;
                            return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                        }
                        DocumentReference documentReferenceDocument4 = userRepositoryImpl2.getUsersCollection().document(str5);
                        str10 = str6;
                        str8 = str5;
                        Task<Void> task8 = documentReferenceDocument4.set(new UserDto(str5, StringsKt.trim((CharSequence) str6).toString(), null, false, null, 28, null));
                        Intrinsics.checkNotNullExpressionValue(task8, "set(...)");
                        str7 = str10;
                        userRepositoryImpl$signInWithName$2.L$0 = str7;
                        userRepositoryImpl$signInWithName$2.L$1 = str8;
                        userRepositoryImpl$signInWithName$2.L$2 = null;
                        userRepositoryImpl$signInWithName$2.label = 6;
                        objAwait5 = TasksKt.await(task8, userRepositoryImpl$signInWithName$2);
                        if (objAwait5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str9 = str8;
                        str12 = str7;
                        str2 = str9;
                        return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                        str2 = str11;
                        return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                    case 3:
                        userRepositoryImpl2 = (UserRepositoryImpl) userRepositoryImpl$signInWithName$2.L$1;
                        str3 = (String) userRepositoryImpl$signInWithName$2.L$0;
                        ResultKt.throwOnFailure(obj);
                        z = false;
                        objAwait = obj;
                        user2 = ((AuthResult) objAwait).getUser();
                        if (user2 != null) {
                            break;
                        }
                        throw new IllegalStateException("No se pudo crear sesión".toString());
                    case 4:
                        z4 = false;
                        str8 = (String) userRepositoryImpl$signInWithName$2.L$2;
                        UserRepositoryImpl userRepositoryImpl4 = (UserRepositoryImpl) userRepositoryImpl$signInWithName$2.L$1;
                        str7 = (String) userRepositoryImpl$signInWithName$2.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            str5 = str8;
                            str6 = str7;
                            userRepositoryImpl2 = userRepositoryImpl4;
                            objAwait3 = obj;
                            if (((DocumentSnapshot) objAwait3).exists()) {
                                Task<Void> taskUpdate5 = userRepositoryImpl2.getUsersCollection().document(str5).update(HintConstants.AUTOFILL_HINT_NAME, StringsKt.trim((CharSequence) str6).toString(), new Object[0]);
                                Intrinsics.checkNotNullExpressionValue(taskUpdate5, "update(...)");
                                userRepositoryImpl$signInWithName$2.L$0 = str6;
                                userRepositoryImpl$signInWithName$2.L$1 = str5;
                                userRepositoryImpl$signInWithName$2.L$2 = null;
                                userRepositoryImpl$signInWithName$2.label = 5;
                                objAwait4 = TasksKt.await(taskUpdate5, userRepositoryImpl$signInWithName$2);
                                if (objAwait4 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str12 = str6;
                                str9 = str5;
                                str2 = str9;
                                return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                            }
                            DocumentReference documentReferenceDocument5 = userRepositoryImpl2.getUsersCollection().document(str5);
                            str10 = str6;
                            str8 = str5;
                            Task<Void> task9 = documentReferenceDocument5.set(new UserDto(str5, StringsKt.trim((CharSequence) str6).toString(), null, false, null, 28, null));
                            Intrinsics.checkNotNullExpressionValue(task9, "set(...)");
                            str7 = str10;
                            userRepositoryImpl$signInWithName$2.L$0 = str7;
                            userRepositoryImpl$signInWithName$2.L$1 = str8;
                            userRepositoryImpl$signInWithName$2.L$2 = null;
                            userRepositoryImpl$signInWithName$2.label = 6;
                            objAwait5 = TasksKt.await(task9, userRepositoryImpl$signInWithName$2);
                            if (objAwait5 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str9 = str8;
                            str12 = str7;
                            str2 = str9;
                            return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                        } catch (Exception e7) {
                            str11 = str8;
                            str12 = str7;
                        }
                        str2 = str11;
                        return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                    case 5:
                        str9 = (String) userRepositoryImpl$signInWithName$2.L$1;
                        str12 = (String) userRepositoryImpl$signInWithName$2.L$0;
                        ResultKt.throwOnFailure(obj);
                        objAwait4 = obj;
                        str2 = str9;
                        return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                    case 6:
                        str9 = (String) userRepositoryImpl$signInWithName$2.L$1;
                        str12 = (String) userRepositoryImpl$signInWithName$2.L$0;
                        ResultKt.throwOnFailure(obj);
                        objAwait5 = obj;
                        str2 = str9;
                        return Result.m7787constructorimpl(new User(str2, StringsKt.trim((CharSequence) str12).toString(), null, null, null, false, 60, null));
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e8) {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.foodrankchallenge.domain.repository.UserRepository
    public Object signOut(Continuation<? super Unit> continuation) {
        SharedPreferences prefs = getPrefs();
        Intrinsics.checkNotNullExpressionValue(prefs, "<get-prefs>(...)");
        SharedPreferences.Editor editorEdit = prefs.edit();
        editorEdit.clear();
        editorEdit.apply();
        this.auth.signOut();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.foodrankchallenge.domain.repository.UserRepository
    /* JADX INFO: renamed from: updateProfile-0E7RQCE, reason: not valid java name */
    public Object mo7135updateProfile0E7RQCE(String str, String str2, Continuation<? super Result<Unit>> continuation) {
        UserRepositoryImpl$updateProfile$1 userRepositoryImpl$updateProfile$1;
        UserRepositoryImpl userRepositoryImpl;
        boolean z;
        String uid;
        Map<String, Object> mapMutableMapOf;
        Object objUploadProfilePhoto;
        String str3;
        Task<Void> taskUpdate;
        if (continuation instanceof UserRepositoryImpl$updateProfile$1) {
            userRepositoryImpl$updateProfile$1 = (UserRepositoryImpl$updateProfile$1) continuation;
            if ((userRepositoryImpl$updateProfile$1.label & Integer.MIN_VALUE) != 0) {
                userRepositoryImpl$updateProfile$1.label -= Integer.MIN_VALUE;
            } else {
                userRepositoryImpl$updateProfile$1 = new UserRepositoryImpl$updateProfile$1(this, continuation);
            }
        } else {
            userRepositoryImpl$updateProfile$1 = new UserRepositoryImpl$updateProfile$1(this, continuation);
        }
        UserRepositoryImpl$updateProfile$1 userRepositoryImpl$updateProfile$2 = userRepositoryImpl$updateProfile$1;
        Object obj = userRepositoryImpl$updateProfile$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (userRepositoryImpl$updateProfile$2.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    userRepositoryImpl = this;
                    z = false;
                    FirebaseUser currentUser = userRepositoryImpl.auth.getCurrentUser();
                    if (currentUser == null || (uid = currentUser.getUid()) == null) {
                        throw new IllegalStateException("No autenticado".toString());
                    }
                    SharedPreferences prefs = userRepositoryImpl.getPrefs();
                    Intrinsics.checkNotNullExpressionValue(prefs, "<get-prefs>(...)");
                    SharedPreferences.Editor editorEdit = prefs.edit();
                    editorEdit.putString("user_name", StringsKt.trim((CharSequence) str).toString());
                    editorEdit.apply();
                    mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(HintConstants.AUTOFILL_HINT_NAME, StringsKt.trim((CharSequence) str).toString()));
                    if (str2 != null) {
                        Uri uri = Uri.parse(str2);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        userRepositoryImpl$updateProfile$2.L$0 = userRepositoryImpl;
                        userRepositoryImpl$updateProfile$2.L$1 = mapMutableMapOf;
                        userRepositoryImpl$updateProfile$2.L$2 = uid;
                        userRepositoryImpl$updateProfile$2.label = 1;
                        objUploadProfilePhoto = userRepositoryImpl.uploadProfilePhoto(uid, uri, userRepositoryImpl$updateProfile$2);
                        if (objUploadProfilePhoto == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str3 = uid;
                        mapMutableMapOf.put("profilePhotoUrl", (String) objUploadProfilePhoto);
                        uid = str3;
                    }
                    taskUpdate = userRepositoryImpl.getUsersCollection().document(uid).update(mapMutableMapOf);
                    Intrinsics.checkNotNullExpressionValue(taskUpdate, "update(...)");
                    userRepositoryImpl$updateProfile$2.L$0 = null;
                    userRepositoryImpl$updateProfile$2.L$1 = null;
                    userRepositoryImpl$updateProfile$2.L$2 = null;
                    userRepositoryImpl$updateProfile$2.label = 2;
                    if (TasksKt.await(taskUpdate, userRepositoryImpl$updateProfile$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Result.m7787constructorimpl(Unit.INSTANCE);
                case 1:
                    z = false;
                    str3 = (String) userRepositoryImpl$updateProfile$2.L$2;
                    mapMutableMapOf = (Map) userRepositoryImpl$updateProfile$2.L$1;
                    userRepositoryImpl = (UserRepositoryImpl) userRepositoryImpl$updateProfile$2.L$0;
                    ResultKt.throwOnFailure(obj);
                    objUploadProfilePhoto = obj;
                    mapMutableMapOf.put("profilePhotoUrl", (String) objUploadProfilePhoto);
                    uid = str3;
                    taskUpdate = userRepositoryImpl.getUsersCollection().document(uid).update(mapMutableMapOf);
                    Intrinsics.checkNotNullExpressionValue(taskUpdate, "update(...)");
                    userRepositoryImpl$updateProfile$2.L$0 = null;
                    userRepositoryImpl$updateProfile$2.L$1 = null;
                    userRepositoryImpl$updateProfile$2.L$2 = null;
                    userRepositoryImpl$updateProfile$2.label = 2;
                    if (TasksKt.await(taskUpdate, userRepositoryImpl$updateProfile$2) == coroutine_suspended) {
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
