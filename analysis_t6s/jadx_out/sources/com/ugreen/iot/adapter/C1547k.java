package com.ugreen.iot.adapter;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1547k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28303b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p051dc.a f28304d;

    public C1547k(int i3, p051dc.a aVar, String str, String str2) {
        this.f28302a = str;
        this.f28303b = i3;
        this.c = str2;
        this.f28304d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1547k)) {
            return false;
        }
        C1547k c1547k = (C1547k) obj;
        return kotlin.jvm.internal.h.b(this.f28302a, c1547k.f28302a) && this.f28303b == c1547k.f28303b && kotlin.jvm.internal.h.b(this.c, c1547k.c) && kotlin.jvm.internal.h.b(this.f28304d, c1547k.f28304d);
    }

    public final int hashCode() {
        return this.f28304d.hashCode() + androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.c(this.f28303b, this.f28302a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbQ = D0.c.q("DeviceAction(id=", this.f28303b, this.f28302a, ", iconRes=", ", text=");
        sbQ.append(this.c);
        sbQ.append(", onClick=");
        sbQ.append(this.f28304d);
        sbQ.append(")");
        return sbQ.toString();
    }
}
