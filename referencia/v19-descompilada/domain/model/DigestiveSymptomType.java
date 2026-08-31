package com.foodrankchallenge.domain.model;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DigestiveSymptomRecord.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/foodrankchallenge/domain/model/DigestiveSymptomType;", "", Constants.ScionAnalytics.PARAM_LABEL, "", "emoji", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getEmoji", "BLOATING", "GAS", "ABDOMINAL_PAIN", "DIARRHEA", "CONSTIPATION", "REFLUX", "NAUSEA", "HEAVINESS", "URGENCY", "RUMBLING", "CRAMPS", "OTHER", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum DigestiveSymptomType {
    BLOATING("Hinchazón", "\u1fac3"),
    GAS("Gases", "💨"),
    ABDOMINAL_PAIN("Dolor abdominal", "😣"),
    DIARRHEA("Diarrea", "🚿"),
    CONSTIPATION("Estreñimiento", "⏳"),
    REFLUX("Reflujo", "🔥"),
    NAUSEA("Náuseas", "🤢"),
    HEAVINESS("Pesadez", "🏋️"),
    URGENCY("Urgencia", "⚡"),
    RUMBLING("Ruidos", "📢"),
    CRAMPS("Cólicos", "⚡"),
    OTHER("Otro", "📋");

    private final String emoji;
    private final String label;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    DigestiveSymptomType(String str, String str2) {
        this.label = str;
        this.emoji = str2;
    }

    public static EnumEntries<DigestiveSymptomType> getEntries() {
        return $ENTRIES;
    }

    public final String getEmoji() {
        return this.emoji;
    }

    public final String getLabel() {
        return this.label;
    }
}
