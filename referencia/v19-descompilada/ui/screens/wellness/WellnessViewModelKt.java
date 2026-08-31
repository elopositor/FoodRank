package com.foodrankchallenge.ui.screens.wellness;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: WellnessViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0015\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"todayStr", "", "kotlin.jvm.PlatformType", "()Ljava/lang/String;", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class WellnessViewModelKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String todayStr() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
    }
}
