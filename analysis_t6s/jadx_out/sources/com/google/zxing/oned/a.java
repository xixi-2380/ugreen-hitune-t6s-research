package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f22164d = "0123456789-$:/.+ABCD".toCharArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f22165e = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final char[] f22166f = {'A', 'B', 'C', 'D'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f22167a = new StringBuilder(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f22168b = new int[80];
    public int c = 0;

    public static boolean g(char[] cArr, char c) {
        if (cArr != null) {
            for (char c10 : cArr) {
                if (c10 == c) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.zxing.oned.h
    public final com.google.zxing.f b(int i3, p208q5.a aVar, Map map) throws NotFoundException {
        int i10;
        int[] iArr;
        int i11;
        Arrays.fill(this.f22168b, 0);
        this.c = 0;
        int iD = aVar.d(0);
        int i12 = aVar.f37400b;
        if (iD >= i12) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i13 = 1;
        int i14 = 0;
        boolean z10 = true;
        while (iD < i12) {
            if (aVar.b(iD) != z10) {
                i14++;
            } else {
                int[] iArr2 = this.f22168b;
                int i15 = this.c;
                iArr2[i15] = i14;
                int i16 = i15 + 1;
                this.c = i16;
                if (i16 >= iArr2.length) {
                    int[] iArr3 = new int[i16 * 2];
                    System.arraycopy(iArr2, 0, iArr3, 0, i16);
                    this.f22168b = iArr3;
                }
                z10 = !z10;
                i14 = 1;
            }
            iD++;
        }
        int[] iArr4 = this.f22168b;
        int i17 = this.c;
        iArr4[i17] = i14;
        int i18 = i17 + 1;
        this.c = i18;
        if (i18 >= iArr4.length) {
            int[] iArr5 = new int[i18 * 2];
            System.arraycopy(iArr4, 0, iArr5, 0, i18);
            this.f22168b = iArr5;
        }
        int i19 = 1;
        while (i19 < this.c) {
            int iH = h(i19);
            if (iH != -1) {
                char[] cArr = f22164d;
                char c = cArr[iH];
                char[] cArr2 = f22166f;
                if (g(cArr2, c)) {
                    int i20 = 0;
                    for (int i21 = i19; i21 < i19 + 7; i21++) {
                        i20 += this.f22168b[i21];
                    }
                    if (i19 == i13 || this.f22168b[i19 - 1] >= i20 / 2) {
                        StringBuilder sb2 = this.f22167a;
                        sb2.setLength(0);
                        int i22 = i19;
                        while (true) {
                            int iH2 = h(i22);
                            if (iH2 == -1) {
                                throw NotFoundException.getNotFoundInstance();
                            }
                            sb2.append((char) iH2);
                            i10 = i22 + 8;
                            if ((sb2.length() > i13 && g(cArr2, cArr[iH2])) || i10 >= this.c) {
                                break;
                            }
                            i22 = i10;
                            i13 = i13;
                        }
                        int i23 = i22 + 7;
                        int i24 = this.f22168b[i23];
                        int i25 = 0;
                        for (int i26 = -8; i26 < -1; i26++) {
                            i25 += this.f22168b[i10 + i26];
                        }
                        int i27 = 2;
                        if (i10 < this.c && i24 < i25 / 2) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        int[] iArr6 = new int[4];
                        iArr6[0] = 0;
                        iArr6[i13] = 0;
                        iArr6[2] = 0;
                        iArr6[3] = 0;
                        int[] iArr7 = new int[4];
                        iArr7[0] = 0;
                        iArr7[i13] = 0;
                        iArr7[2] = 0;
                        iArr7[3] = 0;
                        int length = sb2.length() - i13;
                        int i28 = i19;
                        int i29 = 0;
                        while (true) {
                            int i30 = 6;
                            iArr = f22165e;
                            if (i29 > length) {
                                break;
                            }
                            int i31 = iArr[sb2.charAt(i29)];
                            while (i30 >= 0) {
                                int i32 = ((i31 & 1) * 2) + (i30 & 1);
                                iArr6[i32] = iArr6[i32] + this.f22168b[i28 + i30];
                                iArr7[i32] = iArr7[i32] + 1;
                                i31 >>= 1;
                                i30--;
                                i13 = i13;
                            }
                            i28 += 8;
                            i29++;
                        }
                        float[] fArr = new float[4];
                        float[] fArr2 = new float[4];
                        int i33 = 0;
                        while (i33 < i27) {
                            fArr2[i33] = 0.0f;
                            int i34 = i33 + 2;
                            int i35 = i27;
                            float f10 = iArr6[i33] / iArr7[i33];
                            float f11 = iArr6[i34];
                            float f12 = iArr7[i34];
                            float f13 = ((f11 / f12) + f10) / 2.0f;
                            fArr2[i34] = f13;
                            fArr[i33] = f13;
                            fArr[i34] = ((f11 * 2.0f) + 1.5f) / f12;
                            i33++;
                            i27 = i35;
                        }
                        int i36 = i19;
                        for (int i37 = 0; i37 <= length; i37++) {
                            int i38 = iArr[sb2.charAt(i37)];
                            for (int i39 = 6; i39 >= 0; i39--) {
                                int i40 = ((i38 & 1) * 2) + (i39 & 1);
                                float f14 = this.f22168b[i36 + i39];
                                if (f14 < fArr2[i40] || f14 > fArr[i40]) {
                                    throw NotFoundException.getNotFoundInstance();
                                }
                                i38 >>= 1;
                            }
                            i36 += 8;
                        }
                        for (int i41 = 0; i41 < sb2.length(); i41++) {
                            sb2.setCharAt(i41, cArr[sb2.charAt(i41)]);
                        }
                        if (!g(cArr2, sb2.charAt(0))) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        if (!g(cArr2, sb2.charAt(sb2.length() - 1))) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        if (sb2.length() <= 3) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        if (map == null || !map.containsKey(DecodeHintType.RETURN_CODABAR_START_END)) {
                            sb2.deleteCharAt(sb2.length() - 1);
                            i11 = 0;
                            sb2.deleteCharAt(0);
                        } else {
                            i11 = 0;
                        }
                        int i42 = i11;
                        while (i11 < i19) {
                            i42 += this.f22168b[i11];
                            i11++;
                        }
                        float f15 = i42;
                        while (i19 < i23) {
                            i42 += this.f22168b[i19];
                            i19++;
                        }
                        float f16 = i3;
                        com.google.zxing.f fVar = new com.google.zxing.f(sb2.toString(), null, new com.google.zxing.g[]{new com.google.zxing.g(f15, f16), new com.google.zxing.g(i42, f16)}, BarcodeFormat.CODABAR);
                        fVar.b(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]F0");
                        return fVar;
                    }
                }
            }
            i19 += 2;
            i13 = i13;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final int h(int i3) {
        int i10 = i3 + 7;
        if (i10 >= this.c) {
            return -1;
        }
        int[] iArr = this.f22168b;
        int i11 = Integer.MAX_VALUE;
        int i12 = 0;
        int i13 = Integer.MAX_VALUE;
        int i14 = 0;
        for (int i15 = i3; i15 < i10; i15 += 2) {
            int i16 = iArr[i15];
            if (i16 < i13) {
                i13 = i16;
            }
            if (i16 > i14) {
                i14 = i16;
            }
        }
        int i17 = (i13 + i14) / 2;
        int i18 = 0;
        for (int i19 = i3 + 1; i19 < i10; i19 += 2) {
            int i20 = iArr[i19];
            if (i20 < i11) {
                i11 = i20;
            }
            if (i20 > i18) {
                i18 = i20;
            }
        }
        int i21 = (i11 + i18) / 2;
        int i22 = 128;
        int i23 = 0;
        for (int i24 = 0; i24 < 7; i24++) {
            i22 >>= 1;
            if (iArr[i3 + i24] > ((i24 & 1) == 0 ? i17 : i21)) {
                i23 |= i22;
            }
        }
        while (true) {
            int[] iArr2 = f22165e;
            if (i12 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i12] == i23) {
                return i12;
            }
            i12++;
        }
    }
}
