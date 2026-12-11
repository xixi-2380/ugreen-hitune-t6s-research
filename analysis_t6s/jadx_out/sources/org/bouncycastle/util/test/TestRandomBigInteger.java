package org.bouncycastle.util.test;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class TestRandomBigInteger extends FixedSecureRandom {
    public TestRandomBigInteger(int i3, byte[] bArr) {
        super(new c[]{new a(FixedSecureRandom.expandToBitLength(i3, bArr))});
    }

    public TestRandomBigInteger(String str) {
        this(str, 10);
    }

    public TestRandomBigInteger(String str, int i3) {
        BigInteger bigInteger = new BigInteger(str, i3);
        BigInteger bigInteger2 = org.bouncycastle.util.b.f36690a;
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] == 0 && byteArray.length != 1) {
            int length = byteArray.length - 1;
            byte[] bArr = new byte[length];
            System.arraycopy(byteArray, 1, bArr, 0, length);
            byteArray = bArr;
        }
        super(new c[]{new a(byteArray)});
    }

    public TestRandomBigInteger(byte[] bArr) {
        super(new c[]{new a(bArr)});
    }
}
