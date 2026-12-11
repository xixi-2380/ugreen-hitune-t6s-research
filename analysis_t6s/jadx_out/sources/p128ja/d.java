package p128ja;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33513b;
    public final String c;

    public d(String str, String str2, String str3) {
        this.f33512a = str;
        this.f33513b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return h.b(this.f33512a, dVar.f33512a) && h.b(this.f33513b, dVar.f33513b) && h.b(this.c, dVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + o.d(this.f33512a.hashCode() * 31, 31, this.f33513b);
    }

    public final String toString() {
        return d1.p(this.c, ")", androidx.media3.common.d.o("BleKey(mac=", this.f33512a, ", serviceId=", this.f33513b, ", characteristicId="));
    }
}
