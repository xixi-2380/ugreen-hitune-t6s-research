package com.google.zxing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends Dc.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Dc.d f22129d;

    public b(Dc.d dVar) {
        super(dVar.f1058b, dVar.c, 1);
        this.f22129d = dVar;
    }

    @Override // Dc.d
    public final byte[] c() {
        byte[] bArrC = this.f22129d.c();
        int i3 = this.f1058b * this.c;
        byte[] bArr = new byte[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            bArr[i10] = (byte) (255 - (bArrC[i10] & 255));
        }
        return bArr;
    }

    @Override // Dc.d
    public final byte[] d(int i3, byte[] bArr) {
        byte[] bArrD = this.f22129d.d(i3, bArr);
        for (int i10 = 0; i10 < this.f1058b; i10++) {
            bArrD[i10] = (byte) (255 - (bArrD[i10] & 255));
        }
        return bArrD;
    }

    @Override // Dc.d
    public final boolean e() {
        return this.f22129d.e();
    }

    @Override // Dc.d
    public final Dc.d f() {
        return new b(this.f22129d.f());
    }
}
