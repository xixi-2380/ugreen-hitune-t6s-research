package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
final /* synthetic */ class JobSupport$onAwaitInternal$1 extends FunctionReferenceImpl implements p051dc.o {
    public static final JobSupport$onAwaitInternal$1 INSTANCE = new JobSupport$onAwaitInternal$1();

    public JobSupport$onAwaitInternal$1() {
        super(3, p0.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((p0) obj, (kotlinx.coroutines.selects.f) obj2, obj3);
        return kotlin.m.f33901a;
    }

    public final void invoke(p0 p0Var, kotlinx.coroutines.selects.f fVar, Object obj) {
        Object objR;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p0.f35341a;
        do {
            objR = p0Var.R();
            if (!(objR instanceof InterfaceC2057b0)) {
                if (!(objR instanceof C2130t)) {
                    objR = D.L(objR);
                }
                fVar.c(objR);
                return;
            }
        } while (p0Var.h0(objR) < 0);
        fVar.d(D.v(p0Var, new n0(p0Var, fVar, 0), 3));
    }
}
