package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1451j0 implements InterfaceC1455l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1473v f27072a;

    public C1451j0(InterfaceC1473v error) {
        kotlin.jvm.internal.h.g(error, "error");
        this.f27072a = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1451j0) && kotlin.jvm.internal.h.b(this.f27072a, ((C1451j0) obj).f27072a);
    }

    public final int hashCode() {
        return this.f27072a.hashCode();
    }

    public final String toString() {
        return "Failed(error=" + this.f27072a + ")";
    }
}
