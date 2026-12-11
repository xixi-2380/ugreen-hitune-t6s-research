package androidx.compose.material3;

/* JADX INFO: renamed from: androidx.compose.material3.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0593l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10321b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f10322d;

    public C0593l1(float f10, float f11, float f12, float f13) {
        this.f10320a = f10;
        this.f10321b = f11;
        this.c = f12;
        this.f10322d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0593l1)) {
            return false;
        }
        C0593l1 c0593l1 = (C0593l1) obj;
        if (T.e.a(this.f10320a, c0593l1.f10320a) && T.e.a(this.f10321b, c0593l1.f10321b) && T.e.a(this.c, c0593l1.c)) {
            return T.e.a(this.f10322d, c0593l1.f10322d);
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f10322d) + androidx.appcompat.widget.d1.b(androidx.appcompat.widget.d1.b(Float.hashCode(this.f10320a) * 31, this.f10321b, 31), this.c, 31);
    }
}
