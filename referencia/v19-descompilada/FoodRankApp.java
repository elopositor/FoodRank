package com.foodrankchallenge;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import coil.Coil;
import coil.ImageLoader;
import com.foodrankchallenge.data.notification.NotificationReceiver;
import com.foodrankchallenge.data.notification.NotificationScheduler;
import com.foodrankchallenge.data.notification.PendingEvaluationNotifier;
import dagger.hilt.android.HiltAndroidApp;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: FoodRankApp.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002¨\u0006\b"}, d2 = {"Lcom/foodrankchallenge/FoodRankApp;", "Landroid/app/Application;", "<init>", "()V", "onCreate", "", "initCoil", "createNotificationChannels", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
@HiltAndroidApp
public final class FoodRankApp extends Hilt_FoodRankApp {
    public static final int $stable = 0;

    private final void createNotificationChannels() {
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        NotificationChannel notificationChannel = new NotificationChannel(NotificationReceiver.CHANNEL_WELLNESS, "Seguimiento bienestar", 3);
        notificationChannel.setDescription("Recordatorio diario de registro de bienestar");
        notificationManager.createNotificationChannel(notificationChannel);
        NotificationChannel notificationChannel2 = new NotificationChannel(NotificationReceiver.CHANNEL_MOOD, "Como me siento", 3);
        notificationChannel2.setDescription("Recordatorio de registro de estado de animo");
        notificationManager.createNotificationChannel(notificationChannel2);
        NotificationChannel notificationChannel3 = new NotificationChannel(PendingEvaluationNotifier.CHANNEL_ID, PendingEvaluationNotifier.CHANNEL_NAME, 3);
        notificationChannel3.setDescription("Aviso cuando hay comidas pendientes de evaluar");
        notificationManager.createNotificationChannel(notificationChannel3);
    }

    private final void initCoil() {
        Coil.setImageLoader(new ImageLoader.Builder(this).okHttpClient(new Function0() { // from class: com.foodrankchallenge.FoodRankApp$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FoodRankApp.initCoil$lambda$0();
            }
        }).crossfade(true).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient initCoil$lambda$0() {
        return new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).build();
    }

    @Override // com.foodrankchallenge.Hilt_FoodRankApp, android.app.Application
    public void onCreate() {
        super.onCreate();
        initCoil();
        createNotificationChannels();
        NotificationScheduler.schedulePendingCheck$default(new NotificationScheduler(this), 0, 0, 3, null);
    }
}
