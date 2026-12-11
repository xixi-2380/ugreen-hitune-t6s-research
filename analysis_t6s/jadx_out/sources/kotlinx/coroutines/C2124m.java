package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: kotlinx.coroutines.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2124m extends AbstractC2119h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2122k f35330e;

    public C2124m(C2122k c2122k) {
        this.f35330e = c2122k;
    }

    @Override // kotlinx.coroutines.InterfaceC2063e0
    public final void a(Throwable th) {
        p0 p0VarI = i();
        C2122k c2122k = this.f35330e;
        Throwable thO = c2122k.o(p0VarI);
        if (c2122k.x()) {
            Continuation continuation = c2122k.f35323d;
            kotlin.jvm.internal.h.e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            kotlinx.coroutines.internal.g gVar = (kotlinx.coroutines.internal.g) continuation;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.g.f35282h;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(gVar);
                com.ugreen.unisdk.h6magic.custom.ota.e eVar = kotlinx.coroutines.internal.a.f35274d;
                if (kotlin.jvm.internal.h.b(obj, eVar)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, eVar, thO)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != eVar) {
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(gVar) == obj);
                }
            }
        }
        c2122k.h(thO);
        if (c2122k.x()) {
            return;
        }
        c2122k.m();
    }
}
