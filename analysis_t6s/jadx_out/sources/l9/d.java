package l9;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f35658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f35659b;

    public d(double d10, double d11) {
        this.f35658a = d10;
        this.f35659b = d11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Double.compare(this.f35658a, dVar.f35658a) == 0 && Double.compare(this.f35659b, dVar.f35659b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f35659b) + (Double.hashCode(this.f35658a) * 31);
    }

    public final String toString() {
        return "UgLatLng(latitude=" + this.f35658a + ", longitude=" + this.f35659b + ")";
    }
}
