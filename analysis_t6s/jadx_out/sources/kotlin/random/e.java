package kotlin.random;

import androidx.appcompat.widget.d1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {
    public static final Random$Default Default = new Random$Default(null);
    private static final e defaultRandom;

    static {
        Integer num = Zb.a.f6802a;
        defaultRandom = num == null || num.intValue() >= 34 ? new p104hc.a() : new b();
    }

    public static /* synthetic */ byte[] nextBytes$default(e eVar, byte[] bArr, int i3, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: nextBytes");
        }
        if ((i11 & 2) != 0) {
            i3 = 0;
        }
        if ((i11 & 4) != 0) {
            i10 = bArr.length;
        }
        return eVar.nextBytes(bArr, i3, i10);
    }

    public abstract int nextBits(int i3);

    public boolean nextBoolean() {
        return nextBits(1) != 0;
    }

    public byte[] nextBytes(byte[] array, int i3, int i10) {
        h.g(array, "array");
        if (i3 < 0 || i3 > array.length || i10 < 0 || i10 > array.length) {
            throw new IllegalArgumentException(D0.c.m(androidx.media3.common.d.l(i3, i10, "fromIndex (", ") or toIndex (", ") are out of range: 0.."), array.length, '.').toString());
        }
        if (i3 > i10) {
            throw new IllegalArgumentException(d1.l(i3, i10, "fromIndex (", ") must be not greater than toIndex (", ").").toString());
        }
        int i11 = (i10 - i3) / 4;
        for (int i12 = 0; i12 < i11; i12++) {
            int iNextInt = nextInt();
            array[i3] = (byte) iNextInt;
            array[i3 + 1] = (byte) (iNextInt >>> 8);
            array[i3 + 2] = (byte) (iNextInt >>> 16);
            array[i3 + 3] = (byte) (iNextInt >>> 24);
            i3 += 4;
        }
        int i13 = i10 - i3;
        int iNextBits = nextBits(i13 * 8);
        for (int i14 = 0; i14 < i13; i14++) {
            array[i3 + i14] = (byte) (iNextBits >>> (i14 * 8));
        }
        return array;
    }

    public double nextDouble() {
        return ((((long) nextBits(26)) << 27) + ((long) nextBits(27))) / 9.007199254740992E15d;
    }

    public float nextFloat() {
        return nextBits(24) / 1.6777216E7f;
    }

    public abstract int nextInt();

    public int nextInt(int i3) {
        return nextInt(0, i3);
    }

    public long nextLong() {
        return (((long) nextInt()) << 32) + ((long) nextInt());
    }

    public double nextDouble(double d10) {
        return nextDouble(0.0d, d10);
    }

    public int nextInt(int i3, int i10) {
        int iNextInt;
        int i11;
        int iNextBits;
        if (i10 <= i3) {
            throw new IllegalArgumentException(com.bumptech.glide.d.h(Integer.valueOf(i3), Integer.valueOf(i10)).toString());
        }
        int i12 = i10 - i3;
        if (i12 > 0 || i12 == Integer.MIN_VALUE) {
            if (((-i12) & i12) == i12) {
                iNextBits = nextBits(31 - Integer.numberOfLeadingZeros(i12));
            } else {
                do {
                    iNextInt = nextInt() >>> 1;
                    i11 = iNextInt % i12;
                } while ((i12 - 1) + (iNextInt - i11) < 0);
                iNextBits = i11;
            }
            return i3 + iNextBits;
        }
        while (true) {
            int iNextInt2 = nextInt();
            if (i3 <= iNextInt2 && iNextInt2 < i10) {
                return iNextInt2;
            }
        }
    }

    public long nextLong(long j) {
        return nextLong(0L, j);
    }

    public double nextDouble(double d10, double d11) {
        double dNextDouble;
        if (d11 > d10) {
            double d12 = d11 - d10;
            if (Double.isInfinite(d12) && Math.abs(d10) <= Double.MAX_VALUE && Math.abs(d11) <= Double.MAX_VALUE) {
                double d13 = 2;
                double dNextDouble2 = ((d11 / d13) - (d10 / d13)) * nextDouble();
                dNextDouble = d10 + dNextDouble2 + dNextDouble2;
            } else {
                dNextDouble = d10 + (nextDouble() * d12);
            }
            return dNextDouble >= d11 ? Math.nextAfter(d11, Double.NEGATIVE_INFINITY) : dNextDouble;
        }
        throw new IllegalArgumentException(com.bumptech.glide.d.h(Double.valueOf(d10), Double.valueOf(d11)).toString());
    }

    public long nextLong(long j, long j2) {
        long jNextLong;
        long j3;
        long jNextBits;
        int iNextInt;
        if (j2 <= j) {
            throw new IllegalArgumentException(com.bumptech.glide.d.h(Long.valueOf(j), Long.valueOf(j2)).toString());
        }
        long j9 = j2 - j;
        if (j9 > 0) {
            if (((-j9) & j9) == j9) {
                int i3 = (int) j9;
                int i10 = (int) (j9 >>> 32);
                if (i3 != 0) {
                    iNextInt = nextBits(31 - Integer.numberOfLeadingZeros(i3));
                } else if (i10 == 1) {
                    iNextInt = nextInt();
                } else {
                    jNextBits = (((long) nextBits(31 - Integer.numberOfLeadingZeros(i10))) << 32) + (((long) nextInt()) & 4294967295L);
                }
                jNextBits = ((long) iNextInt) & 4294967295L;
            } else {
                do {
                    jNextLong = nextLong() >>> 1;
                    j3 = jNextLong % j9;
                } while ((j9 - 1) + (jNextLong - j3) < 0);
                jNextBits = j3;
            }
            return j + jNextBits;
        }
        while (true) {
            long jNextLong2 = nextLong();
            if (j <= jNextLong2 && jNextLong2 < j2) {
                return jNextLong2;
            }
        }
    }

    public byte[] nextBytes(byte[] array) {
        h.g(array, "array");
        return nextBytes(array, 0, array.length);
    }

    public byte[] nextBytes(int i3) {
        return nextBytes(new byte[i3]);
    }
}
