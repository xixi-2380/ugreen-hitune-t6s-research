package com.ugreen.iot.repository;

import com.ugreen.data.TuyaPlatformConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TuyaPlatformConfig f28439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p116i9.a f28440b;

    public f(TuyaPlatformConfig tuyaPlatformConfig, p116i9.a aVar, int i3) {
        tuyaPlatformConfig = (i3 & 1) != 0 ? null : tuyaPlatformConfig;
        aVar = (i3 & 2) != 0 ? new p116i9.a(true, 0, "") : aVar;
        this.f28439a = tuyaPlatformConfig;
        this.f28440b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.h.b(this.f28439a, fVar.f28439a) && kotlin.jvm.internal.h.b(this.f28440b, fVar.f28440b);
    }

    public final int hashCode() {
        TuyaPlatformConfig tuyaPlatformConfig = this.f28439a;
        return this.f28440b.hashCode() + ((tuyaPlatformConfig == null ? 0 : tuyaPlatformConfig.hashCode()) * 31);
    }

    public final String toString() {
        return "TuyaPlatformConfigFetchResult(config=" + this.f28439a + ", authResult=" + this.f28440b + ")";
    }
}
