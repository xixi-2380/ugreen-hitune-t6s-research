package Y9;

import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6371b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6372d;

    public d(int i3) {
        String str = (i3 & 2) != 0 ? null : "1hvnpctze854wyiivjqpgsky";
        String str2 = (i3 & 4) != 0 ? null : "https://qt-api.ugnas.com/";
        String str3 = (i3 & 16) == 0 ? "UgreenAudio" : null;
        this.f6370a = str;
        this.f6371b = str2;
        this.c = "unknown";
        this.f6372d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return h.b(this.f6370a, dVar.f6370a) && h.b(this.f6371b, dVar.f6371b) && this.c.equals(dVar.c) && h.b(this.f6372d, dVar.f6372d);
    }

    public final int hashCode() {
        String str = this.f6370a;
        int iHashCode = ((-1995834601) + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f6371b;
        int iD = o.d((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.c);
        String str3 = this.f6372d;
        return iD + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return androidx.media3.common.d.k(androidx.media3.common.d.o("TrackInitConfig(appKey=1hvnpctze854wyiivjqpgsky, preInitKey=", this.f6370a, ", customDomain=", this.f6371b, ", channel="), this.c, ", appDisplayName=", this.f6372d, ")");
    }
}
