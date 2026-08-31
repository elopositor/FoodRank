package com.foodrankchallenge.ui.screens.profile;

import com.foodrankchallenge.domain.model.User;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileViewModel.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J{\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\fHÆ\u0001J\u0013\u0010*\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\fHÖ\u0001J\t\u0010-\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0017R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001a¨\u0006."}, d2 = {"Lcom/foodrankchallenge/ui/screens/profile/ProfileUiState;", "", "user", "Lcom/foodrankchallenge/domain/model/User;", "stats", "", "", "isLoading", "", "isUploadingPhoto", "wellnessEnabled", "wellnessHour", "", "wellnessMinute", "moodEnabled", "moodHour", "moodMinute", "<init>", "(Lcom/foodrankchallenge/domain/model/User;Ljava/util/Map;ZZZIIZII)V", "getUser", "()Lcom/foodrankchallenge/domain/model/User;", "getStats", "()Ljava/util/Map;", "()Z", "getWellnessEnabled", "getWellnessHour", "()I", "getWellnessMinute", "getMoodEnabled", "getMoodHour", "getMoodMinute", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProfileUiState {
    public static final int $stable = 8;
    private final boolean isLoading;
    private final boolean isUploadingPhoto;
    private final boolean moodEnabled;
    private final int moodHour;
    private final int moodMinute;
    private final Map<String, Object> stats;
    private final User user;
    private final boolean wellnessEnabled;
    private final int wellnessHour;
    private final int wellnessMinute;

    public ProfileUiState() {
        this(null, null, false, false, false, 0, 0, false, 0, 0, 1023, null);
    }

    public ProfileUiState(User user, Map<String, ? extends Object> stats, boolean z, boolean z2, boolean z3, int i, int i2, boolean z4, int i3, int i4) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        this.user = user;
        this.stats = stats;
        this.isLoading = z;
        this.isUploadingPhoto = z2;
        this.wellnessEnabled = z3;
        this.wellnessHour = i;
        this.wellnessMinute = i2;
        this.moodEnabled = z4;
        this.moodHour = i3;
        this.moodMinute = i4;
    }

    public /* synthetic */ ProfileUiState(User user, Map map, boolean z, boolean z2, boolean z3, int i, int i2, boolean z4, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? null : user, (i5 & 2) != 0 ? MapsKt.emptyMap() : map, (i5 & 4) != 0 ? true : z, (i5 & 8) != 0 ? false : z2, (i5 & 16) != 0 ? false : z3, (i5 & 32) != 0 ? 22 : i, (i5 & 64) != 0 ? 0 : i2, (i5 & 128) != 0 ? false : z4, (i5 & 256) != 0 ? 8 : i3, (i5 & 512) == 0 ? i4 : 0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final User getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getMoodMinute() {
        return this.moodMinute;
    }

    public final Map<String, Object> component2() {
        return this.stats;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsUploadingPhoto() {
        return this.isUploadingPhoto;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getWellnessEnabled() {
        return this.wellnessEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getWellnessHour() {
        return this.wellnessHour;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getWellnessMinute() {
        return this.wellnessMinute;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getMoodEnabled() {
        return this.moodEnabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getMoodHour() {
        return this.moodHour;
    }

    public final ProfileUiState copy(User user, Map<String, ? extends Object> stats, boolean isLoading, boolean isUploadingPhoto, boolean wellnessEnabled, int wellnessHour, int wellnessMinute, boolean moodEnabled, int moodHour, int moodMinute) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        return new ProfileUiState(user, stats, isLoading, isUploadingPhoto, wellnessEnabled, wellnessHour, wellnessMinute, moodEnabled, moodHour, moodMinute);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileUiState)) {
            return false;
        }
        ProfileUiState profileUiState = (ProfileUiState) other;
        return Intrinsics.areEqual(this.user, profileUiState.user) && Intrinsics.areEqual(this.stats, profileUiState.stats) && this.isLoading == profileUiState.isLoading && this.isUploadingPhoto == profileUiState.isUploadingPhoto && this.wellnessEnabled == profileUiState.wellnessEnabled && this.wellnessHour == profileUiState.wellnessHour && this.wellnessMinute == profileUiState.wellnessMinute && this.moodEnabled == profileUiState.moodEnabled && this.moodHour == profileUiState.moodHour && this.moodMinute == profileUiState.moodMinute;
    }

    public final boolean getMoodEnabled() {
        return this.moodEnabled;
    }

    public final int getMoodHour() {
        return this.moodHour;
    }

    public final int getMoodMinute() {
        return this.moodMinute;
    }

    public final Map<String, Object> getStats() {
        return this.stats;
    }

    public final User getUser() {
        return this.user;
    }

    public final boolean getWellnessEnabled() {
        return this.wellnessEnabled;
    }

    public final int getWellnessHour() {
        return this.wellnessHour;
    }

    public final int getWellnessMinute() {
        return this.wellnessMinute;
    }

    public int hashCode() {
        return ((((((((((((((((((this.user == null ? 0 : this.user.hashCode()) * 31) + this.stats.hashCode()) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.isUploadingPhoto)) * 31) + Boolean.hashCode(this.wellnessEnabled)) * 31) + Integer.hashCode(this.wellnessHour)) * 31) + Integer.hashCode(this.wellnessMinute)) * 31) + Boolean.hashCode(this.moodEnabled)) * 31) + Integer.hashCode(this.moodHour)) * 31) + Integer.hashCode(this.moodMinute);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isUploadingPhoto() {
        return this.isUploadingPhoto;
    }

    public String toString() {
        return "ProfileUiState(user=" + this.user + ", stats=" + this.stats + ", isLoading=" + this.isLoading + ", isUploadingPhoto=" + this.isUploadingPhoto + ", wellnessEnabled=" + this.wellnessEnabled + ", wellnessHour=" + this.wellnessHour + ", wellnessMinute=" + this.wellnessMinute + ", moodEnabled=" + this.moodEnabled + ", moodHour=" + this.moodHour + ", moodMinute=" + this.moodMinute + ")";
    }
}
