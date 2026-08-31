package com.foodrankchallenge.ui.screens.parameters;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: UserParametersScreen.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class UserParametersScreenKt$UserParametersScreen$5$2$2$3$1 extends FunctionReferenceImpl implements Function0<Unit> {
    UserParametersScreenKt$UserParametersScreen$5$2$2$3$1(Object obj) {
        super(0, obj, UserParametersViewModel.class, "resetToDefaults", "resetToDefaults()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((UserParametersViewModel) this.receiver).resetToDefaults();
    }
}
