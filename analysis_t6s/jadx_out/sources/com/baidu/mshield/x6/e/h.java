package com.baidu.mshield.x6.e;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class h {
    public static String a(int i3) {
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < i3; i10++) {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
        }
        return stringBuffer.toString();
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        byte[] bArrB = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrB = com.baidu.mshield.b.f.a.b(bArr, bArr2);
                    if (bArrB == null) {
                        return bArrB;
                    }
                    int length = bArrB.length;
                    return bArrB;
                }
            } catch (Throwable th) {
                f.a(th);
            }
        }
        return bArrB;
    }

    public static byte[] c(byte[] bArr, byte[] bArr2) {
        byte[] bArrB = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrB = com.baidu.mshield.b.f.f.b(bArr, bArr2);
                    if (bArrB == null) {
                        return bArrB;
                    }
                    int length = bArrB.length;
                    return bArrB;
                }
            } catch (Throwable th) {
                f.a(th);
            }
        }
        return bArrB;
    }

    public static byte[] d(byte[] bArr, byte[] bArr2) {
        byte[] bArrA = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrA = com.baidu.mshield.b.f.f.a(bArr, bArr2);
                    if (bArrA == null) {
                        return bArrA;
                    }
                    int length = bArrA.length;
                    return bArrA;
                }
            } catch (Throwable th) {
                f.a(th);
            }
        }
        return bArrA;
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArrA = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrA = com.baidu.mshield.b.f.a.a(bArr, bArr2);
                    if (bArrA == null) {
                        return bArrA;
                    }
                    int length = bArrA.length;
                    return bArrA;
                }
            } catch (Throwable th) {
                f.a(th);
            }
        }
        return bArrA;
    }
}
