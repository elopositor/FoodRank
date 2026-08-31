package com.foodrankchallenge.ui.screens.wellness;

import androidx.core.location.LocationRequestCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.data.notification.NotificationReceiver;
import com.foodrankchallenge.domain.model.BodyEntry;
import com.foodrankchallenge.domain.model.WellnessEntry;
import com.foodrankchallenge.domain.repository.UserRepository;
import com.foodrankchallenge.domain.repository.WellnessRepository;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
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
import kotlin.jvm.functions.Function3;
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

/* JADX INFO: compiled from: WellnessViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0016J\u0006\u0010\u001a\u001a\u00020\u0016J\u000e\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001dJ\u000e\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001dJ\u000e\u0010!\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001dJ\u000e\u0010\"\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0012J\u000e\u0010#\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001dJ\u000e\u0010$\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001dJ\u000e\u0010%\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001dJ\u000e\u0010&\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0012J\u000e\u0010'\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0012J\u000e\u0010(\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0012J\u000e\u0010)\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020*J\u000e\u0010+\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0012J\u000e\u0010,\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001dJ\u000e\u0010-\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001dJ\u000e\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u0012J\u000e\u00100\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001dJ\u000e\u00101\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0012J\u0006\u00102\u001a\u00020\u0016J\u0006\u00103\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u00064"}, d2 = {"Lcom/foodrankchallenge/ui/screens/wellness/WellnessViewModel;", "Landroidx/lifecycle/ViewModel;", "wellnessRepository", "Lcom/foodrankchallenge/domain/repository/WellnessRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/WellnessRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/wellness/WellnessUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "sdf", "Ljava/text/SimpleDateFormat;", "userId", "", "getUserId", "()Ljava/lang/String;", "subscribeToHistory", "", "loadDay", "date", "goToPreviousDay", "goToNextDay", "setTab", "tab", "", "setMood", "v", "setEnergy", "setSleep", "setWellnessNotes", "setAnxietyMorning", "setAnxietyAfternoon", "setAnxietyNight", "setWeight", "setWaist", "setHeight", "setMenstruation", "", "setMenstruationStartDate", "setPeriodPain", "setPeriodBleeding", "togglePeriodSymptom", "symptom", "setStress", "setBodyNotes", "saveWellness", "saveBody", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WellnessViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<WellnessUiState> _uiState;
    private final SimpleDateFormat sdf;
    private final StateFlow<WellnessUiState> uiState;
    private final UserRepository userRepository;
    private final WellnessRepository wellnessRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.wellness.WellnessViewModel$loadDay$2, reason: invalid class name */
    /* JADX INFO: compiled from: WellnessViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.wellness.WellnessViewModel$loadDay$2", f = "WellnessViewModel.kt", i = {0, 1}, l = {LocationRequestCompat.QUALITY_LOW_POWER, 105}, m = "invokeSuspend", n = {"uid", NotificationReceiver.TYPE_WELLNESS}, s = {"L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $date;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$date = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WellnessViewModel.this.new AnonymousClass2(this.$date, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x01cc  */
        /* JADX WARN: Code duplicated, block: B:103:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:106:0x01da  */
        /* JADX WARN: Code duplicated, block: B:109:0x01e2  */
        /* JADX WARN: Code duplicated, block: B:113:0x01ec  */
        /* JADX WARN: Code duplicated, block: B:115:0x01f0  */
        /* JADX WARN: Code duplicated, block: B:116:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:23:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:26:0x00db A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:31:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:35:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:36:0x0100  */
        /* JADX WARN: Code duplicated, block: B:39:0x0105  */
        /* JADX WARN: Code duplicated, block: B:40:0x010b  */
        /* JADX WARN: Code duplicated, block: B:42:0x010e  */
        /* JADX WARN: Code duplicated, block: B:43:0x0114  */
        /* JADX WARN: Code duplicated, block: B:46:0x0119  */
        /* JADX WARN: Code duplicated, block: B:50:0x0123  */
        /* JADX WARN: Code duplicated, block: B:52:0x0127  */
        /* JADX WARN: Code duplicated, block: B:53:0x012a  */
        /* JADX WARN: Code duplicated, block: B:56:0x012f  */
        /* JADX WARN: Code duplicated, block: B:57:0x0134  */
        /* JADX WARN: Code duplicated, block: B:59:0x0138  */
        /* JADX WARN: Code duplicated, block: B:60:0x013d  */
        /* JADX WARN: Code duplicated, block: B:62:0x0141  */
        /* JADX WARN: Code duplicated, block: B:65:0x014a  */
        /* JADX WARN: Code duplicated, block: B:66:0x014f  */
        /* JADX WARN: Code duplicated, block: B:69:0x0155  */
        /* JADX WARN: Code duplicated, block: B:70:0x0161  */
        /* JADX WARN: Code duplicated, block: B:72:0x0165  */
        /* JADX WARN: Code duplicated, block: B:73:0x016a  */
        /* JADX WARN: Code duplicated, block: B:76:0x0170  */
        /* JADX WARN: Code duplicated, block: B:77:0x017c  */
        /* JADX WARN: Code duplicated, block: B:79:0x0180  */
        /* JADX WARN: Code duplicated, block: B:80:0x0185  */
        /* JADX WARN: Code duplicated, block: B:83:0x018b  */
        /* JADX WARN: Code duplicated, block: B:84:0x0199  */
        /* JADX WARN: Code duplicated, block: B:86:0x019d  */
        /* JADX WARN: Code duplicated, block: B:87:0x01a4  */
        /* JADX WARN: Code duplicated, block: B:89:0x01a8  */
        /* JADX WARN: Code duplicated, block: B:93:0x01b2  */
        /* JADX WARN: Code duplicated, block: B:95:0x01b6  */
        /* JADX WARN: Code duplicated, block: B:96:0x01bd  */
        /* JADX WARN: Code duplicated, block: B:98:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:99:0x01c8  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            String userId;
            Object objMo7138getTodayWellness0E7RQCE;
            Object value;
            WellnessUiState wellnessUiState;
            WellnessEntry wellnessEntry;
            Object objMo7137getTodayBody0E7RQCE;
            WellnessEntry wellnessEntry2;
            BodyEntry bodyEntry;
            MutableStateFlow mutableStateFlow;
            Object value2;
            WellnessUiState wellnessUiState2;
            int mood;
            int i;
            int energy;
            int sleep;
            String str;
            boolean z;
            int anxietyMorning;
            int anxietyAfternoon;
            int anxietyNight;
            float weight;
            String strValueOf;
            float waist;
            String strValueOf2;
            float height;
            String strValueOf3;
            boolean menstruation;
            String str2;
            int periodPain;
            int periodBleeding;
            List<String> listEmptyList;
            List<String> list;
            int stress;
            String str3;
            boolean z2;
            String notes;
            String menstruationStartDate;
            String notes2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    obj2 = obj;
                    userId = WellnessViewModel.this.getUserId();
                    if (userId.length() == 0) {
                        MutableStateFlow mutableStateFlow2 = WellnessViewModel.this._uiState;
                        do {
                            value = mutableStateFlow2.getValue();
                            wellnessUiState = (WellnessUiState) value;
                        } while (!mutableStateFlow2.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null)));
                        return Unit.INSTANCE;
                    }
                    this.L$0 = userId;
                    this.label = 1;
                    objMo7138getTodayWellness0E7RQCE = WellnessViewModel.this.wellnessRepository.mo7138getTodayWellness0E7RQCE(userId, this.$date, this);
                    if (objMo7138getTodayWellness0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (Result.m7793isFailureimpl(objMo7138getTodayWellness0E7RQCE)) {
                        objMo7138getTodayWellness0E7RQCE = null;
                    }
                    wellnessEntry = (WellnessEntry) objMo7138getTodayWellness0E7RQCE;
                    this.L$0 = wellnessEntry;
                    this.label = 2;
                    objMo7137getTodayBody0E7RQCE = WellnessViewModel.this.wellnessRepository.mo7137getTodayBody0E7RQCE(userId, this.$date, this);
                    if (objMo7137getTodayBody0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    wellnessEntry2 = wellnessEntry;
                    bodyEntry = (BodyEntry) (Result.m7793isFailureimpl(objMo7137getTodayBody0E7RQCE) ? null : objMo7137getTodayBody0E7RQCE);
                    mutableStateFlow = WellnessViewModel.this._uiState;
                    do {
                        value2 = mutableStateFlow.getValue();
                        wellnessUiState2 = (WellnessUiState) value2;
                        if (wellnessEntry2 != null) {
                            mood = wellnessEntry2.getMood();
                        } else {
                            mood = 3;
                        }
                        i = mood;
                        if (wellnessEntry2 != null) {
                            energy = wellnessEntry2.getEnergy();
                        } else {
                            energy = 5;
                        }
                        if (wellnessEntry2 != null) {
                            sleep = wellnessEntry2.getSleep();
                        } else {
                            sleep = 5;
                        }
                        if (wellnessEntry2 != null || (notes2 = wellnessEntry2.getNotes()) == null) {
                            str = "";
                        } else {
                            str = notes2;
                        }
                        if (wellnessEntry2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wellnessEntry2 != null) {
                            anxietyMorning = wellnessEntry2.getAnxietyMorning();
                        } else {
                            anxietyMorning = -1;
                        }
                        if (wellnessEntry2 != null) {
                            anxietyAfternoon = wellnessEntry2.getAnxietyAfternoon();
                        } else {
                            anxietyAfternoon = -1;
                        }
                        anxietyNight = wellnessEntry2 != null ? wellnessEntry2.getAnxietyNight() : -1;
                        if (bodyEntry != null) {
                            weight = bodyEntry.getWeight();
                        } else {
                            weight = 0.0f;
                        }
                        if (weight > 0.0f) {
                            Intrinsics.checkNotNull(bodyEntry);
                            strValueOf = String.valueOf(bodyEntry.getWeight());
                        } else {
                            strValueOf = "";
                        }
                        if (bodyEntry != null) {
                            waist = bodyEntry.getWaist();
                        } else {
                            waist = 0.0f;
                        }
                        if (waist > 0.0f) {
                            Intrinsics.checkNotNull(bodyEntry);
                            strValueOf2 = String.valueOf(bodyEntry.getWaist());
                        } else {
                            strValueOf2 = "";
                        }
                        if (bodyEntry != null) {
                            height = bodyEntry.getHeight();
                        } else {
                            height = 0.0f;
                        }
                        if (height > 0.0f) {
                            Intrinsics.checkNotNull(bodyEntry);
                            strValueOf3 = String.valueOf(bodyEntry.getHeight());
                        } else {
                            strValueOf3 = "";
                        }
                        if (bodyEntry != null) {
                            menstruation = bodyEntry.getMenstruation();
                        } else {
                            menstruation = false;
                        }
                        if (bodyEntry != null || (menstruationStartDate = bodyEntry.getMenstruationStartDate()) == null) {
                            str2 = "";
                        } else {
                            str2 = menstruationStartDate;
                        }
                        if (bodyEntry != null) {
                            periodPain = bodyEntry.getPeriodPain();
                        } else {
                            periodPain = 0;
                        }
                        if (bodyEntry != null) {
                            periodBleeding = bodyEntry.getPeriodBleeding();
                        } else {
                            periodBleeding = 0;
                        }
                        if (bodyEntry != null || (listEmptyList = bodyEntry.getPeriodSymptoms()) == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        list = listEmptyList;
                        stress = bodyEntry != null ? bodyEntry.getStress() : 5;
                        if (bodyEntry != null || (notes = bodyEntry.getNotes()) == null) {
                            str3 = "";
                        } else {
                            str3 = notes;
                        }
                        if (bodyEntry != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } while (!mutableStateFlow.compareAndSet(value2, wellnessUiState2.copy((46137351 & 1) != 0 ? wellnessUiState2.tab : 0, (46137351 & 2) != 0 ? wellnessUiState2.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState2.isToday : false, (46137351 & 8) != 0 ? wellnessUiState2.mood : i, (46137351 & 16) != 0 ? wellnessUiState2.energy : energy, (46137351 & 32) != 0 ? wellnessUiState2.sleep : sleep, (46137351 & 64) != 0 ? wellnessUiState2.wellnessNotes : str, (46137351 & 128) != 0 ? wellnessUiState2.wellnessSaved : z, (46137351 & 256) != 0 ? wellnessUiState2.anxietyMorning : anxietyMorning, (46137351 & 512) != 0 ? wellnessUiState2.anxietyAfternoon : anxietyAfternoon, (46137351 & 1024) != 0 ? wellnessUiState2.anxietyNight : anxietyNight, (46137351 & 2048) != 0 ? wellnessUiState2.weightStr : strValueOf, (46137351 & 4096) != 0 ? wellnessUiState2.waistStr : strValueOf2, (46137351 & 8192) != 0 ? wellnessUiState2.heightStr : strValueOf3, (46137351 & 16384) != 0 ? wellnessUiState2.menstruation : menstruation, (46137351 & 32768) != 0 ? wellnessUiState2.menstruationStartDate : str2, (46137351 & 65536) != 0 ? wellnessUiState2.periodPain : periodPain, (46137351 & 131072) != 0 ? wellnessUiState2.periodBleeding : periodBleeding, (46137351 & 262144) != 0 ? wellnessUiState2.periodSymptoms : list, (46137351 & 524288) != 0 ? wellnessUiState2.stress : stress, (46137351 & 1048576) != 0 ? wellnessUiState2.bodyNotes : str3, (46137351 & 2097152) != 0 ? wellnessUiState2.bodySaved : z2, (46137351 & 4194304) != 0 ? wellnessUiState2.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState2.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState2.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState2.error : null)));
                    return Unit.INSTANCE;
                case 1:
                    obj2 = obj;
                    userId = (String) this.L$0;
                    ResultKt.throwOnFailure(obj2);
                    objMo7138getTodayWellness0E7RQCE = ((Result) obj2).getValue();
                    if (Result.m7793isFailureimpl(objMo7138getTodayWellness0E7RQCE)) {
                        objMo7138getTodayWellness0E7RQCE = null;
                    }
                    wellnessEntry = (WellnessEntry) objMo7138getTodayWellness0E7RQCE;
                    this.L$0 = wellnessEntry;
                    this.label = 2;
                    objMo7137getTodayBody0E7RQCE = WellnessViewModel.this.wellnessRepository.mo7137getTodayBody0E7RQCE(userId, this.$date, this);
                    if (objMo7137getTodayBody0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    wellnessEntry2 = wellnessEntry;
                    bodyEntry = (BodyEntry) (Result.m7793isFailureimpl(objMo7137getTodayBody0E7RQCE) ? null : objMo7137getTodayBody0E7RQCE);
                    mutableStateFlow = WellnessViewModel.this._uiState;
                    do {
                        value2 = mutableStateFlow.getValue();
                        wellnessUiState2 = (WellnessUiState) value2;
                        if (wellnessEntry2 != null) {
                            mood = wellnessEntry2.getMood();
                        } else {
                            mood = 3;
                        }
                        i = mood;
                        if (wellnessEntry2 != null) {
                            energy = wellnessEntry2.getEnergy();
                        } else {
                            energy = 5;
                        }
                        if (wellnessEntry2 != null) {
                            sleep = wellnessEntry2.getSleep();
                        } else {
                            sleep = 5;
                        }
                        if (wellnessEntry2 != null) {
                            str = "";
                        } else {
                            str = "";
                        }
                        if (wellnessEntry2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wellnessEntry2 != null) {
                            anxietyMorning = wellnessEntry2.getAnxietyMorning();
                        } else {
                            anxietyMorning = -1;
                        }
                        if (wellnessEntry2 != null) {
                            anxietyAfternoon = wellnessEntry2.getAnxietyAfternoon();
                        } else {
                            anxietyAfternoon = -1;
                        }
                        anxietyNight = wellnessEntry2 != null ? wellnessEntry2.getAnxietyNight() : -1;
                        if (bodyEntry != null) {
                            weight = bodyEntry.getWeight();
                        } else {
                            weight = 0.0f;
                        }
                        if (weight > 0.0f) {
                            Intrinsics.checkNotNull(bodyEntry);
                            strValueOf = String.valueOf(bodyEntry.getWeight());
                        } else {
                            strValueOf = "";
                        }
                        if (bodyEntry != null) {
                            waist = bodyEntry.getWaist();
                        } else {
                            waist = 0.0f;
                        }
                        if (waist > 0.0f) {
                            Intrinsics.checkNotNull(bodyEntry);
                            strValueOf2 = String.valueOf(bodyEntry.getWaist());
                        } else {
                            strValueOf2 = "";
                        }
                        if (bodyEntry != null) {
                            height = bodyEntry.getHeight();
                        } else {
                            height = 0.0f;
                        }
                        if (height > 0.0f) {
                            Intrinsics.checkNotNull(bodyEntry);
                            strValueOf3 = String.valueOf(bodyEntry.getHeight());
                        } else {
                            strValueOf3 = "";
                        }
                        if (bodyEntry != null) {
                            menstruation = bodyEntry.getMenstruation();
                        } else {
                            menstruation = false;
                        }
                        if (bodyEntry != null) {
                            str2 = "";
                        } else {
                            str2 = "";
                        }
                        if (bodyEntry != null) {
                            periodPain = bodyEntry.getPeriodPain();
                        } else {
                            periodPain = 0;
                        }
                        if (bodyEntry != null) {
                            periodBleeding = bodyEntry.getPeriodBleeding();
                        } else {
                            periodBleeding = 0;
                        }
                        if (bodyEntry != null) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        list = listEmptyList;
                        stress = bodyEntry != null ? bodyEntry.getStress() : 5;
                        if (bodyEntry != null) {
                            str3 = "";
                        } else {
                            str3 = "";
                        }
                        if (bodyEntry != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } while (!mutableStateFlow.compareAndSet(value2, wellnessUiState2.copy((46137351 & 1) != 0 ? wellnessUiState2.tab : 0, (46137351 & 2) != 0 ? wellnessUiState2.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState2.isToday : false, (46137351 & 8) != 0 ? wellnessUiState2.mood : i, (46137351 & 16) != 0 ? wellnessUiState2.energy : energy, (46137351 & 32) != 0 ? wellnessUiState2.sleep : sleep, (46137351 & 64) != 0 ? wellnessUiState2.wellnessNotes : str, (46137351 & 128) != 0 ? wellnessUiState2.wellnessSaved : z, (46137351 & 256) != 0 ? wellnessUiState2.anxietyMorning : anxietyMorning, (46137351 & 512) != 0 ? wellnessUiState2.anxietyAfternoon : anxietyAfternoon, (46137351 & 1024) != 0 ? wellnessUiState2.anxietyNight : anxietyNight, (46137351 & 2048) != 0 ? wellnessUiState2.weightStr : strValueOf, (46137351 & 4096) != 0 ? wellnessUiState2.waistStr : strValueOf2, (46137351 & 8192) != 0 ? wellnessUiState2.heightStr : strValueOf3, (46137351 & 16384) != 0 ? wellnessUiState2.menstruation : menstruation, (46137351 & 32768) != 0 ? wellnessUiState2.menstruationStartDate : str2, (46137351 & 65536) != 0 ? wellnessUiState2.periodPain : periodPain, (46137351 & 131072) != 0 ? wellnessUiState2.periodBleeding : periodBleeding, (46137351 & 262144) != 0 ? wellnessUiState2.periodSymptoms : list, (46137351 & 524288) != 0 ? wellnessUiState2.stress : stress, (46137351 & 1048576) != 0 ? wellnessUiState2.bodyNotes : str3, (46137351 & 2097152) != 0 ? wellnessUiState2.bodySaved : z2, (46137351 & 4194304) != 0 ? wellnessUiState2.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState2.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState2.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState2.error : null)));
                    return Unit.INSTANCE;
                case 2:
                    wellnessEntry2 = (WellnessEntry) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objMo7137getTodayBody0E7RQCE = ((Result) obj).getValue();
                    bodyEntry = (BodyEntry) (Result.m7793isFailureimpl(objMo7137getTodayBody0E7RQCE) ? null : objMo7137getTodayBody0E7RQCE);
                    mutableStateFlow = WellnessViewModel.this._uiState;
                    do {
                        value2 = mutableStateFlow.getValue();
                        wellnessUiState2 = (WellnessUiState) value2;
                        if (wellnessEntry2 != null) {
                            mood = wellnessEntry2.getMood();
                        } else {
                            mood = 3;
                        }
                        i = mood;
                        if (wellnessEntry2 != null) {
                            energy = wellnessEntry2.getEnergy();
                        } else {
                            energy = 5;
                        }
                        if (wellnessEntry2 != null) {
                            sleep = wellnessEntry2.getSleep();
                        } else {
                            sleep = 5;
                        }
                        if (wellnessEntry2 != null) {
                            str = "";
                        } else {
                            str = "";
                        }
                        if (wellnessEntry2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wellnessEntry2 != null) {
                            anxietyMorning = wellnessEntry2.getAnxietyMorning();
                        } else {
                            anxietyMorning = -1;
                        }
                        if (wellnessEntry2 != null) {
                            anxietyAfternoon = wellnessEntry2.getAnxietyAfternoon();
                        } else {
                            anxietyAfternoon = -1;
                        }
                        anxietyNight = wellnessEntry2 != null ? wellnessEntry2.getAnxietyNight() : -1;
                        if (bodyEntry != null) {
                            weight = bodyEntry.getWeight();
                        } else {
                            weight = 0.0f;
                        }
                        if (weight > 0.0f) {
                            Intrinsics.checkNotNull(bodyEntry);
                            strValueOf = String.valueOf(bodyEntry.getWeight());
                        } else {
                            strValueOf = "";
                        }
                        if (bodyEntry != null) {
                            waist = bodyEntry.getWaist();
                        } else {
                            waist = 0.0f;
                        }
                        if (waist > 0.0f) {
                            Intrinsics.checkNotNull(bodyEntry);
                            strValueOf2 = String.valueOf(bodyEntry.getWaist());
                        } else {
                            strValueOf2 = "";
                        }
                        if (bodyEntry != null) {
                            height = bodyEntry.getHeight();
                        } else {
                            height = 0.0f;
                        }
                        if (height > 0.0f) {
                            Intrinsics.checkNotNull(bodyEntry);
                            strValueOf3 = String.valueOf(bodyEntry.getHeight());
                        } else {
                            strValueOf3 = "";
                        }
                        if (bodyEntry != null) {
                            menstruation = bodyEntry.getMenstruation();
                        } else {
                            menstruation = false;
                        }
                        if (bodyEntry != null) {
                            str2 = "";
                        } else {
                            str2 = "";
                        }
                        if (bodyEntry != null) {
                            periodPain = bodyEntry.getPeriodPain();
                        } else {
                            periodPain = 0;
                        }
                        if (bodyEntry != null) {
                            periodBleeding = bodyEntry.getPeriodBleeding();
                        } else {
                            periodBleeding = 0;
                        }
                        if (bodyEntry != null) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        list = listEmptyList;
                        stress = bodyEntry != null ? bodyEntry.getStress() : 5;
                        if (bodyEntry != null) {
                            str3 = "";
                        } else {
                            str3 = "";
                        }
                        if (bodyEntry != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } while (!mutableStateFlow.compareAndSet(value2, wellnessUiState2.copy((46137351 & 1) != 0 ? wellnessUiState2.tab : 0, (46137351 & 2) != 0 ? wellnessUiState2.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState2.isToday : false, (46137351 & 8) != 0 ? wellnessUiState2.mood : i, (46137351 & 16) != 0 ? wellnessUiState2.energy : energy, (46137351 & 32) != 0 ? wellnessUiState2.sleep : sleep, (46137351 & 64) != 0 ? wellnessUiState2.wellnessNotes : str, (46137351 & 128) != 0 ? wellnessUiState2.wellnessSaved : z, (46137351 & 256) != 0 ? wellnessUiState2.anxietyMorning : anxietyMorning, (46137351 & 512) != 0 ? wellnessUiState2.anxietyAfternoon : anxietyAfternoon, (46137351 & 1024) != 0 ? wellnessUiState2.anxietyNight : anxietyNight, (46137351 & 2048) != 0 ? wellnessUiState2.weightStr : strValueOf, (46137351 & 4096) != 0 ? wellnessUiState2.waistStr : strValueOf2, (46137351 & 8192) != 0 ? wellnessUiState2.heightStr : strValueOf3, (46137351 & 16384) != 0 ? wellnessUiState2.menstruation : menstruation, (46137351 & 32768) != 0 ? wellnessUiState2.menstruationStartDate : str2, (46137351 & 65536) != 0 ? wellnessUiState2.periodPain : periodPain, (46137351 & 131072) != 0 ? wellnessUiState2.periodBleeding : periodBleeding, (46137351 & 262144) != 0 ? wellnessUiState2.periodSymptoms : list, (46137351 & 524288) != 0 ? wellnessUiState2.stress : stress, (46137351 & 1048576) != 0 ? wellnessUiState2.bodyNotes : str3, (46137351 & 2097152) != 0 ? wellnessUiState2.bodySaved : z2, (46137351 & 4194304) != 0 ? wellnessUiState2.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState2.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState2.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState2.error : null)));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.wellness.WellnessViewModel$saveBody$1, reason: invalid class name */
    /* JADX INFO: compiled from: WellnessViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.wellness.WellnessViewModel$saveBody$1", f = "WellnessViewModel.kt", i = {}, l = {218}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WellnessViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM7796unboximpl;
            Object value;
            WellnessUiState wellnessUiState;
            Object value2;
            WellnessUiState wellnessUiState2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    WellnessUiState wellnessUiState3 = (WellnessUiState) WellnessViewModel.this._uiState.getValue();
                    String selectedDate = wellnessUiState3.getSelectedDate();
                    String userId = WellnessViewModel.this.getUserId();
                    Float floatOrNull = StringsKt.toFloatOrNull(wellnessUiState3.getWeightStr());
                    float fFloatValue = floatOrNull != null ? floatOrNull.floatValue() : 0.0f;
                    Float floatOrNull2 = StringsKt.toFloatOrNull(wellnessUiState3.getWaistStr());
                    float fFloatValue2 = floatOrNull2 != null ? floatOrNull2.floatValue() : 0.0f;
                    Float floatOrNull3 = StringsKt.toFloatOrNull(wellnessUiState3.getHeightStr());
                    BodyEntry bodyEntry = new BodyEntry(selectedDate, userId, selectedDate, fFloatValue, fFloatValue2, floatOrNull3 != null ? floatOrNull3.floatValue() : 0.0f, wellnessUiState3.getMenstruation(), wellnessUiState3.getMenstruationStartDate(), wellnessUiState3.getPeriodPain(), wellnessUiState3.getPeriodBleeding(), wellnessUiState3.getPeriodSymptoms(), wellnessUiState3.getStress(), wellnessUiState3.getBodyNotes(), null, 8192, null);
                    this.label = 1;
                    Object objMo7139saveBodyEntry0E7RQCE = WellnessViewModel.this.wellnessRepository.mo7139saveBodyEntry0E7RQCE(WellnessViewModel.this.getUserId(), bodyEntry, this);
                    if (objMo7139saveBodyEntry0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7139saveBodyEntry0E7RQCE;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            WellnessViewModel wellnessViewModel = WellnessViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                MutableStateFlow mutableStateFlow = wellnessViewModel._uiState;
                do {
                    value2 = mutableStateFlow.getValue();
                    wellnessUiState2 = (WellnessUiState) value2;
                } while (!mutableStateFlow.compareAndSet(value2, wellnessUiState2.copy((46137351 & 1) != 0 ? wellnessUiState2.tab : 0, (46137351 & 2) != 0 ? wellnessUiState2.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState2.isToday : false, (46137351 & 8) != 0 ? wellnessUiState2.mood : 0, (46137351 & 16) != 0 ? wellnessUiState2.energy : 0, (46137351 & 32) != 0 ? wellnessUiState2.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState2.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState2.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState2.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState2.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState2.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState2.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState2.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState2.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState2.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState2.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState2.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState2.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState2.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState2.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState2.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState2.bodySaved : true, (46137351 & 4194304) != 0 ? wellnessUiState2.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState2.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState2.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState2.error : null)));
            }
            WellnessViewModel wellnessViewModel2 = WellnessViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow2 = wellnessViewModel2._uiState;
                do {
                    value = mutableStateFlow2.getValue();
                    wellnessUiState = (WellnessUiState) value;
                } while (!mutableStateFlow2.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : thM7790exceptionOrNullimpl.getMessage())));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.wellness.WellnessViewModel$saveWellness$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WellnessViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.wellness.WellnessViewModel$saveWellness$1", f = "WellnessViewModel.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {})
    static final class C08151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C08151(Continuation<? super C08151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WellnessViewModel.this.new C08151(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM7796unboximpl;
            Object value;
            WellnessUiState wellnessUiState;
            Object value2;
            WellnessUiState wellnessUiState2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    WellnessUiState wellnessUiState3 = (WellnessUiState) WellnessViewModel.this._uiState.getValue();
                    String selectedDate = wellnessUiState3.getSelectedDate();
                    WellnessEntry wellnessEntry = new WellnessEntry(selectedDate, WellnessViewModel.this.getUserId(), selectedDate, wellnessUiState3.getMood(), wellnessUiState3.getEnergy(), wellnessUiState3.getSleep(), wellnessUiState3.getWellnessNotes(), wellnessUiState3.getAnxietyMorning(), wellnessUiState3.getAnxietyAfternoon(), wellnessUiState3.getAnxietyNight(), null, 1024, null);
                    this.label = 1;
                    Object objMo7140saveWellnessEntry0E7RQCE = WellnessViewModel.this.wellnessRepository.mo7140saveWellnessEntry0E7RQCE(WellnessViewModel.this.getUserId(), wellnessEntry, this);
                    if (objMo7140saveWellnessEntry0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7140saveWellnessEntry0E7RQCE;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            WellnessViewModel wellnessViewModel = WellnessViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                MutableStateFlow mutableStateFlow = wellnessViewModel._uiState;
                do {
                    value2 = mutableStateFlow.getValue();
                    wellnessUiState2 = (WellnessUiState) value2;
                } while (!mutableStateFlow.compareAndSet(value2, wellnessUiState2.copy((46137351 & 1) != 0 ? wellnessUiState2.tab : 0, (46137351 & 2) != 0 ? wellnessUiState2.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState2.isToday : false, (46137351 & 8) != 0 ? wellnessUiState2.mood : 0, (46137351 & 16) != 0 ? wellnessUiState2.energy : 0, (46137351 & 32) != 0 ? wellnessUiState2.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState2.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState2.wellnessSaved : true, (46137351 & 256) != 0 ? wellnessUiState2.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState2.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState2.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState2.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState2.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState2.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState2.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState2.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState2.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState2.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState2.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState2.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState2.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState2.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState2.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState2.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState2.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState2.error : null)));
            }
            WellnessViewModel wellnessViewModel2 = WellnessViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow2 = wellnessViewModel2._uiState;
                do {
                    value = mutableStateFlow2.getValue();
                    wellnessUiState = (WellnessUiState) value;
                } while (!mutableStateFlow2.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : thM7790exceptionOrNullimpl.getMessage())));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.wellness.WellnessViewModel$subscribeToHistory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WellnessViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.wellness.WellnessViewModel$subscribeToHistory$1", f = "WellnessViewModel.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    static final class C08161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $uid;
        int label;

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.wellness.WellnessViewModel$subscribeToHistory$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WellnessViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/foodrankchallenge/domain/model/WellnessEntry;", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.foodrankchallenge.ui.screens.wellness.WellnessViewModel$subscribeToHistory$1$1", f = "WellnessViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01831 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends WellnessEntry>>, Throwable, Continuation<? super Unit>, Object> {
            int label;

            C01831(Continuation<? super C01831> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends WellnessEntry>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<WellnessEntry>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<WellnessEntry>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return new C01831(continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08161(String str, Continuation<? super C08161> continuation) {
            super(2, continuation);
            this.$uid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WellnessViewModel.this.new C08161(this.$uid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Flow flowM9328catch = FlowKt.m9328catch(WellnessViewModel.this.wellnessRepository.getWellnessHistory(this.$uid), new C01831(null));
                    final WellnessViewModel wellnessViewModel = WellnessViewModel.this;
                    this.label = 1;
                    if (flowM9328catch.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessViewModel.subscribeToHistory.1.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((List<WellnessEntry>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(List<WellnessEntry> list, Continuation<? super Unit> continuation) {
                            Object value;
                            WellnessUiState wellnessUiState;
                            MutableStateFlow mutableStateFlow = wellnessViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                                wellnessUiState = (WellnessUiState) value;
                            } while (!mutableStateFlow.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : list, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null)));
                            return Unit.INSTANCE;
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.wellness.WellnessViewModel$subscribeToHistory$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WellnessViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.wellness.WellnessViewModel$subscribeToHistory$2", f = "WellnessViewModel.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
    static final class C08172 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $uid;
        int label;

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.wellness.WellnessViewModel$subscribeToHistory$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: WellnessViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/foodrankchallenge/domain/model/BodyEntry;", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.foodrankchallenge.ui.screens.wellness.WellnessViewModel$subscribeToHistory$2$1", f = "WellnessViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends BodyEntry>>, Throwable, Continuation<? super Unit>, Object> {
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends BodyEntry>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<BodyEntry>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<BodyEntry>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return new AnonymousClass1(continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08172(String str, Continuation<? super C08172> continuation) {
            super(2, continuation);
            this.$uid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WellnessViewModel.this.new C08172(this.$uid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08172) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Flow flowM9328catch = FlowKt.m9328catch(WellnessViewModel.this.wellnessRepository.getBodyHistory(this.$uid), new AnonymousClass1(null));
                    final WellnessViewModel wellnessViewModel = WellnessViewModel.this;
                    this.label = 1;
                    if (flowM9328catch.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.wellness.WellnessViewModel.subscribeToHistory.2.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((List<BodyEntry>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(List<BodyEntry> list, Continuation<? super Unit> continuation) {
                            Object value;
                            WellnessUiState wellnessUiState;
                            MutableStateFlow mutableStateFlow = wellnessViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                                wellnessUiState = (WellnessUiState) value;
                            } while (!mutableStateFlow.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : list, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null)));
                            return Unit.INSTANCE;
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
    public WellnessViewModel(WellnessRepository wellnessRepository, UserRepository userRepository) {
        Intrinsics.checkNotNullParameter(wellnessRepository, "wellnessRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.wellnessRepository = wellnessRepository;
        this.userRepository = userRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new WellnessUiState(0, null, false, 0, 0, 0, null, false, 0, 0, 0, null, null, null, false, null, 0, 0, null, 0, null, false, null, null, false, null, 67108863, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        this.sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String str = WellnessViewModelKt.todayStr();
        Intrinsics.checkNotNullExpressionValue(str, "access$todayStr(...)");
        loadDay(str);
        subscribeToHistory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getUserId() {
        String currentUserId = this.userRepository.getCurrentUserId();
        return currentUserId == null ? "" : currentUserId;
    }

    private final void subscribeToHistory() {
        String userId = getUserId();
        if (userId.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08161(userId, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08172(userId, null), 3, null);
    }

    public final StateFlow<WellnessUiState> getUiState() {
        return this.uiState;
    }

    public final void goToNextDay() {
        String str = WellnessViewModelKt.todayStr();
        String selectedDate = this._uiState.getValue().getSelectedDate();
        Intrinsics.checkNotNull(str);
        if (selectedDate.compareTo(str) >= 0) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        Date date = this.sdf.parse(selectedDate);
        if (date == null) {
            return;
        }
        calendar.setTime(date);
        calendar.add(6, 1);
        String str2 = this.sdf.format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        loadDay(str2);
    }

    public final void goToPreviousDay() {
        Calendar calendar = Calendar.getInstance();
        Date date = this.sdf.parse(this._uiState.getValue().getSelectedDate());
        if (date == null) {
            return;
        }
        calendar.setTime(date);
        calendar.add(6, -1);
        String str = this.sdf.format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        loadDay(str);
    }

    public final void loadDay(String date) {
        String date2 = date;
        Intrinsics.checkNotNullParameter(date2, "date");
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        while (true) {
            WellnessUiState value = mutableStateFlow.getValue();
            WellnessUiState wellnessUiState = value;
            MutableStateFlow<WellnessUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : date, (46137351 & 4) != 0 ? wellnessUiState.isToday : Intrinsics.areEqual(date2, WellnessViewModelKt.todayStr()), (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : true, (46137351 & 33554432) != 0 ? wellnessUiState.error : null))) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(date, null), 3, null);
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
                date2 = date;
            }
        }
    }

    public final void saveBody() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void saveWellness() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08151(null), 3, null);
    }

    public final void setAnxietyAfternoon(int v) {
        WellnessUiState value;
        WellnessUiState wellnessUiState;
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            wellnessUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : v, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null)));
    }

    public final void setAnxietyMorning(int v) {
        WellnessUiState value;
        WellnessUiState wellnessUiState;
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            wellnessUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : v, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null)));
    }

    public final void setAnxietyNight(int v) {
        WellnessUiState value;
        WellnessUiState wellnessUiState;
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            wellnessUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : v, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null)));
    }

    public final void setBodyNotes(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        while (true) {
            WellnessUiState value = mutableStateFlow.getValue();
            WellnessUiState wellnessUiState = value;
            MutableStateFlow<WellnessUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : v, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void setEnergy(int v) {
        WellnessUiState value;
        WellnessUiState wellnessUiState;
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            wellnessUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : v, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null)));
    }

    public final void setHeight(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        while (true) {
            WellnessUiState value = mutableStateFlow.getValue();
            WellnessUiState wellnessUiState = value;
            MutableStateFlow<WellnessUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : v, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void setMenstruation(boolean v) {
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        while (true) {
            WellnessUiState value = mutableStateFlow.getValue();
            WellnessUiState wellnessUiState = value;
            MutableStateFlow<WellnessUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : v, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : !v ? "" : wellnessUiState.getMenstruationStartDate(), (46137351 & 65536) != 0 ? wellnessUiState.periodPain : !v ? 0 : wellnessUiState.getPeriodPain(), (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : v ? wellnessUiState.getPeriodBleeding() : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : !v ? CollectionsKt.emptyList() : wellnessUiState.getPeriodSymptoms(), (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void setMenstruationStartDate(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        while (true) {
            WellnessUiState value = mutableStateFlow.getValue();
            WellnessUiState wellnessUiState = value;
            MutableStateFlow<WellnessUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : v, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void setMood(int v) {
        WellnessUiState value;
        WellnessUiState wellnessUiState;
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            wellnessUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : v, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null)));
    }

    public final void setPeriodBleeding(int v) {
        WellnessUiState value;
        WellnessUiState wellnessUiState;
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            wellnessUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : v, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null)));
    }

    public final void setPeriodPain(int v) {
        WellnessUiState value;
        WellnessUiState wellnessUiState;
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            wellnessUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : v, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null)));
    }

    public final void setSleep(int v) {
        WellnessUiState value;
        WellnessUiState wellnessUiState;
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            wellnessUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : v, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null)));
    }

    public final void setStress(int v) {
        WellnessUiState value;
        WellnessUiState wellnessUiState;
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            wellnessUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : v, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null)));
    }

    public final void setTab(int tab) {
        WellnessUiState value;
        WellnessUiState wellnessUiState;
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            wellnessUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : tab, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null)));
    }

    public final void setWaist(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        while (true) {
            WellnessUiState value = mutableStateFlow.getValue();
            WellnessUiState wellnessUiState = value;
            MutableStateFlow<WellnessUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : v, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void setWeight(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        while (true) {
            WellnessUiState value = mutableStateFlow.getValue();
            WellnessUiState wellnessUiState = value;
            MutableStateFlow<WellnessUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : v, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void setWellnessNotes(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        while (true) {
            WellnessUiState value = mutableStateFlow.getValue();
            WellnessUiState wellnessUiState = value;
            MutableStateFlow<WellnessUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : v, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : null, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void togglePeriodSymptom(String symptom) {
        WellnessUiState value;
        WellnessUiState wellnessUiState;
        List mutableList;
        Intrinsics.checkNotNullParameter(symptom, "symptom");
        MutableStateFlow<WellnessUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            wellnessUiState = value;
            mutableList = CollectionsKt.toMutableList((Collection) wellnessUiState.getPeriodSymptoms());
            if (mutableList.contains(symptom)) {
                mutableList.remove(symptom);
            } else {
                mutableList.add(symptom);
            }
        } while (!mutableStateFlow.compareAndSet(value, wellnessUiState.copy((46137351 & 1) != 0 ? wellnessUiState.tab : 0, (46137351 & 2) != 0 ? wellnessUiState.selectedDate : null, (46137351 & 4) != 0 ? wellnessUiState.isToday : false, (46137351 & 8) != 0 ? wellnessUiState.mood : 0, (46137351 & 16) != 0 ? wellnessUiState.energy : 0, (46137351 & 32) != 0 ? wellnessUiState.sleep : 0, (46137351 & 64) != 0 ? wellnessUiState.wellnessNotes : null, (46137351 & 128) != 0 ? wellnessUiState.wellnessSaved : false, (46137351 & 256) != 0 ? wellnessUiState.anxietyMorning : 0, (46137351 & 512) != 0 ? wellnessUiState.anxietyAfternoon : 0, (46137351 & 1024) != 0 ? wellnessUiState.anxietyNight : 0, (46137351 & 2048) != 0 ? wellnessUiState.weightStr : null, (46137351 & 4096) != 0 ? wellnessUiState.waistStr : null, (46137351 & 8192) != 0 ? wellnessUiState.heightStr : null, (46137351 & 16384) != 0 ? wellnessUiState.menstruation : false, (46137351 & 32768) != 0 ? wellnessUiState.menstruationStartDate : null, (46137351 & 65536) != 0 ? wellnessUiState.periodPain : 0, (46137351 & 131072) != 0 ? wellnessUiState.periodBleeding : 0, (46137351 & 262144) != 0 ? wellnessUiState.periodSymptoms : mutableList, (46137351 & 524288) != 0 ? wellnessUiState.stress : 0, (46137351 & 1048576) != 0 ? wellnessUiState.bodyNotes : null, (46137351 & 2097152) != 0 ? wellnessUiState.bodySaved : false, (46137351 & 4194304) != 0 ? wellnessUiState.wellnessHistory : null, (46137351 & 8388608) != 0 ? wellnessUiState.bodyHistory : null, (46137351 & 16777216) != 0 ? wellnessUiState.isLoading : false, (46137351 & 33554432) != 0 ? wellnessUiState.error : null)));
    }
}
