package androidx.compose.ui.graphics.vector;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11333b;

    public l(float f10, float f11) {
        this.f11332a = f10;
        this.f11333b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Float.compare(this.f11332a, lVar.f11332a) == 0 && Float.compare(this.f11333b, lVar.f11333b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11333b) + (Float.hashCode(this.f11332a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeLineTo(dx=");
        sb2.append(this.f11332a);
        sb2.append(", dy=");
        return d1.q(sb2, this.f11333b, ')');
    }
}
