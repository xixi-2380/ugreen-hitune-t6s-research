package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1471u implements InterfaceC1473v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27099b;

    public C1471u(String str, String message) {
        kotlin.jvm.internal.h.g(message, "message");
        this.f27098a = str;
        this.f27099b = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1471u)) {
            return false;
        }
        C1471u c1471u = (C1471u) obj;
        return kotlin.jvm.internal.h.b(this.f27098a, c1471u.f27098a) && kotlin.jvm.internal.h.b(this.f27099b, c1471u.f27099b);
    }

    @Override // com.ugreen.aiaudio.contract.InterfaceC1473v
    public final String getMessage() {
        return this.f27099b;
    }

    public final int hashCode() {
        String str = this.f27098a;
        return this.f27099b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return androidx.media3.common.d.i("Vendor(vendorCode=", this.f27098a, ", message=", this.f27099b, ")");
    }
}
