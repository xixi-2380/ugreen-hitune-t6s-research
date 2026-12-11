package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/B;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.InterruptibleKt$runInterruptible$2", f = "Interruptible.kt", l = {}, m = "invokeSuspend")
final class InterruptibleKt$runInterruptible$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ p051dc.a $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterruptibleKt$runInterruptible$2(p051dc.a aVar, Continuation<? super InterruptibleKt$runInterruptible$2> continuation) {
        super(2, continuation);
        this.$block = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        InterruptibleKt$runInterruptible$2 interruptibleKt$runInterruptible$2 = new InterruptibleKt$runInterruptible$2(this.$block, continuation);
        interruptibleKt$runInterruptible$2.L$0 = obj;
        return interruptibleKt$runInterruptible$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        kotlin.coroutines.h hVarJ = ((B) this.L$0).J();
        p051dc.a aVar = this.$block;
        try {
            InterfaceC2117g0 interfaceC2117g0S = D.s(hVarJ);
            B0 b10 = new B0(interfaceC2117g0S);
            b10.f35038b = interfaceC2117g0S instanceof p0 ? ((p0) interfaceC2117g0S).V(true, true, b10) : interfaceC2117g0S.m(true, true, new JobKt__JobKt$invokeOnCompletion$1(b10));
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = B0.c;
            do {
                i3 = atomicIntegerFieldUpdater.get(b10);
                if (i3 != 0) {
                    if (i3 == 2 || i3 == 3) {
                        break;
                        break;
                    }
                    B0.c(i3);
                    throw null;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(b10, i3, 0));
            try {
                return aVar.invoke();
            } finally {
                b10.b();
            }
        } catch (InterruptedException e10) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e10);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<Object> continuation) {
        return ((InterruptibleKt$runInterruptible$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
