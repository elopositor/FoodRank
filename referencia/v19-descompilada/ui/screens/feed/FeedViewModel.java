package com.foodrankchallenge.ui.screens.feed;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.data.notification.PendingEvaluationNotifier;
import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.domain.repository.EvaluationRepository;
import com.foodrankchallenge.domain.repository.MealRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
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

/* JADX INFO: compiled from: FeedViewModel.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0013\u001a\u00020\u0014J\u001e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u0019J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/foodrankchallenge/ui/screens/feed/FeedViewModel;", "Landroidx/lifecycle/ViewModel;", "mealRepository", "Lcom/foodrankchallenge/domain/repository/MealRepository;", "evaluationRepository", "Lcom/foodrankchallenge/domain/repository/EvaluationRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "pendingNotifier", "Lcom/foodrankchallenge/data/notification/PendingEvaluationNotifier;", "<init>", "(Lcom/foodrankchallenge/domain/repository/MealRepository;Lcom/foodrankchallenge/domain/repository/EvaluationRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;Lcom/foodrankchallenge/data/notification/PendingEvaluationNotifier;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/feed/FeedUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadMore", "", "deleteMeal", "mealId", "", "onSuccess", "Lkotlin/Function0;", "loadFeed", "currentUserId", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<FeedUiState> _uiState;
    private final EvaluationRepository evaluationRepository;
    private final MealRepository mealRepository;
    private final PendingEvaluationNotifier pendingNotifier;
    private final StateFlow<FeedUiState> uiState;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.feed.FeedViewModel$deleteMeal$2, reason: invalid class name */
    /* JADX INFO: compiled from: FeedViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.feed.FeedViewModel$deleteMeal$2", f = "FeedViewModel.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mealId;
        final /* synthetic */ Function0<Unit> $onSuccess;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mealId = str;
            this.$onSuccess = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeedViewModel.this.new AnonymousClass2(this.$mealId, this.$onSuccess, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMo7112deleteMealgIAlus;
            Object value;
            FeedUiState feedUiState;
            Object value2;
            FeedUiState feedUiState2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Object obj2 = obj;
                    MutableStateFlow mutableStateFlow = FeedViewModel.this._uiState;
                    String str = this.$mealId;
                    while (true) {
                        Object value3 = mutableStateFlow.getValue();
                        FeedUiState feedUiState3 = (FeedUiState) value3;
                        Object obj3 = obj2;
                        if (mutableStateFlow.compareAndSet(value3, feedUiState3.copy((191 & 1) != 0 ? feedUiState3.allMeals : null, (191 & 2) != 0 ? feedUiState3.evaluatedMealIds : null, (191 & 4) != 0 ? feedUiState3.pendingCount : 0, (191 & 8) != 0 ? feedUiState3.currentUserId : null, (191 & 16) != 0 ? feedUiState3.isLoading : false, (191 & 32) != 0 ? feedUiState3.error : null, (191 & 64) != 0 ? feedUiState3.deletingMealId : str, (191 & 128) != 0 ? feedUiState3.displayedCount : 0))) {
                            this.label = 1;
                            objMo7112deleteMealgIAlus = FeedViewModel.this.mealRepository.mo7112deleteMealgIAlus(this.$mealId, this);
                            if (objMo7112deleteMealgIAlus == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            obj2 = obj3;
                        }
                        break;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objMo7112deleteMealgIAlus = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            FeedViewModel feedViewModel = FeedViewModel.this;
            Function0<Unit> function0 = this.$onSuccess;
            if (Result.m7794isSuccessimpl(objMo7112deleteMealgIAlus)) {
                MutableStateFlow mutableStateFlow2 = feedViewModel._uiState;
                do {
                    value2 = mutableStateFlow2.getValue();
                    feedUiState2 = (FeedUiState) value2;
                } while (!mutableStateFlow2.compareAndSet(value2, feedUiState2.copy((191 & 1) != 0 ? feedUiState2.allMeals : null, (191 & 2) != 0 ? feedUiState2.evaluatedMealIds : null, (191 & 4) != 0 ? feedUiState2.pendingCount : 0, (191 & 8) != 0 ? feedUiState2.currentUserId : null, (191 & 16) != 0 ? feedUiState2.isLoading : false, (191 & 32) != 0 ? feedUiState2.error : null, (191 & 64) != 0 ? feedUiState2.deletingMealId : null, (191 & 128) != 0 ? feedUiState2.displayedCount : 0)));
                function0.invoke();
            }
            FeedViewModel feedViewModel2 = FeedViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objMo7112deleteMealgIAlus);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow3 = feedViewModel2._uiState;
                do {
                    value = mutableStateFlow3.getValue();
                    feedUiState = (FeedUiState) value;
                } while (!mutableStateFlow3.compareAndSet(value, feedUiState.copy((191 & 1) != 0 ? feedUiState.allMeals : null, (191 & 2) != 0 ? feedUiState.evaluatedMealIds : null, (191 & 4) != 0 ? feedUiState.pendingCount : 0, (191 & 8) != 0 ? feedUiState.currentUserId : null, (191 & 16) != 0 ? feedUiState.isLoading : false, (191 & 32) != 0 ? feedUiState.error : thM7790exceptionOrNullimpl.getMessage(), (191 & 64) != 0 ? feedUiState.deletingMealId : null, (191 & 128) != 0 ? feedUiState.displayedCount : 0)));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.feed.FeedViewModel$loadFeed$1, reason: invalid class name */
    /* JADX INFO: compiled from: FeedViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.feed.FeedViewModel$loadFeed$1", f = "FeedViewModel.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $currentUserId;
        int label;

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.feed.FeedViewModel$loadFeed$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: FeedViewModel.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/foodrankchallenge/domain/model/Meal;", "", "", "meals", "evaluatedIds"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.foodrankchallenge.ui.screens.feed.FeedViewModel$loadFeed$1$1", f = "FeedViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01721 extends SuspendLambda implements Function3<List<? extends Meal>, Set<? extends String>, Continuation<? super Pair<? extends List<? extends Meal>, ? extends Set<? extends String>>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            C01721(Continuation<? super C01721> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(List<? extends Meal> list, Set<? extends String> set, Continuation<? super Pair<? extends List<? extends Meal>, ? extends Set<? extends String>>> continuation) {
                return invoke2((List<Meal>) list, (Set<String>) set, (Continuation<? super Pair<? extends List<Meal>, ? extends Set<String>>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(List<Meal> list, Set<String> set, Continuation<? super Pair<? extends List<Meal>, ? extends Set<String>>> continuation) {
                C01721 c01721 = new C01721(continuation);
                c01721.L$0 = list;
                c01721.L$1 = set;
                return c01721.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return TuplesKt.to((List) this.L$0, (Set) this.L$1);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.feed.FeedViewModel$loadFeed$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: FeedViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001* \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00030\u00022\u0006\u0010\b\u001a\u00020\tH\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Pair;", "", "Lcom/foodrankchallenge/domain/model/Meal;", "", "", "e", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.foodrankchallenge.ui.screens.feed.FeedViewModel$loadFeed$1$2", f = "FeedViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super Pair<? extends List<? extends Meal>, ? extends Set<? extends String>>>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ FeedViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(FeedViewModel feedViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.this$0 = feedViewModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Pair<? extends List<? extends Meal>, ? extends Set<? extends String>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super Pair<? extends List<Meal>, ? extends Set<String>>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super Pair<? extends List<Meal>, ? extends Set<String>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object value;
                FeedUiState feedUiState;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Throwable th = (Throwable) this.L$0;
                        MutableStateFlow mutableStateFlow = this.this$0._uiState;
                        do {
                            value = mutableStateFlow.getValue();
                            feedUiState = (FeedUiState) value;
                        } while (!mutableStateFlow.compareAndSet(value, feedUiState.copy((191 & 1) != 0 ? feedUiState.allMeals : null, (191 & 2) != 0 ? feedUiState.evaluatedMealIds : null, (191 & 4) != 0 ? feedUiState.pendingCount : 0, (191 & 8) != 0 ? feedUiState.currentUserId : null, (191 & 16) != 0 ? feedUiState.isLoading : false, (191 & 32) != 0 ? feedUiState.error : th.getMessage(), (191 & 64) != 0 ? feedUiState.deletingMealId : null, (191 & 128) != 0 ? feedUiState.displayedCount : 0)));
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$currentUserId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeedViewModel.this.new AnonymousClass1(this.$currentUserId, continuation);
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
                    Flow flowM9328catch = FlowKt.m9328catch(FlowKt.combine(FeedViewModel.this.mealRepository.getMealFeed(), FeedViewModel.this.evaluationRepository.getEvaluatedMealIdsFlow(this.$currentUserId), new C01721(null)), new AnonymousClass2(FeedViewModel.this, null));
                    final FeedViewModel feedViewModel = FeedViewModel.this;
                    final String str = this.$currentUserId;
                    this.label = 1;
                    if (flowM9328catch.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.feed.FeedViewModel.loadFeed.1.3
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((Pair<? extends List<Meal>, ? extends Set<String>>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(Pair<? extends List<Meal>, ? extends Set<String>> pair, Continuation<? super Unit> continuation) {
                            int i;
                            Object value;
                            FeedUiState feedUiState;
                            List<Meal> listComponent1 = pair.component1();
                            Set<String> setComponent2 = pair.component2();
                            String str2 = str;
                            ArrayList arrayList = new ArrayList();
                            for (T t : listComponent1) {
                                if (!Intrinsics.areEqual(((Meal) t).getAuthorId(), str2)) {
                                    arrayList.add(t);
                                }
                            }
                            ArrayList arrayList2 = arrayList;
                            if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
                                i = 0;
                            } else {
                                i = 0;
                                Iterator<T> it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    if ((!setComponent2.contains(((Meal) it.next()).getId())) && (i = i + 1) < 0) {
                                        CollectionsKt.throwCountOverflow();
                                    }
                                }
                            }
                            int i2 = i;
                            feedViewModel.pendingNotifier.onPendingCountUpdated(i2);
                            MutableStateFlow mutableStateFlow = feedViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                                feedUiState = (FeedUiState) value;
                            } while (!mutableStateFlow.compareAndSet(value, feedUiState.copy((191 & 1) != 0 ? feedUiState.allMeals : listComponent1, (191 & 2) != 0 ? feedUiState.evaluatedMealIds : setComponent2, (191 & 4) != 0 ? feedUiState.pendingCount : i2, (191 & 8) != 0 ? feedUiState.currentUserId : null, (191 & 16) != 0 ? feedUiState.isLoading : false, (191 & 32) != 0 ? feedUiState.error : null, (191 & 64) != 0 ? feedUiState.deletingMealId : null, (191 & 128) != 0 ? feedUiState.displayedCount : 0)));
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
    public FeedViewModel(MealRepository mealRepository, EvaluationRepository evaluationRepository, UserRepository userRepository, PendingEvaluationNotifier pendingNotifier) {
        Intrinsics.checkNotNullParameter(mealRepository, "mealRepository");
        Intrinsics.checkNotNullParameter(evaluationRepository, "evaluationRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(pendingNotifier, "pendingNotifier");
        this.mealRepository = mealRepository;
        this.evaluationRepository = evaluationRepository;
        this.userRepository = userRepository;
        this.pendingNotifier = pendingNotifier;
        this._uiState = StateFlowKt.MutableStateFlow(new FeedUiState(null, null, 0, null, false, null, null, 0, 255, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        String currentUserId = this.userRepository.getCurrentUserId();
        currentUserId = currentUserId == null ? "" : currentUserId;
        MutableStateFlow<FeedUiState> mutableStateFlow = this._uiState;
        while (true) {
            FeedUiState value = mutableStateFlow.getValue();
            FeedUiState feedUiState = value;
            MutableStateFlow<FeedUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, feedUiState.copy((191 & 1) != 0 ? feedUiState.allMeals : null, (191 & 2) != 0 ? feedUiState.evaluatedMealIds : null, (191 & 4) != 0 ? feedUiState.pendingCount : 0, (191 & 8) != 0 ? feedUiState.currentUserId : currentUserId, (191 & 16) != 0 ? feedUiState.isLoading : false, (191 & 32) != 0 ? feedUiState.error : null, (191 & 64) != 0 ? feedUiState.deletingMealId : null, (191 & 128) != 0 ? feedUiState.displayedCount : 0))) {
                loadFeed(currentUserId);
                return;
            }
            mutableStateFlow = mutableStateFlow2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void deleteMeal$default(FeedViewModel feedViewModel, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.foodrankchallenge.ui.screens.feed.FeedViewModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        feedViewModel.deleteMeal(str, function0);
    }

    private final void loadFeed(String currentUserId) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(currentUserId, null), 3, null);
    }

    public final void deleteMeal(String mealId, Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(mealId, "mealId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(mealId, onSuccess, null), 3, null);
    }

    public final StateFlow<FeedUiState> getUiState() {
        return this.uiState;
    }

    public final void loadMore() {
        FeedUiState value;
        FeedUiState feedUiState;
        MutableStateFlow<FeedUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            feedUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, feedUiState.copy((191 & 1) != 0 ? feedUiState.allMeals : null, (191 & 2) != 0 ? feedUiState.evaluatedMealIds : null, (191 & 4) != 0 ? feedUiState.pendingCount : 0, (191 & 8) != 0 ? feedUiState.currentUserId : null, (191 & 16) != 0 ? feedUiState.isLoading : false, (191 & 32) != 0 ? feedUiState.error : null, (191 & 64) != 0 ? feedUiState.deletingMealId : null, (191 & 128) != 0 ? feedUiState.displayedCount : feedUiState.getDisplayedCount() + 5)));
    }
}
