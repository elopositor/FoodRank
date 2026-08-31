package com.foodrankchallenge.ui.screens.digestive;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.model.BowelColor;
import com.foodrankchallenge.domain.model.BowelMovementRecord;
import com.foodrankchallenge.domain.model.BowelQuantity;
import com.foodrankchallenge.domain.model.DigestiveIndices;
import com.foodrankchallenge.domain.model.HealthWarning;
import com.foodrankchallenge.domain.model.SmellIntensity;
import com.foodrankchallenge.domain.repository.DigestiveRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import com.google.api.Endpoint;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: compiled from: LogBowelViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0012J\u000e\u0010 \u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0012J\u000e\u0010!\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\"\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010%\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010&\u001a\u00020\u0010J\u0006\u0010'\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006("}, d2 = {"Lcom/foodrankchallenge/ui/screens/digestive/LogBowelViewModel;", "Landroidx/lifecycle/ViewModel;", "digestiveRepository", "Lcom/foodrankchallenge/domain/repository/DigestiveRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/DigestiveRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/digestive/LogBowelUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "onBristolChange", "", "type", "", "onQuantityChange", "q", "Lcom/foodrankchallenge/domain/model/BowelQuantity;", "onColorChange", "c", "Lcom/foodrankchallenge/domain/model/BowelColor;", "onSmellChange", "s", "Lcom/foodrankchallenge/domain/model/SmellIntensity;", "onUrgencyChange", "v", "", "onPainChange", "onStrainingChange", "onIncompleteChange", "onNotesChange", "", "onBloodChange", "onMucusChange", "dismissBloodWarning", "save", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LogBowelViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<LogBowelUiState> _uiState;
    private final DigestiveRepository digestiveRepository;
    private final StateFlow<LogBowelUiState> uiState;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.LogBowelViewModel$save$1, reason: invalid class name */
    /* JADX INFO: compiled from: LogBowelViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.digestive.LogBowelViewModel$save$1", f = "LogBowelViewModel.kt", i = {}, l = {Endpoint.TARGET_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LogBowelUiState $s;
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, LogBowelUiState logBowelUiState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$uid = str;
            this.$s = logBowelUiState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LogBowelViewModel.this.new AnonymousClass1(this.$uid, this.$s, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            LogBowelUiState logBowelUiState;
            Object objMo7090saveBowelMovement0E7RQCE;
            Object value2;
            LogBowelUiState logBowelUiState2;
            Object value3;
            LogBowelUiState logBowelUiState3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = LogBowelViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                        logBowelUiState = (LogBowelUiState) value;
                    } while (!mutableStateFlow.compareAndSet(value, logBowelUiState.copy((106495 & 1) != 0 ? logBowelUiState.date : null, (106495 & 2) != 0 ? logBowelUiState.time : null, (106495 & 4) != 0 ? logBowelUiState.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState.quantity : null, (106495 & 16) != 0 ? logBowelUiState.color : null, (106495 & 32) != 0 ? logBowelUiState.smell : null, (106495 & 64) != 0 ? logBowelUiState.urgency : false, (106495 & 128) != 0 ? logBowelUiState.pain : 0, (106495 & 256) != 0 ? logBowelUiState.straining : 0, (106495 & 512) != 0 ? logBowelUiState.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState.blood : false, (106495 & 2048) != 0 ? logBowelUiState.mucus : false, (106495 & 4096) != 0 ? logBowelUiState.notes : null, (106495 & 8192) != 0 ? logBowelUiState.isSaving : true, (106495 & 16384) != 0 ? logBowelUiState.success : false, (106495 & 32768) != 0 ? logBowelUiState.error : null, (106495 & 65536) != 0 ? logBowelUiState.bloodWarning : null)));
                    DigestiveRepository digestiveRepository = LogBowelViewModel.this.digestiveRepository;
                    String str = this.$uid;
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    this.label = 1;
                    objMo7090saveBowelMovement0E7RQCE = digestiveRepository.mo7090saveBowelMovement0E7RQCE(str, new BowelMovementRecord(string, this.$uid, this.$s.getDate(), this.$s.getTime(), this.$s.getBristolType(), this.$s.getQuantity(), this.$s.getColor(), this.$s.getSmell(), this.$s.getUrgency(), this.$s.getPain(), this.$s.getStraining(), this.$s.getIncomplete(), this.$s.getBlood(), this.$s.getMucus(), null, false, this.$s.getNotes(), null, 180224, null), this);
                    if (objMo7090saveBowelMovement0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objMo7090saveBowelMovement0E7RQCE = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LogBowelViewModel logBowelViewModel = LogBowelViewModel.this;
            if (Result.m7794isSuccessimpl(objMo7090saveBowelMovement0E7RQCE)) {
                MutableStateFlow mutableStateFlow2 = logBowelViewModel._uiState;
                do {
                    value3 = mutableStateFlow2.getValue();
                    logBowelUiState3 = (LogBowelUiState) value3;
                } while (!mutableStateFlow2.compareAndSet(value3, logBowelUiState3.copy((106495 & 1) != 0 ? logBowelUiState3.date : null, (106495 & 2) != 0 ? logBowelUiState3.time : null, (106495 & 4) != 0 ? logBowelUiState3.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState3.quantity : null, (106495 & 16) != 0 ? logBowelUiState3.color : null, (106495 & 32) != 0 ? logBowelUiState3.smell : null, (106495 & 64) != 0 ? logBowelUiState3.urgency : false, (106495 & 128) != 0 ? logBowelUiState3.pain : 0, (106495 & 256) != 0 ? logBowelUiState3.straining : 0, (106495 & 512) != 0 ? logBowelUiState3.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState3.blood : false, (106495 & 2048) != 0 ? logBowelUiState3.mucus : false, (106495 & 4096) != 0 ? logBowelUiState3.notes : null, (106495 & 8192) != 0 ? logBowelUiState3.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState3.success : true, (106495 & 32768) != 0 ? logBowelUiState3.error : null, (106495 & 65536) != 0 ? logBowelUiState3.bloodWarning : null)));
            }
            LogBowelViewModel logBowelViewModel2 = LogBowelViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objMo7090saveBowelMovement0E7RQCE);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow3 = logBowelViewModel2._uiState;
                do {
                    value2 = mutableStateFlow3.getValue();
                    logBowelUiState2 = (LogBowelUiState) value2;
                } while (!mutableStateFlow3.compareAndSet(value2, logBowelUiState2.copy((106495 & 1) != 0 ? logBowelUiState2.date : null, (106495 & 2) != 0 ? logBowelUiState2.time : null, (106495 & 4) != 0 ? logBowelUiState2.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState2.quantity : null, (106495 & 16) != 0 ? logBowelUiState2.color : null, (106495 & 32) != 0 ? logBowelUiState2.smell : null, (106495 & 64) != 0 ? logBowelUiState2.urgency : false, (106495 & 128) != 0 ? logBowelUiState2.pain : 0, (106495 & 256) != 0 ? logBowelUiState2.straining : 0, (106495 & 512) != 0 ? logBowelUiState2.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState2.blood : false, (106495 & 2048) != 0 ? logBowelUiState2.mucus : false, (106495 & 4096) != 0 ? logBowelUiState2.notes : null, (106495 & 8192) != 0 ? logBowelUiState2.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState2.success : false, (106495 & 32768) != 0 ? logBowelUiState2.error : thM7790exceptionOrNullimpl.getMessage(), (106495 & 65536) != 0 ? logBowelUiState2.bloodWarning : null)));
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public LogBowelViewModel(DigestiveRepository digestiveRepository, UserRepository userRepository) {
        LogBowelUiState value;
        LogBowelUiState logBowelUiState;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(digestiveRepository, "digestiveRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.digestiveRepository = digestiveRepository;
        this.userRepository = userRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new LogBowelUiState(null, null, 0, null, null, null, false, 0, 0, false, false, false, null, false, false, null, null, 131071, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        Date date = new Date();
        MutableStateFlow<LogBowelUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logBowelUiState = value;
            str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            str2 = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(date);
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        } while (!mutableStateFlow.compareAndSet(value, logBowelUiState.copy((106495 & 1) != 0 ? logBowelUiState.date : str, (106495 & 2) != 0 ? logBowelUiState.time : str2, (106495 & 4) != 0 ? logBowelUiState.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState.quantity : null, (106495 & 16) != 0 ? logBowelUiState.color : null, (106495 & 32) != 0 ? logBowelUiState.smell : null, (106495 & 64) != 0 ? logBowelUiState.urgency : false, (106495 & 128) != 0 ? logBowelUiState.pain : 0, (106495 & 256) != 0 ? logBowelUiState.straining : 0, (106495 & 512) != 0 ? logBowelUiState.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState.blood : false, (106495 & 2048) != 0 ? logBowelUiState.mucus : false, (106495 & 4096) != 0 ? logBowelUiState.notes : null, (106495 & 8192) != 0 ? logBowelUiState.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState.success : false, (106495 & 32768) != 0 ? logBowelUiState.error : null, (106495 & 65536) != 0 ? logBowelUiState.bloodWarning : null)));
    }

    public final void dismissBloodWarning() {
        LogBowelUiState value;
        LogBowelUiState logBowelUiState;
        MutableStateFlow<LogBowelUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logBowelUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logBowelUiState.copy((106495 & 1) != 0 ? logBowelUiState.date : null, (106495 & 2) != 0 ? logBowelUiState.time : null, (106495 & 4) != 0 ? logBowelUiState.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState.quantity : null, (106495 & 16) != 0 ? logBowelUiState.color : null, (106495 & 32) != 0 ? logBowelUiState.smell : null, (106495 & 64) != 0 ? logBowelUiState.urgency : false, (106495 & 128) != 0 ? logBowelUiState.pain : 0, (106495 & 256) != 0 ? logBowelUiState.straining : 0, (106495 & 512) != 0 ? logBowelUiState.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState.blood : false, (106495 & 2048) != 0 ? logBowelUiState.mucus : false, (106495 & 4096) != 0 ? logBowelUiState.notes : null, (106495 & 8192) != 0 ? logBowelUiState.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState.success : false, (106495 & 32768) != 0 ? logBowelUiState.error : null, (106495 & 65536) != 0 ? logBowelUiState.bloodWarning : null)));
    }

    public final StateFlow<LogBowelUiState> getUiState() {
        return this.uiState;
    }

    public final void onBloodChange(boolean v) {
        LogBowelUiState value;
        LogBowelUiState logBowelUiState;
        HealthWarning healthWarning;
        MutableStateFlow<LogBowelUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logBowelUiState = value;
            if (v) {
                healthWarning = (HealthWarning) CollectionsKt.firstOrNull((List) DigestiveIndices.INSTANCE.checkWarnings(new BowelMovementRecord(null, null, null, null, 0, null, null, null, false, logBowelUiState.getPain(), 0, false, v, false, null, false, null, null, 257535, null)));
            } else {
                healthWarning = null;
            }
        } while (!mutableStateFlow.compareAndSet(value, logBowelUiState.copy((106495 & 1) != 0 ? logBowelUiState.date : null, (106495 & 2) != 0 ? logBowelUiState.time : null, (106495 & 4) != 0 ? logBowelUiState.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState.quantity : null, (106495 & 16) != 0 ? logBowelUiState.color : null, (106495 & 32) != 0 ? logBowelUiState.smell : null, (106495 & 64) != 0 ? logBowelUiState.urgency : false, (106495 & 128) != 0 ? logBowelUiState.pain : 0, (106495 & 256) != 0 ? logBowelUiState.straining : 0, (106495 & 512) != 0 ? logBowelUiState.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState.blood : v, (106495 & 2048) != 0 ? logBowelUiState.mucus : false, (106495 & 4096) != 0 ? logBowelUiState.notes : null, (106495 & 8192) != 0 ? logBowelUiState.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState.success : false, (106495 & 32768) != 0 ? logBowelUiState.error : null, (106495 & 65536) != 0 ? logBowelUiState.bloodWarning : healthWarning)));
    }

    public final void onBristolChange(int type) {
        LogBowelUiState value;
        LogBowelUiState logBowelUiState;
        MutableStateFlow<LogBowelUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logBowelUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logBowelUiState.copy((106495 & 1) != 0 ? logBowelUiState.date : null, (106495 & 2) != 0 ? logBowelUiState.time : null, (106495 & 4) != 0 ? logBowelUiState.bristolType : RangesKt.coerceIn(type, 1, 7), (106495 & 8) != 0 ? logBowelUiState.quantity : null, (106495 & 16) != 0 ? logBowelUiState.color : null, (106495 & 32) != 0 ? logBowelUiState.smell : null, (106495 & 64) != 0 ? logBowelUiState.urgency : false, (106495 & 128) != 0 ? logBowelUiState.pain : 0, (106495 & 256) != 0 ? logBowelUiState.straining : 0, (106495 & 512) != 0 ? logBowelUiState.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState.blood : false, (106495 & 2048) != 0 ? logBowelUiState.mucus : false, (106495 & 4096) != 0 ? logBowelUiState.notes : null, (106495 & 8192) != 0 ? logBowelUiState.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState.success : false, (106495 & 32768) != 0 ? logBowelUiState.error : null, (106495 & 65536) != 0 ? logBowelUiState.bloodWarning : null)));
    }

    public final void onColorChange(BowelColor c) {
        Intrinsics.checkNotNullParameter(c, "c");
        MutableStateFlow<LogBowelUiState> mutableStateFlow = this._uiState;
        while (true) {
            LogBowelUiState value = mutableStateFlow.getValue();
            LogBowelUiState logBowelUiState = value;
            MutableStateFlow<LogBowelUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, logBowelUiState.copy((106495 & 1) != 0 ? logBowelUiState.date : null, (106495 & 2) != 0 ? logBowelUiState.time : null, (106495 & 4) != 0 ? logBowelUiState.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState.quantity : null, (106495 & 16) != 0 ? logBowelUiState.color : c, (106495 & 32) != 0 ? logBowelUiState.smell : null, (106495 & 64) != 0 ? logBowelUiState.urgency : false, (106495 & 128) != 0 ? logBowelUiState.pain : 0, (106495 & 256) != 0 ? logBowelUiState.straining : 0, (106495 & 512) != 0 ? logBowelUiState.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState.blood : false, (106495 & 2048) != 0 ? logBowelUiState.mucus : false, (106495 & 4096) != 0 ? logBowelUiState.notes : null, (106495 & 8192) != 0 ? logBowelUiState.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState.success : false, (106495 & 32768) != 0 ? logBowelUiState.error : null, (106495 & 65536) != 0 ? logBowelUiState.bloodWarning : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onIncompleteChange(boolean v) {
        LogBowelUiState value;
        LogBowelUiState logBowelUiState;
        MutableStateFlow<LogBowelUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logBowelUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logBowelUiState.copy((106495 & 1) != 0 ? logBowelUiState.date : null, (106495 & 2) != 0 ? logBowelUiState.time : null, (106495 & 4) != 0 ? logBowelUiState.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState.quantity : null, (106495 & 16) != 0 ? logBowelUiState.color : null, (106495 & 32) != 0 ? logBowelUiState.smell : null, (106495 & 64) != 0 ? logBowelUiState.urgency : false, (106495 & 128) != 0 ? logBowelUiState.pain : 0, (106495 & 256) != 0 ? logBowelUiState.straining : 0, (106495 & 512) != 0 ? logBowelUiState.incomplete : v, (106495 & 1024) != 0 ? logBowelUiState.blood : false, (106495 & 2048) != 0 ? logBowelUiState.mucus : false, (106495 & 4096) != 0 ? logBowelUiState.notes : null, (106495 & 8192) != 0 ? logBowelUiState.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState.success : false, (106495 & 32768) != 0 ? logBowelUiState.error : null, (106495 & 65536) != 0 ? logBowelUiState.bloodWarning : null)));
    }

    public final void onMucusChange(boolean v) {
        LogBowelUiState value;
        LogBowelUiState logBowelUiState;
        MutableStateFlow<LogBowelUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logBowelUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logBowelUiState.copy((106495 & 1) != 0 ? logBowelUiState.date : null, (106495 & 2) != 0 ? logBowelUiState.time : null, (106495 & 4) != 0 ? logBowelUiState.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState.quantity : null, (106495 & 16) != 0 ? logBowelUiState.color : null, (106495 & 32) != 0 ? logBowelUiState.smell : null, (106495 & 64) != 0 ? logBowelUiState.urgency : false, (106495 & 128) != 0 ? logBowelUiState.pain : 0, (106495 & 256) != 0 ? logBowelUiState.straining : 0, (106495 & 512) != 0 ? logBowelUiState.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState.blood : false, (106495 & 2048) != 0 ? logBowelUiState.mucus : v, (106495 & 4096) != 0 ? logBowelUiState.notes : null, (106495 & 8192) != 0 ? logBowelUiState.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState.success : false, (106495 & 32768) != 0 ? logBowelUiState.error : null, (106495 & 65536) != 0 ? logBowelUiState.bloodWarning : null)));
    }

    public final void onNotesChange(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<LogBowelUiState> mutableStateFlow = this._uiState;
        while (true) {
            LogBowelUiState value = mutableStateFlow.getValue();
            LogBowelUiState logBowelUiState = value;
            MutableStateFlow<LogBowelUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, logBowelUiState.copy((106495 & 1) != 0 ? logBowelUiState.date : null, (106495 & 2) != 0 ? logBowelUiState.time : null, (106495 & 4) != 0 ? logBowelUiState.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState.quantity : null, (106495 & 16) != 0 ? logBowelUiState.color : null, (106495 & 32) != 0 ? logBowelUiState.smell : null, (106495 & 64) != 0 ? logBowelUiState.urgency : false, (106495 & 128) != 0 ? logBowelUiState.pain : 0, (106495 & 256) != 0 ? logBowelUiState.straining : 0, (106495 & 512) != 0 ? logBowelUiState.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState.blood : false, (106495 & 2048) != 0 ? logBowelUiState.mucus : false, (106495 & 4096) != 0 ? logBowelUiState.notes : v, (106495 & 8192) != 0 ? logBowelUiState.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState.success : false, (106495 & 32768) != 0 ? logBowelUiState.error : null, (106495 & 65536) != 0 ? logBowelUiState.bloodWarning : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onPainChange(int v) {
        LogBowelUiState value;
        LogBowelUiState logBowelUiState;
        int iCoerceIn;
        HealthWarning healthWarning;
        MutableStateFlow<LogBowelUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logBowelUiState = value;
            iCoerceIn = RangesKt.coerceIn(v, 0, 10);
            if (iCoerceIn >= 8 || logBowelUiState.getBlood()) {
                healthWarning = (HealthWarning) CollectionsKt.firstOrNull((List) DigestiveIndices.INSTANCE.checkWarnings(new BowelMovementRecord(null, null, null, null, 0, null, null, null, false, iCoerceIn, 0, false, logBowelUiState.getBlood(), false, null, false, null, null, 257535, null)));
            } else {
                healthWarning = null;
            }
        } while (!mutableStateFlow.compareAndSet(value, logBowelUiState.copy((106495 & 1) != 0 ? logBowelUiState.date : null, (106495 & 2) != 0 ? logBowelUiState.time : null, (106495 & 4) != 0 ? logBowelUiState.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState.quantity : null, (106495 & 16) != 0 ? logBowelUiState.color : null, (106495 & 32) != 0 ? logBowelUiState.smell : null, (106495 & 64) != 0 ? logBowelUiState.urgency : false, (106495 & 128) != 0 ? logBowelUiState.pain : iCoerceIn, (106495 & 256) != 0 ? logBowelUiState.straining : 0, (106495 & 512) != 0 ? logBowelUiState.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState.blood : false, (106495 & 2048) != 0 ? logBowelUiState.mucus : false, (106495 & 4096) != 0 ? logBowelUiState.notes : null, (106495 & 8192) != 0 ? logBowelUiState.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState.success : false, (106495 & 32768) != 0 ? logBowelUiState.error : null, (106495 & 65536) != 0 ? logBowelUiState.bloodWarning : healthWarning)));
    }

    public final void onQuantityChange(BowelQuantity q) {
        Intrinsics.checkNotNullParameter(q, "q");
        MutableStateFlow<LogBowelUiState> mutableStateFlow = this._uiState;
        while (true) {
            LogBowelUiState value = mutableStateFlow.getValue();
            LogBowelUiState logBowelUiState = value;
            MutableStateFlow<LogBowelUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, logBowelUiState.copy((106495 & 1) != 0 ? logBowelUiState.date : null, (106495 & 2) != 0 ? logBowelUiState.time : null, (106495 & 4) != 0 ? logBowelUiState.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState.quantity : q, (106495 & 16) != 0 ? logBowelUiState.color : null, (106495 & 32) != 0 ? logBowelUiState.smell : null, (106495 & 64) != 0 ? logBowelUiState.urgency : false, (106495 & 128) != 0 ? logBowelUiState.pain : 0, (106495 & 256) != 0 ? logBowelUiState.straining : 0, (106495 & 512) != 0 ? logBowelUiState.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState.blood : false, (106495 & 2048) != 0 ? logBowelUiState.mucus : false, (106495 & 4096) != 0 ? logBowelUiState.notes : null, (106495 & 8192) != 0 ? logBowelUiState.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState.success : false, (106495 & 32768) != 0 ? logBowelUiState.error : null, (106495 & 65536) != 0 ? logBowelUiState.bloodWarning : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onSmellChange(SmellIntensity s) {
        Intrinsics.checkNotNullParameter(s, "s");
        MutableStateFlow<LogBowelUiState> mutableStateFlow = this._uiState;
        while (true) {
            LogBowelUiState value = mutableStateFlow.getValue();
            LogBowelUiState logBowelUiState = value;
            MutableStateFlow<LogBowelUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, logBowelUiState.copy((106495 & 1) != 0 ? logBowelUiState.date : null, (106495 & 2) != 0 ? logBowelUiState.time : null, (106495 & 4) != 0 ? logBowelUiState.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState.quantity : null, (106495 & 16) != 0 ? logBowelUiState.color : null, (106495 & 32) != 0 ? logBowelUiState.smell : s, (106495 & 64) != 0 ? logBowelUiState.urgency : false, (106495 & 128) != 0 ? logBowelUiState.pain : 0, (106495 & 256) != 0 ? logBowelUiState.straining : 0, (106495 & 512) != 0 ? logBowelUiState.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState.blood : false, (106495 & 2048) != 0 ? logBowelUiState.mucus : false, (106495 & 4096) != 0 ? logBowelUiState.notes : null, (106495 & 8192) != 0 ? logBowelUiState.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState.success : false, (106495 & 32768) != 0 ? logBowelUiState.error : null, (106495 & 65536) != 0 ? logBowelUiState.bloodWarning : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onStrainingChange(int v) {
        LogBowelUiState value;
        LogBowelUiState logBowelUiState;
        MutableStateFlow<LogBowelUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logBowelUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logBowelUiState.copy((106495 & 1) != 0 ? logBowelUiState.date : null, (106495 & 2) != 0 ? logBowelUiState.time : null, (106495 & 4) != 0 ? logBowelUiState.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState.quantity : null, (106495 & 16) != 0 ? logBowelUiState.color : null, (106495 & 32) != 0 ? logBowelUiState.smell : null, (106495 & 64) != 0 ? logBowelUiState.urgency : false, (106495 & 128) != 0 ? logBowelUiState.pain : 0, (106495 & 256) != 0 ? logBowelUiState.straining : RangesKt.coerceIn(v, 0, 10), (106495 & 512) != 0 ? logBowelUiState.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState.blood : false, (106495 & 2048) != 0 ? logBowelUiState.mucus : false, (106495 & 4096) != 0 ? logBowelUiState.notes : null, (106495 & 8192) != 0 ? logBowelUiState.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState.success : false, (106495 & 32768) != 0 ? logBowelUiState.error : null, (106495 & 65536) != 0 ? logBowelUiState.bloodWarning : null)));
    }

    public final void onUrgencyChange(boolean v) {
        LogBowelUiState value;
        LogBowelUiState logBowelUiState;
        MutableStateFlow<LogBowelUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logBowelUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logBowelUiState.copy((106495 & 1) != 0 ? logBowelUiState.date : null, (106495 & 2) != 0 ? logBowelUiState.time : null, (106495 & 4) != 0 ? logBowelUiState.bristolType : 0, (106495 & 8) != 0 ? logBowelUiState.quantity : null, (106495 & 16) != 0 ? logBowelUiState.color : null, (106495 & 32) != 0 ? logBowelUiState.smell : null, (106495 & 64) != 0 ? logBowelUiState.urgency : v, (106495 & 128) != 0 ? logBowelUiState.pain : 0, (106495 & 256) != 0 ? logBowelUiState.straining : 0, (106495 & 512) != 0 ? logBowelUiState.incomplete : false, (106495 & 1024) != 0 ? logBowelUiState.blood : false, (106495 & 2048) != 0 ? logBowelUiState.mucus : false, (106495 & 4096) != 0 ? logBowelUiState.notes : null, (106495 & 8192) != 0 ? logBowelUiState.isSaving : false, (106495 & 16384) != 0 ? logBowelUiState.success : false, (106495 & 32768) != 0 ? logBowelUiState.error : null, (106495 & 65536) != 0 ? logBowelUiState.bloodWarning : null)));
    }

    public final void save() {
        String currentUserId = this.userRepository.getCurrentUserId();
        if (currentUserId == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(currentUserId, this._uiState.getValue(), null), 3, null);
    }
}
