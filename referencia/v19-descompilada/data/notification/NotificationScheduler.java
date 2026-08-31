package com.foodrankchallenge.data.notification;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.compose.material3.internal.CalendarModelKt;
import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import com.google.api.Endpoint;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.util.Calendar;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationScheduler.kt */
/* JADX INFO: loaded from: classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\tJ\u0016\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\tJ\u001a\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u0011\u001a\u00020\tJ(\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0018\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/foodrankchallenge/data/notification/NotificationScheduler;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "alarmManager", "Landroid/app/AlarmManager;", "scheduleWellness", "", "hour", "", "minute", "cancelWellness", "scheduleMood", "cancelMood", "schedulePendingCheck", "cancelPendingCheck", "schedule", "requestCode", "type", "", "cancel", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationScheduler {
    public static final int $stable = 8;
    private final AlarmManager alarmManager;
    private final Context context;

    @Inject
    public NotificationScheduler(@ApplicationContext Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        Object systemService = this.context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        this.alarmManager = (AlarmManager) systemService;
    }

    private final void cancel(int requestCode, String type) {
        Intent intent = new Intent(this.context, (Class<?>) NotificationReceiver.class);
        intent.putExtra(NotificationReceiver.EXTRA_TYPE, type);
        this.alarmManager.cancel(PendingIntent.getBroadcast(this.context, requestCode, intent, 201326592));
    }

    private final void schedule(int requestCode, String type, int hour, int minute) {
        Intent intent = new Intent(this.context, (Class<?>) NotificationReceiver.class);
        intent.putExtra(NotificationReceiver.EXTRA_TYPE, type);
        PendingIntent broadcast = PendingIntent.getBroadcast(this.context, requestCode, intent, 201326592);
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, hour);
        calendar.set(12, minute);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (calendar.before(Calendar.getInstance())) {
            calendar.add(6, 1);
        }
        if (Build.VERSION.SDK_INT < 31 || this.alarmManager.canScheduleExactAlarms()) {
            this.alarmManager.setRepeating(0, calendar.getTimeInMillis(), CalendarModelKt.MillisecondsIn24Hours, broadcast);
        } else {
            this.alarmManager.setInexactRepeating(0, calendar.getTimeInMillis(), CalendarModelKt.MillisecondsIn24Hours, broadcast);
        }
    }

    public static /* synthetic */ void schedulePendingCheck$default(NotificationScheduler notificationScheduler, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 12;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        notificationScheduler.schedulePendingCheck(i, i2);
    }

    public final void cancelMood() {
        cancel(LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, NotificationReceiver.TYPE_MOOD);
    }

    public final void cancelPendingCheck() {
        cancel(103, NotificationReceiver.TYPE_PENDING);
    }

    public final void cancelWellness() {
        cancel(Endpoint.TARGET_FIELD_NUMBER, NotificationReceiver.TYPE_WELLNESS);
    }

    public final void scheduleMood(int hour, int minute) {
        schedule(LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, NotificationReceiver.TYPE_MOOD, hour, minute);
    }

    public final void schedulePendingCheck(int hour, int minute) {
        schedule(103, NotificationReceiver.TYPE_PENDING, hour, minute);
    }

    public final void scheduleWellness(int hour, int minute) {
        schedule(Endpoint.TARGET_FIELD_NUMBER, NotificationReceiver.TYPE_WELLNESS, hour, minute);
    }
}
