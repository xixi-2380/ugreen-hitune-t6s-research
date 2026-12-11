package androidx.compose.foundation.layout;

import androidx.compose.animation.core.InterfaceC0396y;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements InterfaceC0396y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8736a;

    public l0(T.b bVar) {
        this.f8736a = bVar.b() * 386.0878f * 160.0f * 0.84f;
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public final float a(float f10, long j) {
        long jD = d(f10);
        return ((Float.intBitsToFloat((int) (AbstractC0453d.a(jD > 0 ? j / jD : 1.0f) & 4294967295L)) * f(f10)) / jD) * 1.0E9f;
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public final float b(float f10, float f11, long j) {
        long jD = d(f11);
        return (Float.intBitsToFloat((int) (AbstractC0453d.a(jD > 0 ? j / jD : 1.0f) >> 32)) * f(f11)) + f10;
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public final float c() {
        return CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public final long d(float f10) {
        float[] fArr = AbstractC0453d.f8699a;
        return (long) (Math.exp(Math.log(((double) (Math.abs(f10) * 0.35f)) / ((double) (r0.f8752a * this.f8736a))) / r0.c) * 1.0E9d);
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public final float e(float f10, float f11) {
        return f(f11) + f10;
    }

    public final float f(float f10) {
        float[] fArr = AbstractC0453d.f8699a;
        float f11 = r0.f8752a;
        float f12 = this.f8736a;
        double dExp = Math.exp((r0.f8753b / r0.c) * Math.log(((double) (Math.abs(f10) * 0.35f)) / ((double) (f11 * f12))));
        return Math.signum(f10) * ((float) (dExp * ((double) (f11 * f12))));
    }
}
