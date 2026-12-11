package O4;

import androidx.compose.animation.AbstractC0371b;
import androidx.compose.animation.F;
import androidx.compose.animation.G;
import androidx.compose.animation.core.InterfaceC0396y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements InterfaceC0396y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3890b;

    public f(int i3) {
        switch (i3) {
            case 2:
                this.f3889a = Math.max(1.0E-7f, Math.abs(0.1f));
                this.f3890b = Math.max(1.0E-4f, 1.0f) * (-4.2f);
                break;
        }
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public float a(float f10, long j) {
        return f10 * ((float) Math.exp(((j / 1000000) / 1000.0f) * this.f3890b));
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public float b(float f10, float f11, long j) {
        float f12 = this.f3890b;
        return ((f11 / f12) * ((float) Math.exp((f12 * (j / 1000000)) / 1000.0f))) + (f10 - (f11 / f12));
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public float c() {
        return this.f3889a;
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public long d(float f10) {
        return ((long) ((((float) Math.log(this.f3889a / Math.abs(f10))) * 1000.0f) / this.f3890b)) * 1000000;
    }

    @Override // androidx.compose.animation.core.InterfaceC0396y
    public float e(float f10, float f11) {
        float fAbs = Math.abs(f11);
        float f12 = this.f3889a;
        if (fAbs <= f12) {
            return f10;
        }
        double dLog = Math.log(Math.abs(f12 / f11));
        float f13 = this.f3890b;
        return ((f11 / f13) * ((float) Math.exp((((double) f13) * ((dLog / ((double) f13)) * ((double) 1000))) / ((double) 1000.0f)))) + (f10 - (f11 / f13));
    }

    public F f(float f10) {
        double dG = g(f10);
        double d10 = G.f8111a;
        double d11 = d10 - 1.0d;
        return new F(f10, (float) (Math.exp((d10 / d11) * dG) * ((double) (this.f3889a * this.f3890b))), (long) (Math.exp(dG / d11) * 1000.0d));
    }

    public double g(float f10) {
        float[] fArr = AbstractC0371b.f8126a;
        return Math.log(((double) (Math.abs(f10) * 0.35f)) / ((double) (this.f3889a * this.f3890b)));
    }
}
