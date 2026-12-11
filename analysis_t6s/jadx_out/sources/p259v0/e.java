package p259v0;

import O4.f;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f37922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f37923b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f37924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f37925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f37926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f37927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f37928h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f37929i;
    public final f j;

    public e() {
        this.f37922a = Math.sqrt(1500.0d);
        this.f37923b = 0.5d;
        this.c = false;
        this.f37929i = Double.MAX_VALUE;
        this.j = new f();
    }

    public final void a(float f10) {
        if (f10 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f37922a = Math.sqrt(f10);
        this.c = false;
    }

    public final f b(double d10, double d11, long j) {
        double dSin;
        double dCos;
        if (!this.c) {
            if (this.f37929i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d12 = this.f37923b;
            if (d12 > 1.0d) {
                double d13 = this.f37922a;
                this.f37926f = (Math.sqrt((d12 * d12) - 1.0d) * d13) + ((-d12) * d13);
                double d14 = this.f37923b;
                double d15 = this.f37922a;
                this.f37927g = ((-d14) * d15) - (Math.sqrt((d14 * d14) - 1.0d) * d15);
            } else if (d12 >= 0.0d && d12 < 1.0d) {
                this.f37928h = Math.sqrt(1.0d - (d12 * d12)) * this.f37922a;
            }
            this.c = true;
        }
        double d16 = j / 1000.0d;
        double d17 = d10 - this.f37929i;
        double d18 = this.f37923b;
        if (d18 > 1.0d) {
            double d19 = this.f37927g;
            double d20 = ((d19 * d17) - d11) / (d19 - this.f37926f);
            double d21 = d17 - d20;
            dSin = (Math.pow(2.718281828459045d, this.f37926f * d16) * d20) + (Math.pow(2.718281828459045d, d19 * d16) * d21);
            double d22 = this.f37927g;
            double dPow = Math.pow(2.718281828459045d, d22 * d16) * d21 * d22;
            double d23 = this.f37926f;
            dCos = (Math.pow(2.718281828459045d, d23 * d16) * d20 * d23) + dPow;
        } else if (d18 == 1.0d) {
            double d24 = this.f37922a;
            double d25 = (d24 * d17) + d11;
            double d26 = (d25 * d16) + d17;
            double dPow2 = Math.pow(2.718281828459045d, (-d24) * d16) * d26;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f37922a) * d16) * d26;
            double d27 = -this.f37922a;
            dCos = (Math.pow(2.718281828459045d, d27 * d16) * d25) + (dPow3 * d27);
            dSin = dPow2;
        } else {
            double d28 = 1.0d / this.f37928h;
            double d29 = this.f37922a;
            double d30 = ((d18 * d29 * d17) + d11) * d28;
            dSin = ((Math.sin(this.f37928h * d16) * d30) + (Math.cos(this.f37928h * d16) * d17)) * Math.pow(2.718281828459045d, (-d18) * d29 * d16);
            double d31 = this.f37922a;
            double d32 = this.f37923b;
            double d33 = (-d31) * dSin * d32;
            double dPow4 = Math.pow(2.718281828459045d, (-d32) * d31 * d16);
            double d34 = this.f37928h;
            double dSin2 = Math.sin(d34 * d16) * (-d34) * d17;
            double d35 = this.f37928h;
            dCos = (((Math.cos(d35 * d16) * d30 * d35) + dSin2) * dPow4) + d33;
        }
        float f10 = (float) (dSin + this.f37929i);
        f fVar = this.j;
        fVar.f3889a = f10;
        fVar.f3890b = (float) dCos;
        return fVar;
    }

    public e(float f10) {
        this.f37922a = Math.sqrt(1500.0d);
        this.f37923b = 0.5d;
        this.c = false;
        this.j = new f();
        this.f37929i = f10;
    }
}
