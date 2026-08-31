package com.foodrankchallenge.data.notification;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.foodrankchallenge.MainActivity;
import com.foodrankchallenge.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationReceiver.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J8\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¨\u0006\u0013"}, d2 = {"Lcom/foodrankchallenge/data/notification/NotificationReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "showNotification", "id", "", "channelId", "", "title", "text", "emoji", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationReceiver extends BroadcastReceiver {
    public static final int $stable = 0;
    public static final String CHANNEL_MOOD = "channel_mood";
    public static final String CHANNEL_WELLNESS = "channel_wellness";
    public static final String EXTRA_TYPE = "notif_type";
    public static final String TYPE_MOOD = "mood";
    public static final String TYPE_PENDING = "pending_evaluations";
    public static final String TYPE_WELLNESS = "wellness";

    private final void showNotification(Context context, int id, String channelId, String title, String text, String emoji) {
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.setFlags(268468224);
        Notification notificationBuild = new NotificationCompat.Builder(context, channelId).setSmallIcon(R.mipmap.ic_launcher).setContentTitle(emoji + " " + title).setContentText(text).setStyle(new NotificationCompat.BigTextStyle().bigText(text)).setPriority(0).setContentIntent(PendingIntent.getActivity(context, id, intent, 201326592)).setAutoCancel(true).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(id, notificationBuild);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        PendingEvaluationNotifier pendingEvaluationNotifier;
        int lastKnownCount;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra(EXTRA_TYPE);
        if (stringExtra == null) {
        }
        switch (stringExtra.hashCode()) {
            case -420342747:
                if (stringExtra.equals(TYPE_WELLNESS)) {
                    showNotification(context, 1001, CHANNEL_WELLNESS, "Registro de bienestar", "¿Cómo ha ido el día? Registra tu sueño, estrés y energía", "🌙");
                    break;
                }
                break;
            case 3357431:
                if (stringExtra.equals(TYPE_MOOD)) {
                    showNotification(context, 1002, CHANNEL_MOOD, "¿Cómo te sientes hoy?", "Registra tu estado de ánimo y cómo te encuentras", "😊");
                    break;
                }
                break;
            case 798292259:
                if (stringExtra.equals("android.intent.action.BOOT_COMPLETED")) {
                    NotificationScheduler notificationScheduler = new NotificationScheduler(context);
                    NotificationPreferences notificationPreferences = new NotificationPreferences(context);
                    if (notificationPreferences.getWellnessEnabled()) {
                        notificationScheduler.scheduleWellness(notificationPreferences.getWellnessHour(), notificationPreferences.getWellnessMinute());
                    }
                    if (notificationPreferences.getMoodEnabled()) {
                        notificationScheduler.scheduleMood(notificationPreferences.getMoodHour(), notificationPreferences.getMoodMinute());
                    }
                    NotificationScheduler.schedulePendingCheck$default(notificationScheduler, 0, 0, 3, null);
                    break;
                }
                break;
            case 978656783:
                if (stringExtra.equals(TYPE_PENDING) && (lastKnownCount = (pendingEvaluationNotifier = new PendingEvaluationNotifier(context)).getLastKnownCount()) > 0) {
                    pendingEvaluationNotifier.showNotification(lastKnownCount);
                }
                break;
        }
    }
}
