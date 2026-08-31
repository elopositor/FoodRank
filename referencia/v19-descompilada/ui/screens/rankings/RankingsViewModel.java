package com.foodrankchallenge.ui.screens.rankings;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.repository.EvaluationRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import com.google.api.Endpoint;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: RankingsViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0010J\u0006\u0010\u0014\u001a\u00020\u0010J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/foodrankchallenge/ui/screens/rankings/RankingsViewModel;", "Landroidx/lifecycle/ViewModel;", "evaluationRepository", "Lcom/foodrankchallenge/domain/repository/EvaluationRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/EvaluationRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/rankings/RankingsUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "selectPeriod", "", "period", "Lcom/foodrankchallenge/ui/screens/rankings/RankingPeriod;", "goToPreviousDay", "goToNextDay", "loadRanking", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RankingsViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<RankingsUiState> _uiState;
    private final EvaluationRepository evaluationRepository;
    private final StateFlow<RankingsUiState> uiState;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.rankings.RankingsViewModel$loadRanking$1, reason: invalid class name */
    /* JADX INFO: compiled from: RankingsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.rankings.RankingsViewModel$loadRanking$1", f = "RankingsViewModel.kt", i = {}, l = {90, 91, 92, 93}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RankingPeriod $period;
        int label;
        final /* synthetic */ RankingsViewModel this$0;

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.rankings.RankingsViewModel$loadRanking$1$WhenMappings */
        /* JADX INFO: compiled from: RankingsViewModel.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[RankingPeriod.values().length];
                try {
                    iArr[RankingPeriod.DAILY.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[RankingPeriod.WEEKLY.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[RankingPeriod.MONTHLY.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[RankingPeriod.GLOBAL.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RankingPeriod rankingPeriod, RankingsViewModel rankingsViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$period = rankingPeriod;
            this.this$0 = rankingsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$period, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object objM7796unboximpl;
            Object value;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    switch (WhenMappings.$EnumSwitchMapping$0[this.$period.ordinal()]) {
                        case 1:
                            this.label = 1;
                            Object objMo7105getDailyRankinggIAlus = this.this$0.evaluationRepository.mo7105getDailyRankinggIAlus(((RankingsUiState) this.this$0._uiState.getValue()).getSelectedDate(), this);
                            if (objMo7105getDailyRankinggIAlus == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj2 = obj;
                            objM7796unboximpl = objMo7105getDailyRankinggIAlus;
                            break;
                        case 2:
                            this.label = 2;
                            Object objMo7109getWeeklyRankingIoAF18A = this.this$0.evaluationRepository.mo7109getWeeklyRankingIoAF18A(this);
                            if (objMo7109getWeeklyRankingIoAF18A == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj2 = obj;
                            objM7796unboximpl = objMo7109getWeeklyRankingIoAF18A;
                            break;
                        case 3:
                            this.label = 3;
                            Object objMo7107getMonthlyRankingIoAF18A = this.this$0.evaluationRepository.mo7107getMonthlyRankingIoAF18A(this);
                            if (objMo7107getMonthlyRankingIoAF18A == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj2 = obj;
                            objM7796unboximpl = objMo7107getMonthlyRankingIoAF18A;
                            break;
                        case 4:
                            this.label = 4;
                            Object objMo7106getGlobalRankingIoAF18A = this.this$0.evaluationRepository.mo7106getGlobalRankingIoAF18A(this);
                            if (objMo7106getGlobalRankingIoAF18A == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj2 = obj;
                            objM7796unboximpl = objMo7106getGlobalRankingIoAF18A;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    break;
                case 1:
                    obj2 = obj;
                    ResultKt.throwOnFailure(obj2);
                    objM7796unboximpl = ((Result) obj2).getValue();
                    break;
                case 2:
                    obj2 = obj;
                    ResultKt.throwOnFailure(obj2);
                    objM7796unboximpl = ((Result) obj2).getValue();
                    break;
                case 3:
                    obj2 = obj;
                    ResultKt.throwOnFailure(obj2);
                    objM7796unboximpl = ((Result) obj2).getValue();
                    break;
                case 4:
                    obj2 = obj;
                    ResultKt.throwOnFailure(obj2);
                    objM7796unboximpl = ((Result) obj2).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RankingsViewModel rankingsViewModel = this.this$0;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                List list = (List) objM7796unboximpl;
                MutableStateFlow mutableStateFlow = rankingsViewModel._uiState;
                while (true) {
                    Object value2 = mutableStateFlow.getValue();
                    Object obj3 = obj2;
                    if (!mutableStateFlow.compareAndSet(value2, RankingsUiState.copy$default((RankingsUiState) value2, null, list, null, false, null, null, false, Endpoint.TARGET_FIELD_NUMBER, null))) {
                        obj2 = obj3;
                    }
                }
            }
            RankingsViewModel rankingsViewModel2 = this.this$0;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow2 = rankingsViewModel2._uiState;
                do {
                    value = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value, RankingsUiState.copy$default((RankingsUiState) value, null, null, null, false, thM7790exceptionOrNullimpl.getMessage(), null, false, 103, null)));
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public RankingsViewModel(EvaluationRepository evaluationRepository, UserRepository userRepository) {
        RankingsUiState value;
        RankingsUiState rankingsUiState;
        String currentUserId;
        Intrinsics.checkNotNullParameter(evaluationRepository, "evaluationRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.evaluationRepository = evaluationRepository;
        this.userRepository = userRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new RankingsUiState(null, null, null, false, null, null, false, 127, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        MutableStateFlow<RankingsUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            rankingsUiState = value;
            currentUserId = this.userRepository.getCurrentUserId();
        } while (!mutableStateFlow.compareAndSet(value, RankingsUiState.copy$default(rankingsUiState, null, null, currentUserId == null ? "" : currentUserId, false, null, null, false, 123, null)));
        loadRanking(RankingPeriod.DAILY);
    }

    private final void loadRanking(RankingPeriod period) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(period, this, null), 3, null);
    }

    public final StateFlow<RankingsUiState> getUiState() {
        return this.uiState;
    }

    public final void goToNextDay() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(this._uiState.getValue().getSelectedDate());
        calendar.add(6, 1);
        Date time = calendar.getTime();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(6, 1);
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        if (!time.before(calendar2.getTime())) {
            return;
        }
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar3.set(13, 0);
        calendar3.set(14, 0);
        boolean zAfter = true ^ time.after(calendar3.getTime());
        boolean zBefore = time.before(calendar3.getTime());
        MutableStateFlow<RankingsUiState> mutableStateFlow = this._uiState;
        while (true) {
            RankingsUiState value = mutableStateFlow.getValue();
            Intrinsics.checkNotNull(time);
            Calendar calendar4 = calendar;
            MutableStateFlow<RankingsUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, RankingsUiState.copy$default(value, null, null, null, true, null, time, zBefore, 23, null))) {
                loadRanking(RankingPeriod.DAILY);
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
                calendar = calendar4;
            }
        }
    }

    public final void goToPreviousDay() {
        RankingsUiState value;
        Date time;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(this._uiState.getValue().getSelectedDate());
        calendar.add(6, -1);
        MutableStateFlow<RankingsUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            time = calendar.getTime();
            Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        } while (!mutableStateFlow.compareAndSet(value, RankingsUiState.copy$default(value, null, null, null, true, null, time, true, 23, null)));
        loadRanking(RankingPeriod.DAILY);
    }

    public final void selectPeriod(RankingPeriod period) {
        RankingsUiState value;
        Intrinsics.checkNotNullParameter(period, "period");
        MutableStateFlow<RankingsUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, RankingsUiState.copy$default(value, period, null, null, true, null, null, false, 118, null)));
        loadRanking(period);
    }
}
