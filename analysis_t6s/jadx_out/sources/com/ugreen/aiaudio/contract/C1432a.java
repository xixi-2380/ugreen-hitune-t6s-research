package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1432a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27042a;

    public C1432a(String aiType) {
        kotlin.jvm.internal.h.g(aiType, "aiType");
        this.f27042a = aiType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1432a) && kotlin.jvm.internal.h.b(this.f27042a, ((C1432a) obj).f27042a);
    }

    public final int hashCode() {
        return this.f27042a.hashCode() * 961;
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("AiAudioConfig(aiType=", N.b(this.f27042a), ", sourceLanguage=null, targetLanguage=null)");
    }
}
