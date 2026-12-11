package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.InterfaceC0379g;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\u008a@"}, d2 = {"T", "Landroidx/compose/foundation/gestures/c;", "Landroidx/compose/foundation/gestures/E;", "anchors", "latestTarget", "Lkotlin/m;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$2", f = "AnchoredDraggable.kt", l = {687}, m = "invokeSuspend")
final class AnchoredDraggableKt$animateTo$2 extends SuspendLambda implements p051dc.p {
    final /* synthetic */ C0427h $this_animateTo;
    final /* synthetic */ float $velocity;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchoredDraggableKt$animateTo$2(C0427h c0427h, float f10, Continuation<? super AnchoredDraggableKt$animateTo$2> continuation) {
        super(4, continuation);
        this.$this_animateTo = c0427h;
        this.$velocity = f10;
    }

    @Override // p051dc.p
    public final Object invoke(InterfaceC0422c interfaceC0422c, E e10, Object obj, Continuation<? super kotlin.m> continuation) {
        AnchoredDraggableKt$animateTo$2 anchoredDraggableKt$animateTo$2 = new AnchoredDraggableKt$animateTo$2(this.$this_animateTo, this.$velocity, continuation);
        anchoredDraggableKt$animateTo$2.L$0 = interfaceC0422c;
        anchoredDraggableKt$animateTo$2.L$1 = e10;
        anchoredDraggableKt$animateTo$2.L$2 = obj;
        return anchoredDraggableKt$animateTo$2.invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            final InterfaceC0422c interfaceC0422c = (InterfaceC0422c) this.L$0;
            float fC = ((K) ((E) this.L$1)).c(this.L$2);
            if (!Float.isNaN(fC)) {
                final Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
                float fK = Float.isNaN(this.$this_animateTo.f8522i.k()) ? CropImageView.DEFAULT_ASPECT_RATIO : this.$this_animateTo.f8522i.k();
                ref$FloatRef.element = fK;
                float f10 = this.$velocity;
                InterfaceC0379g interfaceC0379g = this.$this_animateTo.c;
                Function2 function2 = new Function2() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(float f11, float f12) {
                        C0427h c0427h = ((C0425f) interfaceC0422c).f8513a;
                        c0427h.f8522i.l(f11);
                        c0427h.j.l(f12);
                        ref$FloatRef.element = f11;
                    }
                };
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (AbstractC0374b.c(fK, fC, f10, interfaceC0379g, function2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return kotlin.m.f33901a;
    }
}
