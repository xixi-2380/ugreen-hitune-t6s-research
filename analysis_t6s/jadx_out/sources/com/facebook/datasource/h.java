package com.facebook.datasource;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f19929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19930i;
    public int j;
    public AtomicInteger k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Throwable f19931l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Map f19932m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ i f19933n;

    public h(i iVar) {
        this.f19933n = iVar;
        if (this.k != null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.k == null) {
                    this.k = new AtomicInteger(0);
                    int size = this.f19933n.f19934a.size();
                    this.j = size;
                    this.f19930i = size;
                    this.f19929h = new ArrayList(size);
                    for (int i3 = 0; i3 < size; i3++) {
                        d dVar = (d) ((p242t2.f) this.f19933n.f19934a.get(i3)).get();
                        this.f19929h.add(dVar);
                        b bVar = (b) dVar;
                        bVar.k(new g(this, i3), p219r2.a.f37502a);
                        if (bVar.a()) {
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void m(h hVar, int i3, d dVar) {
        d dVarN;
        Throwable th;
        synchronized (hVar) {
            if (dVar == hVar.p()) {
                dVarN = null;
            } else {
                dVarN = dVar == hVar.o(i3) ? hVar.n(i3) : dVar;
            }
        }
        if (dVarN != null) {
            dVarN.close();
        }
        if (i3 == 0) {
            b bVar = (b) dVar;
            hVar.f19931l = bVar.c();
            hVar.f19932m = bVar.f19920a;
        }
        if (hVar.k.incrementAndGet() != hVar.j || (th = hVar.f19931l) == null) {
            return;
        }
        hVar.h(th, hVar.f19932m);
    }

    @Override // com.facebook.datasource.b, com.facebook.datasource.d
    public final synchronized boolean a() {
        d dVarP;
        dVarP = p();
        return dVarP != null && dVarP.a();
    }

    @Override // com.facebook.datasource.b, com.facebook.datasource.d
    public final boolean close() {
        synchronized (this) {
            try {
                if (!super.close()) {
                    return false;
                }
                ArrayList arrayList = this.f19929h;
                this.f19929h = null;
                if (arrayList == null) {
                    return true;
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    d dVar = (d) arrayList.get(i3);
                    if (dVar != null) {
                        dVar.close();
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.facebook.datasource.b, com.facebook.datasource.d
    public final synchronized Object getResult() {
        d dVarP;
        dVarP = p();
        return dVarP != null ? dVarP.getResult() : null;
    }

    public final synchronized d n(int i3) {
        d dVar;
        ArrayList arrayList = this.f19929h;
        dVar = null;
        if (arrayList != null && i3 < arrayList.size()) {
            dVar = (d) this.f19929h.set(i3, null);
        }
        return dVar;
    }

    public final synchronized d o(int i3) {
        ArrayList arrayList;
        arrayList = this.f19929h;
        return (arrayList == null || i3 >= arrayList.size()) ? null : (d) this.f19929h.get(i3);
    }

    public final synchronized d p() {
        return o(this.f19930i);
    }
}
