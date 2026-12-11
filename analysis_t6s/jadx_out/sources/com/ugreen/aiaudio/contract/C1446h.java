package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1446h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27061b;

    public C1446h(String serviceId, String characteristicId) {
        kotlin.jvm.internal.h.g(serviceId, "serviceId");
        kotlin.jvm.internal.h.g(characteristicId, "characteristicId");
        this.f27060a = serviceId;
        this.f27061b = characteristicId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1446h)) {
            return false;
        }
        C1446h c1446h = (C1446h) obj;
        return kotlin.jvm.internal.h.b(this.f27060a, c1446h.f27060a) && kotlin.jvm.internal.h.b(this.f27061b, c1446h.f27061b);
    }

    public final int hashCode() {
        return this.f27061b.hashCode() + (this.f27060a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.media3.common.d.i("AiDeviceEndpoint(serviceId=", this.f27060a, ", characteristicId=", this.f27061b, ")");
    }
}
