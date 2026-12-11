package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1460o implements InterfaceC1473v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27087b;

    public C1460o(String aiType) {
        String message = "AI engine is not packaged: " + aiType;
        kotlin.jvm.internal.h.g(aiType, "aiType");
        kotlin.jvm.internal.h.g(message, "message");
        this.f27086a = aiType;
        this.f27087b = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1460o)) {
            return false;
        }
        C1460o c1460o = (C1460o) obj;
        return kotlin.jvm.internal.h.b(this.f27086a, c1460o.f27086a) && kotlin.jvm.internal.h.b(this.f27087b, c1460o.f27087b);
    }

    @Override // com.ugreen.aiaudio.contract.InterfaceC1473v
    public final String getMessage() {
        return this.f27087b;
    }

    public final int hashCode() {
        return this.f27087b.hashCode() + (this.f27086a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.media3.common.d.i("EngineNotPackaged(aiType=", N.b(this.f27086a), ", message=", this.f27087b, ")");
    }
}
