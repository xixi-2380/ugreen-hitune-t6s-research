package com.ugreen.aiaudio.vendor.sparkchain;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27430b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27432e;

    public n(int i3, int i10, String str, String str2, String str3) {
        this.f27429a = i3;
        this.f27430b = str;
        this.c = i10;
        this.f27431d = str2;
        this.f27432e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f27429a == nVar.f27429a && kotlin.jvm.internal.h.b(this.f27430b, nVar.f27430b) && this.c == nVar.c && kotlin.jvm.internal.h.b(this.f27431d, nVar.f27431d) && kotlin.jvm.internal.h.b(this.f27432e, nVar.f27432e);
    }

    public final int hashCode() {
        return this.f27432e.hashCode() + androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.c(this.c, androidx.compose.foundation.text.o.d(Integer.hashCode(this.f27429a) * 31, 31, this.f27430b), 31), 31, this.f27431d);
    }

    public final String toString() {
        StringBuilder sbN = androidx.media3.common.d.n("SparkChainAsrResult(status=", this.f27429a, ", recognizedText=", this.f27430b, ", translationStatus=");
        androidx.compose.foundation.text.o.z(this.c, ", translatedText=", this.f27431d, ", vendorSessionId=", sbN);
        return d1.p(this.f27432e, ")", sbN);
    }
}
