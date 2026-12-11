package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1469t implements InterfaceC1473v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27096b;

    public C1469t(String requestName) {
        String message = "Unsupported AI capability: " + requestName;
        kotlin.jvm.internal.h.g(requestName, "requestName");
        kotlin.jvm.internal.h.g(message, "message");
        this.f27095a = requestName;
        this.f27096b = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1469t)) {
            return false;
        }
        C1469t c1469t = (C1469t) obj;
        return kotlin.jvm.internal.h.b(this.f27095a, c1469t.f27095a) && kotlin.jvm.internal.h.b(this.f27096b, c1469t.f27096b);
    }

    @Override // com.ugreen.aiaudio.contract.InterfaceC1473v
    public final String getMessage() {
        return this.f27096b;
    }

    public final int hashCode() {
        return this.f27096b.hashCode() + (this.f27095a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.media3.common.d.i("UnsupportedCapability(requestName=", this.f27095a, ", message=", this.f27096b, ")");
    }
}
