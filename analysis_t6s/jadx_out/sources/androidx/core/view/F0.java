package androidx.core.view;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class F0 extends E0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p093h0.c f12701o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p093h0.c f12702p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p093h0.c f12703q;

    public F0(L0 l3, WindowInsets windowInsets) {
        super(l3, windowInsets);
        this.f12701o = null;
        this.f12702p = null;
        this.f12703q = null;
    }

    @Override // androidx.core.view.I0
    public p093h0.c i() {
        if (this.f12702p == null) {
            this.f12702p = p093h0.c.c(this.c.getMandatorySystemGestureInsets());
        }
        return this.f12702p;
    }

    @Override // androidx.core.view.I0
    public p093h0.c k() {
        if (this.f12701o == null) {
            this.f12701o = p093h0.c.c(this.c.getSystemGestureInsets());
        }
        return this.f12701o;
    }

    @Override // androidx.core.view.I0
    public p093h0.c m() {
        if (this.f12703q == null) {
            this.f12703q = p093h0.c.c(this.c.getTappableElementInsets());
        }
        return this.f12703q;
    }

    @Override // androidx.core.view.C0, androidx.core.view.I0
    public L0 n(int i3, int i10, int i11, int i12) {
        return L0.g(null, this.c.inset(i3, i10, i11, i12));
    }

    public F0(L0 l3, F0 f10) {
        super(l3, f10);
        this.f12701o = null;
        this.f12702p = null;
        this.f12703q = null;
    }

    @Override // androidx.core.view.D0, androidx.core.view.I0
    public void u(p093h0.c cVar) {
    }
}
