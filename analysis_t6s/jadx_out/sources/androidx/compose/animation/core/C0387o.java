package androidx.compose.animation.core;

/* JADX INFO: renamed from: androidx.compose.animation.core.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0387o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f8260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f8261b;

    public C0387o(double d10, double d11) {
        this.f8260a = d10;
        this.f8261b = d11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0387o)) {
            return false;
        }
        C0387o c0387o = (C0387o) obj;
        return Double.compare(this.f8260a, c0387o.f8260a) == 0 && Double.compare(this.f8261b, c0387o.f8261b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f8261b) + (Double.hashCode(this.f8260a) * 31);
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this.f8260a + ", _imaginary=" + this.f8261b + ')';
    }
}
