package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class P0 implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27020b;
    public final AiAudioOutput c;

    public P0(String text, String language, AiAudioOutput output) {
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(language, "language");
        kotlin.jvm.internal.h.g(output, "output");
        this.f27019a = text;
        this.f27020b = language;
        this.c = output;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P0)) {
            return false;
        }
        P0 p3 = (P0) obj;
        return kotlin.jvm.internal.h.b(this.f27019a, p3.f27019a) && kotlin.jvm.internal.h.b(this.f27020b, p3.f27020b) && this.c == p3.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + androidx.compose.foundation.text.o.d(this.f27019a.hashCode() * 31, 31, this.f27020b);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("TextToSpeechRequest(text=", this.f27019a, ", language=", this.f27020b, ", output=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }
}
