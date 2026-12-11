package androidx.compose.ui.graphics;

import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f11124a;

    public static float[] a() {
        return new float[]{1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f};
    }

    public static final long b(long j, float[] fArr) {
        float fD = F.c.d(j);
        float fE = F.c.e(j);
        float f10 = 1 / (((fArr[7] * fE) + (fArr[3] * fD)) + fArr[15]);
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        }
        return p000a.a.b(((fArr[4] * fE) + (fArr[0] * fD) + fArr[12]) * f10, ((fArr[5] * fE) + (fArr[1] * fD) + fArr[13]) * f10);
    }

    public static final void c(float[] fArr, F.b bVar) {
        long jB = b(p000a.a.b(bVar.f1547b, bVar.c), fArr);
        long jB2 = b(p000a.a.b(bVar.f1547b, bVar.f1549e), fArr);
        long jB3 = b(p000a.a.b(bVar.f1548d, bVar.c), fArr);
        long jB4 = b(p000a.a.b(bVar.f1548d, bVar.f1549e), fArr);
        bVar.f1547b = Math.min(Math.min(F.c.d(jB), F.c.d(jB2)), Math.min(F.c.d(jB3), F.c.d(jB4)));
        bVar.c = Math.min(Math.min(F.c.e(jB), F.c.e(jB2)), Math.min(F.c.e(jB3), F.c.e(jB4)));
        bVar.f1548d = Math.max(Math.max(F.c.d(jB), F.c.d(jB2)), Math.max(F.c.d(jB3), F.c.d(jB4)));
        bVar.f1549e = Math.max(Math.max(F.c.e(jB), F.c.e(jB2)), Math.max(F.c.e(jB3), F.c.e(jB4)));
    }

    public static final void d(float[] fArr) {
        int i3 = 0;
        while (i3 < 4) {
            int i10 = 0;
            while (i10 < 4) {
                fArr[(i10 * 4) + i3] = i3 == i10 ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO;
                i10++;
            }
            i3++;
        }
    }

    public static final void e(float[] fArr, float[] fArr2) {
        float fI = C.i(0, 0, fArr, fArr2);
        float fI2 = C.i(0, 1, fArr, fArr2);
        float fI3 = C.i(0, 2, fArr, fArr2);
        float fI4 = C.i(0, 3, fArr, fArr2);
        float fI5 = C.i(1, 0, fArr, fArr2);
        float fI6 = C.i(1, 1, fArr, fArr2);
        float fI7 = C.i(1, 2, fArr, fArr2);
        float fI8 = C.i(1, 3, fArr, fArr2);
        float fI9 = C.i(2, 0, fArr, fArr2);
        float fI10 = C.i(2, 1, fArr, fArr2);
        float fI11 = C.i(2, 2, fArr, fArr2);
        float fI12 = C.i(2, 3, fArr, fArr2);
        float fI13 = C.i(3, 0, fArr, fArr2);
        float fI14 = C.i(3, 1, fArr, fArr2);
        float fI15 = C.i(3, 2, fArr, fArr2);
        float fI16 = C.i(3, 3, fArr, fArr2);
        fArr[0] = fI;
        fArr[1] = fI2;
        fArr[2] = fI3;
        fArr[3] = fI4;
        fArr[4] = fI5;
        fArr[5] = fI6;
        fArr[6] = fI7;
        fArr[7] = fI8;
        fArr[8] = fI9;
        fArr[9] = fI10;
        fArr[10] = fI11;
        fArr[11] = fI12;
        fArr[12] = fI13;
        fArr[13] = fI14;
        fArr[14] = fI15;
        fArr[15] = fI16;
    }

    public static void f(float[] fArr, float f10, float f11) {
        float f12 = (fArr[8] * CropImageView.DEFAULT_ASPECT_RATIO) + (fArr[4] * f11) + (fArr[0] * f10) + fArr[12];
        float f13 = (fArr[9] * CropImageView.DEFAULT_ASPECT_RATIO) + (fArr[5] * f11) + (fArr[1] * f10) + fArr[13];
        float f14 = (fArr[10] * CropImageView.DEFAULT_ASPECT_RATIO) + (fArr[6] * f11) + (fArr[2] * f10) + fArr[14];
        float f15 = (fArr[11] * CropImageView.DEFAULT_ASPECT_RATIO) + (fArr[7] * f11) + (fArr[3] * f10) + fArr[15];
        fArr[12] = f12;
        fArr[13] = f13;
        fArr[14] = f14;
        fArr[15] = f15;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof I) {
            return kotlin.jvm.internal.h.b(this.f11124a, ((I) obj).f11124a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f11124a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n            |");
        float[] fArr = this.f11124a;
        sb2.append(fArr[0]);
        sb2.append(' ');
        sb2.append(fArr[1]);
        sb2.append(' ');
        sb2.append(fArr[2]);
        sb2.append(' ');
        sb2.append(fArr[3]);
        sb2.append("|\n            |");
        sb2.append(fArr[4]);
        sb2.append(' ');
        sb2.append(fArr[5]);
        sb2.append(' ');
        sb2.append(fArr[6]);
        sb2.append(' ');
        sb2.append(fArr[7]);
        sb2.append("|\n            |");
        sb2.append(fArr[8]);
        sb2.append(' ');
        sb2.append(fArr[9]);
        sb2.append(' ');
        sb2.append(fArr[10]);
        sb2.append(' ');
        sb2.append(fArr[11]);
        sb2.append("|\n            |");
        sb2.append(fArr[12]);
        sb2.append(' ');
        sb2.append(fArr[13]);
        sb2.append(' ');
        sb2.append(fArr[14]);
        sb2.append(' ');
        sb2.append(fArr[15]);
        sb2.append("|\n        ");
        return kotlin.text.r.i0(sb2.toString());
    }
}
