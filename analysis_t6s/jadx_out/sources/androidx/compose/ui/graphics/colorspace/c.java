package androidx.compose.ui.graphics.colorspace;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11171b;
    public final int c;

    public c(String str, long j, int i3) {
        this.f11170a = str;
        this.f11171b = j;
        this.c = i3;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i3 < -1 || i3 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public abstract float a(int i3);

    public abstract float b(int i3);

    public boolean c() {
        return false;
    }

    public abstract long d(float f10, float f11, float f12);

    public abstract float e(float f10, float f11, float f12);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.c == cVar.c && kotlin.jvm.internal.h.b(this.f11170a, cVar.f11170a)) {
            return b.a(this.f11171b, cVar.f11171b);
        }
        return false;
    }

    public abstract long f(float f10, float f11, float f12, float f13, c cVar);

    public int hashCode() {
        int iHashCode = this.f11170a.hashCode() * 31;
        int i3 = b.f11169e;
        return d1.d(iHashCode, 31, this.f11171b) + this.c;
    }

    public final String toString() {
        return this.f11170a + " (id=" + this.c + ", model=" + ((Object) b.b(this.f11171b)) + ')';
    }
}
