package androidx.core.view;

import android.view.View;
import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowInsetsAnimation f12794e;

    public u0(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f12794e = windowInsetsAnimation;
    }

    public static p093h0.c e(WindowInsetsAnimation.Bounds bounds) {
        return p093h0.c.c(bounds.getUpperBound());
    }

    public static p093h0.c f(WindowInsetsAnimation.Bounds bounds) {
        return p093h0.c.c(bounds.getLowerBound());
    }

    public static void g(View view, AbstractC0888n0 abstractC0888n0) {
        view.setWindowInsetsAnimationCallback(abstractC0888n0 != null ? new t0(abstractC0888n0) : null);
    }

    @Override // androidx.core.view.v0
    public final long a() {
        return this.f12794e.getDurationMillis();
    }

    @Override // androidx.core.view.v0
    public final float b() {
        return this.f12794e.getInterpolatedFraction();
    }

    @Override // androidx.core.view.v0
    public final int c() {
        return this.f12794e.getTypeMask();
    }

    @Override // androidx.core.view.v0
    public final void d(float f10) {
        this.f12794e.setFraction(f10);
    }
}
