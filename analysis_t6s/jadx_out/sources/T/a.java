package T;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f4776b = {18, 20, 17, 15};
    public static final int[] c = {65535, 262143, 32767, 8191};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f4777d = {32767, 8191, 65535, 262143};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4778a;

    public /* synthetic */ a(long j) {
        this.f4778a = j;
    }

    public static final long a(int i3, int i10, int i11, int i12) {
        if (i11 < 0 || i3 < 0) {
            throw new IllegalArgumentException(d1.l(i11, i3, "minHeight(", ") and minWidth(", ") must be >= 0").toString());
        }
        if (i10 < i3 && i10 != Integer.MAX_VALUE) {
            throw new IllegalArgumentException(("maxWidth(" + i10 + ") must be >= minWidth(" + i3 + ')').toString());
        }
        if (i12 >= i11 || i12 == Integer.MAX_VALUE) {
            return p192p2.d.b(i3, i10, i11, i12);
        }
        throw new IllegalArgumentException(("maxHeight(" + i12 + ") must be >= minHeight(" + i11 + ')').toString());
    }

    public static /* synthetic */ long b(int i3, long j, int i10, int i11, int i12, int i13) {
        if ((i13 & 1) != 0) {
            i3 = k(j);
        }
        if ((i13 & 2) != 0) {
            i10 = i(j);
        }
        if ((i13 & 4) != 0) {
            i11 = j(j);
        }
        if ((i13 & 8) != 0) {
            i12 = h(j);
        }
        return a(i3, i10, i11, i12);
    }

    public static final boolean c(long j, long j2) {
        return j == j2;
    }

    public static final boolean d(long j) {
        int i3 = (int) (3 & j);
        return (((int) (j >> (f4776b[i3] + 31))) & f4777d[i3]) != 0;
    }

    public static final boolean e(long j) {
        return (((int) (j >> 33)) & c[(int) (3 & j)]) != 0;
    }

    public static final boolean f(long j) {
        return h(j) == j(j);
    }

    public static final boolean g(long j) {
        return i(j) == k(j);
    }

    public static final int h(long j) {
        int i3 = (int) (3 & j);
        int i10 = ((int) (j >> (f4776b[i3] + 31))) & f4777d[i3];
        if (i10 == 0) {
            return Integer.MAX_VALUE;
        }
        return i10 - 1;
    }

    public static final int i(long j) {
        int i3 = ((int) (j >> 33)) & c[(int) (3 & j)];
        if (i3 == 0) {
            return Integer.MAX_VALUE;
        }
        return i3 - 1;
    }

    public static final int j(long j) {
        int i3 = (int) (3 & j);
        return ((int) (j >> f4776b[i3])) & f4777d[i3];
    }

    public static final int k(long j) {
        return ((int) (j >> 2)) & c[(int) (3 & j)];
    }

    public static String l(long j) {
        int i3 = i(j);
        String strValueOf = i3 == Integer.MAX_VALUE ? "Infinity" : String.valueOf(i3);
        int iH = h(j);
        String strValueOf2 = iH != Integer.MAX_VALUE ? String.valueOf(iH) : "Infinity";
        StringBuilder sb2 = new StringBuilder("Constraints(minWidth = ");
        sb2.append(k(j));
        sb2.append(", maxWidth = ");
        sb2.append(strValueOf);
        sb2.append(", minHeight = ");
        sb2.append(j(j));
        sb2.append(", maxHeight = ");
        return androidx.compose.foundation.text.o.t(sb2, strValueOf2, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f4778a == ((a) obj).f4778a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4778a);
    }

    public final String toString() {
        return l(this.f4778a);
    }
}
