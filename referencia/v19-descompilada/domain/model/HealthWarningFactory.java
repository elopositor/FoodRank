package com.foodrankchallenge.domain.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: HealthWarning.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\u0005¨\u0006\f"}, d2 = {"Lcom/foodrankchallenge/domain/model/HealthWarningFactory;", "", "<init>", "()V", "bloodInStool", "Lcom/foodrankchallenge/domain/model/HealthWarning;", "severePain", "persistentDiarrhea", "days", "", "severeConstipation", "noBowelMovement3Days", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HealthWarningFactory {
    public static final int $stable = 0;
    public static final HealthWarningFactory INSTANCE = new HealthWarningFactory();

    private HealthWarningFactory() {
    }

    public final HealthWarning bloodInStool() {
        return new HealthWarning(HealthWarningType.BLOOD_IN_STOOL, "Has registrado sangre en heces. Si persiste más de 1-2 días o se acompaña de otros síntomas, considera consultar a un médico. Esto no es un diagnóstico.", WarningSeverity.CONSULT_DOCTOR);
    }

    public final HealthWarning noBowelMovement3Days() {
        return new HealthWarning(HealthWarningType.NO_BOWEL_MOVEMENT_3_DAYS, "No se ha registrado ninguna deposición en los últimos 3 días. Si esto es inusual para ti, considera consultarlo con un profesional.", WarningSeverity.ATTENTION);
    }

    public final HealthWarning persistentDiarrhea(int days) {
        return new HealthWarning(HealthWarningType.PERSISTENT_DIARRHEA, "Se ha registrado un patrón de heces tipo 6-7 durante " + days + " días consecutivos. Posible relación observada con diarrea persistente. Esto no es un diagnóstico.", WarningSeverity.ATTENTION);
    }

    public final HealthWarning severeConstipation(int days) {
        return new HealthWarning(HealthWarningType.SEVERE_CONSTIPATION, "Se ha observado ausencia o heces tipo 1-2 durante " + days + " días consecutivos. Posible relación observada con estreñimiento. No es un diagnóstico médico.", WarningSeverity.ATTENTION);
    }

    public final HealthWarning severePain() {
        return new HealthWarning(HealthWarningType.SEVERE_PAIN, "Se ha observado dolor intenso (≥8/10) repetido. Patrón compatible con posible inflamación. No es un diagnóstico médico.", WarningSeverity.ATTENTION);
    }
}
