package com.baidu.mshield.b.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f {
    public static byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return c(bArr, bArr2);
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return c(bArr, bArr2);
    }

    public static byte[] c(byte[] bArr, byte[] bArr2) {
        byte[] bArrA = a(bArr2);
        byte[] bArr3 = new byte[bArr.length];
        int i3 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            i3 = (i3 + 1) & 255;
            byte b10 = bArrA[i3];
            i10 = ((b10 & 255) + i10) & 255;
            bArrA[i3] = bArrA[i10];
            bArrA[i10] = b10;
            byte b11 = (byte) (bArrA[((bArrA[i3] & 255) + (b10 & 255)) & 255] ^ bArr[i11]);
            bArr3[i11] = b11;
            bArr3[i11] = (byte) (b11 ^ 42);
        }
        return bArr3;
    }

    public static byte[] a(byte[] bArr) {
        byte[] bArr2 = new byte[256];
        for (int i3 = 0; i3 < 256; i3++) {
            bArr2[i3] = (byte) i3;
        }
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int length = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            int i12 = bArr[length] & 255;
            byte b10 = bArr2[i11];
            i10 = (i12 + (b10 & 255) + i10) & 255;
            bArr2[i11] = bArr2[i10];
            bArr2[i10] = b10;
            length = (length + 1) % bArr.length;
        }
        return bArr2;
    }
}
