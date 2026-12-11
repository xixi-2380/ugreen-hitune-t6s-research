package androidx.compose.foundation.lazy;

import androidx.compose.ui.layout.X;
import androidx.compose.ui.node.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements androidx.compose.foundation.lazy.layout.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f8798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8799b;

    public e(r rVar, int i3) {
        this.f8798a = rVar;
        this.f8799b = i3;
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final int a() {
        return this.f8798a.h().j;
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final void b() {
        X x = this.f8798a.f9015n;
        if (x != null) {
            ((B) x).i();
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final boolean c() {
        return !this.f8798a.h().f8975g.isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final int d() {
        return Math.max(0, this.f8798a.g() - this.f8799b);
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public final int e() {
        return Math.min(a() - 1, ((n) kotlin.collections.s.K0(this.f8798a.h().f8975g)).f8981a + this.f8799b);
    }
}
