package kotlin.collections;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: kotlin.collections.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1933c {
    public static void a(int i3, int i10, int i11) {
        if (i3 < 0 || i10 > i11) {
            StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "startIndex: ", ", endIndex: ", ", size: ");
            sbL.append(i11);
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        if (i3 > i10) {
            throw new IllegalArgumentException(d1.k(i3, i10, "startIndex: ", " > endIndex: "));
        }
    }

    public static void b(int i3, int i10) {
        if (i3 < 0 || i3 >= i10) {
            throw new IndexOutOfBoundsException(d1.k(i3, i10, "index: ", ", size: "));
        }
    }

    public static void c(int i3, int i10) {
        if (i3 < 0 || i3 > i10) {
            throw new IndexOutOfBoundsException(d1.k(i3, i10, "index: ", ", size: "));
        }
    }

    public static void d(int i3, int i10, int i11) {
        if (i3 < 0 || i10 > i11) {
            StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "fromIndex: ", ", toIndex: ", ", size: ");
            sbL.append(i11);
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        if (i3 > i10) {
            throw new IllegalArgumentException(d1.k(i3, i10, "fromIndex: ", " > toIndex: "));
        }
    }

    public static int e(int i3, int i10) {
        int i11 = i3 + (i3 >> 1);
        if (i11 - i10 < 0) {
            i11 = i10;
        }
        if (i11 - 2147483639 > 0) {
            return i10 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        return i11;
    }
}
