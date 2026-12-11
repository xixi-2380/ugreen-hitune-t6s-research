package com.ugreen.aiaudio.vendor.joygem;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JoyGemRecordingMode f27334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27335b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f27337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f27338f;

    public q(JoyGemRecordingMode mode, String str, String str2, boolean z10, boolean z11, boolean z12) {
        kotlin.jvm.internal.h.g(mode, "mode");
        this.f27334a = mode;
        this.f27335b = str;
        this.c = str2;
        this.f27336d = z10;
        this.f27337e = z11;
        this.f27338f = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f27334a == qVar.f27334a && kotlin.jvm.internal.h.b(this.f27335b, qVar.f27335b) && kotlin.jvm.internal.h.b(this.c, qVar.c) && this.f27336d == qVar.f27336d && this.f27337e == qVar.f27337e && this.f27338f == qVar.f27338f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27338f) + d1.e(d1.e(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(this.f27334a.hashCode() * 31, 31, this.f27335b), 31, this.c), 31, this.f27336d), 31, this.f27337e);
    }

    public final String toString() {
        return "JoyGemRecordingSpec(mode=" + this.f27334a + ", sourceLanguage=" + this.f27335b + ", targetLanguage=" + this.c + ", translate=" + this.f27336d + ", tts=" + this.f27337e + ", autoLanguage=" + this.f27338f + ")";
    }
}
