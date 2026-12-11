package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.AiCapability;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f27201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f27202b;
    public final s c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AiCapability f27203d;

    public z(u owner, d dVar, s sVar, AiCapability capability) {
        kotlin.jvm.internal.h.g(owner, "owner");
        kotlin.jvm.internal.h.g(capability, "capability");
        this.f27201a = owner;
        this.f27202b = dVar;
        this.c = sVar;
        this.f27203d = capability;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.h.b(this.f27201a, zVar.f27201a) && this.f27202b.equals(zVar.f27202b) && this.c.equals(zVar.c) && this.f27203d == zVar.f27203d;
    }

    public final int hashCode() {
        return this.f27203d.hashCode() + ((this.c.hashCode() + ((this.f27202b.hashCode() + (this.f27201a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransientAdapterLease(owner=" + this.f27201a + ", adapter=" + this.f27202b + ", runtimeScope=" + this.c + ", capability=" + this.f27203d + ")";
    }
}
