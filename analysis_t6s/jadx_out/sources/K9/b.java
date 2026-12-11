package K9;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3082b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f3085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3087h;

    public b(String str, String str2, String str3, int i3, boolean z10, double d10, String str4, String productSerialNo) {
        kotlin.jvm.internal.h.g(productSerialNo, "productSerialNo");
        this.f3081a = str;
        this.f3082b = str2;
        this.c = str3;
        this.f3083d = i3;
        this.f3084e = z10;
        this.f3085f = d10;
        this.f3086g = str4;
        this.f3087h = productSerialNo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.h.b(this.f3081a, bVar.f3081a) && kotlin.jvm.internal.h.b(this.f3082b, bVar.f3082b) && kotlin.jvm.internal.h.b(this.c, bVar.c) && this.f3083d == bVar.f3083d && this.f3084e == bVar.f3084e && Double.compare(this.f3085f, bVar.f3085f) == 0 && kotlin.jvm.internal.h.b(this.f3086g, bVar.f3086g) && kotlin.jvm.internal.h.b(this.f3087h, bVar.f3087h);
    }

    public final int hashCode() {
        int iHashCode = (Double.hashCode(this.f3085f) + d1.e(androidx.compose.foundation.text.o.c(this.f3083d, androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(this.f3081a.hashCode() * 31, 31, this.f3082b), 31, this.c), 31), 31, this.f3084e)) * 31;
        String str = this.f3086g;
        return this.f3087h.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("MimiDeviceProcessingConfig(sessionId=", this.f3081a, ", deviceUniqueCode=", this.f3082b, ", headphoneModel=");
        D0.c.v(this.f3083d, this.c, ", techLevel=", ", isEnabled=", sbO);
        sbO.append(this.f3084e);
        sbO.append(", intensity=");
        sbO.append(this.f3085f);
        D0.c.C(sbO, ", presetHash=", this.f3086g, ", productSerialNo=", this.f3087h);
        sbO.append(")");
        return sbO.toString();
    }
}
