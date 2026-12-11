package androidx.compose.material3;

/* JADX INFO: renamed from: androidx.compose.material3.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0542b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10107b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f10108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f10110f;

    public C0542b0(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f10106a = f10;
        this.f10107b = f11;
        this.c = f12;
        this.f10108d = f13;
        this.f10109e = f14;
        this.f10110f = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0542b0)) {
            return false;
        }
        C0542b0 c0542b0 = (C0542b0) obj;
        return T.e.a(this.f10106a, c0542b0.f10106a) && T.e.a(this.f10107b, c0542b0.f10107b) && T.e.a(this.c, c0542b0.c) && T.e.a(this.f10108d, c0542b0.f10108d) && T.e.a(this.f10110f, c0542b0.f10110f);
    }

    public final int hashCode() {
        return Float.hashCode(this.f10110f) + androidx.appcompat.widget.d1.b(androidx.appcompat.widget.d1.b(androidx.appcompat.widget.d1.b(Float.hashCode(this.f10106a) * 31, this.f10107b, 31), this.c, 31), this.f10108d, 31);
    }
}
