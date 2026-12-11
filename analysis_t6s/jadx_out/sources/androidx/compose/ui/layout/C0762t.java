package androidx.compose.ui.layout;

import androidx.compose.ui.node.InterfaceC0788u;

/* JADX INFO: renamed from: androidx.compose.ui.layout.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0762t extends androidx.compose.ui.o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p051dc.o f11511n;

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final I t(J j, G g3, long j2) {
        return (I) this.f11511n.invoke(j, g3, new T.a(j2));
    }

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.f11511n + ')';
    }
}
