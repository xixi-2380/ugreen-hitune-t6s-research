package org.bouncycastle.util;

import io.netty.handler.codec.http2.Http2CodecUtil;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f36692a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static int a(int i3, byte[] bArr) {
        return (bArr[i3 + 3] & 255) | (bArr[i3] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }

    public static byte[] b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public static short[] c(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        return (short[]) sArr.clone();
    }

    public static byte[] d(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return b(bArr2);
        }
        if (bArr2 == null) {
            return b(bArr);
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte[] e(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return d(bArr2, bArr3);
        }
        if (bArr2 == null) {
            return d(bArr, bArr3);
        }
        if (bArr3 == null) {
            return d(bArr, bArr2);
        }
        byte[] bArr4 = new byte[bArr.length + bArr2.length + bArr3.length];
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr4, length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, length + bArr2.length, bArr3.length);
        return bArr4;
    }

    public static byte[] f(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (bArr == null) {
            return e(bArr2, bArr3, bArr4);
        }
        if (bArr2 == null) {
            return e(bArr, bArr3, bArr4);
        }
        if (bArr3 == null) {
            return e(bArr, bArr2, bArr4);
        }
        if (bArr4 == null) {
            return e(bArr, bArr2, bArr3);
        }
        byte[] bArr5 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr5, length, bArr2.length);
        int length2 = length + bArr2.length;
        System.arraycopy(bArr3, 0, bArr5, length2, bArr3.length);
        System.arraycopy(bArr4, 0, bArr5, length2 + bArr3.length, bArr4.length);
        return bArr5;
    }

    public static byte[] g(int i3, int i10, byte[] bArr) {
        int i11 = i10 - i3;
        if (i11 >= 0) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i3, bArr2, 0, Math.min(bArr.length - i3, i11));
            return bArr2;
        }
        StringBuffer stringBuffer = new StringBuffer(i3);
        stringBuffer.append(" > ");
        stringBuffer.append(i10);
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    public static int h(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int i3 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i3;
            }
            i3 = (i3 * 257) ^ bArr[length];
        }
    }

    public static int i(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length;
        int i3 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i3;
            }
            i3 = (i3 * 257) ^ iArr[length];
        }
    }

    public static int j(int[] iArr, int i3) {
        if (iArr == null) {
            return 0;
        }
        int i10 = i3 + 1;
        while (true) {
            i3--;
            if (i3 < 0) {
                return i10;
            }
            i10 = (i10 * 257) ^ iArr[i3];
        }
    }

    public static int k(long[] jArr, int i3) {
        if (jArr == null) {
            return 0;
        }
        int i10 = i3 + 1;
        while (true) {
            i3--;
            if (i3 < 0) {
                return i10;
            }
            long j = jArr[i3];
            i10 = (((i10 * 257) ^ ((int) j)) * 257) ^ ((int) (j >>> 32));
        }
    }

    public static int l(short[] sArr) {
        if (sArr == null) {
            return 0;
        }
        int length = sArr.length;
        int i3 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i3;
            }
            i3 = (i3 * 257) ^ (sArr[length] & Http2CodecUtil.MAX_UNSIGNED_BYTE);
        }
    }

    public static int m(short[][] sArr) {
        int iL = 0;
        for (int i3 = 0; i3 != sArr.length; i3++) {
            iL = (iL * 257) + l(sArr[i3]);
        }
        return iL;
    }

    public static void n(int i3, int i10, byte[] bArr) {
        bArr[i10] = (byte) (i3 >>> 24);
        bArr[i10 + 1] = (byte) (i3 >>> 16);
        bArr[i10 + 2] = (byte) (i3 >>> 8);
        bArr[i10 + 3] = (byte) i3;
    }

    public static void o(int i3, int i10, byte[] bArr) {
        bArr[i10] = (byte) i3;
        bArr[i10 + 1] = (byte) (i3 >>> 8);
        bArr[i10 + 2] = (byte) (i3 >>> 16);
        bArr[i10 + 3] = (byte) (i3 >>> 24);
    }

    public static int p(int i3, byte[] bArr) {
        return (bArr[i3 + 3] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    public static void q(byte[] bArr, int[] iArr, int i3) {
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            iArr[i11] = p(i10, bArr);
            i10 += 4;
        }
    }

    public static long r(int i3, byte[] bArr) {
        return ((((long) p(i3 + 4, bArr)) & 4294967295L) << 32) | (((long) p(i3, bArr)) & 4294967295L);
    }

    public static void s(int i3, long j, byte[] bArr) {
        n((int) (j >>> 32), i3, bArr);
        n((int) (j & 4294967295L), i3 + 4, bArr);
    }

    public static void t(int i3, long j, byte[] bArr) {
        o((int) (4294967295L & j), i3, bArr);
        o((int) (j >>> 32), i3 + 4, bArr);
    }
}
