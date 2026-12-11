package Dd;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f1138i;
    public int j;

    @Override // org.bouncycastle.crypto.d
    public final String b() {
        return MessageDigestAlgorithms.SHA_1;
    }

    @Override // org.bouncycastle.crypto.d
    public final int c() {
        return 20;
    }

    @Override // org.bouncycastle.util.e
    public final org.bouncycastle.util.e copy() {
        f fVar = new f(this);
        fVar.f1138i = new int[80];
        fVar.l(this);
        return fVar;
    }

    @Override // org.bouncycastle.crypto.d
    public final int d(int i3, byte[] bArr) {
        h();
        org.bouncycastle.util.d.n(this.f1133d, i3, bArr);
        org.bouncycastle.util.d.n(this.f1134e, i3 + 4, bArr);
        org.bouncycastle.util.d.n(this.f1135f, i3 + 8, bArr);
        org.bouncycastle.util.d.n(this.f1136g, i3 + 12, bArr);
        org.bouncycastle.util.d.n(this.f1137h, i3 + 16, bArr);
        reset();
        return 20;
    }

    @Override // org.bouncycastle.util.e
    public final void f(org.bouncycastle.util.e eVar) {
        f fVar = (f) eVar;
        g(fVar);
        l(fVar);
    }

    @Override // Dd.b
    public final void i() {
        int[] iArr = this.f1138i;
        for (int i3 = 16; i3 < 80; i3++) {
            int i10 = ((iArr[i3 - 3] ^ iArr[i3 - 8]) ^ iArr[i3 - 14]) ^ iArr[i3 - 16];
            iArr[i3] = (i10 >>> 31) | (i10 << 1);
        }
        int iA = this.f1133d;
        int iA2 = this.f1134e;
        int i11 = this.f1135f;
        int i12 = this.f1136g;
        int i13 = this.f1137h;
        int i14 = 0;
        for (int i15 = 0; i15 < 4; i15++) {
            int iA3 = D0.c.a(((iA2 & i11) | ((~iA2) & i12)) + ((iA << 5) | (iA >>> 27)), iArr[i14], 1518500249, i13);
            int i16 = (iA2 >>> 2) | (iA2 << 30);
            int iA4 = D0.c.a(((iA & i16) | ((~iA) & i11)) + ((iA3 << 5) | (iA3 >>> 27)), iArr[i14 + 1], 1518500249, i12);
            int i17 = (iA >>> 2) | (iA << 30);
            int iA5 = D0.c.a(((iA3 & i17) | ((~iA3) & i16)) + ((iA4 << 5) | (iA4 >>> 27)), iArr[i14 + 2], 1518500249, i11);
            i13 = (iA3 >>> 2) | (iA3 << 30);
            int i18 = i14 + 4;
            iA2 = D0.c.a(((iA4 & i13) | ((~iA4) & i17)) + ((iA5 << 5) | (iA5 >>> 27)), iArr[i14 + 3], 1518500249, i16);
            i12 = (iA4 >>> 2) | (iA4 << 30);
            i14 += 5;
            iA = D0.c.a(((iA5 & i12) | ((~iA5) & i13)) + ((iA2 << 5) | (iA2 >>> 27)), iArr[i18], 1518500249, i17);
            i11 = (iA5 >>> 2) | (iA5 << 30);
        }
        for (int i19 = 0; i19 < 4; i19++) {
            int iA6 = D0.c.a(((iA << 5) | (iA >>> 27)) + ((iA2 ^ i11) ^ i12), iArr[i14], 1859775393, i13);
            int i20 = (iA2 >>> 2) | (iA2 << 30);
            int iA7 = D0.c.a(((iA6 << 5) | (iA6 >>> 27)) + ((iA ^ i20) ^ i11), iArr[i14 + 1], 1859775393, i12);
            int i21 = (iA >>> 2) | (iA << 30);
            int iA8 = D0.c.a(((iA7 << 5) | (iA7 >>> 27)) + ((iA6 ^ i21) ^ i20), iArr[i14 + 2], 1859775393, i11);
            i13 = (iA6 >>> 2) | (iA6 << 30);
            int i22 = i14 + 4;
            iA2 = D0.c.a(((iA8 << 5) | (iA8 >>> 27)) + ((iA7 ^ i13) ^ i21), iArr[i14 + 3], 1859775393, i20);
            i12 = (iA7 >>> 2) | (iA7 << 30);
            i14 += 5;
            iA = D0.c.a(((iA2 << 5) | (iA2 >>> 27)) + ((iA8 ^ i12) ^ i13), iArr[i22], 1859775393, i21);
            i11 = (iA8 >>> 2) | (iA8 << 30);
        }
        for (int i23 = 0; i23 < 4; i23++) {
            int iA9 = D0.c.a((((i11 | i12) & iA2) | (i11 & i12)) + ((iA << 5) | (iA >>> 27)), iArr[i14], -1894007588, i13);
            int i24 = (iA2 >>> 2) | (iA2 << 30);
            int iA10 = D0.c.a((((i24 | i11) & iA) | (i24 & i11)) + ((iA9 << 5) | (iA9 >>> 27)), iArr[i14 + 1], -1894007588, i12);
            int i25 = (iA >>> 2) | (iA << 30);
            int iA11 = D0.c.a((((i25 | i24) & iA9) | (i25 & i24)) + ((iA10 << 5) | (iA10 >>> 27)), iArr[i14 + 2], -1894007588, i11);
            i13 = (iA9 >>> 2) | (iA9 << 30);
            int i26 = i14 + 4;
            iA2 = D0.c.a((((i13 | i25) & iA10) | (i13 & i25)) + ((iA11 << 5) | (iA11 >>> 27)), iArr[i14 + 3], -1894007588, i24);
            i12 = (iA10 >>> 2) | (iA10 << 30);
            i14 += 5;
            iA = D0.c.a((((i12 | i13) & iA11) | (i12 & i13)) + ((iA2 << 5) | (iA2 >>> 27)), iArr[i26], -1894007588, i25);
            i11 = (iA11 >>> 2) | (iA11 << 30);
        }
        for (int i27 = 0; i27 <= 3; i27++) {
            int iA12 = D0.c.a(((iA << 5) | (iA >>> 27)) + ((iA2 ^ i11) ^ i12), iArr[i14], -899497514, i13);
            int i28 = (iA2 >>> 2) | (iA2 << 30);
            int iA13 = D0.c.a(((iA12 << 5) | (iA12 >>> 27)) + ((iA ^ i28) ^ i11), iArr[i14 + 1], -899497514, i12);
            int i29 = (iA >>> 2) | (iA << 30);
            int iA14 = D0.c.a(((iA13 << 5) | (iA13 >>> 27)) + ((iA12 ^ i29) ^ i28), iArr[i14 + 2], -899497514, i11);
            i13 = (iA12 >>> 2) | (iA12 << 30);
            int i30 = i14 + 4;
            iA2 = D0.c.a(((iA14 << 5) | (iA14 >>> 27)) + ((iA13 ^ i13) ^ i29), iArr[i14 + 3], -899497514, i28);
            i12 = (iA13 >>> 2) | (iA13 << 30);
            i14 += 5;
            iA = D0.c.a(((iA2 << 5) | (iA2 >>> 27)) + ((iA14 ^ i12) ^ i13), iArr[i30], -899497514, i29);
            i11 = (iA14 >>> 2) | (iA14 << 30);
        }
        this.f1133d += iA;
        this.f1134e += iA2;
        this.f1135f += i11;
        this.f1136g += i12;
        this.f1137h += i13;
        this.j = 0;
        for (int i31 = 0; i31 < 16; i31++) {
            iArr[i31] = 0;
        }
    }

    @Override // Dd.b
    public final void j(long j) {
        if (this.j > 14) {
            i();
        }
        int[] iArr = this.f1138i;
        iArr[14] = (int) (j >>> 32);
        iArr[15] = (int) j;
    }

    @Override // Dd.b
    public final void k(int i3, byte[] bArr) {
        int i10 = (bArr[i3 + 3] & 255) | (bArr[i3] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
        int[] iArr = this.f1138i;
        int i11 = this.j;
        iArr[i11] = i10;
        int i12 = i11 + 1;
        this.j = i12;
        if (i12 == 16) {
            i();
        }
    }

    public final void l(f fVar) {
        this.f1133d = fVar.f1133d;
        this.f1134e = fVar.f1134e;
        this.f1135f = fVar.f1135f;
        this.f1136g = fVar.f1136g;
        this.f1137h = fVar.f1137h;
        int[] iArr = fVar.f1138i;
        System.arraycopy(iArr, 0, this.f1138i, 0, iArr.length);
        this.j = fVar.j;
    }

    @Override // Dd.b, org.bouncycastle.crypto.d
    public final void reset() {
        super.reset();
        this.f1133d = 1732584193;
        this.f1134e = -271733879;
        this.f1135f = -1732584194;
        this.f1136g = 271733878;
        this.f1137h = -1009589776;
        this.j = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.f1138i;
            if (i3 == iArr.length) {
                return;
            }
            iArr[i3] = 0;
            i3++;
        }
    }
}
