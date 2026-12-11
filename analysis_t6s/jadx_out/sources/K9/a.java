package K9;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3079b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f3080d;

    public a(String presetId, String payloadSha256, long j, Integer num) {
        kotlin.jvm.internal.h.g(presetId, "presetId");
        kotlin.jvm.internal.h.g(payloadSha256, "payloadSha256");
        this.f3078a = presetId;
        this.f3079b = payloadSha256;
        this.c = j;
        this.f3080d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.f3078a, aVar.f3078a) && kotlin.jvm.internal.h.b(this.f3079b, aVar.f3079b) && this.c == aVar.c && kotlin.jvm.internal.h.b(this.f3080d, aVar.f3080d);
    }

    public final int hashCode() {
        int iD = d1.d(androidx.compose.foundation.text.o.d(this.f3078a.hashCode() * 31, 31, this.f3079b), 31, this.c);
        Integer num = this.f3080d;
        return iD + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("MimiApplyReceipt(presetId=", this.f3078a, ", payloadSha256=", this.f3079b, ", appliedAtMillis=");
        sbO.append(this.c);
        sbO.append(", processorCode=");
        sbO.append(this.f3080d);
        sbO.append(")");
        return sbO.toString();
    }
}
