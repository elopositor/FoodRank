package com.foodrankchallenge.data.repository;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import coil.util.Utils;
import com.foodrankchallenge.domain.model.AiEvaluation;
import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.google.android.gms.tasks.Task;
import com.google.common.net.HttpHeaders;
import com.google.firebase.Timestamp;
import com.google.firebase.messaging.Constants;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.tasks.TasksKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: AiEvaluationRepositoryImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/foodrankchallenge/domain/model/AiEvaluation;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.data.repository.AiEvaluationRepositoryImpl$evaluateMeal$2$1", f = "AiEvaluationRepositoryImpl.kt", i = {0}, l = {156}, m = "invokeSuspend", n = {"evaluation"}, s = {"L$0"})
final class AiEvaluationRepositoryImpl$evaluateMeal$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AiEvaluation>, Object> {
    final /* synthetic */ String $comment;
    final /* synthetic */ String $mealId;
    final /* synthetic */ String $mealType;
    final /* synthetic */ List<EvaluationParameter> $parameters;
    final /* synthetic */ String $photoUrl;
    final /* synthetic */ AiEvaluationRepositoryImpl $this_runCatching;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiEvaluationRepositoryImpl$evaluateMeal$2$1(String str, List<EvaluationParameter> list, AiEvaluationRepositoryImpl aiEvaluationRepositoryImpl, String str2, String str3, String str4, Continuation<? super AiEvaluationRepositoryImpl$evaluateMeal$2$1> continuation) {
        super(2, continuation);
        this.$photoUrl = str;
        this.$parameters = list;
        this.$this_runCatching = aiEvaluationRepositoryImpl;
        this.$mealId = str2;
        this.$mealType = str3;
        this.$comment = str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$1(EvaluationParameter evaluationParameter) {
        return evaluationParameter.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$10$lambda$9(final String str, final String str2, JsonArrayBuilder jsonArrayBuilder) {
        JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, new Function1() { // from class: com.foodrankchallenge.data.repository.AiEvaluationRepositoryImpl$evaluateMeal$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AiEvaluationRepositoryImpl$evaluateMeal$2$1.invokeSuspend$lambda$10$lambda$9$lambda$8(str, str2, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$10$lambda$9$lambda$8(final String str, final String str2, JsonObjectBuilder jsonObjectBuilder) {
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "parts", new Function1() { // from class: com.foodrankchallenge.data.repository.AiEvaluationRepositoryImpl$evaluateMeal$2$1$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AiEvaluationRepositoryImpl$evaluateMeal$2$1.invokeSuspend$lambda$10$lambda$9$lambda$8$lambda$7(str, str2, (JsonArrayBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$10$lambda$9$lambda$8$lambda$7(final String str, final String str2, JsonArrayBuilder jsonArrayBuilder) {
        JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, new Function1() { // from class: com.foodrankchallenge.data.repository.AiEvaluationRepositoryImpl$evaluateMeal$2$1$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AiEvaluationRepositoryImpl$evaluateMeal$2$1.invokeSuspend$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4(str, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, new Function1() { // from class: com.foodrankchallenge.data.repository.AiEvaluationRepositoryImpl$evaluateMeal$2$1$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AiEvaluationRepositoryImpl$evaluateMeal$2$1.invokeSuspend$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(str2, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4(String str, JsonObjectBuilder jsonObjectBuilder) {
        JsonElementBuildersKt.put(jsonObjectBuilder, "text", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(final String str, JsonObjectBuilder jsonObjectBuilder) {
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "inline_data", new Function1() { // from class: com.foodrankchallenge.data.repository.AiEvaluationRepositoryImpl$evaluateMeal$2$1$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AiEvaluationRepositoryImpl$evaluateMeal$2$1.invokeSuspend$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(str, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(String str, JsonObjectBuilder jsonObjectBuilder) {
        JsonElementBuildersKt.put(jsonObjectBuilder, "mime_type", Utils.MIME_TYPE_JPEG);
        JsonElementBuildersKt.put(jsonObjectBuilder, Constants.ScionAnalytics.MessageType.DATA_MESSAGE, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$12(JsonBuilder jsonBuilder) {
        jsonBuilder.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$13(JsonBuilder jsonBuilder) {
        jsonBuilder.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiEvaluationRepositoryImpl$evaluateMeal$2$1(this.$photoUrl, this.$parameters, this.$this_runCatching, this.$mealId, this.$mealType, this.$comment, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AiEvaluation> continuation) {
        return ((AiEvaluationRepositoryImpl$evaluateMeal$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x04a0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        String text;
        JsonArray jsonArray;
        JsonElement jsonElement;
        JsonObject jsonObject;
        JsonElement jsonElement2;
        JsonObject jsonObject2;
        JsonElement jsonElement3;
        JsonArray jsonArray2;
        JsonElement jsonElement4;
        JsonObject jsonObject3;
        JsonElement jsonElement5;
        JsonPrimitive jsonPrimitive;
        String content;
        LinkedHashMap linkedHashMapEmptyMap;
        String content2;
        int i;
        String str;
        JsonPrimitive jsonPrimitive2;
        JsonPrimitive jsonPrimitive3;
        JsonPrimitive jsonPrimitive4;
        JsonObject jsonObject4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                InputStream inputStreamOpenStream = new URL(this.$photoUrl).openStream();
                try {
                    InputStream inputStream = inputStreamOpenStream;
                    Intrinsics.checkNotNull(inputStream);
                    byte[] bytes = ByteStreamsKt.readBytes(inputStream);
                    CloseableKt.closeFinally(inputStreamOpenStream, null);
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
                    if (bitmapDecodeByteArray == null) {
                        throw new IllegalStateException("No se pudo decodificar la imagen descargada".toString());
                    }
                    float fMin = Math.min(1024 / bitmapDecodeByteArray.getWidth(), Math.min(1024 / bitmapDecodeByteArray.getHeight(), 1.0f));
                    if (fMin < 1.0f) {
                        bitmapDecodeByteArray = Bitmap.createScaledBitmap(bitmapDecodeByteArray, (int) (bitmapDecodeByteArray.getWidth() * fMin), (int) (bitmapDecodeByteArray.getHeight() * fMin), true);
                    }
                    Intrinsics.checkNotNull(bitmapDecodeByteArray);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapDecodeByteArray.compress(Bitmap.CompressFormat.JPEG, 75, byteArrayOutputStream);
                    final String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    String strJoinToString$default = CollectionsKt.joinToString$default(this.$parameters, ", ", null, null, 0, null, new Function1() { // from class: com.foodrankchallenge.data.repository.AiEvaluationRepositoryImpl$evaluateMeal$2$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return AiEvaluationRepositoryImpl$evaluateMeal$2$1.invokeSuspend$lambda$1((EvaluationParameter) obj2);
                        }
                    }, 30, null);
                    String str2 = this.$mealType;
                    String str3 = this.$comment;
                    List<EvaluationParameter> list = this.$parameters;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Eres un nutricionista experto. Analiza esta foto de comida (tipo: " + str2 + ")");
                    if (!StringsKt.isBlank(str3)) {
                        sb.append(" — el usuario describe el plato como: \"" + str3 + "\"");
                    }
                    sb.append(". Evalúa del 1 al 10 SOLO los siguientes parámetros: " + strJoinToString$default + ". ");
                    sb.append("También estima las calorías totales del plato en kcal (número entero aproximado). ");
                    sb.append("Responde ÚNICAMENTE con un JSON válido sin texto extra, en este formato exacto: ");
                    sb.append("{\"scores\":{");
                    int i2 = 0;
                    for (Object obj2 : list) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        EvaluationParameter evaluationParameter = (EvaluationParameter) obj2;
                        if (i2 > 0) {
                            sb.append(",");
                        }
                        sb.append("\"" + evaluationParameter.getName() + "\":5");
                        i2 = i3;
                    }
                    sb.append("},\"feedback\":\"texto breve en español sobre el plato\",\"overall\":5.0,\"kcal\":500}");
                    final String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "contents", new Function1() { // from class: com.foodrankchallenge.data.repository.AiEvaluationRepositoryImpl$evaluateMeal$2$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return AiEvaluationRepositoryImpl$evaluateMeal$2$1.invokeSuspend$lambda$10$lambda$9(string, strEncodeToString, (JsonArrayBuilder) obj3);
                        }
                    });
                    String string2 = jsonObjectBuilder.build().toString();
                    URLConnection uRLConnectionOpenConnection = new URL(this.$this_runCatching.apiUrl).openConnection();
                    Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setConnectTimeout(30000);
                    httpURLConnection.setReadTimeout(60000);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        byte[] bytes2 = string2.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                        outputStream.write(bytes2);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(outputStream, null);
                        int responseCode = httpURLConnection.getResponseCode();
                        if (responseCode != 200) {
                            InputStream errorStream = httpURLConnection.getErrorStream();
                            if (errorStream != null) {
                                Reader inputStreamReader = new InputStreamReader(errorStream, Charsets.UTF_8);
                                text = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
                                if (text == null) {
                                    text = "(sin cuerpo de error)";
                                }
                            } else {
                                text = "(sin cuerpo de error)";
                            }
                            throw new IllegalStateException(("Gemini HTTP " + responseCode + ": " + text).toString());
                        }
                        InputStream inputStream2 = httpURLConnection.getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream2, "getInputStream(...)");
                        Reader inputStreamReader2 = new InputStreamReader(inputStream2, Charsets.UTF_8);
                        JsonElement jsonElement6 = (JsonElement) JsonElementKt.getJsonObject(JsonKt.Json$default(null, new Function1() { // from class: com.foodrankchallenge.data.repository.AiEvaluationRepositoryImpl$evaluateMeal$2$1$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return AiEvaluationRepositoryImpl$evaluateMeal$2$1.invokeSuspend$lambda$12((JsonBuilder) obj3);
                            }
                        }, 1, null).parseToJsonElement(TextStreamsKt.readText(inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192)))).get((Object) "candidates");
                        if (jsonElement6 == null || (jsonArray = JsonElementKt.getJsonArray(jsonElement6)) == null || (jsonElement = (JsonElement) CollectionsKt.getOrNull(jsonArray, 0)) == null || (jsonObject = JsonElementKt.getJsonObject(jsonElement)) == null || (jsonElement2 = (JsonElement) jsonObject.get((Object) "content")) == null || (jsonObject2 = JsonElementKt.getJsonObject(jsonElement2)) == null || (jsonElement3 = (JsonElement) jsonObject2.get((Object) "parts")) == null || (jsonArray2 = JsonElementKt.getJsonArray(jsonElement3)) == null || (jsonElement4 = (JsonElement) CollectionsKt.getOrNull(jsonArray2, 0)) == null || (jsonObject3 = JsonElementKt.getJsonObject(jsonElement4)) == null || (jsonElement5 = (JsonElement) jsonObject3.get((Object) "text")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement5)) == null || (content = jsonPrimitive.getContent()) == null) {
                            throw new IllegalStateException("No response text from Gemini".toString());
                        }
                        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) content, AbstractJsonLexerKt.BEGIN_OBJ, 0, false, 6, (Object) null);
                        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) content, AbstractJsonLexerKt.END_OBJ, 0, false, 6, (Object) null);
                        if (iIndexOf$default >= 0 && iLastIndexOf$default > iIndexOf$default) {
                            String strSubstring = content.substring(iIndexOf$default, iLastIndexOf$default + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            content = strSubstring;
                        }
                        JsonObject jsonObject5 = JsonElementKt.getJsonObject(JsonKt.Json$default(null, new Function1() { // from class: com.foodrankchallenge.data.repository.AiEvaluationRepositoryImpl$evaluateMeal$2$1$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return AiEvaluationRepositoryImpl$evaluateMeal$2$1.invokeSuspend$lambda$13((JsonBuilder) obj3);
                            }
                        }, 1, null).parseToJsonElement(content));
                        JsonElement jsonElement7 = (JsonElement) jsonObject5.get((Object) "scores");
                        if (jsonElement7 == null || (jsonObject4 = JsonElementKt.getJsonObject(jsonElement7)) == null) {
                            linkedHashMapEmptyMap = MapsKt.emptyMap();
                        } else {
                            JsonObject jsonObject6 = jsonObject4;
                            linkedHashMapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObject6.size()));
                            for (Object obj3 : jsonObject6.entrySet()) {
                                linkedHashMapEmptyMap.put(((Map.Entry) obj3).getKey(), Boxing.boxDouble(JsonElementKt.getDouble(JsonElementKt.getJsonPrimitive((JsonElement) ((Map.Entry) obj3).getValue()))));
                            }
                        }
                        Map map = linkedHashMapEmptyMap;
                        JsonElement jsonElement8 = (JsonElement) jsonObject5.get((Object) "feedback");
                        if (jsonElement8 == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement8)) == null || (content2 = jsonPrimitive4.getContent()) == null) {
                            content2 = "";
                        }
                        String str4 = content2;
                        JsonElement jsonElement9 = (JsonElement) jsonObject5.get((Object) "overall");
                        double dAverageOfDouble = (jsonElement9 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement9)) == null) ? CollectionsKt.averageOfDouble(map.values()) : JsonElementKt.getDouble(jsonPrimitive3);
                        try {
                            JsonElement jsonElement10 = (JsonElement) jsonObject5.get((Object) "kcal");
                            i = (jsonElement10 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement10)) == null) ? 0 : JsonElementKt.getInt(jsonPrimitive2);
                        } catch (Exception e) {
                            i = 0;
                        }
                        if (dAverageOfDouble >= 9.0d) {
                            str = "🏆";
                        } else if (dAverageOfDouble >= 7.0d) {
                            str = "👍";
                        } else {
                            str = dAverageOfDouble >= 5.0d ? "😐" : "👎";
                        }
                        AiEvaluation aiEvaluation = new AiEvaluation(dAverageOfDouble, map, str4, str, i, new Date(), null, 64, null);
                        Task<Void> task = this.$this_runCatching.firestore.collection("meals").document(this.$mealId).collection("aiEvaluation").document("result").set(MapsKt.mapOf(TuplesKt.to("overallScore", Boxing.boxDouble(aiEvaluation.getOverallScore())), TuplesKt.to("parameterScores", aiEvaluation.getParameterScores()), TuplesKt.to("feedback", aiEvaluation.getFeedback()), TuplesKt.to("emoji", aiEvaluation.getEmoji()), TuplesKt.to("estimatedKcal", Boxing.boxInt(aiEvaluation.getEstimatedKcal())), TuplesKt.to("createdAt", Timestamp.INSTANCE.now())));
                        Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                        this.L$0 = aiEvaluation;
                        this.label = 1;
                        return TasksKt.await(task, this) == coroutine_suspended ? coroutine_suspended : aiEvaluation;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(outputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(inputStreamOpenStream, th3);
                        throw th4;
                    }
                }
            case 1:
                AiEvaluation aiEvaluation2 = (AiEvaluation) this.L$0;
                ResultKt.throwOnFailure(obj);
                return aiEvaluation2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
