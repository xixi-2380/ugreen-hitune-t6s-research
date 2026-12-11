package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements InterfaceC1473v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27090a;

    public r(String message) {
        kotlin.jvm.internal.h.g(message, "message");
        this.f27090a = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && kotlin.jvm.internal.h.b(this.f27090a, ((r) obj).f27090a);
    }

    @Override // com.ugreen.aiaudio.contract.InterfaceC1473v
    public final String getMessage() {
        return this.f27090a;
    }

    public final int hashCode() {
        return this.f27090a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("InvalidState(message=", this.f27090a, ")");
    }
}
