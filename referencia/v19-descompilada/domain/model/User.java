package com.foodrankchallenge.domain.model;

import androidx.autofill.HintConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: User.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016¨\u0006#"}, d2 = {"Lcom/foodrankchallenge/domain/model/User;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "profilePhotoUrl", "createdAt", "Ljava/util/Date;", "stats", "Lcom/foodrankchallenge/domain/model/UserStats;", "isAdmin", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Lcom/foodrankchallenge/domain/model/UserStats;Z)V", "getId", "()Ljava/lang/String;", "getName", "getProfilePhotoUrl", "getCreatedAt", "()Ljava/util/Date;", "getStats", "()Lcom/foodrankchallenge/domain/model/UserStats;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class User {
    public static final int $stable = 8;
    private final Date createdAt;
    private final String id;
    private final boolean isAdmin;
    private final String name;
    private final String profilePhotoUrl;
    private final UserStats stats;

    public User() {
        this(null, null, null, null, null, false, 63, null);
    }

    public User(String id, String name, String str, Date createdAt, UserStats stats, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(stats, "stats");
        this.id = id;
        this.name = name;
        this.profilePhotoUrl = str;
        this.createdAt = createdAt;
        this.stats = stats;
        this.isAdmin = z;
    }

    public /* synthetic */ User(String str, String str2, String str3, Date date, UserStats userStats, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) == 0 ? str2 : "", (i & 4) != 0 ? null : str3, (i & 8) != 0 ? new Date() : date, (i & 16) != 0 ? new UserStats(0, 0, 0, 0.0d, 0.0d, 0.0d, 63, null) : userStats, (i & 32) != 0 ? false : z);
    }

    public static /* synthetic */ User copy$default(User user, String str, String str2, String str3, Date date, UserStats userStats, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = user.id;
        }
        if ((i & 2) != 0) {
            str2 = user.name;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = user.profilePhotoUrl;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            date = user.createdAt;
        }
        Date date2 = date;
        if ((i & 16) != 0) {
            userStats = user.stats;
        }
        UserStats userStats2 = userStats;
        if ((i & 32) != 0) {
            z = user.isAdmin;
        }
        return user.copy(str, str4, str5, date2, userStats2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProfilePhotoUrl() {
        return this.profilePhotoUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UserStats getStats() {
        return this.stats;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsAdmin() {
        return this.isAdmin;
    }

    public final User copy(String id, String name, String profilePhotoUrl, Date createdAt, UserStats stats, boolean isAdmin) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(stats, "stats");
        return new User(id, name, profilePhotoUrl, createdAt, stats, isAdmin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof User)) {
            return false;
        }
        User user = (User) other;
        return Intrinsics.areEqual(this.id, user.id) && Intrinsics.areEqual(this.name, user.name) && Intrinsics.areEqual(this.profilePhotoUrl, user.profilePhotoUrl) && Intrinsics.areEqual(this.createdAt, user.createdAt) && Intrinsics.areEqual(this.stats, user.stats) && this.isAdmin == user.isAdmin;
    }

    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProfilePhotoUrl() {
        return this.profilePhotoUrl;
    }

    public final UserStats getStats() {
        return this.stats;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + (this.profilePhotoUrl == null ? 0 : this.profilePhotoUrl.hashCode())) * 31) + this.createdAt.hashCode()) * 31) + this.stats.hashCode()) * 31) + Boolean.hashCode(this.isAdmin);
    }

    public final boolean isAdmin() {
        return this.isAdmin;
    }

    public String toString() {
        return "User(id=" + this.id + ", name=" + this.name + ", profilePhotoUrl=" + this.profilePhotoUrl + ", createdAt=" + this.createdAt + ", stats=" + this.stats + ", isAdmin=" + this.isAdmin + ")";
    }
}
