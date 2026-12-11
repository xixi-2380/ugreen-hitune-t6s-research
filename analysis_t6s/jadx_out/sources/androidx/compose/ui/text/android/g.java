package androidx.compose.ui.text.android;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12182b;
    public final boolean c;

    public g(int i3, int i10, boolean z10) {
        this.f12181a = i3;
        this.f12182b = i10;
        this.c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f12181a == gVar.f12181a && this.f12182b == gVar.f12182b && this.c == gVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + androidx.compose.foundation.text.o.c(this.f12182b, Integer.hashCode(this.f12181a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BidiRun(start=");
        sb2.append(this.f12181a);
        sb2.append(", end=");
        sb2.append(this.f12182b);
        sb2.append(", isRtl=");
        return d1.u(sb2, this.c, ')');
    }
}
