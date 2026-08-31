package com.foodrankchallenge.domain.model;

import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FoodTag.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b#\b\u0086\u0081\u0002\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001)B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(¨\u0006*"}, d2 = {"Lcom/foodrankchallenge/domain/model/FoodTagId;", "", Constants.ScionAnalytics.PARAM_LABEL, "", "category", "Lcom/foodrankchallenge/domain/model/FoodTagCategory;", "inflammatoryWeight", "", "digestiveWeight", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/foodrankchallenge/domain/model/FoodTagCategory;II)V", "getLabel", "()Ljava/lang/String;", "getCategory", "()Lcom/foodrankchallenge/domain/model/FoodTagCategory;", "getInflammatoryWeight", "()I", "getDigestiveWeight", "ULTRA_PROCESSED", "FRIED", "HOME_COOKED", "HIGH_FAT", "SUGAR", "ALCOHOL", "GAS_PRODUCING", "SPICY", "HIGH_FIBER", "ONION_GARLIC", "CRUCIFEROUS", "LEGUMES", "DAIRY", "GLUTEN", "VEGETABLES", "FRUIT", "OLIVE_OIL", "OILY_FISH", "FERMENTED", "WHOLE_GRAINS", "LEAN_PROTEIN", "REFINED_CARBS", "FAST_FOOD", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum FoodTagId {
    ULTRA_PROCESSED("Ultraprocesado", FoodTagCategory.PROCESSING, 15, 10),
    FRIED("Frito", FoodTagCategory.PROCESSING, 12, 8),
    HOME_COOKED("Casera", FoodTagCategory.PROCESSING, -10, -8),
    HIGH_FAT("Grasa alta", FoodTagCategory.NUTRIENTS, 10, 8),
    SUGAR("Azúcar", FoodTagCategory.NUTRIENTS, 12, 5),
    ALCOHOL("Alcohol", FoodTagCategory.NUTRIENTS, 18, 12),
    GAS_PRODUCING("Flatulento", FoodTagCategory.DIGESTIVE, 2, 15),
    SPICY("Picante", FoodTagCategory.DIGESTIVE, 5, 12),
    HIGH_FIBER("Fibra alta", FoodTagCategory.DIGESTIVE, -5, 8),
    ONION_GARLIC("Ajo/cebolla", FoodTagCategory.DIGESTIVE, -3, 10),
    CRUCIFEROUS("Crucíferas", FoodTagCategory.DIGESTIVE, -8, 10),
    LEGUMES("Legumbres", FoodTagCategory.DIGESTIVE, -5, 12),
    DAIRY("Lácteos", FoodTagCategory.ALLERGENS, 3, 6),
    GLUTEN("Gluten", FoodTagCategory.ALLERGENS, 4, 5),
    VEGETABLES("Verduras", FoodTagCategory.FOOD_TYPE, -10, 5),
    FRUIT("Fruta", FoodTagCategory.FOOD_TYPE, -8, 3),
    OLIVE_OIL("Aceite de oliva", FoodTagCategory.FOOD_TYPE, -12, -3),
    OILY_FISH("Pescado azul", FoodTagCategory.FOOD_TYPE, -15, -5),
    FERMENTED("Fermentados", FoodTagCategory.FOOD_TYPE, -12, -10),
    WHOLE_GRAINS("Cereales integrales", FoodTagCategory.FOOD_TYPE, -5, 5),
    LEAN_PROTEIN("Proteína magra", FoodTagCategory.FOOD_TYPE, -5, -3),
    REFINED_CARBS("Carbohidratos refinados", FoodTagCategory.NUTRIENTS, 8, 5),
    FAST_FOOD("Comida rápida", FoodTagCategory.PROCESSING, 14, 10);

    private final FoodTagCategory category;
    private final int digestiveWeight;
    private final int inflammatoryWeight;
    private final String label;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: FoodTag.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/foodrankchallenge/domain/model/FoodTagId$Companion;", "", "<init>", "()V", "fromId", "Lcom/foodrankchallenge/domain/model/FoodTagId;", "id", "", "byCategory", "", "category", "Lcom/foodrankchallenge/domain/model/FoodTagCategory;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<FoodTagId> byCategory(FoodTagCategory category) {
            Intrinsics.checkNotNullParameter(category, "category");
            EnumEntries<FoodTagId> entries = FoodTagId.getEntries();
            ArrayList arrayList = new ArrayList();
            for (FoodTagId foodTagId : entries) {
                if (foodTagId.getCategory() == category) {
                    arrayList.add(foodTagId);
                }
            }
            return arrayList;
        }

        public final FoodTagId fromId(String id) {
            FoodTagId next;
            Intrinsics.checkNotNullParameter(id, "id");
            Iterator<FoodTagId> it = FoodTagId.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.name(), id)) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }

    FoodTagId(String str, FoodTagCategory foodTagCategory, int i, int i2) {
        this.label = str;
        this.category = foodTagCategory;
        this.inflammatoryWeight = i;
        this.digestiveWeight = i2;
    }

    public static EnumEntries<FoodTagId> getEntries() {
        return $ENTRIES;
    }

    public final FoodTagCategory getCategory() {
        return this.category;
    }

    public final int getDigestiveWeight() {
        return this.digestiveWeight;
    }

    public final int getInflammatoryWeight() {
        return this.inflammatoryWeight;
    }

    public final String getLabel() {
        return this.label;
    }
}
