package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.runtime.C0676f0;
import androidx.compose.ui.layout.X;
import androidx.compose.ui.node.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements androidx.compose.foundation.lazy.layout.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f9028a;

    public b(r rVar) {
        this.f9028a = rVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final int a() {
        return ((k) this.f9028a.f9055b.getValue()).f9040f;
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final void b() {
        X x = this.f9028a.f9058f;
        if (x != null) {
            ((B) x).i();
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final boolean c() {
        return !((k) this.f9028a.f9055b.getValue()).f9041g.isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final int d() {
        return ((C0676f0) this.f9028a.f9054a.f9047e).k();
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final int e() {
        throw null;
    }
}
