package com.ugreen.aiaudio.vendor.sparkchain;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27469b;

    public z(int i3, String str) {
        this.f27468a = i3;
        this.f27469b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f27468a == zVar.f27468a && kotlin.jvm.internal.h.b(this.f27469b, zVar.f27469b);
    }

    public final int hashCode() {
        return this.f27469b.hashCode() + (Integer.hashCode(this.f27468a) * 31);
    }

    public final String toString() {
        return androidx.media3.common.d.g("SparkChainSdkError(code=", this.f27468a, ", message=", this.f27469b, ")");
    }
}
