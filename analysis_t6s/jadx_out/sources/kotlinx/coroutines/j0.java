package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j0 extends kotlinx.coroutines.internal.i implements InterfaceC2063e0, N, InterfaceC2057b0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p0 f35319d;

    @Override // kotlinx.coroutines.InterfaceC2057b0
    public final s0 c() {
        return null;
    }

    @Override // kotlinx.coroutines.N
    public final void dispose() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        p0 p0VarI = i();
        while (true) {
            Object objR = p0VarI.R();
            if (objR instanceof j0) {
                if (objR != this) {
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = p0.f35341a;
                P p3 = D.j;
                while (!atomicReferenceFieldUpdater2.compareAndSet(p0VarI, objR, p3)) {
                    if (atomicReferenceFieldUpdater2.get(p0VarI) != objR) {
                    }
                }
                return;
            }
            if (!(objR instanceof InterfaceC2057b0) || ((InterfaceC2057b0) objR).c() == null) {
                return;
            }
            while (true) {
                Object objF = f();
                if (objF instanceof kotlinx.coroutines.internal.o) {
                    return;
                }
                if (objF == this) {
                    return;
                }
                kotlin.jvm.internal.h.e(objF, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                kotlinx.coroutines.internal.i iVar = (kotlinx.coroutines.internal.i) objF;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = kotlinx.coroutines.internal.i.c;
                kotlinx.coroutines.internal.o oVar = (kotlinx.coroutines.internal.o) atomicReferenceFieldUpdater3.get(iVar);
                if (oVar == null) {
                    oVar = new kotlinx.coroutines.internal.o(iVar);
                    atomicReferenceFieldUpdater3.set(iVar, oVar);
                }
                do {
                    atomicReferenceFieldUpdater = kotlinx.coroutines.internal.i.f35292a;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, objF, oVar)) {
                        iVar.d();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == objF);
            }
        }
    }

    public InterfaceC2117g0 getParent() {
        return i();
    }

    public final p0 i() {
        p0 p0Var = this.f35319d;
        if (p0Var != null) {
            return p0Var;
        }
        kotlin.jvm.internal.h.n("job");
        throw null;
    }

    @Override // kotlinx.coroutines.InterfaceC2057b0
    public final boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.i
    public final String toString() {
        return getClass().getSimpleName() + '@' + D.r(this) + "[job@" + D.r(i()) + ']';
    }
}
