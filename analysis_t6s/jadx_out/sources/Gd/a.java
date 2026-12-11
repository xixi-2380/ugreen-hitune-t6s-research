package Gd;

import D0.c;
import Dd.h;
import Id.A;
import java.util.Arrays;
import org.bouncycastle.util.d;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f2347a = new byte[4];

    public static void a(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int[] iArr5 = iArr;
        int i3 = 16;
        int i10 = 0;
        System.arraycopy(iArr5, iArr5.length - 16, iArr2, 0, 16);
        int i11 = 1;
        int length = iArr5.length >>> 1;
        int i12 = 16;
        int i13 = 0;
        int i14 = 0;
        while (i12 > 0) {
            for (int length2 = iArr3.length - i11; length2 >= 0; length2--) {
                iArr3[length2] = iArr2[length2] ^ iArr5[i13 + length2];
            }
            int i15 = Fd.a.f2086a;
            if (iArr3.length != i3) {
                throw new IllegalArgumentException();
            }
            if (iArr2.length != i3) {
                throw new IllegalArgumentException();
            }
            int iRotateLeft = iArr3[i10];
            int i16 = iArr3[i11];
            int i17 = iArr3[2];
            int iRotateLeft2 = iArr3[3];
            int i18 = iArr3[4];
            int i19 = iArr3[5];
            int i20 = iArr3[6];
            int i21 = i11;
            int i22 = 7;
            int i23 = iArr3[7];
            int i24 = iArr3[8];
            int i25 = 9;
            int i26 = iArr3[9];
            int iRotateLeft3 = iArr3[10];
            int i27 = iArr3[11];
            int i28 = iArr3[12];
            int i29 = 13;
            int iRotateLeft4 = iArr3[13];
            int iRotateLeft5 = iArr3[14];
            int iRotateLeft6 = iArr3[15];
            int i30 = 8;
            while (i30 > 0) {
                int iRotateLeft7 = i18 ^ Integer.rotateLeft(iRotateLeft + i28, i22);
                int i31 = i10;
                int iRotateLeft8 = i24 ^ Integer.rotateLeft(iRotateLeft7 + iRotateLeft, i25);
                int iRotateLeft9 = i28 ^ Integer.rotateLeft(iRotateLeft8 + iRotateLeft7, i29);
                int iRotateLeft10 = iRotateLeft ^ Integer.rotateLeft(iRotateLeft9 + iRotateLeft8, 18);
                int iRotateLeft11 = i26 ^ Integer.rotateLeft(i19 + i16, 7);
                int iRotateLeft12 = iRotateLeft4 ^ Integer.rotateLeft(iRotateLeft11 + i19, 9);
                int iRotateLeft13 = i16 ^ Integer.rotateLeft(iRotateLeft12 + iRotateLeft11, 13);
                int iRotateLeft14 = i19 ^ Integer.rotateLeft(iRotateLeft13 + iRotateLeft12, 18);
                int iRotateLeft15 = iRotateLeft5 ^ Integer.rotateLeft(iRotateLeft3 + i20, 7);
                int iRotateLeft16 = i17 ^ Integer.rotateLeft(iRotateLeft15 + iRotateLeft3, 9);
                int iRotateLeft17 = i20 ^ Integer.rotateLeft(iRotateLeft16 + iRotateLeft15, 13);
                int iRotateLeft18 = iRotateLeft3 ^ Integer.rotateLeft(iRotateLeft17 + iRotateLeft16, 18);
                int iRotateLeft19 = iRotateLeft2 ^ Integer.rotateLeft(iRotateLeft6 + i27, 7);
                int iRotateLeft20 = i23 ^ Integer.rotateLeft(iRotateLeft19 + iRotateLeft6, 9);
                int iRotateLeft21 = i27 ^ Integer.rotateLeft(iRotateLeft20 + iRotateLeft19, 13);
                int iRotateLeft22 = iRotateLeft6 ^ Integer.rotateLeft(iRotateLeft21 + iRotateLeft20, 18);
                int iRotateLeft23 = iRotateLeft13 ^ Integer.rotateLeft(iRotateLeft10 + iRotateLeft19, 7);
                int iRotateLeft24 = iRotateLeft16 ^ Integer.rotateLeft(iRotateLeft23 + iRotateLeft10, 9);
                iRotateLeft2 = iRotateLeft19 ^ Integer.rotateLeft(iRotateLeft24 + iRotateLeft23, 13);
                iRotateLeft = iRotateLeft10 ^ Integer.rotateLeft(iRotateLeft2 + iRotateLeft24, 18);
                int iRotateLeft25 = Integer.rotateLeft(iRotateLeft14 + iRotateLeft7, 7) ^ iRotateLeft17;
                int iRotateLeft26 = Integer.rotateLeft(iRotateLeft25 + iRotateLeft14, 9) ^ iRotateLeft20;
                int iRotateLeft27 = iRotateLeft7 ^ Integer.rotateLeft(iRotateLeft26 + iRotateLeft25, 13);
                int iRotateLeft28 = iRotateLeft14 ^ Integer.rotateLeft(iRotateLeft27 + iRotateLeft26, 18);
                int iRotateLeft29 = iRotateLeft21 ^ Integer.rotateLeft(iRotateLeft18 + iRotateLeft11, 7);
                int iRotateLeft30 = iRotateLeft8 ^ Integer.rotateLeft(iRotateLeft29 + iRotateLeft18, 9);
                int iRotateLeft31 = Integer.rotateLeft(iRotateLeft30 + iRotateLeft29, 13) ^ iRotateLeft11;
                iRotateLeft3 = iRotateLeft18 ^ Integer.rotateLeft(iRotateLeft31 + iRotateLeft30, 18);
                int iRotateLeft32 = Integer.rotateLeft(iRotateLeft22 + iRotateLeft15, 7) ^ iRotateLeft9;
                iRotateLeft4 = iRotateLeft12 ^ Integer.rotateLeft(iRotateLeft32 + iRotateLeft22, 9);
                iRotateLeft5 = iRotateLeft15 ^ Integer.rotateLeft(iRotateLeft4 + iRotateLeft32, 13);
                iRotateLeft6 = iRotateLeft22 ^ Integer.rotateLeft(iRotateLeft5 + iRotateLeft4, 18);
                i30 -= 2;
                i24 = iRotateLeft30;
                i18 = iRotateLeft27;
                i19 = iRotateLeft28;
                i27 = iRotateLeft29;
                i20 = iRotateLeft25;
                i16 = iRotateLeft23;
                i17 = iRotateLeft24;
                i25 = 9;
                i29 = 13;
                i23 = iRotateLeft26;
                i26 = iRotateLeft31;
                i28 = iRotateLeft32;
                i10 = i31;
                i22 = 7;
            }
            int i32 = i10;
            iArr2[i32] = iRotateLeft + iArr3[i32];
            iArr2[i21] = i16 + iArr3[i21];
            iArr2[2] = i17 + iArr3[2];
            iArr2[3] = iRotateLeft2 + iArr3[3];
            iArr2[4] = i18 + iArr3[4];
            iArr2[5] = i19 + iArr3[5];
            iArr2[6] = i20 + iArr3[6];
            iArr2[7] = i23 + iArr3[7];
            iArr2[8] = i24 + iArr3[8];
            iArr2[9] = i26 + iArr3[9];
            iArr2[10] = iRotateLeft3 + iArr3[10];
            iArr2[11] = i27 + iArr3[11];
            iArr2[12] = i28 + iArr3[12];
            iArr2[13] = iRotateLeft4 + iArr3[13];
            iArr2[14] = iRotateLeft5 + iArr3[14];
            iArr2[15] = iRotateLeft6 + iArr3[15];
            System.arraycopy(iArr2, i32, iArr4, i14, 16);
            i14 = (length + i13) - i14;
            i13 += 16;
            i12--;
            iArr5 = iArr;
            i10 = i32;
            i11 = i21;
            i3 = 16;
        }
    }

    public static void b(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            if (iArr2 != null) {
                Arrays.fill(iArr2, 0);
            }
        }
    }

    public static void c(long[] jArr, int i3, int i10, int i11, int i12) {
        i(jArr, i3, i10, i12, 32);
        i(jArr, i11, i12, i10, 24);
        i(jArr, i3, i10, i12, 16);
        i(jArr, i11, i12, i10, 63);
    }

    public static byte[] d(char[] cArr) {
        if (cArr == null || cArr.length <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[(cArr.length + 1) * 2];
        for (int i3 = 0; i3 != cArr.length; i3++) {
            int i10 = i3 * 2;
            char c = cArr[i3];
            bArr[i10] = (byte) (c >>> '\b');
            bArr[i10 + 1] = (byte) c;
        }
        return bArr;
    }

    public static void e(int i3, int i10, int[] iArr) {
        int i11 = 16384;
        int i12 = 16384 >>> i10;
        int i13 = 1 << i10;
        int i14 = i12 - 1;
        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(16384) - i10;
        int[] iArr2 = new int[16];
        int[] iArr3 = new int[16];
        int i15 = 256;
        int[] iArr4 = new int[256];
        int[] iArr5 = new int[256];
        int[][] iArr6 = new int[i13][];
        try {
            System.arraycopy(iArr, i3, iArr5, 0, 256);
            int i16 = 0;
            while (i16 < i13) {
                int[] iArr7 = new int[i12 * 256];
                iArr6[i16] = iArr7;
                int i17 = iNumberOfTrailingZeros;
                int i18 = 0;
                int i19 = 0;
                while (i18 < i12) {
                    System.arraycopy(iArr5, 0, iArr7, i19, i15);
                    a(iArr5, iArr2, iArr3, iArr4);
                    System.arraycopy(iArr4, 0, iArr7, i19 + 256, 256);
                    i19 += 512;
                    a(iArr4, iArr2, iArr3, iArr5);
                    i18 += 2;
                    i15 = 256;
                }
                i16++;
                iNumberOfTrailingZeros = i17;
                i11 = 16384;
                i15 = 256;
            }
            int i20 = iNumberOfTrailingZeros;
            int i21 = i11;
            for (int i22 = 0; i22 < i21; i22++) {
                int i23 = iArr5[240] & 16383;
                System.arraycopy(iArr6[i23 >>> i20], (i23 & i14) * 256, iArr4, 0, 256);
                for (int i24 = 255; i24 >= 0; i24--) {
                    iArr4[i24] = iArr4[i24] ^ iArr5[i24];
                }
                a(iArr4, iArr2, iArr3, iArr5);
            }
            System.arraycopy(iArr5, 0, iArr, i3, 256);
            b(iArr6);
            b(new int[][]{iArr5, iArr2, iArr3, iArr4});
        } catch (Throwable th) {
            b(iArr6);
            b(new int[][]{iArr5, iArr2, iArr3, iArr4});
            throw th;
        }
    }

    public static byte[] f(int i3, byte[] bArr, byte[] bArr2) {
        int i10;
        Hd.a aVar = new Hd.a(new h());
        int i11 = aVar.f2540b;
        byte[] bArr3 = new byte[i11];
        int i12 = (i3 * 8) / 8;
        int i13 = ((i12 + i11) - 1) / i11;
        byte[] bArr4 = new byte[4];
        byte[] bArr5 = new byte[i13 * i11];
        aVar.b(new A(bArr));
        int i14 = 0;
        for (int i15 = 1; i15 <= i13; i15++) {
            while (true) {
                byte b10 = (byte) (bArr4[i10] + 1);
                bArr4[i10] = b10;
                i10 = b10 == 0 ? i10 - 1 : 3;
            }
            aVar.c(bArr2, bArr2.length);
            aVar.c(bArr4, 4);
            aVar.a(bArr3);
            System.arraycopy(bArr3, 0, bArr5, i14, i11);
            i14 += i11;
        }
        byte[] bArr6 = new byte[i12];
        System.arraycopy(bArr5, 0, bArr6, 0, i12);
        return bArr6;
    }

    public static void g(byte[] bArr, Dd.a aVar, byte[] bArr2) {
        if (bArr2 == null) {
            aVar.update(f2347a, 0, 4);
            return;
        }
        d.o(bArr2.length, 0, bArr);
        aVar.update(bArr, 0, 4);
        aVar.update(bArr2, 0, bArr2.length);
    }

    public static void h(int i3, byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[4];
        d.o(i3, 0, bArr3);
        if (i3 <= 64) {
            Dd.a aVar = new Dd.a(i3 * 8);
            aVar.update(bArr3, 0, 4);
            aVar.update(bArr, 0, bArr.length);
            aVar.d(0, bArr2);
            return;
        }
        Dd.a aVar2 = new Dd.a(512);
        byte[] bArr4 = new byte[64];
        aVar2.update(bArr3, 0, 4);
        aVar2.update(bArr, 0, bArr.length);
        aVar2.d(0, bArr4);
        System.arraycopy(bArr4, 0, bArr2, 0, 32);
        int i10 = 2;
        int i11 = ((i3 + 31) / 32) - 2;
        int i12 = 32;
        while (i10 <= i11) {
            aVar2.update(bArr4, 0, 64);
            aVar2.d(0, bArr4);
            System.arraycopy(bArr4, 0, bArr2, i12, 32);
            i10++;
            i12 += 32;
        }
        Dd.a aVar3 = new Dd.a((i3 - (i11 * 32)) * 8);
        aVar3.update(bArr4, 0, 64);
        aVar3.d(i12, bArr2);
    }

    public static void i(long[] jArr, int i3, int i10, int i11, int i12) {
        long j = jArr[i3];
        long j2 = jArr[i10];
        long j3 = jArr[i11];
        long jC = c.c((j & 4294967295L) * 2, 4294967295L & j2, j2, j);
        long jRotateRight = Long.rotateRight(j3 ^ jC, i12);
        jArr[i3] = jC;
        jArr[i11] = jRotateRight;
    }
}
