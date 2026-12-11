package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class S0 implements U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27023a;

    public S0(String text) {
        kotlin.jvm.internal.h.g(text, "text");
        this.f27023a = text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof S0) && kotlin.jvm.internal.h.b(this.f27023a, ((S0) obj).f27023a);
    }

    public final int hashCode() {
        return this.f27023a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("Final(text=", this.f27023a, ")");
    }
}
