package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1464q implements InterfaceC1473v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27089a;

    public C1464q(String message) {
        kotlin.jvm.internal.h.g(message, "message");
        this.f27089a = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1464q) && kotlin.jvm.internal.h.b(this.f27089a, ((C1464q) obj).f27089a);
    }

    @Override // com.ugreen.aiaudio.contract.InterfaceC1473v
    public final String getMessage() {
        return this.f27089a;
    }

    public final int hashCode() {
        return this.f27089a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("InvalidConfig(message=", this.f27089a, ")");
    }
}
