package com.facebook.datasource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f19928b;

    public g(h hVar, int i3) {
        this.f19928b = hVar;
        this.f19927a = i3;
    }

    @Override // com.facebook.datasource.f
    public final void onFailure(d dVar) {
        h.m(this.f19928b, this.f19927a, dVar);
    }

    @Override // com.facebook.datasource.f
    public final void onNewResult(d dVar) {
        Throwable th;
        int i3;
        if (!dVar.a()) {
            if (((b) dVar).f()) {
                h.m(this.f19928b, this.f19927a, dVar);
                return;
            }
            return;
        }
        h hVar = this.f19928b;
        int i10 = this.f19927a;
        b bVar = (b) dVar;
        boolean zF = bVar.f();
        synchronized (hVar) {
            try {
                int i11 = hVar.f19930i;
                if (bVar == hVar.o(i10) && i10 != hVar.f19930i) {
                    if (hVar.p() == null || (zF && i10 < hVar.f19930i)) {
                        hVar.f19930i = i10;
                        i3 = i10;
                    } else {
                        i3 = i11;
                    }
                    while (i11 > i3) {
                        d dVarN = hVar.n(i11);
                        if (dVarN != null) {
                            dVarN.close();
                        }
                        i11--;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (bVar == hVar.p()) {
            hVar.j(null, i10 == 0 && bVar.f(), bVar.f19920a);
        }
        if (hVar.k.incrementAndGet() != hVar.j || (th = hVar.f19931l) == null) {
            return;
        }
        hVar.h(th, hVar.f19932m);
    }

    @Override // com.facebook.datasource.f
    public final void onProgressUpdate(d dVar) {
        if (this.f19927a == 0) {
            this.f19928b.i(((b) dVar).d());
        }
    }

    @Override // com.facebook.datasource.f
    public final void onCancellation(d dVar) {
    }
}
