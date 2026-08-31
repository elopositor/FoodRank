package com.foodrankchallenge.ui.screens.digestive;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigestivePrivacyScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$1$1$2$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$1$1$2$1(Object obj) {
        super(1, obj, DigestivePrivacyViewModel.class, "onPartnerIdChange", "onPartnerIdChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((DigestivePrivacyViewModel) this.receiver).onPartnerIdChange(p0);
    }
}
