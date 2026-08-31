package com.foodrankchallenge.domain.model;

import com.google.firebase.messaging.Constants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BowelMovementRecord.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016"}, d2 = {"Lcom/foodrankchallenge/domain/model/BristolType;", "", "scale", "", Constants.ScionAnalytics.PARAM_LABEL, "", "description", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getScale", "()I", "getLabel", "()Ljava/lang/String;", "getDescription", "TYPE_1", "TYPE_2", "TYPE_3", "TYPE_4", "TYPE_5", "TYPE_6", "TYPE_7", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum BristolType {
    TYPE_1(1, "Tipo 1", "Bolitas duras separadas"),
    TYPE_2(2, "Tipo 2", "Salchicha grumosa y dura"),
    TYPE_3(3, "Tipo 3", "Salchicha con grietas"),
    TYPE_4(4, "Tipo 4", "Lisa y blanda (ideal)"),
    TYPE_5(5, "Tipo 5", "Trozos blandos con bordes definidos"),
    TYPE_6(6, "Tipo 6", "Pastosa, de bordes irregulares"),
    TYPE_7(7, "Tipo 7", "Completamente líquida");

    private final String description;
    private final String label;
    private final int scale;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: BowelMovementRecord.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/foodrankchallenge/domain/model/BristolType$Companion;", "", "<init>", "()V", "fromInt", "Lcom/foodrankchallenge/domain/model/BristolType;", "n", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BristolType fromInt(int n) {
            BristolType next;
            Iterator<BristolType> it = BristolType.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(next.getScale() == n));
            BristolType bristolType = next;
            return bristolType == null ? BristolType.TYPE_4 : bristolType;
        }
    }

    BristolType(int i, String str, String str2) {
        this.scale = i;
        this.label = str;
        this.description = str2;
    }

    public static EnumEntries<BristolType> getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getScale() {
        return this.scale;
    }
}
