package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1433a0 implements InterfaceC1443f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1473v f27043a;

    public C1433a0(InterfaceC1473v error) {
        kotlin.jvm.internal.h.g(error, "error");
        this.f27043a = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1433a0) && kotlin.jvm.internal.h.b(this.f27043a, ((C1433a0) obj).f27043a);
    }

    public final int hashCode() {
        return this.f27043a.hashCode();
    }

    public final String toString() {
        return "Failed(error=" + this.f27043a + ")";
    }
}
