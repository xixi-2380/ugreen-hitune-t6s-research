package com.ugreen.rnmodule.ear.ai;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29506b;

    public p(String text, boolean z10) {
        kotlin.jvm.internal.h.g(text, "text");
        this.f29505a = text;
        this.f29506b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.h.b(this.f29505a, pVar.f29505a) && this.f29506b == pVar.f29506b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f29506b) + androidx.compose.foundation.text.o.d(Integer.hashCode(0) * 31, 31, this.f29505a);
    }

    public final String toString() {
        return "TextTranslate(index=0, text=" + this.f29505a + ", isFinish=" + this.f29506b + ")";
    }
}
