package com.foodrankchallenge.domain.model;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PimpleMarker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/foodrankchallenge/domain/model/PimpleType;", "", Constants.ScionAnalytics.PARAM_LABEL, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "INTERNAL", "WHITEHEAD", "SURFACE", "RED_INFLAMED", "PAINFUL", "SMALL", "LARGE", "BLACKHEAD", "DEVELOPING", "HEALING", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum PimpleType {
    INTERNAL("Interno/profundo"),
    WHITEHEAD("Con punta blanca"),
    SURFACE("Superficial sin punta"),
    RED_INFLAMED("Rojo/inflamado"),
    PAINFUL("Doloroso"),
    SMALL("Pequeño"),
    LARGE("Grande"),
    BLACKHEAD("Punto negro"),
    DEVELOPING("En desarrollo"),
    HEALING("En curación");

    private final String label;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    PimpleType(String str) {
        this.label = str;
    }

    public static EnumEntries<PimpleType> getEntries() {
        return $ENTRIES;
    }

    public final String getLabel() {
        return this.label;
    }
}
