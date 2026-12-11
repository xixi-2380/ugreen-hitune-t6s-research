package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.C0378f;
import androidx.compose.animation.core.C0380h;
import androidx.compose.animation.core.InterfaceC0379g;
import com.alibaba.fastjson.asm.Opcodes;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/g0;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/foundation/gestures/g0;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2", f = "TransformableState.kt", l = {Opcodes.INVOKEVIRTUAL}, m = "invokeSuspend")
final class TransformableStateKt$animatePanBy$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ InterfaceC0379g $animationSpec;
    final /* synthetic */ long $offset;
    final /* synthetic */ Ref$LongRef $previous;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformableStateKt$animatePanBy$2(Ref$LongRef ref$LongRef, long j, InterfaceC0379g interfaceC0379g, Continuation<? super TransformableStateKt$animatePanBy$2> continuation) {
        super(2, continuation);
        this.$previous = ref$LongRef;
        this.$offset = j;
        this.$animationSpec = interfaceC0379g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        TransformableStateKt$animatePanBy$2 transformableStateKt$animatePanBy$2 = new TransformableStateKt$animatePanBy$2(this.$previous, this.$offset, this.$animationSpec, continuation);
        transformableStateKt$animatePanBy$2.L$0 = obj;
        return transformableStateKt$animatePanBy$2;
    }

    public final Object invoke(g0 g0Var, Continuation<? super kotlin.m> continuation) {
        return ((TransformableStateKt$animatePanBy$2) create(g0Var, continuation)).invokeSuspend(kotlin.m.f33901a);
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
            int i10 = F.c.f1552e;
            C0380h c0380h = new C0380h(androidx.compose.animation.core.b0.f8224f, new F.c(this.$previous.element), null, 60);
            F.c cVar = new F.c(this.$offset);
            InterfaceC0379g interfaceC0379g = this.$animationSpec;
            Function1 function1 = new Function1(null) { // from class: androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2.1
                final /* synthetic */ g0 $$this$transform;

                {
                    super(1);
                }

                public final void invoke(C0378f c0378f) {
                    g0.a(F.c.f(((F.c) c0378f.f8236e.getValue()).f1553a, this.$previous.element), 5, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                    throw null;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((C0378f) obj2);
                    return kotlin.m.f33901a;
                }
            };
            this.label = 1;
            if (AbstractC0374b.j(c0380h, cVar, interfaceC0379g, false, function1, this, 4) == coroutineSingletons) {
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
