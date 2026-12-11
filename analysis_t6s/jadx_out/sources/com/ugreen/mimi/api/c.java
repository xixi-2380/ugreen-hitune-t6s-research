package com.ugreen.mimi.api;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f29308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K9.b f29309b;
    public final e c;

    public c(b account, K9.b device, e eVar) {
        kotlin.jvm.internal.h.g(account, "account");
        kotlin.jvm.internal.h.g(device, "device");
        this.f29308a = account;
        this.f29309b = device;
        this.c = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.h.b(this.f29308a, cVar.f29308a) && kotlin.jvm.internal.h.b(this.f29309b, cVar.f29309b) && kotlin.jvm.internal.h.b(this.c, cVar.c);
    }

    public final int hashCode() {
        return Long.hashCode(this.c.f29327a) + ((this.f29309b.hashCode() + (this.f29308a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PendingBindingCommit(account=" + this.f29308a + ", device=" + this.f29309b + ", gate=" + this.c + ")";
    }
}
