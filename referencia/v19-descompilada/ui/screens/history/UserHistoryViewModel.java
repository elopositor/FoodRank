package com.foodrankchallenge.ui.screens.history;

import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.domain.model.MealType;
import com.foodrankchallenge.domain.model.User;
import com.foodrankchallenge.domain.repository.MealRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: UserHistoryViewModel.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012J\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/foodrankchallenge/ui/screens/history/UserHistoryViewModel;", "Landroidx/lifecycle/ViewModel;", "mealRepository", "Lcom/foodrankchallenge/domain/repository/MealRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/MealRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/history/UserHistoryUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadUserHistory", "", "userId", "", "setFilter", "type", "Lcom/foodrankchallenge/domain/model/MealType;", "setDateFilter", "date", "availableDates", "", "meals", "Lcom/foodrankchallenge/domain/model/Meal;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UserHistoryViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<UserHistoryUiState> _uiState;
    private final MealRepository mealRepository;
    private final StateFlow<UserHistoryUiState> uiState;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.history.UserHistoryViewModel$loadUserHistory$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserHistoryViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.history.UserHistoryViewModel$loadUserHistory$1", f = "UserHistoryViewModel.kt", i = {}, l = {40, MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.history.UserHistoryViewModel$loadUserHistory$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: UserHistoryViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/foodrankchallenge/domain/model/Meal;", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.foodrankchallenge.ui.screens.history.UserHistoryViewModel$loadUserHistory$1$2", f = "UserHistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends Meal>>, Throwable, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ UserHistoryViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(UserHistoryViewModel userHistoryViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.this$0 = userHistoryViewModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends Meal>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<Meal>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<Meal>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return new AnonymousClass2(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object value;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow mutableStateFlow = this.this$0._uiState;
                        do {
                            value = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value, UserHistoryUiState.copy$default((UserHistoryUiState) value, null, null, null, null, null, false, 31, null)));
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserHistoryViewModel.this.new AnonymousClass1(this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0049  */
        /* JADX WARN: Code duplicated, block: B:18:0x00a8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x00a9  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object objMo7133getUserByIdgIAlus;
            UserHistoryViewModel userHistoryViewModel;
            Flow flowM9328catch;
            final UserHistoryViewModel userHistoryViewModel2;
            User user;
            MutableStateFlow mutableStateFlow;
            Object value;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    obj2 = obj;
                    this.label = 1;
                    objMo7133getUserByIdgIAlus = UserHistoryViewModel.this.userRepository.mo7133getUserByIdgIAlus(this.$userId, this);
                    if (objMo7133getUserByIdgIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userHistoryViewModel = UserHistoryViewModel.this;
                    if (Result.m7794isSuccessimpl(objMo7133getUserByIdgIAlus)) {
                        user = (User) objMo7133getUserByIdgIAlus;
                        mutableStateFlow = userHistoryViewModel._uiState;
                        do {
                            value = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value, UserHistoryUiState.copy$default((UserHistoryUiState) value, null, user.getName(), null, null, null, false, 61, null)));
                    }
                    flowM9328catch = FlowKt.m9328catch(UserHistoryViewModel.this.mealRepository.getUserMeals(this.$userId), new AnonymousClass2(UserHistoryViewModel.this, null));
                    userHistoryViewModel2 = UserHistoryViewModel.this;
                    this.label = 2;
                    if (flowM9328catch.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryViewModel.loadUserHistory.1.3
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj3, Continuation continuation) {
                            return emit((List<Meal>) obj3, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(List<Meal> list, Continuation<? super Unit> continuation) {
                            Object value2;
                            MutableStateFlow mutableStateFlow2 = userHistoryViewModel2._uiState;
                            do {
                                value2 = mutableStateFlow2.getValue();
                            } while (!mutableStateFlow2.compareAndSet(value2, UserHistoryUiState.copy$default((UserHistoryUiState) value2, list, null, null, null, null, false, 30, null)));
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    obj2 = obj;
                    ResultKt.throwOnFailure(obj2);
                    objMo7133getUserByIdgIAlus = ((Result) obj2).getValue();
                    userHistoryViewModel = UserHistoryViewModel.this;
                    if (Result.m7794isSuccessimpl(objMo7133getUserByIdgIAlus)) {
                        user = (User) objMo7133getUserByIdgIAlus;
                        mutableStateFlow = userHistoryViewModel._uiState;
                        do {
                            value = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value, UserHistoryUiState.copy$default((UserHistoryUiState) value, null, user.getName(), null, null, null, false, 61, null)));
                    }
                    flowM9328catch = FlowKt.m9328catch(UserHistoryViewModel.this.mealRepository.getUserMeals(this.$userId), new AnonymousClass2(UserHistoryViewModel.this, null));
                    userHistoryViewModel2 = UserHistoryViewModel.this;
                    this.label = 2;
                    if (flowM9328catch.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.history.UserHistoryViewModel.loadUserHistory.1.3
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj3, Continuation continuation) {
                            return emit((List<Meal>) obj3, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(List<Meal> list, Continuation<? super Unit> continuation) {
                            Object value2;
                            MutableStateFlow mutableStateFlow2 = userHistoryViewModel2._uiState;
                            do {
                                value2 = mutableStateFlow2.getValue();
                            } while (!mutableStateFlow2.compareAndSet(value2, UserHistoryUiState.copy$default((UserHistoryUiState) value2, list, null, null, null, null, false, 30, null)));
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Inject
    public UserHistoryViewModel(MealRepository mealRepository, UserRepository userRepository) {
        UserHistoryUiState value;
        UserHistoryUiState userHistoryUiState;
        String currentUserId;
        Intrinsics.checkNotNullParameter(mealRepository, "mealRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.mealRepository = mealRepository;
        this.userRepository = userRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new UserHistoryUiState(null, null, null, null, null, false, 63, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        MutableStateFlow<UserHistoryUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            userHistoryUiState = value;
            currentUserId = this.userRepository.getCurrentUserId();
        } while (!mutableStateFlow.compareAndSet(value, UserHistoryUiState.copy$default(userHistoryUiState, null, null, currentUserId == null ? "" : currentUserId, null, null, false, 59, null)));
    }

    public final List<String> availableDates(List<Meal> meals) {
        Intrinsics.checkNotNullParameter(meals, "meals");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        List<Meal> list = meals;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(simpleDateFormat.format(((Meal) it.next()).getCreatedAt()));
        }
        return CollectionsKt.sortedDescending(CollectionsKt.distinct(arrayList));
    }

    public final StateFlow<UserHistoryUiState> getUiState() {
        return this.uiState;
    }

    public final void loadUserHistory(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(userId, null), 3, null);
    }

    public final void setDateFilter(String date) {
        UserHistoryUiState value;
        MutableStateFlow<UserHistoryUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, UserHistoryUiState.copy$default(value, null, null, null, null, date, false, 47, null)));
    }

    public final void setFilter(MealType type) {
        UserHistoryUiState value;
        MutableStateFlow<UserHistoryUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, UserHistoryUiState.copy$default(value, null, null, null, type, null, false, 55, null)));
    }
}
