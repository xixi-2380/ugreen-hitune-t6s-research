package com.google.common.primitives;

import com.google.common.base.y;
import java.io.Serializable;
import java.math.BigInteger;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class UnsignedLong extends Number implements Comparable<UnsignedLong>, Serializable {
    private static final long UNSIGNED_MASK = Long.MAX_VALUE;
    private final long value;
    public static final UnsignedLong ZERO = new UnsignedLong(0);
    public static final UnsignedLong ONE = new UnsignedLong(1);
    public static final UnsignedLong MAX_VALUE = new UnsignedLong(-1);

    private UnsignedLong(long j) {
        this.value = j;
    }

    public static UnsignedLong fromLongBits(long j) {
        return new UnsignedLong(j);
    }

    public static UnsignedLong valueOf(long j) {
        y.h(j >= 0, "value (%s) is outside the range for an unsigned long value", j);
        return fromLongBits(j);
    }

    public BigInteger bigIntegerValue() {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(this.value & UNSIGNED_MASK);
        return this.value < 0 ? bigIntegerValueOf.setBit(63) : bigIntegerValueOf;
    }

    public UnsignedLong dividedBy(UnsignedLong unsignedLong) {
        long j = this.value;
        unsignedLong.getClass();
        return fromLongBits(h.d(j, unsignedLong.value));
    }

    @Override // java.lang.Number
    public double doubleValue() {
        long j = this.value;
        if (j >= 0) {
            return j;
        }
        return ((j & 1) | (j >>> 1)) * 2.0d;
    }

    public boolean equals(Object obj) {
        return (obj instanceof UnsignedLong) && this.value == ((UnsignedLong) obj).value;
    }

    @Override // java.lang.Number
    public float floatValue() {
        long j = this.value;
        if (j >= 0) {
            return j;
        }
        return ((j & 1) | (j >>> 1)) * 2.0f;
    }

    public int hashCode() {
        return h.f(this.value);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    public UnsignedLong minus(UnsignedLong unsignedLong) {
        long j = this.value;
        unsignedLong.getClass();
        return fromLongBits(j - unsignedLong.value);
    }

    public UnsignedLong mod(UnsignedLong unsignedLong) {
        long j = this.value;
        unsignedLong.getClass();
        return fromLongBits(h.g(j, unsignedLong.value));
    }

    public UnsignedLong plus(UnsignedLong unsignedLong) {
        long j = this.value;
        unsignedLong.getClass();
        return fromLongBits(j + unsignedLong.value);
    }

    public UnsignedLong times(UnsignedLong unsignedLong) {
        long j = this.value;
        unsignedLong.getClass();
        return fromLongBits(j * unsignedLong.value);
    }

    public String toString() {
        return h.j(10, this.value);
    }

    @Override // java.lang.Comparable
    public int compareTo(UnsignedLong unsignedLong) {
        unsignedLong.getClass();
        return h.b(this.value, unsignedLong.value);
    }

    public static UnsignedLong valueOf(String str) {
        return valueOf(str, 10);
    }

    public String toString(int i3) {
        return h.j(i3, this.value);
    }

    public static UnsignedLong valueOf(String str, int i3) {
        str.getClass();
        if (str.length() == 0) {
            throw new NumberFormatException("empty string");
        }
        if (i3 >= 2 && i3 <= 36) {
            int i10 = k.c[i3] - 1;
            long j = 0;
            for (int i11 = 0; i11 < str.length(); i11++) {
                int iDigit = Character.digit(str.charAt(i11), i3);
                if (iDigit == -1) {
                    throw new NumberFormatException(str);
                }
                if (i11 > i10) {
                    if (j >= 0) {
                        long j2 = k.f22044a[i3];
                        if (j >= j2 && (j > j2 || iDigit > k.f22045b[i3])) {
                        }
                    }
                    throw new NumberFormatException("Too large for unsigned long: ".concat(str));
                }
                j = (j * ((long) i3)) + ((long) iDigit);
            }
            return fromLongBits(j);
        }
        throw new NumberFormatException(B.b(i3, "illegal radix: "));
    }

    public static UnsignedLong valueOf(BigInteger bigInteger) {
        bigInteger.getClass();
        y.i(bigInteger.signum() >= 0 && bigInteger.bitLength() <= 64, "value (%s) is outside the range for an unsigned long value", bigInteger);
        return fromLongBits(bigInteger.longValue());
    }
}
