package com.foodrankchallenge.domain.repository;

import androidx.autofill.HintConstants;
import com.foodrankchallenge.domain.model.User;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: UserRepository.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H&J\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\f0\u0006H¦@¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\u0006\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0011\u001a\u00020\bH¦@¢\u0006\u0004\b\u0016\u0010\nJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0004H¦@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u0018\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u000eJ\b\u0010\u0019\u001a\u00020\u001aH&J\n\u0010\u001b\u001a\u0004\u0018\u00010\bH&J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0004\b\u001d\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/foodrankchallenge/domain/repository/UserRepository;", "", "getCurrentUser", "Lkotlinx/coroutines/flow/Flow;", "Lcom/foodrankchallenge/domain/model/User;", "getUserById", "Lkotlin/Result;", "userId", "", "getUserById-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllUsers", "", "getAllUsers-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProfile", "", HintConstants.AUTOFILL_HINT_NAME, "photoUri", "updateProfile-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signInWithName", "signInWithName-gIAlu-s", "getExistingSession", "signOut", "isSignedIn", "", "getCurrentUserId", "deleteUserData", "deleteUserData-gIAlu-s", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface UserRepository {
    /* JADX INFO: renamed from: deleteUserData-gIAlu-s */
    Object mo7131deleteUserDatagIAlus(String str, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: getAllUsers-IoAF18A */
    Object mo7132getAllUsersIoAF18A(Continuation<? super Result<? extends List<User>>> continuation);

    Flow<User> getCurrentUser();

    String getCurrentUserId();

    Object getExistingSession(Continuation<? super User> continuation);

    /* JADX INFO: renamed from: getUserById-gIAlu-s */
    Object mo7133getUserByIdgIAlus(String str, Continuation<? super Result<User>> continuation);

    boolean isSignedIn();

    /* JADX INFO: renamed from: signInWithName-gIAlu-s */
    Object mo7134signInWithNamegIAlus(String str, Continuation<? super Result<User>> continuation);

    Object signOut(Continuation<? super Unit> continuation);

    /* JADX INFO: renamed from: updateProfile-0E7RQCE */
    Object mo7135updateProfile0E7RQCE(String str, String str2, Continuation<? super Result<Unit>> continuation);
}
