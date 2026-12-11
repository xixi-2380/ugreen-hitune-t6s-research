package kotlinx.coroutines.debug.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35130g = AtomicIntegerFieldUpdater.newUpdater(b.class, "load$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35132b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f35133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f35134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f35135f;
    private volatile /* synthetic */ int load$volatile;

    public b(e eVar, int i3) {
        this.f35135f = eVar;
        this.f35131a = i3;
        this.f35132b = Integer.numberOfLeadingZeros(i3) + 1;
        this.c = (i3 * 2) / 3;
        this.f35133d = new AtomicReferenceArray(i3);
        this.f35134e = new AtomicReferenceArray(i3);
    }

    public final Object a(Object obj, Object obj2, k kVar) {
        int i3;
        int iHashCode = (obj.hashCode() * (-1640531527)) >>> this.f35132b;
        boolean z10 = false;
        loop0: while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f35133d;
            k kVar2 = (k) atomicReferenceArray.get(iHashCode);
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f35130g;
            if (kVar2 != null) {
                Object obj3 = kVar2.get();
                if (obj.equals(obj3)) {
                    if (!z10) {
                        break;
                    }
                    atomicIntegerFieldUpdater.decrementAndGet(this);
                    break;
                }
                if (obj3 == null) {
                    c(iHashCode);
                }
                if (iHashCode == 0) {
                    iHashCode = this.f35131a;
                }
                iHashCode--;
            } else {
                if (obj2 == null) {
                    return null;
                }
                if (!z10) {
                    do {
                        i3 = atomicIntegerFieldUpdater.get(this);
                        if (i3 >= this.c) {
                        }
                    } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, i3 + 1));
                    z10 = true;
                }
                boolean z11 = z10;
                if (kVar == null) {
                    kVar = new k(obj, this.f35135f.f35141a);
                }
                k kVar3 = kVar;
                do {
                    if (atomicReferenceArray.compareAndSet(iHashCode, null, kVar3)) {
                        break loop0;
                    }
                } while (atomicReferenceArray.get(iHashCode) == null);
                z10 = z11;
                kVar = kVar3;
            }
            return f.f35142a;
        }
        while (true) {
            AtomicReferenceArray atomicReferenceArray2 = this.f35134e;
            Object obj4 = atomicReferenceArray2.get(iHashCode);
            if (obj4 instanceof l) {
                return f.f35142a;
            }
            while (!atomicReferenceArray2.compareAndSet(iHashCode, obj4, obj2)) {
                if (atomicReferenceArray2.get(iHashCode) != obj4) {
                }
            }
            return obj4;
        }
    }

    public final b b() {
        Object obj;
        while (true) {
            e eVar = this.f35135f;
            int iD = eVar.d();
            if (iD < 4) {
                iD = 4;
            }
            b bVar = new b(eVar, Integer.highestOneBit(iD) * 4);
            for (int i3 = 0; i3 < this.f35131a; i3++) {
                k kVar = (k) this.f35133d.get(i3);
                Object obj2 = kVar != null ? kVar.get() : null;
                if (kVar != null && obj2 == null) {
                    c(i3);
                }
                while (true) {
                    AtomicReferenceArray atomicReferenceArray = this.f35134e;
                    obj = atomicReferenceArray.get(i3);
                    if (obj instanceof l) {
                        obj = ((l) obj).f35147a;
                        break;
                    }
                    l lVar = obj == null ? f.f35143b : obj.equals(Boolean.TRUE) ? f.c : new l(obj);
                    do {
                        if (atomicReferenceArray.compareAndSet(i3, obj, lVar)) {
                            break;
                        }
                    } while (atomicReferenceArray.get(i3) == obj);
                }
                if (obj2 == null || obj == null || bVar.a(obj2, obj, kVar) != f.f35142a) {
                }
            }
            return bVar;
        }
    }

    public final void c(int i3) {
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f35134e;
            Object obj = atomicReferenceArray.get(i3);
            if (obj == null || (obj instanceof l)) {
                return;
            }
            do {
                if (atomicReferenceArray.compareAndSet(i3, obj, null)) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e.f35140b;
                    e eVar = this.f35135f;
                    eVar.getClass();
                    e.f35140b.decrementAndGet(eVar);
                    return;
                }
            } while (atomicReferenceArray.get(i3) == obj);
        }
    }
}
