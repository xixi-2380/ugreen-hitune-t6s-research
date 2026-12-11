package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27008b;

    public L(boolean z10, boolean z11) {
        this.f27007a = z10;
        this.f27008b = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l3 = (L) obj;
        return this.f27007a == l3.f27007a && this.f27008b == l3.f27008b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27008b) + (Boolean.hashCode(this.f27007a) * 31);
    }

    public final String toString() {
        return "Latin1Reinterpretation(validUtf8=" + this.f27007a + ", likelyMojibake=" + this.f27008b + ")";
    }
}
