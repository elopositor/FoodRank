package com.foodrankchallenge.domain.repository;

import com.foodrankchallenge.domain.model.UserParameterPreference;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: UserParameterRepository.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H¦@¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/foodrankchallenge/domain/repository/UserParameterRepository;", "", "getPreferences", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/foodrankchallenge/domain/model/UserParameterPreference;", "userId", "", "savePreferences", "Lkotlin/Result;", "", "prefs", "savePreferences-0E7RQCE", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetToDefaults", "resetToDefaults-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface UserParameterRepository {
    Flow<List<UserParameterPreference>> getPreferences(String userId);

    /* JADX INFO: renamed from: resetToDefaults-gIAlu-s */
    Object mo7128resetToDefaultsgIAlus(String str, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: savePreferences-0E7RQCE */
    Object mo7129savePreferences0E7RQCE(String str, List<UserParameterPreference> list, Continuation<? super Result<Unit>> continuation);
}
