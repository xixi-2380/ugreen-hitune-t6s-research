package androidx.compose.foundation.text2.input.internal;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f9603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9604b;

    public k() {
        this.f9603a = new int[10];
    }

    public static long b(int i3, int i10, int i11, int i12, boolean z10) {
        int i13 = z10 ? i11 : i12;
        if (z10) {
            i11 = i12;
        }
        if (i3 < i10) {
            return androidx.compose.ui.text.x.b(i3, i3);
        }
        if (i3 == i10) {
            return i13 == 0 ? androidx.compose.ui.text.x.b(i10, i11 + i10) : androidx.compose.ui.text.x.b(i10, i10);
        }
        if (i3 < i10 + i13) {
            return i11 == 0 ? androidx.compose.ui.text.x.b(i10, i10) : androidx.compose.ui.text.x.b(i10, i11 + i10);
        }
        int i14 = (i3 - i13) + i11;
        return androidx.compose.ui.text.x.b(i14, i14);
    }

    public long a(int i3, boolean z10) {
        int iMin;
        int iMax;
        int[] iArr = this.f9603a;
        int i10 = this.f9604b;
        if (i10 < 0) {
            iMin = i3;
            iMax = iMin;
        } else if (z10) {
            int iMax2 = i3;
            int i11 = 0;
            int i12 = iMax2;
            while (i11 < i10) {
                int i13 = i11 * 3;
                int i14 = iArr[i13];
                int i15 = iArr[i13 + 1];
                int i16 = iArr[i13 + 2];
                long jB = b(i12, i14, i15, i16, z10);
                long jB2 = b(iMax2, i14, i15, i16, z10);
                int i17 = androidx.compose.ui.text.A.c;
                int iMin2 = Math.min((int) (jB >> 32), (int) (jB2 >> 32));
                iMax2 = Math.max((int) (jB & 4294967295L), (int) (jB2 & 4294967295L));
                i11++;
                i12 = iMin2;
            }
            iMin = i12;
            iMax = iMax2;
        } else {
            iMax = i3;
            iMin = iMax;
            for (int i18 = i10 - 1; -1 < i18; i18--) {
                int i19 = i18 * 3;
                int i20 = iArr[i19];
                int i21 = iArr[i19 + 1];
                int i22 = iArr[i19 + 2];
                long jB3 = b(iMin, i20, i21, i22, z10);
                long jB4 = b(iMax, i20, i21, i22, z10);
                int i23 = androidx.compose.ui.text.A.c;
                iMin = Math.min((int) (jB3 >> 32), (int) (jB4 >> 32));
                iMax = Math.max((int) (jB3 & 4294967295L), (int) (jB4 & 4294967295L));
            }
        }
        return androidx.compose.ui.text.x.b(iMin, iMax);
    }

    public int c() {
        int[] iArr = this.f9603a;
        int i3 = this.f9604b - 1;
        this.f9604b = i3;
        return iArr[i3];
    }

    public void d(int i3) {
        int i10 = this.f9604b;
        int[] iArr = this.f9603a;
        if (i10 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            kotlin.jvm.internal.h.f(iArrCopyOf, "copyOf(this, newSize)");
            this.f9603a = iArrCopyOf;
        }
        int[] iArr2 = this.f9603a;
        int i11 = this.f9604b;
        this.f9604b = i11 + 1;
        iArr2[i11] = i3;
    }

    public void e(int i3, int i10, int i11) {
        int i12 = this.f9604b;
        int i13 = i12 + 3;
        int[] iArr = this.f9603a;
        if (i13 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            kotlin.jvm.internal.h.f(iArrCopyOf, "copyOf(this, newSize)");
            this.f9603a = iArrCopyOf;
        }
        int[] iArr2 = this.f9603a;
        iArr2[i12] = i3 + i11;
        iArr2[i12 + 1] = i10 + i11;
        iArr2[i12 + 2] = i11;
        this.f9604b = i13;
    }

    public void f(int i3, int i10, int i11, int i12) {
        int i13 = this.f9604b;
        int i14 = i13 + 4;
        int[] iArr = this.f9603a;
        if (i14 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            kotlin.jvm.internal.h.f(iArrCopyOf, "copyOf(this, newSize)");
            this.f9603a = iArrCopyOf;
        }
        int[] iArr2 = this.f9603a;
        iArr2[i13] = i3;
        iArr2[i13 + 1] = i10;
        iArr2[i13 + 2] = i11;
        iArr2[i13 + 3] = i12;
        this.f9604b = i14;
    }

    public void g(int i3, int i10) {
        if (i3 < i10) {
            int i11 = i3 - 3;
            for (int i12 = i3; i12 < i10; i12 += 3) {
                int[] iArr = this.f9603a;
                int i13 = iArr[i12];
                int i14 = iArr[i10];
                if (i13 < i14 || (i13 == i14 && iArr[i12 + 1] <= iArr[i10 + 1])) {
                    i11 += 3;
                    h(i11, i12);
                }
            }
            h(i11 + 3, i10);
            g(i3, i11);
            g(i11 + 6, i10);
        }
    }

    public void h(int i3, int i10) {
        int[] iArr = this.f9603a;
        int i11 = iArr[i3];
        iArr[i3] = iArr[i10];
        iArr[i10] = i11;
        int i12 = i3 + 1;
        int i13 = i10 + 1;
        int i14 = iArr[i12];
        iArr[i12] = iArr[i13];
        iArr[i13] = i14;
        int i15 = i3 + 2;
        int i16 = i10 + 2;
        int i17 = iArr[i15];
        iArr[i15] = iArr[i16];
        iArr[i16] = i17;
    }

    public k(int i3) {
        this.f9603a = new int[i3];
    }
}
