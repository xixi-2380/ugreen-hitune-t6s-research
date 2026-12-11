package androidx.compose.foundation.pager;

import androidx.compose.ui.layout.X;
import androidx.compose.ui.node.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements androidx.compose.foundation.lazy.layout.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f9099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9100b;

    public g(o oVar, int i3) {
        this.f9099a = oVar;
        this.f9100b = i3;
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final int a() {
        return this.f9099a.j();
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final void b() {
        X x = (X) this.f9099a.x.getValue();
        if (x != null) {
            ((B) x).i();
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final boolean c() {
        return !this.f9099a.i().f9110a.isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final int d() {
        return Math.max(0, this.f9099a.f9130f - this.f9100b);
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final int e() {
        o oVar = this.f9099a;
        return Math.min(oVar.j() - 1, ((d) kotlin.collections.s.K0(oVar.i().f9110a)).f9086a + this.f9100b);
    }
}
