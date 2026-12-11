package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.layout.X;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements androidx.compose.foundation.lazy.layout.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f8828a;

    public f(A a2) {
        this.f8828a = a2;
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final int a() {
        return ((q) this.f8828a.f8804b.getValue()).f8860i;
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final void b() {
        X x = this.f8828a.f8811l;
        if (x != null) {
            ((androidx.compose.ui.node.B) x).i();
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final boolean c() {
        return !((q) this.f8828a.f8804b.getValue()).f8857f.isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final int d() {
        return this.f8828a.g();
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final int e() {
        return ((r) kotlin.collections.s.K0(((q) this.f8828a.f8804b.getValue()).f8857f)).f8861a;
    }
}
