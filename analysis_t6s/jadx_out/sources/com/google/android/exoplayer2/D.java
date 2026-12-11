package com.google.android.exoplayer2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f20595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f20596b;
    public CharSequence c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f20597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f20598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f20599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f20600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f20601h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f20602i;
    public Integer j;
    public Integer k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f20603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Integer f20604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Integer f20605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Integer f20606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f20607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f20608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f20609r;

    public final void a(int i3, byte[] bArr) {
        if (this.f20599f != null) {
            Integer numValueOf = Integer.valueOf(i3);
            int i10 = C4.G.f575a;
            if (!numValueOf.equals(3) && C4.G.a(this.f20600g, 3)) {
                return;
            }
        }
        this.f20599f = (byte[]) bArr.clone();
        this.f20600g = Integer.valueOf(i3);
    }
}
