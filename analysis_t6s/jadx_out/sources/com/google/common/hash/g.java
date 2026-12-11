package com.google.common.hash;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    private static final char[] hexDigits = "0123456789abcdef".toCharArray();

    public static int a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        throw new IllegalArgumentException("Illegal hexadecimal character: " + c);
    }

    public static g fromBytes(byte[] bArr) {
        com.google.common.base.y.g(bArr.length >= 1, "A HashCode must contain at least 1 byte.");
        return fromBytesNoCopy((byte[]) bArr.clone());
    }

    public static g fromBytesNoCopy(byte[] bArr) {
        return new HashCode$BytesHashCode(bArr);
    }

    public static g fromInt(int i3) {
        return new HashCode$IntHashCode(i3);
    }

    public static g fromLong(long j) {
        return new HashCode$LongHashCode(j);
    }

    public static g fromString(String str) {
        com.google.common.base.y.i(str.length() >= 2, "input string (%s) must have at least 2 characters", str);
        com.google.common.base.y.i(str.length() % 2 == 0, "input string (%s) must have an even number of characters", str);
        byte[] bArr = new byte[str.length() / 2];
        for (int i3 = 0; i3 < str.length(); i3 += 2) {
            bArr[i3 / 2] = (byte) ((a(str.charAt(i3)) << 4) + a(str.charAt(i3 + 1)));
        }
        return fromBytesNoCopy(bArr);
    }

    public abstract byte[] asBytes();

    public abstract int asInt();

    public abstract long asLong();

    public abstract int bits();

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (bits() == gVar.bits() && equalsSameBits(gVar)) {
                return true;
            }
        }
        return false;
    }

    public abstract boolean equalsSameBits(g gVar);

    public byte[] getBytesInternal() {
        return asBytes();
    }

    public final int hashCode() {
        if (bits() >= 32) {
            return asInt();
        }
        byte[] bytesInternal = getBytesInternal();
        int i3 = bytesInternal[0] & 255;
        for (int i10 = 1; i10 < bytesInternal.length; i10++) {
            i3 |= (bytesInternal[i10] & 255) << (i10 * 8);
        }
        return i3;
    }

    public final String toString() {
        byte[] bytesInternal = getBytesInternal();
        StringBuilder sb2 = new StringBuilder(bytesInternal.length * 2);
        for (byte b10 : bytesInternal) {
            char[] cArr = hexDigits;
            sb2.append(cArr[(b10 >> 4) & 15]);
            sb2.append(cArr[b10 & 15]);
        }
        return sb2.toString();
    }

    public int writeBytesTo(byte[] bArr, int i3, int i10) {
        int[] iArr = {i10, bits() / 8};
        int i11 = iArr[0];
        int i12 = iArr[1];
        if (i12 < i11) {
            i11 = i12;
        }
        com.google.common.base.y.n(i3, i3 + i11, bArr.length);
        writeBytesToImpl(bArr, i3, i11);
        return i11;
    }

    public abstract void writeBytesToImpl(byte[] bArr, int i3, int i10);
}
