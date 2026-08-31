package com.foodrankchallenge.ui.screens.profile;

import android.net.Uri;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.data.notification.NotificationPreferences;
import com.foodrankchallenge.data.notification.NotificationScheduler;
import com.foodrankchallenge.domain.model.User;
import com.foodrankchallenge.domain.repository.EvaluationRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ProfileViewModel.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0014J\u001e\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fJ\u001e\u0010!\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\""}, d2 = {"Lcom/foodrankchallenge/ui/screens/profile/ProfileViewModel;", "Landroidx/lifecycle/ViewModel;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "evaluationRepository", "Lcom/foodrankchallenge/domain/repository/EvaluationRepository;", "notifPrefs", "Lcom/foodrankchallenge/data/notification/NotificationPreferences;", "notifScheduler", "Lcom/foodrankchallenge/data/notification/NotificationScheduler;", "<init>", "(Lcom/foodrankchallenge/domain/repository/UserRepository;Lcom/foodrankchallenge/domain/repository/EvaluationRepository;Lcom/foodrankchallenge/data/notification/NotificationPreferences;Lcom/foodrankchallenge/data/notification/NotificationScheduler;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/profile/ProfileUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadStats", "", "userId", "", "updatePhoto", "uri", "Landroid/net/Uri;", "signOut", "setWellnessNotification", "enabled", "", "hour", "", "minute", "setMoodNotification", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProfileViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<ProfileUiState> _uiState;
    private final EvaluationRepository evaluationRepository;
    private final NotificationPreferences notifPrefs;
    private final NotificationScheduler notifScheduler;
    private final StateFlow<ProfileUiState> uiState;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.profile.ProfileViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.profile.ProfileViewModel$2", f = "ProfileViewModel.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Flow flowFilterNotNull = FlowKt.filterNotNull(ProfileViewModel.this.userRepository.getCurrentUser());
                    final ProfileViewModel profileViewModel = ProfileViewModel.this;
                    this.label = 1;
                    if (flowFilterNotNull.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileViewModel.2.1
                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(User user, Continuation<? super Unit> continuation) {
                            Object value;
                            ProfileUiState profileUiState;
                            MutableStateFlow mutableStateFlow = profileViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                                profileUiState = (ProfileUiState) value;
                            } while (!mutableStateFlow.compareAndSet(value, profileUiState.copy((PointerIconCompat.TYPE_ZOOM_IN & 1) != 0 ? profileUiState.user : user, (PointerIconCompat.TYPE_ZOOM_IN & 2) != 0 ? profileUiState.stats : null, (PointerIconCompat.TYPE_ZOOM_IN & 4) != 0 ? profileUiState.isLoading : false, (PointerIconCompat.TYPE_ZOOM_IN & 8) != 0 ? profileUiState.isUploadingPhoto : false, (PointerIconCompat.TYPE_ZOOM_IN & 16) != 0 ? profileUiState.wellnessEnabled : false, (PointerIconCompat.TYPE_ZOOM_IN & 32) != 0 ? profileUiState.wellnessHour : 0, (PointerIconCompat.TYPE_ZOOM_IN & 64) != 0 ? profileUiState.wellnessMinute : 0, (PointerIconCompat.TYPE_ZOOM_IN & 128) != 0 ? profileUiState.moodEnabled : false, (PointerIconCompat.TYPE_ZOOM_IN & 256) != 0 ? profileUiState.moodHour : 0, (PointerIconCompat.TYPE_ZOOM_IN & 512) != 0 ? profileUiState.moodMinute : 0)));
                            profileViewModel.loadStats(user.getId());
                            return Unit.INSTANCE;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((User) obj2, (Continuation<? super Unit>) continuation);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.profile.ProfileViewModel$loadStats$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.profile.ProfileViewModel$loadStats$1", f = "ProfileViewModel.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileViewModel.this.new AnonymousClass1(this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM7796unboximpl;
            Object value;
            ProfileUiState profileUiState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objMo7108getUserStatsgIAlus = ProfileViewModel.this.evaluationRepository.mo7108getUserStatsgIAlus(this.$userId, this);
                    if (objMo7108getUserStatsgIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7108getUserStatsgIAlus;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ProfileViewModel profileViewModel = ProfileViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                Map map = (Map) objM7796unboximpl;
                MutableStateFlow mutableStateFlow = profileViewModel._uiState;
                do {
                    value = mutableStateFlow.getValue();
                    profileUiState = (ProfileUiState) value;
                } while (!mutableStateFlow.compareAndSet(value, profileUiState.copy((PointerIconCompat.TYPE_ZOOM_IN & 1) != 0 ? profileUiState.user : null, (PointerIconCompat.TYPE_ZOOM_IN & 2) != 0 ? profileUiState.stats : map, (PointerIconCompat.TYPE_ZOOM_IN & 4) != 0 ? profileUiState.isLoading : false, (PointerIconCompat.TYPE_ZOOM_IN & 8) != 0 ? profileUiState.isUploadingPhoto : false, (PointerIconCompat.TYPE_ZOOM_IN & 16) != 0 ? profileUiState.wellnessEnabled : false, (PointerIconCompat.TYPE_ZOOM_IN & 32) != 0 ? profileUiState.wellnessHour : 0, (PointerIconCompat.TYPE_ZOOM_IN & 64) != 0 ? profileUiState.wellnessMinute : 0, (PointerIconCompat.TYPE_ZOOM_IN & 128) != 0 ? profileUiState.moodEnabled : false, (PointerIconCompat.TYPE_ZOOM_IN & 256) != 0 ? profileUiState.moodHour : 0, (PointerIconCompat.TYPE_ZOOM_IN & 512) != 0 ? profileUiState.moodMinute : 0)));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.profile.ProfileViewModel$signOut$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.profile.ProfileViewModel$signOut$1", f = "ProfileViewModel.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
    static final class C07911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C07911(Continuation<? super C07911> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileViewModel.this.new C07911(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (ProfileViewModel.this.userRepository.signOut(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.profile.ProfileViewModel$updatePhoto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.profile.ProfileViewModel$updatePhoto$1", f = "ProfileViewModel.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    static final class C07921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $name;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07921(String str, Uri uri, Continuation<? super C07921> continuation) {
            super(2, continuation);
            this.$name = str;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileViewModel.this.new C07921(this.$name, this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07921) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            ProfileUiState profileUiState;
            Object objM7796unboximpl;
            Object value2;
            ProfileUiState profileUiState2;
            Object value3;
            ProfileUiState profileUiState3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = ProfileViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                        profileUiState = (ProfileUiState) value;
                    } while (!mutableStateFlow.compareAndSet(value, profileUiState.copy((PointerIconCompat.TYPE_ZOOM_IN & 1) != 0 ? profileUiState.user : null, (PointerIconCompat.TYPE_ZOOM_IN & 2) != 0 ? profileUiState.stats : null, (PointerIconCompat.TYPE_ZOOM_IN & 4) != 0 ? profileUiState.isLoading : false, (PointerIconCompat.TYPE_ZOOM_IN & 8) != 0 ? profileUiState.isUploadingPhoto : true, (PointerIconCompat.TYPE_ZOOM_IN & 16) != 0 ? profileUiState.wellnessEnabled : false, (PointerIconCompat.TYPE_ZOOM_IN & 32) != 0 ? profileUiState.wellnessHour : 0, (PointerIconCompat.TYPE_ZOOM_IN & 64) != 0 ? profileUiState.wellnessMinute : 0, (PointerIconCompat.TYPE_ZOOM_IN & 128) != 0 ? profileUiState.moodEnabled : false, (PointerIconCompat.TYPE_ZOOM_IN & 256) != 0 ? profileUiState.moodHour : 0, (PointerIconCompat.TYPE_ZOOM_IN & 512) != 0 ? profileUiState.moodMinute : 0)));
                    this.label = 1;
                    Object objMo7135updateProfile0E7RQCE = ProfileViewModel.this.userRepository.mo7135updateProfile0E7RQCE(this.$name, this.$uri.toString(), this);
                    if (objMo7135updateProfile0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7135updateProfile0E7RQCE;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ProfileViewModel profileViewModel = ProfileViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                MutableStateFlow mutableStateFlow2 = profileViewModel._uiState;
                do {
                    value3 = mutableStateFlow2.getValue();
                    profileUiState3 = (ProfileUiState) value3;
                } while (!mutableStateFlow2.compareAndSet(value3, profileUiState3.copy((PointerIconCompat.TYPE_ZOOM_IN & 1) != 0 ? profileUiState3.user : null, (PointerIconCompat.TYPE_ZOOM_IN & 2) != 0 ? profileUiState3.stats : null, (PointerIconCompat.TYPE_ZOOM_IN & 4) != 0 ? profileUiState3.isLoading : false, (PointerIconCompat.TYPE_ZOOM_IN & 8) != 0 ? profileUiState3.isUploadingPhoto : false, (PointerIconCompat.TYPE_ZOOM_IN & 16) != 0 ? profileUiState3.wellnessEnabled : false, (PointerIconCompat.TYPE_ZOOM_IN & 32) != 0 ? profileUiState3.wellnessHour : 0, (PointerIconCompat.TYPE_ZOOM_IN & 64) != 0 ? profileUiState3.wellnessMinute : 0, (PointerIconCompat.TYPE_ZOOM_IN & 128) != 0 ? profileUiState3.moodEnabled : false, (PointerIconCompat.TYPE_ZOOM_IN & 256) != 0 ? profileUiState3.moodHour : 0, (PointerIconCompat.TYPE_ZOOM_IN & 512) != 0 ? profileUiState3.moodMinute : 0)));
            }
            ProfileViewModel profileViewModel2 = ProfileViewModel.this;
            if (Result.m7790exceptionOrNullimpl(objM7796unboximpl) != null) {
                MutableStateFlow mutableStateFlow3 = profileViewModel2._uiState;
                do {
                    value2 = mutableStateFlow3.getValue();
                    profileUiState2 = (ProfileUiState) value2;
                } while (!mutableStateFlow3.compareAndSet(value2, profileUiState2.copy((PointerIconCompat.TYPE_ZOOM_IN & 1) != 0 ? profileUiState2.user : null, (PointerIconCompat.TYPE_ZOOM_IN & 2) != 0 ? profileUiState2.stats : null, (PointerIconCompat.TYPE_ZOOM_IN & 4) != 0 ? profileUiState2.isLoading : false, (PointerIconCompat.TYPE_ZOOM_IN & 8) != 0 ? profileUiState2.isUploadingPhoto : false, (PointerIconCompat.TYPE_ZOOM_IN & 16) != 0 ? profileUiState2.wellnessEnabled : false, (PointerIconCompat.TYPE_ZOOM_IN & 32) != 0 ? profileUiState2.wellnessHour : 0, (PointerIconCompat.TYPE_ZOOM_IN & 64) != 0 ? profileUiState2.wellnessMinute : 0, (PointerIconCompat.TYPE_ZOOM_IN & 128) != 0 ? profileUiState2.moodEnabled : false, (PointerIconCompat.TYPE_ZOOM_IN & 256) != 0 ? profileUiState2.moodHour : 0, (PointerIconCompat.TYPE_ZOOM_IN & 512) != 0 ? profileUiState2.moodMinute : 0)));
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public ProfileViewModel(UserRepository userRepository, EvaluationRepository evaluationRepository, NotificationPreferences notifPrefs, NotificationScheduler notifScheduler) {
        ProfileUiState value;
        ProfileUiState profileUiState;
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(evaluationRepository, "evaluationRepository");
        Intrinsics.checkNotNullParameter(notifPrefs, "notifPrefs");
        Intrinsics.checkNotNullParameter(notifScheduler, "notifScheduler");
        this.userRepository = userRepository;
        this.evaluationRepository = evaluationRepository;
        this.notifPrefs = notifPrefs;
        this.notifScheduler = notifScheduler;
        this._uiState = StateFlowKt.MutableStateFlow(new ProfileUiState(null, null, false, false, false, 0, 0, false, 0, 0, 1023, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        MutableStateFlow<ProfileUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            profileUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, profileUiState.copy((PointerIconCompat.TYPE_ZOOM_IN & 1) != 0 ? profileUiState.user : null, (PointerIconCompat.TYPE_ZOOM_IN & 2) != 0 ? profileUiState.stats : null, (PointerIconCompat.TYPE_ZOOM_IN & 4) != 0 ? profileUiState.isLoading : false, (PointerIconCompat.TYPE_ZOOM_IN & 8) != 0 ? profileUiState.isUploadingPhoto : false, (PointerIconCompat.TYPE_ZOOM_IN & 16) != 0 ? profileUiState.wellnessEnabled : this.notifPrefs.getWellnessEnabled(), (PointerIconCompat.TYPE_ZOOM_IN & 32) != 0 ? profileUiState.wellnessHour : this.notifPrefs.getWellnessHour(), (PointerIconCompat.TYPE_ZOOM_IN & 64) != 0 ? profileUiState.wellnessMinute : this.notifPrefs.getWellnessMinute(), (PointerIconCompat.TYPE_ZOOM_IN & 128) != 0 ? profileUiState.moodEnabled : this.notifPrefs.getMoodEnabled(), (PointerIconCompat.TYPE_ZOOM_IN & 256) != 0 ? profileUiState.moodHour : this.notifPrefs.getMoodHour(), (PointerIconCompat.TYPE_ZOOM_IN & 512) != 0 ? profileUiState.moodMinute : this.notifPrefs.getMoodMinute())));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadStats(String userId) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(userId, null), 3, null);
    }

    public final StateFlow<ProfileUiState> getUiState() {
        return this.uiState;
    }

    public final void setMoodNotification(boolean enabled, int hour, int minute) {
        this.notifPrefs.setMoodEnabled(enabled);
        this.notifPrefs.setMoodHour(hour);
        this.notifPrefs.setMoodMinute(minute);
        if (enabled) {
            this.notifScheduler.scheduleMood(hour, minute);
        } else {
            this.notifScheduler.cancelMood();
        }
        MutableStateFlow<ProfileUiState> mutableStateFlow = this._uiState;
        while (true) {
            ProfileUiState value = mutableStateFlow.getValue();
            ProfileUiState profileUiState = value;
            MutableStateFlow<ProfileUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, profileUiState.copy((PointerIconCompat.TYPE_ZOOM_IN & 1) != 0 ? profileUiState.user : null, (PointerIconCompat.TYPE_ZOOM_IN & 2) != 0 ? profileUiState.stats : null, (PointerIconCompat.TYPE_ZOOM_IN & 4) != 0 ? profileUiState.isLoading : false, (PointerIconCompat.TYPE_ZOOM_IN & 8) != 0 ? profileUiState.isUploadingPhoto : false, (PointerIconCompat.TYPE_ZOOM_IN & 16) != 0 ? profileUiState.wellnessEnabled : false, (PointerIconCompat.TYPE_ZOOM_IN & 32) != 0 ? profileUiState.wellnessHour : 0, (PointerIconCompat.TYPE_ZOOM_IN & 64) != 0 ? profileUiState.wellnessMinute : 0, (PointerIconCompat.TYPE_ZOOM_IN & 128) != 0 ? profileUiState.moodEnabled : enabled, (PointerIconCompat.TYPE_ZOOM_IN & 256) != 0 ? profileUiState.moodHour : hour, (PointerIconCompat.TYPE_ZOOM_IN & 512) != 0 ? profileUiState.moodMinute : minute))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void setWellnessNotification(boolean enabled, int hour, int minute) {
        this.notifPrefs.setWellnessEnabled(enabled);
        this.notifPrefs.setWellnessHour(hour);
        this.notifPrefs.setWellnessMinute(minute);
        if (enabled) {
            this.notifScheduler.scheduleWellness(hour, minute);
        } else {
            this.notifScheduler.cancelWellness();
        }
        MutableStateFlow<ProfileUiState> mutableStateFlow = this._uiState;
        while (true) {
            ProfileUiState value = mutableStateFlow.getValue();
            ProfileUiState profileUiState = value;
            MutableStateFlow<ProfileUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, profileUiState.copy((PointerIconCompat.TYPE_ZOOM_IN & 1) != 0 ? profileUiState.user : null, (PointerIconCompat.TYPE_ZOOM_IN & 2) != 0 ? profileUiState.stats : null, (PointerIconCompat.TYPE_ZOOM_IN & 4) != 0 ? profileUiState.isLoading : false, (PointerIconCompat.TYPE_ZOOM_IN & 8) != 0 ? profileUiState.isUploadingPhoto : false, (PointerIconCompat.TYPE_ZOOM_IN & 16) != 0 ? profileUiState.wellnessEnabled : enabled, (PointerIconCompat.TYPE_ZOOM_IN & 32) != 0 ? profileUiState.wellnessHour : hour, (PointerIconCompat.TYPE_ZOOM_IN & 64) != 0 ? profileUiState.wellnessMinute : minute, (PointerIconCompat.TYPE_ZOOM_IN & 128) != 0 ? profileUiState.moodEnabled : false, (PointerIconCompat.TYPE_ZOOM_IN & 256) != 0 ? profileUiState.moodHour : 0, (PointerIconCompat.TYPE_ZOOM_IN & 512) != 0 ? profileUiState.moodMinute : 0))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void signOut() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07911(null), 3, null);
    }

    public final void updatePhoto(Uri uri) {
        String name;
        Intrinsics.checkNotNullParameter(uri, "uri");
        User user = this._uiState.getValue().getUser();
        if (user == null || (name = user.getName()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07921(name, uri, null), 3, null);
    }
}
