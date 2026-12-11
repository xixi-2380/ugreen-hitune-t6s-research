package com.aliyun.alink.apiclient.utils;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Base64Helper {
    private static final String BASE64_CODE = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
    private static final int[] BASE64_DECODE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    public static synchronized String decode(String str, String str2) throws UnsupportedEncodingException {
        if (str == null || str2 == null) {
            return null;
        }
        try {
            int length = str.endsWith("==") ? str.length() - 2 : str.endsWith("=") ? str.length() - 1 : str.length();
            byte[] bArr = new byte[(length * 3) / 4];
            int i3 = length - (length % 4);
            int i10 = 0;
            for (int i11 = 0; i11 < i3; i11 += 4) {
                int[] iArr = BASE64_DECODE;
                int i12 = iArr[str.charAt(i11)];
                int i13 = iArr[str.charAt(i11 + 1)];
                int i14 = iArr[str.charAt(i11 + 2)];
                int i15 = iArr[str.charAt(i11 + 3)];
                bArr[i10] = (byte) (((i12 << 2) | (i13 >> 4)) & 255);
                int i16 = i10 + 2;
                bArr[i10 + 1] = (byte) ((((i13 & 15) << 4) | (i14 >> 2)) & 255);
                i10 += 3;
                bArr[i16] = (byte) ((i15 | ((i14 & 3) << 6)) & 255);
            }
            if (2 <= length % 4) {
                int[] iArr2 = BASE64_DECODE;
                int i17 = iArr2[str.charAt(i3)];
                int i18 = iArr2[str.charAt(i3 + 1)];
                int i19 = i10 + 1;
                bArr[i10] = (byte) (((i17 << 2) | (i18 >> 4)) & 255);
                if (3 == length % 4) {
                    bArr[i19] = (byte) (((iArr2[str.charAt(i3 + 2)] >> 2) | ((i18 & 15) << 4)) & 255);
                }
            }
            return new String(bArr, str2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized String encode(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            StringBuilder sb2 = new StringBuilder("");
            int length = (3 - (bArr.length % 3)) % 3;
            byte[] bArrZeroPad = zeroPad(bArr.length + length, bArr);
            for (int i3 = 0; i3 < bArrZeroPad.length; i3 += 3) {
                int i10 = ((bArrZeroPad[i3] & 255) << 16) + ((bArrZeroPad[i3 + 1] & 255) << 8) + (bArrZeroPad[i3 + 2] & 255);
                sb2.append(BASE64_CODE.charAt((i10 >> 18) & 63));
                sb2.append(BASE64_CODE.charAt((i10 >> 12) & 63));
                sb2.append(BASE64_CODE.charAt((i10 >> 6) & 63));
                sb2.append(BASE64_CODE.charAt(i10 & 63));
            }
            int length2 = sb2.length();
            while (length > 0) {
                sb2.setCharAt(length2 - length, '=');
                length--;
            }
            return sb2.toString();
        } catch (Throwable th) {
            throw th;
        }
    }

    private static byte[] zeroPad(int i3, byte[] bArr) {
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static synchronized String encode(String str, String str2) throws UnsupportedEncodingException {
        if (str == null || str2 == null) {
            return null;
        }
        return encode(str.getBytes(str2));
    }
}
