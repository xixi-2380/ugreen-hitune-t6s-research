package com.ugreen.iot.mimi.data;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f28424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28425b;

    public g(f fVar, String str) {
        this.f28424a = fVar;
        this.f28425b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.h.b(this.f28424a, gVar.f28424a) && kotlin.jvm.internal.h.b(this.f28425b, gVar.f28425b);
    }

    public final int hashCode() {
        int iHashCode = this.f28424a.hashCode() * 31;
        String str = this.f28425b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "CachedBinding(key=" + this.f28424a + ", value=" + this.f28425b + ")";
    }
}
