package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class F0 implements I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1473v f26983a;

    public F0(InterfaceC1473v error) {
        kotlin.jvm.internal.h.g(error, "error");
        this.f26983a = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof F0) && kotlin.jvm.internal.h.b(this.f26983a, ((F0) obj).f26983a);
    }

    public final int hashCode() {
        return this.f26983a.hashCode();
    }

    public final String toString() {
        return "Failed(error=" + this.f26983a + ")";
    }
}
