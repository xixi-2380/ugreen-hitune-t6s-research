package androidx.compose.animation.core;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.compose.animation.core.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0397z implements InterfaceC0395x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N f8277b;

    public C0397z(float f10, float f11, float f12) {
        this.f8276a = f12;
        N n6 = new N();
        n6.f8158a = 1.0f;
        double dSqrt = Math.sqrt(50.0d);
        n6.f8159b = dSqrt;
        n6.f8163g = 1.0f;
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        n6.f8163g = f10;
        n6.c = false;
        if (((float) (dSqrt * dSqrt)) <= CropImageView.DEFAULT_ASPECT_RATIO) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        n6.f8159b = Math.sqrt(f11);
        n6.c = false;
        this.f8277b = n6;
    }

    @Override // androidx.compose.animation.core.InterfaceC0395x
    public final float b(float f10, float f11, float f12) {
        return CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.animation.core.InterfaceC0395x
    public final float c(long j, float f10, float f11, float f12) {
        N n6 = this.f8277b;
        n6.f8158a = f11;
        return Float.intBitsToFloat((int) (n6.a(f10, f12, j / 1000000) >> 32));
    }

    @Override // androidx.compose.animation.core.InterfaceC0395x
    public final float d(long j, float f10, float f11, float f12) {
        N n6 = this.f8277b;
        n6.f8158a = f11;
        return Float.intBitsToFloat((int) (n6.a(f10, f12, j / 1000000) & 4294967295L));
    }

    @Override // androidx.compose.animation.core.InterfaceC0395x
    public final long e(float f10, float f11, float f12) {
        double dLog;
        long j;
        N n6 = this.f8277b;
        double d10 = n6.f8159b;
        float f13 = n6.f8163g;
        float f14 = this.f8276a;
        double d11 = (float) (d10 * d10);
        double d12 = f13;
        double d13 = f12 / f14;
        double d14 = (f10 - f11) / f14;
        double d15 = 1.0f;
        double dSqrt = d12 * 2.0d * Math.sqrt(d11);
        double d16 = (dSqrt * dSqrt) - (d11 * 4.0d);
        double d17 = -dSqrt;
        C0387o c0387o = d16 < 0.0d ? new C0387o(0.0d, Math.sqrt(Math.abs(d16))) : new C0387o(Math.sqrt(d16), 0.0d);
        c0387o.f8260a = (c0387o.f8260a + d17) * 0.5d;
        c0387o.f8261b *= 0.5d;
        C0387o c0387o2 = d16 < 0.0d ? new C0387o(0.0d, Math.sqrt(Math.abs(d16))) : new C0387o(Math.sqrt(d16), 0.0d);
        double d18 = -1;
        double d19 = c0387o2.f8260a * d18;
        double d20 = c0387o2.f8261b * d18;
        c0387o2.f8260a = (d19 + d17) * 0.5d;
        c0387o2.f8261b = d20 * 0.5d;
        if (d14 == 0.0d && d13 == 0.0d) {
            j = 0;
        } else {
            if (d14 < 0.0d) {
                d13 = -d13;
            }
            double dAbs = Math.abs(d14);
            double dAbs2 = Double.MAX_VALUE;
            if (d12 > 1.0d) {
                double d21 = c0387o.f8260a;
                double d22 = c0387o2.f8260a;
                double d23 = (d21 * dAbs) - d13;
                double d24 = d21 - d22;
                double d25 = d23 / d24;
                double d26 = dAbs - d25;
                dLog = Math.log(Math.abs(d15 / d26)) / d21;
                double dLog2 = Math.log(Math.abs(d15 / d25)) / d22;
                if (Double.isInfinite(dLog) || Double.isNaN(dLog)) {
                    dLog = dLog2;
                } else if (!Double.isInfinite(dLog2) && !Double.isNaN(dLog2)) {
                    dLog = Math.max(dLog, dLog2);
                }
                double d27 = d26 * d21;
                double dLog3 = Math.log(d27 / ((-d25) * d22)) / (d22 - d21);
                if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
                    d15 = -d15;
                } else {
                    if (dLog3 > 0.0d) {
                        if ((-((Math.exp(dLog3 * d22) * d25) + (Math.exp(d21 * dLog3) * d26))) < d15) {
                            if (d25 > 0.0d && d26 < 0.0d) {
                                dLog = 0.0d;
                            }
                            d15 = -d15;
                        }
                    }
                    dLog = Math.log((-((d25 * d22) * d22)) / (d27 * d21)) / d24;
                }
                double d28 = d25 * d22;
                if (Math.abs((Math.exp(d22 * dLog) * d28) + (Math.exp(d21 * dLog) * d27)) >= 1.0E-4d) {
                    int i3 = 0;
                    while (dAbs2 > 0.001d && i3 < 100) {
                        i3++;
                        double d29 = d21 * dLog;
                        double d30 = d22 * dLog;
                        double dExp = dLog - ((((Math.exp(d30) * d25) + (Math.exp(d29) * d26)) + d15) / ((Math.exp(d30) * d28) + (Math.exp(d29) * d27)));
                        dAbs2 = Math.abs(dLog - dExp);
                        dLog = dExp;
                    }
                }
            } else if (d12 < 1.0d) {
                double d31 = c0387o.f8260a;
                double d32 = (d13 - (d31 * dAbs)) / c0387o.f8261b;
                dLog = Math.log(d15 / Math.sqrt((d32 * d32) + (dAbs * dAbs))) / d31;
            } else {
                double d33 = c0387o.f8260a;
                double d34 = d33 * dAbs;
                double d35 = d13 - d34;
                double dLog4 = Math.log(Math.abs(d15 / dAbs)) / d33;
                double dLog5 = Math.log(Math.abs(d15 / d35));
                double dLog6 = dLog5;
                for (int i10 = 0; i10 < 6; i10++) {
                    dLog6 = dLog5 - Math.log(Math.abs(dLog6 / d33));
                }
                double d36 = dLog6 / d33;
                if (Double.isInfinite(dLog4) || Double.isNaN(dLog4)) {
                    dLog4 = d36;
                } else if (!Double.isInfinite(d36) && !Double.isNaN(d36)) {
                    dLog4 = Math.max(dLog4, d36);
                }
                double d37 = (-(d34 + d35)) / (d33 * d35);
                double d38 = d33 * d37;
                double dExp2 = (Math.exp(d38) * d35 * d37) + (Math.exp(d38) * dAbs);
                if (Double.isNaN(d37) || d37 <= 0.0d) {
                    d15 = -d15;
                } else if (d37 <= 0.0d || (-dExp2) >= d15) {
                    dLog4 = (-(2.0d / d33)) - (dAbs / d35);
                } else {
                    d15 = -d15;
                    dLog4 = (d35 >= 0.0d || dAbs <= 0.0d) ? dLog4 : 0.0d;
                }
                int i11 = 0;
                while (dAbs2 > 0.001d && i11 < 100) {
                    i11++;
                    double d39 = d33 * dLog4;
                    double dExp3 = dLog4 - (((Math.exp(d39) * ((d35 * dLog4) + dAbs)) + d15) / (Math.exp(d39) * (((((double) 1) + d39) * d35) + d34)));
                    dAbs2 = Math.abs(dLog4 - dExp3);
                    dLog4 = dExp3;
                }
                dLog = dLog4;
            }
            j = (long) (dLog * 1000.0d);
        }
        return j * 1000000;
    }
}
