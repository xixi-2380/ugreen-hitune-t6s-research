package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1462p implements InterfaceC1473v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27088a;

    public C1462p(String message) {
        kotlin.jvm.internal.h.g(message, "message");
        this.f27088a = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1462p) && kotlin.jvm.internal.h.b(this.f27088a, ((C1462p) obj).f27088a);
    }

    @Override // com.ugreen.aiaudio.contract.InterfaceC1473v
    public final String getMessage() {
        return this.f27088a;
    }

    public final int hashCode() {
        return this.f27088a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("Internal(message=", this.f27088a, ")");
    }
}
