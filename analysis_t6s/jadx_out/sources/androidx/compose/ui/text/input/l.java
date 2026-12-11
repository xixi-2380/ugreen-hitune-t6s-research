package androidx.compose.ui.text.input;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f12320f = new l(0, 1, 1, false, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12322b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12324e;

    public l(int i3, int i10, int i11, boolean z10, boolean z11) {
        this.f12321a = z10;
        this.f12322b = i3;
        this.c = z11;
        this.f12323d = i10;
        this.f12324e = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f12321a == lVar.f12321a && this.f12322b == lVar.f12322b && this.c == lVar.c && this.f12323d == lVar.f12323d && this.f12324e == lVar.f12324e;
    }

    public final int hashCode() {
        return androidx.compose.foundation.text.o.c(this.f12324e, androidx.compose.foundation.text.o.c(this.f12323d, d1.e(androidx.compose.foundation.text.o.c(this.f12322b, Boolean.hashCode(this.f12321a) * 31, 31), 31, this.c), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ImeOptions(singleLine=");
        sb2.append(this.f12321a);
        sb2.append(", capitalization=");
        int i3 = this.f12322b;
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
        sb2.append(this.c);
        sb2.append(", keyboardType=");
        sb2.append((Object) Q3.l.k0(this.f12323d));
        sb2.append(", imeAction=");
        sb2.append((Object) k.a(this.f12324e));
        sb2.append(", platformImeOptions=null)");
        return sb2.toString();
    }
}
