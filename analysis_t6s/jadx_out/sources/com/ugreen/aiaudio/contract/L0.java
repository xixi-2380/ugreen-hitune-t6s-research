package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class L0 implements O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1473v f27009a;

    public L0(InterfaceC1473v error) {
        kotlin.jvm.internal.h.g(error, "error");
        this.f27009a = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof L0) && kotlin.jvm.internal.h.b(this.f27009a, ((L0) obj).f27009a);
    }

    public final int hashCode() {
        return this.f27009a.hashCode();
    }

    public final String toString() {
        return "Failed(error=" + this.f27009a + ")";
    }
}
