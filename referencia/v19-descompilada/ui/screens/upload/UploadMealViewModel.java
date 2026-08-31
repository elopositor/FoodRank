package com.foodrankchallenge.ui.screens.upload;

import android.net.Uri;
import androidx.autofill.HintConstants;
import androidx.compose.ui.layout.LayoutKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.model.CustomFoodTag;
import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.domain.model.MealQuantity;
import com.foodrankchallenge.domain.model.MealType;
import com.foodrankchallenge.domain.model.User;
import com.foodrankchallenge.domain.repository.AiEvaluationRepository;
import com.foodrankchallenge.domain.repository.DigestiveRepository;
import com.foodrankchallenge.domain.repository.MealRepository;
import com.foodrankchallenge.domain.repository.ParameterRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: UploadMealViewModel.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010%J\u000e\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\"J\u000e\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\"J\u000e\u0010*\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\"J\u000e\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u001bJ\u0006\u00100\u001a\u00020\u0016J\u0006\u00101\u001a\u00020\u0016J\u000e\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\"J\u0006\u00104\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u00065"}, d2 = {"Lcom/foodrankchallenge/ui/screens/upload/UploadMealViewModel;", "Landroidx/lifecycle/ViewModel;", "mealRepository", "Lcom/foodrankchallenge/domain/repository/MealRepository;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "aiEvaluationRepository", "Lcom/foodrankchallenge/domain/repository/AiEvaluationRepository;", "parameterRepository", "Lcom/foodrankchallenge/domain/repository/ParameterRepository;", "digestiveRepository", "Lcom/foodrankchallenge/domain/repository/DigestiveRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/MealRepository;Lcom/foodrankchallenge/domain/repository/UserRepository;Lcom/foodrankchallenge/domain/repository/AiEvaluationRepository;Lcom/foodrankchallenge/domain/repository/ParameterRepository;Lcom/foodrankchallenge/domain/repository/DigestiveRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/upload/UploadUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "onPhotoAdded", "", "uri", "Landroid/net/Uri;", "onPhotoRemoved", "index", "", "onPhotoSelected", "onTypeSelected", "type", "Lcom/foodrankchallenge/domain/model/MealType;", "onCommentChanged", "comment", "", "onDateChanged", "date", "Ljava/util/Date;", "onTagToggle", "tagId", "onCustomTagAdd", HintConstants.AUTOFILL_HINT_NAME, "onCustomTagRemove", "onQuantityChanged", "quantity", "Lcom/foodrankchallenge/domain/model/MealQuantity;", "onSatietyChanged", "satiety", "onShowNewTagDialog", "onDismissNewTagDialog", "onEatingWithToggle", "userId", "uploadMeal", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UploadMealViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<UploadUiState> _uiState;
    private final AiEvaluationRepository aiEvaluationRepository;
    private final DigestiveRepository digestiveRepository;
    private final MealRepository mealRepository;
    private final ParameterRepository parameterRepository;
    private final StateFlow<UploadUiState> uiState;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.upload.UploadMealViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: UploadMealViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.upload.UploadMealViewModel$1", f = "UploadMealViewModel.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UploadMealViewModel.this.new AnonymousClass1(continuation);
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
                    String currentUserId = UploadMealViewModel.this.userRepository.getCurrentUserId();
                    if (currentUserId == null) {
                        return Unit.INSTANCE;
                    }
                    Flow<List<CustomFoodTag>> customTagsFlow = UploadMealViewModel.this.digestiveRepository.getCustomTagsFlow(currentUserId);
                    final UploadMealViewModel uploadMealViewModel = UploadMealViewModel.this;
                    this.label = 1;
                    if (customTagsFlow.collect(new FlowCollector() { // from class: com.foodrankchallenge.ui.screens.upload.UploadMealViewModel.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((List<CustomFoodTag>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(List<CustomFoodTag> list, Continuation<? super Unit> continuation) {
                            Object value;
                            UploadUiState uploadUiState;
                            MutableStateFlow mutableStateFlow = uploadMealViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                                uploadUiState = (UploadUiState) value;
                            } while (!mutableStateFlow.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState.selectedType : null, (30719 & 4) != 0 ? uploadUiState.comment : null, (30719 & 8) != 0 ? uploadUiState.customDate : null, (30719 & 16) != 0 ? uploadUiState.isLoading : false, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState.customTagNames : null, (30719 & 512) != 0 ? uploadUiState.quantity : null, (30719 & 1024) != 0 ? uploadUiState.satiety : 0, (30719 & 2048) != 0 ? uploadUiState.userCustomTags : list, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState.availableUsers : null)));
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.upload.UploadMealViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: UploadMealViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.upload.UploadMealViewModel$2", f = "UploadMealViewModel.kt", i = {0}, l = {75}, m = "invokeSuspend", n = {"userId"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UploadMealViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object objM7796unboximpl;
            Object value;
            UploadUiState uploadUiState;
            ArrayList arrayList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String currentUserId = UploadMealViewModel.this.userRepository.getCurrentUserId();
                    if (currentUserId == null) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = currentUserId;
                    this.label = 1;
                    Object objMo7132getAllUsersIoAF18A = UploadMealViewModel.this.userRepository.mo7132getAllUsersIoAF18A(this);
                    if (objMo7132getAllUsersIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = currentUserId;
                    objM7796unboximpl = objMo7132getAllUsersIoAF18A;
                    break;
                    break;
                case 1:
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM7796unboximpl = ((Result) obj).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            UploadMealViewModel uploadMealViewModel = UploadMealViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                List list = (List) objM7796unboximpl;
                MutableStateFlow mutableStateFlow = uploadMealViewModel._uiState;
                do {
                    value = mutableStateFlow.getValue();
                    uploadUiState = (UploadUiState) value;
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (!Intrinsics.areEqual(((User) obj2).getId(), str)) {
                            arrayList.add(obj2);
                        }
                    }
                } while (!mutableStateFlow.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState.selectedType : null, (30719 & 4) != 0 ? uploadUiState.comment : null, (30719 & 8) != 0 ? uploadUiState.customDate : null, (30719 & 16) != 0 ? uploadUiState.isLoading : false, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState.customTagNames : null, (30719 & 512) != 0 ? uploadUiState.quantity : null, (30719 & 1024) != 0 ? uploadUiState.satiety : 0, (30719 & 2048) != 0 ? uploadUiState.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState.availableUsers : arrayList)));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.upload.UploadMealViewModel$onCustomTagAdd$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UploadMealViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.upload.UploadMealViewModel$onCustomTagAdd$2", f = "UploadMealViewModel.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    static final class C08082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $trimmed;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08082(String str, Continuation<? super C08082> continuation) {
            super(2, continuation);
            this.$trimmed = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UploadMealViewModel.this.new C08082(this.$trimmed, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08082) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String currentUserId = UploadMealViewModel.this.userRepository.getCurrentUserId();
                    if (currentUserId == null) {
                        return Unit.INSTANCE;
                    }
                    DigestiveRepository digestiveRepository = UploadMealViewModel.this.digestiveRepository;
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    this.label = 1;
                    if (digestiveRepository.mo7091saveCustomTag0E7RQCE(currentUserId, new CustomFoodTag(string, currentUserId, this.$trimmed), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.upload.UploadMealViewModel$uploadMeal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UploadMealViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.upload.UploadMealViewModel$uploadMeal$1", f = "UploadMealViewModel.kt", i = {0, 0, 1, 1}, l = {156, 165}, m = "invokeSuspend", n = {"$this$launch", "userId", "$this$launch", "userId"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C08091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Uri> $photoUris;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C08091(List<? extends Uri> list, Continuation<? super C08091> continuation) {
            super(2, continuation);
            this.$photoUris = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08091 c08091 = UploadMealViewModel.this.new C08091(this.$photoUris, continuation);
            c08091.L$0 = obj;
            return c08091;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x00b5 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:22:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:23:0x00be  */
        /* JADX WARN: Code duplicated, block: B:27:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:33:0x0122 A[LOOP:3: B:31:0x011c->B:33:0x0122, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:36:0x016c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:37:0x016d  */
        /* JADX WARN: Code duplicated, block: B:40:0x017a  */
        /* JADX WARN: Code duplicated, block: B:44:0x01bc  */
        /* JADX WARN: Code duplicated, block: B:48:0x01f6  */
        /* JADX WARN: Code duplicated, block: B:51:0x020c  */
        /* JADX WARN: Code duplicated, block: B:61:0x00fe A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:63:0x00e2 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object value;
            UploadUiState uploadUiState;
            Object objFirstOrNull;
            CoroutineScope coroutineScope;
            String str;
            User user;
            String strTake;
            UploadUiState uploadUiState2;
            ArrayList arrayList;
            ArrayList arrayList2;
            Iterator it;
            Object objMo7114uploadMealeH_QyT8;
            String str2;
            CoroutineScope coroutineScope2;
            Object objM7796unboximpl;
            String name;
            UploadMealViewModel uploadMealViewModel;
            UploadMealViewModel uploadMealViewModel2;
            Throwable thM7790exceptionOrNullimpl;
            MutableStateFlow mutableStateFlow;
            Object value2;
            UploadUiState uploadUiState3;
            String message;
            Meal meal;
            MutableStateFlow mutableStateFlow2;
            Object value3;
            UploadUiState uploadUiState4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    obj2 = obj;
                    CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                    MutableStateFlow mutableStateFlow3 = UploadMealViewModel.this._uiState;
                    do {
                        value = mutableStateFlow3.getValue();
                        uploadUiState = (UploadUiState) value;
                    } while (!mutableStateFlow3.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState.selectedType : null, (30719 & 4) != 0 ? uploadUiState.comment : null, (30719 & 8) != 0 ? uploadUiState.customDate : null, (30719 & 16) != 0 ? uploadUiState.isLoading : true, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState.customTagNames : null, (30719 & 512) != 0 ? uploadUiState.quantity : null, (30719 & 1024) != 0 ? uploadUiState.satiety : 0, (30719 & 2048) != 0 ? uploadUiState.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState.availableUsers : null)));
                    String currentUserId = UploadMealViewModel.this.userRepository.getCurrentUserId();
                    this.L$0 = coroutineScope3;
                    this.L$1 = currentUserId;
                    this.label = 1;
                    objFirstOrNull = FlowKt.firstOrNull(UploadMealViewModel.this.userRepository.getCurrentUser(), this);
                    if (objFirstOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope = coroutineScope3;
                    str = currentUserId;
                    user = (User) objFirstOrNull;
                    if (user == null && (name = user.getName()) != null) {
                        strTake = name;
                    } else if (str != null) {
                        strTake = StringsKt.take(str, 6);
                    } else {
                        strTake = "Usuario";
                    }
                    uploadUiState2 = (UploadUiState) UploadMealViewModel.this._uiState.getValue();
                    List<User> availableUsers = uploadUiState2.getAvailableUsers();
                    arrayList = new ArrayList();
                    for (Object obj3 : availableUsers) {
                        if (uploadUiState2.getEatingWithUserIds().contains(((User) obj3).getId())) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList3 = arrayList;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                    it = arrayList3.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((User) it.next()).getName());
                    }
                    this.L$0 = coroutineScope;
                    this.L$1 = str;
                    this.label = 2;
                    objMo7114uploadMealeH_QyT8 = UploadMealViewModel.this.mealRepository.mo7114uploadMealeH_QyT8(this.$photoUris, uploadUiState2.getSelectedType(), StringsKt.trim((CharSequence) uploadUiState2.getComment()).toString(), strTake, uploadUiState2.getCustomDate(), uploadUiState2.getEatingWithUserIds(), arrayList2, this);
                    if (objMo7114uploadMealeH_QyT8 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = str;
                    coroutineScope2 = coroutineScope;
                    objM7796unboximpl = objMo7114uploadMealeH_QyT8;
                    uploadMealViewModel = UploadMealViewModel.this;
                    if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                        meal = (Meal) objM7796unboximpl;
                        mutableStateFlow2 = uploadMealViewModel._uiState;
                        do {
                            value3 = mutableStateFlow2.getValue();
                            uploadUiState4 = (UploadUiState) value3;
                        } while (!mutableStateFlow2.compareAndSet(value3, uploadUiState4.copy((30719 & 1) != 0 ? uploadUiState4.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState4.selectedType : null, (30719 & 4) != 0 ? uploadUiState4.comment : null, (30719 & 8) != 0 ? uploadUiState4.customDate : null, (30719 & 16) != 0 ? uploadUiState4.isLoading : false, (30719 & 32) != 0 ? uploadUiState4.success : true, (30719 & 64) != 0 ? uploadUiState4.error : null, (30719 & 128) != 0 ? uploadUiState4.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState4.customTagNames : null, (30719 & 512) != 0 ? uploadUiState4.quantity : null, (30719 & 1024) != 0 ? uploadUiState4.satiety : 0, (30719 & 2048) != 0 ? uploadUiState4.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState4.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState4.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState4.availableUsers : null)));
                        if (str2 != null) {
                            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new UploadMealViewModel$uploadMeal$1$2$2(uploadMealViewModel, str2, meal, (UploadUiState) uploadMealViewModel._uiState.getValue(), null), 3, null);
                        }
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new UploadMealViewModel$uploadMeal$1$2$3(uploadMealViewModel, meal, null), 3, null);
                    }
                    uploadMealViewModel2 = UploadMealViewModel.this;
                    thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                    if (thM7790exceptionOrNullimpl != null) {
                        mutableStateFlow = uploadMealViewModel2._uiState;
                        do {
                            value2 = mutableStateFlow.getValue();
                            uploadUiState3 = (UploadUiState) value2;
                            message = thM7790exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                message = "Comprueba tu conexion";
                            }
                        } while (!mutableStateFlow.compareAndSet(value2, uploadUiState3.copy((30719 & 1) != 0 ? uploadUiState3.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState3.selectedType : null, (30719 & 4) != 0 ? uploadUiState3.comment : null, (30719 & 8) != 0 ? uploadUiState3.customDate : null, (30719 & 16) != 0 ? uploadUiState3.isLoading : false, (30719 & 32) != 0 ? uploadUiState3.success : false, (30719 & 64) != 0 ? uploadUiState3.error : "Error al subir: " + message, (30719 & 128) != 0 ? uploadUiState3.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState3.customTagNames : null, (30719 & 512) != 0 ? uploadUiState3.quantity : null, (30719 & 1024) != 0 ? uploadUiState3.satiety : 0, (30719 & 2048) != 0 ? uploadUiState3.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState3.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState3.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState3.availableUsers : null)));
                    }
                    return Unit.INSTANCE;
                case 1:
                    obj2 = obj;
                    str = (String) this.L$1;
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj2);
                    objFirstOrNull = obj2;
                    user = (User) objFirstOrNull;
                    if (user == null) {
                        if (str != null) {
                            strTake = StringsKt.take(str, 6);
                        } else {
                            strTake = "Usuario";
                        }
                    } else if (str != null) {
                        strTake = StringsKt.take(str, 6);
                    } else {
                        strTake = "Usuario";
                    }
                    uploadUiState2 = (UploadUiState) UploadMealViewModel.this._uiState.getValue();
                    List<User> availableUsers2 = uploadUiState2.getAvailableUsers();
                    arrayList = new ArrayList();
                    while (r11.hasNext()) {
                        if (uploadUiState2.getEatingWithUserIds().contains(((User) obj3).getId())) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList4 = arrayList;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                    it = arrayList4.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((User) it.next()).getName());
                    }
                    this.L$0 = coroutineScope;
                    this.L$1 = str;
                    this.label = 2;
                    objMo7114uploadMealeH_QyT8 = UploadMealViewModel.this.mealRepository.mo7114uploadMealeH_QyT8(this.$photoUris, uploadUiState2.getSelectedType(), StringsKt.trim((CharSequence) uploadUiState2.getComment()).toString(), strTake, uploadUiState2.getCustomDate(), uploadUiState2.getEatingWithUserIds(), arrayList2, this);
                    if (objMo7114uploadMealeH_QyT8 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = str;
                    coroutineScope2 = coroutineScope;
                    objM7796unboximpl = objMo7114uploadMealeH_QyT8;
                    uploadMealViewModel = UploadMealViewModel.this;
                    if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                        meal = (Meal) objM7796unboximpl;
                        mutableStateFlow2 = uploadMealViewModel._uiState;
                        do {
                            value3 = mutableStateFlow2.getValue();
                            uploadUiState4 = (UploadUiState) value3;
                        } while (!mutableStateFlow2.compareAndSet(value3, uploadUiState4.copy((30719 & 1) != 0 ? uploadUiState4.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState4.selectedType : null, (30719 & 4) != 0 ? uploadUiState4.comment : null, (30719 & 8) != 0 ? uploadUiState4.customDate : null, (30719 & 16) != 0 ? uploadUiState4.isLoading : false, (30719 & 32) != 0 ? uploadUiState4.success : true, (30719 & 64) != 0 ? uploadUiState4.error : null, (30719 & 128) != 0 ? uploadUiState4.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState4.customTagNames : null, (30719 & 512) != 0 ? uploadUiState4.quantity : null, (30719 & 1024) != 0 ? uploadUiState4.satiety : 0, (30719 & 2048) != 0 ? uploadUiState4.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState4.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState4.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState4.availableUsers : null)));
                        if (str2 != null) {
                            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new UploadMealViewModel$uploadMeal$1$2$2(uploadMealViewModel, str2, meal, (UploadUiState) uploadMealViewModel._uiState.getValue(), null), 3, null);
                        }
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new UploadMealViewModel$uploadMeal$1$2$3(uploadMealViewModel, meal, null), 3, null);
                    }
                    uploadMealViewModel2 = UploadMealViewModel.this;
                    thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                    if (thM7790exceptionOrNullimpl != null) {
                        mutableStateFlow = uploadMealViewModel2._uiState;
                        do {
                            value2 = mutableStateFlow.getValue();
                            uploadUiState3 = (UploadUiState) value2;
                            message = thM7790exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                message = "Comprueba tu conexion";
                            }
                        } while (!mutableStateFlow.compareAndSet(value2, uploadUiState3.copy((30719 & 1) != 0 ? uploadUiState3.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState3.selectedType : null, (30719 & 4) != 0 ? uploadUiState3.comment : null, (30719 & 8) != 0 ? uploadUiState3.customDate : null, (30719 & 16) != 0 ? uploadUiState3.isLoading : false, (30719 & 32) != 0 ? uploadUiState3.success : false, (30719 & 64) != 0 ? uploadUiState3.error : "Error al subir: " + message, (30719 & 128) != 0 ? uploadUiState3.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState3.customTagNames : null, (30719 & 512) != 0 ? uploadUiState3.quantity : null, (30719 & 1024) != 0 ? uploadUiState3.satiety : 0, (30719 & 2048) != 0 ? uploadUiState3.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState3.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState3.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState3.availableUsers : null)));
                    }
                    return Unit.INSTANCE;
                case 2:
                    String str3 = (String) this.L$1;
                    CoroutineScope coroutineScope4 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    str2 = str3;
                    coroutineScope2 = coroutineScope4;
                    objM7796unboximpl = ((Result) obj).getValue();
                    uploadMealViewModel = UploadMealViewModel.this;
                    if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                        meal = (Meal) objM7796unboximpl;
                        mutableStateFlow2 = uploadMealViewModel._uiState;
                        do {
                            value3 = mutableStateFlow2.getValue();
                            uploadUiState4 = (UploadUiState) value3;
                        } while (!mutableStateFlow2.compareAndSet(value3, uploadUiState4.copy((30719 & 1) != 0 ? uploadUiState4.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState4.selectedType : null, (30719 & 4) != 0 ? uploadUiState4.comment : null, (30719 & 8) != 0 ? uploadUiState4.customDate : null, (30719 & 16) != 0 ? uploadUiState4.isLoading : false, (30719 & 32) != 0 ? uploadUiState4.success : true, (30719 & 64) != 0 ? uploadUiState4.error : null, (30719 & 128) != 0 ? uploadUiState4.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState4.customTagNames : null, (30719 & 512) != 0 ? uploadUiState4.quantity : null, (30719 & 1024) != 0 ? uploadUiState4.satiety : 0, (30719 & 2048) != 0 ? uploadUiState4.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState4.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState4.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState4.availableUsers : null)));
                        if (str2 != null) {
                            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new UploadMealViewModel$uploadMeal$1$2$2(uploadMealViewModel, str2, meal, (UploadUiState) uploadMealViewModel._uiState.getValue(), null), 3, null);
                        }
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new UploadMealViewModel$uploadMeal$1$2$3(uploadMealViewModel, meal, null), 3, null);
                    }
                    uploadMealViewModel2 = UploadMealViewModel.this;
                    thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
                    if (thM7790exceptionOrNullimpl != null) {
                        mutableStateFlow = uploadMealViewModel2._uiState;
                        do {
                            value2 = mutableStateFlow.getValue();
                            uploadUiState3 = (UploadUiState) value2;
                            message = thM7790exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                message = "Comprueba tu conexion";
                            }
                        } while (!mutableStateFlow.compareAndSet(value2, uploadUiState3.copy((30719 & 1) != 0 ? uploadUiState3.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState3.selectedType : null, (30719 & 4) != 0 ? uploadUiState3.comment : null, (30719 & 8) != 0 ? uploadUiState3.customDate : null, (30719 & 16) != 0 ? uploadUiState3.isLoading : false, (30719 & 32) != 0 ? uploadUiState3.success : false, (30719 & 64) != 0 ? uploadUiState3.error : "Error al subir: " + message, (30719 & 128) != 0 ? uploadUiState3.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState3.customTagNames : null, (30719 & 512) != 0 ? uploadUiState3.quantity : null, (30719 & 1024) != 0 ? uploadUiState3.satiety : 0, (30719 & 2048) != 0 ? uploadUiState3.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState3.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState3.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState3.availableUsers : null)));
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Inject
    public UploadMealViewModel(MealRepository mealRepository, UserRepository userRepository, AiEvaluationRepository aiEvaluationRepository, ParameterRepository parameterRepository, DigestiveRepository digestiveRepository) {
        Intrinsics.checkNotNullParameter(mealRepository, "mealRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(aiEvaluationRepository, "aiEvaluationRepository");
        Intrinsics.checkNotNullParameter(parameterRepository, "parameterRepository");
        Intrinsics.checkNotNullParameter(digestiveRepository, "digestiveRepository");
        this.mealRepository = mealRepository;
        this.userRepository = userRepository;
        this.aiEvaluationRepository = aiEvaluationRepository;
        this.parameterRepository = parameterRepository;
        this.digestiveRepository = digestiveRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new UploadUiState(null, null, null, null, false, false, null, null, null, null, 0, null, false, null, null, LayoutKt.LargeDimension, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(null), 3, null);
    }

    public final StateFlow<UploadUiState> getUiState() {
        return this.uiState;
    }

    public final void onCommentChanged(String comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        MutableStateFlow<UploadUiState> mutableStateFlow = this._uiState;
        while (true) {
            UploadUiState value = mutableStateFlow.getValue();
            UploadUiState uploadUiState = value;
            MutableStateFlow<UploadUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState.selectedType : null, (30719 & 4) != 0 ? uploadUiState.comment : comment, (30719 & 8) != 0 ? uploadUiState.customDate : null, (30719 & 16) != 0 ? uploadUiState.isLoading : false, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState.customTagNames : null, (30719 & 512) != 0 ? uploadUiState.quantity : null, (30719 & 1024) != 0 ? uploadUiState.satiety : 0, (30719 & 2048) != 0 ? uploadUiState.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState.availableUsers : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onCustomTagAdd(String name) {
        UploadUiState value;
        UploadUiState uploadUiState;
        Intrinsics.checkNotNullParameter(name, "name");
        String string = StringsKt.trim((CharSequence) name).toString();
        if (StringsKt.isBlank(string) || this._uiState.getValue().getCustomTagNames().contains(string)) {
            return;
        }
        MutableStateFlow<UploadUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            uploadUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState.selectedType : null, (30719 & 4) != 0 ? uploadUiState.comment : null, (30719 & 8) != 0 ? uploadUiState.customDate : null, (30719 & 16) != 0 ? uploadUiState.isLoading : false, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState.customTagNames : CollectionsKt.plus((Collection<? extends String>) uploadUiState.getCustomTagNames(), string), (30719 & 512) != 0 ? uploadUiState.quantity : null, (30719 & 1024) != 0 ? uploadUiState.satiety : 0, (30719 & 2048) != 0 ? uploadUiState.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState.availableUsers : null)));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08082(string, null), 3, null);
    }

    public final void onCustomTagRemove(String name) {
        UploadUiState value;
        UploadUiState uploadUiState;
        Intrinsics.checkNotNullParameter(name, "name");
        MutableStateFlow<UploadUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            uploadUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState.selectedType : null, (30719 & 4) != 0 ? uploadUiState.comment : null, (30719 & 8) != 0 ? uploadUiState.customDate : null, (30719 & 16) != 0 ? uploadUiState.isLoading : false, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState.customTagNames : CollectionsKt.minus(uploadUiState.getCustomTagNames(), name), (30719 & 512) != 0 ? uploadUiState.quantity : null, (30719 & 1024) != 0 ? uploadUiState.satiety : 0, (30719 & 2048) != 0 ? uploadUiState.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState.availableUsers : null)));
    }

    public final void onDateChanged(Date date) {
        UploadUiState value;
        UploadUiState uploadUiState;
        MutableStateFlow<UploadUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            uploadUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState.selectedType : null, (30719 & 4) != 0 ? uploadUiState.comment : null, (30719 & 8) != 0 ? uploadUiState.customDate : date, (30719 & 16) != 0 ? uploadUiState.isLoading : false, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState.customTagNames : null, (30719 & 512) != 0 ? uploadUiState.quantity : null, (30719 & 1024) != 0 ? uploadUiState.satiety : 0, (30719 & 2048) != 0 ? uploadUiState.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState.availableUsers : null)));
    }

    public final void onDismissNewTagDialog() {
        UploadUiState value;
        UploadUiState uploadUiState;
        MutableStateFlow<UploadUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            uploadUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState.selectedType : null, (30719 & 4) != 0 ? uploadUiState.comment : null, (30719 & 8) != 0 ? uploadUiState.customDate : null, (30719 & 16) != 0 ? uploadUiState.isLoading : false, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState.customTagNames : null, (30719 & 512) != 0 ? uploadUiState.quantity : null, (30719 & 1024) != 0 ? uploadUiState.satiety : 0, (30719 & 2048) != 0 ? uploadUiState.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState.availableUsers : null)));
    }

    public final void onEatingWithToggle(String userId) {
        UploadUiState value;
        UploadUiState uploadUiState;
        List<String> eatingWithUserIds;
        Intrinsics.checkNotNullParameter(userId, "userId");
        MutableStateFlow<UploadUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            uploadUiState = value;
            eatingWithUserIds = uploadUiState.getEatingWithUserIds();
        } while (!mutableStateFlow.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState.selectedType : null, (30719 & 4) != 0 ? uploadUiState.comment : null, (30719 & 8) != 0 ? uploadUiState.customDate : null, (30719 & 16) != 0 ? uploadUiState.isLoading : false, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState.customTagNames : null, (30719 & 512) != 0 ? uploadUiState.quantity : null, (30719 & 1024) != 0 ? uploadUiState.satiety : 0, (30719 & 2048) != 0 ? uploadUiState.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : eatingWithUserIds.contains(userId) ? CollectionsKt.minus(eatingWithUserIds, userId) : CollectionsKt.plus((Collection<? extends String>) eatingWithUserIds, userId), (30719 & 16384) != 0 ? uploadUiState.availableUsers : null)));
    }

    public final void onPhotoAdded(Uri uri) {
        UploadUiState value;
        UploadUiState uploadUiStateCopy;
        Intrinsics.checkNotNullParameter(uri, "uri");
        MutableStateFlow<UploadUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            uploadUiStateCopy = value;
            if (uploadUiStateCopy.getSelectedPhotoUris().size() < 4) {
                uploadUiStateCopy = uploadUiStateCopy.copy((30719 & 1) != 0 ? uploadUiStateCopy.selectedPhotoUris : CollectionsKt.plus((Collection<? extends Uri>) uploadUiStateCopy.getSelectedPhotoUris(), uri), (30719 & 2) != 0 ? uploadUiStateCopy.selectedType : null, (30719 & 4) != 0 ? uploadUiStateCopy.comment : null, (30719 & 8) != 0 ? uploadUiStateCopy.customDate : null, (30719 & 16) != 0 ? uploadUiStateCopy.isLoading : false, (30719 & 32) != 0 ? uploadUiStateCopy.success : false, (30719 & 64) != 0 ? uploadUiStateCopy.error : null, (30719 & 128) != 0 ? uploadUiStateCopy.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiStateCopy.customTagNames : null, (30719 & 512) != 0 ? uploadUiStateCopy.quantity : null, (30719 & 1024) != 0 ? uploadUiStateCopy.satiety : 0, (30719 & 2048) != 0 ? uploadUiStateCopy.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiStateCopy.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiStateCopy.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiStateCopy.availableUsers : null);
            }
        } while (!mutableStateFlow.compareAndSet(value, uploadUiStateCopy));
    }

    public final void onPhotoRemoved(int index) {
        UploadUiState value;
        UploadUiState uploadUiState;
        List mutableList;
        MutableStateFlow<UploadUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            uploadUiState = value;
            mutableList = CollectionsKt.toMutableList((Collection) uploadUiState.getSelectedPhotoUris());
            mutableList.remove(index);
        } while (!mutableStateFlow.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : mutableList, (30719 & 2) != 0 ? uploadUiState.selectedType : null, (30719 & 4) != 0 ? uploadUiState.comment : null, (30719 & 8) != 0 ? uploadUiState.customDate : null, (30719 & 16) != 0 ? uploadUiState.isLoading : false, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState.customTagNames : null, (30719 & 512) != 0 ? uploadUiState.quantity : null, (30719 & 1024) != 0 ? uploadUiState.satiety : 0, (30719 & 2048) != 0 ? uploadUiState.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState.availableUsers : null)));
    }

    public final void onPhotoSelected(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        onPhotoAdded(uri);
    }

    public final void onQuantityChanged(MealQuantity quantity) {
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        MutableStateFlow<UploadUiState> mutableStateFlow = this._uiState;
        while (true) {
            UploadUiState value = mutableStateFlow.getValue();
            UploadUiState uploadUiState = value;
            MutableStateFlow<UploadUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState.selectedType : null, (30719 & 4) != 0 ? uploadUiState.comment : null, (30719 & 8) != 0 ? uploadUiState.customDate : null, (30719 & 16) != 0 ? uploadUiState.isLoading : false, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState.customTagNames : null, (30719 & 512) != 0 ? uploadUiState.quantity : quantity, (30719 & 1024) != 0 ? uploadUiState.satiety : 0, (30719 & 2048) != 0 ? uploadUiState.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState.availableUsers : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onSatietyChanged(int satiety) {
        UploadUiState value;
        UploadUiState uploadUiState;
        MutableStateFlow<UploadUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            uploadUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState.selectedType : null, (30719 & 4) != 0 ? uploadUiState.comment : null, (30719 & 8) != 0 ? uploadUiState.customDate : null, (30719 & 16) != 0 ? uploadUiState.isLoading : false, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState.customTagNames : null, (30719 & 512) != 0 ? uploadUiState.quantity : null, (30719 & 1024) != 0 ? uploadUiState.satiety : RangesKt.coerceIn(satiety, 1, 10), (30719 & 2048) != 0 ? uploadUiState.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState.availableUsers : null)));
    }

    public final void onShowNewTagDialog() {
        UploadUiState value;
        UploadUiState uploadUiState;
        MutableStateFlow<UploadUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            uploadUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState.selectedType : null, (30719 & 4) != 0 ? uploadUiState.comment : null, (30719 & 8) != 0 ? uploadUiState.customDate : null, (30719 & 16) != 0 ? uploadUiState.isLoading : false, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState.customTagNames : null, (30719 & 512) != 0 ? uploadUiState.quantity : null, (30719 & 1024) != 0 ? uploadUiState.satiety : 0, (30719 & 2048) != 0 ? uploadUiState.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : true, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState.availableUsers : null)));
    }

    public final void onTagToggle(String tagId) {
        UploadUiState value;
        UploadUiState uploadUiState;
        List<String> selectedTagIds;
        Intrinsics.checkNotNullParameter(tagId, "tagId");
        MutableStateFlow<UploadUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            uploadUiState = value;
            selectedTagIds = uploadUiState.getSelectedTagIds();
        } while (!mutableStateFlow.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState.selectedType : null, (30719 & 4) != 0 ? uploadUiState.comment : null, (30719 & 8) != 0 ? uploadUiState.customDate : null, (30719 & 16) != 0 ? uploadUiState.isLoading : false, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : selectedTagIds.contains(tagId) ? CollectionsKt.minus(selectedTagIds, tagId) : CollectionsKt.plus((Collection<? extends String>) selectedTagIds, tagId), (30719 & 256) != 0 ? uploadUiState.customTagNames : null, (30719 & 512) != 0 ? uploadUiState.quantity : null, (30719 & 1024) != 0 ? uploadUiState.satiety : 0, (30719 & 2048) != 0 ? uploadUiState.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState.availableUsers : null)));
    }

    public final void onTypeSelected(MealType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        MutableStateFlow<UploadUiState> mutableStateFlow = this._uiState;
        while (true) {
            UploadUiState value = mutableStateFlow.getValue();
            UploadUiState uploadUiState = value;
            MutableStateFlow<UploadUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, uploadUiState.copy((30719 & 1) != 0 ? uploadUiState.selectedPhotoUris : null, (30719 & 2) != 0 ? uploadUiState.selectedType : type, (30719 & 4) != 0 ? uploadUiState.comment : null, (30719 & 8) != 0 ? uploadUiState.customDate : null, (30719 & 16) != 0 ? uploadUiState.isLoading : false, (30719 & 32) != 0 ? uploadUiState.success : false, (30719 & 64) != 0 ? uploadUiState.error : null, (30719 & 128) != 0 ? uploadUiState.selectedTagIds : null, (30719 & 256) != 0 ? uploadUiState.customTagNames : null, (30719 & 512) != 0 ? uploadUiState.quantity : null, (30719 & 1024) != 0 ? uploadUiState.satiety : 0, (30719 & 2048) != 0 ? uploadUiState.userCustomTags : null, (30719 & 4096) != 0 ? uploadUiState.showNewTagDialog : false, (30719 & 8192) != 0 ? uploadUiState.eatingWithUserIds : null, (30719 & 16384) != 0 ? uploadUiState.availableUsers : null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void uploadMeal() {
        List<Uri> selectedPhotoUris = this._uiState.getValue().getSelectedPhotoUris();
        if (selectedPhotoUris.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08091(selectedPhotoUris, null), 3, null);
    }
}
