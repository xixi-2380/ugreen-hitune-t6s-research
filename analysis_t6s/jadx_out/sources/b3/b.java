package b3;

import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements w2.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f13800a = getClass();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w2.b f13801b;
    public final u c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray f13802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f13803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f13804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4.p f13805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4.p f13806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v f13807i;

    public b(w2.b bVar, u uVar, v vVar) {
        bVar.getClass();
        this.f13801b = bVar;
        uVar.getClass();
        this.c = uVar;
        vVar.getClass();
        this.f13807i = vVar;
        SparseArray sparseArray = new SparseArray();
        this.f13802d = sparseArray;
        SparseIntArray sparseIntArray = new SparseIntArray(0);
        synchronized (this) {
            try {
                sparseArray.clear();
                SparseIntArray sparseIntArray2 = uVar.c;
                if (sparseIntArray2 != null) {
                    for (int i3 = 0; i3 < sparseIntArray2.size(); i3++) {
                        int iKeyAt = sparseIntArray2.keyAt(i3);
                        int iValueAt = sparseIntArray2.valueAt(i3);
                        int i10 = sparseIntArray.get(iKeyAt, 0);
                        SparseArray sparseArray2 = this.f13802d;
                        int iG = g(iKeyAt);
                        this.c.getClass();
                        sparseArray2.put(iKeyAt, new f(iG, iValueAt, i10));
                    }
                    this.f13804f = false;
                } else {
                    this.f13804f = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f13803e = Collections.newSetFromMap(new IdentityHashMap());
        this.f13806h = new C4.p(2);
        this.f13805g = new C4.p(2);
    }

    public abstract Object a(int i3);

    public final synchronized boolean b(int i3) {
        u uVar = this.c;
        int i10 = uVar.f13838a;
        int i11 = this.f13805g.c;
        if (i3 > i10 - i11) {
            this.f13807i.getClass();
            return false;
        }
        int i12 = uVar.f13839b;
        if (i3 > i12 - (i11 + this.f13806h.c)) {
            l(i12 - i3);
        }
        if (i3 <= i10 - (this.f13805g.c + this.f13806h.c)) {
            return true;
        }
        this.f13807i.getClass();
        return false;
    }

    public abstract void c(Object obj);

    public final synchronized f d(int i3) {
        try {
            f fVar = (f) this.f13802d.get(i3);
            if (fVar == null && this.f13804f) {
                if (p252u2.a.f37781a.a(2)) {
                    p252u2.a.p(this.f13800a, "creating new bucket %s", Integer.valueOf(i3));
                }
                int iG = g(i3);
                this.c.getClass();
                f fVar2 = new f(iG, Integer.MAX_VALUE, 0);
                this.f13802d.put(i3, fVar2);
                return fVar2;
            }
            return fVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract int e(int i3);

    public abstract int f(Object obj);

    public abstract int g(int i3);

    @Override // w2.d
    /* JADX INFO: renamed from: get */
    public final Object mo510get(int i3) {
        Object objA;
        Object objH;
        synchronized (this) {
            try {
                p242t2.g.e(!i() || this.f13806h.c == 0);
            } catch (Throwable th) {
                throw th;
            }
        }
        int iE = e(i3);
        synchronized (this) {
            try {
                f fVarD = d(iE);
                if (fVarD != null && (objH = h(fVarD)) != null) {
                    p242t2.g.e(this.f13803e.add(objH));
                    int iF = f(objH);
                    int iG = g(iF);
                    C4.p pVar = this.f13805g;
                    pVar.f619b++;
                    pVar.c += iG;
                    this.f13806h.a(iG);
                    this.f13807i.getClass();
                    k();
                    if (p252u2.a.f37781a.a(2)) {
                        p252u2.a.n(this.f13800a, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objH)), Integer.valueOf(iF));
                    }
                    return objH;
                }
                final int iG2 = g(iE);
                if (!b(iG2)) {
                    final int i10 = this.c.f13838a;
                    final int i11 = this.f13805g.c;
                    final int i12 = this.f13806h.c;
                    throw new RuntimeException(i10, i11, i12, iG2) { // from class: com.facebook.imagepipeline.memory.BasePool$PoolSizeViolationException
                        {
                            super(o.h(i12, iG2, " Request size = ", d.l(i10, i11, "Pool hard cap violation? Hard cap = ", " Used size = ", " Free size = ")));
                        }
                    };
                }
                C4.p pVar2 = this.f13805g;
                pVar2.f619b++;
                pVar2.c += iG2;
                if (fVarD != null) {
                    fVarD.f13816d++;
                }
                try {
                    objA = a(iE);
                } catch (Throwable th2) {
                    synchronized (this) {
                        this.f13805g.a(iG2);
                        f fVarD2 = d(iE);
                        if (fVarD2 != null) {
                            p242t2.g.e(fVarD2.f13816d > 0);
                            fVarD2.f13816d--;
                        }
                        if (Error.class.isInstance(th2)) {
                            throw ((Throwable) Error.class.cast(th2));
                        }
                        if (RuntimeException.class.isInstance(th2)) {
                            throw ((Throwable) RuntimeException.class.cast(th2));
                        }
                        objA = null;
                    }
                }
                synchronized (this) {
                    try {
                        p242t2.g.e(this.f13803e.add(objA));
                        synchronized (this) {
                            if (i()) {
                                l(this.c.f13839b);
                            }
                        }
                        return objA;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                this.f13807i.getClass();
                k();
                if (p252u2.a.f37781a.a(2)) {
                    p252u2.a.n(this.f13800a, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objA)), Integer.valueOf(iE));
                }
                return objA;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public synchronized Object h(f fVar) {
        Object objA;
        objA = fVar.a();
        if (objA != null) {
            fVar.f13816d++;
        }
        return objA;
    }

    public final synchronized boolean i() {
        boolean z10;
        z10 = this.f13805g.c + this.f13806h.c > this.c.f13839b;
        if (z10) {
            this.f13807i.getClass();
        }
        return z10;
    }

    public boolean j(Object obj) {
        obj.getClass();
        return true;
    }

    public final void k() {
        p252u2.b bVar = p252u2.a.f37781a;
        if (bVar.a(2)) {
            C4.p pVar = this.f13805g;
            Integer numValueOf = Integer.valueOf(pVar.f619b);
            Integer numValueOf2 = Integer.valueOf(pVar.c);
            C4.p pVar2 = this.f13806h;
            Integer numValueOf3 = Integer.valueOf(pVar2.f619b);
            Integer numValueOf4 = Integer.valueOf(pVar2.c);
            if (bVar.a(2)) {
                p252u2.b.b(2, this.f13800a.getSimpleName(), String.format(null, "Used = (%d, %d); Free = (%d, %d)", numValueOf, numValueOf2, numValueOf3, numValueOf4));
            }
        }
    }

    public final synchronized void l(int i3) {
        try {
            int i10 = this.f13805g.c;
            int i11 = this.f13806h.c;
            int iMin = Math.min((i10 + i11) - i3, i11);
            if (iMin <= 0) {
                return;
            }
            if (p252u2.a.f37781a.a(2)) {
                p252u2.a.o(this.f13800a, "trimToSize: TargetSize = %d; Initial Size = %d; Bytes to free = %d", Integer.valueOf(i3), Integer.valueOf(this.f13805g.c + this.f13806h.c), Integer.valueOf(iMin));
            }
            k();
            for (int i12 = 0; i12 < this.f13802d.size() && iMin > 0; i12++) {
                f fVar = (f) this.f13802d.valueAt(i12);
                fVar.getClass();
                while (iMin > 0) {
                    Object objA = fVar.a();
                    if (objA == null) {
                        break;
                    }
                    c(objA);
                    int i13 = fVar.f13814a;
                    iMin -= i13;
                    this.f13806h.a(i13);
                }
            }
            k();
            if (p252u2.a.f37781a.a(2)) {
                p252u2.a.n(this.f13800a, "trimToSize: TargetSize = %d; Final Size = %d", Integer.valueOf(i3), Integer.valueOf(this.f13805g.c + this.f13806h.c));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bf A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:4:0x000c, B:6:0x0015, B:7:0x0016, B:9:0x001e, B:11:0x003b, B:12:0x0047, B:42:0x00f6, B:43:0x00f9, B:17:0x0058, B:20:0x0066, B:22:0x006c, B:25:0x0073, B:27:0x0077, B:29:0x008b, B:31:0x00a9, B:28:0x0080, B:33:0x00bf, B:37:0x00c6, B:38:0x00ce, B:40:0x00d6, B:41:0x00e9, B:47:0x00fd, B:5:0x000d), top: B:50:0x000c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d6 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:4:0x000c, B:6:0x0015, B:7:0x0016, B:9:0x001e, B:11:0x003b, B:12:0x0047, B:42:0x00f6, B:43:0x00f9, B:17:0x0058, B:20:0x0066, B:22:0x006c, B:25:0x0073, B:27:0x0077, B:29:0x008b, B:31:0x00a9, B:28:0x0080, B:33:0x00bf, B:37:0x00c6, B:38:0x00ce, B:40:0x00d6, B:41:0x00e9, B:47:0x00fd, B:5:0x000d), top: B:50:0x000c, inners: #1 }] */
    @Override // p276x2.d
    public final void release(Object obj) {
        f fVar;
        boolean z10;
        obj.getClass();
        int iF = f(obj);
        int iG = g(iF);
        synchronized (this) {
            try {
                synchronized (this) {
                    fVar = (f) this.f13802d.get(iF);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!this.f13803e.remove(obj)) {
            Class cls = this.f13800a;
            Object[] objArr = {Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iF)};
            if (p252u2.a.f37781a.a(6)) {
                p252u2.b.b(6, cls.getSimpleName(), String.format(null, "release (free, value unrecognized) (object, size) = (%x, %s)", objArr));
            }
            c(obj);
            this.f13807i.getClass();
        } else if (fVar != null) {
            if (fVar.c.size() + fVar.f13816d <= fVar.f13815b && !i() && j(obj)) {
                int i3 = fVar.f13816d;
                if (i3 > 0) {
                    fVar.f13816d = i3 - 1;
                    fVar.c.add(obj);
                } else {
                    p252u2.a.h("BUCKET", "Tried to release value %s from an empty bucket!", obj);
                }
                C4.p pVar = this.f13806h;
                pVar.f619b++;
                pVar.c += iG;
                this.f13805g.a(iG);
                this.f13807i.getClass();
                if (p252u2.a.f37781a.a(2)) {
                    p252u2.a.n(this.f13800a, "release (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iF));
                }
            } else {
                if (fVar != null) {
                    if (fVar.f13816d > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    p242t2.g.e(z10);
                    fVar.f13816d--;
                }
                if (p252u2.a.f37781a.a(2)) {
                    p252u2.a.n(this.f13800a, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iF));
                }
                c(obj);
                this.f13805g.a(iG);
                this.f13807i.getClass();
            }
        } else {
            if (fVar != null) {
                if (fVar.f13816d > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                p242t2.g.e(z10);
                fVar.f13816d--;
            }
            if (p252u2.a.f37781a.a(2)) {
                p252u2.a.n(this.f13800a, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iF));
            }
            c(obj);
            this.f13805g.a(iG);
            this.f13807i.getClass();
        }
        k();
    }
}
