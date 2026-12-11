package com.ugreen.aiaudio.contract;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class V0 implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27032b;
    public final String c;

    public V0(String text, String sourceLanguage, String targetLanguage) {
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(sourceLanguage, "sourceLanguage");
        kotlin.jvm.internal.h.g(targetLanguage, "targetLanguage");
        this.f27031a = text;
        this.f27032b = sourceLanguage;
        this.c = targetLanguage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V0)) {
            return false;
        }
        V0 v1 = (V0) obj;
        return kotlin.jvm.internal.h.b(this.f27031a, v1.f27031a) && kotlin.jvm.internal.h.b(this.f27032b, v1.f27032b) && kotlin.jvm.internal.h.b(this.c, v1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + androidx.compose.foundation.text.o.d(this.f27031a.hashCode() * 31, 31, this.f27032b);
    }

    public final String toString() {
        return d1.p(this.c, ")", androidx.media3.common.d.o("TextTranslationRequest(text=", this.f27031a, ", sourceLanguage=", this.f27032b, ", targetLanguage="));
    }
}
