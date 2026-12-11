package androidx.core.view;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class D0 extends C0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p093h0.c f12699n;

    public D0(L0 l3, WindowInsets windowInsets) {
        super(l3, windowInsets);
        this.f12699n = null;
    }

    @Override // androidx.core.view.I0
    public L0 b() {
        return L0.g(null, this.c.consumeStableInsets());
    }

    @Override // androidx.core.view.I0
    public L0 c() {
        return L0.g(null, this.c.consumeSystemWindowInsets());
    }

    @Override // androidx.core.view.I0
    public final p093h0.c j() {
        if (this.f12699n == null) {
            WindowInsets windowInsets = this.c;
            this.f12699n = p093h0.c.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f12699n;
    }

    @Override // androidx.core.view.I0
    public boolean o() {
        return this.c.isConsumed();
    }

    @Override // androidx.core.view.I0
    public void u(p093h0.c cVar) {
        this.f12699n = cVar;
    }

    public D0(L0 l3, D0 d10) {
        super(l3, d10);
        this.f12699n = null;
        this.f12699n = d10.f12699n;
    }
}
