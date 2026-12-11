package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.InterfaceC0755l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N extends M {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IntrinsicSize f8633n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8634o;

    @Override // androidx.compose.foundation.layout.M
    public final long M0(androidx.compose.ui.layout.G g3, long j) {
        int iA = this.f8633n == IntrinsicSize.Min ? g3.A(T.a.h(j)) : g3.B(T.a.h(j));
        if (iA < 0) {
            iA = 0;
        }
        return p192p2.d.f(iA);
    }

    @Override // androidx.compose.foundation.layout.M
    public final boolean O0() {
        return this.f8634o;
    }

    @Override // androidx.compose.foundation.layout.M, androidx.compose.ui.node.InterfaceC0788u
    public final int d(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return this.f8633n == IntrinsicSize.Min ? interfaceC0755l.A(i3) : interfaceC0755l.B(i3);
    }

    @Override // androidx.compose.foundation.layout.M, androidx.compose.ui.node.InterfaceC0788u
    public final int r(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return this.f8633n == IntrinsicSize.Min ? interfaceC0755l.A(i3) : interfaceC0755l.B(i3);
    }
}
