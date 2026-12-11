package com.ugreen.track;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29644b;
    public final Long c;

    public /* synthetic */ a(String str, String str2, int i3) {
        this((i3 & 1) != 0 ? null : str, (i3 & 8) != 0 ? null : str2, (Long) null);
    }

    public static a a(a aVar, String str, Long l3, int i3) {
        String str2 = aVar.f29643a;
        if ((i3 & 8) != 0) {
            str = aVar.f29644b;
        }
        if ((i3 & 16) != 0) {
            l3 = aVar.c;
        }
        return new a(str2, str, l3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f29643a, aVar.f29643a) && h.b(this.f29644b, aVar.f29644b) && h.b(this.c, aVar.c);
    }

    public final int hashCode() {
        String str = this.f29643a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 29791;
        String str2 = this.f29644b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l3 = this.c;
        return iHashCode2 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("BleConnectTrackOptions(productModel=", this.f29643a, ", firmwareVersion=null, connectType=null, errorCode=", this.f29644b, ", durationMs=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }

    public a(String str, String str2, Long l3) {
        this.f29643a = str;
        this.f29644b = str2;
        this.c = l3;
    }
}
