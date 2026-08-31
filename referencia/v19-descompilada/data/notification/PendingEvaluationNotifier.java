package com.foodrankchallenge.data.notification;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.core.app.NotificationCompat;
import com.foodrankchallenge.MainActivity;
import com.foodrankchallenge.R;
import dagger.hilt.android.qualifiers.ApplicationContext;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingEvaluationNotifier.kt */
/* JADX INFO: loaded from: classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/foodrankchallenge/data/notification/PendingEvaluationNotifier;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getPrefs", "()Landroid/content/SharedPreferences;", "prefs$delegate", "Lkotlin/Lazy;", "onPendingCountUpdated", "", "count", "", "getLastKnownCount", "showNotification", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PendingEvaluationNotifier {
    public static final String CHANNEL_ID = "channel_pending_evaluations";
    public static final String CHANNEL_NAME = "Evaluaciones pendientes";
    public static final String EXTRA_OPEN_PENDING = "open_pending";
    private static final String KEY_LAST_COUNT = "last_known_count";
    private static final String KEY_LAST_NOTIFIED = "last_notified_count";
    private static final int NOTIF_ID = 2001;
    private final Context context;

    /* JADX INFO: renamed from: prefs$delegate, reason: from kotlin metadata */
    private final Lazy prefs;
    public static final int $stable = 8;

    @Inject
    public PendingEvaluationNotifier(@ApplicationContext Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.prefs = LazyKt.lazy(new Function0() { // from class: com.foodrankchallenge.data.notification.PendingEvaluationNotifier$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PendingEvaluationNotifier.prefs_delegate$lambda$0(this.f$0);
            }
        });
    }

    private final SharedPreferences getPrefs() {
        return (SharedPreferences) this.prefs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences prefs_delegate$lambda$0(PendingEvaluationNotifier pendingEvaluationNotifier) {
        return pendingEvaluationNotifier.context.getSharedPreferences("pending_eval_notif", 0);
    }

    public final int getLastKnownCount() {
        return getPrefs().getInt(KEY_LAST_COUNT, 0);
    }

    public final void onPendingCountUpdated(int count) {
        int i = getPrefs().getInt(KEY_LAST_NOTIFIED, 0);
        SharedPreferences prefs = getPrefs();
        Intrinsics.checkNotNullExpressionValue(prefs, "<get-prefs>(...)");
        SharedPreferences.Editor editorEdit = prefs.edit();
        editorEdit.putInt(KEY_LAST_COUNT, count);
        editorEdit.apply();
        if (count == 0) {
            SharedPreferences prefs2 = getPrefs();
            Intrinsics.checkNotNullExpressionValue(prefs2, "<get-prefs>(...)");
            SharedPreferences.Editor editorEdit2 = prefs2.edit();
            editorEdit2.putInt(KEY_LAST_NOTIFIED, 0);
            editorEdit2.apply();
            Object systemService = this.context.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).cancel(NOTIF_ID);
            return;
        }
        if (count > i) {
            showNotification(count);
            SharedPreferences prefs3 = getPrefs();
            Intrinsics.checkNotNullExpressionValue(prefs3, "<get-prefs>(...)");
            SharedPreferences.Editor editorEdit3 = prefs3.edit();
            editorEdit3.putInt(KEY_LAST_NOTIFIED, count);
            editorEdit3.apply();
        }
    }

    public final void showNotification(int count) {
        Object systemService = this.context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        Intent intent = new Intent(this.context, (Class<?>) MainActivity.class);
        intent.setFlags(268468224);
        intent.putExtra(EXTRA_OPEN_PENDING, true);
        PendingIntent activity = PendingIntent.getActivity(this.context, NOTIF_ID, intent, 201326592);
        String str = count == 1 ? "Hay 1 comida esperando tu valoración" : "Hay " + count + " comidas esperando tu valoración";
        Notification notificationBuild = new NotificationCompat.Builder(this.context, CHANNEL_ID).setSmallIcon(R.mipmap.ic_launcher).setContentTitle("Comidas pendientes de evaluar").setContentText(str).setStyle(new NotificationCompat.BigTextStyle().bigText(str)).setPriority(0).setContentIntent(activity).setAutoCancel(true).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        notificationManager.notify(NOTIF_ID, notificationBuild);
    }
}
