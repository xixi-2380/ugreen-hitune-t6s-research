package androidx.compose.animation;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: androidx.compose.animation.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0370a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8125b;

    public C0370a(float f10, float f11) {
        this.f8124a = f10;
        this.f8125b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0370a)) {
            return false;
        }
        C0370a c0370a = (C0370a) obj;
        return Float.compare(this.f8124a, c0370a.f8124a) == 0 && Float.compare(this.f8125b, c0370a.f8125b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8125b) + (Float.hashCode(this.f8124a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FlingResult(distanceCoefficient=");
        sb2.append(this.f8124a);
        sb2.append(", velocityCoefficient=");
        return d1.q(sb2, this.f8125b, ')');
    }
}
