package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27012a;

    public /* synthetic */ N(String str) {
        this.f27012a = str;
    }

    public static void a(String str) {
        if (kotlin.text.q.N0(str)) {
            throw new IllegalArgumentException("AiType must not be blank");
        }
    }

    public static String b(String str) {
        return androidx.compose.foundation.text.o.C("AiType(value=", str, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof N) {
            return kotlin.jvm.internal.h.b(this.f27012a, ((N) obj).f27012a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f27012a.hashCode();
    }

    public final String toString() {
        return b(this.f27012a);
    }
}
