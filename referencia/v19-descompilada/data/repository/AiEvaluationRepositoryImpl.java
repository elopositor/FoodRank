package com.foodrankchallenge.data.repository;

import com.foodrankchallenge.domain.model.AiEvaluation;
import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.foodrankchallenge.domain.repository.AiEvaluationRepository;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.tasks.TasksKt;

/* JADX INFO: compiled from: AiEvaluationRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JD\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\f\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/foodrankchallenge/data/repository/AiEvaluationRepositoryImpl;", "Lcom/foodrankchallenge/domain/repository/AiEvaluationRepository;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "<init>", "(Lcom/google/firebase/firestore/FirebaseFirestore;)V", "apiKey", "", "apiUrl", "evaluateMeal", "Lkotlin/Result;", "Lcom/foodrankchallenge/domain/model/AiEvaluation;", "mealId", "photoUrl", "mealType", "comment", "parameters", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "evaluateMeal-hUnOzRk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAiEvaluation", "getAiEvaluation-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AiEvaluationRepositoryImpl implements AiEvaluationRepository {
    public static final int $stable = 8;
    private final String apiKey;
    private final String apiUrl;
    private final FirebaseFirestore firestore;

    @Inject
    public AiEvaluationRepositoryImpl(FirebaseFirestore firestore) {
        Intrinsics.checkNotNullParameter(firestore, "firestore");
        this.firestore = firestore;
        this.apiKey = "CLAVE-RETIRADA-VER-LEEME";
        this.apiUrl = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + this.apiKey;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.foodrankchallenge.domain.repository.AiEvaluationRepository
    /* JADX INFO: renamed from: evaluateMeal-hUnOzRk, reason: not valid java name */
    public Object mo7077evaluateMealhUnOzRk(String str, String str2, String str3, String str4, List<EvaluationParameter> list, Continuation<? super Result<AiEvaluation>> continuation) {
        AiEvaluationRepositoryImpl$evaluateMeal$1 aiEvaluationRepositoryImpl$evaluateMeal$1;
        Object objWithContext;
        if (continuation instanceof AiEvaluationRepositoryImpl$evaluateMeal$1) {
            aiEvaluationRepositoryImpl$evaluateMeal$1 = (AiEvaluationRepositoryImpl$evaluateMeal$1) continuation;
            if ((aiEvaluationRepositoryImpl$evaluateMeal$1.label & Integer.MIN_VALUE) != 0) {
                aiEvaluationRepositoryImpl$evaluateMeal$1.label -= Integer.MIN_VALUE;
            } else {
                aiEvaluationRepositoryImpl$evaluateMeal$1 = new AiEvaluationRepositoryImpl$evaluateMeal$1(this, continuation);
            }
        } else {
            aiEvaluationRepositoryImpl$evaluateMeal$1 = new AiEvaluationRepositoryImpl$evaluateMeal$1(this, continuation);
        }
        AiEvaluationRepositoryImpl$evaluateMeal$1 aiEvaluationRepositoryImpl$evaluateMeal$2 = aiEvaluationRepositoryImpl$evaluateMeal$1;
        Object obj = aiEvaluationRepositoryImpl$evaluateMeal$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (aiEvaluationRepositoryImpl$evaluateMeal$2.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    AiEvaluationRepositoryImpl aiEvaluationRepositoryImpl = this;
                    if (Intrinsics.areEqual(aiEvaluationRepositoryImpl.apiKey, "YOUR_GEMINI_API_KEY") || StringsKt.isBlank(aiEvaluationRepositoryImpl.apiKey)) {
                        throw new IllegalStateException("Gemini API key not configured".toString());
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    AiEvaluationRepositoryImpl$evaluateMeal$2$1 aiEvaluationRepositoryImpl$evaluateMeal$2$1 = new AiEvaluationRepositoryImpl$evaluateMeal$2$1(str2, list, aiEvaluationRepositoryImpl, str, str3, str4, null);
                    aiEvaluationRepositoryImpl$evaluateMeal$2.label = 1;
                    objWithContext = BuildersKt.withContext(io2, aiEvaluationRepositoryImpl$evaluateMeal$2$1, aiEvaluationRepositoryImpl$evaluateMeal$2);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Result.m7787constructorimpl((AiEvaluation) objWithContext);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x0140 A[Catch: all -> 0x0171, TryCatch #0 {all -> 0x0171, blocks: (B:13:0x0034, B:20:0x0071, B:72:0x016c, B:23:0x007d, B:25:0x0086, B:27:0x008d, B:29:0x009a, B:32:0x00a1, B:33:0x00b4, B:35:0x00ba, B:37:0x00d6, B:40:0x00dd, B:42:0x00e2, B:45:0x00e9, B:49:0x00fe, B:51:0x0108, B:56:0x0122, B:59:0x012c, B:62:0x0137, B:64:0x0140, B:66:0x0147, B:68:0x0150, B:71:0x015b, B:70:0x0156, B:55:0x011d, B:16:0x0040), top: B:77:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0145  */
    /* JADX WARN: Code duplicated, block: B:70:0x0156 A[Catch: all -> 0x0171, TryCatch #0 {all -> 0x0171, blocks: (B:13:0x0034, B:20:0x0071, B:72:0x016c, B:23:0x007d, B:25:0x0086, B:27:0x008d, B:29:0x009a, B:32:0x00a1, B:33:0x00b4, B:35:0x00ba, B:37:0x00d6, B:40:0x00dd, B:42:0x00e2, B:45:0x00e9, B:49:0x00fe, B:51:0x0108, B:56:0x0122, B:59:0x012c, B:62:0x0137, B:64:0x0140, B:66:0x0147, B:68:0x0150, B:71:0x015b, B:70:0x0156, B:55:0x011d, B:16:0x0040), top: B:77:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.foodrankchallenge.domain.repository.AiEvaluationRepository
    /* JADX INFO: renamed from: getAiEvaluation-gIAlu-s, reason: not valid java name */
    public Object mo7078getAiEvaluationgIAlus(String str, Continuation<? super Result<AiEvaluation>> continuation) {
        AiEvaluationRepositoryImpl$getAiEvaluation$1 aiEvaluationRepositoryImpl$getAiEvaluation$1;
        Object objAwait;
        boolean z;
        Map mapEmptyMap;
        String string;
        String string2;
        Long l;
        long jLongValue;
        Timestamp timestamp;
        Date date;
        AiEvaluation aiEvaluation;
        Pair pair;
        if (continuation instanceof AiEvaluationRepositoryImpl$getAiEvaluation$1) {
            aiEvaluationRepositoryImpl$getAiEvaluation$1 = (AiEvaluationRepositoryImpl$getAiEvaluation$1) continuation;
            if ((aiEvaluationRepositoryImpl$getAiEvaluation$1.label & Integer.MIN_VALUE) != 0) {
                aiEvaluationRepositoryImpl$getAiEvaluation$1.label -= Integer.MIN_VALUE;
            } else {
                aiEvaluationRepositoryImpl$getAiEvaluation$1 = new AiEvaluationRepositoryImpl$getAiEvaluation$1(this, continuation);
            }
        } else {
            aiEvaluationRepositoryImpl$getAiEvaluation$1 = new AiEvaluationRepositoryImpl$getAiEvaluation$1(this, continuation);
        }
        AiEvaluationRepositoryImpl$getAiEvaluation$1 aiEvaluationRepositoryImpl$getAiEvaluation$2 = aiEvaluationRepositoryImpl$getAiEvaluation$1;
        Object obj = aiEvaluationRepositoryImpl$getAiEvaluation$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (aiEvaluationRepositoryImpl$getAiEvaluation$2.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    Task<DocumentSnapshot> task = this.firestore.collection("meals").document(str).collection("aiEvaluation").document("result").get();
                    Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                    aiEvaluationRepositoryImpl$getAiEvaluation$2.label = 1;
                    objAwait = TasksKt.await(task, aiEvaluationRepositoryImpl$getAiEvaluation$2);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    z = false;
                    break;
                    break;
                case 1:
                    z = false;
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            DocumentSnapshot documentSnapshot = (DocumentSnapshot) objAwait;
            if (documentSnapshot.exists()) {
                Double d = documentSnapshot.getDouble("overallScore");
                double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
                Object obj2 = documentSnapshot.get("parameterScores");
                Map map = obj2 instanceof Map ? (Map) obj2 : null;
                if (map != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : map.entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        boolean z2 = z;
                        String str2 = key instanceof String ? (String) key : null;
                        if (str2 != null) {
                            Number number = value instanceof Number ? (Number) value : null;
                            pair = number != null ? TuplesKt.to(str2, Boxing.boxDouble(number.doubleValue())) : null;
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                        z = z2;
                    }
                    Map map2 = MapsKt.toMap(arrayList);
                    if (map2 != null) {
                        mapEmptyMap = map2;
                    }
                    string = documentSnapshot.getString("feedback");
                    if (string == null) {
                        string = "";
                    }
                    String str3 = string;
                    string2 = documentSnapshot.getString("emoji");
                    if (string2 == null) {
                        string2 = "🤖";
                    }
                    String str4 = string2;
                    l = documentSnapshot.getLong("estimatedKcal");
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    int i = (int) jLongValue;
                    timestamp = documentSnapshot.getTimestamp("createdAt");
                    if (timestamp != null || (date = timestamp.toDate()) == null) {
                        date = new Date();
                    }
                    aiEvaluation = new AiEvaluation(dDoubleValue, mapEmptyMap, str3, str4, i, date, null, 64, null);
                }
                mapEmptyMap = MapsKt.emptyMap();
                string = documentSnapshot.getString("feedback");
                if (string == null) {
                    string = "";
                }
                String str5 = string;
                string2 = documentSnapshot.getString("emoji");
                if (string2 == null) {
                    string2 = "🤖";
                }
                String str6 = string2;
                l = documentSnapshot.getLong("estimatedKcal");
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                int i2 = (int) jLongValue;
                timestamp = documentSnapshot.getTimestamp("createdAt");
                if (timestamp != null) {
                    date = new Date();
                } else {
                    date = new Date();
                }
                aiEvaluation = new AiEvaluation(dDoubleValue, mapEmptyMap, str5, str6, i2, date, null, 64, null);
            } else {
                aiEvaluation = null;
            }
            return Result.m7787constructorimpl(aiEvaluation);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m7787constructorimpl(ResultKt.createFailure(th));
        }
    }
}
