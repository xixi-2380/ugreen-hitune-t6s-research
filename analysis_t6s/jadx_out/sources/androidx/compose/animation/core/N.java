package androidx.compose.animation.core;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f8158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f8159b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f8160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f8161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f8162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8163g;

    public final long a(float f10, float f11, long j) {
        double dCos;
        double dExp;
        if (!this.c) {
            if (this.f8158a == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            float f12 = this.f8163g;
            double d10 = f12;
            double d11 = d10 * d10;
            if (f12 > 1.0f) {
                double d12 = this.f8159b;
                double d13 = d11 - ((double) 1);
                this.f8160d = (Math.sqrt(d13) * d12) + (((double) (-f12)) * d12);
                double d14 = -this.f8163g;
                double d15 = this.f8159b;
                this.f8161e = (d14 * d15) - (Math.sqrt(d13) * d15);
            } else if (f12 >= CropImageView.DEFAULT_ASPECT_RATIO && f12 < 1.0f) {
                this.f8162f = Math.sqrt(((double) 1) - d11) * this.f8159b;
            }
            this.c = true;
        }
        float f13 = f10 - this.f8158a;
        double d16 = j / 1000.0d;
        float f14 = this.f8163g;
        if (f14 > 1.0f) {
            double d17 = f13;
            double d18 = this.f8161e;
            double d19 = ((d18 * d17) - ((double) f11)) / (d18 - this.f8160d);
            double d20 = d17 - d19;
            dExp = (Math.exp(this.f8160d * d16) * d19) + (Math.exp(d18 * d16) * d20);
            double d21 = this.f8161e;
            double dExp2 = Math.exp(d21 * d16) * d20 * d21;
            double d22 = this.f8160d;
            dCos = (Math.exp(d22 * d16) * d19 * d22) + dExp2;
        } else if (f14 == 1.0f) {
            double d23 = this.f8159b;
            double d24 = f13;
            double d25 = (d23 * d24) + ((double) f11);
            double d26 = (d25 * d16) + d24;
            dExp = Math.exp((-d23) * d16) * d26;
            double dExp3 = Math.exp((-this.f8159b) * d16) * d26;
            double d27 = -this.f8159b;
            dCos = (dExp3 * d27) + (Math.exp(d27 * d16) * d25);
        } else {
            double d28 = ((double) 1) / this.f8162f;
            double d29 = this.f8159b;
            double d30 = f13;
            double d31 = ((((double) f14) * d29 * d30) + ((double) f11)) * d28;
            double dExp4 = Math.exp(((double) (-f14)) * d29 * d16) * ((Math.sin(this.f8162f * d16) * d31) + (Math.cos(this.f8162f * d16) * d30));
            double d32 = this.f8159b;
            float f15 = this.f8163g;
            double d33 = (-d32) * dExp4 * ((double) f15);
            double dExp5 = Math.exp(((double) (-f15)) * d32 * d16);
            double d34 = this.f8162f;
            double dSin = Math.sin(d34 * d16) * (-d34) * d30;
            double d35 = this.f8162f;
            dCos = (((Math.cos(d35 * d16) * d31 * d35) + dSin) * dExp5) + d33;
            dExp = dExp4;
        }
        return (((long) Float.floatToRawIntBits((float) (dExp + ((double) this.f8158a)))) << 32) | (((long) Float.floatToRawIntBits((float) dCos)) & 4294967295L);
    }
}
