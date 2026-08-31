package com.foodrankchallenge.ui.screens.upload;

import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.domain.repository.AiEvaluationRepository;
import java.util.List;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: UploadMealViewModel.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.ui.screens.upload.UploadMealViewModel$uploadMeal$1$2$3", f = "UploadMealViewModel.kt", i = {}, l = {199, 200}, m = "invokeSuspend", n = {}, s = {})
final class UploadMealViewModel$uploadMeal$1$2$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Meal $uploadedMeal;
    int label;
    final /* synthetic */ UploadMealViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UploadMealViewModel$uploadMeal$1$2$3(UploadMealViewModel uploadMealViewModel, Meal meal, Continuation<? super UploadMealViewModel$uploadMeal$1$2$3> continuation) {
        super(2, continuation);
        this.this$0 = uploadMealViewModel;
        this.$uploadedMeal = meal;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadMealViewModel$uploadMeal$1$2$3(this.this$0, this.$uploadedMeal, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UploadMealViewModel$uploadMeal$1$2$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046 A[Catch: Exception -> 0x008b, TryCatch #0 {Exception -> 0x008b, blocks: (B:16:0x0042, B:18:0x0046, B:19:0x004a, B:21:0x0065, B:22:0x006b), top: B:31:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0065 A[Catch: Exception -> 0x008b, TryCatch #0 {Exception -> 0x008b, blocks: (B:16:0x0042, B:18:0x0046, B:19:0x004a, B:21:0x0065, B:22:0x006b), top: B:31:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0089  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<EvaluationParameter> listEmptyList;
        List<EvaluationParameter> list;
        AiEvaluationRepository aiEvaluationRepository;
        String id;
        String photoUrl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objFirstOrNull = FlowKt.firstOrNull(this.this$0.parameterRepository.getActiveParameters(), this);
                    if (objFirstOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objFirstOrNull;
                    try {
                        listEmptyList = (List) obj;
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        list = listEmptyList;
                        aiEvaluationRepository = this.this$0.aiEvaluationRepository;
                        id = this.$uploadedMeal.getId();
                        photoUrl = (String) CollectionsKt.firstOrNull((List) this.$uploadedMeal.getPhotoUrls());
                        if (photoUrl == null) {
                            photoUrl = this.$uploadedMeal.getPhotoUrl();
                        }
                        this.label = 2;
                        if (aiEvaluationRepository.mo7077evaluateMealhUnOzRk(id, photoUrl, this.$uploadedMeal.getType().getDisplayName(), this.$uploadedMeal.getComment(), list, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    } catch (Exception e) {
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    listEmptyList = (List) obj;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    list = listEmptyList;
                    aiEvaluationRepository = this.this$0.aiEvaluationRepository;
                    id = this.$uploadedMeal.getId();
                    photoUrl = (String) CollectionsKt.firstOrNull((List) this.$uploadedMeal.getPhotoUrls());
                    if (photoUrl == null) {
                        photoUrl = this.$uploadedMeal.getPhotoUrl();
                    }
                    this.label = 2;
                    if (aiEvaluationRepository.mo7077evaluateMealhUnOzRk(id, photoUrl, this.$uploadedMeal.getType().getDisplayName(), this.$uploadedMeal.getComment(), list, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).getValue();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e2) {
        }
    }
}
