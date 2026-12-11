package com.ugreen.iot.repository;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28435b;

    public b(int i3, String message) {
        kotlin.jvm.internal.h.g(message, "message");
        this.f28434a = i3;
        this.f28435b = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f28434a == bVar.f28434a && kotlin.jvm.internal.h.b(this.f28435b, bVar.f28435b);
    }

    public final int hashCode() {
        return this.f28435b.hashCode() + (Integer.hashCode(this.f28434a) * 31);
    }

    public final String toString() {
        return androidx.media3.common.d.g("Error(code=", this.f28434a, ", message=", this.f28435b, ")");
    }
}
