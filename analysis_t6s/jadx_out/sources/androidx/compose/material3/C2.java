package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9820b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9823f;

    public C2(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f9819a = f10;
        this.f9820b = f11;
        this.c = f12;
        this.f9821d = f13;
        this.f9822e = f14;
        this.f9823f = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2)) {
            return false;
        }
        C2 c10 = (C2) obj;
        return T.e.a(this.f9819a, c10.f9819a) && T.e.a(this.f9820b, c10.f9820b) && T.e.a(this.c, c10.c) && T.e.a(this.f9821d, c10.f9821d) && T.e.a(this.f9823f, c10.f9823f);
    }

    public final int hashCode() {
        return Float.hashCode(this.f9823f) + androidx.appcompat.widget.d1.b(androidx.appcompat.widget.d1.b(androidx.appcompat.widget.d1.b(Float.hashCode(this.f9819a) * 31, this.f9820b, 31), this.c, 31), this.f9821d, 31);
    }
}
