package G;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2098b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2099d;

    public i(float f10, float f11, int i3, int i10, int i11) {
        f11 = (i11 & 2) != 0 ? 4.0f : f11;
        i3 = (i11 & 4) != 0 ? 0 : i3;
        i10 = (i11 & 8) != 0 ? 0 : i10;
        this.f2097a = f10;
        this.f2098b = f11;
        this.c = i3;
        this.f2099d = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f2097a == iVar.f2097a && this.f2098b == iVar.f2098b && this.c == iVar.c && this.f2099d == iVar.f2099d;
    }

    public final int hashCode() {
        return o.c(this.f2099d, o.c(this.c, d1.b(Float.hashCode(this.f2097a) * 31, this.f2098b, 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Stroke(width=");
        sb2.append(this.f2097a);
        sb2.append(", miter=");
        sb2.append(this.f2098b);
        sb2.append(", cap=");
        String str2 = "Unknown";
        int i3 = this.c;
        if (i3 == 0) {
            str = "Butt";
        } else if (i3 == 1) {
            str = "Round";
        } else {
            str = i3 == 2 ? "Square" : "Unknown";
        }
        sb2.append((Object) str);
        sb2.append(", join=");
        int i10 = this.f2099d;
        if (i10 == 0) {
            str2 = "Miter";
        } else if (i10 == 1) {
            str2 = "Round";
        } else if (i10 == 2) {
            str2 = "Bevel";
        }
        sb2.append((Object) str2);
        sb2.append(", pathEffect=null)");
        return sb2.toString();
    }
}
