package androidx.compose.ui.graphics.vector;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11323b;

    public h(float f10, float f11) {
        this.f11322a = f10;
        this.f11323b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Float.compare(this.f11322a, hVar.f11322a) == 0 && Float.compare(this.f11323b, hVar.f11323b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11323b) + (Float.hashCode(this.f11322a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LineTo(x=");
        sb2.append(this.f11322a);
        sb2.append(", y=");
        return d1.q(sb2, this.f11323b, ')');
    }
}
