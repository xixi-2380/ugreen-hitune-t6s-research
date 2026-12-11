package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.F;
import kotlinx.coroutines.I;
import kotlinx.coroutines.N;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends AbstractC2133w implements I {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35287h = AtomicIntegerFieldUpdater.newUpdater(h.class, "runningWorkers$volatile");
    public final AbstractC2133w c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I f35289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f35290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f35291g;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public h(AbstractC2133w abstractC2133w, int i3) {
        this.c = abstractC2133w;
        this.f35288d = i3;
        I i10 = abstractC2133w instanceof I ? (I) abstractC2133w : null;
        this.f35289e = i10 == null ? F.f35050a : i10;
        this.f35290f = new j();
        this.f35291g = new Object();
    }

    @Override // kotlinx.coroutines.I
    public final void J(long j, C2122k c2122k) {
        this.f35289e.J(j, c2122k);
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final void c0(kotlin.coroutines.h hVar, Runnable runnable) {
        Runnable runnableG0;
        this.f35290f.a(runnable);
        if (f35287h.get(this) >= this.f35288d || !h0() || (runnableG0 = g0()) == null) {
            return;
        }
        this.c.c0(this, new Ba.m(19, this, runnableG0));
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final void d0(kotlin.coroutines.h hVar, Runnable runnable) {
        Runnable runnableG0;
        this.f35290f.a(runnable);
        if (f35287h.get(this) >= this.f35288d || !h0() || (runnableG0 = g0()) == null) {
            return;
        }
        this.c.d0(this, new Ba.m(19, this, runnableG0));
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final AbstractC2133w f0(int i3) {
        a.b(1);
        return 1 >= this.f35288d ? this : super.f0(1);
    }

    public final Runnable g0() {
        while (true) {
            Runnable runnable = (Runnable) this.f35290f.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f35291g) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f35287h;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f35290f.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean h0() {
        synchronized (this.f35291g) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f35287h;
            if (atomicIntegerFieldUpdater.get(this) >= this.f35288d) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // kotlinx.coroutines.I
    public final N w(long j, Runnable runnable, kotlin.coroutines.h hVar) {
        return this.f35289e.w(j, runnable, hVar);
    }
}
