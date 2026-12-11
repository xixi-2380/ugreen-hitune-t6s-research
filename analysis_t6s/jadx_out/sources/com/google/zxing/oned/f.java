package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f22180b = {6, 8, 10, 12, 14};
    public static final int[] c = {1, 1, 1, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[][] f22181d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[][] f22182e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22183a = -1;

    public static int g(int[] iArr) throws NotFoundException {
        float f10 = 0.38f;
        int i3 = -1;
        for (int i10 = 0; i10 < 20; i10++) {
            float fD = h.d(iArr, f22182e[i10], 0.5f);
            if (fD < f10) {
                i3 = i10;
                f10 = fD;
            } else if (fD == f10) {
                i3 = -1;
            }
        }
        if (i3 >= 0) {
            return i3 % 10;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] h(int i3, p208q5.a aVar, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int i10 = aVar.f37400b;
        int i11 = i3;
        boolean z10 = false;
        int i12 = 0;
        while (i3 < i10) {
            if (aVar.b(i3) != z10) {
                iArr2[i12] = iArr2[i12] + 1;
            } else {
                if (i12 != length - 1) {
                    i12++;
                } else {
                    if (h.d(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i11, i3};
                    }
                    i11 += iArr2[0] + iArr2[1];
                    int i13 = i12 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i12] = 0;
                    i12--;
                }
                iArr2[i12] = 1;
                z10 = !z10;
            }
            i3++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.oned.h
    public final com.google.zxing.f b(int i3, p208q5.a aVar, Map map) throws NotFoundException, FormatException {
        int[] iArrH;
        int[] iArr;
        int length;
        int length2;
        int i10;
        int i11;
        boolean z10;
        int i12 = aVar.f37400b;
        int iC = aVar.c(0);
        if (iC == i12) {
            throw NotFoundException.getNotFoundInstance();
        }
        int[] iArrH2 = h(iC, aVar, c);
        int i13 = iArrH2[1];
        int i14 = iArrH2[0];
        this.f22183a = (i13 - i14) / 4;
        i(aVar, i14);
        int[][] iArr2 = f22181d;
        aVar.f();
        try {
            int iC2 = aVar.c(0);
            if (iC2 == i12) {
                throw NotFoundException.getNotFoundInstance();
            }
            try {
                iArrH = h(iC2, aVar, iArr2[0]);
                while (true) {
                    if (i10 >= length2) {
                        z10 = false;
                        break;
                    }
                    int i15 = iArr[i10];
                    if (length == i15) {
                        z10 = true;
                        break;
                    }
                    if (i15 > i11) {
                        i11 = i15;
                    }
                    i10++;
                }
            } catch (NotFoundException unused) {
                iArrH = h(iC2, aVar, iArr2[1]);
            }
            i(aVar, iArrH[0]);
            int i16 = iArrH[0];
            iArrH[0] = i12 - iArrH[1];
            iArrH[1] = i12 - i16;
            aVar.f();
            StringBuilder sb2 = new StringBuilder(20);
            int i17 = iArrH2[1];
            int i18 = iArrH[0];
            int[] iArr3 = new int[10];
            int[] iArr4 = new int[5];
            int[] iArr5 = new int[5];
            while (i17 < i18) {
                h.e(i17, aVar, iArr3);
                for (int i19 = 0; i19 < 5; i19++) {
                    int i20 = i19 * 2;
                    iArr4[i19] = iArr3[i20];
                    iArr5[i19] = iArr3[i20 + 1];
                }
                sb2.append((char) (g(iArr4) + 48));
                sb2.append((char) (g(iArr5) + 48));
                for (int i21 = 0; i21 < 10; i21++) {
                    i17 += iArr3[i21];
                }
            }
            String string = sb2.toString();
            iArr = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_LENGTHS) : null;
            if (iArr == null) {
                iArr = f22180b;
            }
            length = string.length();
            length2 = iArr.length;
            i10 = 0;
            i11 = 0;
            if (!z10 && length > i11) {
                z10 = true;
            }
            if (!z10) {
                throw FormatException.getFormatInstance();
            }
            float f10 = i3;
            com.google.zxing.f fVar = new com.google.zxing.f(string, null, new com.google.zxing.g[]{new com.google.zxing.g(iArrH2[1], f10), new com.google.zxing.g(iArrH[0], f10)}, BarcodeFormat.ITF);
            fVar.b(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]I0");
            return fVar;
        } catch (Throwable th) {
            aVar.f();
            throw th;
        }
    }

    public final void i(p208q5.a aVar, int i3) throws NotFoundException {
        int iMin = Math.min(this.f22183a * 10, i3);
        for (int i10 = i3 - 1; iMin > 0 && i10 >= 0 && !aVar.b(i10); i10--) {
            iMin--;
        }
        if (iMin != 0) {
            throw NotFoundException.getNotFoundInstance();
        }
    }
}
