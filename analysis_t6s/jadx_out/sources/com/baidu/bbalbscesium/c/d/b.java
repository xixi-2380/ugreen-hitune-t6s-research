package com.baidu.bbalbscesium.c.d;

import java.math.BigInteger;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SecureRandom f15858a = new SecureRandom();

    public static int a(BigInteger bigInteger) {
        return (bigInteger.bitLength() + 7) >> 3;
    }

    private static BigInteger a(byte[] bArr, BigInteger bigInteger) throws BadPaddingException {
        BigInteger bigInteger2 = new BigInteger(1, bArr);
        if (bigInteger2.compareTo(bigInteger) < 0) {
            return bigInteger2;
        }
        throw new BadPaddingException("Message is larger than modulus");
    }

    private static byte[] a(BigInteger bigInteger, int i3) {
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        if (length == i3) {
            return byteArray;
        }
        if (length == i3 + 1 && byteArray[0] == 0) {
            byte[] bArr = new byte[i3];
            System.arraycopy(byteArray, 1, bArr, 0, i3);
            return bArr;
        }
        if (length >= i3) {
            return null;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(byteArray, 0, bArr2, i3 - length, length);
        return bArr2;
    }

    public static byte[] a(byte[] bArr, int i3, int i10) {
        if (i3 == 0 && i10 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i3, bArr2, 0, i10);
        return bArr2;
    }

    public static byte[] a(byte[] bArr, d dVar) {
        return a(bArr, dVar.a(), dVar.b());
    }

    private static byte[] a(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        return a(a(bArr, bigInteger).modPow(bigInteger2, bigInteger), a(bigInteger));
    }
}
