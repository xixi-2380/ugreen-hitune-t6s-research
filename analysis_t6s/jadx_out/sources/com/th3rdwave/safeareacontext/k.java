package com.th3rdwave.safeareacontext;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f26810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SafeAreaViewMode f26811b;
    public final j c;

    public k(a insets, SafeAreaViewMode mode, j jVar) {
        kotlin.jvm.internal.h.g(insets, "insets");
        kotlin.jvm.internal.h.g(mode, "mode");
        this.f26810a = insets;
        this.f26811b = mode;
        this.c = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.h.b(this.f26810a, kVar.f26810a) && this.f26811b == kVar.f26811b && kotlin.jvm.internal.h.b(this.c, kVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f26811b.hashCode() + (this.f26810a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SafeAreaViewLocalData(insets=" + this.f26810a + ", mode=" + this.f26811b + ", edges=" + this.c + ")";
    }
}
