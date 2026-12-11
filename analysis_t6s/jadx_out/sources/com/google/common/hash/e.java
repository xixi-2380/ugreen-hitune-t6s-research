package com.google.common.hash;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLongArray f22004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f22005b;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    public e(long j) {
        com.google.common.base.y.g(j > 0, "data length is zero!");
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        long j2 = j / 64;
        long j3 = j - (64 * j2);
        if (j3 != 0) {
            int i3 = ((int) ((j ^ 64) >> 63)) | 1;
            switch (com.google.common.math.h.f22034a[roundingMode.ordinal()]) {
                case 1:
                    p289y3.a.o(j3 == 0);
                    break;
                case 2:
                    break;
                case 3:
                    if (i3 < 0) {
                        j2 += (long) i3;
                    }
                    break;
                case 4:
                    j2 += (long) i3;
                    break;
                case 5:
                    if (i3 > 0) {
                        j2 += (long) i3;
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    long jAbs = Math.abs(j3);
                    long jAbs2 = jAbs - (Math.abs(64L) - jAbs);
                    if (jAbs2 == 0) {
                        RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                        RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    } else if (jAbs2 > 0) {
                        j2 += (long) i3;
                    }
                    break;
                default:
                    throw new AssertionError();
            }
        }
        this.f22004a = new AtomicLongArray(com.google.common.primitives.h.a(j2));
        this.f22005b = (o) r.f22009a.get();
    }

    public static long[] e(AtomicLongArray atomicLongArray) {
        int length = atomicLongArray.length();
        long[] jArr = new long[length];
        for (int i3 = 0; i3 < length; i3++) {
            jArr[i3] = atomicLongArray.get(i3);
        }
        return jArr;
    }

    public final long a() {
        return ((long) this.f22004a.length()) * 64;
    }

    public final boolean b(long j) {
        return ((1 << ((int) j)) & this.f22004a.get((int) (j >>> 6))) != 0;
    }

    public final void c(int i3, long j) {
        while (true) {
            long j2 = this.f22004a.get(i3);
            long j3 = j2 | j;
            if (j2 == j3) {
                return;
            }
            int i10 = i3;
            if (this.f22004a.compareAndSet(i10, j2, j3)) {
                this.f22005b.add(Long.bitCount(j3) - Long.bitCount(j2));
                return;
            }
            i3 = i10;
        }
    }

    public final boolean d(long j) {
        long j2;
        long j3;
        if (b(j)) {
            return false;
        }
        int i3 = (int) (j >>> 6);
        long j9 = 1 << ((int) j);
        do {
            j2 = this.f22004a.get(i3);
            j3 = j2 | j9;
            if (j2 == j3) {
                return false;
            }
        } while (!this.f22004a.compareAndSet(i3, j2, j3));
        this.f22005b.increment();
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return Arrays.equals(e(this.f22004a), e(((e) obj).f22004a));
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(e(this.f22004a));
    }

    public e(long[] jArr) {
        com.google.common.base.y.g(jArr.length > 0, "data length is zero!");
        this.f22004a = new AtomicLongArray(jArr);
        this.f22005b = (o) r.f22009a.get();
        long jBitCount = 0;
        for (long j : jArr) {
            jBitCount += (long) Long.bitCount(j);
        }
        this.f22005b.add(jBitCount);
    }
}
