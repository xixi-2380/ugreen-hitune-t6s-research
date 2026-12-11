package U9;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5248b;
    public final Integer c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5249d;

    public e(String str, boolean z10, Integer num, String str2) {
        this.f5247a = str;
        this.f5248b = z10;
        this.c = num;
        this.f5249d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.h.b(this.f5247a, eVar.f5247a) && this.f5248b == eVar.f5248b && kotlin.jvm.internal.h.b(this.c, eVar.c) && kotlin.jvm.internal.h.b(this.f5249d, eVar.f5249d);
    }

    public final int hashCode() {
        int iE = d1.e(this.f5247a.hashCode() * 31, 31, this.f5248b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f5249d;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = androidx.media3.common.d.p("MimiRnFirmwareCompletion(requestId=", this.f5247a, ", success=", this.f5248b, ", statusCode=");
        sbP.append(this.c);
        sbP.append(", message=");
        sbP.append(this.f5249d);
        sbP.append(")");
        return sbP.toString();
    }
}
