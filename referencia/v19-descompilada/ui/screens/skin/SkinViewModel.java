package com.foodrankchallenge.ui.screens.skin;

import android.content.Context;
import android.net.Uri;
import androidx.core.location.LocationRequestCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.model.Cream;
import com.foodrankchallenge.domain.model.PimpleMarker;
import com.foodrankchallenge.domain.model.PimpleType;
import com.foodrankchallenge.domain.model.SkinEntry;
import com.foodrankchallenge.domain.repository.SkinRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SkinViewModel.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u001e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014H\u0083@¢\u0006\u0002\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u000e\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020\u0019J\u0016\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'J\u000e\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u0014J\u000e\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020\u0019J\u0006\u0010/\u001a\u00020\u0019J\u0006\u00100\u001a\u00020\u0019J\u0006\u00101\u001a\u00020\u0019J\u000e\u00102\u001a\u00020\u00192\u0006\u00103\u001a\u000204J\u000e\u00105\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u0014J\u0006\u00107\u001a\u00020\u0019J\u0006\u00108\u001a\u00020\u0019J\u0006\u00109\u001a\u00020\u0019J\u000e\u0010:\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u0014J\u000e\u0010;\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u0014J\u000e\u0010=\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u0014J\u0006\u0010>\u001a\u00020\u0019J\u000e\u0010?\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/foodrankchallenge/ui/screens/skin/SkinViewModel;", "Landroidx/lifecycle/ViewModel;", "skinRepository", "Lcom/foodrankchallenge/domain/repository/SkinRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "context", "Landroid/content/Context;", "<init>", "(Lcom/foodrankchallenge/domain/repository/SkinRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;Landroid/content/Context;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/skin/SkinUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "dateFormat", "Ljava/text/SimpleDateFormat;", "userId", "", "facePhotoFile", "Ljava/io/File;", "uid", "goToPreviousDay", "", "goToNextDay", "loadForDate", "date", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadToday", "loadHistory", "loadCreams", "onFacePhotoSelected", "uri", "Landroid/net/Uri;", "removeFacePhoto", "onFaceTap", "x", "", "y", "onMarkerTap", "id", "onPendingTypeToggle", "type", "Lcom/foodrankchallenge/domain/model/PimpleType;", "confirmMarker", "cancelPendingMarker", "confirmDeleteMarker", "cancelDeleteMarker", "onSeverityChange", "s", "", "onNotesChange", "n", "saveTodayEntry", "onShowAddCream", "onDismissAddCream", "onNewCreamName", "onNewCreamTime", "t", "onNewCreamNotes", "addCream", "deleteCream", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SkinViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<SkinUiState> _uiState;
    private final Context context;
    private final SimpleDateFormat dateFormat;
    private final SkinRepository skinRepository;
    private final StateFlow<SkinUiState> uiState;
    private String userId;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.skin.SkinViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: SkinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.skin.SkinViewModel$2", f = "SkinViewModel.kt", i = {0}, l = {75}, m = "invokeSuspend", n = {"uid"}, s = {"L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $today;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$today = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SkinViewModel.this.new AnonymousClass2(this.$today, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            SkinViewModel skinViewModel;
            Object obj2;
            Object value;
            SkinUiState skinUiState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    SkinViewModel.this.userId = SkinViewModel.this.userRepository.getCurrentUserId();
                    str = SkinViewModel.this.userId;
                    if (str != null) {
                        skinViewModel = SkinViewModel.this;
                        String str2 = this.$today;
                        File fileFacePhotoFile = skinViewModel.facePhotoFile(str);
                        if (fileFacePhotoFile.exists()) {
                            MutableStateFlow mutableStateFlow = skinViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                                skinUiState = (SkinUiState) value;
                            } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : fileFacePhotoFile.getAbsolutePath(), (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
                        }
                        Intrinsics.checkNotNull(str2);
                        this.L$0 = skinViewModel;
                        this.L$1 = str;
                        this.label = 1;
                        if (skinViewModel.loadForDate(str, str2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = obj;
                        skinViewModel.loadHistory(str);
                        skinViewModel.loadCreams(str);
                    }
                    return Unit.INSTANCE;
                case 1:
                    obj2 = obj;
                    str = (String) this.L$1;
                    skinViewModel = (SkinViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj2);
                    skinViewModel.loadHistory(str);
                    skinViewModel.loadCreams(str);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.skin.SkinViewModel$addCream$1, reason: invalid class name */
    /* JADX INFO: compiled from: SkinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.skin.SkinViewModel$addCream$1", f = "SkinViewModel.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SkinUiState $s;
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, SkinUiState skinUiState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$uid = str;
            this.$s = skinUiState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SkinViewModel.this.new AnonymousClass1(this.$uid, this.$s, continuation);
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
                    String str = null;
                    String str2 = null;
                    this.label = 1;
                    if (SkinViewModel.this.skinRepository.mo7125saveCream0E7RQCE(this.$uid, new Cream(str, str2, StringsKt.trim((CharSequence) this.$s.getNewCreamName()).toString(), this.$s.getNewCreamTime(), StringsKt.trim((CharSequence) this.$s.getNewCreamNotes()).toString(), 3, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            SkinViewModel.this.onDismissAddCream();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.skin.SkinViewModel$deleteCream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.skin.SkinViewModel$deleteCream$1", f = "SkinViewModel.kt", i = {}, l = {230}, m = "invokeSuspend", n = {}, s = {})
    static final class C07961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07961(String str, String str2, Continuation<? super C07961> continuation) {
            super(2, continuation);
            this.$uid = str;
            this.$id = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SkinViewModel.this.new C07961(this.$uid, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07961) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (SkinViewModel.this.skinRepository.mo7123deleteCream0E7RQCE(this.$uid, this.$id, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.skin.SkinViewModel$goToNextDay$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.skin.SkinViewModel$goToNextDay$2", f = "SkinViewModel.kt", i = {}, l = {LocationRequestCompat.QUALITY_LOW_POWER}, m = "invokeSuspend", n = {}, s = {})
    static final class C07972 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $newDate;
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07972(String str, String str2, Continuation<? super C07972> continuation) {
            super(2, continuation);
            this.$uid = str;
            this.$newDate = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SkinViewModel.this.new C07972(this.$uid, this.$newDate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07972) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    SkinViewModel skinViewModel = SkinViewModel.this;
                    String str = this.$uid;
                    String str2 = this.$newDate;
                    Intrinsics.checkNotNull(str2);
                    this.label = 1;
                    if (skinViewModel.loadForDate(str, str2, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.skin.SkinViewModel$goToPreviousDay$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.skin.SkinViewModel$goToPreviousDay$2", f = "SkinViewModel.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    static final class C07982 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $newDate;
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07982(String str, String str2, Continuation<? super C07982> continuation) {
            super(2, continuation);
            this.$uid = str;
            this.$newDate = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SkinViewModel.this.new C07982(this.$uid, this.$newDate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07982) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    SkinViewModel skinViewModel = SkinViewModel.this;
                    String str = this.$uid;
                    String str2 = this.$newDate;
                    Intrinsics.checkNotNull(str2);
                    this.label = 1;
                    if (skinViewModel.loadForDate(str, str2, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.skin.SkinViewModel$loadCreams$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.skin.SkinViewModel$loadCreams$1", f = "SkinViewModel.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
    static final class C07991 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07991(String str, Continuation<? super C07991> continuation) {
            super(2, continuation);
            this.$uid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SkinViewModel.this.new C07991(this.$uid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07991) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Flow<List<Cream>> creams = SkinViewModel.this.skinRepository.getCreams(this.$uid);
                    final SkinViewModel skinViewModel = SkinViewModel.this;
                    this.label = 1;
                    if (creams.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.skin.SkinViewModel.loadCreams.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((List<Cream>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(List<Cream> list, Continuation<? super Unit> continuation) {
                            Object value;
                            SkinUiState skinUiState;
                            MutableStateFlow mutableStateFlow = skinViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                                skinUiState = (SkinUiState) value;
                            } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : list, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.skin.SkinViewModel$loadForDate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkinViewModel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.skin.SkinViewModel", f = "SkinViewModel.kt", i = {0}, l = {108}, m = "loadForDate", n = {"this"}, s = {"L$0"})
    static final class C08001 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08001(Continuation<? super C08001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SkinViewModel.this.loadForDate(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.skin.SkinViewModel$loadHistory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.skin.SkinViewModel$loadHistory$1", f = "SkinViewModel.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    static final class C08011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08011(String str, Continuation<? super C08011> continuation) {
            super(2, continuation);
            this.$uid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SkinViewModel.this.new C08011(this.$uid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08011) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Flow<List<SkinEntry>> skinHistory = SkinViewModel.this.skinRepository.getSkinHistory(this.$uid);
                    final SkinViewModel skinViewModel = SkinViewModel.this;
                    this.label = 1;
                    if (skinHistory.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.skin.SkinViewModel.loadHistory.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((List<SkinEntry>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(List<SkinEntry> list, Continuation<? super Unit> continuation) {
                            Object value;
                            SkinUiState skinUiState;
                            MutableStateFlow mutableStateFlow = skinViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                                skinUiState = (SkinUiState) value;
                            } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : list, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.skin.SkinViewModel$onFacePhotoSelected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.skin.SkinViewModel$onFacePhotoSelected$1", f = "SkinViewModel.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
    static final class C08021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $uid;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.skin.SkinViewModel$onFacePhotoSelected$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SkinViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.foodrankchallenge.ui.screens.skin.SkinViewModel$onFacePhotoSelected$1$1", f = "SkinViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $uid;
            final /* synthetic */ Uri $uri;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SkinViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01791(SkinViewModel skinViewModel, String str, Uri uri, Continuation<? super C01791> continuation) {
                super(2, continuation);
                this.this$0 = skinViewModel;
                this.$uid = str;
                this.$uri = uri;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01791 c01791 = new C01791(this.this$0, this.$uid, this.$uri, continuation);
                c01791.L$0 = obj;
                return c01791;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM7787constructorimpl;
                Object value;
                SkinUiState skinUiState;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        SkinViewModel skinViewModel = this.this$0;
                        String str = this.$uid;
                        Uri uri = this.$uri;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            File fileFacePhotoFile = skinViewModel.facePhotoFile(str);
                            InputStream inputStreamOpenInputStream = skinViewModel.context.getContentResolver().openInputStream(uri);
                            if (inputStreamOpenInputStream != null) {
                                InputStream inputStream = inputStreamOpenInputStream;
                                try {
                                    InputStream inputStream2 = inputStream;
                                    FileOutputStream fileOutputStream = new FileOutputStream(fileFacePhotoFile);
                                    try {
                                        long jCopyTo$default = ByteStreamsKt.copyTo$default(inputStream2, fileOutputStream, 0, 2, null);
                                        CloseableKt.closeFinally(fileOutputStream, null);
                                        Boxing.boxLong(jCopyTo$default);
                                        CloseableKt.closeFinally(inputStream, null);
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            CloseableKt.closeFinally(fileOutputStream, th);
                                            throw th2;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        CloseableKt.closeFinally(inputStream, th3);
                                        throw th4;
                                    }
                                }
                            }
                            objM7787constructorimpl = Result.m7787constructorimpl(fileFacePhotoFile.getAbsolutePath());
                        } catch (Throwable th5) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM7787constructorimpl = Result.m7787constructorimpl(ResultKt.createFailure(th5));
                        }
                        SkinViewModel skinViewModel2 = this.this$0;
                        if (Result.m7794isSuccessimpl(objM7787constructorimpl)) {
                            String str2 = (String) objM7787constructorimpl;
                            MutableStateFlow mutableStateFlow = skinViewModel2._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                                skinUiState = (SkinUiState) value;
                            } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : str2, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08021(String str, Uri uri, Continuation<? super C08021> continuation) {
            super(2, continuation);
            this.$uid = str;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SkinViewModel.this.new C08021(this.$uid, this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08021) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new C01791(SkinViewModel.this, this.$uid, this.$uri, null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.skin.SkinViewModel$removeFacePhoto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.skin.SkinViewModel$removeFacePhoto$1", f = "SkinViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08031(String str, Continuation<? super C08031> continuation) {
            super(2, continuation);
            this.$uid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SkinViewModel.this.new C08031(this.$uid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            SkinUiState skinUiState;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    SkinViewModel.this.facePhotoFile(this.$uid).delete();
                    MutableStateFlow mutableStateFlow = SkinViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                        skinUiState = (SkinUiState) value;
                    } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.skin.SkinViewModel$saveTodayEntry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.skin.SkinViewModel$saveTodayEntry$1", f = "SkinViewModel.kt", i = {}, l = {202}, m = "invokeSuspend", n = {}, s = {})
    static final class C08041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $date;
        final /* synthetic */ SkinUiState $s;
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08041(String str, String str2, SkinUiState skinUiState, Continuation<? super C08041> continuation) {
            super(2, continuation);
            this.$uid = str;
            this.$date = str2;
            this.$s = skinUiState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SkinViewModel.this.new C08041(this.$uid, this.$date, this.$s, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            SkinUiState skinUiState;
            Object objM7796unboximpl;
            Object value2;
            SkinUiState skinUiState2;
            Object value3;
            SkinUiState skinUiState3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = SkinViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                        skinUiState = (SkinUiState) value;
                    } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : true, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
                    this.label = 1;
                    Object objMo7126saveSkinEntry0E7RQCE = SkinViewModel.this.skinRepository.mo7126saveSkinEntry0E7RQCE(this.$uid, new SkinEntry(this.$date, this.$uid, this.$date, this.$s.getSeverity(), this.$s.getNotes(), this.$s.getMarkers(), null, 64, null), this);
                    if (objMo7126saveSkinEntry0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM7796unboximpl = objMo7126saveSkinEntry0E7RQCE;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            SkinViewModel skinViewModel = SkinViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                MutableStateFlow mutableStateFlow2 = skinViewModel._uiState;
                do {
                    value3 = mutableStateFlow2.getValue();
                    skinUiState3 = (SkinUiState) value3;
                } while (!mutableStateFlow2.compareAndSet(value3, skinUiState3.copy((2031615 & 1) != 0 ? skinUiState3.today : null, (2031615 & 2) != 0 ? skinUiState3.selectedDate : null, (2031615 & 4) != 0 ? skinUiState3.isToday : false, (2031615 & 8) != 0 ? skinUiState3.severity : 0, (2031615 & 16) != 0 ? skinUiState3.notes : null, (2031615 & 32) != 0 ? skinUiState3.markers : null, (2031615 & 64) != 0 ? skinUiState3.history : null, (2031615 & 128) != 0 ? skinUiState3.creams : null, (2031615 & 256) != 0 ? skinUiState3.isSaving : false, (2031615 & 512) != 0 ? skinUiState3.savedToday : true, (2031615 & 1024) != 0 ? skinUiState3.error : null, (2031615 & 2048) != 0 ? skinUiState3.pendingX : null, (2031615 & 4096) != 0 ? skinUiState3.pendingY : null, (2031615 & 8192) != 0 ? skinUiState3.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState3.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState3.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState3.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState3.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState3.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState3.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState3.newCreamNotes : null)));
            }
            SkinViewModel skinViewModel2 = SkinViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow3 = skinViewModel2._uiState;
                do {
                    value2 = mutableStateFlow3.getValue();
                    skinUiState2 = (SkinUiState) value2;
                } while (!mutableStateFlow3.compareAndSet(value2, skinUiState2.copy((2031615 & 1) != 0 ? skinUiState2.today : null, (2031615 & 2) != 0 ? skinUiState2.selectedDate : null, (2031615 & 4) != 0 ? skinUiState2.isToday : false, (2031615 & 8) != 0 ? skinUiState2.severity : 0, (2031615 & 16) != 0 ? skinUiState2.notes : null, (2031615 & 32) != 0 ? skinUiState2.markers : null, (2031615 & 64) != 0 ? skinUiState2.history : null, (2031615 & 128) != 0 ? skinUiState2.creams : null, (2031615 & 256) != 0 ? skinUiState2.isSaving : false, (2031615 & 512) != 0 ? skinUiState2.savedToday : false, (2031615 & 1024) != 0 ? skinUiState2.error : thM7790exceptionOrNullimpl.getMessage(), (2031615 & 2048) != 0 ? skinUiState2.pendingX : null, (2031615 & 4096) != 0 ? skinUiState2.pendingY : null, (2031615 & 8192) != 0 ? skinUiState2.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState2.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState2.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState2.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState2.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState2.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState2.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState2.newCreamNotes : null)));
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public SkinViewModel(SkinRepository skinRepository, UserRepository userRepository, @ApplicationContext Context context) {
        SkinUiState value;
        SkinUiState skinUiState;
        Intrinsics.checkNotNullParameter(skinRepository, "skinRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(context, "context");
        this.skinRepository = skinRepository;
        this.userRepository = userRepository;
        this.context = context;
        this._uiState = StateFlowKt.MutableStateFlow(new SkinUiState(null, null, false, 0, null, null, null, null, false, false, null, null, null, null, false, null, null, false, null, null, null, 2097151, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String str = this.dateFormat.format(new Date());
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            skinUiState = value;
            Intrinsics.checkNotNull(str);
        } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : str, (2031615 & 2) != 0 ? skinUiState.selectedDate : str, (2031615 & 4) != 0 ? skinUiState.isToday : true, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(str, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File facePhotoFile(String uid) {
        return new File(this.context.getFilesDir(), "face_map_" + uid + ".jpg");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadCreams(String uid) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07991(uid, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object loadForDate(String str, String str2, Continuation<? super Unit> continuation) {
        C08001 c08001;
        SkinViewModel skinViewModel;
        Object objM7796unboximpl;
        SkinUiState value;
        SkinUiState skinUiState;
        SkinUiState value2;
        SkinUiState skinUiState2;
        if (continuation instanceof C08001) {
            c08001 = (C08001) continuation;
            if ((c08001.label & Integer.MIN_VALUE) != 0) {
                c08001.label -= Integer.MIN_VALUE;
            } else {
                c08001 = new C08001(continuation);
            }
        } else {
            c08001 = new C08001(continuation);
        }
        Object obj = c08001.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08001.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                SkinRepository skinRepository = this.skinRepository;
                c08001.L$0 = this;
                c08001.label = 1;
                Object objMo7124getTodaySkin0E7RQCE = skinRepository.mo7124getTodaySkin0E7RQCE(str, str2, c08001);
                if (objMo7124getTodaySkin0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
                skinViewModel = this;
                objM7796unboximpl = objMo7124getTodaySkin0E7RQCE;
                break;
            case 1:
                skinViewModel = (SkinViewModel) c08001.L$0;
                ResultKt.throwOnFailure(obj);
                objM7796unboximpl = ((Result) obj).getValue();
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
            SkinEntry skinEntry = (SkinEntry) objM7796unboximpl;
            if (skinEntry != null) {
                MutableStateFlow<SkinUiState> mutableStateFlow = skinViewModel._uiState;
                do {
                    value2 = mutableStateFlow.getValue();
                    skinUiState2 = value2;
                } while (!mutableStateFlow.compareAndSet(value2, skinUiState2.copy((2031615 & 1) != 0 ? skinUiState2.today : null, (2031615 & 2) != 0 ? skinUiState2.selectedDate : null, (2031615 & 4) != 0 ? skinUiState2.isToday : false, (2031615 & 8) != 0 ? skinUiState2.severity : skinEntry.getSeverity(), (2031615 & 16) != 0 ? skinUiState2.notes : skinEntry.getNotes(), (2031615 & 32) != 0 ? skinUiState2.markers : skinEntry.getMarkers(), (2031615 & 64) != 0 ? skinUiState2.history : null, (2031615 & 128) != 0 ? skinUiState2.creams : null, (2031615 & 256) != 0 ? skinUiState2.isSaving : false, (2031615 & 512) != 0 ? skinUiState2.savedToday : true, (2031615 & 1024) != 0 ? skinUiState2.error : null, (2031615 & 2048) != 0 ? skinUiState2.pendingX : null, (2031615 & 4096) != 0 ? skinUiState2.pendingY : null, (2031615 & 8192) != 0 ? skinUiState2.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState2.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState2.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState2.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState2.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState2.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState2.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState2.newCreamNotes : null)));
            } else {
                MutableStateFlow<SkinUiState> mutableStateFlow2 = skinViewModel._uiState;
                do {
                    value = mutableStateFlow2.getValue();
                    skinUiState = value;
                } while (!mutableStateFlow2.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 1, (2031615 & 16) != 0 ? skinUiState.notes : "", (2031615 & 32) != 0 ? skinUiState.markers : CollectionsKt.emptyList(), (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadHistory(String uid) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08011(uid, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated(message = "Use loadForDate", replaceWith = @ReplaceWith(expression = "loadForDate(uid, date)", imports = {}))
    public final Object loadToday(String str, String str2, Continuation<? super Unit> continuation) {
        Object objLoadForDate = loadForDate(str, str2, continuation);
        return objLoadForDate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLoadForDate : Unit.INSTANCE;
    }

    public final void addCream() {
        String str = this.userId;
        if (str == null) {
            return;
        }
        SkinUiState value = this._uiState.getValue();
        if (StringsKt.isBlank(value.getNewCreamName())) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(str, value, null), 3, null);
    }

    public final void cancelDeleteMarker() {
        SkinUiState value;
        SkinUiState skinUiState;
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            skinUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
    }

    public final void cancelPendingMarker() {
        SkinUiState value;
        SkinUiState skinUiState;
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            skinUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
    }

    public final void confirmDeleteMarker() {
        SkinUiState value;
        SkinUiState skinUiState;
        ArrayList arrayList;
        String markerToDelete = this._uiState.getValue().getMarkerToDelete();
        if (markerToDelete == null) {
            return;
        }
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            skinUiState = value;
            List<PimpleMarker> markers = skinUiState.getMarkers();
            arrayList = new ArrayList();
            for (Object obj : markers) {
                if (!Intrinsics.areEqual(((PimpleMarker) obj).getId(), markerToDelete)) {
                    arrayList.add(obj);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : arrayList, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
    }

    public final void confirmMarker() {
        SkinUiState value;
        SkinUiState skinUiState;
        SkinUiState value2 = this._uiState.getValue();
        Float pendingX = value2.getPendingX();
        if (pendingX != null) {
            float fFloatValue = pendingX.floatValue();
            Float pendingY = value2.getPendingY();
            if (pendingY != null) {
                float fFloatValue2 = pendingY.floatValue();
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                PimpleMarker pimpleMarker = new PimpleMarker(string, fFloatValue, fFloatValue2, value2.getPendingTypes());
                MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                    skinUiState = value;
                } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : CollectionsKt.plus((Collection<? extends PimpleMarker>) skinUiState.getMarkers(), pimpleMarker), (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : CollectionsKt.listOf(PimpleType.SMALL), (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
            }
        }
    }

    public final void deleteCream(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        String str = this.userId;
        if (str == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07961(str, id, null), 3, null);
    }

    public final StateFlow<SkinUiState> getUiState() {
        return this.uiState;
    }

    public final void goToNextDay() {
        String today = this._uiState.getValue().getToday();
        String selectedDate = this._uiState.getValue().getSelectedDate();
        if (selectedDate.compareTo(today) >= 0) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        Date date = this.dateFormat.parse(selectedDate);
        if (date == null) {
            return;
        }
        calendar.setTime(date);
        calendar.add(6, 1);
        String str = this.dateFormat.format(calendar.getTime());
        String str2 = this.userId;
        if (str2 == null) {
            return;
        }
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        while (true) {
            SkinUiState value = mutableStateFlow.getValue();
            SkinUiState skinUiState = value;
            Intrinsics.checkNotNull(str);
            String str3 = today;
            MutableStateFlow<SkinUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : str, (2031615 & 4) != 0 ? skinUiState.isToday : Intrinsics.areEqual(str, today), (2031615 & 8) != 0 ? skinUiState.severity : 1, (2031615 & 16) != 0 ? skinUiState.notes : "", (2031615 & 32) != 0 ? skinUiState.markers : CollectionsKt.emptyList(), (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null))) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07972(str2, str, null), 3, null);
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
                today = str3;
            }
        }
    }

    public final void goToPreviousDay() {
        Calendar calendar = Calendar.getInstance();
        Date date = this.dateFormat.parse(this._uiState.getValue().getSelectedDate());
        if (date == null) {
            return;
        }
        calendar.setTime(date);
        calendar.add(6, -1);
        String str = this.dateFormat.format(calendar.getTime());
        String str2 = this.userId;
        if (str2 == null) {
            return;
        }
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        while (true) {
            SkinUiState value = mutableStateFlow.getValue();
            SkinUiState skinUiState = value;
            Intrinsics.checkNotNull(str);
            Calendar calendar2 = calendar;
            MutableStateFlow<SkinUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : str, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 1, (2031615 & 16) != 0 ? skinUiState.notes : "", (2031615 & 32) != 0 ? skinUiState.markers : CollectionsKt.emptyList(), (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null))) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07982(str2, str, null), 3, null);
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
                calendar = calendar2;
            }
        }
    }

    public final void onDismissAddCream() {
        SkinUiState value;
        SkinUiState skinUiState;
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            skinUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : "", (2031615 & 524288) != 0 ? skinUiState.newCreamTime : "both", (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : "")));
    }

    public final void onFacePhotoSelected(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String str = this.userId;
        if (str == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08021(str, uri, null), 3, null);
    }

    public final void onFaceTap(float x, float y) {
        SkinUiState value;
        SkinUiState skinUiState;
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            skinUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : Float.valueOf(x), (2031615 & 4096) != 0 ? skinUiState.pendingY : Float.valueOf(y), (2031615 & 8192) != 0 ? skinUiState.pendingTypes : CollectionsKt.listOf(PimpleType.SMALL), (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : true, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
    }

    public final void onMarkerTap(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        while (true) {
            SkinUiState value = mutableStateFlow.getValue();
            SkinUiState skinUiState = value;
            MutableStateFlow<SkinUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : id, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onNewCreamName(String n) {
        Intrinsics.checkNotNullParameter(n, "n");
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        while (true) {
            SkinUiState value = mutableStateFlow.getValue();
            SkinUiState skinUiState = value;
            MutableStateFlow<SkinUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : n, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onNewCreamNotes(String n) {
        Intrinsics.checkNotNullParameter(n, "n");
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        while (true) {
            SkinUiState value = mutableStateFlow.getValue();
            SkinUiState skinUiState = value;
            MutableStateFlow<SkinUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : n))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onNewCreamTime(String t) {
        Intrinsics.checkNotNullParameter(t, "t");
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        while (true) {
            SkinUiState value = mutableStateFlow.getValue();
            SkinUiState skinUiState = value;
            MutableStateFlow<SkinUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : t, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onNotesChange(String n) {
        Intrinsics.checkNotNullParameter(n, "n");
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        while (true) {
            SkinUiState value = mutableStateFlow.getValue();
            SkinUiState skinUiState = value;
            MutableStateFlow<SkinUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : n, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onPendingTypeToggle(PimpleType type) {
        SkinUiState value;
        SkinUiState skinUiState;
        List listMinus;
        Intrinsics.checkNotNullParameter(type, "type");
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            skinUiState = value;
            List<PimpleType> pendingTypes = skinUiState.getPendingTypes();
            listMinus = pendingTypes.contains(type) ? CollectionsKt.minus(pendingTypes, type) : CollectionsKt.plus((Collection<? extends PimpleType>) pendingTypes, type);
            if (listMinus.isEmpty()) {
                listMinus = CollectionsKt.listOf(type);
            }
        } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : listMinus, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
    }

    public final void onSeverityChange(int s) {
        SkinUiState value;
        SkinUiState skinUiState;
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            skinUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : RangesKt.coerceIn(s, 1, 5), (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : false, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
    }

    public final void onShowAddCream() {
        SkinUiState value;
        SkinUiState skinUiState;
        MutableStateFlow<SkinUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            skinUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, skinUiState.copy((2031615 & 1) != 0 ? skinUiState.today : null, (2031615 & 2) != 0 ? skinUiState.selectedDate : null, (2031615 & 4) != 0 ? skinUiState.isToday : false, (2031615 & 8) != 0 ? skinUiState.severity : 0, (2031615 & 16) != 0 ? skinUiState.notes : null, (2031615 & 32) != 0 ? skinUiState.markers : null, (2031615 & 64) != 0 ? skinUiState.history : null, (2031615 & 128) != 0 ? skinUiState.creams : null, (2031615 & 256) != 0 ? skinUiState.isSaving : false, (2031615 & 512) != 0 ? skinUiState.savedToday : false, (2031615 & 1024) != 0 ? skinUiState.error : null, (2031615 & 2048) != 0 ? skinUiState.pendingX : null, (2031615 & 4096) != 0 ? skinUiState.pendingY : null, (2031615 & 8192) != 0 ? skinUiState.pendingTypes : null, (2031615 & 16384) != 0 ? skinUiState.showTypeSelector : false, (2031615 & 32768) != 0 ? skinUiState.markerToDelete : null, (2031615 & 65536) != 0 ? skinUiState.facePhotoPath : null, (2031615 & 131072) != 0 ? skinUiState.showAddCream : true, (2031615 & 262144) != 0 ? skinUiState.newCreamName : null, (2031615 & 524288) != 0 ? skinUiState.newCreamTime : null, (2031615 & 1048576) != 0 ? skinUiState.newCreamNotes : null)));
    }

    public final void removeFacePhoto() {
        String str = this.userId;
        if (str == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C08031(str, null), 2, null);
    }

    public final void saveTodayEntry() {
        String str = this.userId;
        if (str == null) {
            return;
        }
        SkinUiState value = this._uiState.getValue();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08041(str, value.getSelectedDate(), value, null), 3, null);
    }
}
