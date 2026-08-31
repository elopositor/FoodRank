package com.foodrankchallenge.ui.screens.digestive;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.model.GasRecord;
import com.foodrankchallenge.domain.model.GasSmell;
import com.foodrankchallenge.domain.model.GasType;
import com.foodrankchallenge.domain.model.GasVolume;
import com.foodrankchallenge.domain.repository.DigestiveRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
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
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: LogGasViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0017J\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0017J\u000e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0017J\u000e\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0017J\u000e\u0010 \u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020!J\u0006\u0010\"\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006#"}, d2 = {"Lcom/foodrankchallenge/ui/screens/digestive/LogGasViewModel;", "Landroidx/lifecycle/ViewModel;", "digestiveRepository", "Lcom/foodrankchallenge/domain/repository/DigestiveRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/DigestiveRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/digestive/LogGasUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "onFrequencyChange", "", "v", "", "onIntensityChange", "onSmellChange", "Lcom/foodrankchallenge/domain/model/GasSmell;", "onSoundChange", "", "onVolumeChange", "Lcom/foodrankchallenge/domain/model/GasVolume;", "onTypeChange", "Lcom/foodrankchallenge/domain/model/GasType;", "onPainChange", "onBloatingChange", "onReliefChange", "onUrgencyChange", "onNotesChange", "", "save", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LogGasViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<LogGasUiState> _uiState;
    private final DigestiveRepository digestiveRepository;
    private final StateFlow<LogGasUiState> uiState;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.LogGasViewModel$save$1, reason: invalid class name */
    /* JADX INFO: compiled from: LogGasViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.digestive.LogGasViewModel$save$1", f = "LogGasViewModel.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LogGasUiState $s;
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, LogGasUiState logGasUiState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$uid = str;
            this.$s = logGasUiState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LogGasViewModel.this.new AnonymousClass1(this.$uid, this.$s, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            LogGasUiState logGasUiState;
            Object objMo7092saveGasRecord0E7RQCE;
            Object value2;
            LogGasUiState logGasUiState2;
            Object value3;
            LogGasUiState logGasUiState3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = LogGasViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                        logGasUiState = (LogGasUiState) value;
                    } while (!mutableStateFlow.compareAndSet(value, logGasUiState.copy((40959 & 1) != 0 ? logGasUiState.date : null, (40959 & 2) != 0 ? logGasUiState.time : null, (40959 & 4) != 0 ? logGasUiState.frequency : 0, (40959 & 8) != 0 ? logGasUiState.intensity : 0, (40959 & 16) != 0 ? logGasUiState.smell : null, (40959 & 32) != 0 ? logGasUiState.hasSound : false, (40959 & 64) != 0 ? logGasUiState.volume : null, (40959 & 128) != 0 ? logGasUiState.type : null, (40959 & 256) != 0 ? logGasUiState.hasPain : false, (40959 & 512) != 0 ? logGasUiState.hasBloating : false, (40959 & 1024) != 0 ? logGasUiState.hasRelief : false, (40959 & 2048) != 0 ? logGasUiState.hasUrgency : false, (40959 & 4096) != 0 ? logGasUiState.notes : null, (40959 & 8192) != 0 ? logGasUiState.isSaving : true, (40959 & 16384) != 0 ? logGasUiState.success : false, (40959 & 32768) != 0 ? logGasUiState.error : null)));
                    DigestiveRepository digestiveRepository = LogGasViewModel.this.digestiveRepository;
                    String str = this.$uid;
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    this.label = 1;
                    objMo7092saveGasRecord0E7RQCE = digestiveRepository.mo7092saveGasRecord0E7RQCE(str, new GasRecord(string, this.$uid, this.$s.getDate(), this.$s.getTime(), this.$s.getFrequency(), this.$s.getIntensity(), this.$s.getSmell(), this.$s.getHasSound(), this.$s.getVolume(), this.$s.getType(), this.$s.getHasPain(), this.$s.getHasBloating(), this.$s.getHasRelief(), this.$s.getHasUrgency(), null, null, this.$s.getNotes(), null, 180224, null), this);
                    if (objMo7092saveGasRecord0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objMo7092saveGasRecord0E7RQCE = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LogGasViewModel logGasViewModel = LogGasViewModel.this;
            if (Result.m7794isSuccessimpl(objMo7092saveGasRecord0E7RQCE)) {
                MutableStateFlow mutableStateFlow2 = logGasViewModel._uiState;
                do {
                    value3 = mutableStateFlow2.getValue();
                    logGasUiState3 = (LogGasUiState) value3;
                } while (!mutableStateFlow2.compareAndSet(value3, logGasUiState3.copy((40959 & 1) != 0 ? logGasUiState3.date : null, (40959 & 2) != 0 ? logGasUiState3.time : null, (40959 & 4) != 0 ? logGasUiState3.frequency : 0, (40959 & 8) != 0 ? logGasUiState3.intensity : 0, (40959 & 16) != 0 ? logGasUiState3.smell : null, (40959 & 32) != 0 ? logGasUiState3.hasSound : false, (40959 & 64) != 0 ? logGasUiState3.volume : null, (40959 & 128) != 0 ? logGasUiState3.type : null, (40959 & 256) != 0 ? logGasUiState3.hasPain : false, (40959 & 512) != 0 ? logGasUiState3.hasBloating : false, (40959 & 1024) != 0 ? logGasUiState3.hasRelief : false, (40959 & 2048) != 0 ? logGasUiState3.hasUrgency : false, (40959 & 4096) != 0 ? logGasUiState3.notes : null, (40959 & 8192) != 0 ? logGasUiState3.isSaving : false, (40959 & 16384) != 0 ? logGasUiState3.success : true, (40959 & 32768) != 0 ? logGasUiState3.error : null)));
            }
            LogGasViewModel logGasViewModel2 = LogGasViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objMo7092saveGasRecord0E7RQCE);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow3 = logGasViewModel2._uiState;
                do {
                    value2 = mutableStateFlow3.getValue();
                    logGasUiState2 = (LogGasUiState) value2;
                } while (!mutableStateFlow3.compareAndSet(value2, logGasUiState2.copy((40959 & 1) != 0 ? logGasUiState2.date : null, (40959 & 2) != 0 ? logGasUiState2.time : null, (40959 & 4) != 0 ? logGasUiState2.frequency : 0, (40959 & 8) != 0 ? logGasUiState2.intensity : 0, (40959 & 16) != 0 ? logGasUiState2.smell : null, (40959 & 32) != 0 ? logGasUiState2.hasSound : false, (40959 & 64) != 0 ? logGasUiState2.volume : null, (40959 & 128) != 0 ? logGasUiState2.type : null, (40959 & 256) != 0 ? logGasUiState2.hasPain : false, (40959 & 512) != 0 ? logGasUiState2.hasBloating : false, (40959 & 1024) != 0 ? logGasUiState2.hasRelief : false, (40959 & 2048) != 0 ? logGasUiState2.hasUrgency : false, (40959 & 4096) != 0 ? logGasUiState2.notes : null, (40959 & 8192) != 0 ? logGasUiState2.isSaving : false, (40959 & 16384) != 0 ? logGasUiState2.success : false, (40959 & 32768) != 0 ? logGasUiState2.error : thM7790exceptionOrNullimpl.getMessage())));
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public LogGasViewModel(DigestiveRepository digestiveRepository, UserRepository userRepository) {
        LogGasUiState value;
        LogGasUiState logGasUiState;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(digestiveRepository, "digestiveRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.digestiveRepository = digestiveRepository;
        this.userRepository = userRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new LogGasUiState(null, null, 0, 0, null, false, null, null, false, false, false, false, null, false, false, null, 65535, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        Date date = new Date();
        MutableStateFlow<LogGasUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logGasUiState = value;
            str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            str2 = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(date);
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        } while (!mutableStateFlow.compareAndSet(value, logGasUiState.copy((40959 & 1) != 0 ? logGasUiState.date : str, (40959 & 2) != 0 ? logGasUiState.time : str2, (40959 & 4) != 0 ? logGasUiState.frequency : 0, (40959 & 8) != 0 ? logGasUiState.intensity : 0, (40959 & 16) != 0 ? logGasUiState.smell : null, (40959 & 32) != 0 ? logGasUiState.hasSound : false, (40959 & 64) != 0 ? logGasUiState.volume : null, (40959 & 128) != 0 ? logGasUiState.type : null, (40959 & 256) != 0 ? logGasUiState.hasPain : false, (40959 & 512) != 0 ? logGasUiState.hasBloating : false, (40959 & 1024) != 0 ? logGasUiState.hasRelief : false, (40959 & 2048) != 0 ? logGasUiState.hasUrgency : false, (40959 & 4096) != 0 ? logGasUiState.notes : null, (40959 & 8192) != 0 ? logGasUiState.isSaving : false, (40959 & 16384) != 0 ? logGasUiState.success : false, (40959 & 32768) != 0 ? logGasUiState.error : null)));
    }

    public final StateFlow<LogGasUiState> getUiState() {
        return this.uiState;
    }

    public final void onBloatingChange(boolean v) {
        LogGasUiState value;
        LogGasUiState logGasUiState;
        MutableStateFlow<LogGasUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logGasUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logGasUiState.copy((40959 & 1) != 0 ? logGasUiState.date : null, (40959 & 2) != 0 ? logGasUiState.time : null, (40959 & 4) != 0 ? logGasUiState.frequency : 0, (40959 & 8) != 0 ? logGasUiState.intensity : 0, (40959 & 16) != 0 ? logGasUiState.smell : null, (40959 & 32) != 0 ? logGasUiState.hasSound : false, (40959 & 64) != 0 ? logGasUiState.volume : null, (40959 & 128) != 0 ? logGasUiState.type : null, (40959 & 256) != 0 ? logGasUiState.hasPain : false, (40959 & 512) != 0 ? logGasUiState.hasBloating : v, (40959 & 1024) != 0 ? logGasUiState.hasRelief : false, (40959 & 2048) != 0 ? logGasUiState.hasUrgency : false, (40959 & 4096) != 0 ? logGasUiState.notes : null, (40959 & 8192) != 0 ? logGasUiState.isSaving : false, (40959 & 16384) != 0 ? logGasUiState.success : false, (40959 & 32768) != 0 ? logGasUiState.error : null)));
    }

    public final void onFrequencyChange(int v) {
        LogGasUiState value;
        LogGasUiState logGasUiState;
        MutableStateFlow<LogGasUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logGasUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logGasUiState.copy((40959 & 1) != 0 ? logGasUiState.date : null, (40959 & 2) != 0 ? logGasUiState.time : null, (40959 & 4) != 0 ? logGasUiState.frequency : RangesKt.coerceIn(v, 1, 50), (40959 & 8) != 0 ? logGasUiState.intensity : 0, (40959 & 16) != 0 ? logGasUiState.smell : null, (40959 & 32) != 0 ? logGasUiState.hasSound : false, (40959 & 64) != 0 ? logGasUiState.volume : null, (40959 & 128) != 0 ? logGasUiState.type : null, (40959 & 256) != 0 ? logGasUiState.hasPain : false, (40959 & 512) != 0 ? logGasUiState.hasBloating : false, (40959 & 1024) != 0 ? logGasUiState.hasRelief : false, (40959 & 2048) != 0 ? logGasUiState.hasUrgency : false, (40959 & 4096) != 0 ? logGasUiState.notes : null, (40959 & 8192) != 0 ? logGasUiState.isSaving : false, (40959 & 16384) != 0 ? logGasUiState.success : false, (40959 & 32768) != 0 ? logGasUiState.error : null)));
    }

    public final void onIntensityChange(int v) {
        LogGasUiState value;
        LogGasUiState logGasUiState;
        MutableStateFlow<LogGasUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logGasUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logGasUiState.copy((40959 & 1) != 0 ? logGasUiState.date : null, (40959 & 2) != 0 ? logGasUiState.time : null, (40959 & 4) != 0 ? logGasUiState.frequency : 0, (40959 & 8) != 0 ? logGasUiState.intensity : RangesKt.coerceIn(v, 1, 10), (40959 & 16) != 0 ? logGasUiState.smell : null, (40959 & 32) != 0 ? logGasUiState.hasSound : false, (40959 & 64) != 0 ? logGasUiState.volume : null, (40959 & 128) != 0 ? logGasUiState.type : null, (40959 & 256) != 0 ? logGasUiState.hasPain : false, (40959 & 512) != 0 ? logGasUiState.hasBloating : false, (40959 & 1024) != 0 ? logGasUiState.hasRelief : false, (40959 & 2048) != 0 ? logGasUiState.hasUrgency : false, (40959 & 4096) != 0 ? logGasUiState.notes : null, (40959 & 8192) != 0 ? logGasUiState.isSaving : false, (40959 & 16384) != 0 ? logGasUiState.success : false, (40959 & 32768) != 0 ? logGasUiState.error : null)));
    }

    public final void onNotesChange(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<LogGasUiState> mutableStateFlow = this._uiState;
        while (true) {
            LogGasUiState value = mutableStateFlow.getValue();
            LogGasUiState logGasUiState = value;
            MutableStateFlow<LogGasUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, logGasUiState.copy((40959 & 1) != 0 ? logGasUiState.date : null, (40959 & 2) != 0 ? logGasUiState.time : null, (40959 & 4) != 0 ? logGasUiState.frequency : 0, (40959 & 8) != 0 ? logGasUiState.intensity : 0, (40959 & 16) != 0 ? logGasUiState.smell : null, (40959 & 32) != 0 ? logGasUiState.hasSound : false, (40959 & 64) != 0 ? logGasUiState.volume : null, (40959 & 128) != 0 ? logGasUiState.type : null, (40959 & 256) != 0 ? logGasUiState.hasPain : false, (40959 & 512) != 0 ? logGasUiState.hasBloating : false, (40959 & 1024) != 0 ? logGasUiState.hasRelief : false, (40959 & 2048) != 0 ? logGasUiState.hasUrgency : false, (40959 & 4096) != 0 ? logGasUiState.notes : v, (40959 & 8192) != 0 ? logGasUiState.isSaving : false, (40959 & 16384) != 0 ? logGasUiState.success : false, (40959 & 32768) != 0 ? logGasUiState.error : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onPainChange(boolean v) {
        LogGasUiState value;
        LogGasUiState logGasUiState;
        MutableStateFlow<LogGasUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logGasUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logGasUiState.copy((40959 & 1) != 0 ? logGasUiState.date : null, (40959 & 2) != 0 ? logGasUiState.time : null, (40959 & 4) != 0 ? logGasUiState.frequency : 0, (40959 & 8) != 0 ? logGasUiState.intensity : 0, (40959 & 16) != 0 ? logGasUiState.smell : null, (40959 & 32) != 0 ? logGasUiState.hasSound : false, (40959 & 64) != 0 ? logGasUiState.volume : null, (40959 & 128) != 0 ? logGasUiState.type : null, (40959 & 256) != 0 ? logGasUiState.hasPain : v, (40959 & 512) != 0 ? logGasUiState.hasBloating : false, (40959 & 1024) != 0 ? logGasUiState.hasRelief : false, (40959 & 2048) != 0 ? logGasUiState.hasUrgency : false, (40959 & 4096) != 0 ? logGasUiState.notes : null, (40959 & 8192) != 0 ? logGasUiState.isSaving : false, (40959 & 16384) != 0 ? logGasUiState.success : false, (40959 & 32768) != 0 ? logGasUiState.error : null)));
    }

    public final void onReliefChange(boolean v) {
        LogGasUiState value;
        LogGasUiState logGasUiState;
        MutableStateFlow<LogGasUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logGasUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logGasUiState.copy((40959 & 1) != 0 ? logGasUiState.date : null, (40959 & 2) != 0 ? logGasUiState.time : null, (40959 & 4) != 0 ? logGasUiState.frequency : 0, (40959 & 8) != 0 ? logGasUiState.intensity : 0, (40959 & 16) != 0 ? logGasUiState.smell : null, (40959 & 32) != 0 ? logGasUiState.hasSound : false, (40959 & 64) != 0 ? logGasUiState.volume : null, (40959 & 128) != 0 ? logGasUiState.type : null, (40959 & 256) != 0 ? logGasUiState.hasPain : false, (40959 & 512) != 0 ? logGasUiState.hasBloating : false, (40959 & 1024) != 0 ? logGasUiState.hasRelief : v, (40959 & 2048) != 0 ? logGasUiState.hasUrgency : false, (40959 & 4096) != 0 ? logGasUiState.notes : null, (40959 & 8192) != 0 ? logGasUiState.isSaving : false, (40959 & 16384) != 0 ? logGasUiState.success : false, (40959 & 32768) != 0 ? logGasUiState.error : null)));
    }

    public final void onSmellChange(GasSmell v) {
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<LogGasUiState> mutableStateFlow = this._uiState;
        while (true) {
            LogGasUiState value = mutableStateFlow.getValue();
            LogGasUiState logGasUiState = value;
            MutableStateFlow<LogGasUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, logGasUiState.copy((40959 & 1) != 0 ? logGasUiState.date : null, (40959 & 2) != 0 ? logGasUiState.time : null, (40959 & 4) != 0 ? logGasUiState.frequency : 0, (40959 & 8) != 0 ? logGasUiState.intensity : 0, (40959 & 16) != 0 ? logGasUiState.smell : v, (40959 & 32) != 0 ? logGasUiState.hasSound : false, (40959 & 64) != 0 ? logGasUiState.volume : null, (40959 & 128) != 0 ? logGasUiState.type : null, (40959 & 256) != 0 ? logGasUiState.hasPain : false, (40959 & 512) != 0 ? logGasUiState.hasBloating : false, (40959 & 1024) != 0 ? logGasUiState.hasRelief : false, (40959 & 2048) != 0 ? logGasUiState.hasUrgency : false, (40959 & 4096) != 0 ? logGasUiState.notes : null, (40959 & 8192) != 0 ? logGasUiState.isSaving : false, (40959 & 16384) != 0 ? logGasUiState.success : false, (40959 & 32768) != 0 ? logGasUiState.error : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onSoundChange(boolean v) {
        LogGasUiState value;
        LogGasUiState logGasUiState;
        MutableStateFlow<LogGasUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logGasUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logGasUiState.copy((40959 & 1) != 0 ? logGasUiState.date : null, (40959 & 2) != 0 ? logGasUiState.time : null, (40959 & 4) != 0 ? logGasUiState.frequency : 0, (40959 & 8) != 0 ? logGasUiState.intensity : 0, (40959 & 16) != 0 ? logGasUiState.smell : null, (40959 & 32) != 0 ? logGasUiState.hasSound : v, (40959 & 64) != 0 ? logGasUiState.volume : null, (40959 & 128) != 0 ? logGasUiState.type : null, (40959 & 256) != 0 ? logGasUiState.hasPain : false, (40959 & 512) != 0 ? logGasUiState.hasBloating : false, (40959 & 1024) != 0 ? logGasUiState.hasRelief : false, (40959 & 2048) != 0 ? logGasUiState.hasUrgency : false, (40959 & 4096) != 0 ? logGasUiState.notes : null, (40959 & 8192) != 0 ? logGasUiState.isSaving : false, (40959 & 16384) != 0 ? logGasUiState.success : false, (40959 & 32768) != 0 ? logGasUiState.error : null)));
    }

    public final void onTypeChange(GasType v) {
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<LogGasUiState> mutableStateFlow = this._uiState;
        while (true) {
            LogGasUiState value = mutableStateFlow.getValue();
            LogGasUiState logGasUiState = value;
            MutableStateFlow<LogGasUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, logGasUiState.copy((40959 & 1) != 0 ? logGasUiState.date : null, (40959 & 2) != 0 ? logGasUiState.time : null, (40959 & 4) != 0 ? logGasUiState.frequency : 0, (40959 & 8) != 0 ? logGasUiState.intensity : 0, (40959 & 16) != 0 ? logGasUiState.smell : null, (40959 & 32) != 0 ? logGasUiState.hasSound : false, (40959 & 64) != 0 ? logGasUiState.volume : null, (40959 & 128) != 0 ? logGasUiState.type : v, (40959 & 256) != 0 ? logGasUiState.hasPain : false, (40959 & 512) != 0 ? logGasUiState.hasBloating : false, (40959 & 1024) != 0 ? logGasUiState.hasRelief : false, (40959 & 2048) != 0 ? logGasUiState.hasUrgency : false, (40959 & 4096) != 0 ? logGasUiState.notes : null, (40959 & 8192) != 0 ? logGasUiState.isSaving : false, (40959 & 16384) != 0 ? logGasUiState.success : false, (40959 & 32768) != 0 ? logGasUiState.error : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onUrgencyChange(boolean v) {
        LogGasUiState value;
        LogGasUiState logGasUiState;
        MutableStateFlow<LogGasUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logGasUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logGasUiState.copy((40959 & 1) != 0 ? logGasUiState.date : null, (40959 & 2) != 0 ? logGasUiState.time : null, (40959 & 4) != 0 ? logGasUiState.frequency : 0, (40959 & 8) != 0 ? logGasUiState.intensity : 0, (40959 & 16) != 0 ? logGasUiState.smell : null, (40959 & 32) != 0 ? logGasUiState.hasSound : false, (40959 & 64) != 0 ? logGasUiState.volume : null, (40959 & 128) != 0 ? logGasUiState.type : null, (40959 & 256) != 0 ? logGasUiState.hasPain : false, (40959 & 512) != 0 ? logGasUiState.hasBloating : false, (40959 & 1024) != 0 ? logGasUiState.hasRelief : false, (40959 & 2048) != 0 ? logGasUiState.hasUrgency : v, (40959 & 4096) != 0 ? logGasUiState.notes : null, (40959 & 8192) != 0 ? logGasUiState.isSaving : false, (40959 & 16384) != 0 ? logGasUiState.success : false, (40959 & 32768) != 0 ? logGasUiState.error : null)));
    }

    public final void onVolumeChange(GasVolume v) {
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<LogGasUiState> mutableStateFlow = this._uiState;
        while (true) {
            LogGasUiState value = mutableStateFlow.getValue();
            LogGasUiState logGasUiState = value;
            MutableStateFlow<LogGasUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, logGasUiState.copy((40959 & 1) != 0 ? logGasUiState.date : null, (40959 & 2) != 0 ? logGasUiState.time : null, (40959 & 4) != 0 ? logGasUiState.frequency : 0, (40959 & 8) != 0 ? logGasUiState.intensity : 0, (40959 & 16) != 0 ? logGasUiState.smell : null, (40959 & 32) != 0 ? logGasUiState.hasSound : false, (40959 & 64) != 0 ? logGasUiState.volume : v, (40959 & 128) != 0 ? logGasUiState.type : null, (40959 & 256) != 0 ? logGasUiState.hasPain : false, (40959 & 512) != 0 ? logGasUiState.hasBloating : false, (40959 & 1024) != 0 ? logGasUiState.hasRelief : false, (40959 & 2048) != 0 ? logGasUiState.hasUrgency : false, (40959 & 4096) != 0 ? logGasUiState.notes : null, (40959 & 8192) != 0 ? logGasUiState.isSaving : false, (40959 & 16384) != 0 ? logGasUiState.success : false, (40959 & 32768) != 0 ? logGasUiState.error : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void save() {
        String currentUserId = this.userRepository.getCurrentUserId();
        if (currentUserId == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(currentUserId, this._uiState.getValue(), null), 3, null);
    }
}
