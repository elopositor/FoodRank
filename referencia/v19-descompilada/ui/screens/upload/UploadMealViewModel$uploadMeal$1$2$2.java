package com.foodrankchallenge.ui.screens.upload;

import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.domain.model.MealDigestiveData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UploadMealViewModel.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.ui.screens.upload.UploadMealViewModel$uploadMeal$1$2$2", f = "UploadMealViewModel.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {})
final class UploadMealViewModel$uploadMeal$1$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ UploadUiState $state;
    final /* synthetic */ Meal $uploadedMeal;
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ UploadMealViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UploadMealViewModel$uploadMeal$1$2$2(UploadMealViewModel uploadMealViewModel, String str, Meal meal, UploadUiState uploadUiState, Continuation<? super UploadMealViewModel$uploadMeal$1$2$2> continuation) {
        super(2, continuation);
        this.this$0 = uploadMealViewModel;
        this.$userId = str;
        this.$uploadedMeal = meal;
        this.$state = uploadUiState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadMealViewModel$uploadMeal$1$2$2(this.this$0, this.$userId, this.$uploadedMeal, this.$state, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UploadMealViewModel$uploadMeal$1$2$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.this$0.digestiveRepository.mo7093saveMealDigestiveData0E7RQCE(this.$userId, new MealDigestiveData(this.$uploadedMeal.getId(), this.$userId, this.$state.getSelectedTagIds(), this.$state.getCustomTagNames(), this.$state.getQuantity(), this.$state.getSatiety(), null, this.$state.getInflammatoryIndex(), this.$state.getDigestiveIndex(), null, 576, null), this) == coroutine_suspended) {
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
