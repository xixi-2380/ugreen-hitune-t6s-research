package com.iflytek.sparkchain.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.iflytek.sparkchain.utils.log.LogUtil;
import com.quick.qt.analytics.autotrack.r;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DataUtil {
    public static final String DEF_CHARSET = "gb2312";
    public static final String GB2312 = "gb2312";
    public static final int SIZE_1K = 1024;
    public static final int SIZE_64K = 65536;
    public static final String UNICODE = "unicode";
    public static final String UTF8 = "utf-8";
    public static DisplayMetrics mMetrics;

    public static int RandomInt(int i3, int i10) {
        return new Random().nextInt(i10 - i3) + i3;
    }

    public static long byteToLong(byte[] bArr, int i3) {
        long j = 0;
        if (bArr != null && bArr.length >= 8) {
            for (int i10 = 0; i10 < 8; i10++) {
                j |= (long) (bArr[i10] & 255);
                if (i10 < 7) {
                    j <<= 8;
                }
            }
        }
        return j;
    }

    public static boolean compareJsonInt(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            return jSONObject2.getInt(str) >= jSONObject.getInt(str);
        } catch (JSONException unused) {
            LogUtil.e("invalid jsonobject,compare " + str + " error");
            return false;
        }
    }

    public static boolean compareJsonLong(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            return jSONObject2.getLong(str) >= jSONObject.getLong(str);
        } catch (JSONException unused) {
            LogUtil.e("invalid jsonobject,compare " + str + " error");
            return false;
        }
    }

    public static boolean compareJsonString(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            String string = jSONObject.getString(str);
            String string2 = jSONObject2.getString(str);
            return (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || !string.equalsIgnoreCase(string2)) ? false : true;
        } catch (JSONException unused) {
            LogUtil.e("invalid jsonobject,compare " + str + " error");
            return false;
        }
    }

    public static int dip2px(Context context, float f10) {
        if (mMetrics == null) {
            mMetrics = context.getResources().getDisplayMetrics();
        }
        return (int) TypedValue.applyDimension(1, f10, mMetrics);
    }

    public static String getComplexDateTime(long j) {
        return new SimpleDateFormat("yyyy/MM/dd HH:mm:ss SSS").format(Long.valueOf(j));
    }

    public static String getFileNameByDateTime(Date date) {
        try {
            return new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(date);
        } catch (Exception e10) {
            LogUtil.e(e10);
            return null;
        }
    }

    public static byte[] getNativeByteArray(String str) throws UnsupportedEncodingException {
        return getNativeByteArray(str, "gb2312");
    }

    public static String getSimpleDateTime(long j) {
        return new SimpleDateFormat(r.c).format(Long.valueOf(j));
    }

    public static String getStringFromNativeByteArray(byte[] bArr) {
        return getStringFromNativeByteArray(bArr, "gb2312");
    }

    public static byte[] getUTF8Bom(String str) {
        byte[] bArr = null;
        try {
            byte[] bytes = str.getBytes("utf-8");
            int length = bytes.length + 3;
            bArr = new byte[length];
            bArr[0] = -17;
            bArr[1] = -69;
            bArr[2] = -65;
            for (int i3 = 3; i3 < length; i3++) {
                bArr[i3] = bytes[i3 - 3];
            }
            return bArr;
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return bArr;
        }
    }

    public static int hexstring2Int(String str) {
        if (str.substring(0, 2).equalsIgnoreCase("0x")) {
            str = str.substring(2);
        }
        return (int) Long.parseLong(str.toLowerCase(), 16);
    }

    public static byte[] longToByte(long j) {
        byte[] bArr = new byte[8];
        for (int i3 = 7; i3 >= 0; i3 += -1) {
            bArr[i3] = (byte) (255 & j);
            LogUtil.d(" i = " + ((int) bArr[i3]));
            j >>= 8;
        }
        return bArr;
    }

    public static int readInt(byte[] bArr, int i3) {
        return ((bArr[i3] << BinaryMemcacheOpcodes.FLUSHQ) & (-16777216)) | (bArr[i3 + 3] & 255) | ((bArr[i3 + 2] << 8) & 65280) | ((bArr[i3 + 1] << 16) & 16711680);
    }

    public static int sp2px(Context context, float f10) {
        if (mMetrics == null) {
            mMetrics = context.getResources().getDisplayMetrics();
        }
        return (int) TypedValue.applyDimension(2, f10, mMetrics);
    }

    public static int spModify(Context context, float f10) {
        if (mMetrics == null) {
            mMetrics = context.getResources().getDisplayMetrics();
        }
        return (int) ((TypedValue.applyDimension(1, 1.0f, mMetrics) * f10) / TypedValue.applyDimension(2, 1.0f, mMetrics));
    }

    public static ArrayList<byte[]> splitBuffer(byte[] bArr, int i3, int i10, int i11) {
        ArrayList<byte[]> arrayList = new ArrayList<>();
        if (i11 > 0 && i10 > 0 && bArr != null && bArr.length >= i10 + i3) {
            int i12 = 0;
            while (i12 < i10 - i3) {
                int i13 = (i10 - i12) - i3;
                if (i11 < i13) {
                    byte[] bArr2 = new byte[i11];
                    System.arraycopy(bArr, i12 + i3, bArr2, 0, i11);
                    arrayList.add(bArr2);
                    i12 += i11;
                } else {
                    byte[] bArr3 = new byte[i13];
                    System.arraycopy(bArr, i12 + i3, bArr3, 0, i13);
                    arrayList.add(bArr3);
                    i12 += i13;
                }
            }
        }
        return arrayList;
    }

    public static byte[] getNativeByteArray(String str, String str2) throws UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        if (str.length() <= 0) {
            return new byte[]{0};
        }
        byte[] bytes = str.getBytes(str2);
        byte[] bArr = new byte[bytes.length + 1];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        bArr[bytes.length] = 0;
        return bArr;
    }

    public static String getStringFromNativeByteArray(byte[] bArr, String str) {
        if (bArr == null) {
            return null;
        }
        int i3 = 0;
        while (i3 < bArr.length && bArr[i3] != 0) {
            i3++;
        }
        return new String(bArr, 0, Math.min(i3, bArr.length), Charset.forName(str));
    }

    public static byte[] getUTF8Bom(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 3];
        bArr2[0] = -17;
        bArr2[1] = -69;
        bArr2[2] = -65;
        System.arraycopy(bArr, 0, bArr2, 3, bArr.length);
        return bArr2;
    }
}
