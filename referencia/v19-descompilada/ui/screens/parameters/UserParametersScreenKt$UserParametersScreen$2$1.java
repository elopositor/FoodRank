package com.foodrankchallenge.ui.screens.parameters;

import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.State;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UserParametersScreen.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.ui.screens.parameters.UserParametersScreenKt$UserParametersScreen$2$1", f = "UserParametersScreen.kt", i = {}, l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m = "invokeSuspend", n = {}, s = {})
final class UserParametersScreenKt$UserParametersScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SnackbarHostState $snackbar;
    final /* synthetic */ State<UserParametersUiState> $state$delegate;
    final /* synthetic */ UserParametersViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserParametersScreenKt$UserParametersScreen$2$1(State<UserParametersUiState> state, SnackbarHostState snackbarHostState, UserParametersViewModel userParametersViewModel, Continuation<? super UserParametersScreenKt$UserParametersScreen$2$1> continuation) {
        super(2, continuation);
        this.$state$delegate = state;
        this.$snackbar = snackbarHostState;
        this.$viewModel = userParametersViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserParametersScreenKt$UserParametersScreen$2$1(this.$state$delegate, this.$snackbar, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserParametersScreenKt$UserParametersScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserParametersViewModel userParametersViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String error = UserParametersScreenKt.UserParametersScreen$lambda$0(this.$state$delegate).getError();
                if (error != null) {
                    SnackbarHostState snackbarHostState = this.$snackbar;
                    UserParametersViewModel userParametersViewModel2 = this.$viewModel;
                    String str = "Error: " + error;
                    this.L$0 = userParametersViewModel2;
                    this.label = 1;
                    if (SnackbarHostState.showSnackbar$default(snackbarHostState, str, null, false, null, this, 14, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userParametersViewModel = userParametersViewModel2;
                    userParametersViewModel.clearMessages();
                }
                return Unit.INSTANCE;
            case 1:
                userParametersViewModel = (UserParametersViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                userParametersViewModel.clearMessages();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
