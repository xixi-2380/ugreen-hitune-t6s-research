package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class T0 implements U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27028b;

    public T0(String text, boolean z10) {
        kotlin.jvm.internal.h.g(text, "text");
        this.f27027a = text;
        this.f27028b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T0)) {
            return false;
        }
        T0 t3 = (T0) obj;
        return kotlin.jvm.internal.h.b(this.f27027a, t3.f27027a) && this.f27028b == t3.f27028b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27028b) + androidx.compose.foundation.text.o.d(Integer.hashCode(0) * 31, 31, this.f27027a);
    }

    public final String toString() {
        return "Update(index=0, text=" + this.f27027a + ", isFinal=" + this.f27028b + ")";
    }
}
