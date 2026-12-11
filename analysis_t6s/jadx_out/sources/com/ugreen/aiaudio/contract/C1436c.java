package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1436c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f27047b;
    public final C1442f c;

    public C1436c(String aiType, P user, C1442f device) {
        kotlin.jvm.internal.h.g(aiType, "aiType");
        kotlin.jvm.internal.h.g(user, "user");
        kotlin.jvm.internal.h.g(device, "device");
        this.f27046a = aiType;
        this.f27047b = user;
        this.c = device;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1436c)) {
            return false;
        }
        C1436c c1436c = (C1436c) obj;
        return kotlin.jvm.internal.h.b(this.f27046a, c1436c.f27046a) && kotlin.jvm.internal.h.b(this.f27047b, c1436c.f27047b) && kotlin.jvm.internal.h.b(this.c, c1436c.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f27047b.hashCode() + (this.f27046a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "AiCredentialRequest(aiType=" + N.b(this.f27046a) + ", user=" + this.f27047b + ", device=" + this.c + ")";
    }
}
