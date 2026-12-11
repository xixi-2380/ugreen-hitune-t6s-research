package com.ugreen.aiaudio.core;

import kotlinx.coroutines.C2128q;
import kotlinx.coroutines.InterfaceC2127p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2127p f27149a;

    public p(C2128q completion) {
        kotlin.jvm.internal.h.g(completion, "completion");
        this.f27149a = completion;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && kotlin.jvm.internal.h.b(this.f27149a, ((p) obj).f27149a);
    }

    public final int hashCode() {
        return this.f27149a.hashCode();
    }

    public final String toString() {
        return "Follower(completion=" + this.f27149a + ")";
    }
}
