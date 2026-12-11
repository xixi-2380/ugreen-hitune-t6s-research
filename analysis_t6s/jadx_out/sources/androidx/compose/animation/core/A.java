package androidx.compose.animation.core;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements InterfaceC0395x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8131b;
    public final InterfaceC0391t c;

    public A(int i3, int i10, InterfaceC0391t interfaceC0391t) {
        this.f8130a = i3;
        this.f8131b = i10;
        this.c = interfaceC0391t;
    }

    @Override // androidx.compose.animation.core.InterfaceC0395x
    public final float c(long j, float f10, float f11, float f12) {
        long j2 = (j / 1000000) - ((long) this.f8131b);
        int i3 = this.f8130a;
        float fA = this.c.a(p000a.a.o(i3 == 0 ? 1.0f : p000a.a.r(j2, 0L, i3) / i3, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
        a0 a0Var = b0.f8220a;
        return (f11 * fA) + ((1 - fA) * f10);
    }

    @Override // androidx.compose.animation.core.InterfaceC0395x
    public final float d(long j, float f10, float f11, float f12) {
        long jR = p000a.a.r((j / 1000000) - ((long) this.f8131b), 0L, this.f8130a);
        if (jR < 0) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        if (jR == 0) {
            return f12;
        }
        return (c(jR * 1000000, f10, f11, f12) - c((jR - 1) * 1000000, f10, f11, f12)) * 1000.0f;
    }

    @Override // androidx.compose.animation.core.InterfaceC0395x
    public final long e(float f10, float f11, float f12) {
        return ((long) (this.f8131b + this.f8130a)) * 1000000;
    }
}
