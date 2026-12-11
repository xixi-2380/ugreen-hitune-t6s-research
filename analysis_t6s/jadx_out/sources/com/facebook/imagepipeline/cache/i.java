package com.facebook.imagepipeline.cache;

import android.os.SystemClock;
import com.bumptech.glide.load.resource.bitmap.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B5.b f20052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B5.b f20053b;
    public final o c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p242t2.f f20054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f20055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f20056f;

    public i(o oVar, p242t2.f fVar) {
        new WeakHashMap();
        this.c = oVar;
        this.f20052a = new B5.b(new G1.b(this, oVar));
        this.f20053b = new B5.b(new G1.b(this, oVar));
        this.f20054d = fVar;
        k kVar = (k) fVar.get();
        p242t2.g.d(kVar, "mMemoryCacheParamsSupplier returned null");
        this.f20055e = kVar;
        this.f20056f = SystemClock.uptimeMillis();
    }

    public final synchronized void a(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                synchronized (this) {
                    eVar.getClass();
                    p242t2.g.e(!eVar.f20044d);
                    eVar.f20044d = true;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    @Override // com.facebook.imagepipeline.cache.j
    public final p276x2.b b(Object obj, p276x2.b bVar) {
        p276x2.c cVarF;
        p276x2.b bVarH;
        boolean z10;
        obj.getClass();
        bVar.getClass();
        e();
        synchronized (this) {
            e eVar = (e) this.f20053b.y(obj);
            cVarF = null;
            if (eVar != null) {
                synchronized (this) {
                    p242t2.g.e(!eVar.f20044d);
                    eVar.f20044d = true;
                    bVarH = h(eVar);
                }
                p276x2.b.m(bVarH);
                d();
                return cVarF;
            }
            bVarH = null;
            int iB = this.c.b(bVar.n());
            synchronized (this) {
                if (iB <= this.f20055e.f20059d) {
                    synchronized (this) {
                        int iL = this.f20053b.l() - this.f20052a.l();
                        if (iL <= this.f20055e.f20058b - 1) {
                            synchronized (this) {
                                z10 = this.f20053b.q() - this.f20052a.q() <= this.f20055e.f20057a - iB;
                            }
                        }
                    }
                }
            }
        }
        if (z10) {
            e eVar2 = new e(obj, bVar, -1);
            this.f20053b.w(obj, eVar2);
            cVarF = f(eVar2);
        }
        p276x2.b.m(bVarH);
        d();
        return cVarF;
    }

    @Override // com.facebook.imagepipeline.cache.j
    public final synchronized boolean c(D4.k kVar) {
        return !this.f20053b.n(kVar).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f A[LOOP:0: B:17:0x0049->B:19:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0069 A[LOOP:1: B:22:0x0063->B:24:0x0069, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0070 A[ORIG_RETURN, RETURN] */
    public final void d() {
        int i3;
        int iL;
        int iMin;
        int i10;
        int i11;
        ArrayList<e> arrayListI;
        Iterator it;
        synchronized (this) {
            this.f20055e.getClass();
            i3 = this.f20055e.f20058b;
            synchronized (this) {
                iL = this.f20053b.l() - this.f20052a.l();
            }
            arrayListI = i(iMin, Math.min(i10, i11 - (this.f20053b.q() - this.f20052a.q())));
            a(arrayListI);
            if (arrayListI != null) {
                it = arrayListI.iterator();
                while (it.hasNext()) {
                    p276x2.b.m(h((e) it.next()));
                }
            }
            if (arrayListI != null) {
                for (e eVar : arrayListI) {
                }
            }
        }
        iMin = Math.min(Integer.MAX_VALUE, i3 - iL);
        k kVar = this.f20055e;
        i10 = kVar.c;
        i11 = kVar.f20057a;
        synchronized (this) {
            arrayListI = i(iMin, Math.min(i10, i11 - (this.f20053b.q() - this.f20052a.q())));
            a(arrayListI);
        }
        if (arrayListI != null) {
            it = arrayListI.iterator();
            while (it.hasNext()) {
                p276x2.b.m(h((e) it.next()));
            }
        }
        if (arrayListI != null) {
            while (r0.hasNext()) {
            }
        }
    }

    public final synchronized void e() {
        if (this.f20056f + this.f20055e.f20060e > SystemClock.uptimeMillis()) {
            return;
        }
        this.f20056f = SystemClock.uptimeMillis();
        k kVar = (k) this.f20054d.get();
        p242t2.g.d(kVar, "mMemoryCacheParamsSupplier returned null");
        this.f20055e = kVar;
    }

    public final synchronized p276x2.c f(e eVar) {
        synchronized (this) {
            p242t2.g.e(!eVar.f20044d);
            eVar.c++;
        }
        return p276x2.b.B(eVar.f20043b.n(), new y(this, 4, eVar, false), p276x2.b.f38362f);
        return p276x2.b.B(eVar.f20043b.n(), new y(this, 4, eVar, false), p276x2.b.f38362f);
    }

    @Override // com.facebook.imagepipeline.cache.j
    public final int g(p242t2.e eVar) {
        ArrayList<e> arrayListZ;
        ArrayList arrayListZ2;
        synchronized (this) {
            arrayListZ = this.f20052a.z(eVar);
            arrayListZ2 = this.f20053b.z(eVar);
            a(arrayListZ2);
        }
        Iterator it = arrayListZ2.iterator();
        while (it.hasNext()) {
            p276x2.b.m(h((e) it.next()));
        }
        for (e eVar2 : arrayListZ) {
        }
        e();
        d();
        return arrayListZ2.size();
    }

    @Override // com.facebook.imagepipeline.cache.j
    public final p276x2.b get(Object obj) {
        Object obj2;
        p276x2.c cVarF;
        obj.getClass();
        synchronized (this) {
            try {
                B5.b bVar = this.f20053b;
                synchronized (bVar) {
                    obj2 = ((LinkedHashMap) bVar.c).get(obj);
                }
                e eVar = (e) obj2;
                cVarF = eVar != null ? f(eVar) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        e();
        d();
        return cVarF;
    }

    public final synchronized p276x2.b h(e eVar) {
        eVar.getClass();
        return (eVar.f20044d && eVar.c == 0) ? eVar.f20043b : null;
    }

    public final synchronized ArrayList i(int i3, int i10) {
        Object next;
        int iMax = Math.max(i3, 0);
        int iMax2 = Math.max(i10, 0);
        if (this.f20052a.l() <= iMax && this.f20052a.q() <= iMax2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (this.f20052a.l() <= iMax && this.f20052a.q() <= iMax2) {
                return arrayList;
            }
            B5.b bVar = this.f20052a;
            synchronized (bVar) {
                next = ((LinkedHashMap) bVar.c).isEmpty() ? null : ((LinkedHashMap) bVar.c).keySet().iterator().next();
            }
            if (next == null) {
                throw new IllegalStateException(String.format("key is null, but exclusiveEntries count: %d, size: %d", Integer.valueOf(this.f20052a.l()), Integer.valueOf(this.f20052a.q())));
            }
            this.f20052a.y(next);
            arrayList.add((e) this.f20053b.y(next));
        }
    }
}
