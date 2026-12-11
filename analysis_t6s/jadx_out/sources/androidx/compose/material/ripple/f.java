package androidx.compose.material.ripple;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9745b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9746d;

    public f(float f10, float f11, float f12, float f13) {
        this.f9744a = f10;
        this.f9745b = f11;
        this.c = f12;
        this.f9746d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f9744a == fVar.f9744a && this.f9745b == fVar.f9745b && this.c == fVar.c && this.f9746d == fVar.f9746d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9746d) + d1.b(d1.b(Float.hashCode(this.f9744a) * 31, this.f9745b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb2.append(this.f9744a);
        sb2.append(", focusedAlpha=");
        sb2.append(this.f9745b);
        sb2.append(", hoveredAlpha=");
        sb2.append(this.c);
        sb2.append(", pressedAlpha=");
        return d1.q(sb2, this.f9746d, ')');
    }
}
