package A8;

import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f138b;

    public b(String str, String str2) {
        this.f137a = str;
        this.f138b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.b(this.f137a, bVar.f137a) && h.b(this.f138b, bVar.f138b);
    }

    public final int hashCode() {
        return this.f138b.hashCode() + (this.f137a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FcSendSms(phoneNumber=");
        sb2.append(this.f137a);
        sb2.append(", content=");
        return o.t(sb2, this.f138b, ')');
    }
}
