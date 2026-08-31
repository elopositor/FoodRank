package com.foodrankchallenge.ui.screens.admin;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.foodrankchallenge.domain.model.User;
import com.foodrankchallenge.domain.repository.UserRepository;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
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

/* JADX INFO: compiled from: AdminViewModel.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0002J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u000eJ\u0006\u0010\u0013\u001a\u00020\u000eJ\u0006\u0010\u0014\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/foodrankchallenge/ui/screens/admin/AdminViewModel;", "Landroidx/lifecycle/ViewModel;", "userRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "<init>", "(Lcom/foodrankchallenge/domain/repository/UserRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/foodrankchallenge/ui/screens/admin/AdminUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadUsers", "", "requestDeleteUser", "user", "Lcom/foodrankchallenge/domain/model/User;", "cancelDelete", "confirmDelete", "clearMessages", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AdminViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<AdminUiState> _uiState;
    private final StateFlow<AdminUiState> uiState;
    private final UserRepository userRepository;

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.admin.AdminViewModel$confirmDelete$1, reason: invalid class name */
    /* JADX INFO: compiled from: AdminViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.admin.AdminViewModel$confirmDelete$1", f = "AdminViewModel.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ User $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(User user, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$user = user;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AdminViewModel.this.new AnonymousClass1(this.$user, continuation);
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
            AdminUiState adminUiState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = 1;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = AdminViewModel.this._uiState;
                    User user = this.$user;
                    while (true) {
                        Object value2 = mutableStateFlow.getValue();
                        AdminUiState adminUiState2 = (AdminUiState) value2;
                        if (mutableStateFlow.compareAndSet(value2, adminUiState2.copy((174 & 1) != 0 ? adminUiState2.users : null, (174 & 2) != 0 ? adminUiState2.totalMeals : 0, (174 & 4) != 0 ? adminUiState2.totalEvaluations : 0, (174 & 8) != 0 ? adminUiState2.isLoading : false, (174 & 16) != 0 ? adminUiState2.isDeletingUserId : user.getId(), (174 & 32) != 0 ? adminUiState2.confirmDeleteUser : null, (174 & 64) != 0 ? adminUiState2.successMessage : null, (174 & 128) != 0 ? adminUiState2.error : null))) {
                            this.label = i;
                            Object objMo7131deleteUserDatagIAlus = AdminViewModel.this.userRepository.mo7131deleteUserDatagIAlus(this.$user.getId(), this);
                            if (objMo7131deleteUserDatagIAlus == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj2 = obj;
                            objM7796unboximpl = objMo7131deleteUserDatagIAlus;
                        } else {
                            i = 1;
                        }
                        break;
                    }
                    break;
                case 1:
                    obj2 = obj;
                    ResultKt.throwOnFailure(obj2);
                    objM7796unboximpl = ((Result) obj2).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AdminViewModel adminViewModel = AdminViewModel.this;
            User user2 = this.$user;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                MutableStateFlow mutableStateFlow2 = adminViewModel._uiState;
                while (true) {
                    Object value3 = mutableStateFlow2.getValue();
                    AdminUiState adminUiState3 = (AdminUiState) value3;
                    List<User> users = adminUiState3.getUsers();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : users) {
                        Object obj4 = obj2;
                        if (!Intrinsics.areEqual(((User) obj3).getId(), user2.getId())) {
                            arrayList.add(obj3);
                        }
                        obj2 = obj4;
                    }
                    Object obj5 = obj2;
                    if (!mutableStateFlow2.compareAndSet(value3, adminUiState3.copy((174 & 1) != 0 ? adminUiState3.users : arrayList, (174 & 2) != 0 ? adminUiState3.totalMeals : 0, (174 & 4) != 0 ? adminUiState3.totalEvaluations : 0, (174 & 8) != 0 ? adminUiState3.isLoading : false, (174 & 16) != 0 ? adminUiState3.isDeletingUserId : null, (174 & 32) != 0 ? adminUiState3.confirmDeleteUser : null, (174 & 64) != 0 ? adminUiState3.successMessage : "Perfil de " + user2.getName() + " eliminado", (174 & 128) != 0 ? adminUiState3.error : null))) {
                        obj2 = obj5;
                    }
                }
            }
            AdminViewModel adminViewModel2 = AdminViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow3 = adminViewModel2._uiState;
                do {
                    value = mutableStateFlow3.getValue();
                    adminUiState = (AdminUiState) value;
                } while (!mutableStateFlow3.compareAndSet(value, adminUiState.copy((174 & 1) != 0 ? adminUiState.users : null, (174 & 2) != 0 ? adminUiState.totalMeals : 0, (174 & 4) != 0 ? adminUiState.totalEvaluations : 0, (174 & 8) != 0 ? adminUiState.isLoading : false, (174 & 16) != 0 ? adminUiState.isDeletingUserId : null, (174 & 32) != 0 ? adminUiState.confirmDeleteUser : null, (174 & 64) != 0 ? adminUiState.successMessage : null, (174 & 128) != 0 ? adminUiState.error : "Error: " + thM7790exceptionOrNullimpl.getMessage())));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.admin.AdminViewModel$loadUsers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AdminViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.foodrankchallenge.ui.screens.admin.AdminViewModel$loadUsers$1", f = "AdminViewModel.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    static final class C07661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C07661(Continuation<? super C07661> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AdminViewModel.this.new C07661(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07661) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            AdminUiState adminUiState;
            Object obj2;
            Object objM7796unboximpl;
            Object value2;
            AdminUiState adminUiState2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = AdminViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                        adminUiState = (AdminUiState) value;
                    } while (!mutableStateFlow.compareAndSet(value, adminUiState.copy((174 & 1) != 0 ? adminUiState.users : null, (174 & 2) != 0 ? adminUiState.totalMeals : 0, (174 & 4) != 0 ? adminUiState.totalEvaluations : 0, (174 & 8) != 0 ? adminUiState.isLoading : true, (174 & 16) != 0 ? adminUiState.isDeletingUserId : null, (174 & 32) != 0 ? adminUiState.confirmDeleteUser : null, (174 & 64) != 0 ? adminUiState.successMessage : null, (174 & 128) != 0 ? adminUiState.error : null)));
                    this.label = 1;
                    Object objMo7132getAllUsersIoAF18A = AdminViewModel.this.userRepository.mo7132getAllUsersIoAF18A(this);
                    if (objMo7132getAllUsersIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = obj;
                    objM7796unboximpl = objMo7132getAllUsersIoAF18A;
                    break;
                case 1:
                    obj2 = obj;
                    ResultKt.throwOnFailure(obj2);
                    objM7796unboximpl = ((Result) obj2).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AdminViewModel adminViewModel = AdminViewModel.this;
            if (Result.m7794isSuccessimpl(objM7796unboximpl)) {
                List list = (List) objM7796unboximpl;
                MutableStateFlow mutableStateFlow2 = adminViewModel._uiState;
                while (true) {
                    Object value3 = mutableStateFlow2.getValue();
                    AdminUiState adminUiState3 = (AdminUiState) value3;
                    Object obj3 = obj2;
                    if (!mutableStateFlow2.compareAndSet(value3, adminUiState3.copy((174 & 1) != 0 ? adminUiState3.users : list, (174 & 2) != 0 ? adminUiState3.totalMeals : 0, (174 & 4) != 0 ? adminUiState3.totalEvaluations : 0, (174 & 8) != 0 ? adminUiState3.isLoading : false, (174 & 16) != 0 ? adminUiState3.isDeletingUserId : null, (174 & 32) != 0 ? adminUiState3.confirmDeleteUser : null, (174 & 64) != 0 ? adminUiState3.successMessage : null, (174 & 128) != 0 ? adminUiState3.error : null))) {
                        obj2 = obj3;
                    }
                }
            }
            AdminViewModel adminViewModel2 = AdminViewModel.this;
            Throwable thM7790exceptionOrNullimpl = Result.m7790exceptionOrNullimpl(objM7796unboximpl);
            if (thM7790exceptionOrNullimpl != null) {
                MutableStateFlow mutableStateFlow3 = adminViewModel2._uiState;
                do {
                    value2 = mutableStateFlow3.getValue();
                    adminUiState2 = (AdminUiState) value2;
                } while (!mutableStateFlow3.compareAndSet(value2, adminUiState2.copy((174 & 1) != 0 ? adminUiState2.users : null, (174 & 2) != 0 ? adminUiState2.totalMeals : 0, (174 & 4) != 0 ? adminUiState2.totalEvaluations : 0, (174 & 8) != 0 ? adminUiState2.isLoading : false, (174 & 16) != 0 ? adminUiState2.isDeletingUserId : null, (174 & 32) != 0 ? adminUiState2.confirmDeleteUser : null, (174 & 64) != 0 ? adminUiState2.successMessage : null, (174 & 128) != 0 ? adminUiState2.error : thM7790exceptionOrNullimpl.getMessage())));
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public AdminViewModel(UserRepository userRepository) {
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.userRepository = userRepository;
        this._uiState = StateFlowKt.MutableStateFlow(new AdminUiState(null, 0, 0, false, null, null, null, null, 255, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        loadUsers();
    }

    private final void loadUsers() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07661(null), 3, null);
    }

    public final void cancelDelete() {
        AdminUiState value;
        AdminUiState adminUiState;
        MutableStateFlow<AdminUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            adminUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, adminUiState.copy((174 & 1) != 0 ? adminUiState.users : null, (174 & 2) != 0 ? adminUiState.totalMeals : 0, (174 & 4) != 0 ? adminUiState.totalEvaluations : 0, (174 & 8) != 0 ? adminUiState.isLoading : false, (174 & 16) != 0 ? adminUiState.isDeletingUserId : null, (174 & 32) != 0 ? adminUiState.confirmDeleteUser : null, (174 & 64) != 0 ? adminUiState.successMessage : null, (174 & 128) != 0 ? adminUiState.error : null)));
    }

    public final void clearMessages() {
        AdminUiState value;
        AdminUiState adminUiState;
        MutableStateFlow<AdminUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            adminUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, adminUiState.copy((174 & 1) != 0 ? adminUiState.users : null, (174 & 2) != 0 ? adminUiState.totalMeals : 0, (174 & 4) != 0 ? adminUiState.totalEvaluations : 0, (174 & 8) != 0 ? adminUiState.isLoading : false, (174 & 16) != 0 ? adminUiState.isDeletingUserId : null, (174 & 32) != 0 ? adminUiState.confirmDeleteUser : null, (174 & 64) != 0 ? adminUiState.successMessage : null, (174 & 128) != 0 ? adminUiState.error : null)));
    }

    public final void confirmDelete() {
        User confirmDeleteUser = this._uiState.getValue().getConfirmDeleteUser();
        if (confirmDeleteUser == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(confirmDeleteUser, null), 3, null);
    }

    public final StateFlow<AdminUiState> getUiState() {
        return this.uiState;
    }

    public final void requestDeleteUser(User user) {
        AdminUiState value;
        AdminUiState adminUiState;
        Intrinsics.checkNotNullParameter(user, "user");
        MutableStateFlow<AdminUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            adminUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, adminUiState.copy((174 & 1) != 0 ? adminUiState.users : null, (174 & 2) != 0 ? adminUiState.totalMeals : 0, (174 & 4) != 0 ? adminUiState.totalEvaluations : 0, (174 & 8) != 0 ? adminUiState.isLoading : false, (174 & 16) != 0 ? adminUiState.isDeletingUserId : null, (174 & 32) != 0 ? adminUiState.confirmDeleteUser : user, (174 & 64) != 0 ? adminUiState.successMessage : null, (174 & 128) != 0 ? adminUiState.error : null)));
    }
}
