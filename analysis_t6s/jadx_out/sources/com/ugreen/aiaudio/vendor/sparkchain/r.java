package com.ugreen.aiaudio.vendor.sparkchain;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f27436b;

    public r(int i3, byte[] pcm) {
        kotlin.jvm.internal.h.g(pcm, "pcm");
        this.f27435a = i3;
        this.f27436b = pcm;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f27435a == rVar.f27435a && kotlin.jvm.internal.h.b(this.f27436b, rVar.f27436b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f27436b) + (Integer.hashCode(this.f27435a) * 31);
    }

    public final String toString() {
        return androidx.media3.common.d.g("SparkChainPreparedRealtimeTts(index=", this.f27435a, ", pcm=", Arrays.toString(this.f27436b), ")");
    }
}
