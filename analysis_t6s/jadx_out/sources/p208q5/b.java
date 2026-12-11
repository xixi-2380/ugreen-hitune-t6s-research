package p208q5;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37402b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f37403d;

    public b(int i3, int i10) {
        if (i3 < 1 || i10 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f37401a = i3;
        this.f37402b = i10;
        int i11 = (i3 + 31) / 32;
        this.c = i11;
        this.f37403d = new int[i11 * i10];
    }

    public final void b(int i3, int i10) {
        int i11 = (i3 / 32) + (i10 * this.c);
        int[] iArr = this.f37403d;
        iArr[i11] = (1 << (i3 & 31)) ^ iArr[i11];
    }

    public final boolean c(int i3, int i10) {
        return ((this.f37403d[(i3 / 32) + (i10 * this.c)] >>> (i3 & 31)) & 1) != 0;
    }

    public final Object clone() {
        int i3 = this.f37401a;
        int i10 = this.f37402b;
        int i11 = this.c;
        int[] iArr = (int[]) this.f37403d.clone();
        b bVar = new b();
        bVar.f37401a = i3;
        bVar.f37402b = i10;
        bVar.c = i11;
        bVar.f37403d = iArr;
        return bVar;
    }

    public final int[] d() {
        int length = this.f37403d.length - 1;
        while (length >= 0 && this.f37403d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i3 = this.c;
        int i10 = length / i3;
        int i11 = (length % i3) * 32;
        int i12 = 31;
        while ((this.f37403d[length] >>> i12) == 0) {
            i12--;
        }
        return new int[]{i11 + i12, i10};
    }

    public final a e(a aVar, int i3) {
        int i10 = aVar.f37400b;
        int i11 = this.f37401a;
        if (i10 < i11) {
            aVar = new a(i11);
        } else {
            int length = aVar.f37399a.length;
            for (int i12 = 0; i12 < length; i12++) {
                aVar.f37399a[i12] = 0;
            }
        }
        int i13 = i3 * this.c;
        for (int i14 = 0; i14 < this.c; i14++) {
            aVar.f37399a[(i14 * 32) / 32] = this.f37403d[i13 + i14];
        }
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f37401a == bVar.f37401a && this.f37402b == bVar.f37402b && this.c == bVar.c && Arrays.equals(this.f37403d, bVar.f37403d);
    }

    public final int[] f() {
        int[] iArr;
        int i3 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f37403d;
            if (i10 >= iArr.length || iArr[i10] != 0) {
                break;
            }
            i10++;
        }
        if (i10 == iArr.length) {
            return null;
        }
        int i11 = this.c;
        int i12 = i10 / i11;
        int i13 = (i10 % i11) * 32;
        while ((iArr[i10] << (31 - i3)) == 0) {
            i3++;
        }
        return new int[]{i13 + i3, i12};
    }

    public final void g() {
        a aVar = new a(this.f37401a);
        a aVar2 = new a(this.f37401a);
        int i3 = (this.f37402b + 1) / 2;
        for (int i10 = 0; i10 < i3; i10++) {
            aVar = e(aVar, i10);
            int i11 = (this.f37402b - 1) - i10;
            aVar2 = e(aVar2, i11);
            aVar.f();
            aVar2.f();
            int[] iArr = aVar2.f37399a;
            int[] iArr2 = this.f37403d;
            int i12 = this.c;
            System.arraycopy(iArr, 0, iArr2, i10 * i12, i12);
            int[] iArr3 = aVar.f37399a;
            int[] iArr4 = this.f37403d;
            int i13 = this.c;
            System.arraycopy(iArr3, 0, iArr4, i11 * i13, i13);
        }
    }

    public final void h() {
        int i3 = this.f37402b;
        int i10 = this.f37401a;
        int i11 = (i3 + 31) / 32;
        int[] iArr = new int[i11 * i10];
        for (int i12 = 0; i12 < this.f37402b; i12++) {
            for (int i13 = 0; i13 < this.f37401a; i13++) {
                if (((this.f37403d[(i13 / 32) + (this.c * i12)] >>> (i13 & 31)) & 1) != 0) {
                    int i14 = (i12 / 32) + (((i10 - 1) - i13) * i11);
                    iArr[i14] = iArr[i14] | (1 << (i12 & 31));
                }
            }
        }
        this.f37401a = i3;
        this.f37402b = i10;
        this.c = i11;
        this.f37403d = iArr;
    }

    public final int hashCode() {
        int i3 = this.f37401a;
        return Arrays.hashCode(this.f37403d) + (((((((i3 * 31) + i3) * 31) + this.f37402b) * 31) + this.c) * 31);
    }

    public final void i(int i3, int i10) {
        int i11 = (i3 / 32) + (i10 * this.c);
        int[] iArr = this.f37403d;
        iArr[i11] = (1 << (i3 & 31)) | iArr[i11];
    }

    public final void j(int i3, int i10, int i11, int i12) {
        if (i10 < 0 || i3 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i12 < 1 || i11 < 1) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i13 = i11 + i3;
        int i14 = i12 + i10;
        if (i14 > this.f37402b || i13 > this.f37401a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i10 < i14) {
            int i15 = this.c * i10;
            for (int i16 = i3; i16 < i13; i16++) {
                int[] iArr = this.f37403d;
                int i17 = (i16 / 32) + i15;
                iArr[i17] = iArr[i17] | (1 << (i16 & 31));
            }
            i10++;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder((this.f37401a + 1) * this.f37402b);
        for (int i3 = 0; i3 < this.f37402b; i3++) {
            for (int i10 = 0; i10 < this.f37401a; i10++) {
                sb2.append(c(i10, i3) ? "X " : "  ");
            }
            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        return sb2.toString();
    }
}
