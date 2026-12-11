package com.ugreen.aiaudio.contract;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1466r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AiAudioRoute f27092b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27093d;

    public C1466r0(int i3, AiAudioRoute route, boolean z10, boolean z11) {
        kotlin.jvm.internal.h.g(route, "route");
        this.f27091a = i3;
        this.f27092b = route;
        this.c = z10;
        this.f27093d = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1466r0)) {
            return false;
        }
        C1466r0 c1466r0 = (C1466r0) obj;
        return this.f27091a == c1466r0.f27091a && this.f27092b == c1466r0.f27092b && this.c == c1466r0.c && this.f27093d == c1466r0.f27093d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27093d) + d1.e((this.f27092b.hashCode() + androidx.compose.foundation.text.o.c(1, Integer.hashCode(this.f27091a) * 31, 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "PlaybackConfig(sampleRateHz=" + this.f27091a + ", channelCount=1, route=" + this.f27092b + ", requireAudioFocus=" + this.c + ", allowConnectedBluetoothRouteFallback=" + this.f27093d + ")";
    }
}
