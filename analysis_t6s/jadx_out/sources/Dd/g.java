package Dd;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f1139n = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1144h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1145i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f1146l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1147m;

    public static int l(int i3, int i10, int i11) {
        return ((~i3) & i11) ^ (i10 & i3);
    }

    public static int m(int i3, int i10, int i11) {
        return ((i3 & i11) ^ (i3 & i10)) ^ (i10 & i11);
    }

    public static int n(int i3) {
        return ((i3 << 10) | (i3 >>> 22)) ^ (((i3 >>> 2) | (i3 << 30)) ^ ((i3 >>> 13) | (i3 << 19)));
    }

    public static int o(int i3) {
        return ((i3 << 7) | (i3 >>> 25)) ^ (((i3 >>> 6) | (i3 << 26)) ^ ((i3 >>> 11) | (i3 << 21)));
    }

    @Override // org.bouncycastle.crypto.d
    public final String b() {
        return MessageDigestAlgorithms.SHA_224;
    }

    @Override // org.bouncycastle.crypto.d
    public final int c() {
        return 28;
    }

    @Override // org.bouncycastle.util.e
    public final org.bouncycastle.util.e copy() {
        g gVar = new g(this);
        gVar.f1146l = new int[64];
        gVar.p(this);
        return gVar;
    }

    @Override // org.bouncycastle.crypto.d
    public final int d(int i3, byte[] bArr) {
        h();
        org.bouncycastle.util.d.n(this.f1140d, i3, bArr);
        org.bouncycastle.util.d.n(this.f1141e, i3 + 4, bArr);
        org.bouncycastle.util.d.n(this.f1142f, i3 + 8, bArr);
        org.bouncycastle.util.d.n(this.f1143g, i3 + 12, bArr);
        org.bouncycastle.util.d.n(this.f1144h, i3 + 16, bArr);
        org.bouncycastle.util.d.n(this.f1145i, i3 + 20, bArr);
        org.bouncycastle.util.d.n(this.j, i3 + 24, bArr);
        reset();
        return 28;
    }

    @Override // org.bouncycastle.util.e
    public final void f(org.bouncycastle.util.e eVar) {
        p((g) eVar);
    }

    @Override // Dd.b
    public final void i() {
        int[] iArr = this.f1146l;
        for (int i3 = 16; i3 <= 63; i3++) {
            int i10 = iArr[i3 - 2];
            int i11 = ((i10 >>> 10) ^ (((i10 >>> 17) | (i10 << 15)) ^ ((i10 >>> 19) | (i10 << 13)))) + iArr[i3 - 7];
            int i12 = iArr[i3 - 15];
            iArr[i3] = i11 + ((i12 >>> 3) ^ (((i12 >>> 7) | (i12 << 25)) ^ ((i12 >>> 18) | (i12 << 14)))) + iArr[i3 - 16];
        }
        int iM = this.f1140d;
        int iM2 = this.f1141e;
        int iM3 = this.f1142f;
        int iM4 = this.f1143g;
        int i13 = this.f1144h;
        int i14 = this.f1145i;
        int i15 = this.j;
        int i16 = this.k;
        int i17 = 0;
        for (int i18 = 0; i18 < 8; i18++) {
            int iL = l(i13, i14, i15) + o(i13);
            int[] iArr2 = f1139n;
            int i19 = iL + iArr2[i17] + iArr[i17] + i16;
            int i20 = iM4 + i19;
            int iM5 = m(iM, iM2, iM3) + n(iM) + i19;
            int i21 = i17 + 1;
            int iL2 = l(i20, i13, i14) + o(i20) + iArr2[i21] + iArr[i21] + i15;
            int i22 = iM3 + iL2;
            int iM6 = m(iM5, iM, iM2) + n(iM5) + iL2;
            int i23 = i17 + 2;
            int iL3 = l(i22, i20, i13) + o(i22) + iArr2[i23] + iArr[i23] + i14;
            int i24 = iM2 + iL3;
            int iM7 = m(iM6, iM5, iM) + n(iM6) + iL3;
            int i25 = i17 + 3;
            int iL4 = l(i24, i22, i20) + o(i24) + iArr2[i25] + iArr[i25] + i13;
            int i26 = iM + iL4;
            int iM8 = m(iM7, iM6, iM5) + n(iM7) + iL4;
            int i27 = i17 + 4;
            int iL5 = l(i26, i24, i22) + o(i26) + iArr2[i27] + iArr[i27] + i20;
            i16 = iM5 + iL5;
            iM4 = m(iM8, iM7, iM6) + n(iM8) + iL5;
            int i28 = i17 + 5;
            int iL6 = l(i16, i26, i24) + o(i16) + iArr2[i28] + iArr[i28] + i22;
            i15 = iM6 + iL6;
            iM3 = m(iM4, iM8, iM7) + n(iM4) + iL6;
            int i29 = i17 + 6;
            int iL7 = l(i15, i16, i26) + o(i15) + iArr2[i29] + iArr[i29] + i24;
            i14 = iM7 + iL7;
            iM2 = m(iM3, iM4, iM8) + n(iM3) + iL7;
            int i30 = i17 + 7;
            int iL8 = l(i14, i15, i16) + o(i14) + iArr2[i30] + iArr[i30] + i26;
            i13 = iM8 + iL8;
            iM = m(iM2, iM3, iM4) + n(iM2) + iL8;
            i17 += 8;
        }
        this.f1140d += iM;
        this.f1141e += iM2;
        this.f1142f += iM3;
        this.f1143g += iM4;
        this.f1144h += i13;
        this.f1145i += i14;
        this.j += i15;
        this.k += i16;
        this.f1147m = 0;
        for (int i31 = 0; i31 < 16; i31++) {
            iArr[i31] = 0;
        }
    }

    @Override // Dd.b
    public final void j(long j) {
        if (this.f1147m > 14) {
            i();
        }
        int[] iArr = this.f1146l;
        iArr[14] = (int) (j >>> 32);
        iArr[15] = (int) j;
    }

    @Override // Dd.b
    public final void k(int i3, byte[] bArr) {
        int i10 = (bArr[i3 + 3] & 255) | (bArr[i3] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
        int[] iArr = this.f1146l;
        int i11 = this.f1147m;
        iArr[i11] = i10;
        int i12 = i11 + 1;
        this.f1147m = i12;
        if (i12 == 16) {
            i();
        }
    }

    public final void p(g gVar) {
        g(gVar);
        this.f1140d = gVar.f1140d;
        this.f1141e = gVar.f1141e;
        this.f1142f = gVar.f1142f;
        this.f1143g = gVar.f1143g;
        this.f1144h = gVar.f1144h;
        this.f1145i = gVar.f1145i;
        this.j = gVar.j;
        this.k = gVar.k;
        int[] iArr = gVar.f1146l;
        System.arraycopy(iArr, 0, this.f1146l, 0, iArr.length);
        this.f1147m = gVar.f1147m;
    }

    @Override // Dd.b, org.bouncycastle.crypto.d
    public final void reset() {
        super.reset();
        this.f1140d = -1056596264;
        this.f1141e = 914150663;
        this.f1142f = 812702999;
        this.f1143g = -150054599;
        this.f1144h = -4191439;
        this.f1145i = 1750603025;
        this.j = 1694076839;
        this.k = -1090891868;
        this.f1147m = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.f1146l;
            if (i3 == iArr.length) {
                return;
            }
            iArr[i3] = 0;
            i3++;
        }
    }
}
