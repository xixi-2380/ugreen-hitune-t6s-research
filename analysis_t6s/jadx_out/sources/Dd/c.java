package Dd;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements org.bouncycastle.crypto.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long[] f1109g = {1, 32898, -9223372036854742902L, -9223372034707259392L, 32907, 2147483649L, -9223372034707259263L, -9223372036854743031L, 138, 136, 2147516425L, 2147483658L, 2147516555L, -9223372036854775669L, -9223372036854742903L, -9223372036854743037L, -9223372036854743038L, -9223372036854775680L, 32778, -9223372034707292150L, -9223372034707259263L, -9223372036854742912L, 2147483649L, -9223372034707259384L};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f1110a = new long[25];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f1111b = new byte[192];
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1114f;

    public c(int i3) {
        i(i3);
    }

    @Override // org.bouncycastle.crypto.d
    public final void a(byte b10) {
        int i3 = this.f1112d;
        if (i3 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f1114f) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        byte[] bArr = this.f1111b;
        bArr[i3 >>> 3] = b10;
        int i10 = i3 + 8;
        this.f1112d = i10;
        if (i10 == this.c) {
            f(0, bArr);
            this.f1112d = 0;
        }
    }

    @Override // org.bouncycastle.crypto.d
    public int c() {
        return this.f1113e / 8;
    }

    @Override // org.bouncycastle.crypto.d
    public final int e() {
        return this.c / 8;
    }

    public final void f(int i3, byte[] bArr) {
        int i10 = this.c >>> 6;
        for (int i11 = 0; i11 < i10; i11++) {
            long[] jArr = this.f1110a;
            jArr[i11] = jArr[i11] ^ org.bouncycastle.util.d.r(i3, bArr);
            i3 += 8;
        }
        g();
    }

    public final void g() {
        long[] jArr = this.f1110a;
        long j = jArr[0];
        long j2 = jArr[1];
        char c = 2;
        long j3 = jArr[2];
        char c10 = 3;
        long j9 = jArr[3];
        char c11 = 4;
        long j10 = jArr[4];
        long j11 = jArr[5];
        long j12 = jArr[6];
        long j13 = jArr[7];
        long j14 = jArr[8];
        long j15 = jArr[9];
        long j16 = jArr[10];
        long j17 = jArr[11];
        long j18 = jArr[12];
        long j19 = jArr[13];
        long j20 = jArr[14];
        long j21 = jArr[15];
        long j22 = jArr[16];
        long j23 = jArr[17];
        long j24 = jArr[18];
        long j25 = jArr[19];
        long j26 = jArr[20];
        long j27 = jArr[21];
        long j28 = jArr[22];
        long j29 = jArr[23];
        int i3 = 24;
        long j30 = jArr[24];
        int i10 = 0;
        while (i10 < i3) {
            long j31 = (((j ^ j11) ^ j16) ^ j21) ^ j26;
            long j32 = (((j2 ^ j12) ^ j17) ^ j22) ^ j27;
            long j33 = (((j3 ^ j13) ^ j18) ^ j23) ^ j28;
            long j34 = (((j9 ^ j14) ^ j19) ^ j24) ^ j29;
            long j35 = (((j10 ^ j15) ^ j20) ^ j25) ^ j30;
            long j36 = ((j32 << 1) | (j32 >>> (-1))) ^ j35;
            long j37 = ((j33 << 1) | (j33 >>> (-1))) ^ j31;
            long j38 = ((j34 << 1) | (j34 >>> (-1))) ^ j32;
            long j39 = ((j35 << 1) | (j35 >>> (-1))) ^ j33;
            long j40 = ((j31 << 1) | (j31 >>> (-1))) ^ j34;
            long j41 = j ^ j36;
            long j42 = j11 ^ j36;
            long j43 = j16 ^ j36;
            long j44 = j21 ^ j36;
            long j45 = j26 ^ j36;
            long j46 = j2 ^ j37;
            long j47 = j12 ^ j37;
            long j48 = j17 ^ j37;
            long j49 = j22 ^ j37;
            long j50 = j27 ^ j37;
            long j51 = j3 ^ j38;
            long j52 = j13 ^ j38;
            long j53 = j18 ^ j38;
            long j54 = j23 ^ j38;
            long j55 = j28 ^ j38;
            long j56 = j9 ^ j39;
            long j57 = j14 ^ j39;
            long j58 = j19 ^ j39;
            long j59 = j24 ^ j39;
            long j60 = j29 ^ j39;
            long j61 = j10 ^ j40;
            long j62 = j15 ^ j40;
            long j63 = j20 ^ j40;
            long j64 = j25 ^ j40;
            long j65 = j30 ^ j40;
            long j66 = (j46 << 1) | (j46 >>> 63);
            char c12 = c;
            long j67 = (j47 << 44) | (j47 >>> 20);
            char c13 = c10;
            long j68 = (j62 << 20) | (j62 >>> 44);
            char c14 = c11;
            long j69 = (j55 << 61) | (j55 >>> c13);
            int i11 = i3;
            long j70 = (j63 << 39) | (j63 >>> 25);
            long j71 = (j45 << 18) | (j45 >>> 46);
            int i12 = i10;
            long j72 = (j51 << 62) | (j51 >>> c12);
            long j73 = (j53 << 43) | (j53 >>> 21);
            long j74 = (j58 << 25) | (j58 >>> 39);
            long j75 = (j64 << 8) | (j64 >>> 56);
            long j76 = (j60 << 56) | (j60 >>> 8);
            long j77 = (j44 << 41) | (j44 >>> 23);
            long j78 = (j61 << 27) | (j61 >>> 37);
            long j79 = (j65 << 14) | (j65 >>> 50);
            long j80 = (j50 << c12) | (j50 >>> 62);
            long j81 = (j57 << 55) | (j57 >>> 9);
            long j82 = (j49 << 45) | (j49 >>> 19);
            long j83 = (j42 << 36) | (j42 >>> 28);
            long j84 = (j56 << 28) | (j56 >>> 36);
            long j85 = (j59 << 21) | (j59 >>> 43);
            long j86 = (j54 << 15) | (j54 >>> 49);
            long j87 = (j48 << 10) | (j48 >>> 54);
            long j88 = (j52 << 6) | (j52 >>> 58);
            long j89 = (j43 << c13) | (j43 >>> 61);
            long j90 = j41 ^ ((~j67) & j73);
            j2 = ((~j73) & j85) ^ j67;
            long j91 = j73 ^ ((~j85) & j79);
            long j92 = j85 ^ ((~j79) & j41);
            long j93 = j79 ^ ((~j41) & j67);
            long j94 = j84 ^ ((~j68) & j89);
            long j95 = ((~j89) & j82) ^ j68;
            long j96 = ((~j82) & j69) ^ j89;
            long j97 = j82 ^ ((~j69) & j84);
            long j98 = ((~j84) & j68) ^ j69;
            j16 = j66 ^ ((~j88) & j74);
            long j99 = ((~j74) & j75) ^ j88;
            long j100 = ((~j75) & j71) ^ j74;
            long j101 = j75 ^ ((~j71) & j66);
            j20 = j71 ^ ((~j66) & j88);
            long j102 = j78 ^ ((~j83) & j87);
            long j103 = j83 ^ ((~j87) & j86);
            long j104 = ((~j86) & j76) ^ j87;
            long j105 = j86 ^ ((~j76) & j78);
            long j106 = ((~j78) & j83) ^ j76;
            long j107 = j72 ^ ((~j81) & j70);
            long j108 = ((~j70) & j77) ^ j81;
            long j109 = j70 ^ ((~j77) & j80);
            j29 = j77 ^ ((~j80) & j72);
            j22 = j103;
            j13 = j96;
            j27 = j108;
            j26 = j107;
            j28 = j109;
            j15 = j98;
            j14 = j97;
            j23 = j104;
            j19 = j101;
            j25 = j106;
            j11 = j94;
            j18 = j100;
            j12 = j95;
            c11 = c14;
            c = c12;
            j30 = j80 ^ ((~j72) & j81);
            jArr = jArr;
            i10 = i12 + 1;
            j = j90 ^ f1109g[i12];
            j9 = j92;
            j10 = j93;
            j17 = j99;
            i3 = i11;
            j24 = j105;
            j21 = j102;
            c10 = c13;
            j3 = j91;
        }
        long[] jArr2 = jArr;
        jArr2[0] = j;
        jArr2[1] = j2;
        jArr2[c] = j3;
        jArr2[c10] = j9;
        jArr2[c11] = j10;
        jArr2[5] = j11;
        jArr2[6] = j12;
        jArr2[7] = j13;
        jArr2[8] = j14;
        jArr2[9] = j15;
        jArr2[10] = j16;
        jArr2[11] = j17;
        jArr2[12] = j18;
        jArr2[13] = j19;
        jArr2[14] = j20;
        jArr2[15] = j21;
        jArr2[16] = j22;
        jArr2[17] = j23;
        jArr2[18] = j24;
        jArr2[19] = j25;
        jArr2[20] = j26;
        jArr2[21] = j27;
        jArr2[22] = j28;
        jArr2[23] = j29;
        jArr2[i3] = j30;
    }

    public final void h(int i3, int i10) {
        if (i10 < 1 || i10 > 7) {
            throw new IllegalArgumentException("'bits' must be in the range 1 to 7");
        }
        int i11 = this.f1112d;
        if (i11 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f1114f) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        byte[] bArr = this.f1111b;
        bArr[i11 >>> 3] = (byte) (i3 & ((1 << i10) - 1));
        this.f1112d = i11 + i10;
    }

    public final void i(int i3) {
        if (i3 != 128 && i3 != 224 && i3 != 256 && i3 != 288 && i3 != 384 && i3 != 512) {
            throw new IllegalArgumentException("bitLength must be one of 128, 224, 256, 288, 384, or 512.");
        }
        int i10 = 1600 - (i3 << 1);
        if (i10 <= 0 || i10 >= 1600 || i10 % 64 != 0) {
            throw new IllegalStateException("invalid rate value");
        }
        this.c = i10;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f1110a;
            if (i11 >= jArr.length) {
                Arrays.fill(this.f1111b, (byte) 0);
                this.f1112d = 0;
                this.f1114f = false;
                this.f1113e = (1600 - i10) / 2;
                return;
            }
            jArr[i11] = 0;
            i11++;
        }
    }

    public final void j(int i3, long j, byte[] bArr) {
        boolean z10 = this.f1114f;
        long[] jArr = this.f1110a;
        byte[] bArr2 = this.f1111b;
        if (!z10) {
            int i10 = this.f1112d;
            int i11 = i10 >>> 3;
            bArr2[i11] = (byte) (bArr2[i11] | ((byte) (1 << (i10 & 7))));
            int i12 = i10 + 1;
            this.f1112d = i12;
            if (i12 == this.c) {
                f(0, bArr2);
            } else {
                int i13 = i12 >>> 6;
                int i14 = i12 & 63;
                int i15 = 0;
                for (int i16 = 0; i16 < i13; i16++) {
                    jArr[i16] = jArr[i16] ^ org.bouncycastle.util.d.r(i15, bArr2);
                    i15 += 8;
                }
                if (i14 > 0) {
                    jArr[i13] = (org.bouncycastle.util.d.r(i15, bArr2) & ((1 << i14) - 1)) ^ jArr[i13];
                }
            }
            int i17 = (this.c - 1) >>> 6;
            jArr[i17] = jArr[i17] ^ Long.MIN_VALUE;
            this.f1112d = 0;
            this.f1114f = true;
        }
        long j2 = 0;
        if (j % 8 != 0) {
            throw new IllegalStateException("outputLength not a multiple of 8");
        }
        while (j2 < j) {
            if (this.f1112d == 0) {
                g();
                int i18 = this.c >>> 6;
                int i19 = 0;
                for (int i20 = 0; i20 < i18; i20++) {
                    org.bouncycastle.util.d.t(i19, jArr[i20], bArr2);
                    i19 += 8;
                }
                this.f1112d = this.c;
            }
            int iMin = (int) Math.min(this.f1112d, j - j2);
            System.arraycopy(bArr2, (this.c - this.f1112d) / 8, bArr, ((int) (j2 / 8)) + i3, iMin / 8);
            this.f1112d -= iMin;
            j2 += (long) iMin;
        }
    }

    @Override // org.bouncycastle.crypto.d
    public final void reset() {
        i(this.f1113e);
    }

    @Override // org.bouncycastle.crypto.d
    public final void update(byte[] bArr, int i3, int i10) {
        int i11;
        int i12;
        int i13 = this.f1112d;
        if (i13 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f1114f) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        int i14 = i13 >>> 3;
        int i15 = this.c >>> 3;
        int i16 = i15 - i14;
        byte[] bArr2 = this.f1111b;
        if (i10 < i16) {
            System.arraycopy(bArr, i3, bArr2, i14, i10);
            i12 = this.f1112d + (i10 << 3);
        } else {
            if (i14 > 0) {
                System.arraycopy(bArr, i3, bArr2, i14, i16);
                f(0, bArr2);
            } else {
                i16 = 0;
            }
            while (true) {
                i11 = i10 - i16;
                if (i11 < i15) {
                    break;
                }
                f(i3 + i16, bArr);
                i16 += i15;
            }
            System.arraycopy(bArr, i3 + i16, bArr2, 0, i11);
            i12 = i11 << 3;
        }
        this.f1112d = i12;
    }
}
