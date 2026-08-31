package com.foodrankchallenge.ui.screens.digestive;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.model.DigestiveSymptomRecord;
import com.foodrankchallenge.domain.model.DigestiveSymptomType;
import com.foodrankchallenge.domain.repository.DigestiveRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import com.google.firebase.firestore.model.Values;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import javax.inject.Inject;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: LogSymptomViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0015J\u000e\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0017J\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0015J\u000e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0015J\u0006\u0010\u001f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006 "}, d2 = {"Lcom/foodrankchallenge/ui/screens/digestive/LogSymptomViewModel;", "Landroidx/lifecycle/ViewModel;", "digestiveRepository", "Lcom/foodrankchallenge/domain/repository/DigestiveRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/DigestiveRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/digestive/LogSymptomUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "onSymptomToggle", "", "type", "Lcom/foodrankchallenge/domain/model/DigestiveSymptomType;", "onIntensityChange", "symptomName", "", Values.VECTOR_MAP_VECTORS_KEY, "", "onDurationChange", "v", "onStressToggle", "", "onStressLevelChange", "onMedicationChange", "onNotesChange", "save", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LogSymptomViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<LogSymptomUiState> _uiState;
    private final DigestiveRepository digestiveRepository;
    private final StateFlow<LogSymptomUiState> uiState;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.LogSymptomViewModel$save$1, reason: invalid class name */
    /* JADX INFO: compiled from: LogSymptomViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.digestive.LogSymptomViewModel$save$1", f = "LogSymptomViewModel.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LogSymptomUiState $s;
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LogSymptomUiState logSymptomUiState, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$s = logSymptomUiState;
            this.$uid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LogSymptomViewModel.this.new AnonymousClass1(this.$s, this.$uid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            LogSymptomUiState logSymptomUiState;
            Object objM7796unboximpl;
            Object value2;
            LogSymptomUiState logSymptomUiState2;
            Object value3;
            LogSymptomUiState logSymptomUiState3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = LogSymptomViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                        logSymptomUiState = (LogSymptomUiState) value;
                    } while (!mutableStateFlow.compareAndSet(value, logSymptomUiState.copy((2559 & 1) != 0 ? logSymptomUiState.date : null, (2559 & 2) != 0 ? logSymptomUiState.time : null, (2559 & 4) != 0 ? logSymptomUiState.selectedSymptoms : null, (2559 & 8) != 0 ? logSymptomUiState.intensities : null, (2559 & 16) != 0 ? logSymptomUiState.durationMinutes : null, (2559 & 32) != 0 ? logSymptomUiState.stressLevel : 0, (2559 & 64) != 0 ? logSymptomUiState.hasStress : false, (2559 & 128) != 0 ? logSymptomUiState.medication : null, (2559 & 256) != 0 ? logSymptomUiState.notes : null, (2559 & 512) != 0 ? logSymptomUiState.isSaving : true, (2559 & 1024) != 0 ? logSymptomUiState.success : false, (2559 & 2048) != 0 ? logSymptomUiState.error : null)));
                    List<DigestiveSymptomType> selectedSymptoms = this.$s.getSelectedSymptoms();
                    LogSymptomUiState logSymptomUiState4 = this.$s;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(selectedSymptoms, 10)), 16));
                    for (DigestiveSymptomType digestiveSymptomType : selectedSymptoms) {
                        String strName = digestiveSymptomType.name();
                        Integer num = logSymptomUiState4.getIntensities().get(digestiveSymptomType.name());
                        Pair pair = TuplesKt.to(strName, Boxing.boxInt(num != null ? num.intValue() : 5));
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    DigestiveRepository digestiveRepository = LogSymptomViewModel.this.digestiveRepository;
                    String str = this.$uid;
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String str2 = this.$uid;
                    String date = this.$s.getDate();
                    String time = this.$s.getTime();
                    List<DigestiveSymptomType> selectedSymptoms2 = this.$s.getSelectedSymptoms();
                    Integer intOrNull = StringsKt.toIntOrNull(this.$s.getDurationMinutes());
                    Integer numBoxInt = this.$s.getHasStress() ? Boxing.boxInt(this.$s.getStressLevel()) : null;
                    this.label = 1;
                    Object objMo7095saveSymptom0E7RQCE = digestiveRepository.mo7095saveSymptom0E7RQCE(str, new DigestiveSymptomRecord(string, str2, date, time, selectedSymptoms2, linkedHashMap, intOrNull, null, null, numBoxInt, StringsKt.trim((CharSequence) this.$s.getMedication()).toString(), StringsKt.trim((CharSequence) this.$s.getNotes()).toString(), null, 4480, null), this);
                    if (objMo7095saveSymptom0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7095saveSymptom0E7RQCE;
                    break;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LogSymptomViewModel logSymptomViewModel = LogSymptomViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                MutableStateFlow mutableStateFlow2 = logSymptomViewModel._uiState;
                do {
                    value3 = mutableStateFlow2.getValue();
                    logSymptomUiState3 = (LogSymptomUiState) value3;
                } while (!mutableStateFlow2.compareAndSet(value3, logSymptomUiState3.copy((2559 & 1) != 0 ? logSymptomUiState3.date : null, (2559 & 2) != 0 ? logSymptomUiState3.time : null, (2559 & 4) != 0 ? logSymptomUiState3.selectedSymptoms : null, (2559 & 8) != 0 ? logSymptomUiState3.intensities : null, (2559 & 16) != 0 ? logSymptomUiState3.durationMinutes : null, (2559 & 32) != 0 ? logSymptomUiState3.stressLevel : 0, (2559 & 64) != 0 ? logSymptomUiState3.hasStress : false, (2559 & 128) != 0 ? logSymptomUiState3.medication : null, (2559 & 256) != 0 ? logSymptomUiState3.notes : null, (2559 & 512) != 0 ? logSymptomUiState3.isSaving : false, (2559 & 1024) != 0 ? logSymptomUiState3.success : true, (2559 & 2048) != 0 ? logSymptomUiState3.error : null)));
            }
            LogSymptomViewModel logSymptomViewModel2 = LogSymptomViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow3 = logSymptomViewModel2._uiState;
                do {
                    value2 = mutableStateFlow3.getValue();
                    logSymptomUiState2 = (LogSymptomUiState) value2;
                } while (!mutableStateFlow3.compareAndSet(value2, logSymptomUiState2.copy((2559 & 1) != 0 ? logSymptomUiState2.date : null, (2559 & 2) != 0 ? logSymptomUiState2.time : null, (2559 & 4) != 0 ? logSymptomUiState2.selectedSymptoms : null, (2559 & 8) != 0 ? logSymptomUiState2.intensities : null, (2559 & 16) != 0 ? logSymptomUiState2.durationMinutes : null, (2559 & 32) != 0 ? logSymptomUiState2.stressLevel : 0, (2559 & 64) != 0 ? logSymptomUiState2.hasStress : false, (2559 & 128) != 0 ? logSymptomUiState2.medication : null, (2559 & 256) != 0 ? logSymptomUiState2.notes : null, (2559 & 512) != 0 ? logSymptomUiState2.isSaving : false, (2559 & 1024) != 0 ? logSymptomUiState2.success : false, (2559 & 2048) != 0 ? logSymptomUiState2.error : thM7790exceptionOrNullimpl.getMessage())));
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public LogSymptomViewModel(DigestiveRepository digestiveRepository, UserRepository userRepository) {
        LogSymptomUiState value;
        LogSymptomUiState logSymptomUiState;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(digestiveRepository, "digestiveRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.digestiveRepository = digestiveRepository;
        this.userRepository = userRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new LogSymptomUiState(null, null, null, null, null, 0, false, null, null, false, false, null, 4095, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        Date date = new Date();
        MutableStateFlow<LogSymptomUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logSymptomUiState = value;
            str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            str2 = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(date);
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        } while (!mutableStateFlow.compareAndSet(value, logSymptomUiState.copy((2559 & 1) != 0 ? logSymptomUiState.date : str, (2559 & 2) != 0 ? logSymptomUiState.time : str2, (2559 & 4) != 0 ? logSymptomUiState.selectedSymptoms : null, (2559 & 8) != 0 ? logSymptomUiState.intensities : null, (2559 & 16) != 0 ? logSymptomUiState.durationMinutes : null, (2559 & 32) != 0 ? logSymptomUiState.stressLevel : 0, (2559 & 64) != 0 ? logSymptomUiState.hasStress : false, (2559 & 128) != 0 ? logSymptomUiState.medication : null, (2559 & 256) != 0 ? logSymptomUiState.notes : null, (2559 & 512) != 0 ? logSymptomUiState.isSaving : false, (2559 & 1024) != 0 ? logSymptomUiState.success : false, (2559 & 2048) != 0 ? logSymptomUiState.error : null)));
    }

    public final StateFlow<LogSymptomUiState> getUiState() {
        return this.uiState;
    }

    public final void onDurationChange(String v) throws IOException {
        LogSymptomUiState value;
        LogSymptomUiState logSymptomUiState;
        String string;
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<LogSymptomUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logSymptomUiState = value;
            String str = v;
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } while (!mutableStateFlow.compareAndSet(value, logSymptomUiState.copy((2559 & 1) != 0 ? logSymptomUiState.date : null, (2559 & 2) != 0 ? logSymptomUiState.time : null, (2559 & 4) != 0 ? logSymptomUiState.selectedSymptoms : null, (2559 & 8) != 0 ? logSymptomUiState.intensities : null, (2559 & 16) != 0 ? logSymptomUiState.durationMinutes : string, (2559 & 32) != 0 ? logSymptomUiState.stressLevel : 0, (2559 & 64) != 0 ? logSymptomUiState.hasStress : false, (2559 & 128) != 0 ? logSymptomUiState.medication : null, (2559 & 256) != 0 ? logSymptomUiState.notes : null, (2559 & 512) != 0 ? logSymptomUiState.isSaving : false, (2559 & 1024) != 0 ? logSymptomUiState.success : false, (2559 & 2048) != 0 ? logSymptomUiState.error : null)));
    }

    public final void onIntensityChange(String symptomName, int value) {
        LogSymptomUiState value2;
        LogSymptomUiState logSymptomUiState;
        Intrinsics.checkNotNullParameter(symptomName, "symptomName");
        MutableStateFlow<LogSymptomUiState> mutableStateFlow = this._uiState;
        do {
            value2 = mutableStateFlow.getValue();
            logSymptomUiState = value2;
        } while (!mutableStateFlow.compareAndSet(value2, logSymptomUiState.copy((2559 & 1) != 0 ? logSymptomUiState.date : null, (2559 & 2) != 0 ? logSymptomUiState.time : null, (2559 & 4) != 0 ? logSymptomUiState.selectedSymptoms : null, (2559 & 8) != 0 ? logSymptomUiState.intensities : MapsKt.plus(logSymptomUiState.getIntensities(), TuplesKt.to(symptomName, Integer.valueOf(RangesKt.coerceIn(value, 1, 10)))), (2559 & 16) != 0 ? logSymptomUiState.durationMinutes : null, (2559 & 32) != 0 ? logSymptomUiState.stressLevel : 0, (2559 & 64) != 0 ? logSymptomUiState.hasStress : false, (2559 & 128) != 0 ? logSymptomUiState.medication : null, (2559 & 256) != 0 ? logSymptomUiState.notes : null, (2559 & 512) != 0 ? logSymptomUiState.isSaving : false, (2559 & 1024) != 0 ? logSymptomUiState.success : false, (2559 & 2048) != 0 ? logSymptomUiState.error : null)));
    }

    public final void onMedicationChange(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<LogSymptomUiState> mutableStateFlow = this._uiState;
        while (true) {
            LogSymptomUiState value = mutableStateFlow.getValue();
            LogSymptomUiState logSymptomUiState = value;
            MutableStateFlow<LogSymptomUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, logSymptomUiState.copy((2559 & 1) != 0 ? logSymptomUiState.date : null, (2559 & 2) != 0 ? logSymptomUiState.time : null, (2559 & 4) != 0 ? logSymptomUiState.selectedSymptoms : null, (2559 & 8) != 0 ? logSymptomUiState.intensities : null, (2559 & 16) != 0 ? logSymptomUiState.durationMinutes : null, (2559 & 32) != 0 ? logSymptomUiState.stressLevel : 0, (2559 & 64) != 0 ? logSymptomUiState.hasStress : false, (2559 & 128) != 0 ? logSymptomUiState.medication : v, (2559 & 256) != 0 ? logSymptomUiState.notes : null, (2559 & 512) != 0 ? logSymptomUiState.isSaving : false, (2559 & 1024) != 0 ? logSymptomUiState.success : false, (2559 & 2048) != 0 ? logSymptomUiState.error : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onNotesChange(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<LogSymptomUiState> mutableStateFlow = this._uiState;
        while (true) {
            LogSymptomUiState value = mutableStateFlow.getValue();
            LogSymptomUiState logSymptomUiState = value;
            MutableStateFlow<LogSymptomUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, logSymptomUiState.copy((2559 & 1) != 0 ? logSymptomUiState.date : null, (2559 & 2) != 0 ? logSymptomUiState.time : null, (2559 & 4) != 0 ? logSymptomUiState.selectedSymptoms : null, (2559 & 8) != 0 ? logSymptomUiState.intensities : null, (2559 & 16) != 0 ? logSymptomUiState.durationMinutes : null, (2559 & 32) != 0 ? logSymptomUiState.stressLevel : 0, (2559 & 64) != 0 ? logSymptomUiState.hasStress : false, (2559 & 128) != 0 ? logSymptomUiState.medication : null, (2559 & 256) != 0 ? logSymptomUiState.notes : v, (2559 & 512) != 0 ? logSymptomUiState.isSaving : false, (2559 & 1024) != 0 ? logSymptomUiState.success : false, (2559 & 2048) != 0 ? logSymptomUiState.error : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onStressLevelChange(int v) {
        LogSymptomUiState value;
        LogSymptomUiState logSymptomUiState;
        MutableStateFlow<LogSymptomUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logSymptomUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logSymptomUiState.copy((2559 & 1) != 0 ? logSymptomUiState.date : null, (2559 & 2) != 0 ? logSymptomUiState.time : null, (2559 & 4) != 0 ? logSymptomUiState.selectedSymptoms : null, (2559 & 8) != 0 ? logSymptomUiState.intensities : null, (2559 & 16) != 0 ? logSymptomUiState.durationMinutes : null, (2559 & 32) != 0 ? logSymptomUiState.stressLevel : RangesKt.coerceIn(v, 1, 10), (2559 & 64) != 0 ? logSymptomUiState.hasStress : false, (2559 & 128) != 0 ? logSymptomUiState.medication : null, (2559 & 256) != 0 ? logSymptomUiState.notes : null, (2559 & 512) != 0 ? logSymptomUiState.isSaving : false, (2559 & 1024) != 0 ? logSymptomUiState.success : false, (2559 & 2048) != 0 ? logSymptomUiState.error : null)));
    }

    public final void onStressToggle(boolean v) {
        LogSymptomUiState value;
        LogSymptomUiState logSymptomUiState;
        MutableStateFlow<LogSymptomUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logSymptomUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, logSymptomUiState.copy((2559 & 1) != 0 ? logSymptomUiState.date : null, (2559 & 2) != 0 ? logSymptomUiState.time : null, (2559 & 4) != 0 ? logSymptomUiState.selectedSymptoms : null, (2559 & 8) != 0 ? logSymptomUiState.intensities : null, (2559 & 16) != 0 ? logSymptomUiState.durationMinutes : null, (2559 & 32) != 0 ? logSymptomUiState.stressLevel : 0, (2559 & 64) != 0 ? logSymptomUiState.hasStress : v, (2559 & 128) != 0 ? logSymptomUiState.medication : null, (2559 & 256) != 0 ? logSymptomUiState.notes : null, (2559 & 512) != 0 ? logSymptomUiState.isSaving : false, (2559 & 1024) != 0 ? logSymptomUiState.success : false, (2559 & 2048) != 0 ? logSymptomUiState.error : null)));
    }

    public final void onSymptomToggle(DigestiveSymptomType type) {
        LogSymptomUiState value;
        LogSymptomUiState logSymptomUiState;
        List listMinus;
        Intrinsics.checkNotNullParameter(type, "type");
        MutableStateFlow<LogSymptomUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            logSymptomUiState = value;
            List<DigestiveSymptomType> selectedSymptoms = logSymptomUiState.getSelectedSymptoms();
            listMinus = selectedSymptoms.contains(type) ? CollectionsKt.minus(selectedSymptoms, type) : CollectionsKt.plus((Collection<? extends DigestiveSymptomType>) selectedSymptoms, type);
        } while (!mutableStateFlow.compareAndSet(value, logSymptomUiState.copy((2559 & 1) != 0 ? logSymptomUiState.date : null, (2559 & 2) != 0 ? logSymptomUiState.time : null, (2559 & 4) != 0 ? logSymptomUiState.selectedSymptoms : listMinus, (2559 & 8) != 0 ? logSymptomUiState.intensities : !listMinus.contains(type) ? MapsKt.minus(logSymptomUiState.getIntensities(), type.name()) : logSymptomUiState.getIntensities(), (2559 & 16) != 0 ? logSymptomUiState.durationMinutes : null, (2559 & 32) != 0 ? logSymptomUiState.stressLevel : 0, (2559 & 64) != 0 ? logSymptomUiState.hasStress : false, (2559 & 128) != 0 ? logSymptomUiState.medication : null, (2559 & 256) != 0 ? logSymptomUiState.notes : null, (2559 & 512) != 0 ? logSymptomUiState.isSaving : false, (2559 & 1024) != 0 ? logSymptomUiState.success : false, (2559 & 2048) != 0 ? logSymptomUiState.error : null)));
    }

    public final void save() {
        String currentUserId = this.userRepository.getCurrentUserId();
        if (currentUserId == null) {
            return;
        }
        LogSymptomUiState value = this._uiState.getValue();
        if (value.getCanSave()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(value, currentUserId, null), 3, null);
        }
    }
}
