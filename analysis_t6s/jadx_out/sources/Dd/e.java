package Dd;

import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f1131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1132i;

    public static int l(int i3, int i10, int i11) {
        return ((~i3) & i11) | (i10 & i3);
    }

    public static int m(int i3, int i10, int i11) {
        return (i3 & i11) | (i10 & (~i11));
    }

    public static void o(int i3, int i10, byte[] bArr) {
        bArr[i10] = (byte) i3;
        bArr[i10 + 1] = (byte) (i3 >>> 8);
        bArr[i10 + 2] = (byte) (i3 >>> 16);
        bArr[i10 + 3] = (byte) (i3 >>> 24);
    }

    @Override // org.bouncycastle.crypto.d
    public final String b() {
        return MessageDigestAlgorithms.MD5;
    }

    @Override // org.bouncycastle.crypto.d
    public final int c() {
        return 16;
    }

    @Override // org.bouncycastle.util.e
    public final org.bouncycastle.util.e copy() {
        e eVar = new e(this);
        eVar.f1131h = new int[16];
        eVar.n(this);
        return eVar;
    }

    @Override // org.bouncycastle.crypto.d
    public final int d(int i3, byte[] bArr) {
        h();
        o(this.f1127d, i3, bArr);
        o(this.f1128e, i3 + 4, bArr);
        o(this.f1129f, i3 + 8, bArr);
        o(this.f1130g, i3 + 12, bArr);
        reset();
        return 16;
    }

    @Override // org.bouncycastle.util.e
    public final void f(org.bouncycastle.util.e eVar) {
        n((e) eVar);
    }

    @Override // Dd.b
    public final void i() {
        int i3 = this.f1127d;
        int i10 = this.f1128e;
        int i11 = this.f1129f;
        int i12 = this.f1130g;
        int iL = l(i10, i11, i12) + i3;
        int[] iArr = this.f1131h;
        int iB = D0.c.b(iL, iArr[0], -680876936, 7, i10);
        int iB2 = D0.c.b(l(iB, i10, i11) + i12, iArr[1], -389564586, 12, iB);
        int iB3 = D0.c.b(l(iB2, iB, i10) + i11, iArr[2], 606105819, 17, iB2);
        int iB4 = D0.c.b(l(iB3, iB2, iB) + i10, iArr[3], -1044525330, 22, iB3);
        int iB5 = D0.c.b(l(iB4, iB3, iB2) + iB, iArr[4], -176418897, 7, iB4);
        int iB6 = D0.c.b(l(iB5, iB4, iB3) + iB2, iArr[5], 1200080426, 12, iB5);
        int iB7 = D0.c.b(l(iB6, iB5, iB4) + iB3, iArr[6], -1473231341, 17, iB6);
        int iB8 = D0.c.b(l(iB7, iB6, iB5) + iB4, iArr[7], -45705983, 22, iB7);
        int iB9 = D0.c.b(l(iB8, iB7, iB6) + iB5, iArr[8], 1770035416, 7, iB8);
        int iB10 = D0.c.b(l(iB9, iB8, iB7) + iB6, iArr[9], -1958414417, 12, iB9);
        int iB11 = D0.c.b(l(iB10, iB9, iB8) + iB7, iArr[10], -42063, 17, iB10);
        int iB12 = D0.c.b(l(iB11, iB10, iB9) + iB8, iArr[11], -1990404162, 22, iB11);
        int iB13 = D0.c.b(l(iB12, iB11, iB10) + iB9, iArr[12], 1804603682, 7, iB12);
        int iB14 = D0.c.b(l(iB13, iB12, iB11) + iB10, iArr[13], -40341101, 12, iB13);
        int iB15 = D0.c.b(l(iB14, iB13, iB12) + iB11, iArr[14], -1502002290, 17, iB14);
        int iB16 = D0.c.b(l(iB15, iB14, iB13) + iB12, iArr[15], 1236535329, 22, iB15);
        int iB17 = D0.c.b(m(iB16, iB15, iB14) + iB13, iArr[1], -165796510, 5, iB16);
        int iB18 = D0.c.b(m(iB17, iB16, iB15) + iB14, iArr[6], -1069501632, 9, iB17);
        int iB19 = D0.c.b(m(iB18, iB17, iB16) + iB15, iArr[11], 643717713, 14, iB18);
        int iB20 = D0.c.b(m(iB19, iB18, iB17) + iB16, iArr[0], -373897302, 20, iB19);
        int iB21 = D0.c.b(m(iB20, iB19, iB18) + iB17, iArr[5], -701558691, 5, iB20);
        int iB22 = D0.c.b(m(iB21, iB20, iB19) + iB18, iArr[10], 38016083, 9, iB21);
        int iB23 = D0.c.b(m(iB22, iB21, iB20) + iB19, iArr[15], -660478335, 14, iB22);
        int iB24 = D0.c.b(m(iB23, iB22, iB21) + iB20, iArr[4], -405537848, 20, iB23);
        int iB25 = D0.c.b(m(iB24, iB23, iB22) + iB21, iArr[9], 568446438, 5, iB24);
        int iB26 = D0.c.b(m(iB25, iB24, iB23) + iB22, iArr[14], -1019803690, 9, iB25);
        int iB27 = D0.c.b(m(iB26, iB25, iB24) + iB23, iArr[3], -187363961, 14, iB26);
        int iB28 = D0.c.b(m(iB27, iB26, iB25) + iB24, iArr[8], 1163531501, 20, iB27);
        int iB29 = D0.c.b(m(iB28, iB27, iB26) + iB25, iArr[13], -1444681467, 5, iB28);
        int iB30 = D0.c.b(m(iB29, iB28, iB27) + iB26, iArr[2], -51403784, 9, iB29);
        int iB31 = D0.c.b(m(iB30, iB29, iB28) + iB27, iArr[7], 1735328473, 14, iB30);
        int iB32 = D0.c.b(m(iB31, iB30, iB29) + iB28, iArr[12], -1926607734, 20, iB31);
        int iB33 = D0.c.b(iB29 + ((iB32 ^ iB31) ^ iB30), iArr[5], -378558, 4, iB32);
        int iB34 = D0.c.b(iB30 + ((iB33 ^ iB32) ^ iB31), iArr[8], -2022574463, 11, iB33);
        int iB35 = D0.c.b(iB31 + ((iB34 ^ iB33) ^ iB32), iArr[11], 1839030562, 16, iB34);
        int iB36 = D0.c.b(iB32 + ((iB35 ^ iB34) ^ iB33), iArr[14], -35309556, 23, iB35);
        int iB37 = D0.c.b(iB33 + ((iB36 ^ iB35) ^ iB34), iArr[1], -1530992060, 4, iB36);
        int iB38 = D0.c.b(iB34 + ((iB37 ^ iB36) ^ iB35), iArr[4], 1272893353, 11, iB37);
        int iB39 = D0.c.b(iB35 + ((iB38 ^ iB37) ^ iB36), iArr[7], -155497632, 16, iB38);
        int iB40 = D0.c.b(iB36 + ((iB39 ^ iB38) ^ iB37), iArr[10], -1094730640, 23, iB39);
        int iB41 = D0.c.b(iB37 + ((iB40 ^ iB39) ^ iB38), iArr[13], 681279174, 4, iB40);
        int iB42 = D0.c.b(iB38 + ((iB41 ^ iB40) ^ iB39), iArr[0], -358537222, 11, iB41);
        int iB43 = D0.c.b(iB39 + ((iB42 ^ iB41) ^ iB40), iArr[3], -722521979, 16, iB42);
        int iB44 = D0.c.b(iB40 + ((iB43 ^ iB42) ^ iB41), iArr[6], 76029189, 23, iB43);
        int iB45 = D0.c.b(iB41 + ((iB44 ^ iB43) ^ iB42), iArr[9], -640364487, 4, iB44);
        int iB46 = D0.c.b(iB42 + ((iB45 ^ iB44) ^ iB43), iArr[12], -421815835, 11, iB45);
        int iB47 = D0.c.b(iB43 + ((iB46 ^ iB45) ^ iB44), iArr[15], 530742520, 16, iB46);
        int iB48 = D0.c.b(iB44 + ((iB47 ^ iB46) ^ iB45), iArr[2], -995338651, 23, iB47);
        int iB49 = D0.c.b(iB45 + (((~iB46) | iB48) ^ iB47), iArr[0], -198630844, 6, iB48);
        int iB50 = D0.c.b(iB46 + (((~iB47) | iB49) ^ iB48), iArr[7], 1126891415, 10, iB49);
        int iB51 = D0.c.b(iB47 + (((~iB48) | iB50) ^ iB49), iArr[14], -1416354905, 15, iB50);
        int iB52 = D0.c.b(iB48 + (((~iB49) | iB51) ^ iB50), iArr[5], -57434055, 21, iB51);
        int iB53 = D0.c.b(iB49 + (((~iB50) | iB52) ^ iB51), iArr[12], 1700485571, 6, iB52);
        int iB54 = D0.c.b(iB50 + (((~iB51) | iB53) ^ iB52), iArr[3], -1894986606, 10, iB53);
        int iB55 = D0.c.b(iB51 + (((~iB52) | iB54) ^ iB53), iArr[10], -1051523, 15, iB54);
        int iB56 = D0.c.b(iB52 + (((~iB53) | iB55) ^ iB54), iArr[1], -2054922799, 21, iB55);
        int iB57 = D0.c.b(iB53 + (((~iB54) | iB56) ^ iB55), iArr[8], 1873313359, 6, iB56);
        int iB58 = D0.c.b(iB54 + (((~iB55) | iB57) ^ iB56), iArr[15], -30611744, 10, iB57);
        int iB59 = D0.c.b(iB55 + (((~iB56) | iB58) ^ iB57), iArr[6], -1560198380, 15, iB58);
        int iB60 = D0.c.b(iB56 + (((~iB57) | iB59) ^ iB58), iArr[13], 1309151649, 21, iB59);
        int iB61 = D0.c.b(iB57 + (((~iB58) | iB60) ^ iB59), iArr[4], -145523070, 6, iB60);
        int iB62 = D0.c.b(iB58 + (((~iB59) | iB61) ^ iB60), iArr[11], -1120210379, 10, iB61);
        int iB63 = D0.c.b(iB59 + (((~iB60) | iB62) ^ iB61), iArr[2], 718787259, 15, iB62);
        int iB64 = D0.c.b(iB60 + (((~iB61) | iB63) ^ iB62), iArr[9], -343485551, 21, iB63);
        this.f1127d += iB61;
        this.f1128e += iB64;
        this.f1129f += iB63;
        this.f1130g += iB62;
        this.f1132i = 0;
        for (int i13 = 0; i13 != iArr.length; i13++) {
            iArr[i13] = 0;
        }
    }

    @Override // Dd.b
    public final void j(long j) {
        if (this.f1132i > 14) {
            i();
        }
        int[] iArr = this.f1131h;
        iArr[14] = (int) j;
        iArr[15] = (int) (j >>> 32);
    }

    @Override // Dd.b
    public final void k(int i3, byte[] bArr) {
        int[] iArr = this.f1131h;
        int i10 = this.f1132i;
        int i11 = i10 + 1;
        this.f1132i = i11;
        iArr[i10] = ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
        if (i11 == 16) {
            i();
        }
    }

    public final void n(e eVar) {
        g(eVar);
        this.f1127d = eVar.f1127d;
        this.f1128e = eVar.f1128e;
        this.f1129f = eVar.f1129f;
        this.f1130g = eVar.f1130g;
        int[] iArr = eVar.f1131h;
        System.arraycopy(iArr, 0, this.f1131h, 0, iArr.length);
        this.f1132i = eVar.f1132i;
    }

    @Override // Dd.b, org.bouncycastle.crypto.d
    public final void reset() {
        super.reset();
        this.f1127d = 1732584193;
        this.f1128e = -271733879;
        this.f1129f = -1732584194;
        this.f1130g = 271733878;
        this.f1132i = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.f1131h;
            if (i3 == iArr.length) {
                return;
            }
            iArr[i3] = 0;
            i3++;
        }
    }
}
