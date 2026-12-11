package F8;

import com.topstep.fitcloud.sdk.v2.ota.FcACKTypeInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FcACKTypeInfo f1722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1723b;

    public b(FcACKTypeInfo ackType) {
        kotlin.jvm.internal.h.g(ackType, "ackType");
        this.f1722a = ackType;
        this.f1723b = -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f1722a == bVar.f1722a && this.f1723b == bVar.f1723b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1723b) + (this.f1722a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FcResultData(ackType=");
        sb2.append(this.f1722a);
        sb2.append(", progress=");
        return D0.c.m(sb2, this.f1723b, ')');
    }
}
