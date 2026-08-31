package com.foodrankchallenge.domain.repository;

import com.foodrankchallenge.domain.model.BowelMovementRecord;
import com.foodrankchallenge.domain.model.CustomFoodTag;
import com.foodrankchallenge.domain.model.DigestivePrivacySettings;
import com.foodrankchallenge.domain.model.DigestiveSymptomRecord;
import com.foodrankchallenge.domain.model.GasRecord;
import com.foodrankchallenge.domain.model.MealDigestiveData;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: DigestiveRepository.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J$\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&J&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0012\u0010\u0013J\u001c\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J$\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&J&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0015H¦@¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u001c\u0010\u0013J\u001c\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J$\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&J&\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u001eH¦@¢\u0006\u0004\b!\u0010\"J&\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H¦@¢\u0006\u0004\b$\u0010\u0013J(\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u0007H¦@¢\u0006\u0004\b(\u0010\u0013J \u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u0007H&J&\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010+\u001a\u00020&H¦@¢\u0006\u0004\b,\u0010-J\u001c\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J&\u00100\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00101\u001a\u00020/H¦@¢\u0006\u0004\b2\u00103J&\u00104\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u0007H¦@¢\u0006\u0004\b6\u0010\u0013J\u0016\u00107\u001a\b\u0012\u0004\u0012\u0002080\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J&\u00109\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010:\u001a\u000208H¦@¢\u0006\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/foodrankchallenge/domain/repository/DigestiveRepository;", "", "getSymptomsFlow", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/foodrankchallenge/domain/model/DigestiveSymptomRecord;", "userId", "", "getSymptomsForDate", "date", "saveSymptom", "Lkotlin/Result;", "", "record", "saveSymptom-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/DigestiveSymptomRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSymptom", "symptomId", "deleteSymptom-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBowelMovementsFlow", "Lcom/foodrankchallenge/domain/model/BowelMovementRecord;", "getBowelForDate", "saveBowelMovement", "saveBowelMovement-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/BowelMovementRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBowelMovement", "id", "deleteBowelMovement-0E7RQCE", "getGasRecordsFlow", "Lcom/foodrankchallenge/domain/model/GasRecord;", "getGasForDate", "saveGasRecord", "saveGasRecord-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/GasRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteGasRecord", "deleteGasRecord-0E7RQCE", "getMealDigestiveData", "Lcom/foodrankchallenge/domain/model/MealDigestiveData;", "mealId", "getMealDigestiveData-0E7RQCE", "getMealDigestiveDataFlow", "saveMealDigestiveData", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "saveMealDigestiveData-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/MealDigestiveData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCustomTagsFlow", "Lcom/foodrankchallenge/domain/model/CustomFoodTag;", "saveCustomTag", "tag", "saveCustomTag-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/CustomFoodTag;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCustomTag", "tagId", "deleteCustomTag-0E7RQCE", "getPrivacySettings", "Lcom/foodrankchallenge/domain/model/DigestivePrivacySettings;", "savePrivacySettings", "settings", "savePrivacySettings-0E7RQCE", "(Ljava/lang/String;Lcom/foodrankchallenge/domain/model/DigestivePrivacySettings;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DigestiveRepository {
    /* JADX INFO: renamed from: deleteBowelMovement-0E7RQCE */
    Object mo7085deleteBowelMovement0E7RQCE(String str, String str2, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: deleteCustomTag-0E7RQCE */
    Object mo7086deleteCustomTag0E7RQCE(String str, String str2, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: deleteGasRecord-0E7RQCE */
    Object mo7087deleteGasRecord0E7RQCE(String str, String str2, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: deleteSymptom-0E7RQCE */
    Object mo7088deleteSymptom0E7RQCE(String str, String str2, Continuation<? super Result<Unit>> continuation);

    Flow<List<BowelMovementRecord>> getBowelForDate(String userId, String date);

    Flow<List<BowelMovementRecord>> getBowelMovementsFlow(String userId);

    Flow<List<CustomFoodTag>> getCustomTagsFlow(String userId);

    Flow<List<GasRecord>> getGasForDate(String userId, String date);

    Flow<List<GasRecord>> getGasRecordsFlow(String userId);

    /* JADX INFO: renamed from: getMealDigestiveData-0E7RQCE */
    Object mo7089getMealDigestiveData0E7RQCE(String str, String str2, Continuation<? super Result<MealDigestiveData>> continuation);

    Flow<MealDigestiveData> getMealDigestiveDataFlow(String userId, String mealId);

    Flow<DigestivePrivacySettings> getPrivacySettings(String userId);

    Flow<List<DigestiveSymptomRecord>> getSymptomsFlow(String userId);

    Flow<List<DigestiveSymptomRecord>> getSymptomsForDate(String userId, String date);

    /* JADX INFO: renamed from: saveBowelMovement-0E7RQCE */
    Object mo7090saveBowelMovement0E7RQCE(String str, BowelMovementRecord bowelMovementRecord, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: saveCustomTag-0E7RQCE */
    Object mo7091saveCustomTag0E7RQCE(String str, CustomFoodTag customFoodTag, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: saveGasRecord-0E7RQCE */
    Object mo7092saveGasRecord0E7RQCE(String str, GasRecord gasRecord, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: saveMealDigestiveData-0E7RQCE */
    Object mo7093saveMealDigestiveData0E7RQCE(String str, MealDigestiveData mealDigestiveData, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: savePrivacySettings-0E7RQCE */
    Object mo7094savePrivacySettings0E7RQCE(String str, DigestivePrivacySettings digestivePrivacySettings, Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: saveSymptom-0E7RQCE */
    Object mo7095saveSymptom0E7RQCE(String str, DigestiveSymptomRecord digestiveSymptomRecord, Continuation<? super Result<Unit>> continuation);
}
