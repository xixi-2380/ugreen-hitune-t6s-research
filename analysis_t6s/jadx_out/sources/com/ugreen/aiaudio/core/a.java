package com.ugreen.aiaudio.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f27114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AdapterSource f27115b;

    public a(d adapter, AdapterSource source) {
        kotlin.jvm.internal.h.g(adapter, "adapter");
        kotlin.jvm.internal.h.g(source, "source");
        this.f27114a = adapter;
        this.f27115b = source;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.f27114a, aVar.f27114a) && this.f27115b == aVar.f27115b;
    }

    public final int hashCode() {
        return this.f27115b.hashCode() + (this.f27114a.hashCode() * 31);
    }

    public final String toString() {
        return "AdapterSelection(adapter=" + this.f27114a + ", source=" + this.f27115b + ")";
    }
}
