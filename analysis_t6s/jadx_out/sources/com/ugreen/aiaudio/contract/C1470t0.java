package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1470t0 implements A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1473v f27097a;

    public C1470t0(InterfaceC1473v error) {
        kotlin.jvm.internal.h.g(error, "error");
        this.f27097a = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1470t0) && kotlin.jvm.internal.h.b(this.f27097a, ((C1470t0) obj).f27097a);
    }

    public final int hashCode() {
        return this.f27097a.hashCode();
    }

    public final String toString() {
        return "Failed(error=" + this.f27097a + ")";
    }
}
