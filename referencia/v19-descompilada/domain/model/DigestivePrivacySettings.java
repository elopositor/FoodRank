package com.foodrankchallenge.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigestivePrivacySettings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003Jy\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006/"}, d2 = {"Lcom/foodrankchallenge/domain/model/DigestivePrivacySettings;", "", "shareWithPartner", "", "partnerUserId", "", "shareMeals", "shareMealPhotos", "shareSymptoms", "shareBowelCount", "shareBristol", "shareBowelPhotos", "shareGas", "shareStatistics", "shareComments", "<init>", "(ZLjava/lang/String;ZZZZZZZZZ)V", "getShareWithPartner", "()Z", "getPartnerUserId", "()Ljava/lang/String;", "getShareMeals", "getShareMealPhotos", "getShareSymptoms", "getShareBowelCount", "getShareBristol", "getShareBowelPhotos", "getShareGas", "getShareStatistics", "getShareComments", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigestivePrivacySettings {
    public static final int $stable = 0;
    private final String partnerUserId;
    private final boolean shareBowelCount;
    private final boolean shareBowelPhotos;
    private final boolean shareBristol;
    private final boolean shareComments;
    private final boolean shareGas;
    private final boolean shareMealPhotos;
    private final boolean shareMeals;
    private final boolean shareStatistics;
    private final boolean shareSymptoms;
    private final boolean shareWithPartner;

    public DigestivePrivacySettings() {
        this(false, null, false, false, false, false, false, false, false, false, false, 2047, null);
    }

    public DigestivePrivacySettings(boolean z, String str, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.shareWithPartner = z;
        this.partnerUserId = str;
        this.shareMeals = z2;
        this.shareMealPhotos = z3;
        this.shareSymptoms = z4;
        this.shareBowelCount = z5;
        this.shareBristol = z6;
        this.shareBowelPhotos = z7;
        this.shareGas = z8;
        this.shareStatistics = z9;
        this.shareComments = z10;
    }

    public /* synthetic */ DigestivePrivacySettings(boolean z, String str, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? false : z4, (i & 32) != 0 ? false : z5, (i & 64) != 0 ? false : z6, (i & 128) != 0 ? false : z7, (i & 256) != 0 ? false : z8, (i & 512) != 0 ? false : z9, (i & 1024) == 0 ? z10 : false);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShareWithPartner() {
        return this.shareWithPartner;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getShareStatistics() {
        return this.shareStatistics;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getShareComments() {
        return this.shareComments;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPartnerUserId() {
        return this.partnerUserId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShareMeals() {
        return this.shareMeals;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShareMealPhotos() {
        return this.shareMealPhotos;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShareSymptoms() {
        return this.shareSymptoms;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShareBowelCount() {
        return this.shareBowelCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShareBristol() {
        return this.shareBristol;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getShareBowelPhotos() {
        return this.shareBowelPhotos;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getShareGas() {
        return this.shareGas;
    }

    public final DigestivePrivacySettings copy(boolean shareWithPartner, String partnerUserId, boolean shareMeals, boolean shareMealPhotos, boolean shareSymptoms, boolean shareBowelCount, boolean shareBristol, boolean shareBowelPhotos, boolean shareGas, boolean shareStatistics, boolean shareComments) {
        return new DigestivePrivacySettings(shareWithPartner, partnerUserId, shareMeals, shareMealPhotos, shareSymptoms, shareBowelCount, shareBristol, shareBowelPhotos, shareGas, shareStatistics, shareComments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigestivePrivacySettings)) {
            return false;
        }
        DigestivePrivacySettings digestivePrivacySettings = (DigestivePrivacySettings) other;
        return this.shareWithPartner == digestivePrivacySettings.shareWithPartner && Intrinsics.areEqual(this.partnerUserId, digestivePrivacySettings.partnerUserId) && this.shareMeals == digestivePrivacySettings.shareMeals && this.shareMealPhotos == digestivePrivacySettings.shareMealPhotos && this.shareSymptoms == digestivePrivacySettings.shareSymptoms && this.shareBowelCount == digestivePrivacySettings.shareBowelCount && this.shareBristol == digestivePrivacySettings.shareBristol && this.shareBowelPhotos == digestivePrivacySettings.shareBowelPhotos && this.shareGas == digestivePrivacySettings.shareGas && this.shareStatistics == digestivePrivacySettings.shareStatistics && this.shareComments == digestivePrivacySettings.shareComments;
    }

    public final String getPartnerUserId() {
        return this.partnerUserId;
    }

    public final boolean getShareBowelCount() {
        return this.shareBowelCount;
    }

    public final boolean getShareBowelPhotos() {
        return this.shareBowelPhotos;
    }

    public final boolean getShareBristol() {
        return this.shareBristol;
    }

    public final boolean getShareComments() {
        return this.shareComments;
    }

    public final boolean getShareGas() {
        return this.shareGas;
    }

    public final boolean getShareMealPhotos() {
        return this.shareMealPhotos;
    }

    public final boolean getShareMeals() {
        return this.shareMeals;
    }

    public final boolean getShareStatistics() {
        return this.shareStatistics;
    }

    public final boolean getShareSymptoms() {
        return this.shareSymptoms;
    }

    public final boolean getShareWithPartner() {
        return this.shareWithPartner;
    }

    public int hashCode() {
        return (((((((((((((((((((Boolean.hashCode(this.shareWithPartner) * 31) + (this.partnerUserId == null ? 0 : this.partnerUserId.hashCode())) * 31) + Boolean.hashCode(this.shareMeals)) * 31) + Boolean.hashCode(this.shareMealPhotos)) * 31) + Boolean.hashCode(this.shareSymptoms)) * 31) + Boolean.hashCode(this.shareBowelCount)) * 31) + Boolean.hashCode(this.shareBristol)) * 31) + Boolean.hashCode(this.shareBowelPhotos)) * 31) + Boolean.hashCode(this.shareGas)) * 31) + Boolean.hashCode(this.shareStatistics)) * 31) + Boolean.hashCode(this.shareComments);
    }

    public String toString() {
        return "DigestivePrivacySettings(shareWithPartner=" + this.shareWithPartner + ", partnerUserId=" + this.partnerUserId + ", shareMeals=" + this.shareMeals + ", shareMealPhotos=" + this.shareMealPhotos + ", shareSymptoms=" + this.shareSymptoms + ", shareBowelCount=" + this.shareBowelCount + ", shareBristol=" + this.shareBristol + ", shareBowelPhotos=" + this.shareBowelPhotos + ", shareGas=" + this.shareGas + ", shareStatistics=" + this.shareStatistics + ", shareComments=" + this.shareComments + ")";
    }
}
