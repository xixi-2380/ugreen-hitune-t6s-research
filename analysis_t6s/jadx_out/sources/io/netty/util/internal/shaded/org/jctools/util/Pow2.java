package io.netty.util.internal.shaded.org.jctools.util;

import androidx.appcompat.widget.d1;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Pow2 {
    public static final int MAX_POW2 = 1073741824;

    public static long align(long j, int i3) {
        if (!isPowerOfTwo(i3)) {
            throw new IllegalArgumentException(B.b(i3, "alignment must be a power of 2:"));
        }
        int i10 = i3 - 1;
        return (j + ((long) i10)) & ((long) (~i10));
    }

    public static boolean isPowerOfTwo(int i3) {
        return (i3 & (i3 + (-1))) == 0;
    }

    public static int roundToPowerOfTwo(int i3) {
        if (i3 > 1073741824) {
            throw new IllegalArgumentException(d1.m(i3, "There is no larger power of 2 int for value:", " since it exceeds 2^31."));
        }
        if (i3 >= 0) {
            return 1 << (32 - Integer.numberOfLeadingZeros(i3 - 1));
        }
        throw new IllegalArgumentException(d1.m(i3, "Given value:", ". Expecting value >= 0."));
    }
}
