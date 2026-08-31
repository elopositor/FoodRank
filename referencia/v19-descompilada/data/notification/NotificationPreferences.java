package com.foodrankchallenge.data.notification;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.hilt.android.qualifiers.ApplicationContext;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationPreferences.kt */
/* JADX INFO: loaded from: classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R$\u0010\u0018\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR$\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0014R$\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014¨\u0006!"}, d2 = {"Lcom/foodrankchallenge/data/notification/NotificationPreferences;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "v", "", "wellnessEnabled", "getWellnessEnabled", "()Z", "setWellnessEnabled", "(Z)V", "", "wellnessHour", "getWellnessHour", "()I", "setWellnessHour", "(I)V", "wellnessMinute", "getWellnessMinute", "setWellnessMinute", "moodEnabled", "getMoodEnabled", "setMoodEnabled", "moodHour", "getMoodHour", "setMoodHour", "moodMinute", "getMoodMinute", "setMoodMinute", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationPreferences {
    public static final int $stable = 8;
    private final SharedPreferences prefs;

    @Inject
    public NotificationPreferences(@ApplicationContext Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("notif_prefs", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
    }

    public final boolean getMoodEnabled() {
        return this.prefs.getBoolean("mood_enabled", false);
    }

    public final int getMoodHour() {
        return this.prefs.getInt("mood_hour", 8);
    }

    public final int getMoodMinute() {
        return this.prefs.getInt("mood_minute", 0);
    }

    public final boolean getWellnessEnabled() {
        return this.prefs.getBoolean("wellness_enabled", false);
    }

    public final int getWellnessHour() {
        return this.prefs.getInt("wellness_hour", 22);
    }

    public final int getWellnessMinute() {
        return this.prefs.getInt("wellness_minute", 0);
    }

    public final void setMoodEnabled(boolean z) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putBoolean("mood_enabled", z);
        editorEdit.apply();
    }

    public final void setMoodHour(int i) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putInt("mood_hour", i);
        editorEdit.apply();
    }

    public final void setMoodMinute(int i) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putInt("mood_minute", i);
        editorEdit.apply();
    }

    public final void setWellnessEnabled(boolean z) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putBoolean("wellness_enabled", z);
        editorEdit.apply();
    }

    public final void setWellnessHour(int i) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putInt("wellness_hour", i);
        editorEdit.apply();
    }

    public final void setWellnessMinute(int i) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putInt("wellness_minute", i);
        editorEdit.apply();
    }
}
