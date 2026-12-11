package androidx.compose.ui.graphics.vector;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11325b;

    public i(float f10, float f11) {
        this.f11324a = f10;
        this.f11325b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(this.f11324a, iVar.f11324a) == 0 && Float.compare(this.f11325b, iVar.f11325b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11325b) + (Float.hashCode(this.f11324a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MoveTo(x=");
        sb2.append(this.f11324a);
        sb2.append(", y=");
        return d1.q(sb2, this.f11325b, ')');
    }
}
