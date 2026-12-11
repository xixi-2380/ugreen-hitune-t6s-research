package androidx.compose.material3;

import androidx.compose.animation.core.C0373a;
import androidx.compose.animation.core.InterfaceC0379g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.material3.SnackbarHostKt$animatedScale$1$1", f = "SnackbarHost.kt", l = {453}, m = "invokeSuspend")
final class SnackbarHostKt$animatedScale$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ InterfaceC0379g $animation;
    final /* synthetic */ C0373a $scale;
    final /* synthetic */ boolean $visible;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackbarHostKt$animatedScale$1$1(C0373a c0373a, boolean z10, InterfaceC0379g interfaceC0379g, Continuation<? super SnackbarHostKt$animatedScale$1$1> continuation) {
        super(2, continuation);
        this.$scale = c0373a;
        this.$visible = z10;
        this.$animation = interfaceC0379g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new SnackbarHostKt$animatedScale$1$1(this.$scale, this.$visible, this.$animation, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            C0373a c0373a = this.$scale;
            Float f10 = new Float(this.$visible ? 1.0f : 0.8f);
            InterfaceC0379g interfaceC0379g = this.$animation;
            this.label = 1;
            if (C0373a.b(c0373a, f10, interfaceC0379g, null, null, this, 12) == coroutineSingletons) {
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
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((SnackbarHostKt$animatedScale$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
