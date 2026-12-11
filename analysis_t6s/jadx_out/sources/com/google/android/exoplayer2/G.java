package com.google.android.exoplayer2;

import C4.AbstractC0166a;
import com.jieli.jl_rcsp.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p146l4.q f20638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20639b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f20640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f20641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f20642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f20643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f20644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f20645i;

    public G(p146l4.q qVar, long j, long j2, long j3, long j9, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = true;
        AbstractC0166a.e(!z13 || z11);
        AbstractC0166a.e(!z12 || z11);
        if (z10 && (z11 || z12 || z13)) {
            z14 = false;
        }
        AbstractC0166a.e(z14);
        this.f20638a = qVar;
        this.f20639b = j;
        this.c = j2;
        this.f20640d = j3;
        this.f20641e = j9;
        this.f20642f = z10;
        this.f20643g = z11;
        this.f20644h = z12;
        this.f20645i = z13;
    }

    public final G a(long j) {
        if (j == this.c) {
            return this;
        }
        return new G(this.f20638a, this.f20639b, j, this.f20640d, this.f20641e, this.f20642f, this.f20643g, this.f20644h, this.f20645i);
    }

    public final G b(long j) {
        if (j == this.f20639b) {
            return this;
        }
        return new G(this.f20638a, j, this.c, this.f20640d, this.f20641e, this.f20642f, this.f20643g, this.f20644h, this.f20645i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && G.class == obj.getClass()) {
            G g3 = (G) obj;
            if (this.f20639b == g3.f20639b && this.c == g3.c && this.f20640d == g3.f20640d && this.f20641e == g3.f20641e && this.f20642f == g3.f20642f && this.f20643g == g3.f20643g && this.f20644h == g3.f20644h && this.f20645i == g3.f20645i && C4.G.a(this.f20638a, g3.f20638a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((this.f20638a.hashCode() + BuildConfig.VERSION_CODE) * 31) + ((int) this.f20639b)) * 31) + ((int) this.c)) * 31) + ((int) this.f20640d)) * 31) + ((int) this.f20641e)) * 31) + (this.f20642f ? 1 : 0)) * 31) + (this.f20643g ? 1 : 0)) * 31) + (this.f20644h ? 1 : 0)) * 31) + (this.f20645i ? 1 : 0);
    }
}
