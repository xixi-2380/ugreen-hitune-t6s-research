package io.netty.util.internal;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class MathUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    private MathUtil() {
    }

    public static int compare(int i3, int i10) {
        if (i3 < i10) {
            return -1;
        }
        return i3 > i10 ? 1 : 0;
    }

    public static int findNextPositivePowerOfTwo(int i3) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i3 - 1));
    }

    public static boolean isOutOfBounds(int i3, int i10, int i11) {
        int i12 = i3 | i10;
        int i13 = i3 + i10;
        return ((i12 | i13) | (i11 - i13)) < 0;
    }

    public static int safeFindNextPositivePowerOfTwo(int i3) {
        if (i3 <= 0) {
            return 1;
        }
        return i3 >= 1073741824 ? Pow2.MAX_POW2 : findNextPositivePowerOfTwo(i3);
    }

    public static int compare(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j > j2 ? 1 : 0;
    }
}
