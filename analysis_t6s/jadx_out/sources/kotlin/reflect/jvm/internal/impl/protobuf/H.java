package kotlin.reflect.jvm.internal.impl.protobuf;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F f34496a = new F();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G f34497b = new G();

    public static int a(int i3, int i10) {
        if (i3 > -12 || i10 > -65) {
            return -1;
        }
        return i3 ^ (i10 << 8);
    }

    public static int b(byte[] bArr, int i3, int i10) {
        byte b10 = bArr[i3 - 1];
        int i11 = i10 - i3;
        if (i11 == 0) {
            if (b10 > -12) {
                return -1;
            }
            return b10;
        }
        if (i11 == 1) {
            return a(b10, bArr[i3]);
        }
        if (i11 != 2) {
            throw new AssertionError();
        }
        byte b11 = bArr[i3];
        byte b12 = bArr[i3 + 1];
        if (b10 > -12 || b11 > -65 || b12 > -65) {
            return -1;
        }
        return (b12 << 16) ^ ((b11 << 8) ^ b10);
    }

    public static int c(byte[] bArr, int i3, int i10) {
        while (i3 < i10 && bArr[i3] >= 0) {
            i3++;
        }
        if (i3 >= i10) {
            return 0;
        }
        while (i3 < i10) {
            int i11 = i3 + 1;
            byte b10 = bArr[i3];
            if (b10 >= 0) {
                i3 = i11;
            } else if (b10 < -32) {
                if (i11 >= i10) {
                    return b10;
                }
                if (b10 < -62) {
                    return -1;
                }
                i3 += 2;
                if (bArr[i11] > -65) {
                    return -1;
                }
            } else if (b10 < -16) {
                if (i11 >= i10 - 1) {
                    return b(bArr, i11, i10);
                }
                int i12 = i3 + 2;
                byte b11 = bArr[i11];
                if (b11 > -65) {
                    return -1;
                }
                if (b10 == -32 && b11 < -96) {
                    return -1;
                }
                if (b10 == -19 && b11 >= -96) {
                    return -1;
                }
                i3 += 3;
                if (bArr[i12] > -65) {
                    return -1;
                }
            } else {
                if (i11 >= i10 - 2) {
                    return b(bArr, i11, i10);
                }
                int i13 = i3 + 2;
                byte b12 = bArr[i11];
                if (b12 > -65) {
                    return -1;
                }
                if ((((b12 + 112) + (b10 << BinaryMemcacheOpcodes.TOUCH)) >> 30) != 0) {
                    return -1;
                }
                int i14 = i3 + 3;
                if (bArr[i13] > -65) {
                    return -1;
                }
                i3 += 4;
                if (bArr[i14] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }
}
