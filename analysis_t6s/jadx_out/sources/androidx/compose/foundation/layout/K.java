package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.InterfaceC0755l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K extends M {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IntrinsicSize f8622n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8623o;

    @Override // androidx.compose.foundation.layout.M
    public final long M0(androidx.compose.ui.layout.G g3, long j) {
        int iT = this.f8622n == IntrinsicSize.Min ? g3.t(T.a.i(j)) : g3.d(T.a.i(j));
        if (iT < 0) {
            iT = 0;
        }
        return p192p2.d.e(iT);
    }

    @Override // androidx.compose.foundation.layout.M
    public final boolean O0() {
        return this.f8623o;
    }

    @Override // androidx.compose.foundation.layout.M, androidx.compose.ui.node.InterfaceC0788u
    public final int p(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return this.f8622n == IntrinsicSize.Min ? interfaceC0755l.t(i3) : interfaceC0755l.d(i3);
    }

    @Override // androidx.compose.foundation.layout.M, androidx.compose.ui.node.InterfaceC0788u
    public final int s(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return this.f8622n == IntrinsicSize.Min ? interfaceC0755l.t(i3) : interfaceC0755l.d(i3);
    }
}
