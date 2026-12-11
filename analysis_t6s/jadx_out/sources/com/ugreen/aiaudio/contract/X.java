package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27038a;

    public static void a(String value) {
        kotlin.jvm.internal.h.g(value, "value");
        if (kotlin.text.q.N0(value)) {
            throw new IllegalArgumentException("Canonical language code must not be blank");
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof X) {
            return kotlin.jvm.internal.h.b(this.f27038a, ((X) obj).f27038a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f27038a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("CanonicalLanguageCode(value=", this.f27038a, ")");
    }
}
