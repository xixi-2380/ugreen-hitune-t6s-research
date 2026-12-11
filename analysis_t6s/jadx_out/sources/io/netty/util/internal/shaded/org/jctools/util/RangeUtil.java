package io.netty.util.internal.shaded.org.jctools.util;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class RangeUtil {
    public static int checkGreaterThanOrEqual(int i3, int i10, String str) {
        if (i3 >= i10) {
            return i3;
        }
        throw new IllegalArgumentException(str + ": " + i3 + " (expected: >= " + i10 + ')');
    }

    public static int checkLessThan(int i3, int i10, String str) {
        if (i3 < i10) {
            return i3;
        }
        throw new IllegalArgumentException(str + ": " + i3 + " (expected: < " + i10 + ')');
    }

    public static int checkLessThanOrEqual(int i3, long j, String str) {
        if (i3 <= j) {
            return i3;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(": ");
        sb2.append(i3);
        sb2.append(" (expected: <= ");
        throw new IllegalArgumentException(d1.s(sb2, j, ')'));
    }

    public static long checkPositive(long j, String str) {
        if (j > 0) {
            return j;
        }
        throw new IllegalArgumentException(str + ": " + j + " (expected: > 0)");
    }

    public static int checkPositiveOrZero(int i3, String str) {
        if (i3 >= 0) {
            return i3;
        }
        throw new IllegalArgumentException(str + ": " + i3 + " (expected: >= 0)");
    }
}
