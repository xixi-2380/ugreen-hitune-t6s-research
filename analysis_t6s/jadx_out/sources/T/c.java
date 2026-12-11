package T;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4780b;

    public c(float f10, float f11) {
        this.f4779a = f10;
        this.f4780b = f11;
    }

    @Override // T.b
    public final float b() {
        return this.f4779a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f4779a, cVar.f4779a) == 0 && Float.compare(this.f4780b, cVar.f4780b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4780b) + (Float.hashCode(this.f4779a) * 31);
    }

    @Override // T.b
    public final float i0() {
        return this.f4780b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DensityImpl(density=");
        sb2.append(this.f4779a);
        sb2.append(", fontScale=");
        return d1.q(sb2, this.f4780b, ')');
    }
}
