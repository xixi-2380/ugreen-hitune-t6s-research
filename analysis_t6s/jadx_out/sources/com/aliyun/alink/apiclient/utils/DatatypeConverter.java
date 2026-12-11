package com.aliyun.alink.apiclient.utils;

import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DatatypeConverter {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final char[] encodeMap = initEncodeMap();

    public static String _printBase64Binary(byte[] bArr) {
        return _printBase64Binary(bArr, 0, bArr.length);
    }

    public static char encode(int i3) {
        return encodeMap[i3 & 63];
    }

    private static char[] initEncodeMap() {
        int i3;
        int i10;
        char[] cArr = new char[64];
        int i11 = 0;
        while (true) {
            i3 = 26;
            if (i11 >= 26) {
                break;
            }
            cArr[i11] = (char) (i11 + 65);
            i11++;
        }
        while (true) {
            if (i3 >= 52) {
                break;
            }
            cArr[i3] = (char) (i3 + 71);
            i3++;
        }
        for (i10 = 52; i10 < 62; i10++) {
            cArr[i10] = (char) (i10 - 4);
        }
        cArr[62] = '+';
        cArr[63] = '/';
        return cArr;
    }

    public static byte[] parseBase64Binary(String str) {
        return new byte[0];
    }

    public static String printBase64Binary(byte[] bArr) {
        return _printBase64Binary(bArr);
    }

    public static String _printBase64Binary(byte[] bArr, int i3, int i10) {
        char[] cArr = new char[((i10 + 2) / 3) * 4];
        _printBase64Binary(bArr, i3, i10, cArr, 0);
        return new String(cArr);
    }

    public static int _printBase64Binary(byte[] bArr, int i3, int i10, char[] cArr, int i11) {
        while (i10 >= 3) {
            cArr[i11] = encode(bArr[i3] >> 2);
            int i12 = i3 + 1;
            cArr[i11 + 1] = encode(((bArr[i3] & 3) << 4) | ((bArr[i12] >> 4) & 15));
            int i13 = i11 + 3;
            int i14 = i3 + 2;
            cArr[i11 + 2] = encode((3 & (bArr[i14] >> 6)) | ((bArr[i12] & 15) << 2));
            i11 += 4;
            cArr[i13] = encode(bArr[i14] & Utf8.REPLACEMENT_BYTE);
            i10 -= 3;
            i3 += 3;
        }
        if (i10 == 1) {
            cArr[i11] = encode(bArr[i3] >> 2);
            cArr[i11 + 1] = encode((bArr[i3] & 3) << 4);
            int i15 = i11 + 3;
            cArr[i11 + 2] = '=';
            i11 += 4;
            cArr[i15] = '=';
        }
        if (i10 != 2) {
            return i11;
        }
        cArr[i11] = encode(bArr[i3] >> 2);
        int i16 = (3 & bArr[i3]) << 4;
        int i17 = i3 + 1;
        cArr[i11 + 1] = encode(i16 | ((bArr[i17] >> 4) & 15));
        int i18 = i11 + 3;
        cArr[i11 + 2] = encode((bArr[i17] & 15) << 2);
        int i19 = i11 + 4;
        cArr[i18] = '=';
        return i19;
    }
}
