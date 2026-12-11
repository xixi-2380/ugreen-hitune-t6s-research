package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class O extends androidx.compose.ui.o implements androidx.compose.ui.node.i0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f8635n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8636o;

    @Override // androidx.compose.ui.node.i0
    public final Object A0(Object obj) {
        c0 c0Var = obj instanceof c0 ? (c0) obj : null;
        if (c0Var == null) {
            c0Var = new c0();
        }
        c0Var.f8697a = this.f8635n;
        c0Var.f8698b = this.f8636o;
        return c0Var;
    }
}
