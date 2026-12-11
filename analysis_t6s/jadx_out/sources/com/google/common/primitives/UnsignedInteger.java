package com.google.common.primitives;

import com.google.common.base.y;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class UnsignedInteger extends Number implements Comparable<UnsignedInteger> {
    private final int value;
    public static final UnsignedInteger ZERO = fromIntBits(0);
    public static final UnsignedInteger ONE = fromIntBits(1);
    public static final UnsignedInteger MAX_VALUE = fromIntBits(-1);

    private UnsignedInteger(int i3) {
        this.value = i3;
    }

    public static UnsignedInteger fromIntBits(int i3) {
        return new UnsignedInteger(i3);
    }

    public static UnsignedInteger valueOf(long j) {
        y.h((4294967295L & j) == j, "value (%s) is outside the range for an unsigned integer value", j);
        return fromIntBits((int) j);
    }

    public BigInteger bigIntegerValue() {
        return BigInteger.valueOf(longValue());
    }

    public UnsignedInteger dividedBy(UnsignedInteger unsignedInteger) {
        int i3 = this.value;
        unsignedInteger.getClass();
        return fromIntBits((int) ((((long) i3) & 4294967295L) / (4294967295L & ((long) unsignedInteger.value))));
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return longValue();
    }

    public boolean equals(Object obj) {
        return (obj instanceof UnsignedInteger) && this.value == ((UnsignedInteger) obj).value;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return longValue();
    }

    public int hashCode() {
        return this.value;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return ((long) this.value) & 4294967295L;
    }

    public UnsignedInteger minus(UnsignedInteger unsignedInteger) {
        int i3 = this.value;
        unsignedInteger.getClass();
        return fromIntBits(i3 - unsignedInteger.value);
    }

    public UnsignedInteger mod(UnsignedInteger unsignedInteger) {
        int i3 = this.value;
        unsignedInteger.getClass();
        return fromIntBits((int) ((((long) i3) & 4294967295L) % (4294967295L & ((long) unsignedInteger.value))));
    }

    public UnsignedInteger plus(UnsignedInteger unsignedInteger) {
        int i3 = this.value;
        unsignedInteger.getClass();
        return fromIntBits(i3 + unsignedInteger.value);
    }

    public UnsignedInteger times(UnsignedInteger unsignedInteger) {
        int i3 = this.value;
        unsignedInteger.getClass();
        return fromIntBits(i3 * unsignedInteger.value);
    }

    public String toString() {
        return toString(10);
    }

    @Override // java.lang.Comparable
    public int compareTo(UnsignedInteger unsignedInteger) {
        unsignedInteger.getClass();
        return Integer.compare(this.value ^ Integer.MIN_VALUE, unsignedInteger.value ^ Integer.MIN_VALUE);
    }

    public String toString(int i3) {
        return Long.toString(((long) this.value) & 4294967295L, i3);
    }

    public static UnsignedInteger valueOf(String str) {
        return valueOf(str, 10);
    }

    public static UnsignedInteger valueOf(String str, int i3) {
        str.getClass();
        long j = Long.parseLong(str, i3);
        if ((4294967295L & j) == j) {
            return fromIntBits((int) j);
        }
        throw new NumberFormatException("Input " + str + " in base " + i3 + " is not in the range of an unsigned integer");
    }

    public static UnsignedInteger valueOf(BigInteger bigInteger) {
        bigInteger.getClass();
        y.i(bigInteger.signum() >= 0 && bigInteger.bitLength() <= 32, "value (%s) is outside the range for an unsigned integer value", bigInteger);
        return fromIntBits(bigInteger.intValue());
    }
}
