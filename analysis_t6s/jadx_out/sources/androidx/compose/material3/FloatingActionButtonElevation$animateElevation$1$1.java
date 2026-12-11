package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.material3.FloatingActionButtonElevation$animateElevation$1$1", f = "FloatingActionButton.kt", l = {509}, m = "invokeSuspend")
final class FloatingActionButtonElevation$animateElevation$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ C0598m1 $animatable;
    int label;
    final /* synthetic */ C0593l1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingActionButtonElevation$animateElevation$1$1(C0598m1 c0598m1, C0593l1 c0593l1, Continuation<? super FloatingActionButtonElevation$animateElevation$1$1> continuation) {
        super(2, continuation);
        this.$animatable = c0598m1;
        this.this$0 = c0593l1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new FloatingActionButtonElevation$animateElevation$1$1(this.$animatable, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return mVar;
        }
        kotlin.f.b(obj);
        C0598m1 c0598m1 = this.$animatable;
        C0593l1 c0593l1 = this.this$0;
        float f10 = c0593l1.f10320a;
        float f11 = c0593l1.f10321b;
        float f12 = c0593l1.f10322d;
        float f13 = c0593l1.c;
        this.label = 1;
        c0598m1.f10332a = f10;
        c0598m1.f10333b = f11;
        c0598m1.c = f12;
        c0598m1.f10334d = f13;
        Object objB = c0598m1.b(this);
        if (objB != coroutineSingletons) {
            objB = mVar;
        }
        return objB == coroutineSingletons ? coroutineSingletons : mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((FloatingActionButtonElevation$animateElevation$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
