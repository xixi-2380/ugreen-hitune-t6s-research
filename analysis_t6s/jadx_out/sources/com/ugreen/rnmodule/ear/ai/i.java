package com.ugreen.rnmodule.ear.ai;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29452a;

    public i(String text) {
        kotlin.jvm.internal.h.g(text, "text");
        this.f29452a = text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && kotlin.jvm.internal.h.b(this.f29452a, ((i) obj).f29452a);
    }

    public final int hashCode() {
        return this.f29452a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("Final(text=", this.f29452a, ")");
    }
}
