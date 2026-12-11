package com.ugreen.aiaudio.contract;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AiAudioRoute f27039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f27040b;
    public final AiAudioInputPreset c;

    public Y(AiAudioRoute route, float f10, AiAudioInputPreset aiAudioInputPreset) {
        kotlin.jvm.internal.h.g(route, "route");
        this.f27039a = route;
        this.f27040b = f10;
        this.c = aiAudioInputPreset;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y6 = (Y) obj;
        return this.f27039a == y6.f27039a && Float.compare(this.f27040b, y6.f27040b) == 0 && this.c == y6.c;
    }

    public final int hashCode() {
        return Integer.hashCode(4) + ((this.c.hashCode() + d1.b(androidx.compose.foundation.text.o.c(10, androidx.compose.foundation.text.o.c(32, (this.f27039a.hashCode() + androidx.compose.foundation.text.o.c(10, androidx.compose.foundation.text.o.c(1, Integer.hashCode(16000) * 31, 31), 31)) * 31, 31), 31), this.f27040b, 31)) * 31);
    }

    public final String toString() {
        return "CaptureConfig(sampleRateHz=16000, channelCount=1, bufferDurationMs=10, route=" + this.f27039a + ", frameBufferCapacity=32, volumeUpdatesPerSecond=10, digitalGain=" + this.f27040b + ", inputPreset=" + this.c + ", recordBufferMultiplier=4)";
    }
}
