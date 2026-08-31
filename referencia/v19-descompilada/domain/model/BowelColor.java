package com.foodrankchallenge.domain.model;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: BowelMovementRecord.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/foodrankchallenge/domain/model/BowelColor;", "", Constants.ScionAnalytics.PARAM_LABEL, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "BROWN", "DARK_BROWN", "YELLOW", "GREEN", "RED_BRIGHT", "BLACK", "PALE", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum BowelColor {
    BROWN("Marrón (normal)"),
    DARK_BROWN("Marrón oscuro"),
    YELLOW("Amarillo"),
    GREEN("Verde"),
    RED_BRIGHT("Rojo brillante"),
    BLACK("Negro"),
    PALE("Pálido/blanquecino");

    private final String label;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    BowelColor(String str) {
        this.label = str;
    }

    public static EnumEntries<BowelColor> getEntries() {
        return $ENTRIES;
    }

    public final String getLabel() {
        return this.label;
    }
}
