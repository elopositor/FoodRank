package com.foodrankchallenge.data.remote.model;

import androidx.autofill.HintConstants;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.DocumentId;
import com.google.firebase.firestore.ServerTimestamp;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirestoreModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/foodrankchallenge/data/remote/model/UserDto;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "profilePhotoUrl", "isAdmin", "", "createdAt", "Lcom/google/firebase/Timestamp;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/google/firebase/Timestamp;)V", "getId", "()Ljava/lang/String;", "getName", "getProfilePhotoUrl", "()Z", "getCreatedAt", "()Lcom/google/firebase/Timestamp;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserDto {
    public static final int $stable = 8;

    @ServerTimestamp
    private final Timestamp createdAt;

    @DocumentId
    private final String id;
    private final boolean isAdmin;
    private final String name;
    private final String profilePhotoUrl;

    public UserDto() {
        this(null, null, null, false, null, 31, null);
    }

    public UserDto(String id, String name, String str, boolean z, Timestamp timestamp) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id;
        this.name = name;
        this.profilePhotoUrl = str;
        this.isAdmin = z;
        this.createdAt = timestamp;
    }

    public /* synthetic */ UserDto(String str, String str2, String str3, boolean z, Timestamp timestamp, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) == 0 ? str2 : "", (i & 4) != 0 ? null : str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : timestamp);
    }

    public static /* synthetic */ UserDto copy$default(UserDto userDto, String str, String str2, String str3, boolean z, Timestamp timestamp, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userDto.id;
        }
        if ((i & 2) != 0) {
            str2 = userDto.name;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = userDto.profilePhotoUrl;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            z = userDto.isAdmin;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            timestamp = userDto.createdAt;
        }
        return userDto.copy(str, str4, str5, z2, timestamp);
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
    public final boolean getIsAdmin() {
        return this.isAdmin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    public final UserDto copy(String id, String name, String profilePhotoUrl, boolean isAdmin, Timestamp createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        return new UserDto(id, name, profilePhotoUrl, isAdmin, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDto)) {
            return false;
        }
        UserDto userDto = (UserDto) other;
        return Intrinsics.areEqual(this.id, userDto.id) && Intrinsics.areEqual(this.name, userDto.name) && Intrinsics.areEqual(this.profilePhotoUrl, userDto.profilePhotoUrl) && this.isAdmin == userDto.isAdmin && Intrinsics.areEqual(this.createdAt, userDto.createdAt);
    }

    public final Timestamp getCreatedAt() {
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

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + (this.profilePhotoUrl == null ? 0 : this.profilePhotoUrl.hashCode())) * 31) + Boolean.hashCode(this.isAdmin)) * 31) + (this.createdAt != null ? this.createdAt.hashCode() : 0);
    }

    public final boolean isAdmin() {
        return this.isAdmin;
    }

    public String toString() {
        return "UserDto(id=" + this.id + ", name=" + this.name + ", profilePhotoUrl=" + this.profilePhotoUrl + ", isAdmin=" + this.isAdmin + ", createdAt=" + this.createdAt + ")";
    }
}
