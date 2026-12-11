package F;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f1554e = new d(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1556b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1557d;

    public d(float f10, float f11, float f12, float f13) {
        this.f1555a = f10;
        this.f1556b = f11;
        this.c = f12;
        this.f1557d = f13;
    }

    public static d a(d dVar, float f10, float f11, float f12, int i3) {
        if ((i3 & 1) != 0) {
            f10 = dVar.f1555a;
        }
        float f13 = dVar.f1556b;
        if ((i3 & 4) != 0) {
            f11 = dVar.c;
        }
        if ((i3 & 8) != 0) {
            f12 = dVar.f1557d;
        }
        return new d(f10, f13, f11, f12);
    }

    public final long b() {
        return p000a.a.b((g() / 2.0f) + this.f1555a, this.f1557d);
    }

    public final long c() {
        return p000a.a.b((g() / 2.0f) + this.f1555a, (d() / 2.0f) + this.f1556b);
    }

    public final float d() {
        return this.f1557d - this.f1556b;
    }

    public final long e() {
        return com.bumptech.glide.d.a(g(), d());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f1555a, dVar.f1555a) == 0 && Float.compare(this.f1556b, dVar.f1556b) == 0 && Float.compare(this.c, dVar.c) == 0 && Float.compare(this.f1557d, dVar.f1557d) == 0;
    }

    public final long f() {
        return p000a.a.b(this.f1555a, this.f1556b);
    }

    public final float g() {
        return this.c - this.f1555a;
    }

    public final d h(d dVar) {
        return new d(Math.max(this.f1555a, dVar.f1555a), Math.max(this.f1556b, dVar.f1556b), Math.min(this.c, dVar.c), Math.min(this.f1557d, dVar.f1557d));
    }

    public final int hashCode() {
        return Float.hashCode(this.f1557d) + d1.b(d1.b(Float.hashCode(this.f1555a) * 31, this.f1556b, 31), this.c, 31);
    }

    public final boolean i(d dVar) {
        return this.c > dVar.f1555a && dVar.c > this.f1555a && this.f1557d > dVar.f1556b && dVar.f1557d > this.f1556b;
    }

    public final d j(float f10, float f11) {
        return new d(this.f1555a + f10, this.f1556b + f11, this.c + f10, this.f1557d + f11);
    }

    public final d k(long j) {
        return new d(c.d(j) + this.f1555a, c.e(j) + this.f1556b, c.d(j) + this.c, c.e(j) + this.f1557d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + R5.a.X(this.f1555a) + ", " + R5.a.X(this.f1556b) + ", " + R5.a.X(this.c) + ", " + R5.a.X(this.f1557d) + ')';
    }
}
