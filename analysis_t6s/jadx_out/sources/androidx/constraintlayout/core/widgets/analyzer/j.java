package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends r {
    @Override // androidx.constraintlayout.core.widgets.analyzer.d
    public final void a(d dVar) {
        Y.a aVar = (Y.a) this.f12606b;
        int i3 = aVar.f5775s0;
        f fVar = this.f12611h;
        Iterator it = fVar.f12591l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = ((f) it.next()).f12588g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (i3 == 0 || i3 == 2) {
            fVar.d(i11 + aVar.f5777u0);
        } else {
            fVar.d(i10 + aVar.f5777u0);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void d() {
        Y.e eVar = this.f12606b;
        if (eVar instanceof Y.a) {
            f fVar = this.f12611h;
            fVar.f12584b = true;
            ArrayList arrayList = fVar.f12591l;
            Y.a aVar = (Y.a) eVar;
            int i3 = aVar.f5775s0;
            boolean z10 = aVar.f5776t0;
            int i10 = 0;
            if (i3 == 0) {
                fVar.f12586e = DependencyNode$Type.LEFT;
                while (i10 < aVar.f5942r0) {
                    Y.e eVar2 = aVar.f5941q0[i10];
                    if (z10 || eVar2.f5841h0 != 8) {
                        f fVar2 = eVar2.f5832d.f12611h;
                        fVar2.k.add(fVar);
                        arrayList.add(fVar2);
                    }
                    i10++;
                }
                m(this.f12606b.f5832d.f12611h);
                m(this.f12606b.f5832d.f12612i);
                return;
            }
            if (i3 == 1) {
                fVar.f12586e = DependencyNode$Type.RIGHT;
                while (i10 < aVar.f5942r0) {
                    Y.e eVar3 = aVar.f5941q0[i10];
                    if (z10 || eVar3.f5841h0 != 8) {
                        f fVar3 = eVar3.f5832d.f12612i;
                        fVar3.k.add(fVar);
                        arrayList.add(fVar3);
                    }
                    i10++;
                }
                m(this.f12606b.f5832d.f12611h);
                m(this.f12606b.f5832d.f12612i);
                return;
            }
            if (i3 == 2) {
                fVar.f12586e = DependencyNode$Type.TOP;
                while (i10 < aVar.f5942r0) {
                    Y.e eVar4 = aVar.f5941q0[i10];
                    if (z10 || eVar4.f5841h0 != 8) {
                        f fVar4 = eVar4.f5834e.f12611h;
                        fVar4.k.add(fVar);
                        arrayList.add(fVar4);
                    }
                    i10++;
                }
                m(this.f12606b.f5834e.f12611h);
                m(this.f12606b.f5834e.f12612i);
                return;
            }
            if (i3 != 3) {
                return;
            }
            fVar.f12586e = DependencyNode$Type.BOTTOM;
            while (i10 < aVar.f5942r0) {
                Y.e eVar5 = aVar.f5941q0[i10];
                if (z10 || eVar5.f5841h0 != 8) {
                    f fVar5 = eVar5.f5834e.f12612i;
                    fVar5.k.add(fVar);
                    arrayList.add(fVar5);
                }
                i10++;
            }
            m(this.f12606b.f5834e.f12611h);
            m(this.f12606b.f5834e.f12612i);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void e() {
        Y.e eVar = this.f12606b;
        if (eVar instanceof Y.a) {
            int i3 = ((Y.a) eVar).f5775s0;
            f fVar = this.f12611h;
            if (i3 == 0 || i3 == 1) {
                eVar.f5826Z = fVar.f12588g;
            } else {
                eVar.f5828a0 = fVar.f12588g;
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.r
    public final void f() {
        this.c = null;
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
