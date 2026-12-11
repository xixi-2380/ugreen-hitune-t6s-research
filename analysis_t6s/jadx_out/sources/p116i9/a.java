package p116i9;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31135b;
    public final String c;

    public a(boolean z10, int i3, String str) {
        this.f31134a = z10;
        this.f31135b = i3;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f31134a == aVar.f31134a && this.f31135b == aVar.f31135b && this.c.equals(aVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + o.c(this.f31135b, Boolean.hashCode(this.f31134a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AiAuthResult(success=");
        sb2.append(this.f31134a);
        sb2.append(", errorCode=");
        sb2.append(this.f31135b);
        sb2.append(", message=");
        return d1.p(this.c, ")", sb2);
    }
}
