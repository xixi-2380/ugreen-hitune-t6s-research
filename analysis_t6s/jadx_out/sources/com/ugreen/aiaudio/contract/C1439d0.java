package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1439d0 implements InterfaceC1443f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27050a;

    public C1439d0(boolean z10) {
        this.f27050a = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1439d0) && this.f27050a == ((C1439d0) obj).f27050a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27050a);
    }

    public final String toString() {
        return "StateChanged(started=" + this.f27050a + ")";
    }
}
