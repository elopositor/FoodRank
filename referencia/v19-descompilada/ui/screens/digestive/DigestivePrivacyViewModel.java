package com.foodrankchallenge.ui.screens.digestive;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.model.DigestivePrivacySettings;
import com.foodrankchallenge.domain.model.User;
import com.foodrankchallenge.domain.repository.DigestiveRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: DigestivePrivacyViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010J\u001a\u0010\u0014\u001a\u00020\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016J\u0006\u0010\u0018\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/foodrankchallenge/ui/screens/digestive/DigestivePrivacyViewModel;", "Landroidx/lifecycle/ViewModel;", "digestiveRepository", "Lcom/foodrankchallenge/domain/repository/DigestiveRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/DigestiveRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/digestive/DigestivePrivacyUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "userId", "", "onPartnerIdChange", "", "v", "onSettingChange", "update", "Lkotlin/Function1;", "Lcom/foodrankchallenge/domain/model/DigestivePrivacySettings;", "save", "clearMessages", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigestivePrivacyViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<DigestivePrivacyUiState> _uiState;
    private final DigestiveRepository digestiveRepository;
    private final StateFlow<DigestivePrivacyUiState> uiState;
    private final String userId;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: DigestivePrivacyViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyViewModel$1", f = "DigestivePrivacyViewModel.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DigestivePrivacyViewModel.this.new AnonymousClass1(continuation);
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
                    Flow<DigestivePrivacySettings> privacySettings = DigestivePrivacyViewModel.this.digestiveRepository.getPrivacySettings(DigestivePrivacyViewModel.this.userId);
                    final DigestivePrivacyViewModel digestivePrivacyViewModel = DigestivePrivacyViewModel.this;
                    this.label = 1;
                    if (privacySettings.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyViewModel.1.1
                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(DigestivePrivacySettings digestivePrivacySettings, Continuation<? super Unit> continuation) {
                            Object value;
                            DigestivePrivacyUiState digestivePrivacyUiState;
                            String partnerUserId;
                            MutableStateFlow mutableStateFlow = digestivePrivacyViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                                digestivePrivacyUiState = (DigestivePrivacyUiState) value;
                                partnerUserId = digestivePrivacySettings.getPartnerUserId();
                                if (partnerUserId == null) {
                                    partnerUserId = "";
                                }
                            } while (!mutableStateFlow.compareAndSet(value, DigestivePrivacyUiState.copy$default(digestivePrivacyUiState, digestivePrivacySettings, partnerUserId, null, false, false, null, null, 116, null)));
                            return Unit.INSTANCE;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((DigestivePrivacySettings) obj2, (Continuation<? super Unit>) continuation);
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: DigestivePrivacyViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyViewModel$2", f = "DigestivePrivacyViewModel.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DigestivePrivacyViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM7796unboximpl;
            Object value;
            DigestivePrivacyUiState digestivePrivacyUiState;
            ArrayList arrayList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objMo7132getAllUsersIoAF18A = DigestivePrivacyViewModel.this.userRepository.mo7132getAllUsersIoAF18A(this);
                    if (objMo7132getAllUsersIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7132getAllUsersIoAF18A;
                    break;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            DigestivePrivacyViewModel digestivePrivacyViewModel = DigestivePrivacyViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                List list = (List) objM7796unboximpl;
                MutableStateFlow mutableStateFlow = digestivePrivacyViewModel._uiState;
                do {
                    value = mutableStateFlow.getValue();
                    digestivePrivacyUiState = (DigestivePrivacyUiState) value;
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (!Intrinsics.areEqual(((User) obj2).getId(), digestivePrivacyViewModel.userId)) {
                            arrayList.add(obj2);
                        }
                    }
                } while (!mutableStateFlow.compareAndSet(value, DigestivePrivacyUiState.copy$default(digestivePrivacyUiState, null, null, arrayList, false, false, null, null, 123, null)));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyViewModel$save$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DigestivePrivacyViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyViewModel$save$1", f = "DigestivePrivacyViewModel.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    static final class C07701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DigestivePrivacySettings $newSettings;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07701(DigestivePrivacySettings digestivePrivacySettings, Continuation<? super C07701> continuation) {
            super(2, continuation);
            this.$newSettings = digestivePrivacySettings;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DigestivePrivacyViewModel.this.new C07701(this.$newSettings, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07701) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objM7796unboximpl;
            Object value2;
            Object value3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = DigestivePrivacyViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value, DigestivePrivacyUiState.copy$default((DigestivePrivacyUiState) value, null, null, null, false, true, null, null, 47, null)));
                    this.label = 1;
                    Object objMo7094savePrivacySettings0E7RQCE = DigestivePrivacyViewModel.this.digestiveRepository.mo7094savePrivacySettings0E7RQCE(DigestivePrivacyViewModel.this.userId, this.$newSettings, this);
                    if (objMo7094savePrivacySettings0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7094savePrivacySettings0E7RQCE;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            DigestivePrivacyViewModel digestivePrivacyViewModel = DigestivePrivacyViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                MutableStateFlow mutableStateFlow2 = digestivePrivacyViewModel._uiState;
                do {
                    value3 = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value3, DigestivePrivacyUiState.copy$default((DigestivePrivacyUiState) value3, null, null, null, false, false, "Configuración guardada", null, 79, null)));
            }
            DigestivePrivacyViewModel digestivePrivacyViewModel2 = DigestivePrivacyViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow3 = digestivePrivacyViewModel2._uiState;
                do {
                    value2 = mutableStateFlow3.getValue();
                } while (!mutableStateFlow3.compareAndSet(value2, DigestivePrivacyUiState.copy$default((DigestivePrivacyUiState) value2, null, null, null, false, false, null, thM7790exceptionOrNullimpl.getMessage(), 47, null)));
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public DigestivePrivacyViewModel(DigestiveRepository digestiveRepository, UserRepository userRepository) {
        DigestivePrivacyUiState value;
        Intrinsics.checkNotNullParameter(digestiveRepository, "digestiveRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.digestiveRepository = digestiveRepository;
        this.userRepository = userRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new DigestivePrivacyUiState(null, null, null, false, false, null, null, 127, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        String currentUserId = this.userRepository.getCurrentUserId();
        this.userId = currentUserId == null ? "" : currentUserId;
        if (this.userId.length() > 0) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(null), 3, null);
        } else {
            MutableStateFlow<DigestivePrivacyUiState> mutableStateFlow = this._uiState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, DigestivePrivacyUiState.copy$default(value, null, null, null, false, false, null, null, 119, null)));
        }
    }

    public final void clearMessages() {
        DigestivePrivacyUiState value;
        MutableStateFlow<DigestivePrivacyUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, DigestivePrivacyUiState.copy$default(value, null, null, null, false, false, null, null, 31, null)));
    }

    public final StateFlow<DigestivePrivacyUiState> getUiState() {
        return this.uiState;
    }

    public final void onPartnerIdChange(String v) {
        DigestivePrivacyUiState value;
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<DigestivePrivacyUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, DigestivePrivacyUiState.copy$default(value, null, StringsKt.trim((CharSequence) v).toString(), null, false, false, null, null, 125, null)));
    }

    public final void onSettingChange(Function1<? super DigestivePrivacySettings, DigestivePrivacySettings> update) {
        DigestivePrivacyUiState value;
        DigestivePrivacyUiState digestivePrivacyUiState;
        Intrinsics.checkNotNullParameter(update, "update");
        MutableStateFlow<DigestivePrivacyUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            digestivePrivacyUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, DigestivePrivacyUiState.copy$default(digestivePrivacyUiState, update.invoke(digestivePrivacyUiState.getSettings()), null, null, false, false, null, null, WebSocketProtocol.PAYLOAD_SHORT, null)));
    }

    public final void save() {
        if (this.userId.length() == 0) {
            return;
        }
        DigestivePrivacyUiState value = this._uiState.getValue();
        DigestivePrivacySettings settings = value.getSettings();
        String partnerIdInput = value.getPartnerIdInput();
        if (StringsKt.isBlank(partnerIdInput)) {
            partnerIdInput = null;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07701(settings.copy((2045 & 1) != 0 ? settings.shareWithPartner : false, (2045 & 2) != 0 ? settings.partnerUserId : partnerIdInput, (2045 & 4) != 0 ? settings.shareMeals : false, (2045 & 8) != 0 ? settings.shareMealPhotos : false, (2045 & 16) != 0 ? settings.shareSymptoms : false, (2045 & 32) != 0 ? settings.shareBowelCount : false, (2045 & 64) != 0 ? settings.shareBristol : false, (2045 & 128) != 0 ? settings.shareBowelPhotos : false, (2045 & 256) != 0 ? settings.shareGas : false, (2045 & 512) != 0 ? settings.shareStatistics : false, (2045 & 1024) != 0 ? settings.shareComments : false), null), 3, null);
    }
}
