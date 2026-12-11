package R7;

import androidx.appcompat.widget.d1;
import androidx.media3.common.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4554b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4555d;

    public a(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f4553a = z10;
        this.f4554b = z11;
        this.c = z12;
        this.f4555d = z13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f4553a == aVar.f4553a && this.f4554b == aVar.f4554b && this.c == aVar.c && this.f4555d == aVar.f4555d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4555d) + d1.e(d1.e(Boolean.hashCode(this.f4553a) * 31, 31, this.f4554b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbQ = d.q("SafeAreaViewEdges(left=", ", top=", ", right=", this.f4553a, this.f4554b);
        sbQ.append(this.c);
        sbQ.append(", bottom=");
        sbQ.append(this.f4555d);
        sbQ.append(")");
        return sbQ.toString();
    }
}
