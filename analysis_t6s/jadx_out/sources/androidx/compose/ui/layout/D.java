package androidx.compose.ui.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D extends U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11469b;

    public /* synthetic */ D(Object obj, int i3) {
        this.f11468a = i3;
        this.f11469b = obj;
    }

    @Override // androidx.compose.ui.layout.U
    public final LayoutDirection a() {
        switch (this.f11468a) {
            case 0:
                return ((androidx.compose.ui.node.L) this.f11469b).getLayoutDirection();
            default:
                return ((androidx.compose.ui.platform.r) this.f11469b).getLayoutDirection();
        }
    }

    @Override // androidx.compose.ui.layout.U
    public final int b() {
        switch (this.f11468a) {
            case 0:
                return ((androidx.compose.ui.node.L) this.f11469b).W();
            default:
                return ((androidx.compose.ui.platform.r) this.f11469b).getRoot().f11548A.f11634o.f11483a;
        }
    }
}
