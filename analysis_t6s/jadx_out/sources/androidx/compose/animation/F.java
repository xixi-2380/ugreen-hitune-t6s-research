package androidx.compose.animation;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8110b;
    public final long c;

    public F(float f10, float f11, long j) {
        this.f8109a = f10;
        this.f8110b = f11;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return Float.compare(this.f8109a, f10.f8109a) == 0 && Float.compare(this.f8110b, f10.f8110b) == 0 && this.c == f10.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + d1.b(Float.hashCode(this.f8109a) * 31, this.f8110b, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FlingInfo(initialVelocity=");
        sb2.append(this.f8109a);
        sb2.append(", distance=");
        sb2.append(this.f8110b);
        sb2.append(", duration=");
        return d1.s(sb2, this.c, ')');
    }
}
