package com.foodrankchallenge.ui.screens.digestive;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.model.BowelMovementRecord;
import com.foodrankchallenge.domain.model.DigestiveSymptomRecord;
import com.foodrankchallenge.domain.model.DigestiveSymptomType;
import com.foodrankchallenge.domain.model.GasRecord;
import com.foodrankchallenge.domain.repository.DigestiveRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DigestiveStatsViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/foodrankchallenge/ui/screens/digestive/DigestiveStatsViewModel;", "Landroidx/lifecycle/ViewModel;", "digestiveRepository", "Lcom/foodrankchallenge/domain/repository/DigestiveRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/DigestiveRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/digestive/DigestiveStatsUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_periodDays", "", "dateFormat", "Ljava/text/SimpleDateFormat;", "userId", "", "onPeriodChange", "", "days", "cutoffDate", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigestiveStatsViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<Integer> _periodDays;
    private final MutableStateFlow<DigestiveStatsUiState> _uiState;
    private final SimpleDateFormat dateFormat;
    private final DigestiveRepository digestiveRepository;
    private final StateFlow<DigestiveStatsUiState> uiState;
    private final String userId;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: DigestiveStatsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.digestive.DigestiveStatsViewModel$1", f = "DigestiveStatsViewModel.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsViewModel$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DigestiveStatsViewModel.kt */
        @Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\t\u001a\u00020\nH\n"}, d2 = {"<anonymous>", "Lcom/foodrankchallenge/ui/screens/digestive/DigestiveStatsUiState;", "symptoms", "", "Lcom/foodrankchallenge/domain/model/DigestiveSymptomRecord;", "bowel", "Lcom/foodrankchallenge/domain/model/BowelMovementRecord;", "gas", "Lcom/foodrankchallenge/domain/model/GasRecord;", "days", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.foodrankchallenge.ui.screens.digestive.DigestiveStatsViewModel$1$1", f = "DigestiveStatsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01661 extends SuspendLambda implements Function5<List<? extends DigestiveSymptomRecord>, List<? extends BowelMovementRecord>, List<? extends GasRecord>, Integer, Continuation<? super DigestiveStatsUiState>, Object> {
            /* synthetic */ int I$0;
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            /* synthetic */ Object L$2;
            int label;
            final /* synthetic */ DigestiveStatsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01661(DigestiveStatsViewModel digestiveStatsViewModel, Continuation<? super C01661> continuation) {
                super(5, continuation);
                this.this$0 = digestiveStatsViewModel;
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Object invoke(List<? extends DigestiveSymptomRecord> list, List<? extends BowelMovementRecord> list2, List<? extends GasRecord> list3, Integer num, Continuation<? super DigestiveStatsUiState> continuation) {
                return invoke((List<DigestiveSymptomRecord>) list, (List<BowelMovementRecord>) list2, (List<GasRecord>) list3, num.intValue(), continuation);
            }

            public final Object invoke(List<DigestiveSymptomRecord> list, List<BowelMovementRecord> list2, List<GasRecord> list3, int i, Continuation<? super DigestiveStatsUiState> continuation) {
                C01661 c01661 = new C01661(this.this$0, continuation);
                c01661.L$0 = list;
                c01661.L$1 = list2;
                c01661.L$2 = list3;
                c01661.I$0 = i;
                return c01661.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object next;
                int i;
                float fAverageOfInt;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Object obj2 = obj;
                        List list = (List) this.L$0;
                        List list2 = (List) this.L$1;
                        List list3 = (List) this.L$2;
                        int i2 = this.I$0;
                        String strCutoffDate = this.this$0.cutoffDate(i2);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : list2) {
                            if (((BowelMovementRecord) obj3).getDate().compareTo(strCutoffDate) >= 0) {
                                arrayList.add(obj3);
                            }
                        }
                        ArrayList arrayList2 = arrayList;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj4 : list) {
                            if (((DigestiveSymptomRecord) obj4).getDate().compareTo(strCutoffDate) >= 0) {
                                arrayList3.add(obj4);
                            }
                        }
                        ArrayList arrayList4 = arrayList3;
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj5 : list3) {
                            if (((GasRecord) obj5).getDate().compareTo(strCutoffDate) >= 0) {
                                arrayList5.add(obj5);
                            }
                        }
                        ArrayList arrayList6 = arrayList5;
                        ArrayList arrayList7 = arrayList2;
                        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
                        Iterator it = arrayList7.iterator();
                        while (it.hasNext()) {
                            arrayList8.add(((BowelMovementRecord) it.next()).getDate());
                        }
                        int iCoerceAtLeast = RangesKt.coerceAtLeast(CollectionsKt.distinct(arrayList8).size(), 1);
                        ArrayList arrayList9 = arrayList6;
                        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
                        Iterator it2 = arrayList9.iterator();
                        while (it2.hasNext()) {
                            arrayList10.add(((GasRecord) it2.next()).getDate());
                        }
                        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(CollectionsKt.distinct(arrayList10).size(), 1);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj6 : arrayList2) {
                            Integer numBoxInt = Boxing.boxInt(((BowelMovementRecord) obj6).getBristolType());
                            Object obj7 = linkedHashMap.get(numBoxInt);
                            if (obj7 == null) {
                                ArrayList arrayList11 = new ArrayList();
                                linkedHashMap.put(numBoxInt, arrayList11);
                                obj7 = arrayList11;
                            }
                            ((List) obj7).add(obj6);
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                        for (Object obj8 : linkedHashMap.entrySet()) {
                            linkedHashMap2.put(((Map.Entry) obj8).getKey(), Boxing.boxInt(((List) ((Map.Entry) obj8).getValue()).size()));
                        }
                        Iterator it3 = linkedHashMap2.entrySet().iterator();
                        if (it3.hasNext()) {
                            next = it3.next();
                            if (it3.hasNext()) {
                                int iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                                do {
                                    Object next2 = it3.next();
                                    int iIntValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                                    if (iIntValue < iIntValue2) {
                                        next = next2;
                                        iIntValue = iIntValue2;
                                    }
                                } while (it3.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        Map.Entry entry = (Map.Entry) next;
                        Integer num = entry != null ? (Integer) entry.getKey() : null;
                        ArrayList arrayList12 = new ArrayList();
                        Iterator it4 = arrayList4.iterator();
                        while (it4.hasNext()) {
                            CollectionsKt.addAll(arrayList12, ((DigestiveSymptomRecord) it4.next()).getSymptoms());
                        }
                        ArrayList arrayList13 = arrayList12;
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        for (Object obj9 : arrayList13) {
                            DigestiveSymptomType digestiveSymptomType = (DigestiveSymptomType) obj9;
                            Object obj10 = linkedHashMap3.get(digestiveSymptomType);
                            if (obj10 == null) {
                                ArrayList arrayList14 = new ArrayList();
                                linkedHashMap3.put(digestiveSymptomType, arrayList14);
                                obj10 = arrayList14;
                            }
                            ((List) obj10).add(obj9);
                            obj2 = obj2;
                        }
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap3.size()));
                        for (Object obj11 : linkedHashMap3.entrySet()) {
                            linkedHashMap4.put(((Map.Entry) obj11).getKey(), Boxing.boxInt(((List) ((Map.Entry) obj11).getValue()).size()));
                        }
                        List<Map.Entry> listTake = CollectionsKt.take(CollectionsKt.sortedWith(linkedHashMap4.entrySet(), new Comparator() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsViewModel$1$1$invokeSuspend$$inlined$sortedByDescending$1
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues((Integer) ((Map.Entry) t2).getValue(), (Integer) ((Map.Entry) t).getValue());
                            }
                        }), 5);
                        ArrayList arrayList15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
                        for (Map.Entry entry2 : listTake) {
                            arrayList15.add(TuplesKt.to(entry2.getKey(), entry2.getValue()));
                        }
                        ArrayList arrayList16 = arrayList15;
                        ArrayList arrayList17 = new ArrayList();
                        Iterator it5 = arrayList4.iterator();
                        while (it5.hasNext()) {
                            CollectionsKt.addAll(arrayList17, ((DigestiveSymptomRecord) it5.next()).getIntensities().values());
                        }
                        ArrayList arrayList18 = arrayList17;
                        float fAverageOfInt2 = arrayList18.isEmpty() ? 0.0f : (float) CollectionsKt.averageOfInt(arrayList18);
                        float size = arrayList2.size() / iCoerceAtLeast;
                        ArrayList arrayList19 = arrayList2;
                        if ((arrayList19 instanceof Collection) && arrayList19.isEmpty()) {
                            i = 0;
                        } else {
                            int i3 = 0;
                            Iterator it6 = arrayList19.iterator();
                            while (it6.hasNext()) {
                                if (((BowelMovementRecord) it6.next()).getBlood() && (i3 = i3 + 1) < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                            i = i3;
                        }
                        int size2 = arrayList4.size();
                        float size3 = arrayList6.size() / iCoerceAtLeast2;
                        if (arrayList6.isEmpty()) {
                            fAverageOfInt = 0.0f;
                        } else {
                            ArrayList arrayList20 = arrayList6;
                            ArrayList arrayList21 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList20, 10));
                            Iterator it7 = arrayList20.iterator();
                            while (it7.hasNext()) {
                                arrayList21.add(Boxing.boxInt(((GasRecord) it7.next()).getIntensity()));
                            }
                            fAverageOfInt = (float) CollectionsKt.averageOfInt(arrayList21);
                        }
                        return new DigestiveStatsUiState(i2, size, num, linkedHashMap2, i, arrayList16, fAverageOfInt2, size2, size3, fAverageOfInt, false);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DigestiveStatsViewModel.this.new AnonymousClass1(continuation);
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
                    Flow flowCombine = FlowKt.combine(DigestiveStatsViewModel.this.digestiveRepository.getSymptomsFlow(DigestiveStatsViewModel.this.userId), DigestiveStatsViewModel.this.digestiveRepository.getBowelMovementsFlow(DigestiveStatsViewModel.this.userId), DigestiveStatsViewModel.this.digestiveRepository.getGasRecordsFlow(DigestiveStatsViewModel.this.userId), DigestiveStatsViewModel.this._periodDays, new C01661(DigestiveStatsViewModel.this, null));
                    final DigestiveStatsViewModel digestiveStatsViewModel = DigestiveStatsViewModel.this;
                    this.label = 1;
                    if (flowCombine.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestiveStatsViewModel.1.2
                        public final Object emit(DigestiveStatsUiState digestiveStatsUiState, Continuation<? super Unit> continuation) {
                            digestiveStatsViewModel._uiState.setValue(digestiveStatsUiState);
                            return Unit.INSTANCE;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((DigestiveStatsUiState) obj2, (Continuation<? super Unit>) continuation);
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
    public DigestiveStatsViewModel(DigestiveRepository digestiveRepository, UserRepository userRepository) {
        DigestiveStatsUiState value;
        DigestiveStatsUiState digestiveStatsUiState;
        Intrinsics.checkNotNullParameter(digestiveRepository, "digestiveRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.digestiveRepository = digestiveRepository;
        this.userRepository = userRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new DigestiveStatsUiState(0, 0.0f, null, null, 0, null, 0.0f, 0, 0.0f, 0.0f, false, 2047, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        this._periodDays = StateFlowKt.MutableStateFlow(30);
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String currentUserId = this.userRepository.getCurrentUserId();
        this.userId = currentUserId == null ? "" : currentUserId;
        if (this.userId.length() > 0) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
            return;
        }
        MutableStateFlow<DigestiveStatsUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            digestiveStatsUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, digestiveStatsUiState.copy((1023 & 1) != 0 ? digestiveStatsUiState.periodDays : 0, (1023 & 2) != 0 ? digestiveStatsUiState.avgBowelPerDay : 0.0f, (1023 & 4) != 0 ? digestiveStatsUiState.mostCommonBristol : null, (1023 & 8) != 0 ? digestiveStatsUiState.bristolDistribution : null, (1023 & 16) != 0 ? digestiveStatsUiState.bloodCount : 0, (1023 & 32) != 0 ? digestiveStatsUiState.topSymptoms : null, (1023 & 64) != 0 ? digestiveStatsUiState.avgSymptomIntensity : 0.0f, (1023 & 128) != 0 ? digestiveStatsUiState.totalSymptomEpisodes : 0, (1023 & 256) != 0 ? digestiveStatsUiState.avgGasPerDay : 0.0f, (1023 & 512) != 0 ? digestiveStatsUiState.avgGasIntensity : 0.0f, (1023 & 1024) != 0 ? digestiveStatsUiState.isLoading : false)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String cutoffDate(int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, -days);
        String str = this.dateFormat.format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final StateFlow<DigestiveStatsUiState> getUiState() {
        return this.uiState;
    }

    public final void onPeriodChange(int days) {
        this._periodDays.setValue(Integer.valueOf(days));
    }
}
