package com.foodrankchallenge.ui.navigation;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Screen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u000e\u000f\u0010B!\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u0082\u0001\u0003\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/foodrankchallenge/ui/navigation/BottomNavItem;", "", "screen", "Lcom/foodrankchallenge/ui/navigation/Screen;", Constants.ScionAnalytics.PARAM_LABEL, "", "iconName", "<init>", "(Lcom/foodrankchallenge/ui/navigation/Screen;Ljava/lang/String;Ljava/lang/String;)V", "getScreen", "()Lcom/foodrankchallenge/ui/navigation/Screen;", "getLabel", "()Ljava/lang/String;", "getIconName", "Feed", "Rankings", "Profile", "Lcom/foodrankchallenge/ui/navigation/BottomNavItem$Feed;", "Lcom/foodrankchallenge/ui/navigation/BottomNavItem$Profile;", "Lcom/foodrankchallenge/ui/navigation/BottomNavItem$Rankings;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BottomNavItem {
    public static final int $stable = 0;
    private final String iconName;
    private final String label;
    private final Screen screen;

    /* JADX INFO: compiled from: Screen.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/foodrankchallenge/ui/navigation/BottomNavItem$Feed;", "Lcom/foodrankchallenge/ui/navigation/BottomNavItem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Feed extends BottomNavItem {
        public static final int $stable = 0;
        public static final Feed INSTANCE = new Feed();

        private Feed() {
            super(Screen.Feed.INSTANCE, "Inicio", "Home", null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Feed)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1572740803;
        }

        public String toString() {
            return "Feed";
        }
    }

    /* JADX INFO: compiled from: Screen.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/foodrankchallenge/ui/navigation/BottomNavItem$Profile;", "Lcom/foodrankchallenge/ui/navigation/BottomNavItem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Profile extends BottomNavItem {
        public static final int $stable = 0;
        public static final Profile INSTANCE = new Profile();

        private Profile() {
            super(Screen.Profile.INSTANCE, "Mi perfil", "Person", null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Profile)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 389710436;
        }

        public String toString() {
            return "Profile";
        }
    }

    /* JADX INFO: compiled from: Screen.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/foodrankchallenge/ui/navigation/BottomNavItem$Rankings;", "Lcom/foodrankchallenge/ui/navigation/BottomNavItem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Rankings extends BottomNavItem {
        public static final int $stable = 0;
        public static final Rankings INSTANCE = new Rankings();

        private Rankings() {
            super(Screen.Rankings.INSTANCE, "Ranking", "EmojiEvents", null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rankings)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 455072162;
        }

        public String toString() {
            return "Rankings";
        }
    }

    private BottomNavItem(Screen screen, String str, String str2) {
        this.screen = screen;
        this.label = str;
        this.iconName = str2;
    }

    public /* synthetic */ BottomNavItem(Screen screen, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(screen, str, str2);
    }

    public final String getIconName() {
        return this.iconName;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Screen getScreen() {
        return this.screen;
    }
}
