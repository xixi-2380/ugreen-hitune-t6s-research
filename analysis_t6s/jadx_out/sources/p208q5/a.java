package p208q5;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f37399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37400b;

    public a(int i3) {
        this.f37400b = i3;
        this.f37399a = new int[(i3 + 31) / 32];
    }

    public final boolean b(int i3) {
        return ((1 << (i3 & 31)) & this.f37399a[i3 / 32]) != 0;
    }

    public final int c(int i3) {
        int i10 = this.f37400b;
        if (i3 >= i10) {
            return i10;
        }
        int i11 = i3 / 32;
        int i12 = (-(1 << (i3 & 31))) & this.f37399a[i11];
        while (i12 == 0) {
            i11++;
            int[] iArr = this.f37399a;
            if (i11 == iArr.length) {
                return i10;
            }
            i12 = iArr[i11];
        }
        return Math.min(Integer.numberOfTrailingZeros(i12) + (i11 * 32), i10);
    }

    public final Object clone() {
        int[] iArr = (int[]) this.f37399a.clone();
        int i3 = this.f37400b;
        a aVar = new a();
        aVar.f37399a = iArr;
        aVar.f37400b = i3;
        return aVar;
    }

    public final int d(int i3) {
        int i10 = this.f37400b;
        if (i3 >= i10) {
            return i10;
        }
        int i11 = i3 / 32;
        int i12 = (-(1 << (i3 & 31))) & (~this.f37399a[i11]);
        while (i12 == 0) {
            i11++;
            int[] iArr = this.f37399a;
            if (i11 == iArr.length) {
                return i10;
            }
            i12 = ~iArr[i11];
        }
        return Math.min(Integer.numberOfTrailingZeros(i12) + (i11 * 32), i10);
    }

    public final boolean e(int i3, int i10) {
        if (i10 < i3 || i3 < 0 || i10 > this.f37400b) {
            throw new IllegalArgumentException();
        }
        if (i10 != i3) {
            int i11 = i10 - 1;
            int i12 = i3 / 32;
            int i13 = i11 / 32;
            int i14 = i12;
            while (i14 <= i13) {
                if ((((2 << (i14 >= i13 ? 31 & i11 : 31)) - (1 << (i14 > i12 ? 0 : i3 & 31))) & this.f37399a[i14]) != 0) {
                    return false;
                }
                i14++;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f37400b == aVar.f37400b && Arrays.equals(this.f37399a, aVar.f37399a);
    }

    public final void f() {
        int[] iArr = new int[this.f37399a.length];
        int i3 = this.f37400b;
        int i10 = (i3 - 1) / 32;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i10 - i12] = Integer.reverse(this.f37399a[i12]);
        }
        int i13 = i11 * 32;
        if (i3 != i13) {
            int i14 = i13 - i3;
            int i15 = iArr[0] >>> i14;
            for (int i16 = 1; i16 < i11; i16++) {
                int i17 = iArr[i16];
                iArr[i16 - 1] = i15 | (i17 << (32 - i14));
                i15 = i17 >>> i14;
            }
            iArr[i10] = i15;
        }
        this.f37399a = iArr;
    }

    public final void g(int i3) {
        int[] iArr = this.f37399a;
        int i10 = i3 / 32;
        iArr[i10] = (1 << (i3 & 31)) | iArr[i10];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f37399a) + (this.f37400b * 31);
    }

    public final String toString() {
        int i3 = this.f37400b;
        StringBuilder sb2 = new StringBuilder((i3 / 8) + i3 + 1);
        for (int i10 = 0; i10 < i3; i10++) {
            if ((i10 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(b(i10) ? 'X' : '.');
        }
        return sb2.toString();
    }
}
