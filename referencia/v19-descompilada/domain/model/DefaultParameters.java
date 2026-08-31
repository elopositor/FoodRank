package com.foodrankchallenge.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: EvaluationParameter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/foodrankchallenge/domain/model/DefaultParameters;", "", "<init>", "()V", "getDefaults", "", "Lcom/foodrankchallenge/domain/model/EvaluationParameter;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DefaultParameters {
    public static final int $stable = 0;
    public static final DefaultParameters INSTANCE = new DefaultParameters();

    private DefaultParameters() {
    }

    public final List<EvaluationParameter> getDefaults() {
        return CollectionsKt.listOf((Object[]) new EvaluationParameter[]{new EvaluationParameter("param_quantity", "Cantidad", "¿Es una porción adecuada?", true, 0, 1.0f), new EvaluationParameter("param_quality", "Calidad nutritiva", "¿Parece equilibrado y nutritivo?", true, 1, 1.0f), new EvaluationParameter("param_presentation", "Presentación", "¿Tiene buena pinta?", true, 2, 1.0f), new EvaluationParameter("param_adequacy", "Adecuación del plato", "¿Es apropiado para este momento del día?", true, 3, 1.0f)});
    }
}
