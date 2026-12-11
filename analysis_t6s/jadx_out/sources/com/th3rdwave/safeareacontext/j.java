package com.th3rdwave.safeareacontext;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SafeAreaViewEdgeModes f26807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SafeAreaViewEdgeModes f26808b;
    public final SafeAreaViewEdgeModes c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SafeAreaViewEdgeModes f26809d;

    public j(SafeAreaViewEdgeModes top, SafeAreaViewEdgeModes right, SafeAreaViewEdgeModes bottom, SafeAreaViewEdgeModes left) {
        kotlin.jvm.internal.h.g(top, "top");
        kotlin.jvm.internal.h.g(right, "right");
        kotlin.jvm.internal.h.g(bottom, "bottom");
        kotlin.jvm.internal.h.g(left, "left");
        this.f26807a = top;
        this.f26808b = right;
        this.c = bottom;
        this.f26809d = left;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f26807a == jVar.f26807a && this.f26808b == jVar.f26808b && this.c == jVar.c && this.f26809d == jVar.f26809d;
    }

    public final int hashCode() {
        return this.f26809d.hashCode() + ((this.c.hashCode() + ((this.f26808b.hashCode() + (this.f26807a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SafeAreaViewEdges(top=" + this.f26807a + ", right=" + this.f26808b + ", bottom=" + this.c + ", left=" + this.f26809d + ")";
    }
}
