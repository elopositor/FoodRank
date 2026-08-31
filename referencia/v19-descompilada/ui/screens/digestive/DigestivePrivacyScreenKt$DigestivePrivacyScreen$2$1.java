package com.foodrankchallenge.ui.screens.digestive;

import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: DigestivePrivacyScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$2$1", f = "DigestivePrivacyScreen.kt", i = {}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT}, m = "invokeSuspend", n = {}, s = {})
final class DigestivePrivacyScreenKt$DigestivePrivacyScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SnackbarHostState $snackbar;
    final /* synthetic */ State<DigestivePrivacyUiState> $state$delegate;
    final /* synthetic */ DigestivePrivacyViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DigestivePrivacyScreenKt$DigestivePrivacyScreen$2$1(State<DigestivePrivacyUiState> state, SnackbarHostState snackbarHostState, DigestivePrivacyViewModel digestivePrivacyViewModel, Continuation<? super DigestivePrivacyScreenKt$DigestivePrivacyScreen$2$1> continuation) {
        super(2, continuation);
        this.$state$delegate = state;
        this.$snackbar = snackbarHostState;
        this.$viewModel = digestivePrivacyViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DigestivePrivacyScreenKt$DigestivePrivacyScreen$2$1(this.$state$delegate, this.$snackbar, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DigestivePrivacyScreenKt$DigestivePrivacyScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DigestivePrivacyViewModel digestivePrivacyViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String error = DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(this.$state$delegate).getError();
                if (error != null) {
                    SnackbarHostState snackbarHostState = this.$snackbar;
                    DigestivePrivacyViewModel digestivePrivacyViewModel2 = this.$viewModel;
                    String str = "Error: " + error;
                    this.L$0 = digestivePrivacyViewModel2;
                    this.label = 1;
                    if (SnackbarHostState.showSnackbar$default(snackbarHostState, str, null, false, null, this, 14, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    digestivePrivacyViewModel = digestivePrivacyViewModel2;
                    digestivePrivacyViewModel.clearMessages();
                }
                return Unit.INSTANCE;
            case 1:
                digestivePrivacyViewModel = (DigestivePrivacyViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                digestivePrivacyViewModel.clearMessages();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
