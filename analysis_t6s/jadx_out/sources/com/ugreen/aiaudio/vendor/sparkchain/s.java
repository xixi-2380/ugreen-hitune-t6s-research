package com.ugreen.aiaudio.vendor.sparkchain;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27438b;

    public s(int i3, String str) {
        this.f27437a = i3;
        this.f27438b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f27437a == sVar.f27437a && kotlin.jvm.internal.h.b(this.f27438b, sVar.f27438b);
    }

    public final int hashCode() {
        return this.f27438b.hashCode() + (Integer.hashCode(this.f27437a) * 31);
    }

    public final String toString() {
        return androidx.media3.common.d.g("SparkChainRealtimeTtsCandidate(index=", this.f27437a, ", text=", this.f27438b, ")");
    }
}
