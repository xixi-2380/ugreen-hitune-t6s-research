package Dd;

import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends d {
    @Override // org.bouncycastle.crypto.d
    public final String b() {
        return MessageDigestAlgorithms.SHA_512;
    }

    @Override // org.bouncycastle.crypto.d
    public final int c() {
        return 64;
    }

    @Override // org.bouncycastle.util.e
    public final org.bouncycastle.util.e copy() {
        return new k(this);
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
        org.bouncycastle.util.d.s(i3 + 48, this.k, bArr);
        org.bouncycastle.util.d.s(i3 + 56, this.f1124l, bArr);
        reset();
        return 64;
    }

    @Override // org.bouncycastle.util.e
    public final void f(org.bouncycastle.util.e eVar) {
        k((k) eVar);
    }

    @Override // Dd.d, org.bouncycastle.crypto.d
    public final void reset() {
        super.reset();
        this.f1119e = 7640891576956012808L;
        this.f1120f = -4942790177534073029L;
        this.f1121g = 4354685564936845355L;
        this.f1122h = -6534734903238641935L;
        this.f1123i = 5840696475078001361L;
        this.j = -7276294671716946913L;
        this.k = 2270897969802886507L;
        this.f1124l = 6620516959819538809L;
    }
}
