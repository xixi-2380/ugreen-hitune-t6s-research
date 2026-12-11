package com.baidu.bbalbscesium.c.a;

import androidx.compose.foundation.text.o;
import com.realsil.sdk.dfu.DfuException;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.lang.reflect.Array;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int[] f15813g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int[] f15814h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f15815i = new byte[256];
    private static final byte[] j = new byte[256];
    private static final int[] k = new int[256];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f15816l = new int[256];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f15817m = new int[256];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f15818n = new int[256];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f15819o = new int[256];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f15820p = new int[256];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f15821q = new int[256];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f15822r = new int[256];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[] f15823s = new int[256];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int[] f15824t = new int[256];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int[] f15825u = new int[256];

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int[] f15826v = new int[256];
    private static final byte[] w = new byte[30];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15827b = false;
    private boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object[] f15828d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f15829e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15830f = 0;

    static {
        int[] iArr = new int[256];
        f15813g = iArr;
        f15814h = new int[256];
        byte b10 = 0;
        byte b11 = 1;
        iArr[0] = 1;
        for (int i3 = 1; i3 < 256; i3++) {
            int[] iArr2 = f15813g;
            int i10 = iArr2[i3 - 1];
            int i11 = i10 ^ (i10 << 1);
            if ((i11 & 256) != 0) {
                i11 ^= DfuException.ERROR_DFU_ROLE_SWAP_FAILED;
            }
            iArr2[i3] = i11;
        }
        for (int i12 = 1; i12 < 255; i12++) {
            f15814h[f15813g[i12]] = i12;
        }
        byte[][] bArr = {new byte[]{1, 1, 1, 1, 1, 0, 0, 0}, new byte[]{0, 1, 1, 1, 1, 1, 0, 0}, new byte[]{0, 0, 1, 1, 1, 1, 1, 0}, new byte[]{0, 0, 0, 1, 1, 1, 1, 1}, new byte[]{1, 0, 0, 0, 1, 1, 1, 1}, new byte[]{1, 1, 0, 0, 0, 1, 1, 1}, new byte[]{1, 1, 1, 0, 0, 0, 1, 1}, new byte[]{1, 1, 1, 1, 0, 0, 0, 1}};
        byte[] bArr2 = {0, 1, 1, 0, 0, 0, 1, 1};
        int i13 = 2;
        Class cls = Byte.TYPE;
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) cls, 256, 8);
        bArr3[1][7] = 1;
        for (int i14 = 2; i14 < 256; i14++) {
            int i15 = f15813g[255 - f15814h[i14]];
            int i16 = b10;
            while (i16 < 8) {
                bArr3[i14][i16] = (byte) ((i15 >>> (7 - i16)) & 1);
                i16++;
                b10 = b10;
            }
        }
        byte b12 = b10;
        int[] iArr3 = new int[2];
        iArr3[1] = 8;
        iArr3[b12] = 256;
        byte[][] bArr4 = (byte[][]) Array.newInstance((Class<?>) cls, iArr3);
        for (int i17 = b12; i17 < 256; i17++) {
            for (int i18 = b12; i18 < 8; i18++) {
                bArr4[i17][i18] = bArr2[i18];
                int i19 = b12;
                while (i19 < 8) {
                    byte[] bArr5 = bArr4[i17];
                    bArr5[i18] = (byte) (bArr5[i18] ^ (bArr[i18][i19] * bArr3[i17][i19]));
                    i19++;
                    b11 = b11;
                }
            }
        }
        byte b13 = b11;
        for (int i20 = b12; i20 < 256; i20++) {
            f15815i[i20] = (byte) (bArr4[i20][b12] << 7);
            for (int i21 = b13; i21 < 8; i21++) {
                byte[] bArr6 = f15815i;
                bArr6[i20] = (byte) (bArr6[i20] ^ (bArr4[i20][i21] << (7 - i21)));
            }
            j[f15815i[i20] & 255] = (byte) i20;
        }
        byte[][] bArr7 = {new byte[]{2, 1, 1, 3}, new byte[]{3, 2, 1, 1}, new byte[]{1, 3, 2, 1}, new byte[]{1, 1, 3, 2}};
        int[] iArr4 = new int[2];
        iArr4[b13] = 8;
        iArr4[b12] = 4;
        byte[][] bArr8 = (byte[][]) Array.newInstance((Class<?>) cls, iArr4);
        for (int i22 = b12; i22 < 4; i22++) {
            for (int i23 = b12; i23 < 4; i23++) {
                bArr8[i22][i23] = bArr7[i22][i23];
            }
            bArr8[i22][i22 + 4] = b13;
        }
        int[] iArr5 = new int[2];
        iArr5[b13] = 4;
        iArr5[b12] = 4;
        byte[][] bArr9 = (byte[][]) Array.newInstance((Class<?>) cls, iArr5);
        int i24 = b12;
        while (i24 < 4) {
            byte b14 = bArr8[i24][i24];
            if (b14 == 0) {
                int i25 = i24 + 1;
                while (bArr8[i25][i24] == 0 && i25 < 4) {
                    i25++;
                }
                if (i25 == 4) {
                    throw new RuntimeException("G matrix is not invertible");
                }
                for (int i26 = b12; i26 < 8; i26++) {
                    byte[] bArr10 = bArr8[i24];
                    byte b15 = bArr10[i26];
                    byte[] bArr11 = bArr8[i25];
                    bArr10[i26] = bArr11[i26];
                    bArr11[i26] = b15;
                }
                b14 = bArr8[i24][i24];
            }
            int i27 = b12;
            while (i27 < 8) {
                byte[] bArr12 = bArr8[i24];
                byte b16 = bArr12[i27];
                if (b16 != 0) {
                    int[] iArr6 = f15813g;
                    int[] iArr7 = f15814h;
                    bArr12[i27] = (byte) iArr6[((iArr7[b16 & 255] + 255) - iArr7[b14 & 255]) % 255];
                }
                i27++;
                i13 = i13;
            }
            int i28 = i13;
            for (int i29 = b12; i29 < 4; i29++) {
                if (i24 != i29) {
                    for (int i30 = i24 + 1; i30 < 8; i30++) {
                        byte[] bArr13 = bArr8[i29];
                        bArr13[i30] = (byte) (bArr13[i30] ^ a(bArr8[i24][i30], bArr13[i24]));
                    }
                    bArr8[i29][i24] = b12;
                }
            }
            i24++;
            i13 = i28;
        }
        int i31 = i13;
        for (int i32 = b12; i32 < 4; i32++) {
            for (int i33 = b12; i33 < 4; i33++) {
                bArr9[i32][i33] = bArr8[i32][i33 + 4];
            }
        }
        for (int i34 = b12; i34 < 256; i34++) {
            byte b17 = f15815i[i34];
            k[i34] = a(b17, bArr7[b12]);
            f15816l[i34] = a(b17, bArr7[b13]);
            f15817m[i34] = a(b17, bArr7[i31]);
            f15818n[i34] = a(b17, bArr7[3]);
            byte b18 = j[i34];
            f15819o[i34] = a(b18, bArr9[b12]);
            f15820p[i34] = a(b18, bArr9[b13]);
            f15821q[i34] = a(b18, bArr9[i31]);
            f15822r[i34] = a(b18, bArr9[3]);
            f15823s[i34] = a(i34, bArr9[b12]);
            f15824t[i34] = a(i34, bArr9[b13]);
            f15825u[i34] = a(i34, bArr9[i31]);
            f15826v[i34] = a(i34, bArr9[3]);
        }
        w[b12] = b13;
        int iA = b13;
        for (int i35 = iA; i35 < 30; i35++) {
            iA = a(i31, iA);
            w[i35] = (byte) iA;
        }
        f15814h = null;
        f15813g = null;
    }

    private static int b(int i3) {
        return (i3 >> 2) + 6;
    }

    public int a() {
        return 16;
    }

    private static final int a(int i3, int i10) {
        if (i3 == 0 || i10 == 0) {
            return 0;
        }
        int[] iArr = f15813g;
        int[] iArr2 = f15814h;
        return iArr[(iArr2[i3 & 255] + iArr2[i10 & 255]) % 255];
    }

    public void b(byte[] bArr, int i3, byte[] bArr2, int i10) {
        int i11;
        int i12 = ((bArr[i3 + 1] & 255) << 16) | (bArr[i3] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i3 + 2] & 255) << 8) | (bArr[i3 + 3] & 255);
        int[] iArr = this.f15829e;
        int i13 = i12 ^ iArr[4];
        int i14 = ((((bArr[i3 + 4] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i3 + 5] & 255) << 16)) | ((bArr[i3 + 6] & 255) << 8)) | (bArr[i3 + 7] & 255)) ^ iArr[5];
        int i15 = (((((bArr[i3 + 9] & 255) << 16) | (bArr[i3 + 8] << BinaryMemcacheOpcodes.FLUSHQ)) | ((bArr[i3 + 10] & 255) << 8)) | (bArr[i3 + 11] & 255)) ^ iArr[6];
        int i16 = (((((bArr[i3 + 13] & 255) << 16) | (bArr[i3 + 12] << BinaryMemcacheOpcodes.FLUSHQ)) | ((bArr[i3 + 14] & 255) << 8)) | (bArr[i3 + 15] & 255)) ^ iArr[7];
        if (this.f15827b) {
            int[] iArr2 = f15819o;
            int i17 = iArr2[i13 >>> 24];
            int[] iArr3 = f15820p;
            int i18 = i17 ^ iArr3[(i16 >>> 16) & 255];
            int[] iArr4 = f15821q;
            int i19 = i18 ^ iArr4[(i15 >>> 8) & 255];
            int[] iArr5 = f15822r;
            int i20 = (i19 ^ iArr5[i14 & 255]) ^ iArr[8];
            int i21 = (((iArr3[(i13 >>> 16) & 255] ^ iArr2[i14 >>> 24]) ^ iArr4[(i16 >>> 8) & 255]) ^ iArr5[i15 & 255]) ^ iArr[9];
            int i22 = (((iArr3[(i14 >>> 16) & 255] ^ iArr2[i15 >>> 24]) ^ iArr4[(i13 >>> 8) & 255]) ^ iArr5[i16 & 255]) ^ iArr[10];
            int i23 = (iArr5[i13 & 255] ^ (iArr4[(i14 >>> 8) & 255] ^ (iArr3[(i15 >>> 16) & 255] ^ iArr2[i16 >>> 24]))) ^ iArr[11];
            int i24 = (((iArr2[i20 >>> 24] ^ iArr3[(i23 >>> 16) & 255]) ^ iArr4[(i22 >>> 8) & 255]) ^ iArr5[i21 & 255]) ^ iArr[12];
            int i25 = (((iArr2[i21 >>> 24] ^ iArr3[(i20 >>> 16) & 255]) ^ iArr4[(i23 >>> 8) & 255]) ^ iArr5[i22 & 255]) ^ iArr[13];
            int i26 = (((iArr2[i22 >>> 24] ^ iArr3[(i21 >>> 16) & 255]) ^ iArr4[(i20 >>> 8) & 255]) ^ iArr5[i23 & 255]) ^ iArr[14];
            int i27 = (((iArr2[i23 >>> 24] ^ iArr3[(i22 >>> 16) & 255]) ^ iArr4[(i21 >>> 8) & 255]) ^ iArr5[i20 & 255]) ^ iArr[15];
            if (this.c) {
                int i28 = (((iArr2[i24 >>> 24] ^ iArr3[(i27 >>> 16) & 255]) ^ iArr4[(i26 >>> 8) & 255]) ^ iArr5[i25 & 255]) ^ iArr[16];
                int i29 = (((iArr2[i25 >>> 24] ^ iArr3[(i24 >>> 16) & 255]) ^ iArr4[(i27 >>> 8) & 255]) ^ iArr5[i26 & 255]) ^ iArr[17];
                int i30 = (((iArr2[i26 >>> 24] ^ iArr3[(i25 >>> 16) & 255]) ^ iArr4[(i24 >>> 8) & 255]) ^ iArr5[i27 & 255]) ^ iArr[18];
                int i31 = (((iArr2[i27 >>> 24] ^ iArr3[(i26 >>> 16) & 255]) ^ iArr4[(i25 >>> 8) & 255]) ^ iArr5[i24 & 255]) ^ iArr[19];
                int i32 = (((iArr2[i28 >>> 24] ^ iArr3[(i31 >>> 16) & 255]) ^ iArr4[(i30 >>> 8) & 255]) ^ iArr5[i29 & 255]) ^ iArr[20];
                int i33 = (((iArr2[i29 >>> 24] ^ iArr3[(i28 >>> 16) & 255]) ^ iArr4[(i31 >>> 8) & 255]) ^ iArr5[i30 & 255]) ^ iArr[21];
                int i34 = (((iArr2[i30 >>> 24] ^ iArr3[(i29 >>> 16) & 255]) ^ iArr4[(i28 >>> 8) & 255]) ^ iArr5[i31 & 255]) ^ iArr[22];
                i16 = (((iArr2[i31 >>> 24] ^ iArr3[(i30 >>> 16) & 255]) ^ iArr4[(i29 >>> 8) & 255]) ^ iArr5[i28 & 255]) ^ iArr[23];
                i13 = i32;
                i14 = i33;
                i15 = i34;
                i11 = 24;
            } else {
                i16 = i27;
                i13 = i24;
                i14 = i25;
                i15 = i26;
                i11 = 16;
            }
        } else {
            i11 = 8;
        }
        int[] iArr6 = f15819o;
        int i35 = iArr6[i13 >>> 24];
        int[] iArr7 = f15820p;
        int i36 = i35 ^ iArr7[(i16 >>> 16) & 255];
        int[] iArr8 = f15821q;
        int i37 = i36 ^ iArr8[(i15 >>> 8) & 255];
        int[] iArr9 = f15822r;
        int i38 = (i37 ^ iArr9[i14 & 255]) ^ iArr[i11];
        int i39 = (((iArr7[(i13 >>> 16) & 255] ^ iArr6[i14 >>> 24]) ^ iArr8[(i16 >>> 8) & 255]) ^ iArr9[i15 & 255]) ^ iArr[i11 + 1];
        int i40 = (((iArr7[(i14 >>> 16) & 255] ^ iArr6[i15 >>> 24]) ^ iArr8[(i13 >>> 8) & 255]) ^ iArr9[i16 & 255]) ^ iArr[i11 + 2];
        int i41 = (iArr9[i13 & 255] ^ (iArr8[(i14 >>> 8) & 255] ^ (iArr7[(i15 >>> 16) & 255] ^ iArr6[i16 >>> 24]))) ^ iArr[i11 + 3];
        int i42 = iArr[i11 + 4] ^ (((iArr6[i38 >>> 24] ^ iArr7[(i41 >>> 16) & 255]) ^ iArr8[(i40 >>> 8) & 255]) ^ iArr9[i39 & 255]);
        int i43 = (((iArr6[i39 >>> 24] ^ iArr7[(i38 >>> 16) & 255]) ^ iArr8[(i41 >>> 8) & 255]) ^ iArr9[i40 & 255]) ^ iArr[i11 + 5];
        int i44 = (((iArr6[i40 >>> 24] ^ iArr7[(i39 >>> 16) & 255]) ^ iArr8[(i38 >>> 8) & 255]) ^ iArr9[i41 & 255]) ^ iArr[i11 + 6];
        int i45 = (((iArr6[i41 >>> 24] ^ iArr7[(i40 >>> 16) & 255]) ^ iArr8[(i39 >>> 8) & 255]) ^ iArr9[i38 & 255]) ^ iArr[i11 + 7];
        int i46 = iArr[i11 + 8] ^ (((iArr6[i42 >>> 24] ^ iArr7[(i45 >>> 16) & 255]) ^ iArr8[(i44 >>> 8) & 255]) ^ iArr9[i43 & 255]);
        int i47 = (((iArr6[i43 >>> 24] ^ iArr7[(i42 >>> 16) & 255]) ^ iArr8[(i45 >>> 8) & 255]) ^ iArr9[i44 & 255]) ^ iArr[i11 + 9];
        int i48 = (((iArr6[i44 >>> 24] ^ iArr7[(i43 >>> 16) & 255]) ^ iArr8[(i42 >>> 8) & 255]) ^ iArr9[i45 & 255]) ^ iArr[i11 + 10];
        int i49 = (((iArr6[i45 >>> 24] ^ iArr7[(i44 >>> 16) & 255]) ^ iArr8[(i43 >>> 8) & 255]) ^ iArr9[i42 & 255]) ^ iArr[i11 + 11];
        int i50 = iArr[i11 + 12] ^ (((iArr6[i46 >>> 24] ^ iArr7[(i49 >>> 16) & 255]) ^ iArr8[(i48 >>> 8) & 255]) ^ iArr9[i47 & 255]);
        int i51 = (((iArr6[i47 >>> 24] ^ iArr7[(i46 >>> 16) & 255]) ^ iArr8[(i49 >>> 8) & 255]) ^ iArr9[i48 & 255]) ^ iArr[i11 + 13];
        int i52 = (((iArr6[i48 >>> 24] ^ iArr7[(i47 >>> 16) & 255]) ^ iArr8[(i46 >>> 8) & 255]) ^ iArr9[i49 & 255]) ^ iArr[i11 + 14];
        int i53 = (((iArr6[i49 >>> 24] ^ iArr7[(i48 >>> 16) & 255]) ^ iArr8[(i47 >>> 8) & 255]) ^ iArr9[i46 & 255]) ^ iArr[i11 + 15];
        int i54 = iArr[i11 + 16] ^ (((iArr6[i50 >>> 24] ^ iArr7[(i53 >>> 16) & 255]) ^ iArr8[(i52 >>> 8) & 255]) ^ iArr9[i51 & 255]);
        int i55 = (((iArr6[i51 >>> 24] ^ iArr7[(i50 >>> 16) & 255]) ^ iArr8[(i53 >>> 8) & 255]) ^ iArr9[i52 & 255]) ^ iArr[i11 + 17];
        int i56 = (((iArr6[i52 >>> 24] ^ iArr7[(i51 >>> 16) & 255]) ^ iArr8[(i50 >>> 8) & 255]) ^ iArr9[i53 & 255]) ^ iArr[i11 + 18];
        int i57 = (((iArr6[i53 >>> 24] ^ iArr7[(i52 >>> 16) & 255]) ^ iArr8[(i51 >>> 8) & 255]) ^ iArr9[i50 & 255]) ^ iArr[i11 + 19];
        int i58 = iArr[i11 + 20] ^ (((iArr6[i54 >>> 24] ^ iArr7[(i57 >>> 16) & 255]) ^ iArr8[(i56 >>> 8) & 255]) ^ iArr9[i55 & 255]);
        int i59 = (((iArr6[i55 >>> 24] ^ iArr7[(i54 >>> 16) & 255]) ^ iArr8[(i57 >>> 8) & 255]) ^ iArr9[i56 & 255]) ^ iArr[i11 + 21];
        int i60 = (((iArr6[i56 >>> 24] ^ iArr7[(i55 >>> 16) & 255]) ^ iArr8[(i54 >>> 8) & 255]) ^ iArr9[i57 & 255]) ^ iArr[i11 + 22];
        int i61 = (((iArr6[i57 >>> 24] ^ iArr7[(i56 >>> 16) & 255]) ^ iArr8[(i55 >>> 8) & 255]) ^ iArr9[i54 & 255]) ^ iArr[i11 + 23];
        int i62 = iArr[i11 + 24] ^ (((iArr6[i58 >>> 24] ^ iArr7[(i61 >>> 16) & 255]) ^ iArr8[(i60 >>> 8) & 255]) ^ iArr9[i59 & 255]);
        int i63 = (((iArr6[i59 >>> 24] ^ iArr7[(i58 >>> 16) & 255]) ^ iArr8[(i61 >>> 8) & 255]) ^ iArr9[i60 & 255]) ^ iArr[i11 + 25];
        int i64 = (((iArr6[i60 >>> 24] ^ iArr7[(i59 >>> 16) & 255]) ^ iArr8[(i58 >>> 8) & 255]) ^ iArr9[i61 & 255]) ^ iArr[i11 + 26];
        int i65 = (((iArr6[i61 >>> 24] ^ iArr7[(i60 >>> 16) & 255]) ^ iArr8[(i59 >>> 8) & 255]) ^ iArr9[i58 & 255]) ^ iArr[i11 + 27];
        int i66 = iArr[i11 + 28] ^ (((iArr6[i62 >>> 24] ^ iArr7[(i65 >>> 16) & 255]) ^ iArr8[(i64 >>> 8) & 255]) ^ iArr9[i63 & 255]);
        int i67 = (((iArr6[i63 >>> 24] ^ iArr7[(i62 >>> 16) & 255]) ^ iArr8[(i65 >>> 8) & 255]) ^ iArr9[i64 & 255]) ^ iArr[i11 + 29];
        int i68 = (((iArr6[i64 >>> 24] ^ iArr7[(i63 >>> 16) & 255]) ^ iArr8[(i62 >>> 8) & 255]) ^ iArr9[i65 & 255]) ^ iArr[i11 + 30];
        int i69 = (((iArr6[i65 >>> 24] ^ iArr7[(i64 >>> 16) & 255]) ^ iArr8[(i63 >>> 8) & 255]) ^ iArr9[i62 & 255]) ^ iArr[i11 + 31];
        int i70 = iArr[i11 + 32] ^ (((iArr6[i66 >>> 24] ^ iArr7[(i69 >>> 16) & 255]) ^ iArr8[(i68 >>> 8) & 255]) ^ iArr9[i67 & 255]);
        int i71 = (((iArr6[i67 >>> 24] ^ iArr7[(i66 >>> 16) & 255]) ^ iArr8[(i69 >>> 8) & 255]) ^ iArr9[i68 & 255]) ^ iArr[i11 + 33];
        int i72 = (((iArr6[i68 >>> 24] ^ iArr7[(i67 >>> 16) & 255]) ^ iArr8[(i66 >>> 8) & 255]) ^ iArr9[i69 & 255]) ^ iArr[i11 + 34];
        int i73 = (((iArr6[i69 >>> 24] ^ iArr7[(i68 >>> 16) & 255]) ^ iArr8[(i67 >>> 8) & 255]) ^ iArr9[i66 & 255]) ^ iArr[i11 + 35];
        int i74 = iArr[0];
        byte[] bArr3 = j;
        bArr2[i10] = (byte) (bArr3[i70 >>> 24] ^ (i74 >>> 24));
        bArr2[i10 + 1] = (byte) (bArr3[(i73 >>> 16) & 255] ^ (i74 >>> 16));
        bArr2[i10 + 2] = (byte) (bArr3[(i72 >>> 8) & 255] ^ (i74 >>> 8));
        bArr2[i10 + 3] = (byte) (i74 ^ bArr3[i71 & 255]);
        int i75 = iArr[1];
        bArr2[i10 + 4] = (byte) (bArr3[i71 >>> 24] ^ (i75 >>> 24));
        bArr2[i10 + 5] = (byte) (bArr3[(i70 >>> 16) & 255] ^ (i75 >>> 16));
        bArr2[i10 + 6] = (byte) (bArr3[(i73 >>> 8) & 255] ^ (i75 >>> 8));
        bArr2[i10 + 7] = (byte) (i75 ^ bArr3[i72 & 255]);
        int i76 = iArr[2];
        bArr2[i10 + 8] = (byte) (bArr3[i72 >>> 24] ^ (i76 >>> 24));
        bArr2[i10 + 9] = (byte) (bArr3[(i71 >>> 16) & 255] ^ (i76 >>> 16));
        bArr2[i10 + 10] = (byte) (bArr3[(i70 >>> 8) & 255] ^ (i76 >>> 8));
        bArr2[i10 + 11] = (byte) (i76 ^ bArr3[i73 & 255]);
        int i77 = iArr[3];
        bArr2[i10 + 12] = (byte) (bArr3[i73 >>> 24] ^ (i77 >>> 24));
        bArr2[i10 + 13] = (byte) (bArr3[(i72 >>> 16) & 255] ^ (i77 >>> 16));
        bArr2[i10 + 14] = (byte) (bArr3[(i71 >>> 8) & 255] ^ (i77 >>> 8));
        bArr2[i10 + 15] = (byte) (bArr3[i70 & 255] ^ i77);
    }

    private static final int a(int i3, byte[] bArr) {
        if (i3 == 0) {
            return 0;
        }
        int[] iArr = f15814h;
        int i10 = iArr[i3 & 255];
        byte b10 = bArr[0];
        int i11 = b10 != 0 ? f15813g[(iArr[b10 & 255] + i10) % 255] & 255 : 0;
        byte b11 = bArr[1];
        int i12 = b11 != 0 ? f15813g[(iArr[b11 & 255] + i10) % 255] & 255 : 0;
        byte b12 = bArr[2];
        int i13 = b12 != 0 ? f15813g[(iArr[b12 & 255] + i10) % 255] & 255 : 0;
        byte b13 = bArr[3];
        return (i11 << 24) | (i12 << 16) | (i13 << 8) | (b13 != 0 ? f15813g[(i10 + iArr[b13 & 255]) % 255] & 255 : 0);
    }

    private void a(boolean z10) {
        int[][] iArr = (int[][]) this.f15828d[z10 ? 1 : 0];
        int length = iArr.length;
        this.f15829e = new int[length * 4];
        for (int i3 = 0; i3 < length; i3++) {
            for (int i10 = 0; i10 < 4; i10++) {
                this.f15829e[(i3 * 4) + i10] = iArr[i3][i10];
            }
        }
        if (z10) {
            int[] iArr2 = this.f15829e;
            int i11 = iArr2[iArr2.length - 4];
            int i12 = iArr2[iArr2.length - 3];
            int i13 = iArr2[iArr2.length - 2];
            int i14 = iArr2[iArr2.length - 1];
            for (int length2 = iArr2.length - 1; length2 > 3; length2--) {
                int[] iArr3 = this.f15829e;
                iArr3[length2] = iArr3[length2 - 4];
            }
            int[] iArr4 = this.f15829e;
            iArr4[0] = i11;
            iArr4[1] = i12;
            iArr4[2] = i13;
            iArr4[3] = i14;
        }
        this.f15827b = length >= 13;
        this.c = length == 15;
        this.f15830f = (length - 1) * 4;
    }

    public void a(boolean z10, String str, byte[] bArr) throws InvalidKeyException {
        if (!a(bArr.length)) {
            throw new InvalidKeyException(o.p(new StringBuilder("Invalid AES key length: "), bArr.length, " bytes"));
        }
        this.f15828d = a(bArr);
        a(z10);
    }

    public void a(byte[] bArr, int i3, byte[] bArr2, int i10) {
        int i11 = ((bArr[i3 + 1] & 255) << 16) | (bArr[i3] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i3 + 2] & 255) << 8) | (bArr[i3 + 3] & 255);
        int[] iArr = this.f15829e;
        int i12 = i11 ^ iArr[0];
        int i13 = ((((bArr[i3 + 4] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i3 + 5] & 255) << 16)) | ((bArr[i3 + 6] & 255) << 8)) | (bArr[i3 + 7] & 255)) ^ iArr[1];
        int i14 = (((((bArr[i3 + 9] & 255) << 16) | (bArr[i3 + 8] << BinaryMemcacheOpcodes.FLUSHQ)) | ((bArr[i3 + 10] & 255) << 8)) | (bArr[i3 + 11] & 255)) ^ iArr[2];
        int i15 = ((bArr[i3 + 13] & 255) << 16) | (bArr[i3 + 12] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i3 + 14] & 255) << 8) | (bArr[i3 + 15] & 255);
        char c = 3;
        int i16 = iArr[3] ^ i15;
        int i17 = 4;
        while (i17 < this.f15830f) {
            int[] iArr2 = k;
            int i18 = iArr2[i12 >>> 24];
            int[] iArr3 = f15816l;
            int i19 = i18 ^ iArr3[(i13 >>> 16) & 255];
            int[] iArr4 = f15817m;
            int i20 = i19 ^ iArr4[(i14 >>> 8) & 255];
            int[] iArr5 = f15818n;
            int i21 = i20 ^ iArr5[i16 & 255];
            int[] iArr6 = this.f15829e;
            int i22 = i21 ^ iArr6[i17];
            int i23 = iArr6[i17 + 1] ^ (((iArr2[i13 >>> 24] ^ iArr3[(i14 >>> 16) & 255]) ^ iArr4[(i16 >>> 8) & 255]) ^ iArr5[i12 & 255]);
            char c10 = c;
            int i24 = ((iArr3[(i16 >>> 16) & 255] ^ iArr2[i14 >>> 24]) ^ iArr4[(i12 >>> 8) & 255]) ^ iArr5[i13 & 255];
            int i25 = i17 + 3;
            int i26 = i24 ^ iArr6[i17 + 2];
            i17 += 4;
            i16 = iArr6[i25] ^ (((iArr3[(i12 >>> 16) & 255] ^ iArr2[i16 >>> 24]) ^ iArr4[(i13 >>> 8) & 255]) ^ iArr5[i14 & 255]);
            i14 = i26;
            i12 = i22;
            i13 = i23;
            c = c10;
        }
        int[] iArr7 = this.f15829e;
        int i27 = iArr7[i17];
        byte[] bArr3 = f15815i;
        bArr2[i10] = (byte) (bArr3[i12 >>> 24] ^ (i27 >>> 24));
        bArr2[i10 + 1] = (byte) (bArr3[(i13 >>> 16) & 255] ^ (i27 >>> 16));
        bArr2[i10 + 2] = (byte) (bArr3[(i14 >>> 8) & 255] ^ (i27 >>> 8));
        bArr2[i10 + 3] = (byte) (i27 ^ bArr3[i16 & 255]);
        int i28 = iArr7[i17 + 1];
        bArr2[i10 + 4] = (byte) (bArr3[i13 >>> 24] ^ (i28 >>> 24));
        bArr2[i10 + 5] = (byte) (bArr3[(i14 >>> 16) & 255] ^ (i28 >>> 16));
        bArr2[i10 + 6] = (byte) (bArr3[(i16 >>> 8) & 255] ^ (i28 >>> 8));
        bArr2[i10 + 7] = (byte) (i28 ^ bArr3[i12 & 255]);
        int i29 = iArr7[i17 + 2];
        bArr2[i10 + 8] = (byte) (bArr3[i14 >>> 24] ^ (i29 >>> 24));
        bArr2[i10 + 9] = (byte) (bArr3[(i16 >>> 16) & 255] ^ (i29 >>> 16));
        bArr2[i10 + 10] = (byte) (bArr3[(i12 >>> 8) & 255] ^ (i29 >>> 8));
        bArr2[i10 + 11] = (byte) (i29 ^ bArr3[i13 & 255]);
        int i30 = iArr7[i17 + 3];
        bArr2[i10 + 12] = (byte) (bArr3[i16 >>> 24] ^ (i30 >>> 24));
        bArr2[i10 + 13] = (byte) (bArr3[(i12 >>> 16) & 255] ^ (i30 >>> 16));
        bArr2[i10 + 14] = (byte) (bArr3[(i13 >>> 8) & 255] ^ (i30 >>> 8));
        bArr2[i10 + 15] = (byte) (bArr3[i14 & 255] ^ i30);
    }

    public static final boolean a(int i3) {
        int i10 = 0;
        while (true) {
            int[] iArr = a.f15812a;
            if (i10 >= iArr.length) {
                return false;
            }
            if (i3 == iArr[i10]) {
                return true;
            }
            i10++;
        }
    }

    private static Object[] a(byte[] bArr) throws InvalidKeyException {
        int i3;
        if (bArr == null) {
            throw new InvalidKeyException("Empty key");
        }
        if (!a(bArr.length)) {
            throw new InvalidKeyException(o.p(new StringBuilder("Invalid AES key length: "), bArr.length, " bytes"));
        }
        int iB = b(bArr.length);
        int i10 = iB + 1;
        int i11 = i10 * 4;
        int i12 = 1;
        int i13 = 0;
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, i10, 4);
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, i10, 4);
        int length = bArr.length / 4;
        int[] iArr3 = new int[length];
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            iArr3[i14] = ((bArr[i15 + 2] & 255) << 8) | (bArr[i15] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i15 + 1] & 255) << 16) | (bArr[i15 + 3] & 255);
            i14++;
            i15 += 4;
        }
        int i16 = 0;
        int i17 = 0;
        while (i16 < length && i17 < i11) {
            int i18 = i17 / 4;
            int i19 = i17 % 4;
            iArr[i18][i19] = iArr3[i16];
            iArr2[iB - i18][i19] = iArr3[i16];
            i16++;
            i17++;
        }
        int i20 = 0;
        while (i17 < i11) {
            int i21 = iArr3[length - 1];
            int i22 = iArr3[i13];
            byte[] bArr2 = f15815i;
            int i23 = i12;
            int i24 = ((((bArr2[(i21 >>> 8) & 255] & 255) << 16) ^ (bArr2[(i21 >>> 16) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ ((bArr2[i21 & 255] & 255) << 8)) ^ (bArr2[i21 >>> 24] & 255);
            int i25 = i20 + 1;
            iArr3[i13] = ((w[i20] << BinaryMemcacheOpcodes.FLUSHQ) ^ i24) ^ i22;
            int i26 = i13;
            int i27 = i23;
            if (length != 8) {
                while (i27 < length) {
                    iArr3[i27] = iArr3[i27] ^ iArr3[i26];
                    i27++;
                    i26++;
                }
            } else {
                while (true) {
                    i3 = length / 2;
                    if (i27 >= i3) {
                        break;
                    }
                    iArr3[i27] = iArr3[i27] ^ iArr3[i26];
                    i27++;
                    i26++;
                }
                int i28 = iArr3[i3 - 1];
                int i29 = iArr3[i3];
                byte[] bArr3 = f15815i;
                iArr3[i3] = ((bArr3[i28 >>> 24] << BinaryMemcacheOpcodes.FLUSHQ) ^ ((((bArr3[(i28 >>> 8) & 255] & 255) << 8) ^ (bArr3[i28 & 255] & 255)) ^ ((bArr3[(i28 >>> 16) & 255] & 255) << 16))) ^ i29;
                int i30 = i3 + 1;
                while (i30 < length) {
                    iArr3[i30] = iArr3[i30] ^ iArr3[i3];
                    i30++;
                    i3++;
                }
            }
            int i31 = 0;
            while (i31 < length && i17 < i11) {
                int i32 = i17 / 4;
                int i33 = i17 % 4;
                iArr[i32][i33] = iArr3[i31];
                iArr2[iB - i32][i33] = iArr3[i31];
                i31++;
                i17++;
            }
            i20 = i25;
            i12 = i23;
            i13 = 0;
        }
        while (i12 < iB) {
            for (int i34 = 0; i34 < 4; i34++) {
                int[] iArr4 = iArr2[i12];
                int i35 = iArr4[i34];
                iArr4[i34] = f15826v[i35 & 255] ^ ((f15823s[(i35 >>> 24) & 255] ^ f15824t[(i35 >>> 16) & 255]) ^ f15825u[(i35 >>> 8) & 255]);
            }
            i12++;
        }
        return new Object[]{iArr, iArr2};
    }
}
