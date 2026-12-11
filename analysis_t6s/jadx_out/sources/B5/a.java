package B5;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.g;
import com.realsil.sdk.dfu.DfuException;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f315a = {0, 4, 1, 5};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f316b = {6, 2, 7, 3};
    public static final int[] c = {8, 1, 1, 1, 1, 1, 1, 3};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f317d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f318e = {0, Opcodes.GETFIELD, DfuException.ERROR_READ_DEVICE_INFO_ERROR, 90};

    public static int[] a(p208q5.b bVar, int i3, int i10, int i11, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i12 = 0;
        while (bVar.c(i3, i10) && i3 > 0) {
            int i13 = i12 + 1;
            if (i12 >= 3) {
                break;
            }
            i3--;
            i12 = i13;
        }
        int length = iArr.length;
        int i14 = i3;
        int i15 = 0;
        boolean z10 = false;
        while (i3 < i11) {
            if (bVar.c(i3, i10) != z10) {
                iArr2[i15] = iArr2[i15] + 1;
            } else {
                if (i15 != length - 1) {
                    i15++;
                } else {
                    if (c(iArr2, iArr) < 0.42f) {
                        return new int[]{i14, i3};
                    }
                    i14 += iArr2[0] + iArr2[1];
                    int i16 = i15 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i16);
                    iArr2[i16] = 0;
                    iArr2[i15] = 0;
                    i15--;
                }
                iArr2[i15] = 1;
                z10 = !z10;
            }
            i3++;
        }
        if (i15 != length - 1 || c(iArr2, iArr) >= 0.42f) {
            return null;
        }
        return new int[]{i14, i3 - 1};
    }

    public static g[] b(p208q5.b bVar, int i3, int i10, int i11, int i12, int i13, int[] iArr) {
        int i14;
        boolean z10;
        int[] iArrA;
        g[] gVarArr = new g[4];
        int[] iArr2 = iArr;
        int[] iArr3 = new int[iArr2.length];
        int i15 = i11;
        while (true) {
            if (i15 >= i3) {
                i14 = i15;
                z10 = false;
                break;
            }
            int[] iArrA2 = a(bVar, i12, i15, i10, iArr2, iArr3);
            if (iArrA2 != null) {
                int[] iArr4 = iArrA2;
                while (true) {
                    i14 = i15;
                    if (i14 <= 0 || (iArrA = a(bVar, i12, (i15 = i14 - 1), i10, iArr, iArr3)) == null) {
                        break;
                    }
                    iArr4 = iArrA;
                }
                float f10 = i14;
                gVarArr[0] = new g(iArr4[0], f10);
                gVarArr[1] = new g(iArr4[1], f10);
                z10 = true;
                break;
            }
            i15 += 5;
            iArr2 = iArr;
        }
        int i16 = i14 + 1;
        if (z10) {
            int[] iArr5 = {(int) gVarArr[0].f22156a, (int) gVarArr[1].f22156a};
            int i17 = i16;
            int i18 = 0;
            while (i17 < i3) {
                int[] iArrA3 = a(bVar, iArr5[0], i17, i10, iArr, iArr3);
                if (iArrA3 != null && Math.abs(iArr5[0] - iArrA3[0]) < 5 && Math.abs(iArr5[1] - iArrA3[1]) < 5) {
                    iArr5 = iArrA3;
                    i18 = 0;
                } else {
                    if (i18 > 25) {
                        break;
                    }
                    i18++;
                }
                i17++;
            }
            i16 = i17 - (i18 + 1);
            float f11 = i16;
            gVarArr[2] = new g(iArr5[0], f11);
            gVarArr[3] = new g(iArr5[1], f11);
        }
        if (i16 - i14 < i13) {
            Arrays.fill(gVarArr, (Object) null);
        }
        return gVarArr;
    }

    public static float c(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i3 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i3 += iArr[i11];
            i10 += iArr2[i11];
        }
        if (i3 < i10) {
            return Float.POSITIVE_INFINITY;
        }
        float f10 = i3;
        float f11 = f10 / i10;
        float f12 = 0.8f * f11;
        float f13 = CropImageView.DEFAULT_ASPECT_RATIO;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            float f14 = iArr2[i12] * f11;
            float f15 = i13;
            float f16 = f15 > f14 ? f15 - f14 : f14 - f15;
            if (f16 > f12) {
                return Float.POSITIVE_INFINITY;
            }
            f13 += f16;
        }
        return f13 / f10;
    }
}
