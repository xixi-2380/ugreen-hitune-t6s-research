package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27025b;
    public final Long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AiVendorRecordingAssetType f27026d;

    public T(String aiType, String str, Long l3, AiVendorRecordingAssetType aiVendorRecordingAssetType) {
        kotlin.jvm.internal.h.g(aiType, "aiType");
        this.f27024a = aiType;
        this.f27025b = str;
        this.c = l3;
        this.f27026d = aiVendorRecordingAssetType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        T t3 = (T) obj;
        return kotlin.jvm.internal.h.b(this.f27024a, t3.f27024a) && kotlin.jvm.internal.h.b(this.f27025b, t3.f27025b) && kotlin.jvm.internal.h.b(this.c, t3.c) && this.f27026d == t3.f27026d;
    }

    public final int hashCode() {
        int iD = androidx.compose.foundation.text.o.d(this.f27024a.hashCode() * 31, 31, this.f27025b);
        Long l3 = this.c;
        return this.f27026d.hashCode() + ((iD + (l3 == null ? 0 : l3.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("AiVendorRecordingReference(aiType=", N.b(this.f27024a), ", vendorRecordId=", this.f27025b, ", providerFileId=");
        sbO.append(this.c);
        sbO.append(", assetType=");
        sbO.append(this.f27026d);
        sbO.append(")");
        return sbO.toString();
    }
}
