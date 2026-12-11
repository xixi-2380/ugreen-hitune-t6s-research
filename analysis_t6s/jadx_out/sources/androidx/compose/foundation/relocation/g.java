package androidx.compose.foundation.relocation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d f9162p;

    public g(d dVar) {
        this.f9162p = dVar;
    }

    @Override // androidx.compose.ui.o
    public final void F0() {
        d dVar = this.f9162p;
        if (dVar instanceof e) {
            ((e) dVar).f9161a.l(this);
        }
        if (dVar instanceof e) {
            ((e) dVar).f9161a.b(this);
        }
        this.f9162p = dVar;
    }

    @Override // androidx.compose.ui.o
    public final void G0() {
        d dVar = this.f9162p;
        if (dVar instanceof e) {
            ((e) dVar).f9161a.l(this);
        }
    }
}
