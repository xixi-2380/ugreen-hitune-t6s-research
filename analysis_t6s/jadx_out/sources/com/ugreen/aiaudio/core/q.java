package com.ugreen.aiaudio.core;

import java.util.List;
import kotlinx.coroutines.C2128q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2128q f27150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f27151b;

    public q(C2128q c2128q, List resources) {
        kotlin.jvm.internal.h.g(resources, "resources");
        this.f27150a = c2128q;
        this.f27151b = resources;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f27150a.equals(qVar.f27150a) && kotlin.jvm.internal.h.b(this.f27151b, qVar.f27151b);
    }

    public final int hashCode() {
        return this.f27151b.hashCode() + (this.f27150a.hashCode() * 31);
    }

    public final String toString() {
        return "Leader(completion=" + this.f27150a + ", resources=" + this.f27151b + ")";
    }
}
