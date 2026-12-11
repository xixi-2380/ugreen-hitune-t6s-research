package androidx.compose.ui.graphics.colorspace;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f11226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f11227b;
    public final double c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f11228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f11229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f11230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f11231g;

    public /* synthetic */ p(double d10, double d11, double d12, double d13, double d14) {
        this(d10, d11, d12, d13, d14, 0.0d, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Double.compare(this.f11226a, pVar.f11226a) == 0 && Double.compare(this.f11227b, pVar.f11227b) == 0 && Double.compare(this.c, pVar.c) == 0 && Double.compare(this.f11228d, pVar.f11228d) == 0 && Double.compare(this.f11229e, pVar.f11229e) == 0 && Double.compare(this.f11230f, pVar.f11230f) == 0 && Double.compare(this.f11231g, pVar.f11231g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f11231g) + ((Double.hashCode(this.f11230f) + ((Double.hashCode(this.f11229e) + ((Double.hashCode(this.f11228d) + ((Double.hashCode(this.c) + ((Double.hashCode(this.f11227b) + (Double.hashCode(this.f11226a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f11226a + ", a=" + this.f11227b + ", b=" + this.c + ", c=" + this.f11228d + ", d=" + this.f11229e + ", e=" + this.f11230f + ", f=" + this.f11231g + ')';
    }

    public p(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        this.f11226a = d10;
        this.f11227b = d11;
        this.c = d12;
        this.f11228d = d13;
        this.f11229e = d14;
        this.f11230f = d15;
        this.f11231g = d16;
        if (Double.isNaN(d11) || Double.isNaN(d12) || Double.isNaN(d13) || Double.isNaN(d14) || Double.isNaN(d15) || Double.isNaN(d16) || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d14 < 0.0d || d14 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d14);
        }
        if (d14 == 0.0d && (d11 == 0.0d || d10 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d14 >= 1.0d && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d11 == 0.0d || d10 == 0.0d) && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d13 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d11 < 0.0d || d10 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }
}
