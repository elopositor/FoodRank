package com.foodrankchallenge.data.remote.model;

import com.foodrankchallenge.domain.model.Evaluation;
import com.foodrankchallenge.domain.model.EvaluationParameter;
import com.foodrankchallenge.domain.model.Meal;
import com.foodrankchallenge.domain.model.MealType;
import com.foodrankchallenge.domain.model.User;
import com.google.firebase.Timestamp;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Mappers.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0003*\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u001a\n\u0010\u0000\u001a\u00020\u0007*\u00020\b\u001a\n\u0010\u0000\u001a\u00020\t*\u00020\n\u001a\n\u0010\u000b\u001a\u00020\n*\u00020\t¨\u0006\f"}, d2 = {"toDomain", "Lcom/foodrankchallenge/domain/model/User;", "Lcom/foodrankchallenge/data/remote/model/UserDto;", "Lcom/foodrankchallenge/domain/model/Meal;", "Lcom/foodrankchallenge/data/remote/model/MealDto;", "evaluations", "", "Lcom/foodrankchallenge/domain/model/Evaluation;", "Lcom/foodrankchallenge/data/remote/model/EvaluationDto;", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "Lcom/foodrankchallenge/data/remote/model/ParameterDto;", "toDto", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MappersKt {
    public static final Evaluation toDomain(EvaluationDto evaluationDto) {
        Date date;
        Intrinsics.checkNotNullParameter(evaluationDto, "<this>");
        String id = evaluationDto.getId();
        String mealId = evaluationDto.getMealId();
        String evaluatorId = evaluationDto.getEvaluatorId();
        String evaluatorName = evaluationDto.getEvaluatorName();
        Map<String, Integer> scores = evaluationDto.getScores();
        String note = evaluationDto.getNote();
        Timestamp createdAt = evaluationDto.getCreatedAt();
        if (createdAt == null || (date = createdAt.toDate()) == null) {
            date = new Date();
        }
        return new Evaluation(id, mealId, evaluatorId, evaluatorName, scores, note, date);
    }

    public static final EvaluationParameter toDomain(ParameterDto parameterDto) {
        Intrinsics.checkNotNullParameter(parameterDto, "<this>");
        return new EvaluationParameter(parameterDto.getId(), parameterDto.getName(), parameterDto.getDescription(), parameterDto.isActive(), parameterDto.getOrder(), parameterDto.getWeight());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0052  */
    public static final Meal toDomain(MealDto mealDto, List<Evaluation> evaluations) {
        List<String> photoUrls;
        Date date;
        Intrinsics.checkNotNullParameter(mealDto, "<this>");
        Intrinsics.checkNotNullParameter(evaluations, "evaluations");
        String id = mealDto.getId();
        String authorId = mealDto.getAuthorId();
        String authorName = mealDto.getAuthorName();
        String authorPhotoUrl = mealDto.getAuthorPhotoUrl();
        MealType mealTypeFromString = MealType.INSTANCE.fromString(mealDto.getType());
        String photoUrl = mealDto.getPhotoUrl();
        if (mealDto.getPhotoUrls().isEmpty()) {
            if (mealDto.getPhotoUrl().length() > 0) {
                photoUrls = CollectionsKt.listOf(mealDto.getPhotoUrl());
            } else {
                photoUrls = mealDto.getPhotoUrls();
            }
        } else {
            photoUrls = mealDto.getPhotoUrls();
        }
        List<String> list = photoUrls;
        String comment = mealDto.getComment();
        Timestamp createdAt = mealDto.getCreatedAt();
        if (createdAt == null || (date = createdAt.toDate()) == null) {
            date = new Date();
        }
        return new Meal(id, authorId, authorName, authorPhotoUrl, mealTypeFromString, photoUrl, list, comment, date, evaluations, mealDto.getAverageScore(), mealDto.getEvaluationCount(), mealDto.getEatingWith(), mealDto.getEatingWithNames());
    }

    public static final User toDomain(UserDto userDto) {
        Date date;
        Intrinsics.checkNotNullParameter(userDto, "<this>");
        String id = userDto.getId();
        String name = userDto.getName();
        String profilePhotoUrl = userDto.getProfilePhotoUrl();
        boolean zIsAdmin = userDto.isAdmin();
        Timestamp createdAt = userDto.getCreatedAt();
        if (createdAt == null || (date = createdAt.toDate()) == null) {
            date = new Date();
        }
        return new User(id, name, profilePhotoUrl, date, null, zIsAdmin, 16, null);
    }

    public static /* synthetic */ Meal toDomain$default(MealDto mealDto, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        return toDomain(mealDto, list);
    }

    public static final ParameterDto toDto(EvaluationParameter evaluationParameter) {
        Intrinsics.checkNotNullParameter(evaluationParameter, "<this>");
        return new ParameterDto(evaluationParameter.getId(), evaluationParameter.getName(), evaluationParameter.getDescription(), evaluationParameter.isActive(), evaluationParameter.getOrder(), evaluationParameter.getWeight());
    }
}
