package com.baidu.location;

import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: loaded from: classes.dex */
public class Jni {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f16075a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f16076b = 1;
    private static int c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f16077d = 11;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f16078e = 12;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f16079f = 13;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f16080g = 14;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f16081h = 15;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f16082i = 1024;
    private static boolean j = false;

    static {
        try {
            System.loadLibrary("locSDK8b");
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            j = true;
        }
    }

    private static native String a(byte[] bArr, int i3);

    private static native String b(double d10, double d11, int i3, int i10);

    private static native String c(byte[] bArr, int i3);

    public static double[] coorEncrypt(double d10, double d11, String str) {
        int i3;
        double[] dArr = {0.0d, 0.0d};
        if (j) {
            return dArr;
        }
        if (str.equals("bd09")) {
            i3 = f16075a;
        } else if (str.equals("bd09ll")) {
            i3 = f16076b;
        } else if (str.equals("gcj02")) {
            i3 = c;
        } else if (str.equals(BDLocation.BDLOCATION_WGS84_TO_GCJ02)) {
            i3 = f16077d;
        } else if (str.equals(BDLocation.BDLOCATION_BD09_TO_GCJ02)) {
            i3 = f16078e;
        } else if (str.equals(BDLocation.BDLOCATION_BD09LL_TO_GCJ02)) {
            i3 = f16079f;
        } else {
            i3 = str.equals("wgs842mc") ? f16081h : -1;
        }
        if (str.equals("gcj2wgs")) {
            i3 = 16;
        }
        try {
            String[] strArrSplit = b(d10, d11, i3, 132456).split(":");
            dArr[0] = Double.parseDouble(strArrSplit[0]);
            dArr[1] = Double.parseDouble(strArrSplit[1]);
            return dArr;
        } catch (Throwable unused) {
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            return dArr;
        }
    }

    private static native String ee(String str, int i3);

    public static String en1(String str) {
        if (j) {
            return "err!";
        }
        if (str == null) {
            return TmpConstant.GROUP_ROLE_UNKNOWN;
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[f16082i];
        int length = bytes.length;
        if (length > 740) {
            length = 740;
        }
        int i3 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            byte b10 = bytes[i10];
            if (b10 != 0) {
                bArr[i3] = b10;
                i3++;
            }
        }
        try {
            return a(bArr, 132456);
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            return "err!";
        }
    }

    public static String encode(String str) {
        if (j) {
            return "err!";
        }
        return en1(str) + "|tp=3";
    }

    public static String encode2(String str) {
        if (j) {
            return "err!";
        }
        if (str == null) {
            return TmpConstant.GROUP_ROLE_UNKNOWN;
        }
        try {
            return c(str.getBytes(), 132456);
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            return "err!";
        }
    }

    public static Long encode3(String str) {
        String str2;
        if (j) {
            return null;
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            return Long.valueOf(murmur(str2));
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private static native String encodeNotLimit(String str, int i3);

    public static String encodeOfflineLocationUpdateRequest(String str) {
        String str2;
        String strEncodeNotLimit = "err!";
        if (j) {
            return "err!";
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            strEncodeNotLimit = encodeNotLimit(str2, 132456);
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
        }
        return o.m(strEncodeNotLimit, "|tp=3");
    }

    public static String encodeTp4(String str) {
        String str2;
        String strEe = "err!";
        if (j) {
            return "err!";
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            strEe = ee(str2, 132456);
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
        }
        return o.m(strEe, "|tp=4");
    }

    public static String encodeTp4NoTag(String str) {
        String str2;
        if (j) {
            return "err!";
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            return ee(str2, 132456);
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            return "err!";
        }
    }

    private static native byte[] encrypt(byte[] bArr);

    private static native void f(byte[] bArr, byte[] bArr2);

    private static native String g(byte[] bArr);

    public static double getGpsSwiftRadius(float f10, double d10, double d11) {
        if (j) {
            return 0.0d;
        }
        try {
            return gsr(f10, d10, d11);
        } catch (UnsatisfiedLinkError unused) {
            return 0.0d;
        }
    }

    public static String getldkaiv() {
        if (j) {
            return null;
        }
        try {
            return ldkaiv();
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private static native double gsr(float f10, double d10, double d11);

    private static native String ldkaiv();

    private static native long murmur(String str);
}
