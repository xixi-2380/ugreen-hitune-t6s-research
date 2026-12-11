package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27034b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27037f;

    public W0(String appKey, String appSecret, String appId, String productKey, String uid, String password) {
        kotlin.jvm.internal.h.g(appKey, "appKey");
        kotlin.jvm.internal.h.g(appSecret, "appSecret");
        kotlin.jvm.internal.h.g(appId, "appId");
        kotlin.jvm.internal.h.g(productKey, "productKey");
        kotlin.jvm.internal.h.g(uid, "uid");
        kotlin.jvm.internal.h.g(password, "password");
        this.f27033a = appKey;
        this.f27034b = appSecret;
        this.c = appId;
        this.f27035d = productKey;
        this.f27036e = uid;
        this.f27037f = password;
        String str = O.f27014a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W0)) {
            return false;
        }
        W0 w3 = (W0) obj;
        return kotlin.jvm.internal.h.b(this.f27033a, w3.f27033a) && kotlin.jvm.internal.h.b(this.f27034b, w3.f27034b) && kotlin.jvm.internal.h.b(this.c, w3.c) && kotlin.jvm.internal.h.b(this.f27035d, w3.f27035d) && kotlin.jvm.internal.h.b(this.f27036e, w3.f27036e) && kotlin.jvm.internal.h.b(this.f27037f, w3.f27037f);
    }

    public final int hashCode() {
        return this.f27037f.hashCode() + androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(this.f27033a.hashCode() * 31, 31, this.f27034b), 31, this.c), 31, this.f27035d), 31, this.f27036e);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("TuyaCredential(appKey=", this.f27033a, ", appSecret=", this.f27034b, ", appId=");
        D0.c.C(sbO, this.c, ", productKey=", this.f27035d, ", uid=");
        return androidx.media3.common.d.k(sbO, this.f27036e, ", password=", this.f27037f, ")");
    }
}
