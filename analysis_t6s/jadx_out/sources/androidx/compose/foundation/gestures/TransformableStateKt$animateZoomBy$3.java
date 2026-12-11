package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.C0378f;
import androidx.compose.animation.core.C0380h;
import androidx.compose.animation.core.InterfaceC0379g;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/g0;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/foundation/gestures/g0;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3", f = "TransformableState.kt", l = {138}, m = "invokeSuspend")
final class TransformableStateKt$animateZoomBy$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ InterfaceC0379g $animationSpec;
    final /* synthetic */ Ref$FloatRef $previous;
    final /* synthetic */ float $zoomFactor;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformableStateKt$animateZoomBy$3(Ref$FloatRef ref$FloatRef, float f10, InterfaceC0379g interfaceC0379g, Continuation<? super TransformableStateKt$animateZoomBy$3> continuation) {
        super(2, continuation);
        this.$previous = ref$FloatRef;
        this.$zoomFactor = f10;
        this.$animationSpec = interfaceC0379g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        TransformableStateKt$animateZoomBy$3 transformableStateKt$animateZoomBy$3 = new TransformableStateKt$animateZoomBy$3(this.$previous, this.$zoomFactor, this.$animationSpec, continuation);
        transformableStateKt$animateZoomBy$3.L$0 = obj;
        return transformableStateKt$animateZoomBy$3;
    }

    public final Object invoke(g0 g0Var, Continuation<? super kotlin.m> continuation) {
        return ((TransformableStateKt$animateZoomBy$3) create(g0Var, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            if (this.L$0 != null) {
                throw new ClassCastException();
            }
            C0380h c0380hB = AbstractC0374b.b(30, this.$previous.element, CropImageView.DEFAULT_ASPECT_RATIO);
            Float f10 = new Float(this.$zoomFactor);
            InterfaceC0379g interfaceC0379g = this.$animationSpec;
            Function1 function1 = new Function1(null) { // from class: androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3.1
                final /* synthetic */ g0 $$this$transform;

                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((C0378f) obj2);
                    return kotlin.m.f33901a;
                }

                public final void invoke(C0378f c0378f) {
                    g0.a(0L, 6, this.$previous.element == CropImageView.DEFAULT_ASPECT_RATIO ? 1.0f : ((Number) c0378f.f8236e.getValue()).floatValue() / this.$previous.element, CropImageView.DEFAULT_ASPECT_RATIO);
                    throw null;
                }
            };
            this.label = 1;
            if (AbstractC0374b.j(c0380hB, f10, interfaceC0379g, false, function1, this, 4) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        if (obj == null) {
            return invoke((g0) null, (Continuation<? super kotlin.m>) obj2);
        }
        throw new ClassCastException();
    }
}
