package androidx.compose.animation;

import androidx.compose.animation.core.InterfaceC0396y;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class P implements InterfaceC0396y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O4.f f8117a;

    public P(T.b bVar) {
        float f10 = Q.f8118a;
        O4.f fVar = new O4.f();
        fVar.f3889a = f10;
        float fB = bVar.b();
        float f11 = G.f8111a;
        fVar.f3890b = fB * 386.0878f * 160.0f * 0.84f;
        this.f8117a = fVar;
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public final float a(float f10, long j) {
        long j2 = j / 1000000;
        F f11 = this.f8117a.f(f10);
        long j3 = f11.c;
        return (((Math.signum(f11.f8109a) * AbstractC0371b.a(j3 > 0 ? j2 / j3 : 1.0f).f8125b) * f11.f8110b) / j3) * 1000.0f;
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public final float b(float f10, float f11, long j) {
        long j2 = j / 1000000;
        F f12 = this.f8117a.f(f11);
        long j3 = f12.c;
        return (Math.signum(f12.f8109a) * f12.f8110b * AbstractC0371b.a(j3 > 0 ? j2 / j3 : 1.0f).f8124a) + f10;
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public final float c() {
        return CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public final long d(float f10) {
        return ((long) (Math.exp(this.f8117a.g(f10) / (((double) G.f8111a) - 1.0d)) * 1000.0d)) * 1000000;
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public final float e(float f10, float f11) {
        O4.f fVar = this.f8117a;
        double dG = fVar.g(f11);
        double d10 = G.f8111a;
        return (Math.signum(f11) * ((float) (Math.exp((d10 / (d10 - 1.0d)) * dG) * ((double) (fVar.f3889a * fVar.f3890b))))) + f10;
    }
}
