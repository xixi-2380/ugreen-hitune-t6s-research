package com.ugreen.iot.ui.map;

import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28799b;
    public final double c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f28800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f28802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f28803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f28804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f28805i;
    public final String j;
    public final long k;

    public a(String deviceName, String mac, double d10, double d11, String coordType, String str, String str2, String str3, String str4, String str5, long j) {
        h.g(deviceName, "deviceName");
        h.g(mac, "mac");
        h.g(coordType, "coordType");
        this.f28798a = deviceName;
        this.f28799b = mac;
        this.c = d10;
        this.f28800d = d11;
        this.f28801e = coordType;
        this.f28802f = str;
        this.f28803g = str2;
        this.f28804h = str3;
        this.f28805i = str4;
        this.j = str5;
        this.k = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f28798a, aVar.f28798a) && h.b(this.f28799b, aVar.f28799b) && Double.compare(this.c, aVar.c) == 0 && Double.compare(this.f28800d, aVar.f28800d) == 0 && h.b(this.f28801e, aVar.f28801e) && h.b(this.f28802f, aVar.f28802f) && h.b(this.f28803g, aVar.f28803g) && h.b(this.f28804h, aVar.f28804h) && h.b(this.f28805i, aVar.f28805i) && h.b(this.j, aVar.j) && this.k == aVar.k;
    }

    public final int hashCode() {
        int iD = o.d((Double.hashCode(this.f28800d) + ((Double.hashCode(this.c) + o.d(this.f28798a.hashCode() * 31, 31, this.f28799b)) * 31)) * 31, 31, this.f28801e);
        String str = this.f28802f;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f28803g;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f28804h;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f28805i;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.j;
        return Long.hashCode(this.k) + ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("DeviceLocationEntry(deviceName=", this.f28798a, ", mac=", this.f28799b, ", latitude=");
        sbO.append(this.c);
        sbO.append(", longitude=");
        sbO.append(this.f28800d);
        sbO.append(", coordType=");
        D0.c.C(sbO, this.f28801e, ", city=", this.f28802f, ", district=");
        D0.c.C(sbO, this.f28803g, ", street=", this.f28804h, ", addr=");
        D0.c.C(sbO, this.f28805i, ", description=", this.j, ", timestamp=");
        return D0.c.n(sbO, ")", this.k);
    }
}
