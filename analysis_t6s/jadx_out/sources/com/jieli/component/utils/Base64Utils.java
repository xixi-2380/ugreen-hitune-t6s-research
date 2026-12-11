package com.jieli.component.utils;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Base64Utils {
    private static final String DEFAULT_ENCODING = "UTF-8";
    private static final char LAST2BYTE = (char) Integer.parseInt("00000011", 2);
    private static final char LAST4BYTE = (char) Integer.parseInt("00001111", 2);
    private static final char LAST6BYTE = (char) Integer.parseInt("00111111", 2);
    private static final char LEAD6BYTE = (char) Integer.parseInt("11111100", 2);
    private static final char LEAD4BYTE = (char) Integer.parseInt("11110000", 2);
    private static final char LEAD2BYTE = (char) Integer.parseInt("11000000", 2);
    private static final char[] ENCODE_TABLE = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    public static String base64Encode(byte[] bArr) {
        int i3;
        int i10;
        StringBuilder sb2 = new StringBuilder(((int) (((double) bArr.length) * 1.34d)) + 3);
        int i11 = 0;
        char c = 0;
        for (int i12 = 0; i12 < bArr.length; i12++) {
            i11 %= 8;
            while (i11 < 8) {
                if (i11 == 0) {
                    i3 = ((char) (bArr[i12] & LEAD6BYTE)) >>> 2;
                } else if (i11 != 2) {
                    if (i11 == 4) {
                        c = (char) (((char) (bArr[i12] & LAST4BYTE)) << 2);
                        int i13 = i12 + 1;
                        if (i13 < bArr.length) {
                            i10 = (bArr[i13] & LEAD2BYTE) >>> 6;
                            i3 = c | i10;
                        }
                    } else if (i11 == 6) {
                        c = (char) (((char) (bArr[i12] & LAST2BYTE)) << 4);
                        int i14 = i12 + 1;
                        if (i14 < bArr.length) {
                            i10 = (bArr[i14] & LEAD4BYTE) >>> 4;
                            i3 = c | i10;
                        }
                    }
                    sb2.append(ENCODE_TABLE[c]);
                    i11 += 6;
                } else {
                    i3 = bArr[i12] & LAST6BYTE;
                }
                c = (char) i3;
                sb2.append(ENCODE_TABLE[c]);
                i11 += 6;
            }
        }
        if (sb2.length() % 4 != 0) {
            for (int length = 4 - (sb2.length() % 4); length > 0; length--) {
                sb2.append("=");
            }
        }
        return sb2.toString();
    }

    public static String base64Encode(String str) throws UnsupportedEncodingException {
        return base64Encode(str.getBytes("UTF-8"));
    }
}
