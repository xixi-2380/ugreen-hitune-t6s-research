package p151lb;

import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35675b;
    public final String c;

    public a(int i3, String str, String str2) {
        this.f35674a = i3;
        this.f35675b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f35674a == aVar.f35674a && h.b(this.f35675b, aVar.f35675b) && h.b(this.c, aVar.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f35674a) * 31;
        String str = this.f35675b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Fitting(techLevel=");
        sb2.append(this.f35674a);
        sb2.append(", info=");
        sb2.append(this.f35675b);
        sb2.append(", purpose=");
        return o.t(sb2, this.c, ')');
    }
}
