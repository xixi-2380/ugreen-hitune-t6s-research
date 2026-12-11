package com.ugreen.iot.repository;

import com.ugreen.data.LicenseInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LicenseInfo f28432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p116i9.a f28433b;

    public a(LicenseInfo licenseInfo, p116i9.a aVar, int i3) {
        licenseInfo = (i3 & 1) != 0 ? null : licenseInfo;
        aVar = (i3 & 2) != 0 ? new p116i9.a(true, 0, "") : aVar;
        this.f28432a = licenseInfo;
        this.f28433b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.f28432a, aVar.f28432a) && kotlin.jvm.internal.h.b(this.f28433b, aVar.f28433b);
    }

    public final int hashCode() {
        LicenseInfo licenseInfo = this.f28432a;
        return this.f28433b.hashCode() + ((licenseInfo == null ? 0 : licenseInfo.hashCode()) * 31);
    }

    public final String toString() {
        return "SparkChainLicenseFetchResult(license=" + this.f28432a + ", authResult=" + this.f28433b + ")";
    }
}
