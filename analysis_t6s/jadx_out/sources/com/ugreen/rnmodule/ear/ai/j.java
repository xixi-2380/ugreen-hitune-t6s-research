package com.ugreen.rnmodule.ear.ai;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29496b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29497d;

    public j(int i3, String text, String str, boolean z10) {
        kotlin.jvm.internal.h.g(text, "text");
        this.f29495a = i3;
        this.f29496b = text;
        this.c = str;
        this.f29497d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f29495a == jVar.f29495a && kotlin.jvm.internal.h.b(this.f29496b, jVar.f29496b) && kotlin.jvm.internal.h.b(this.c, jVar.c) && this.f29497d == jVar.f29497d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f29497d) + androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(Integer.hashCode(this.f29495a) * 31, 31, this.f29496b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbN = androidx.media3.common.d.n("Recognize(index=", this.f29495a, ", text=", this.f29496b, ", sessionId=");
        sbN.append(this.c);
        sbN.append(", isFinish=");
        sbN.append(this.f29497d);
        sbN.append(")");
        return sbN.toString();
    }
}
