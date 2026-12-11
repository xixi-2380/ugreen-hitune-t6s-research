package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1445g0 implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27059b;

    public C1445g0(boolean z10, String str) {
        this.f27058a = z10;
        this.f27059b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1445g0)) {
            return false;
        }
        C1445g0 c1445g0 = (C1445g0) obj;
        return this.f27058a == c1445g0.f27058a && kotlin.jvm.internal.h.b(this.f27059b, c1445g0.f27059b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f27058a) * 31;
        String str = this.f27059b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ChatRequest(once=" + this.f27058a + ", deviceId=" + this.f27059b + ")";
    }
}
