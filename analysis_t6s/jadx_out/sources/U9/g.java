package U9;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5253b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f5255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5256f;

    public g(String str, String str2, int i3, boolean z10, double d10, String str3) {
        this.f5252a = str;
        this.f5253b = str2;
        this.c = i3;
        this.f5254d = z10;
        this.f5255e = d10;
        this.f5256f = str3;
    }

    public static g a(g gVar, boolean z10, double d10, int i3) {
        String str = gVar.f5252a;
        String str2 = gVar.f5253b;
        int i10 = gVar.c;
        if ((i3 & 8) != 0) {
            z10 = gVar.f5254d;
        }
        boolean z11 = z10;
        if ((i3 & 16) != 0) {
            d10 = gVar.f5255e;
        }
        return new g(str, str2, i10, z11, d10, gVar.f5256f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.h.b(this.f5252a, gVar.f5252a) && kotlin.jvm.internal.h.b(this.f5253b, gVar.f5253b) && this.c == gVar.c && this.f5254d == gVar.f5254d && Double.compare(this.f5255e, gVar.f5255e) == 0 && kotlin.jvm.internal.h.b(this.f5256f, gVar.f5256f);
    }

    public final int hashCode() {
        int iHashCode = (Double.hashCode(this.f5255e) + d1.e(o.c(this.c, o.d(this.f5252a.hashCode() * 31, 31, this.f5253b), 31), 31, this.f5254d)) * 31;
        String str = this.f5256f;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("MimiRnProcessingRequest(deviceUniqueCode=", this.f5252a, ", headphoneModel=", this.f5253b, ", techLevel=");
        sbO.append(this.c);
        sbO.append(", isEnabled=");
        sbO.append(this.f5254d);
        sbO.append(", intensity=");
        sbO.append(this.f5255e);
        sbO.append(", presetHash=");
        sbO.append(this.f5256f);
        sbO.append(")");
        return sbO.toString();
    }
}
