package com.jieli.component.utils;

import android.graphics.Bitmap;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class BitmapUtil {
    public static Bitmap fastBlur(Bitmap bitmap, int i3, boolean z10) {
        int i10;
        int i11 = i3;
        Bitmap bitmapCopy = z10 ? bitmap : bitmap.copy(bitmap.getConfig(), true);
        if (i11 < 1) {
            return null;
        }
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int i12 = width * height;
        int[] iArr = new int[i12];
        bitmapCopy.getPixels(iArr, 0, width, 0, 0, width, height);
        int i13 = width - 1;
        int i14 = height - 1;
        int i15 = i11 + i11;
        int i16 = i15 + 1;
        int[] iArr2 = new int[i12];
        int[] iArr3 = new int[i12];
        int[] iArr4 = new int[i12];
        int[] iArr5 = new int[Math.max(width, height)];
        int i17 = (i15 + 2) >> 1;
        int i18 = i17 * i17;
        int i19 = i18 * 256;
        int[] iArr6 = new int[i19];
        int i20 = 0;
        for (int i21 = 0; i21 < i19; i21++) {
            iArr6[i21] = i21 / i18;
        }
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i16, 3);
        int i22 = i11 + 1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        while (i23 < height) {
            int[] iArr8 = iArr6;
            int i26 = -i11;
            int i27 = i20;
            int i28 = i27;
            int i29 = i28;
            int i30 = i29;
            int i31 = i30;
            int i32 = i31;
            int i33 = i32;
            int i34 = i33;
            int i35 = i34;
            while (i26 <= i11) {
                int[] iArr9 = iArr4;
                Bitmap bitmap2 = bitmapCopy;
                int i36 = i20;
                int i37 = iArr[Math.min(i13, Math.max(i26, i36)) + i24];
                int[] iArr10 = iArr7[i26 + i11];
                iArr10[i36] = (i37 & 16711680) >> 16;
                iArr10[1] = (i37 & 65280) >> 8;
                iArr10[2] = i37 & 255;
                int iAbs = i22 - Math.abs(i26);
                int i38 = iArr10[i36];
                i35 = (i38 * iAbs) + i35;
                int i39 = iArr10[1];
                i27 = (i39 * iAbs) + i27;
                int i40 = iArr10[2];
                i28 = (iAbs * i40) + i28;
                if (i26 > 0) {
                    i32 += i38;
                    i33 += i39;
                    i34 += i40;
                } else {
                    i29 += i38;
                    i30 += i39;
                    i31 += i40;
                }
                i26++;
                iArr4 = iArr9;
                bitmapCopy = bitmap2;
                i20 = 0;
            }
            int[] iArr11 = iArr4;
            Bitmap bitmap3 = bitmapCopy;
            int i41 = i11;
            int i42 = 0;
            while (i42 < width) {
                iArr2[i24] = iArr8[i35];
                iArr3[i24] = iArr8[i27];
                iArr11[i24] = iArr8[i28];
                int i43 = i35 - i29;
                int i44 = i27 - i30;
                int i45 = i28 - i31;
                int[] iArr12 = iArr7[((i41 - i11) + i16) % i16];
                int i46 = i29 - iArr12[0];
                int i47 = i30 - iArr12[1];
                int i48 = i31 - iArr12[2];
                if (i23 == 0) {
                    i10 = i42;
                    iArr5[i10] = Math.min(i42 + i11 + 1, i13);
                } else {
                    i10 = i42;
                }
                int i49 = iArr[i25 + iArr5[i10]];
                int i50 = (i49 & 16711680) >> 16;
                iArr12[0] = i50;
                int i51 = (i49 & 65280) >> 8;
                iArr12[1] = i51;
                int i52 = i49 & 255;
                iArr12[2] = i52;
                int i53 = i32 + i50;
                int i54 = i33 + i51;
                int i55 = i34 + i52;
                i35 = i43 + i53;
                i27 = i44 + i54;
                i28 = i45 + i55;
                i41 = (i41 + 1) % i16;
                int[] iArr13 = iArr7[i41 % i16];
                int i56 = iArr13[0];
                i29 = i46 + i56;
                int i57 = iArr13[1];
                i30 = i47 + i57;
                int i58 = iArr13[2];
                i31 = i48 + i58;
                i32 = i53 - i56;
                i33 = i54 - i57;
                i34 = i55 - i58;
                i24++;
                i42 = i10 + 1;
            }
            i25 += width;
            i23++;
            iArr6 = iArr8;
            iArr4 = iArr11;
            bitmapCopy = bitmap3;
            i20 = 0;
        }
        int[] iArr14 = iArr6;
        int[] iArr15 = iArr4;
        Bitmap bitmap4 = bitmapCopy;
        int i59 = 0;
        while (i59 < width) {
            int i60 = -i11;
            int i61 = i59;
            int i62 = i60 * width;
            int i63 = 0;
            int i64 = 0;
            int i65 = 0;
            int i66 = 0;
            int i67 = 0;
            int i68 = 0;
            int i69 = 0;
            int i70 = 0;
            int i71 = 0;
            while (i60 <= i11) {
                int iMax = Math.max(0, i62) + i61;
                int[] iArr16 = iArr7[i60 + i3];
                iArr16[0] = iArr2[iMax];
                iArr16[1] = iArr3[iMax];
                iArr16[2] = iArr15[iMax];
                int iAbs2 = i22 - Math.abs(i60);
                i71 = (iArr2[iMax] * iAbs2) + i71;
                i63 = (iArr3[iMax] * iAbs2) + i63;
                i64 = (iArr15[iMax] * iAbs2) + i64;
                if (i60 > 0) {
                    i68 += iArr16[0];
                    i69 += iArr16[1];
                    i70 += iArr16[2];
                } else {
                    i65 += iArr16[0];
                    i66 += iArr16[1];
                    i67 += iArr16[2];
                }
                if (i60 < i14) {
                    i62 += width;
                }
                i60++;
                i11 = i3;
            }
            int i72 = i71;
            int i73 = i61;
            int i74 = i3;
            for (int i75 = 0; i75 < height; i75++) {
                iArr[i73] = (iArr[i73] & (-16777216)) | (iArr14[i72] << 16) | (iArr14[i63] << 8) | iArr14[i64];
                int i76 = i72 - i65;
                int i77 = i63 - i66;
                int i78 = i64 - i67;
                int[] iArr17 = iArr7[((i74 - i3) + i16) % i16];
                int i79 = i65 - iArr17[0];
                int i80 = i66 - iArr17[1];
                int i81 = i67 - iArr17[2];
                int i82 = i73;
                if (i61 == 0) {
                    iArr5[i75] = Math.min(i75 + i22, i14) * width;
                }
                int i83 = i61 + iArr5[i75];
                int i84 = iArr2[i83];
                iArr17[0] = i84;
                int i85 = iArr3[i83];
                iArr17[1] = i85;
                int i86 = iArr15[i83];
                iArr17[2] = i86;
                int i87 = i68 + i84;
                int i88 = i69 + i85;
                int i89 = i70 + i86;
                i72 = i76 + i87;
                i63 = i77 + i88;
                i64 = i78 + i89;
                i74 = (i74 + 1) % i16;
                int[] iArr18 = iArr7[i74];
                int i90 = iArr18[0];
                i65 = i79 + i90;
                int i91 = iArr18[1];
                i66 = i80 + i91;
                int i92 = iArr18[2];
                i67 = i81 + i92;
                i68 = i87 - i90;
                i69 = i88 - i91;
                i70 = i89 - i92;
                i73 = i82 + width;
            }
            i59 = i61 + 1;
            i11 = i3;
        }
        try {
            bitmap4.setPixels(iArr, 0, width, 0, 0, width, height);
            return bitmap4;
        } catch (Exception e10) {
            e10.printStackTrace();
            return bitmap4;
        }
    }
}
