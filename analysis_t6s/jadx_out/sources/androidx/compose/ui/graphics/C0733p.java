package androidx.compose.ui.graphics;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0733p extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11248b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11249d;

    public C0733p(int i3, float f10, float f11) {
        this.f11248b = f10;
        this.c = f11;
        this.f11249d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0733p)) {
            return false;
        }
        C0733p c0733p = (C0733p) obj;
        return this.f11248b == c0733p.f11248b && this.c == c0733p.c && this.f11249d == c0733p.f11249d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11249d) + d1.b(Float.hashCode(this.f11248b) * 31, this.c, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("BlurEffect(renderEffect=null, radiusX=");
        sb2.append(this.f11248b);
        sb2.append(", radiusY=");
        sb2.append(this.c);
        sb2.append(", edgeTreatment=");
        int i3 = this.f11249d;
        if (i3 == 0) {
            str = "Clamp";
        } else if (i3 == 1) {
            str = "Repeated";
        } else if (i3 == 2) {
            str = "Mirror";
        } else {
            str = i3 == 3 ? "Decal" : "Unknown";
        }
        sb2.append((Object) str);
        sb2.append(')');
        return sb2.toString();
    }
}
