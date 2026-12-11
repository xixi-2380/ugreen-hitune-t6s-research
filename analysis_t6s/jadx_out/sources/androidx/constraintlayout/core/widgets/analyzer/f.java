package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f12585d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12588g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f12583a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12584b = false;
    public boolean c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public DependencyNode$Type f12586e = DependencyNode$Type.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12589h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f12590i = null;
    public boolean j = false;
    public final ArrayList k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f12591l = new ArrayList();

    public f(r rVar) {
        this.f12585d = rVar;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.d
    public final void a(d dVar) {
        ArrayList<f> arrayList = this.f12591l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).j) {
                return;
            }
        }
        this.c = true;
        r rVar = this.f12583a;
        if (rVar != null) {
            rVar.a(this);
        }
        if (this.f12584b) {
            this.f12585d.a(this);
            return;
        }
        f fVar = null;
        int i3 = 0;
        for (f fVar2 : arrayList) {
            if (!(fVar2 instanceof g)) {
                i3++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i3 == 1 && fVar.j) {
            g gVar = this.f12590i;
            if (gVar != null) {
                if (!gVar.j) {
                    return;
                } else {
                    this.f12587f = this.f12589h * gVar.f12588g;
                }
            }
            d(fVar.f12588g + this.f12587f);
        }
        r rVar2 = this.f12583a;
        if (rVar2 != null) {
            rVar2.a(this);
        }
    }

    public final void b(r rVar) {
        this.k.add(rVar);
        if (this.j) {
            rVar.a(rVar);
        }
    }

    public final void c() {
        this.f12591l.clear();
        this.k.clear();
        this.j = false;
        this.f12588g = 0;
        this.c = false;
        this.f12584b = false;
    }

    public void d(int i3) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.f12588g = i3;
        for (d dVar : this.k) {
            dVar.a(dVar);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f12585d.f12606b.f5843i0);
        sb2.append(":");
        sb2.append(this.f12586e);
        sb2.append("(");
        sb2.append(this.j ? Integer.valueOf(this.f12588g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f12591l.size());
        sb2.append(":d=");
        sb2.append(this.k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
