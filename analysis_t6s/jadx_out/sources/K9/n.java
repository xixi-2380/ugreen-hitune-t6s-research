package K9;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3100b;
    public final String c;

    public n(String id2, String payload, String payloadSha256) {
        kotlin.jvm.internal.h.g(id2, "id");
        kotlin.jvm.internal.h.g(payload, "payload");
        kotlin.jvm.internal.h.g(payloadSha256, "payloadSha256");
        this.f3099a = id2;
        this.f3100b = payload;
        this.c = payloadSha256;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.h.b(this.f3099a, nVar.f3099a) && kotlin.jvm.internal.h.b(this.f3100b, nVar.f3100b) && kotlin.jvm.internal.h.b(this.c, nVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + androidx.compose.foundation.text.o.d(this.f3099a.hashCode() * 31, 31, this.f3100b);
    }

    public final String toString() {
        return d1.p(this.c, ")", androidx.media3.common.d.o("MimiPresetData(id=", this.f3099a, ", payload=", this.f3100b, ", payloadSha256="));
    }
}
