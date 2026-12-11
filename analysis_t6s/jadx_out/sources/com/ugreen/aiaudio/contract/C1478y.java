package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1478y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AiLanguageFunction f27110b;

    public C1478y(String aiType, AiLanguageFunction function) {
        kotlin.jvm.internal.h.g(aiType, "aiType");
        kotlin.jvm.internal.h.g(function, "function");
        this.f27109a = aiType;
        this.f27110b = function;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1478y)) {
            return false;
        }
        C1478y c1478y = (C1478y) obj;
        return kotlin.jvm.internal.h.b(this.f27109a, c1478y.f27109a) && this.f27110b == c1478y.f27110b;
    }

    public final int hashCode() {
        return this.f27110b.hashCode() + (this.f27109a.hashCode() * 31);
    }

    public final String toString() {
        return "AiLanguageCatalogRequest(aiType=" + N.b(this.f27109a) + ", function=" + this.f27110b + ")";
    }
}
