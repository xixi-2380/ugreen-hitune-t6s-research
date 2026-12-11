package com.ugreen.device.device.ipc;

import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f28172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f28173b;
    public final byte c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28176f;

    public g(byte b10, byte b11, byte b12, String str, int i3, boolean z10) {
        this.f28172a = b10;
        this.f28173b = b11;
        this.c = b12;
        this.f28174d = str;
        this.f28175e = i3;
        this.f28176f = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f28172a == gVar.f28172a && this.f28173b == gVar.f28173b && this.c == gVar.c && h.b(this.f28174d, gVar.f28174d) && this.f28175e == gVar.f28175e && this.f28176f == gVar.f28176f;
    }

    public final int hashCode() {
        int iHashCode = (Byte.hashCode(this.c) + ((Byte.hashCode(this.f28173b) + (Byte.hashCode(this.f28172a) * 31)) * 31)) * 31;
        String str = this.f28174d;
        return Boolean.hashCode(this.f28176f) + o.c(this.f28175e, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        String strA = kotlin.h.a(this.f28172a);
        String strA2 = kotlin.h.a(this.f28173b);
        String strA3 = kotlin.h.a(this.c);
        StringBuilder sbO = androidx.media3.common.d.o("WifiScanPacket(type=", strA, ", total=", strA2, ", index=");
        D0.c.C(sbO, strA3, ", ssid=", this.f28174d, ", rssi=");
        sbO.append(this.f28175e);
        sbO.append(", isLock=");
        sbO.append(this.f28176f);
        sbO.append(")");
        return sbO.toString();
    }
}
