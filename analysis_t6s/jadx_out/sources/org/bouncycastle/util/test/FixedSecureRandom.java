package org.bouncycastle.util.test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.Provider;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class FixedSecureRandom extends SecureRandom {
    private static final boolean isAndroidStyle;
    private static final boolean isClasspathStyle;
    private static final boolean isRegularStyle;
    private byte[] _data;
    private int _index;
    private static BigInteger REGULAR = new BigInteger("01020304ffffffff0506070811111111", 16);
    private static BigInteger ANDROID = new BigInteger("1111111105060708ffffffff01020304", 16);
    private static BigInteger CLASSPATH = new BigInteger("3020104ffffffff05060708111111", 16);

    public static class DummyProvider extends Provider {
        public DummyProvider() {
            super("BCFIPS_FIXED_RNG", 1.0d, "BCFIPS Fixed Secure Random Provider");
        }
    }

    public static class RandomChecker extends SecureRandom {
        byte[] data;
        int index;

        public RandomChecker() {
            super(null, new DummyProvider());
            this.data = se.b.a("01020304ffffffff0506070811111111");
            this.index = 0;
        }

        @Override // java.security.SecureRandom, java.util.Random
        public void nextBytes(byte[] bArr) {
            System.arraycopy(this.data, this.index, bArr, 0, bArr.length);
            this.index += bArr.length;
        }
    }

    static {
        BigInteger bigInteger = new BigInteger(128, new RandomChecker());
        BigInteger bigInteger2 = new BigInteger(120, new RandomChecker());
        isAndroidStyle = bigInteger.equals(ANDROID);
        isRegularStyle = bigInteger.equals(REGULAR);
        isClasspathStyle = bigInteger2.equals(CLASSPATH);
    }

    public FixedSecureRandom(byte[] bArr) {
        this(new c[]{new b(bArr)});
    }

    private static b[] buildDataArray(byte[][] bArr) {
        b[] bVarArr = new b[bArr.length];
        for (int i3 = 0; i3 != bArr.length; i3++) {
            bVarArr[i3] = new b(bArr[i3]);
        }
        return bVarArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] expandToBitLength(int i3, byte[] bArr) {
        int i10;
        int i11;
        int i12 = (i3 + 7) / 8;
        if (i12 <= bArr.length) {
            if (isAndroidStyle && i3 < bArr.length * 8 && (i10 = i3 % 8) != 0) {
                org.bouncycastle.util.d.n(org.bouncycastle.util.d.a(0, bArr) << (8 - i10), 0, bArr);
            }
            return bArr;
        }
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, 0, bArr2, i12 - bArr.length, bArr.length);
        if (isAndroidStyle && (i11 = i3 % 8) != 0) {
            org.bouncycastle.util.d.n(org.bouncycastle.util.d.a(0, bArr2) << (8 - i11), 0, bArr2);
        }
        return bArr2;
    }

    private int nextValue() {
        byte[] bArr = this._data;
        int i3 = this._index;
        this._index = i3 + 1;
        return bArr[i3] & 255;
    }

    @Override // java.security.SecureRandom
    public byte[] generateSeed(int i3) {
        byte[] bArr = new byte[i3];
        nextBytes(bArr);
        return bArr;
    }

    public boolean isExhausted() {
        return this._index == this._data.length;
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        System.arraycopy(this._data, this._index, bArr, 0, bArr.length);
        this._index += bArr.length;
    }

    @Override // java.util.Random
    public int nextInt() {
        return (nextValue() << 24) | (nextValue() << 16) | (nextValue() << 8) | nextValue();
    }

    @Override // java.util.Random
    public long nextLong() {
        return (((long) nextValue()) << 56) | (((long) nextValue()) << 48) | (((long) nextValue()) << 40) | (((long) nextValue()) << 32) | (((long) nextValue()) << 24) | (((long) nextValue()) << 16) | (((long) nextValue()) << 8) | ((long) nextValue());
    }

    public FixedSecureRandom(c[] cVarArr) {
        super(null, new DummyProvider());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i3 = 0;
        if (!isRegularStyle) {
            if (!isAndroidStyle) {
                throw new IllegalStateException("Unrecognized BigInteger implementation");
            }
            for (int i10 = 0; i10 != cVarArr.length; i10++) {
                try {
                    c cVar = cVarArr[i10];
                    if (cVar instanceof a) {
                        byte[] bArr = cVar.f36695a;
                        int length = bArr.length - (bArr.length % 4);
                        int i11 = 0;
                        while (i11 < length) {
                            i11 += 4;
                            byteArrayOutputStream.write(bArr, bArr.length - i11, 4);
                        }
                        if (bArr.length - length != 0) {
                            for (int i12 = 0; i12 != 4 - (bArr.length - length); i12++) {
                                byteArrayOutputStream.write(0);
                            }
                        }
                        for (int i13 = 0; i13 != bArr.length - length; i13++) {
                            byteArrayOutputStream.write(bArr[length + i13]);
                        }
                    } else {
                        byteArrayOutputStream.write(cVar.f36695a);
                    }
                } catch (IOException unused) {
                    throw new IllegalArgumentException("can't save value source.");
                }
            }
        } else if (isClasspathStyle) {
            while (i3 != cVarArr.length) {
                try {
                    c cVar2 = cVarArr[i3];
                    if (cVar2 instanceof a) {
                        byte[] bArr2 = cVar2.f36695a;
                        int length2 = bArr2.length - (bArr2.length % 4);
                        for (int length3 = (bArr2.length - length2) - 1; length3 >= 0; length3--) {
                            byteArrayOutputStream.write(bArr2[length3]);
                        }
                        for (int length4 = bArr2.length - length2; length4 < bArr2.length; length4 += 4) {
                            byteArrayOutputStream.write(bArr2, length4, 4);
                        }
                    } else {
                        byteArrayOutputStream.write(cVar2.f36695a);
                    }
                    i3++;
                } catch (IOException unused2) {
                    throw new IllegalArgumentException("can't save value source.");
                }
            }
        } else {
            while (i3 != cVarArr.length) {
                try {
                    byteArrayOutputStream.write(cVarArr[i3].f36695a);
                    i3++;
                } catch (IOException unused3) {
                    throw new IllegalArgumentException("can't save value source.");
                }
            }
        }
        this._data = byteArrayOutputStream.toByteArray();
    }

    public FixedSecureRandom(byte[][] bArr) {
        this(buildDataArray(bArr));
    }
}
