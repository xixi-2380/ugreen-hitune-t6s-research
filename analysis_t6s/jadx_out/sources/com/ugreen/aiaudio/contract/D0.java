package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26974b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f26977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f26978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f26979h;

    public D0(String appId, String apiKey, String apiSecret, String licenseCode, String rtAsrApiKey, String summaryAppId, String summaryAccessKey, String summaryAccessSecret) {
        kotlin.jvm.internal.h.g(appId, "appId");
        kotlin.jvm.internal.h.g(apiKey, "apiKey");
        kotlin.jvm.internal.h.g(apiSecret, "apiSecret");
        kotlin.jvm.internal.h.g(licenseCode, "licenseCode");
        kotlin.jvm.internal.h.g(rtAsrApiKey, "rtAsrApiKey");
        kotlin.jvm.internal.h.g(summaryAppId, "summaryAppId");
        kotlin.jvm.internal.h.g(summaryAccessKey, "summaryAccessKey");
        kotlin.jvm.internal.h.g(summaryAccessSecret, "summaryAccessSecret");
        this.f26973a = appId;
        this.f26974b = apiKey;
        this.c = apiSecret;
        this.f26975d = licenseCode;
        this.f26976e = rtAsrApiKey;
        this.f26977f = summaryAppId;
        this.f26978g = summaryAccessKey;
        this.f26979h = summaryAccessSecret;
        String str = O.f27014a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D0)) {
            return false;
        }
        D0 d10 = (D0) obj;
        return kotlin.jvm.internal.h.b(this.f26973a, d10.f26973a) && kotlin.jvm.internal.h.b(this.f26974b, d10.f26974b) && kotlin.jvm.internal.h.b(this.c, d10.c) && kotlin.jvm.internal.h.b(this.f26975d, d10.f26975d) && kotlin.jvm.internal.h.b(this.f26976e, d10.f26976e) && kotlin.jvm.internal.h.b(this.f26977f, d10.f26977f) && kotlin.jvm.internal.h.b(this.f26978g, d10.f26978g) && kotlin.jvm.internal.h.b(this.f26979h, d10.f26979h);
    }

    public final int hashCode() {
        return this.f26979h.hashCode() + androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(this.f26973a.hashCode() * 31, 31, this.f26974b), 31, this.c), 31, this.f26975d), 31, this.f26976e), 31, this.f26977f), 31, this.f26978g);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("SparkChainCredential(appId=", this.f26973a, ", apiKey=", this.f26974b, ", apiSecret=");
        D0.c.C(sbO, this.c, ", licenseCode=", this.f26975d, ", rtAsrApiKey=");
        D0.c.C(sbO, this.f26976e, ", summaryAppId=", this.f26977f, ", summaryAccessKey=");
        return androidx.media3.common.d.k(sbO, this.f26978g, ", summaryAccessSecret=", this.f26979h, ")");
    }
}
