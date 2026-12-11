package com.ugreen.rnmodule.ear.ai;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29451b;

    public h(int i3, String message) {
        kotlin.jvm.internal.h.g(message, "message");
        this.f29450a = i3;
        this.f29451b = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f29450a == hVar.f29450a && kotlin.jvm.internal.h.b(this.f29451b, hVar.f29451b);
    }

    public final int hashCode() {
        return this.f29451b.hashCode() + (Integer.hashCode(this.f29450a) * 31);
    }

    public final String toString() {
        return androidx.media3.common.d.g("Error(code=", this.f29450a, ", message=", this.f29451b, ")");
    }
}
