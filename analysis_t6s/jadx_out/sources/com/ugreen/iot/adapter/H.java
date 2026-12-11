package com.ugreen.iot.adapter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28242b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p051dc.a f28244e;

    public H(String str, String str2, String str3, int i3, p051dc.a aVar) {
        this.f28241a = str;
        this.f28242b = str2;
        this.c = str3;
        this.f28243d = i3;
        this.f28244e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h10 = (H) obj;
        return kotlin.jvm.internal.h.b(this.f28241a, h10.f28241a) && kotlin.jvm.internal.h.b(this.f28242b, h10.f28242b) && kotlin.jvm.internal.h.b(this.c, h10.c) && this.f28243d == h10.f28243d && kotlin.jvm.internal.h.b(this.f28244e, h10.f28244e);
    }

    public final int hashCode() {
        int iC = androidx.compose.foundation.text.o.c(this.f28243d, androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(this.f28241a.hashCode() * 31, 31, this.f28242b), 31, this.c), 31);
        p051dc.a aVar = this.f28244e;
        return iC + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("PermissionItem(title=", this.f28241a, ", description=", this.f28242b, ", statusText=");
        D0.c.v(this.f28243d, this.c, ", statusTextColorRes=", ", onClick=", sbO);
        sbO.append(this.f28244e);
        sbO.append(")");
        return sbO.toString();
    }
}
