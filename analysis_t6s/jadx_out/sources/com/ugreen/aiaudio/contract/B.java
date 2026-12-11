package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26964a;

    public /* synthetic */ B(String str) {
        this.f26964a = str;
    }

    public static String a(String str) {
        return androidx.compose.foundation.text.o.C("AiOperationId(value=", str, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof B) {
            return kotlin.jvm.internal.h.b(this.f26964a, ((B) obj).f26964a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26964a.hashCode();
    }

    public final String toString() {
        return a(this.f26964a);
    }
}
