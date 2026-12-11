package D8;

import D0.c;
import com.topstep.fitcloud.sdk.v2.model.special.FcPeripheral;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FcPeripheral f919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f920b;

    public a(FcPeripheral fcPeripheral, int i3) {
        this.f919a = fcPeripheral;
        this.f920b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f919a == aVar.f919a && this.f920b == aVar.f920b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f920b) + (this.f919a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FcPeripheralRequest(peripheral=");
        sb2.append(this.f919a);
        sb2.append(", requestType=");
        return c.m(sb2, this.f920b, ')');
    }
}
