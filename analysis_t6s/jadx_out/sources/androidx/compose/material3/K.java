package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9918b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9920e;

    public K(float f10, float f11, float f12, float f13, float f14) {
        this.f9917a = f10;
        this.f9918b = f11;
        this.c = f12;
        this.f9919d = f13;
        this.f9920e = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof K)) {
            return false;
        }
        K k = (K) obj;
        return T.e.a(this.f9917a, k.f9917a) && T.e.a(this.f9918b, k.f9918b) && T.e.a(this.c, k.c) && T.e.a(this.f9919d, k.f9919d) && T.e.a(this.f9920e, k.f9920e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f9920e) + androidx.appcompat.widget.d1.b(androidx.appcompat.widget.d1.b(androidx.appcompat.widget.d1.b(Float.hashCode(this.f9917a) * 31, this.f9918b, 31), this.c, 31), this.f9919d, 31);
    }
}
