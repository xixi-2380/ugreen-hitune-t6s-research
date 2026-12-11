package com.jieli.bluetooth_connect.util;

import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.UnsupportedEncodingException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class CHexConverter {
    private static final char[] mChars = "0123456789ABCDEF".toCharArray();
    private static final String mHexStr = "0123456789ABCDEF";

    public static String byte2HexStr(byte[] bArr) {
        return bArr == null ? "" : byte2HexStr(bArr, bArr.length);
    }

    public static String byte2String(byte[] bArr, int i3) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < i3; i10++) {
            sb2.append(String.valueOf((int) bArr[i10]));
        }
        return sb2.toString();
    }

    public static String byteToBit(byte b10) {
        return "" + ((int) ((byte) ((b10 >> 7) & 1))) + ((int) ((byte) ((b10 >> 6) & 1))) + ((int) ((byte) ((b10 >> 5) & 1))) + ((int) ((byte) ((b10 >> 4) & 1))) + ((int) ((byte) ((b10 >> 3) & 1))) + ((int) ((byte) ((b10 >> 2) & 1))) + ((int) ((byte) ((b10 >> 1) & 1))) + ((int) ((byte) (b10 & 1)));
    }

    public static String byteToHexString(byte b10) {
        return intToHexString(b10 & 255);
    }

    public static int byteToInt(byte b10) {
        return b10 & 255;
    }

    public static int bytesToInt(byte b10, byte b11) {
        return ((b10 & 255) << 8) + (b11 & 255);
    }

    public static long bytesToLong(byte[] bArr, int i3, int i10) {
        long j = 0;
        int i11 = 0;
        int i12 = i3;
        while (i12 < i3 + i10) {
            j |= (((long) bArr[i12]) & 255) << (((i10 - 1) - i11) * 8);
            i12++;
            i11++;
        }
        return j;
    }

    public static short bytesToShort(byte b10, byte b11) {
        return (short) bytesToInt(b10, b11);
    }

    public static String bytesToStr(byte[] bArr) {
        return bArr == null ? "" : hexStr2Str(byte2HexStr(bArr, bArr.length));
    }

    public static boolean checkBitValue(byte b10, int i3) {
        return i3 >= 0 && i3 <= 7 && ((b10 >> i3) & 1) == 1;
    }

    public static boolean checkHexStr(String str) {
        String upperCase;
        int length;
        if (str == null || (length = (upperCase = str.trim().replace(" ", "").toUpperCase(Locale.US)).length()) <= 1 || length % 2 != 0) {
            return false;
        }
        int i3 = 0;
        while (i3 < length) {
            int i10 = i3 + 1;
            if (!"0123456789ABCDEF".contains(upperCase.substring(i3, i10))) {
                return false;
            }
            i3 = i10;
        }
        return true;
    }

    public static byte decodeBinaryString(String str) {
        if (str == null) {
            return (byte) 0;
        }
        int length = str.length();
        if (length != 4 && length != 8) {
            return (byte) 0;
        }
        int i3 = (length != 8 || str.charAt(0) == '0') ? Integer.parseInt(str, 2) : Integer.parseInt(str, 2) - 256;
        return (byte) i3;
    }

    public static byte decodeHexChar(char c, char c10) {
        String strHexChar2BinaryString = hexChar2BinaryString(c);
        String strHexChar2BinaryString2 = hexChar2BinaryString(c10);
        if (TextUtils.isEmpty(strHexChar2BinaryString)) {
            strHexChar2BinaryString = "";
        }
        if (!TextUtils.isEmpty(strHexChar2BinaryString2)) {
            strHexChar2BinaryString = o.m(strHexChar2BinaryString, strHexChar2BinaryString2);
        }
        if (TextUtils.isEmpty(strHexChar2BinaryString)) {
            return (byte) 0;
        }
        return decodeBinaryString(strHexChar2BinaryString);
    }

    public static int getBitByPosition(int i3, int i10) {
        if (i10 < 0 || i10 >= 32) {
            return 0;
        }
        return (i3 >> i10) & 1;
    }

    public static byte[] getBooleanArray(byte b10) {
        byte[] bArr = new byte[8];
        for (int i3 = 7; i3 >= 0; i3--) {
            bArr[i3] = (byte) (b10 & 1);
            b10 = (byte) (b10 >> 1);
        }
        return bArr;
    }

    public static byte[] getBooleanArrayBig(byte b10) {
        byte[] bArr = new byte[8];
        for (int i3 = 0; i3 < 8; i3++) {
            bArr[i3] = (byte) (b10 & 1);
            b10 = (byte) (b10 >> 1);
        }
        return bArr;
    }

    private static String hexChar2BinaryString(char c) {
        if (c == '0') {
            return "0000";
        }
        if (c == '1') {
            return "0001";
        }
        if (c == '2') {
            return "0010";
        }
        if (c == '3') {
            return "0011";
        }
        if (c == '4') {
            return "0100";
        }
        if (c == '5') {
            return "0101";
        }
        if (c == '6') {
            return "0110";
        }
        if (c == '7') {
            return "0111";
        }
        if (c == '8') {
            return "1000";
        }
        if (c == '9') {
            return "1001";
        }
        if (c == 'A' || c == 'a') {
            return "1010";
        }
        if (c == 'B' || c == 'b') {
            return "1011";
        }
        if (c == 'C' || c == 'c') {
            return "1100";
        }
        if (c == 'D' || c == 'd') {
            return "1101";
        }
        if (c == 'E' || c == 'e') {
            return "1110";
        }
        return (c == 'F' || c == 'f') ? "1111" : "";
    }

    public static byte[] hexStr2Bytes(String str) {
        if (str == null) {
            return null;
        }
        String upperCase = str.trim().replace(" ", "").toUpperCase(Locale.US);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            int i10 = i3 * 2;
            int i11 = i10 + 1;
            bArr[i3] = (byte) (Integer.decode("0x" + upperCase.substring(i10, i11) + upperCase.substring(i11, i10 + 2)).intValue() & 255);
        }
        return bArr;
    }

    public static String hexStr2Str(String str) {
        if (str == null) {
            return null;
        }
        String upperCase = str.trim().replace(" ", "").toUpperCase(Locale.US);
        char[] charArray = upperCase.toCharArray();
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            int i10 = i3 * 2;
            bArr[i3] = (byte) (("0123456789ABCDEF".indexOf(charArray[i10 + 1]) | ("0123456789ABCDEF".indexOf(charArray[i10]) << 4)) & 255);
        }
        try {
            return new String(bArr, "GBK");
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public static String int2HexStr(int[] iArr, int i3) {
        if (iArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < i3; i10++) {
            char[] cArr = mChars;
            sb2.append(cArr[(((byte) iArr[i10]) & 255) >> 4]);
            sb2.append(cArr[((byte) iArr[i10]) & 15]);
        }
        return sb2.toString().trim().toUpperCase(Locale.US);
    }

    public static byte[] int2byte2(int i3) {
        return new byte[]{(byte) ((i3 >> 8) & 255), (byte) (i3 & 255)};
    }

    public static byte[] intToBigBytes(int i3) {
        return new byte[]{(byte) ((i3 >> 24) & 255), (byte) ((i3 >> 16) & 255), (byte) ((i3 >> 8) & 255), (byte) (i3 & 255)};
    }

    public static byte intToByte(int i3) {
        return (byte) i3;
    }

    public static byte[] intToBytes(int i3) {
        return new byte[]{(byte) (i3 & 255), (byte) ((i3 >> 8) & 255), (byte) ((i3 >> 16) & 255), (byte) ((i3 >> 24) & 255)};
    }

    public static String intToHexString(int i3) {
        return String.format(Locale.ENGLISH, "%02x", Integer.valueOf(i3));
    }

    public static byte setBitValue(byte b10, int i3, boolean z10) {
        if (i3 < 0 || i3 > 7) {
            return b10;
        }
        return (byte) (z10 ? b10 | (1 << i3) : b10 & (~(1 << i3)));
    }

    public static byte[] shortToBigBytes(short s10) {
        return new byte[]{(byte) ((s10 >> 8) & 255), (byte) (s10 & Http2CodecUtil.MAX_UNSIGNED_BYTE)};
    }

    public static byte[] shortToBytes(short s10) {
        return new byte[]{(byte) (s10 & Http2CodecUtil.MAX_UNSIGNED_BYTE), (byte) ((s10 >> 8) & 255)};
    }

    public static String str2HexStr(String str) {
        byte[] bytes = null;
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            bytes = str.getBytes("GBK");
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        if (bytes == null) {
            return "";
        }
        for (byte b10 : bytes) {
            char[] cArr = mChars;
            sb2.append(cArr[(b10 & 255) >> 4]);
            sb2.append(cArr[b10 & 15]);
        }
        return sb2.toString().trim();
    }

    public static String strToUnicode(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            String hexString = Integer.toHexString(cCharAt);
            if (cCharAt > 128) {
                sb2.append("\\u");
            } else {
                sb2.append("\\u00");
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    public static String unicodeToString(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length() / 6;
        StringBuilder sb2 = new StringBuilder();
        int i3 = 0;
        while (i3 < length) {
            int i10 = i3 * 6;
            i3++;
            String strSubstring = str.substring(i10, i3 * 6);
            sb2.append(new String(Character.toChars(Integer.valueOf(strSubstring.substring(4), 16).intValue() | (Integer.valueOf(strSubstring.substring(2, 4), 16).intValue() << 8))));
        }
        return sb2.toString();
    }

    public static int writeBitValue(int i3, int i10, boolean z10) {
        if (i10 < 0 || i10 > 31) {
            return i3;
        }
        return z10 ? i3 | (1 << i10) : i3 & (~(1 << i10));
    }

    public static int bytesToInt(byte[] bArr, int i3, int i10) {
        if (i10 == 4) {
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, i3, bArr2, 0, i10);
            return bytesToInt(bArr2);
        }
        if (i10 == 2) {
            return bytesToInt(bArr[i3], bArr[i3 + 1]);
        }
        return 0;
    }

    public static boolean checkBitValue(int i3, int i10) {
        return i10 >= 0 && i10 <= 31 && ((i3 >> i10) & 1) == 1;
    }

    public static String byte2HexStr(byte[] bArr, int i3) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < i3; i10++) {
            char[] cArr = mChars;
            sb2.append(cArr[(bArr[i10] & 255) >> 4]);
            sb2.append(cArr[bArr[i10] & 15]);
        }
        return sb2.toString().trim().toUpperCase(Locale.US);
    }

    public static int bytesToInt(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }
}
