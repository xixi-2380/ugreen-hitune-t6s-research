package l9;

import com.ugreen.common.map.CoordType;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f35660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f35661b;
    public final CoordType c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f35662d;

    public e(double d10, double d11, CoordType coordType, float f10) {
        h.g(coordType, "coordType");
        this.f35660a = d10;
        this.f35661b = d11;
        this.c = coordType;
        this.f35662d = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Double.compare(this.f35660a, eVar.f35660a) == 0 && Double.compare(this.f35661b, eVar.f35661b) == 0 && this.c == eVar.c && Float.compare(this.f35662d, eVar.f35662d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f35662d) + ((this.c.hashCode() + ((Double.hashCode(this.f35661b) + (Double.hashCode(this.f35660a) * 31)) * 31)) * 887503681);
    }

    public final String toString() {
        return "UgLocationResult(latitude=" + this.f35660a + ", longitude=" + this.f35661b + ", coordType=" + this.c + ", city=null, district=null, street=null, addr=null, description=null, accuracy=" + this.f35662d + ")";
    }
}
