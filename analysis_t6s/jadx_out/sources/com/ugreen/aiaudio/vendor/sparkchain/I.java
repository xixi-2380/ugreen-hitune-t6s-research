package com.ugreen.aiaudio.vendor.sparkchain;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27399b;

    public I(int i3, String text) {
        kotlin.jvm.internal.h.g(text, "text");
        this.f27398a = i3;
        this.f27399b = text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i3 = (I) obj;
        return this.f27398a == i3.f27398a && kotlin.jvm.internal.h.b(this.f27399b, i3.f27399b);
    }

    public final int hashCode() {
        return this.f27399b.hashCode() + (Integer.hashCode(this.f27398a) * 31);
    }

    public final String toString() {
        return androidx.media3.common.d.g("SparkChainTextUpdate(index=", this.f27398a, ", text=", this.f27399b, ")");
    }
}
