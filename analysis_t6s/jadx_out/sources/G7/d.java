package G7;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2154b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2156e;

    public d(float f10, float f11, float f12, float f13, int i3) {
        this.f2153a = i3;
        this.f2154b = f10;
        this.c = f11;
        this.f2155d = f12;
        this.f2156e = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f2153a == dVar.f2153a && Float.compare(this.f2154b, dVar.f2154b) == 0 && Float.compare(this.c, dVar.c) == 0 && Float.compare(this.f2155d, dVar.f2155d) == 0 && Float.compare(this.f2156e, dVar.f2156e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2156e) + d1.b(d1.b(d1.b(Integer.hashCode(this.f2153a) * 31, this.f2154b, 31), this.c, 31), this.f2155d, 31);
    }

    public final String toString() {
        return "PointerData(pointerId=" + this.f2153a + ", x=" + this.f2154b + ", y=" + this.c + ", absoluteX=" + this.f2155d + ", absoluteY=" + this.f2156e + ")";
    }
}
