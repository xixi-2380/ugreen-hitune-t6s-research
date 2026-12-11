package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1458n implements InterfaceC1473v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27085a;

    public C1458n(String str) {
        this.f27085a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1458n) && kotlin.jvm.internal.h.b(this.f27085a, ((C1458n) obj).f27085a);
    }

    @Override // com.ugreen.aiaudio.contract.InterfaceC1473v
    public final String getMessage() {
        return this.f27085a;
    }

    public final int hashCode() {
        return this.f27085a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("Authentication(message=", this.f27085a, ")");
    }
}
