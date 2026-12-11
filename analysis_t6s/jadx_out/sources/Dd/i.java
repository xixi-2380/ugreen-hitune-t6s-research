package Dd;

import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends d {
    @Override // org.bouncycastle.crypto.d
    public final String b() {
        return MessageDigestAlgorithms.SHA_384;
    }

    @Override // org.bouncycastle.crypto.d
    public final int c() {
        return 48;
    }

    @Override // org.bouncycastle.util.e
    public final org.bouncycastle.util.e copy() {
        return new i(this);
    }

    @Override // org.bouncycastle.crypto.d
    public final int d(int i3, byte[] bArr) {
        l();
        org.bouncycastle.util.d.s(i3, this.f1119e, bArr);
        org.bouncycastle.util.d.s(i3 + 8, this.f1120f, bArr);
        org.bouncycastle.util.d.s(i3 + 16, this.f1121g, bArr);
        org.bouncycastle.util.d.s(i3 + 24, this.f1122h, bArr);
        org.bouncycastle.util.d.s(i3 + 32, this.f1123i, bArr);
        org.bouncycastle.util.d.s(i3 + 40, this.j, bArr);
        reset();
        return 48;
    }

    @Override // org.bouncycastle.util.e
    public final void f(org.bouncycastle.util.e eVar) {
        k((i) eVar);
    }

    @Override // Dd.d, org.bouncycastle.crypto.d
    public final void reset() {
        super.reset();
        this.f1119e = -3766243637369397544L;
        this.f1120f = 7105036623409894663L;
        this.f1121g = -7973340178411365097L;
        this.f1122h = 1526699215303891257L;
        this.f1123i = 7436329637833083697L;
        this.j = -8163818279084223215L;
        this.k = -2662702644619276377L;
        this.f1124l = 5167115440072839076L;
    }
}
