package com.foodrankchallenge.ui.screens.digestive;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DigestivePrivacyScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$3$1 extends FunctionReferenceImpl implements Function0<Unit> {
    DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$3$1(Object obj) {
        super(0, obj, DigestivePrivacyViewModel.class, "save", "save()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((DigestivePrivacyViewModel) this.receiver).save();
    }
}
