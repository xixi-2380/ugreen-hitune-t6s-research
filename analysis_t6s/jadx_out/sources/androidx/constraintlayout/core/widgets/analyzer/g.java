package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12592m;

    public g(r rVar) {
        super(rVar);
        if (rVar instanceof l) {
            this.f12586e = DependencyNode$Type.HORIZONTAL_DIMENSION;
        } else {
            this.f12586e = DependencyNode$Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.f
    public final void d(int i3) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.f12588g = i3;
        for (d dVar : this.k) {
            dVar.a(dVar);
        }
    }
}
