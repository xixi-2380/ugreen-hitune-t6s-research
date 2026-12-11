package androidx.core.view;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class H0 extends G0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final L0 f12706s = L0.g(null, WindowInsets.CONSUMED);

    public H0(L0 l3, WindowInsets windowInsets) {
        super(l3, windowInsets);
    }

    @Override // androidx.core.view.G0, androidx.core.view.C0, androidx.core.view.I0
    public p093h0.c g(int i3) {
        return p093h0.c.c(this.c.getInsets(K0.a(i3)));
    }

    @Override // androidx.core.view.G0, androidx.core.view.C0, androidx.core.view.I0
    public p093h0.c h(int i3) {
        return p093h0.c.c(this.c.getInsetsIgnoringVisibility(K0.a(i3)));
    }

    @Override // androidx.core.view.G0, androidx.core.view.C0, androidx.core.view.I0
    public boolean q(int i3) {
        return this.c.isVisible(K0.a(i3));
    }

    public H0(L0 l3, H0 h10) {
        super(l3, h10);
    }
}
