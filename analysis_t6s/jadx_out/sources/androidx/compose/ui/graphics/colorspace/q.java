package androidx.compose.ui.graphics.colorspace;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11233b;

    public q(float f10, float f11) {
        this.f11232a = f10;
        this.f11233b = f11;
    }

    public final float[] a() {
        float f10 = this.f11232a;
        float f11 = this.f11233b;
        return new float[]{f10 / f11, 1.0f, ((1.0f - f10) - f11) / f11};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Float.compare(this.f11232a, qVar.f11232a) == 0 && Float.compare(this.f11233b, qVar.f11233b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11233b) + (Float.hashCode(this.f11232a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WhitePoint(x=");
        sb2.append(this.f11232a);
        sb2.append(", y=");
        return d1.q(sb2, this.f11233b, ')');
    }
}
