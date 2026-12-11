package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1447h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27063b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f27067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f27068h;

    public C1447h0(String appId, String apiKey, String apiSecret, String licenseCode, String serviceHost, String asrAbilityId, String translationAbilityId, String ttsAbilityId) {
        kotlin.jvm.internal.h.g(appId, "appId");
        kotlin.jvm.internal.h.g(apiKey, "apiKey");
        kotlin.jvm.internal.h.g(apiSecret, "apiSecret");
        kotlin.jvm.internal.h.g(licenseCode, "licenseCode");
        kotlin.jvm.internal.h.g(serviceHost, "serviceHost");
        kotlin.jvm.internal.h.g(asrAbilityId, "asrAbilityId");
        kotlin.jvm.internal.h.g(translationAbilityId, "translationAbilityId");
        kotlin.jvm.internal.h.g(ttsAbilityId, "ttsAbilityId");
        this.f27062a = appId;
        this.f27063b = apiKey;
        this.c = apiSecret;
        this.f27064d = licenseCode;
        this.f27065e = serviceHost;
        this.f27066f = asrAbilityId;
        this.f27067g = translationAbilityId;
        this.f27068h = ttsAbilityId;
        String str = O.f27014a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1447h0)) {
            return false;
        }
        C1447h0 c1447h0 = (C1447h0) obj;
        return kotlin.jvm.internal.h.b(this.f27062a, c1447h0.f27062a) && kotlin.jvm.internal.h.b(this.f27063b, c1447h0.f27063b) && kotlin.jvm.internal.h.b(this.c, c1447h0.c) && kotlin.jvm.internal.h.b(this.f27064d, c1447h0.f27064d) && kotlin.jvm.internal.h.b(this.f27065e, c1447h0.f27065e) && kotlin.jvm.internal.h.b(this.f27066f, c1447h0.f27066f) && kotlin.jvm.internal.h.b(this.f27067g, c1447h0.f27067g) && kotlin.jvm.internal.h.b(this.f27068h, c1447h0.f27068h);
    }

    public final int hashCode() {
        return this.f27068h.hashCode() + androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(this.f27062a.hashCode() * 31, 31, this.f27063b), 31, this.c), 31, this.f27064d), 31, this.f27065e), 31, this.f27066f), 31, this.f27067g);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("EdgeCredential(appId=", this.f27062a, ", apiKey=", this.f27063b, ", apiSecret=");
        D0.c.C(sbO, this.c, ", licenseCode=", this.f27064d, ", serviceHost=");
        D0.c.C(sbO, this.f27065e, ", asrAbilityId=", this.f27066f, ", translationAbilityId=");
        return androidx.media3.common.d.k(sbO, this.f27067g, ", ttsAbilityId=", this.f27068h, ")");
    }
}
