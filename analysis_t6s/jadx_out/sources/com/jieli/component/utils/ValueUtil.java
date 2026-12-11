package com.jieli.component.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ValueUtil {
    private static final String mHexStr = "0123456789ABCDEF";
    private static final char[] mChars = "0123456789ABCDEF".toCharArray();
    private static char[] chnNum = {38646, 19968, 20108, 19977, 22235, 20116, 20845, 19971, 20843, 20061};
    private static HashMap<Character, Integer> table = new HashMap<>();

    static {
        int i3 = 0;
        while (true) {
            char[] cArr = chnNum;
            if (i3 >= cArr.length) {
                table.put((char) 21313, 10);
                table.put((char) 30334, 100);
                table.put((char) 21315, 1000);
                return;
            }
            table.put(Character.valueOf(cArr[i3]), Integer.valueOf(i3));
            i3++;
        }
    }

    public static String byte2HexStr(byte[] bArr, int i3) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < i3; i10++) {
            char[] cArr = mChars;
            sb2.append(cArr[(bArr[i10] & 255) >> 4]);
            sb2.append(cArr[bArr[i10] & 15]);
        }
        return sb2.toString().trim().toUpperCase(Locale.US);
    }

    public static String byteToHexString(byte b10) {
        return intToHexString(b10 & 255);
    }

    public static int byteToInt(byte b10) {
        return b10 & 255;
    }

    public static String bytes2String(byte[] bArr, int i3) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < i3; i10++) {
            sb2.append((int) bArr[i10]);
        }
        return sb2.toString();
    }

    public static int[] bytes2ints(byte[] bArr, int i3) {
        int[] iArr = new int[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            iArr[i10] = bArr[i10];
        }
        return iArr;
    }

    public static int bytesToInt(byte b10, byte b11) {
        return ((b10 & 255) << 8) + (b11 & 255);
    }

    public static boolean checkHexStr(String str) {
        String upperCase = str.trim().replace(" ", "").toUpperCase(Locale.US);
        int length = upperCase.length();
        if (length <= 1 || length % 2 != 0) {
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

    public static int cnStrToNumber(String str) {
        String strReplace = str.replace("零", "");
        if (table.get(Character.valueOf(strReplace.charAt(0))).intValue() >= 10) {
            strReplace = "一".concat(strReplace);
        }
        char[] charArray = strReplace.toCharArray();
        int i3 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < charArray.length; i11++) {
            int iIntValue = table.get(Character.valueOf(charArray[i11])).intValue();
            if (iIntValue == 10 || iIntValue == 100 || iIntValue == 1000) {
                i3 = (iIntValue * i10) + i3;
            } else if (i11 == charArray.length - 1) {
                i3 += iIntValue;
            } else {
                i10 = iIntValue;
            }
        }
        return i3;
    }

    public static int dp2px(Context context, int i3) {
        if (context != null) {
            return (int) TypedValue.applyDimension(1, i3, context.getResources().getDisplayMetrics());
        }
        throw new RuntimeException("context is null");
    }

    public static int[] floats2ints(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i3 = 0; i3 < fArr.length; i3++) {
            iArr[i3] = (int) fArr[i3];
        }
        return iArr;
    }

    public static String formatTime(int i3) {
        if (i3 <= 0) {
            return "00:00";
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = i3 / 1000;
        int i11 = i10 / 3600;
        if (i11 > 0) {
            sb2.append(String.format(Locale.CHINA, "%02d", Integer.valueOf(i11)));
            sb2.append(":");
        }
        if (i10 / 60 > 0) {
            sb2.append(String.format(Locale.CHINA, "%02d", Integer.valueOf((i10 % 3600) / 60)));
            sb2.append(":");
        } else {
            sb2.append("00:");
        }
        sb2.append(String.format(Locale.CHINA, "%02d", Integer.valueOf(i10 % 60)));
        return sb2.toString();
    }

    public static byte[] hexStr2Bytes(String str) {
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

    public static byte intToByte(int i3) {
        return (byte) i3;
    }

    public static byte[] intToBytes(int i3) {
        return new byte[]{(byte) (i3 & 255), (byte) ((i3 >> 8) & 255), (byte) ((i3 >> 16) & 255), (byte) ((i3 >> 24) & 255)};
    }

    public static String intToHexString(int i3) {
        return String.format("%02x", Integer.valueOf(i3));
    }

    public static byte[] ints2bytes(int[] iArr, int i3) {
        byte[] bArr = new byte[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            bArr[i10] = (byte) iArr[i10];
        }
        return bArr;
    }

    public static boolean isMobileNum(String str) {
        return Pattern.compile("^((13[0-9])|(15[0-9])|(17[0-9])|(18[0-9])|(14[0-9]))\\d{8}$").matcher(str).matches();
    }

    public static byte[] shortToBytes(short s10) {
        return new byte[]{(byte) (s10 & Http2CodecUtil.MAX_UNSIGNED_BYTE), (byte) ((s10 >> 8) & 255)};
    }

    public static int sp2px(Context context, float f10) {
        return (int) ((f10 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static String str2HexStr(String str) {
        byte[] bytes;
        StringBuilder sb2 = new StringBuilder();
        try {
            bytes = str.getBytes("GBK");
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            bytes = null;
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

    public static long stringNumToNum(String str) {
        if (TextUtils.isEmpty(str) || !TextUtils.isDigitsOnly(str)) {
            return 0L;
        }
        return Long.valueOf(str).longValue();
    }

    public static String unicodeToString(String str) {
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

    public static String byte2HexStr(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        return byte2HexStr(bArr, bArr.length);
    }
}
