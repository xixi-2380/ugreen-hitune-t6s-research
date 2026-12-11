package androidx.compose.ui;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11364b;

    public i(float f10, float f11) {
        this.f11363a = f10;
        this.f11364b = f11;
    }

    public final long a(long j, long j2, LayoutDirection layoutDirection) {
        float f10 = (((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float f11 = (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f12 = this.f11363a;
        if (layoutDirection != layoutDirection2) {
            f12 *= -1;
        }
        float f13 = 1;
        return ve.a.k(p078fc.b.X((f12 + f13) * f10), p078fc.b.X((f13 + this.f11364b) * f11));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(this.f11363a, iVar.f11363a) == 0 && Float.compare(this.f11364b, iVar.f11364b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11364b) + (Float.hashCode(this.f11363a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BiasAlignment(horizontalBias=");
        sb2.append(this.f11363a);
        sb2.append(", verticalBias=");
        return d1.q(sb2, this.f11364b, ')');
    }
}
