package com.foodrankchallenge.ui.screens.skin;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.IntSize;
import com.foodrankchallenge.domain.model.PimpleMarker;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FaceMapCanvas.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.foodrankchallenge.ui.screens.skin.FaceMapCanvasKt$FaceMapCanvas$tapModifier$1$1", f = "FaceMapCanvas.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
final class FaceMapCanvasKt$FaceMapCanvas$tapModifier$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<List<PimpleMarker>> $markersState;
    final /* synthetic */ State<Function2<Float, Float, Unit>> $onFaceTapState;
    final /* synthetic */ State<Function1<String, Unit>> $onMarkerTapState;
    final /* synthetic */ State<String> $photoMode;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FaceMapCanvasKt$FaceMapCanvas$tapModifier$1$1(State<? extends List<PimpleMarker>> state, State<? extends Function1<? super String, Unit>> state2, State<String> state3, State<? extends Function2<? super Float, ? super Float, Unit>> state4, Continuation<? super FaceMapCanvasKt$FaceMapCanvas$tapModifier$1$1> continuation) {
        super(2, continuation);
        this.$markersState = state;
        this.$onMarkerTapState = state2;
        this.$photoMode = state3;
        this.$onFaceTapState = state4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(PointerInputScope pointerInputScope, State state, State state2, State state3, State state4, Offset offset) {
        Object next;
        PimpleMarker pimpleMarker;
        double d;
        float fM3943getXimpl = Offset.m3943getXimpl(offset.getPackedValue()) / IntSize.m6836getWidthimpl(pointerInputScope.getBoundsSize());
        float fM3944getYimpl = Offset.m3944getYimpl(offset.getPackedValue()) / IntSize.m6835getHeightimpl(pointerInputScope.getBoundsSize());
        float density = pointerInputScope.getDensity() * 28.0f;
        Iterator it = ((Iterable) state.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            pimpleMarker = (PimpleMarker) next;
            d = 2;
        } while (!(((float) Math.sqrt((double) (((float) Math.pow((double) (Offset.m3943getXimpl(offset.getPackedValue()) - (pimpleMarker.getX() * ((float) IntSize.m6836getWidthimpl(pointerInputScope.getBoundsSize())))), d)) + ((float) Math.pow((double) (Offset.m3944getYimpl(offset.getPackedValue()) - (pimpleMarker.getY() * ((float) IntSize.m6835getHeightimpl(pointerInputScope.getBoundsSize())))), d))))) < density));
        PimpleMarker pimpleMarker2 = (PimpleMarker) next;
        if (pimpleMarker2 != null) {
            ((Function1) state2.getValue()).invoke(pimpleMarker2.getId());
        } else if (state3.getValue() != null || FaceMapCanvasKt.isInsideFace(fM3943getXimpl, fM3944getYimpl)) {
            ((Function2) state4.getValue()).invoke(Float.valueOf(fM3943getXimpl), Float.valueOf(fM3944getYimpl));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FaceMapCanvasKt$FaceMapCanvas$tapModifier$1$1 faceMapCanvasKt$FaceMapCanvas$tapModifier$1$1 = new FaceMapCanvasKt$FaceMapCanvas$tapModifier$1$1(this.$markersState, this.$onMarkerTapState, this.$photoMode, this.$onFaceTapState, continuation);
        faceMapCanvasKt$FaceMapCanvas$tapModifier$1$1.L$0 = obj;
        return faceMapCanvasKt$FaceMapCanvas$tapModifier$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((FaceMapCanvasKt$FaceMapCanvas$tapModifier$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                final PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
                final State<List<PimpleMarker>> state = this.$markersState;
                final State<Function1<String, Unit>> state2 = this.$onMarkerTapState;
                final State<String> state3 = this.$photoMode;
                final State<Function2<Float, Float, Unit>> state4 = this.$onFaceTapState;
                Function1 function1 = new Function1() { // from class: com.foodrankchallenge.ui.screens.skin.FaceMapCanvasKt$FaceMapCanvas$tapModifier$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return FaceMapCanvasKt$FaceMapCanvas$tapModifier$1$1.invokeSuspend$lambda$1(pointerInputScope, state, state2, state3, state4, (Offset) obj2);
                    }
                };
                this.label = 1;
                if (TapGestureDetectorKt.detectTapGestures(pointerInputScope, (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? TapGestureDetectorKt.NoPressGesture : null, (7 & 8) != 0 ? null : function1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
