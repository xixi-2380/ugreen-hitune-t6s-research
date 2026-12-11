package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1437c0 implements InterfaceC1443f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27049b;

    public C1437c0(int i3, String str) {
        this.f27048a = i3;
        this.f27049b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1437c0)) {
            return false;
        }
        C1437c0 c1437c0 = (C1437c0) obj;
        return this.f27048a == c1437c0.f27048a && kotlin.jvm.internal.h.b(this.f27049b, c1437c0.f27049b);
    }

    public final int hashCode() {
        return this.f27049b.hashCode() + (Integer.hashCode(this.f27048a) * 31);
    }

    public final String toString() {
        return androidx.media3.common.d.g("Recognized(index=", this.f27048a, ", text=", this.f27049b, ")");
    }
}
