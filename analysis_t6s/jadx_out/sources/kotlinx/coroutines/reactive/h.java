package kotlinx.coroutines.reactive;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends kotlinx.coroutines.channels.c implements Ae.c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35350m = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_subscription$volatile");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35351n = AtomicIntegerFieldUpdater.newUpdater(h.class, "_requested$volatile");
    private volatile /* synthetic */ int _requested$volatile;
    private volatile /* synthetic */ Object _subscription$volatile;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f35352l = 1;

    @Override // kotlinx.coroutines.channels.c
    public final void G() {
        Ae.d dVar = (Ae.d) f35350m.getAndSet(this, null);
        if (dVar != null) {
            dVar.cancel();
        }
    }

    @Override // kotlinx.coroutines.channels.c
    public final void I() {
        f35351n.incrementAndGet(this);
    }

    @Override // kotlinx.coroutines.channels.c
    public final void J() {
        Ae.d dVar;
        int i3;
        int i10;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f35351n;
            int i11 = atomicIntegerFieldUpdater.get(this);
            dVar = (Ae.d) f35350m.get(this);
            i3 = i11 - 1;
            if (dVar != null && i3 < 0) {
                i10 = this.f35352l;
                if (i11 == i10 || atomicIntegerFieldUpdater.compareAndSet(this, i11, i10)) {
                    break;
                }
            } else if (atomicIntegerFieldUpdater.compareAndSet(this, i11, i3)) {
                return;
            }
        }
        dVar.request(i10 - i3);
    }

    @Override // Ae.c
    public final void onComplete() {
        m(null, false);
    }

    @Override // Ae.c
    public final void onError(Throwable th) {
        m(th, false);
    }

    @Override // kotlinx.coroutines.channels.c, Ae.c
    public final void onNext(Object obj) {
        f35351n.decrementAndGet(this);
        g(obj);
    }

    @Override // Ae.c
    public final void onSubscribe(Ae.d dVar) {
        f35350m.set(this, dVar);
        while (!t()) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f35351n;
            int i3 = atomicIntegerFieldUpdater.get(this);
            int i10 = this.f35352l;
            if (i3 >= i10) {
                return;
            }
            if (atomicIntegerFieldUpdater.compareAndSet(this, i3, i10)) {
                dVar.request(i10 - i3);
                return;
            }
        }
        dVar.cancel();
    }
}
