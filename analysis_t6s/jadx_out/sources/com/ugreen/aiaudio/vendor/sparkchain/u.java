package com.ugreen.aiaudio.vendor.sparkchain;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27442b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f27444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27445f;

    public u(int i3, int i10, int i11, boolean z10, boolean z11, int i12) {
        this.f27441a = i3;
        this.f27442b = i10;
        this.c = i11;
        this.f27443d = z10;
        this.f27444e = z11;
        this.f27445f = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f27441a == uVar.f27441a && this.f27442b == uVar.f27442b && this.c == uVar.c && this.f27443d == uVar.f27443d && this.f27444e == uVar.f27444e && this.f27445f == uVar.f27445f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27445f) + d1.e(d1.e(androidx.compose.foundation.text.o.c(this.c, androidx.compose.foundation.text.o.c(this.f27442b, Integer.hashCode(this.f27441a) * 31, 31), 31), 31, this.f27443d), 31, this.f27444e);
    }

    public final String toString() {
        StringBuilder sbL = androidx.media3.common.d.l(this.f27441a, this.f27442b, "SparkChainRealtimeTtsPlaybackResult(sourcePcmBytes=", ", playbackBytes=", ", writtenBytes=");
        sbL.append(this.c);
        sbL.append(", reusedTrack=");
        sbL.append(this.f27443d);
        sbL.append(", coldStart=");
        sbL.append(this.f27444e);
        sbL.append(", preRollBytes=");
        sbL.append(this.f27445f);
        sbL.append(")");
        return sbL.toString();
    }
}
