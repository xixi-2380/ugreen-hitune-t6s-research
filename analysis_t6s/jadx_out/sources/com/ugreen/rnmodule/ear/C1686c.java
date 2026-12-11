package com.ugreen.rnmodule.ear;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1686c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Long f29511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ProviderFileIdSource f29512b;

    public C1686c(Long l3, ProviderFileIdSource source) {
        kotlin.jvm.internal.h.g(source, "source");
        this.f29511a = l3;
        this.f29512b = source;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1686c)) {
            return false;
        }
        C1686c c1686c = (C1686c) obj;
        return kotlin.jvm.internal.h.b(this.f29511a, c1686c.f29511a) && this.f29512b == c1686c.f29512b;
    }

    public final int hashCode() {
        Long l3 = this.f29511a;
        return this.f29512b.hashCode() + ((l3 == null ? 0 : l3.hashCode()) * 31);
    }

    public final String toString() {
        return "ProviderFileIdResolution(value=" + this.f29511a + ", source=" + this.f29512b + ")";
    }
}
