package W8;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5572b;
    public final String c;

    public b(String str, String fileMd5, String str2) {
        h.g(fileMd5, "fileMd5");
        this.f5571a = str;
        this.f5572b = fileMd5;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.b(this.f5571a, bVar.f5571a) && h.b(this.f5572b, bVar.f5572b) && h.b(this.c, bVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + o.d(this.f5571a.hashCode() * 31, 31, this.f5572b);
    }

    public final String toString() {
        return d1.p(this.c, ")", d.o("OtaBean(filePath=", this.f5571a, ", fileMd5=", this.f5572b, ", version="));
    }
}
