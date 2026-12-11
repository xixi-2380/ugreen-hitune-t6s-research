package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1452k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27074b;

    public C1452k(String aiType, String deviceUniqueCode) {
        kotlin.jvm.internal.h.g(aiType, "aiType");
        kotlin.jvm.internal.h.g(deviceUniqueCode, "deviceUniqueCode");
        this.f27073a = aiType;
        this.f27074b = deviceUniqueCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1452k)) {
            return false;
        }
        C1452k c1452k = (C1452k) obj;
        return kotlin.jvm.internal.h.b(this.f27073a, c1452k.f27073a) && kotlin.jvm.internal.h.b(this.f27074b, c1452k.f27074b);
    }

    public final int hashCode() {
        return this.f27074b.hashCode() + (this.f27073a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.media3.common.d.i("AiDeviceUsageRequest(aiType=", N.b(this.f27073a), ", deviceUniqueCode=", this.f27074b, ")");
    }
}
