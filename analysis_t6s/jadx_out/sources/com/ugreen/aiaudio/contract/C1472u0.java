package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1472u0 implements A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V f27100a;

    public C1472u0(V file) {
        kotlin.jvm.internal.h.g(file, "file");
        this.f27100a = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1472u0) && kotlin.jvm.internal.h.b(this.f27100a, ((C1472u0) obj).f27100a);
    }

    public final int hashCode() {
        return this.f27100a.hashCode();
    }

    public final String toString() {
        return "FileReady(file=" + this.f27100a + ")";
    }
}
