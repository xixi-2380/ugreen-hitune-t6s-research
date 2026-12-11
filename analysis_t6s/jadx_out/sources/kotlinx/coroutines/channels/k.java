package kotlinx.coroutines.channels;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlinx.coroutines.G0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends kotlinx.coroutines.internal.r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f35117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f35118f;

    public k(long j, k kVar, c cVar, int i3) {
        super(j, kVar, i3);
        this.f35117e = cVar;
        this.f35118f = new AtomicReferenceArray(d.f35095b * 2);
    }

    @Override // kotlinx.coroutines.internal.r
    public final int g() {
        return d.f35095b;
    }

    @Override // kotlinx.coroutines.internal.r
    public final void h(int i3, kotlin.coroutines.h hVar) {
        c cVar;
        int i10 = d.f35095b;
        boolean z10 = i3 >= i10;
        if (z10) {
            i3 -= i10;
        }
        this.f35118f.get(i3 * 2);
        while (true) {
            Object objL = l(i3);
            boolean z11 = objL instanceof G0;
            cVar = this.f35117e;
            if (z11 || (objL instanceof u)) {
                if (k(i3, objL, z10 ? d.j : d.k)) {
                    n(i3, null);
                    m(i3, !z10);
                    if (z10) {
                        kotlin.jvm.internal.h.d(cVar);
                        return;
                    }
                    return;
                }
            } else {
                if (objL == d.j || objL == d.k) {
                    break;
                }
                if (objL != d.f35099g && objL != d.f35098f) {
                    if (objL == d.f35101i || objL == d.f35096d || objL == d.f35102l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objL).toString());
                }
            }
        }
        n(i3, null);
        if (z10) {
            kotlin.jvm.internal.h.d(cVar);
        }
    }

    public final boolean k(int i3, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i10 = (i3 * 2) + 1;
        do {
            atomicReferenceArray = this.f35118f;
            if (atomicReferenceArray.compareAndSet(i10, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i10) == obj);
        return false;
    }

    public final Object l(int i3) {
        return this.f35118f.get((i3 * 2) + 1);
    }

    public final void m(int i3, boolean z10) {
        if (z10) {
            c cVar = this.f35117e;
            kotlin.jvm.internal.h.d(cVar);
            cVar.S((this.c * ((long) d.f35095b)) + ((long) i3));
        }
        i();
    }

    public final void n(int i3, Object obj) {
        this.f35118f.set(i3 * 2, obj);
    }

    public final void o(int i3, Object obj) {
        this.f35118f.set((i3 * 2) + 1, obj);
    }
}
