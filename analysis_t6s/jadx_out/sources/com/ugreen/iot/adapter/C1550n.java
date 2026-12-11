package com.ugreen.iot.adapter;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1550n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28311b;
    public final int c;

    public C1550n(String str, int i3, int i10) {
        this.f28310a = str;
        this.f28311b = i3;
        this.c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1550n)) {
            return false;
        }
        C1550n c1550n = (C1550n) obj;
        return this.f28310a.equals(c1550n.f28310a) && this.f28311b == c1550n.f28311b && this.c == c1550n.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + androidx.compose.foundation.text.o.c(this.f28311b, this.f28310a.hashCode() * 31, 31);
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.p(D0.c.q("DeviceActionInfo(id=", this.f28311b, this.f28310a, ", iconRes=", ", textRes="), this.c, ")");
    }
}
