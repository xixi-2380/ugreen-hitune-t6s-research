package kotlinx.coroutines;

import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class E0 extends kotlinx.coroutines.internal.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThreadLocal f35049e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public E0(Continuation continuation, kotlin.coroutines.h hVar) {
        F0 f10 = F0.f35051a;
        super(continuation, hVar.get(f10) == null ? hVar.plus(f10) : hVar);
        this.f35049e = new ThreadLocal();
        if (continuation.getContext().get(kotlin.coroutines.c.f33864a) instanceof AbstractC2133w) {
            return;
        }
        Object objC = kotlinx.coroutines.internal.u.c(hVar, null);
        kotlinx.coroutines.internal.u.a(hVar, objC);
        n0(hVar, objC);
    }

    public final boolean m0() {
        boolean z10 = this.threadLocalIsSet && this.f35049e.get() == null;
        this.f35049e.remove();
        return !z10;
    }

    public final void n0(kotlin.coroutines.h hVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f35049e.set(new Pair(hVar, obj));
    }

    @Override // kotlinx.coroutines.internal.q, kotlinx.coroutines.p0
    public final void z(Object obj) {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.f35049e.get();
            if (pair != null) {
                kotlinx.coroutines.internal.u.a((kotlin.coroutines.h) pair.component1(), pair.component2());
            }
            this.f35049e.remove();
        }
        Object objD = D.D(obj);
        Continuation continuation = this.f35304d;
        kotlin.coroutines.h context = continuation.getContext();
        Object objC = kotlinx.coroutines.internal.u.c(context, null);
        E0 e0M = objC != kotlinx.coroutines.internal.u.f35308a ? D.M(continuation, context, objC) : null;
        try {
            this.f35304d.resumeWith(objD);
        } finally {
            if (e0M == null || e0M.m0()) {
                kotlinx.coroutines.internal.u.a(context, objC);
            }
        }
    }
}
