package com.google.android.exoplayer2;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class E {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final E f20610s = new E(new D());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f20611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f20612b;
    public final CharSequence c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f20613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f20614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f20615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f20616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f20617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f20618i;
    public final Integer j;
    public final Integer k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f20619l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f20620m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Integer f20621n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Integer f20622o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CharSequence f20623p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final CharSequence f20624q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final CharSequence f20625r;

    public E(D d10) {
        this.f20611a = d10.f20595a;
        this.f20612b = d10.f20596b;
        this.c = d10.c;
        this.f20613d = d10.f20597d;
        this.f20614e = d10.f20598e;
        this.f20615f = d10.f20599f;
        this.f20616g = d10.f20600g;
        this.f20617h = d10.f20601h;
        this.f20618i = d10.f20602i;
        this.j = d10.j;
        this.k = d10.k;
        this.f20619l = d10.f20603l;
        this.f20620m = d10.f20604m;
        this.f20621n = d10.f20605n;
        this.f20622o = d10.f20606o;
        this.f20623p = d10.f20607p;
        this.f20624q = d10.f20608q;
        this.f20625r = d10.f20609r;
    }

    public final D a() {
        D d10 = new D();
        d10.f20595a = this.f20611a;
        d10.f20596b = this.f20612b;
        d10.c = this.c;
        d10.f20597d = this.f20613d;
        d10.f20598e = this.f20614e;
        d10.f20599f = this.f20615f;
        d10.f20600g = this.f20616g;
        d10.f20601h = this.f20617h;
        d10.f20602i = this.f20618i;
        d10.j = this.j;
        d10.k = this.k;
        d10.f20603l = this.f20619l;
        d10.f20604m = this.f20620m;
        d10.f20605n = this.f20621n;
        d10.f20606o = this.f20622o;
        d10.f20607p = this.f20623p;
        d10.f20608q = this.f20624q;
        d10.f20609r = this.f20625r;
        return d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || E.class != obj.getClass()) {
            return false;
        }
        E e10 = (E) obj;
        return C4.G.a(this.f20611a, e10.f20611a) && C4.G.a(this.f20612b, e10.f20612b) && C4.G.a(this.c, e10.c) && C4.G.a(this.f20613d, e10.f20613d) && C4.G.a(this.f20614e, e10.f20614e) && Arrays.equals(this.f20615f, e10.f20615f) && C4.G.a(this.f20616g, e10.f20616g) && C4.G.a(this.f20617h, e10.f20617h) && C4.G.a(this.f20618i, e10.f20618i) && C4.G.a(this.j, e10.j) && C4.G.a(this.k, e10.k) && C4.G.a(this.f20619l, e10.f20619l) && C4.G.a(this.f20620m, e10.f20620m) && C4.G.a(this.f20621n, e10.f20621n) && C4.G.a(this.f20622o, e10.f20622o) && C4.G.a(this.f20623p, e10.f20623p) && C4.G.a(this.f20624q, e10.f20624q) && C4.G.a(this.f20625r, e10.f20625r);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20611a, this.f20612b, this.c, this.f20613d, null, null, this.f20614e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f20615f)), this.f20616g, null, this.f20617h, this.f20618i, null, null, this.j, this.k, this.f20619l, this.f20620m, this.f20621n, this.f20622o, this.f20623p, this.f20624q, this.f20625r, null, null, null, null});
    }
}
