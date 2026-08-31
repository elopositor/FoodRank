package com.foodrankchallenge.ui.screens.skin;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.core.location.LocationRequestCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import coil.compose.SingletonAsyncImageKt;
import com.foodrankchallenge.domain.model.PimpleMarker;
import com.foodrankchallenge.domain.model.PimpleType;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: FaceMapCanvas.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u000f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¢\u0006\u0002\u0010\u0003\u001aÎ\u0001\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u001128\b\u0002\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00050\u00132#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00050\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0007¢\u0006\u0002\u0010\u001d\u001a\u0018\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nH\u0002\u001a\u001c\u0010!\u001a\u00020\u0005*\u00020\"2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0002\u001a\u001c\u0010%\u001a\u00020\u0005*\u00020\"2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0002\u001a\u001c\u0010&\u001a\u00020\u0005*\u00020\"2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0002\u001a\u001c\u0010'\u001a\u00020\u0005*\u00020\"2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0002\u001aD\u0010(\u001a\u00020\u0005*\u00020\"2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u00112\b\b\u0002\u0010,\u001a\u00020\u0011H\u0002¨\u0006-²\u0006\n\u0010.\u001a\u00020\nX\u008a\u0084\u0002"}, d2 = {"markerColor", "Landroidx/compose/ui/graphics/Color;", "Lcom/foodrankchallenge/domain/model/PimpleType;", "(Lcom/foodrankchallenge/domain/model/PimpleType;)J", "FaceMapCanvas", "", "markers", "", "Lcom/foodrankchallenge/domain/model/PimpleMarker;", "pendingX", "", "pendingY", "pendingTypes", "selectedMarkerId", "", "facePhotoPath", "enabled", "", "onFaceTap", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "x", "y", "onMarkerTap", "Lkotlin/Function1;", "id", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "isInsideFace", "nx", "ny", "drawBackground", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "w", "h", "drawHairAndEars", "drawFaceOval", "drawFeatures", "drawMarker", "types", "alpha", "isSelected", "isPending", "app_debug", "pulseAlpha"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FaceMapCanvasKt {

    /* JADX INFO: compiled from: FaceMapCanvas.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PimpleType.values().length];
            try {
                iArr[PimpleType.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[PimpleType.WHITEHEAD.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[PimpleType.SURFACE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[PimpleType.RED_INFLAMED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[PimpleType.PAINFUL.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[PimpleType.SMALL.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[PimpleType.LARGE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[PimpleType.BLACKHEAD.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[PimpleType.DEVELOPING.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[PimpleType.HEALING.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void FaceMapCanvas(final List<PimpleMarker> markers, Float f, Float f2, List<? extends PimpleType> list, String str, String str2, boolean z, Function2<? super Float, ? super Float, Unit> function2, Function1<? super String, Unit> function1, Modifier modifier, Composer composer, final int i, final int i2) {
        List<? extends PimpleType> list2;
        boolean z2;
        String str3;
        boolean z3;
        Function2<? super Float, ? super Float, Unit> function3;
        Function1<? super String, Unit> function4;
        Function2<? super Float, ? super Float, Unit> function5;
        Function1<? super String, Unit> function6;
        final String str4;
        final Float f3;
        final Float f4;
        Modifier.Companion companionPointerInput;
        final List<? extends PimpleType> list3;
        Object obj;
        Modifier modifier2;
        List<? extends PimpleType> list4;
        Function0<ComposeUiNode> function0;
        Object obj2;
        Object faceMapCanvasKt$FaceMapCanvas$tapModifier$1$1;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter(markers, "markers");
        Composer composerStartRestartGroup = composer.startRestartGroup(346638172);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FaceMapCanvas)P(2,7,8,6,9,1!1,4,5)52@2183L11,53@2236L2,56@2301L29,57@2356L31,58@2415L33,59@2469L35,61@2522L43,62@2594L159:FaceMapCanvas.kt#spg31g");
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 |= 6;
        } else if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(markers) ? 4 : 2;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(f2) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
            list2 = list;
        } else if ((i & 3072) == 0) {
            list2 = list;
            i3 |= composerStartRestartGroup.changedInstance(list2) ? 2048 : 1024;
        } else {
            list2 = list;
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 16384 : 8192;
        }
        int i8 = i2 & 32;
        if (i8 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 131072 : 65536;
        }
        int i9 = i2 & 64;
        if (i9 != 0) {
            i3 |= 1572864;
            z2 = z;
        } else if ((i & 1572864) == 0) {
            z2 = z;
            i3 |= composerStartRestartGroup.changed(z2) ? 1048576 : 524288;
        } else {
            z2 = z;
        }
        int i10 = i2 & 128;
        if (i10 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 8388608 : 4194304;
        }
        int i11 = i2 & 256;
        if (i11 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int i12 = i2 & 512;
        if (i12 != 0) {
            i3 |= 805306368;
        } else if ((i & 805306368) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 536870912 : 268435456;
        }
        if ((i3 & 306783379) == 306783378 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            f4 = f;
            f3 = f2;
            str4 = str;
            str3 = str2;
            function5 = function2;
            function6 = function1;
            modifier2 = modifier;
            list4 = list2;
            z3 = z2;
        } else {
            Float f5 = i4 != 0 ? null : f;
            Float f6 = i5 != 0 ? null : f2;
            List<? extends PimpleType> listListOf = i6 != 0 ? CollectionsKt.listOf(PimpleType.SMALL) : list2;
            String str5 = i7 != 0 ? null : str;
            str3 = i8 != 0 ? null : str2;
            z3 = i9 != 0 ? true : z2;
            if (i10 != 0) {
                composerStartRestartGroup.startReplaceGroup(1459840176);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FaceMapCanvas.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj4 = new Function2() { // from class: com.foodrankchallenge.ui.screens.skin.FaceMapCanvasKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj5, Object obj6) {
                            return FaceMapCanvasKt.FaceMapCanvas$lambda$1$lambda$0(((Float) obj5).floatValue(), ((Float) obj6).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj4);
                } else {
                    obj4 = objRememberedValue;
                }
                function3 = (Function2) obj4;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                function3 = function2;
            }
            if (i11 != 0) {
                composerStartRestartGroup.startReplaceGroup(1459841863);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FaceMapCanvas.kt#9igjgp");
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    obj3 = new Function1() { // from class: com.foodrankchallenge.ui.screens.skin.FaceMapCanvasKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return FaceMapCanvasKt.FaceMapCanvas$lambda$3$lambda$2((String) obj5);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj3);
                } else {
                    obj3 = objRememberedValue2;
                }
                function4 = (Function1) obj3;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                function4 = function1;
            }
            Modifier.Companion companion = i12 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(346638172, i3, -1, "com.foodrankchallenge.ui.screens.skin.FaceMapCanvas (FaceMapCanvas.kt:55)");
            }
            State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(markers, composerStartRestartGroup, i3 & 14);
            State stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(function3, composerStartRestartGroup, (i3 >> 21) & 14);
            State stateRememberUpdatedState3 = SnapshotStateKt.rememberUpdatedState(function4, composerStartRestartGroup, (i3 >> 24) & 14);
            function5 = function3;
            State stateRememberUpdatedState4 = SnapshotStateKt.rememberUpdatedState(str3, composerStartRestartGroup, (i3 >> 15) & 14);
            function6 = function4;
            str4 = str5;
            f3 = f6;
            f4 = f5;
            List<? extends PimpleType> list5 = listListOf;
            final State<Float> stateAnimateFloat = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("pulse", composerStartRestartGroup, 6, 0), 0.45f, 0.92f, AnimationSpecKt.m142infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(650, 0, null, 6, null), RepeatMode.Reverse, 0L, 4, null), "pa", composerStartRestartGroup, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            composerStartRestartGroup.startReplaceGroup(1459859872);
            ComposerKt.sourceInformation(composerStartRestartGroup, "67@2818L644");
            if (z3) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(1459861129);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FaceMapCanvas.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState) | composerStartRestartGroup.changed(stateRememberUpdatedState3) | composerStartRestartGroup.changed(stateRememberUpdatedState4) | composerStartRestartGroup.changed(stateRememberUpdatedState2);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    faceMapCanvasKt$FaceMapCanvas$tapModifier$1$1 = new FaceMapCanvasKt$FaceMapCanvas$tapModifier$1$1(stateRememberUpdatedState, stateRememberUpdatedState3, stateRememberUpdatedState4, stateRememberUpdatedState2, null);
                    composerStartRestartGroup.updateRememberedValue(faceMapCanvasKt$FaceMapCanvas$tapModifier$1$1);
                } else {
                    faceMapCanvasKt$FaceMapCanvas$tapModifier$1$1 = objRememberedValue3;
                }
                composerStartRestartGroup.endReplaceGroup();
                companionPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion2, unit, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) faceMapCanvasKt$FaceMapCanvas$tapModifier$1$1);
            } else {
                companionPointerInput = Modifier.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (str3 != null) {
                composerStartRestartGroup.startReplaceGroup(-1988253707);
                ComposerKt.sourceInformation(composerStartRestartGroup, "85@3605L738");
                Modifier modifierThen = companion.then(companionPointerInput);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i13 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function0 = constructor;
                    composerStartRestartGroup.createNode(function0);
                } else {
                    function0 = constructor;
                    composerStartRestartGroup.useNode();
                }
                Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composerStartRestartGroup);
                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i14 = (i13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i15 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1413516864, "C86@3662L223,92@3929L404,92@3898L435:FaceMapCanvas.kt#spg31g");
                SingletonAsyncImageKt.m7034AsyncImagegl8XCv8(str3, "Foto de referencia", SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composerStartRestartGroup, ((i3 >> 15) & 14) | 1573296, 0, 4024);
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceGroup(1339884280);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FaceMapCanvas.kt#9igjgp");
                list3 = list5;
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(markers) | ((57344 & i3) == 16384) | ((i3 & 112) == 32) | ((i3 & 896) == 256) | composerStartRestartGroup.changedInstance(list3) | composerStartRestartGroup.changed(stateAnimateFloat);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function1() { // from class: com.foodrankchallenge.ui.screens.skin.FaceMapCanvasKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return FaceMapCanvasKt.FaceMapCanvas$lambda$9$lambda$8$lambda$7(markers, f4, f3, list3, str4, stateAnimateFloat, (DrawScope) obj5);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue4;
                }
                composerStartRestartGroup.endReplaceGroup();
                CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) obj2, composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                list3 = list5;
                composerStartRestartGroup.startReplaceGroup(-1987421512);
                ComposerKt.sourceInformation(composerStartRestartGroup, "104@4461L501,104@4415L547");
                Modifier modifierThen2 = companion.then(companionPointerInput);
                composerStartRestartGroup.startReplaceGroup(1459913562);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FaceMapCanvas.kt#9igjgp");
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(markers) | ((57344 & i3) == 16384) | ((i3 & 112) == 32) | ((i3 & 896) == 256) | composerStartRestartGroup.changedInstance(list3) | composerStartRestartGroup.changed(stateAnimateFloat);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.skin.FaceMapCanvasKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return FaceMapCanvasKt.FaceMapCanvas$lambda$12$lambda$11(markers, f4, f3, list3, str4, stateAnimateFloat, (DrawScope) obj5);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue5;
                }
                composerStartRestartGroup.endReplaceGroup();
                CanvasKt.Canvas(modifierThen2, (Function1) obj, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
            list4 = list3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Float f7 = f4;
            final Float f8 = f3;
            final List<? extends PimpleType> list6 = list4;
            final String str6 = str4;
            final String str7 = str3;
            final boolean z4 = z3;
            final Function2<? super Float, ? super Float, Unit> function7 = function5;
            final Function1<? super String, Unit> function8 = function6;
            final Modifier modifier3 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.skin.FaceMapCanvasKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj5, Object obj6) {
                    return FaceMapCanvasKt.FaceMapCanvas$lambda$13(markers, f7, f8, list6, str6, str7, z4, function7, function8, modifier3, i, i2, (Composer) obj5, ((Integer) obj6).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaceMapCanvas$lambda$1$lambda$0(float f, float f2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaceMapCanvas$lambda$12$lambda$11(List list, Float f, Float f2, List list2, String str, State state, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fM4012getWidthimpl = Size.m4012getWidthimpl(Canvas.mo4740getSizeNHjbRc());
        float fM4009getHeightimpl = Size.m4009getHeightimpl(Canvas.mo4740getSizeNHjbRc());
        drawBackground(Canvas, fM4012getWidthimpl, fM4009getHeightimpl);
        drawHairAndEars(Canvas, fM4012getWidthimpl, fM4009getHeightimpl);
        drawFaceOval(Canvas, fM4012getWidthimpl, fM4009getHeightimpl);
        drawFeatures(Canvas, fM4012getWidthimpl, fM4009getHeightimpl);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PimpleMarker pimpleMarker = (PimpleMarker) it.next();
            drawMarker$default(Canvas, pimpleMarker.getX() * fM4012getWidthimpl, pimpleMarker.getY() * fM4009getHeightimpl, pimpleMarker.getTypes(), 1.0f, Intrinsics.areEqual(pimpleMarker.getId(), str), false, 32, null);
        }
        if (f != null && f2 != null) {
            drawMarker(Canvas, f.floatValue() * fM4012getWidthimpl, f2.floatValue() * fM4009getHeightimpl, list2, FaceMapCanvas$lambda$4(state), false, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaceMapCanvas$lambda$13(List list, Float f, Float f2, List list2, String str, String str2, boolean z, Function2 function2, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FaceMapCanvas(list, f, f2, list2, str, str2, z, function2, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaceMapCanvas$lambda$3$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final float FaceMapCanvas$lambda$4(State<Float> state) {
        return state.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaceMapCanvas$lambda$9$lambda$8$lambda$7(List list, Float f, Float f2, List list2, String str, State state, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fM4012getWidthimpl = Size.m4012getWidthimpl(Canvas.mo4740getSizeNHjbRc());
        float fM4009getHeightimpl = Size.m4009getHeightimpl(Canvas.mo4740getSizeNHjbRc());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PimpleMarker pimpleMarker = (PimpleMarker) it.next();
            drawMarker$default(Canvas, pimpleMarker.getX() * fM4012getWidthimpl, pimpleMarker.getY() * fM4009getHeightimpl, pimpleMarker.getTypes(), 1.0f, Intrinsics.areEqual(pimpleMarker.getId(), str), false, 32, null);
        }
        if (f != null && f2 != null) {
            drawMarker(Canvas, f.floatValue() * fM4012getWidthimpl, f2.floatValue() * fM4009getHeightimpl, list2, FaceMapCanvas$lambda$4(state), false, true);
        }
        return Unit.INSTANCE;
    }

    private static final void drawBackground(DrawScope drawScope, float f, float f2) {
        DrawScope.m4734drawRectnJ9OG0$default(drawScope, ColorKt.Color(4293780440L), 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
    }

    private static final void drawFaceOval(DrawScope drawScope, float f, float f2) {
        DrawScope.m4734drawRectnJ9OG0$default(drawScope, ColorKt.Color(4294954652L), OffsetKt.Offset(f * 0.4f, f2 * 0.88f), androidx.compose.ui.geometry.SizeKt.Size(0.2f * f, f2 * 0.12f), 0.0f, null, null, 0, 120, null);
        long jColor = ColorKt.Color(4292121962L);
        DrawScope.m4734drawRectnJ9OG0$default(drawScope, Color.m4182copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor) : 0.28f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor) : 0.0f), OffsetKt.Offset(f * 0.4f, f2 * 0.88f), androidx.compose.ui.geometry.SizeKt.Size(f * 0.038f, f2 * 0.12f), 0.0f, null, null, 0, 120, null);
        long jColor2 = ColorKt.Color(4292121962L);
        DrawScope.m4734drawRectnJ9OG0$default(drawScope, Color.m4182copywmQWz5c(jColor2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor2) : 0.28f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor2) : 0.0f), OffsetKt.Offset(0.562f * f, f2 * 0.88f), androidx.compose.ui.geometry.SizeKt.Size(0.038f * f, f2 * 0.12f), 0.0f, null, null, 0, 120, null);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, ColorKt.Color(4294954652L), OffsetKt.Offset(f * 0.14f, f2 * 0.07f), androidx.compose.ui.geometry.SizeKt.Size(f * 0.72f, f2 * 0.87f), 0.0f, null, null, 0, 120, null);
        long jColor3 = ColorKt.Color(4292121962L);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, Color.m4182copywmQWz5c(jColor3, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor3) : 0.11f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor3) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor3) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor3) : 0.0f), OffsetKt.Offset(0.13f * f, f2 * 0.06f), androidx.compose.ui.geometry.SizeKt.Size(f * 0.22f, f2 * 0.89f), 0.0f, null, null, 0, 120, null);
        long jColor4 = ColorKt.Color(4292121962L);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, Color.m4182copywmQWz5c(jColor4, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor4) : 0.11f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor4) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor4) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor4) : 0.0f), OffsetKt.Offset(0.65f * f, f2 * 0.06f), androidx.compose.ui.geometry.SizeKt.Size(f * 0.22f, f2 * 0.89f), 0.0f, null, null, 0, 120, null);
        long jColor5 = ColorKt.Color(4287323708L);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, Color.m4182copywmQWz5c(jColor5, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor5) : 0.09f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor5) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor5) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor5) : 0.0f), OffsetKt.Offset(f * 0.14f, f2 * 0.06f), androidx.compose.ui.geometry.SizeKt.Size(f * 0.72f, 0.28f * f2), 0.0f, null, null, 0, 120, null);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, ColorKt.Color(4290282074L), OffsetKt.Offset(0.14f * f, f2 * 0.07f), androidx.compose.ui.geometry.SizeKt.Size(f * 0.72f, f2 * 0.87f), 0.0f, new Stroke(2.2f, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
        long jColor6 = ColorKt.Color(4294941573L);
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.m4182copywmQWz5c(jColor6, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor6) : 0.26f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor6) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor6) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor6) : 0.0f), f * 0.115f, OffsetKt.Offset(0.235f * f, f2 * 0.545f), 0.0f, null, null, 0, 120, null);
        long jColor7 = ColorKt.Color(4294941573L);
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.m4182copywmQWz5c(jColor7, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor7) : 0.26f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor7) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor7) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor7) : 0.0f), f * 0.115f, OffsetKt.Offset(0.765f * f, f2 * 0.545f), 0.0f, null, null, 0, 120, null);
    }

    private static final void drawFeatures(DrawScope drawScope, float f, float f2) {
        long jColor = ColorKt.Color(4281999109L);
        Path Path = AndroidPath_androidKt.Path();
        Path.moveTo(0.258f * f, 0.324f * f2);
        Path.cubicTo(f * 0.298f, f2 * 0.288f, f * 0.376f, f2 * 0.272f, f * 0.462f, f2 * 0.296f);
        Path.cubicTo(f * 0.456f, f2 * 0.312f, f * 0.372f, f2 * 0.308f, f * 0.262f, f2 * 0.343f);
        Path.close();
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path, jColor, 0.0f, null, null, 0, 60, null);
        Path Path2 = AndroidPath_androidKt.Path();
        Path2.moveTo(f * 0.538f, 0.296f * f2);
        Path2.cubicTo(f * 0.624f, f2 * 0.272f, f * 0.702f, f2 * 0.288f, f * 0.742f, f2 * 0.324f);
        Path2.cubicTo(f * 0.738f, f2 * 0.343f, f * 0.628f, f2 * 0.308f, f * 0.544f, f2 * 0.312f);
        Path2.close();
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path2, jColor, 0.0f, null, null, 0, 60, null);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, ColorKt.Color(4294966264L), OffsetKt.Offset(0.255f * f, f2 * 0.358f), androidx.compose.ui.geometry.SizeKt.Size(f * 0.2f, f2 * 0.092f), 0.0f, null, null, 0, 120, null);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, ColorKt.Color(4294966264L), OffsetKt.Offset(0.545f * f, f2 * 0.358f), androidx.compose.ui.geometry.SizeKt.Size(f * 0.2f, f2 * 0.092f), 0.0f, null, null, 0, 120, null);
        long jOffset = OffsetKt.Offset(f * 0.355f, f2 * 0.404f);
        long jOffset2 = OffsetKt.Offset(0.645f * f, f2 * 0.404f);
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, ColorKt.Color(4281228862L), f * 0.054f, jOffset, 0.0f, null, null, 0, 120, null);
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, ColorKt.Color(4281228862L), f * 0.054f, jOffset2, 0.0f, null, null, 0, 120, null);
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, ColorKt.Color(4282284628L), f * 0.04f, jOffset, 0.0f, null, null, 0, 120, null);
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, ColorKt.Color(4282284628L), f * 0.04f, jOffset2, 0.0f, null, null, 0, 120, null);
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, ColorKt.Color(4278716424L), f * 0.029f, jOffset, 0.0f, null, null, 0, 120, null);
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, ColorKt.Color(4278716424L), f * 0.029f, jOffset2, 0.0f, null, null, 0, 120, null);
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.INSTANCE.m4221getWhite0d7_KjU(), f * 0.012f, OffsetKt.Offset(Offset.m3943getXimpl(jOffset) + (0.015f * f), Offset.m3944getYimpl(jOffset) - (0.018f * f2)), 0.0f, null, null, 0, 120, null);
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.INSTANCE.m4221getWhite0d7_KjU(), f * 0.012f, OffsetKt.Offset(Offset.m3943getXimpl(jOffset2) + (0.015f * f), Offset.m3944getYimpl(jOffset2) - (0.018f * f2)), 0.0f, null, null, 0, 120, null);
        long jM4221getWhite0d7_KjU = Color.INSTANCE.m4221getWhite0d7_KjU();
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.m4182copywmQWz5c(jM4221getWhite0d7_KjU, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4221getWhite0d7_KjU) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4221getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4221getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4221getWhite0d7_KjU) : 0.0f), f * 0.006f, OffsetKt.Offset(Offset.m3943getXimpl(jOffset) - (f * 0.01f), Offset.m3944getYimpl(jOffset) + (f2 * 0.01f)), 0.0f, null, null, 0, 120, null);
        long jM4221getWhite0d7_KjU2 = Color.INSTANCE.m4221getWhite0d7_KjU();
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.m4182copywmQWz5c(jM4221getWhite0d7_KjU2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4221getWhite0d7_KjU2) : 0.5f, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4221getWhite0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4221getWhite0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4221getWhite0d7_KjU2) : 0.0f), f * 0.006f, OffsetKt.Offset(Offset.m3943getXimpl(jOffset2) - (f * 0.01f), Offset.m3944getYimpl(jOffset2) + (f2 * 0.01f)), 0.0f, null, null, 0, 120, null);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, Color.m4182copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor) : 0.85f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor) : 0.0f), OffsetKt.Offset(0.255f * f, f2 * 0.358f), androidx.compose.ui.geometry.SizeKt.Size(f * 0.2f, f2 * 0.092f), 0.0f, new Stroke(1.8f, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, Color.m4182copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor) : 0.85f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor) : 0.0f), OffsetKt.Offset(0.545f * f, f2 * 0.358f), androidx.compose.ui.geometry.SizeKt.Size(0.2f * f, f2 * 0.092f), 0.0f, new Stroke(1.8f, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
        for (int i = 0; i < 6; i++) {
            float f3 = i / 5.0f;
            float f4 = f * ((0.192f * f3) + 0.26f);
            DrawScope.m4726drawLineNGM6Ib0$default(drawScope, jColor, OffsetKt.Offset(f4, f2 * 0.358f), OffsetKt.Offset((((1.1f * f3) - 0.55f) * f * 0.01f) + f4, 0.34f * f2), 1.6f, StrokeCap.INSTANCE.m4538getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        }
        for (int i2 = 0; i2 < 6; i2++) {
            float f5 = i2 / 5.0f;
            float f6 = f * ((0.192f * f5) + 0.548f);
            DrawScope.m4726drawLineNGM6Ib0$default(drawScope, jColor, OffsetKt.Offset(f6, f2 * 0.358f), OffsetKt.Offset((((1.1f * f5) - 0.55f) * f * 0.01f) + f6, 0.34f * f2), 1.6f, StrokeCap.INSTANCE.m4538getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        }
        Path Path3 = AndroidPath_androidKt.Path();
        Path3.moveTo(0.265f * f, 0.354f * f2);
        Path3.cubicTo(f * 0.315f, f2 * 0.336f, f * 0.4f, f2 * 0.336f, f * 0.448f, f2 * 0.355f);
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path3, Color.m4182copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor) : 0.22f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor) : 0.0f), 0.0f, new Stroke(1.1f, 0.0f, StrokeCap.INSTANCE.m4538getRoundKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
        Path Path4 = AndroidPath_androidKt.Path();
        Path4.moveTo(0.552f * f, f2 * 0.355f);
        Path4.cubicTo(f * 0.6f, f2 * 0.336f, f * 0.685f, f2 * 0.336f, f * 0.735f, f2 * 0.354f);
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path4, Color.m4182copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor) : 0.22f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor) : 0.0f), 0.0f, new Stroke(1.1f, 0.0f, StrokeCap.INSTANCE.m4538getRoundKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
        Path Path5 = AndroidPath_androidKt.Path();
        Path5.moveTo(0.5f * f, 0.455f * f2);
        Path5.cubicTo(f * 0.473f, f2 * 0.497f, f * 0.446f, f2 * 0.537f, f * 0.444f, f2 * 0.575f);
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path5, Color.m4182copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor) : 0.28f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor) : 0.0f), 0.0f, new Stroke(1.5f, 0.0f, StrokeCap.INSTANCE.m4538getRoundKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
        Path Path6 = AndroidPath_androidKt.Path();
        Path6.moveTo(0.5f * f, 0.455f * f2);
        Path6.cubicTo(f * 0.527f, f2 * 0.497f, f * 0.554f, f2 * 0.537f, f * 0.556f, f2 * 0.575f);
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path6, Color.m4182copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor) : 0.28f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor) : 0.0f), 0.0f, new Stroke(1.5f, 0.0f, StrokeCap.INSTANCE.m4538getRoundKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
        Path Path7 = AndroidPath_androidKt.Path();
        Path7.moveTo(0.444f * f, 0.575f * f2);
        Path7.cubicTo(f * 0.428f, f2 * 0.592f, f * 0.43f, f2 * 0.62f, f * 0.456f, f2 * 0.62f);
        Path7.cubicTo(f * 0.476f, f2 * 0.62f, f * 0.492f, f2 * 0.61f, f * 0.5f, f2 * 0.6f);
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path7, Color.m4182copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor) : 0.38f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor) : 0.0f), 0.0f, new Stroke(1.5f, 0.0f, StrokeCap.INSTANCE.m4538getRoundKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
        Path Path8 = AndroidPath_androidKt.Path();
        Path8.moveTo(0.556f * f, 0.575f * f2);
        Path8.cubicTo(f * 0.572f, f2 * 0.592f, f * 0.57f, f2 * 0.62f, f * 0.544f, f2 * 0.62f);
        Path8.cubicTo(f * 0.524f, f2 * 0.62f, f * 0.508f, f2 * 0.61f, f * 0.5f, f2 * 0.6f);
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path8, Color.m4182copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor) : 0.38f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor) : 0.0f), 0.0f, new Stroke(1.5f, 0.0f, StrokeCap.INSTANCE.m4538getRoundKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.m4182copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor) : 0.52f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor) : 0.0f), f * 0.022f, OffsetKt.Offset(0.447f * f, 0.608f * f2), 0.0f, null, null, 0, 120, null);
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.m4182copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor) : 0.52f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor) : 0.0f), f * 0.022f, OffsetKt.Offset(0.553f * f, 0.608f * f2), 0.0f, null, null, 0, 120, null);
        Path Path9 = AndroidPath_androidKt.Path();
        Path9.moveTo(f * 0.376f, 0.716f * f2);
        Path9.cubicTo(f * 0.42f, f2 * 0.698f, f * 0.462f, f2 * 0.708f, f * 0.5f, f2 * 0.72f);
        Path9.cubicTo(f * 0.538f, f2 * 0.708f, f * 0.58f, f2 * 0.698f, f * 0.624f, f2 * 0.716f);
        Path9.cubicTo(f * 0.596f, f2 * 0.738f, f * 0.51f, f2 * 0.744f, f * 0.5f, f2 * 0.742f);
        Path9.cubicTo(f * 0.49f, f2 * 0.744f, f * 0.404f, f2 * 0.738f, f * 0.376f, f2 * 0.716f);
        Path9.close();
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path9, ColorKt.Color(4291320410L), 0.0f, null, null, 0, 60, null);
        Path Path10 = AndroidPath_androidKt.Path();
        Path10.moveTo(f * 0.376f, f2 * 0.742f);
        Path10.cubicTo(f * 0.434f, f2 * 0.782f, f * 0.566f, f2 * 0.782f, f * 0.624f, f2 * 0.742f);
        Path10.cubicTo(f * 0.596f, f2 * 0.764f, f * 0.404f, f2 * 0.764f, f * 0.376f, f2 * 0.742f);
        Path10.close();
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path10, ColorKt.Color(4292110440L), 0.0f, null, null, 0, 60, null);
        Path Path11 = AndroidPath_androidKt.Path();
        Path11.moveTo(0.442f * f, 0.753f * f2);
        Path11.cubicTo(f * 0.462f, f2 * 0.746f, f * 0.538f, f2 * 0.746f, f * 0.558f, f2 * 0.753f);
        Path11.cubicTo(f * 0.535f, f2 * 0.762f, f * 0.465f, f2 * 0.762f, f * 0.442f, f2 * 0.753f);
        Path11.close();
        long jM4221getWhite0d7_KjU3 = Color.INSTANCE.m4221getWhite0d7_KjU();
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path11, Color.m4182copywmQWz5c(jM4221getWhite0d7_KjU3, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4221getWhite0d7_KjU3) : 0.22f, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4221getWhite0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4221getWhite0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4221getWhite0d7_KjU3) : 0.0f), 0.0f, null, null, 0, 60, null);
        Path Path12 = AndroidPath_androidKt.Path();
        Path12.moveTo(f * 0.376f, f2 * 0.742f);
        Path12.cubicTo(f * 0.44f, f2 * 0.748f, f * 0.56f, f2 * 0.748f, f * 0.624f, f2 * 0.742f);
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path12, Color.m4182copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor) : 0.48f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor) : 0.0f), 0.0f, new Stroke(1.1f, 0.0f, StrokeCap.INSTANCE.m4538getRoundKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
        Path Path13 = AndroidPath_androidKt.Path();
        Path13.moveTo(f * 0.376f, 0.716f * f2);
        Path13.cubicTo(f * 0.42f, f2 * 0.698f, f * 0.462f, f2 * 0.708f, f * 0.5f, f2 * 0.72f);
        Path13.cubicTo(f * 0.538f, f2 * 0.708f, f * 0.58f, f2 * 0.698f, f * 0.624f, f2 * 0.716f);
        Path13.cubicTo(f * 0.596f, f2 * 0.782f, f * 0.404f, f2 * 0.782f, f * 0.376f, f2 * 0.716f);
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path13, Color.m4182copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor) : 0.38f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor) : 0.0f), 0.0f, new Stroke(0.9f, 0.0f, StrokeCap.INSTANCE.m4538getRoundKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
    }

    private static final void drawHairAndEars(DrawScope drawScope, float f, float f2) {
        long jColor = ColorKt.Color(4281080334L);
        long jColor2 = ColorKt.Color(4283051546L);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, jColor, OffsetKt.Offset(f * 0.09f, (-0.06f) * f2), androidx.compose.ui.geometry.SizeKt.Size(f * 0.82f, 0.44f * f2), 0.0f, null, null, 0, 120, null);
        Path Path = AndroidPath_androidKt.Path();
        Path.moveTo(f * 0.3f, f2 * 0.02f);
        Path.cubicTo(f * 0.38f, f2 * (-0.02f), f * 0.55f, f2 * (-0.02f), f * 0.65f, f2 * 0.04f);
        Path.cubicTo(f * 0.6f, f2 * 0.09f, f * 0.38f, f2 * 0.1f, f * 0.3f, f2 * 0.02f);
        Path.close();
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path, Color.m4182copywmQWz5c(jColor2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor2) : 0.55f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor2) : 0.0f), 0.0f, null, null, 0, 60, null);
        Path Path2 = AndroidPath_androidKt.Path();
        Path2.moveTo(f * 0.14f, f2 * 0.18f);
        Path2.cubicTo(f * 0.09f, f2 * 0.4f, f * 0.07f, f2 * 0.6f, f * 0.12f, f2 * 0.82f);
        Path2.cubicTo(f * 0.14f, f2 * 0.91f, f * 0.18f, f2 * 0.97f, f * 0.23f, f2 * 1.0f);
        Path2.lineTo(f * 0.09f, f2 * 1.0f);
        Path2.lineTo(f * 0.04f, f2 * 0.75f);
        Path2.cubicTo(f * 0.03f, f2 * 0.55f, f * 0.04f, f2 * 0.35f, f * 0.08f, f2 * 0.17f);
        Path2.close();
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path2, jColor, 0.0f, null, null, 0, 60, null);
        Path Path3 = AndroidPath_androidKt.Path();
        Path3.moveTo(f * 0.86f, f2 * 0.18f);
        Path3.cubicTo(f * 0.91f, f2 * 0.4f, f * 0.93f, f2 * 0.6f, f * 0.88f, f2 * 0.82f);
        Path3.cubicTo(f * 0.86f, f2 * 0.91f, f * 0.82f, f2 * 0.97f, f * 0.77f, f2 * 1.0f);
        Path3.lineTo(f * 0.91f, f2 * 1.0f);
        Path3.lineTo(0.96f * f, f2 * 0.75f);
        Path3.cubicTo(f * 0.97f, f2 * 0.55f, f * 0.96f, f2 * 0.35f, f * 0.92f, f2 * 0.17f);
        Path3.close();
        DrawScope.m4730drawPathLG529CI$default(drawScope, Path3, jColor, 0.0f, null, null, 0, 60, null);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, ColorKt.Color(4294954652L), OffsetKt.Offset(0.073f * f, f2 * 0.375f), androidx.compose.ui.geometry.SizeKt.Size(f * 0.115f, f2 * 0.21f), 0.0f, null, null, 0, 120, null);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, ColorKt.Color(4290282074L), OffsetKt.Offset(0.073f * f, f2 * 0.375f), androidx.compose.ui.geometry.SizeKt.Size(f * 0.115f, f2 * 0.21f), 0.0f, new Stroke(1.8f, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
        long jColor3 = ColorKt.Color(4293437568L);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, Color.m4182copywmQWz5c(jColor3, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor3) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor3) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor3) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor3) : 0.0f), OffsetKt.Offset(0.089f * f, 0.406f * f2), androidx.compose.ui.geometry.SizeKt.Size(0.06f * f, 0.135f * f2), 0.0f, null, null, 0, 120, null);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, ColorKt.Color(4294954652L), OffsetKt.Offset(0.812f * f, f2 * 0.375f), androidx.compose.ui.geometry.SizeKt.Size(f * 0.115f, f2 * 0.21f), 0.0f, null, null, 0, 120, null);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, ColorKt.Color(4290282074L), OffsetKt.Offset(0.812f * f, 0.375f * f2), androidx.compose.ui.geometry.SizeKt.Size(0.115f * f, f2 * 0.21f), 0.0f, new Stroke(1.8f, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
        long jColor4 = ColorKt.Color(4293437568L);
        DrawScope.m4728drawOvalnJ9OG0$default(drawScope, Color.m4182copywmQWz5c(jColor4, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor4) : 0.7f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor4) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor4) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor4) : 0.0f), OffsetKt.Offset(0.851f * f, 0.406f * f2), androidx.compose.ui.geometry.SizeKt.Size(0.06f * f, 0.135f * f2), 0.0f, null, null, 0, 120, null);
    }

    private static final void drawMarker(DrawScope drawScope, float f, float f2, List<? extends PimpleType> list, float f3, boolean z, boolean z2) {
        float fM4011getMinDimensionimpl = Size.m4011getMinDimensionimpl(drawScope.mo4740getSizeNHjbRc()) * 0.042f;
        long jOffset = OffsetKt.Offset(f, f2);
        long jOffset2 = OffsetKt.Offset(f - fM4011getMinDimensionimpl, f2 - fM4011getMinDimensionimpl);
        long jSize = androidx.compose.ui.geometry.SizeKt.Size(fM4011getMinDimensionimpl * 2.0f, 2.0f * fM4011getMinDimensionimpl);
        if (z2) {
            PimpleType pimpleType = (PimpleType) CollectionsKt.firstOrNull((List) list);
            long jMarkerColor = pimpleType != null ? markerColor(pimpleType) : Color.INSTANCE.m4214getGray0d7_KjU();
            DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.m4182copywmQWz5c(jMarkerColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jMarkerColor) : f3 * 0.22f, (14 & 2) != 0 ? Color.m4190getRedimpl(jMarkerColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jMarkerColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jMarkerColor) : 0.0f), fM4011getMinDimensionimpl * 2.3f, jOffset, 0.0f, null, null, 0, 120, null);
        }
        if (z) {
            long jColor = ColorKt.Color(4280640491L);
            DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.m4182copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor) : f3, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor) : 0.0f), fM4011getMinDimensionimpl * 1.95f, jOffset, 0.0f, new Stroke(3.5f, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
        }
        if (list.isEmpty()) {
            long jM4214getGray0d7_KjU = Color.INSTANCE.m4214getGray0d7_KjU();
            DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.m4182copywmQWz5c(jM4214getGray0d7_KjU, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4214getGray0d7_KjU) : f3, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4214getGray0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4214getGray0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4214getGray0d7_KjU) : 0.0f), fM4011getMinDimensionimpl, jOffset, 0.0f, null, null, 0, 120, null);
        } else if (list.size() == 1) {
            long jMarkerColor2 = markerColor(list.get(0));
            DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.m4182copywmQWz5c(jMarkerColor2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jMarkerColor2) : f3, (14 & 2) != 0 ? Color.m4190getRedimpl(jMarkerColor2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jMarkerColor2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jMarkerColor2) : 0.0f), fM4011getMinDimensionimpl, jOffset, 0.0f, null, null, 0, 120, null);
        } else {
            float fCoerceAtMost = 360.0f / RangesKt.coerceAtMost(list.size(), 5);
            int i = 0;
            for (Object obj : CollectionsKt.take(list, 5)) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                long jMarkerColor3 = markerColor((PimpleType) obj);
                DrawScope.m4719drawArcyD3GUKo$default(drawScope, Color.m4182copywmQWz5c(jMarkerColor3, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jMarkerColor3) : f3, (14 & 2) != 0 ? Color.m4190getRedimpl(jMarkerColor3) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jMarkerColor3) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jMarkerColor3) : 0.0f), (i * fCoerceAtMost) - 90.0f, fCoerceAtMost, true, jOffset2, jSize, 0.0f, null, null, 0, 960, null);
                i = i2;
            }
        }
        long jM4221getWhite0d7_KjU = Color.INSTANCE.m4221getWhite0d7_KjU();
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.m4182copywmQWz5c(jM4221getWhite0d7_KjU, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4221getWhite0d7_KjU) : f3 * 0.4f, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4221getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4221getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4221getWhite0d7_KjU) : 0.0f), fM4011getMinDimensionimpl * 0.44f, OffsetKt.Offset(f - (fM4011getMinDimensionimpl * 0.22f), f2 - (fM4011getMinDimensionimpl * 0.22f)), 0.0f, null, null, 0, 120, null);
        long jM4210getBlack0d7_KjU = Color.INSTANCE.m4210getBlack0d7_KjU();
        DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.m4182copywmQWz5c(jM4210getBlack0d7_KjU, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4210getBlack0d7_KjU) : f3 * 0.3f, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4210getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4210getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4210getBlack0d7_KjU) : 0.0f), fM4011getMinDimensionimpl, jOffset, 0.0f, new Stroke(1.5f, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
        if (list.size() > 1) {
            long jM4221getWhite0d7_KjU2 = Color.INSTANCE.m4221getWhite0d7_KjU();
            DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.m4182copywmQWz5c(jM4221getWhite0d7_KjU2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jM4221getWhite0d7_KjU2) : f3 * 0.92f, (14 & 2) != 0 ? Color.m4190getRedimpl(jM4221getWhite0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jM4221getWhite0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jM4221getWhite0d7_KjU2) : 0.0f), fM4011getMinDimensionimpl * 0.34f, OffsetKt.Offset(f + (fM4011getMinDimensionimpl * 0.68f), f2 - (fM4011getMinDimensionimpl * 0.68f)), 0.0f, null, null, 0, 120, null);
            long jColor2 = ColorKt.Color(4281811281L);
            DrawScope.m4721drawCircleVaOC9Bg$default(drawScope, Color.m4182copywmQWz5c(jColor2, (14 & 1) != 0 ? Color.m4186getAlphaimpl(jColor2) : f3 * 0.22f, (14 & 2) != 0 ? Color.m4190getRedimpl(jColor2) : 0.0f, (14 & 4) != 0 ? Color.m4189getGreenimpl(jColor2) : 0.0f, (14 & 8) != 0 ? Color.m4187getBlueimpl(jColor2) : 0.0f), fM4011getMinDimensionimpl * 0.34f, OffsetKt.Offset(f + (fM4011getMinDimensionimpl * 0.68f), f2 - (0.68f * fM4011getMinDimensionimpl)), 0.0f, new Stroke(0.8f, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
        }
    }

    static /* synthetic */ void drawMarker$default(DrawScope drawScope, float f, float f2, List list, float f3, boolean z, boolean z2, int i, Object obj) {
        drawMarker(drawScope, f, f2, list, f3, z, (i & 32) != 0 ? false : z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isInsideFace(float f, float f2) {
        float f3 = (f - 0.5f) / 0.36f;
        float f4 = (f2 - 0.49f) / 0.45f;
        return (f3 * f3) + (f4 * f4) <= 1.0f;
    }

    public static final long markerColor(PimpleType pimpleType) {
        Intrinsics.checkNotNullParameter(pimpleType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[pimpleType.ordinal()]) {
            case 1:
                return ColorKt.Color(4286331629L);
            case 2:
                return ColorKt.Color(4293257195L);
            case 3:
                return ColorKt.Color(4294286859L);
            case 4:
                return ColorKt.Color(4293870660L);
            case 5:
                return ColorKt.Color(4290321436L);
            case 6:
                return ColorKt.Color(4294747557L);
            case 7:
                return ColorKt.Color(4292617766L);
            case 8:
                return ColorKt.Color(4281811281L);
            case 9:
                return ColorKt.Color(4294538006L);
            case 10:
                return ColorKt.Color(4281652121L);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
