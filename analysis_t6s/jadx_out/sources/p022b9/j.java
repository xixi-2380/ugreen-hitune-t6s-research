package p022b9;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13917b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13918d;

    public j(int i3, String str, String str2, boolean z10) {
        this.f13916a = str;
        this.f13917b = str2;
        this.c = i3;
        this.f13918d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return h.b(this.f13916a, jVar.f13916a) && h.b(this.f13917b, jVar.f13917b) && this.c == jVar.c && this.f13918d == jVar.f13918d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f13918d) + o.c(this.c, o.d(this.f13916a.hashCode() * 31, 31, this.f13917b), 31);
    }

    public final String toString() {
        StringBuilder sbO = d.o("WifiInfo(ssid=", this.f13916a, ", password=", this.f13917b, ", rssi=");
        sbO.append(this.c);
        sbO.append(", isLock=");
        sbO.append(this.f13918d);
        sbO.append(")");
        return sbO.toString();
    }
}
