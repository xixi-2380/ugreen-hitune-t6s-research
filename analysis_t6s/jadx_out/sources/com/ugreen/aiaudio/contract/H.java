package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26985a;

    public final boolean equals(Object obj) {
        if (obj instanceof H) {
            return kotlin.jvm.internal.h.b(this.f26985a, ((H) obj).f26985a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26985a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("AiSessionId(value=", this.f26985a, ")");
    }
}
