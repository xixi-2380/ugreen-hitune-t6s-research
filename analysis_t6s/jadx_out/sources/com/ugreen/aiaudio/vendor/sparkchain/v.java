package com.ugreen.aiaudio.vendor.sparkchain;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f27446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27447b;

    public v(List candidates, String str) {
        kotlin.jvm.internal.h.g(candidates, "candidates");
        this.f27446a = candidates;
        this.f27447b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.jvm.internal.h.b(this.f27446a, vVar.f27446a) && kotlin.jvm.internal.h.b(this.f27447b, vVar.f27447b);
    }

    public final int hashCode() {
        return this.f27447b.hashCode() + (this.f27446a.hashCode() * 31);
    }

    public final String toString() {
        return "SparkChainRealtimeTtsSelection(candidates=" + this.f27446a + ", reason=" + this.f27447b + ")";
    }
}
