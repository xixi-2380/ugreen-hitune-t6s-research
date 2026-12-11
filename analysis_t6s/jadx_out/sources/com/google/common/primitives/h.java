package com.google.common.primitives;

import com.google.common.base.y;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class h {
    public static int a(long j) {
        int i3 = (int) j;
        y.h(((long) i3) == j, "Out of range: %s", j);
        return i3;
    }

    public static int b(long j, long j2) {
        return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
    }

    public static int c(int i3, int i10) {
        y.d(i10, 1073741823, "min (%s) must be less than or equal to max (%s)", i10 <= 1073741823);
        return Math.min(Math.max(i3, i10), 1073741823);
    }

    public static long d(long j, long j2) {
        if (j2 < 0) {
            return b(j, j2) < 0 ? 0L : 1L;
        }
        if (j >= 0) {
            return j / j2;
        }
        long j3 = ((j >>> 1) / j2) << 1;
        return j3 + ((long) (b(j - (j3 * j2), j2) < 0 ? 0 : 1));
    }

    public static long e(byte b10, byte b11, byte b12, byte b13, byte b14, byte b15, byte b16, byte b17) {
        return ((((long) b11) & 255) << 48) | ((((long) b10) & 255) << 56) | ((((long) b12) & 255) << 40) | ((((long) b13) & 255) << 32) | ((((long) b14) & 255) << 24) | ((((long) b15) & 255) << 16) | ((((long) b16) & 255) << 8) | (((long) b17) & 255);
    }

    public static int f(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static long g(long j, long j2) {
        if (j2 < 0) {
            return b(j, j2) < 0 ? j : j - j2;
        }
        if (j >= 0) {
            return j % j2;
        }
        long j3 = j - ((((j >>> 1) / j2) << 1) * j2);
        if (b(j3, j2) < 0) {
            j2 = 0;
        }
        return j3 - j2;
    }

    public static int h(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static int[] i(Collection collection) {
        if (collection instanceof Ints$IntArrayAsList) {
            return ((Ints$IntArrayAsList) collection).toIntArray();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            Object obj = array[i3];
            obj.getClass();
            iArr[i3] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static String j(int i3, long j) {
        y.e(i3, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", i3 >= 2 && i3 <= 36);
        if (j == 0) {
            return "0";
        }
        if (j > 0) {
            return Long.toString(j, i3);
        }
        int i10 = 64;
        char[] cArr = new char[64];
        int i11 = i3 - 1;
        if ((i3 & i11) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i3);
            do {
                i10--;
                cArr[i10] = Character.forDigit(((int) j) & i11, i3);
                j >>>= iNumberOfTrailingZeros;
            } while (j != 0);
        } else {
            long jD = (i3 & 1) == 0 ? (j >>> 1) / ((long) (i3 >>> 1)) : d(j, i3);
            long j2 = i3;
            int i12 = 63;
            cArr[63] = Character.forDigit((int) (j - (jD * j2)), i3);
            while (jD > 0) {
                i12--;
                cArr[i12] = Character.forDigit((int) (jD % j2), i3);
                jD /= j2;
            }
            i10 = i12;
        }
        return new String(cArr, i10, 64 - i10);
    }
}
