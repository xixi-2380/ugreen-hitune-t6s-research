package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends r {
    @Override // androidx.constraintlayout.core.widgets.analyzer.d
    public final void a(d dVar) {
        f fVar = this.f12611h;
        if (fVar.c && !fVar.j) {
            fVar.d((int) ((((f) fVar.f12591l.get(0)).f12588g * ((Y.j) this.f12606b).f5935q0) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void d() {
        Y.e eVar = this.f12606b;
        Y.j jVar = (Y.j) eVar;
        int i3 = jVar.f5936r0;
        int i10 = jVar.f5937s0;
        int i11 = jVar.f5939u0;
        f fVar = this.f12611h;
        if (i11 == 1) {
            if (i3 != -1) {
                fVar.f12591l.add(eVar.f5822U.f5832d.f12611h);
                this.f12606b.f5822U.f5832d.f12611h.k.add(fVar);
                fVar.f12587f = i3;
            } else if (i10 != -1) {
                fVar.f12591l.add(eVar.f5822U.f5832d.f12612i);
                this.f12606b.f5822U.f5832d.f12612i.k.add(fVar);
                fVar.f12587f = -i10;
            } else {
                fVar.f12584b = true;
                fVar.f12591l.add(eVar.f5822U.f5832d.f12612i);
                this.f12606b.f5822U.f5832d.f12612i.k.add(fVar);
            }
            m(this.f12606b.f5832d.f12611h);
            m(this.f12606b.f5832d.f12612i);
            return;
        }
        if (i3 != -1) {
            fVar.f12591l.add(eVar.f5822U.f5834e.f12611h);
            this.f12606b.f5822U.f5834e.f12611h.k.add(fVar);
            fVar.f12587f = i3;
        } else if (i10 != -1) {
            fVar.f12591l.add(eVar.f5822U.f5834e.f12612i);
            this.f12606b.f5822U.f5834e.f12612i.k.add(fVar);
            fVar.f12587f = -i10;
        } else {
            fVar.f12584b = true;
            fVar.f12591l.add(eVar.f5822U.f5834e.f12612i);
            this.f12606b.f5822U.f5834e.f12612i.k.add(fVar);
        }
        m(this.f12606b.f5834e.f12611h);
        m(this.f12606b.f5834e.f12612i);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void e() {
        Y.e eVar = this.f12606b;
        int i3 = ((Y.j) eVar).f5939u0;
        f fVar = this.f12611h;
        if (i3 == 1) {
            eVar.f5826Z = fVar.f12588g;
        } else {
            eVar.f5828a0 = fVar.f12588g;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void f() {
        this.f12611h.c();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final boolean k() {
        return false;
    }

    public final void m(f fVar) {
        f fVar2 = this.f12611h;
        fVar2.k.add(fVar);
        fVar.f12591l.add(fVar2);
    }
}
