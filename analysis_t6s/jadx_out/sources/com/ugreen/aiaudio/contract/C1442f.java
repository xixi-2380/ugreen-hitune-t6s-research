package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1442f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27057b;

    public C1442f(String deviceId, String str, int i3) {
        str = (i3 & 2) != 0 ? null : str;
        kotlin.jvm.internal.h.g(deviceId, "deviceId");
        this.f27056a = deviceId;
        this.f27057b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1442f)) {
            return false;
        }
        C1442f c1442f = (C1442f) obj;
        return kotlin.jvm.internal.h.b(this.f27056a, c1442f.f27056a) && kotlin.jvm.internal.h.b(this.f27057b, c1442f.f27057b);
    }

    public final int hashCode() {
        int iHashCode = this.f27056a.hashCode() * 31;
        String str = this.f27057b;
        return (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
    }

    public final String toString() {
        return androidx.media3.common.d.i("AiDeviceContext(deviceId=", this.f27056a, ", deviceName=", this.f27057b, ", productKey=null)");
    }
}
