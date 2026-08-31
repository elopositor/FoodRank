package com.foodrankchallenge.data.remote;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.foodrankchallenge.MainActivity;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FoodRankMessagingService.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¨\u0006\u000f"}, d2 = {"Lcom/foodrankchallenge/data/remote/FoodRankMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "onMessageReceived", "", "message", "Lcom/google/firebase/messaging/RemoteMessage;", "onNewToken", "token", "", "showNotification", "title", "body", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FoodRankMessagingService extends FirebaseMessagingService {
    public static final int $stable = 0;
    public static final String CHANNEL_ID = "food_rank_notifications";
    public static final String CHANNEL_NAME = "Food Rank Challenge";

    private final void showNotification(String title, String body) {
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        notificationManager.createNotificationChannel(new NotificationChannel(CHANNEL_ID, CHANNEL_NAME, 3));
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.setFlags(268468224);
        Notification notificationBuild = new NotificationCompat.Builder(this, CHANNEL_ID).setContentTitle(title).setContentText(body).setSmallIcon(R.drawable.ic_dialog_info).setAutoCancel(true).setContentIntent(PendingIntent.getActivity(this, 0, intent, 201326592)).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        notificationManager.notify((int) System.currentTimeMillis(), notificationBuild);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage message) {
        String title;
        String body;
        Intrinsics.checkNotNullParameter(message, "message");
        super.onMessageReceived(message);
        RemoteMessage.Notification notification = message.getNotification();
        if ((notification == null || (title = notification.getTitle()) == null) && (title = message.getData().get("title")) == null) {
            return;
        }
        RemoteMessage.Notification notification2 = message.getNotification();
        if ((notification2 == null || (body = notification2.getBody()) == null) && (body = message.getData().get("body")) == null) {
            return;
        }
        showNotification(title, body);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        super.onNewToken(token);
    }
}
