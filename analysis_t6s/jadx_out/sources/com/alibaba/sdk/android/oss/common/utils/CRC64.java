package com.alibaba.sdk.android.oss.common.utils;

import java.lang.reflect.Array;
import java.util.zip.Checksum;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CRC64 implements Checksum {
    private static final int GF2_DIM = 64;
    private static final long POLY = -3932672073523589310L;
    private static final long[][] table = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 8, 256);
    private long value = 0;

    static {
        for (int i3 = 0; i3 < 256; i3++) {
            long j = i3;
            for (int i10 = 0; i10 < 8; i10++) {
                j = (j & 1) == 1 ? (j >>> 1) ^ POLY : j >>> 1;
            }
            table[0][i3] = j;
        }
        for (int i11 = 0; i11 < 256; i11++) {
            long j2 = table[0][i11];
            for (int i12 = 1; i12 < 8; i12++) {
                long[][] jArr = table;
                j2 = (j2 >>> 8) ^ jArr[0][(int) (255 & j2)];
                jArr[i12][i11] = j2;
            }
        }
    }

    public static long combine(long j, long j2, long j3) {
        if (j3 == 0) {
            return j;
        }
        long[] jArr = new long[64];
        long[] jArr2 = new long[64];
        jArr2[0] = -3932672073523589310L;
        long j9 = 1;
        for (int i3 = 1; i3 < 64; i3++) {
            jArr2[i3] = j9;
            j9 <<= 1;
        }
        gf2MatrixSquare(jArr, jArr2);
        gf2MatrixSquare(jArr2, jArr);
        long j10 = j3;
        do {
            gf2MatrixSquare(jArr, jArr2);
            if ((j10 & 1) == 1) {
                j = gf2MatrixTimes(jArr, j);
            }
            long j11 = j10 >>> 1;
            if (j11 == 0) {
                break;
            }
            gf2MatrixSquare(jArr2, jArr);
            if ((j11 & 1) == 1) {
                j = gf2MatrixTimes(jArr2, j);
            }
            j10 >>>= 2;
        } while (j10 != 0);
        return j ^ j2;
    }

    private static void gf2MatrixSquare(long[] jArr, long[] jArr2) {
        for (int i3 = 0; i3 < 64; i3++) {
            jArr[i3] = gf2MatrixTimes(jArr2, jArr2[i3]);
        }
    }

    private static long gf2MatrixTimes(long[] jArr, long j) {
        int i3 = 0;
        long j2 = 0;
        while (j != 0) {
            if ((j & 1) == 1) {
                j2 ^= jArr[i3];
            }
            j >>>= 1;
            i3++;
        }
        return j2;
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        return this.value;
    }

    @Override // java.util.zip.Checksum
    public void reset() {
        this.value = 0L;
    }

    @Override // java.util.zip.Checksum
    public void update(int i3) {
        update(new byte[]{(byte) (i3 & 255)}, 1);
    }

    public void update(byte[] bArr, int i3) {
        update(bArr, 0, i3);
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] bArr, int i3, int i10) {
        this.value = ~this.value;
        int i11 = i3;
        int i12 = i10;
        while (i12 >= 8) {
            long[][] jArr = table;
            long[] jArr2 = jArr[7];
            long j = this.value;
            this.value = ((((((jArr[6][(int) (((long) (bArr[i11 + 1] & 255)) ^ ((j >>> 8) & 255))] ^ jArr2[(int) ((j & 255) ^ ((long) (bArr[i11] & 255)))]) ^ jArr[5][(int) (((j >>> 16) & 255) ^ ((long) (bArr[i11 + 2] & 255)))]) ^ jArr[4][(int) (((j >>> 24) & 255) ^ ((long) (bArr[i11 + 3] & 255)))]) ^ jArr[3][(int) (((j >>> 32) & 255) ^ ((long) (bArr[i11 + 4] & 255)))]) ^ jArr[2][(int) (((j >>> 40) & 255) ^ ((long) (bArr[i11 + 5] & 255)))]) ^ jArr[1][(int) ((255 & (j >>> 48)) ^ ((long) (bArr[i11 + 6] & 255)))]) ^ jArr[0][(int) ((j >>> 56) ^ ((long) (bArr[i11 + 7] & 255)))];
            i11 += 8;
            i12 -= 8;
        }
        while (i12 > 0) {
            long[] jArr3 = table[0];
            long j2 = this.value;
            this.value = (j2 >>> 8) ^ jArr3[(int) ((((long) bArr[i11]) ^ j2) & 255)];
            i11++;
            i12--;
        }
        this.value = ~this.value;
    }
}
