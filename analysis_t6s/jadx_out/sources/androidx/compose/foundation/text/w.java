package androidx.compose.foundation.text;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w f9500e = new w(0, 0, 0, 31, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9502b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9503d;

    public w(int i3, int i10, int i11, int i12, boolean z10) {
        i3 = (i12 & 1) != 0 ? 0 : i3;
        z10 = (i12 & 2) != 0 ? true : z10;
        i10 = (i12 & 4) != 0 ? 1 : i10;
        i11 = (i12 & 8) != 0 ? 1 : i11;
        this.f9501a = i3;
        this.f9502b = z10;
        this.c = i10;
        this.f9503d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f9501a == wVar.f9501a && this.f9502b == wVar.f9502b && this.c == wVar.c && this.f9503d == wVar.f9503d;
    }

    public final int hashCode() {
        return o.c(this.f9503d, o.c(this.c, d1.e(Integer.hashCode(this.f9501a) * 31, 31, this.f9502b), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("KeyboardOptions(capitalization=");
        int i3 = this.f9501a;
        if (i3 == 0) {
            str = "None";
        } else if (i3 == 1) {
            str = "Characters";
        } else if (i3 == 2) {
            str = "Words";
        } else {
            str = i3 == 3 ? "Sentences" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", autoCorrect=");
        sb2.append(this.f9502b);
        sb2.append(", keyboardType=");
        sb2.append((Object) Q3.l.k0(this.c));
        sb2.append(", imeAction=");
        sb2.append((Object) androidx.compose.ui.text.input.k.a(this.f9503d));
        sb2.append(", platformImeOptions=null)");
        return sb2.toString();
    }
}
