package com.google.zxing;

import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends Dc.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f22132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22136h;

    public d(byte[] bArr, int i3, int i10, int i11, int i12, int i13, int i14) {
        super(i13, i14, 1);
        if (i13 + i11 > i3 || i14 + i12 > i10) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f22132d = bArr;
        this.f22133e = i3;
        this.f22134f = i10;
        this.f22135g = i11;
        this.f22136h = i12;
    }

    @Override // Dc.d
    public final byte[] c() {
        byte[] bArr = this.f22132d;
        int i3 = this.f1058b;
        int i10 = this.c;
        int i11 = this.f22133e;
        if (i3 == i11 && i10 == this.f22134f) {
            return bArr;
        }
        int i12 = i3 * i10;
        byte[] bArr2 = new byte[i12];
        int i13 = (this.f22136h * i11) + this.f22135g;
        if (i3 == i11) {
            System.arraycopy(bArr, i13, bArr2, 0, i12);
            return bArr2;
        }
        for (int i14 = 0; i14 < i10; i14++) {
            System.arraycopy(bArr, i13, bArr2, i14 * i3, i3);
            i13 += i11;
        }
        return bArr2;
    }

    @Override // Dc.d
    public final byte[] d(int i3, byte[] bArr) {
        if (i3 < 0 || i3 >= this.c) {
            throw new IllegalArgumentException(B.b(i3, "Requested row is outside the image: "));
        }
        int i10 = this.f1058b;
        if (bArr == null || bArr.length < i10) {
            bArr = new byte[i10];
        }
        System.arraycopy(this.f22132d, ((i3 + this.f22136h) * this.f22133e) + this.f22135g, bArr, 0, i10);
        return bArr;
    }
}
