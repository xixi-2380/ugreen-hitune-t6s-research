package androidx.core.view;

import android.view.WindowInsets;
import androidx.compose.ui.graphics.AbstractC0730m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class y0 extends B0 {
    public final WindowInsets.Builder c;

    public y0() {
        this.c = AbstractC0730m.c();
    }

    @Override // androidx.core.view.B0
    public L0 b() {
        a();
        L0 l0G = L0.g(null, this.c.build());
        l0G.f12715a.r(this.f12688b);
        return l0G;
    }

    @Override // androidx.core.view.B0
    public void d(p093h0.c cVar) {
        this.c.setMandatorySystemGestureInsets(cVar.d());
    }

    @Override // androidx.core.view.B0
    public void e(p093h0.c cVar) {
        this.c.setStableInsets(cVar.d());
    }

    @Override // androidx.core.view.B0
    public void f(p093h0.c cVar) {
        this.c.setSystemGestureInsets(cVar.d());
    }

    @Override // androidx.core.view.B0
    public void g(p093h0.c cVar) {
        this.c.setSystemWindowInsets(cVar.d());
    }

    @Override // androidx.core.view.B0
    public void h(p093h0.c cVar) {
        this.c.setTappableElementInsets(cVar.d());
    }

    public y0(L0 l3) {
        WindowInsets.Builder builderC;
        super(l3);
        WindowInsets windowInsetsF = l3.f();
        if (windowInsetsF != null) {
            builderC = AbstractC0730m.d(windowInsetsF);
        } else {
            builderC = AbstractC0730m.c();
        }
        this.c = builderC;
    }
}
