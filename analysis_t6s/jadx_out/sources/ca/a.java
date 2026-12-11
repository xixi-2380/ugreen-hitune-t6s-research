package ca;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14189b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f14190d;

    public a(int i3, int i10, int i11, Integer num) {
        this.f14188a = i3;
        this.f14189b = i10;
        this.c = i11;
        this.f14190d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f14188a == aVar.f14188a && this.f14189b == aVar.f14189b && this.c == aVar.c && this.f14190d.equals(aVar.f14190d);
    }

    public final int hashCode() {
        return this.f14190d.hashCode() + o.c(this.c, o.c(this.f14189b, Integer.hashCode(this.f14188a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbL = d.l(this.f14188a, this.f14189b, "TabItem(tabId=", ", title=", ", iconRes=");
        sbL.append(this.c);
        sbL.append(", selectedIconRes=");
        sbL.append(this.f14190d);
        sbL.append(")");
        return sbL.toString();
    }
}
