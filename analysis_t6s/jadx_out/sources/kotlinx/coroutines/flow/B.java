package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class B implements InterfaceC2082i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2082i f35156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SuspendLambda f35157b;

    /* JADX WARN: Multi-variable type inference failed */
    public B(InterfaceC2082i interfaceC2082i, p051dc.o oVar) {
        this.f35156a = interfaceC2082i;
        this.f35157b = (SuspendLambda) oVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007d  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v4, types: [dc.o, kotlin.coroutines.jvm.internal.SuspendLambda] */
    /* JADX WARN: Type inference failed for: r9v6, types: [dc.o, kotlin.coroutines.jvm.internal.SuspendLambda] */
    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) throws Throwable {
        FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1 flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1;
        B b10;
        Y0 y6;
        ?? r3;
        SafeCollector safeCollector;
        Throwable th;
        SafeCollector safeCollector2;
        ?? r10;
        if (continuation instanceof FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1) {
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1) continuation;
            int i3 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1 = new FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1(this, continuation);
            }
        } else {
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1 = new FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1(this, continuation);
        }
        Object obj = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            try {
                InterfaceC2082i interfaceC2082i = this.f35156a;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0 = this;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$1 = interfaceC2084j;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label = 1;
                if (interfaceC2082i.c(interfaceC2084j, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1) != coroutineSingletons) {
                    b10 = this;
                    safeCollector = new SafeCollector(interfaceC2084j, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.getContext());
                    r10 = b10.f35157b;
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0 = safeCollector;
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$1 = null;
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label = 3;
                    if (r10.invoke(safeCollector, null, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1) != coroutineSingletons) {
                        safeCollector2 = safeCollector;
                        safeCollector2.releaseIntercepted();
                        return kotlin.m.f33901a;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                b10 = this;
                y6 = new Y0(th);
                r3 = b10.f35157b;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0 = th;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$1 = null;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label = 2;
                if (AbstractC2086k.d(y6, r3, th, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1) == coroutineSingletons) {
                    throw th;
                }
            }
            return coroutineSingletons;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                Throwable th3 = (Throwable) flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0;
                kotlin.f.b(obj);
                throw th3;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            safeCollector2 = (SafeCollector) flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0;
            try {
                kotlin.f.b(obj);
                safeCollector2.releaseIntercepted();
                return kotlin.m.f33901a;
            } catch (Throwable th4) {
                th = th4;
                safeCollector2.releaseIntercepted();
                throw th;
            }
        }
        interfaceC2084j = (InterfaceC2084j) flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$1;
        b10 = (B) flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0;
        try {
            kotlin.f.b(obj);
            safeCollector = new SafeCollector(interfaceC2084j, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.getContext());
            try {
                r10 = b10.f35157b;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0 = safeCollector;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$1 = null;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label = 3;
                if (r10.invoke(safeCollector, null, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1) != coroutineSingletons) {
                    safeCollector2 = safeCollector;
                    safeCollector2.releaseIntercepted();
                    return kotlin.m.f33901a;
                }
                return coroutineSingletons;
            } catch (Throwable th5) {
                th = th5;
                safeCollector2 = safeCollector;
                safeCollector2.releaseIntercepted();
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            y6 = new Y0(th);
            r3 = b10.f35157b;
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0 = th;
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$1 = null;
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label = 2;
            if (AbstractC2086k.d(y6, r3, th, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1) == coroutineSingletons) {
                throw th;
            }
        }
    }
}
