package org.conscrypt;

import androidx.appcompat.widget.d1;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class Preconditions {
    private Preconditions() {
    }

    private static String badPositionIndex(int i3, int i10, String str) {
        if (i3 < 0) {
            return str + " (" + i3 + ") must not be negative";
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(B.b(i10, "negative size: "));
        }
        return str + " (" + i3 + ") must not be greater than size (" + i10 + ")";
    }

    private static String badPositionIndexes(int i3, int i10, int i11) {
        if (i3 < 0 || i3 > i11) {
            return badPositionIndex(i3, i11, "start index");
        }
        return (i10 < 0 || i10 > i11) ? badPositionIndex(i10, i11, "end index") : d1.l(i10, i3, "end index (", ") must not be less than start index (", ")");
    }

    public static void checkArgument(boolean z10, String str) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    public static <T> T checkNotNull(T t3, String str) {
        if (t3 != null) {
            return t3;
        }
        throw new NullPointerException(str);
    }

    public static void checkPositionIndexes(int i3, int i10, int i11) {
        if (i3 < 0 || i10 < i3 || i10 > i11) {
            throw new IndexOutOfBoundsException(badPositionIndexes(i3, i10, i11));
        }
    }

    public static void checkArgument(boolean z10, String str, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(String.format(str, obj));
        }
    }
}
