package com.baidu.mshield.utility;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f18439a;

    public static synchronized String a(Context context) {
        try {
            if (!TextUtils.isEmpty(f18439a)) {
                return f18439a;
            }
            String strA = a(context, false);
            if (!TextUtils.isEmpty(strA)) {
                f18439a = strA;
                return strA;
            }
            com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(context);
            String strK = aVarA.K();
            if (!TextUtils.isEmpty(strK)) {
                try {
                    String strA2 = a(strK);
                    if (!TextUtils.isEmpty(strA2)) {
                        f18439a = strA2;
                        return strA2;
                    }
                } catch (Throwable th) {
                    com.baidu.mshield.b.c.a.a(th);
                }
            }
            String strM = aVarA.m();
            if (!TextUtils.isEmpty(strM)) {
                aVarA.o(new String(Base64.encode(com.baidu.mshield.b.f.a.a(strM.getBytes("UTF-8"), "30212102dicudiab".getBytes()), 10), "UTF-8"));
                f18439a = strM;
                return strM;
            }
            String strE = e(context);
            String strF = f(context);
            if (TextUtils.isEmpty(strF)) {
                strF = "0";
            }
            String str = strE + "|" + new StringBuffer(strF).reverse().toString();
            String str2 = new String(Base64.encode(com.baidu.mshield.b.f.a.a(str.getBytes("UTF-8"), "30212102dicudiab".getBytes()), 10), "UTF-8");
            String strM2 = aVarA.m();
            if (!TextUtils.isEmpty(strM2)) {
                f18439a = strM2;
                return strM2;
            }
            aVarA.c(str);
            aVarA.o(str2);
            f18439a = str;
            return str;
        } catch (Throwable th2) {
            com.baidu.mshield.b.c.a.a(th2);
            return "";
        }
    }

    public static String b(Context context) {
        try {
            com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(context);
            String strR = aVarA.r();
            if (!TextUtils.isEmpty(strR)) {
                return strR;
            }
            if (Build.VERSION.SDK_INT > 25) {
                return "";
            }
            String strF = f(context);
            String strG = g(context);
            if (TextUtils.isEmpty(strF) && TextUtils.isEmpty(strG)) {
                return "";
            }
            byte[] bytes = (strF + ":" + strG).getBytes();
            for (int i3 = 0; i3 < bytes.length; i3++) {
                bytes[i3] = (byte) (bytes[i3] ^ 246);
            }
            String strB = com.baidu.mshield.b.f.e.b(bytes);
            if (TextUtils.isEmpty(strB)) {
                return "";
            }
            aVarA.h(strB);
            return strB;
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
            return "";
        }
    }

    public static String c(Context context) {
        String strA;
        try {
            String strG = g(context);
            try {
                strA = com.baidu.sec.privacy.c.a.a(context).a("bd_setting_i", true);
                try {
                    if (TextUtils.isEmpty(strA)) {
                        strA = f(context);
                    }
                } catch (Throwable th) {
                    th = th;
                    com.baidu.mshield.b.c.a.a(th);
                }
            } catch (Throwable th2) {
                th = th2;
                strA = "";
            }
            String strA2 = com.baidu.sec.privacy.c.a.a(context).a("com.baidu.deviceid", true);
            if (TextUtils.isEmpty(strA2)) {
                strA2 = com.baidu.sec.privacy.c.a.a(context).a(a(("com.baidu" + strA + strG).getBytes(), true), true);
            }
            if (strA2 == null) {
                return "";
            }
            String strF = f(context);
            if (TextUtils.isEmpty(strF)) {
                strF = "0";
            }
            return strA2 + "|" + new StringBuffer(strF).reverse().toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String d(Context context) {
        try {
            String strD = com.baidu.mshield.b.e.a.d(context, "bd_setting_i");
            if (TextUtils.isEmpty(strD)) {
                strD = f(context);
            }
            String strF = f(context);
            if (TextUtils.isEmpty(strF)) {
                strF = "0";
            }
            String string = new StringBuffer(strF).reverse().toString();
            String strA = a(context, strD);
            if (!TextUtils.isEmpty(strA)) {
                return o.o(strA, "|", string);
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static String e(Context context) {
        String strF;
        String strG = "";
        try {
            strF = f(context);
            try {
                strG = g(context);
            } catch (Throwable th) {
                th = th;
                com.baidu.mshield.b.c.a.a(th);
            }
        } catch (Throwable th2) {
            th = th2;
            strF = "";
        }
        return a((strF + strG + UUID.randomUUID().toString()).getBytes(), true);
    }

    @SuppressLint({"MissingPermission"})
    public static String f(Context context) {
        return "";
    }

    public static String g(Context context) {
        return com.baidu.mshield.core.a.a("arid");
    }

    public static String h(Context context) {
        try {
            try {
                String strA = com.baidu.sec.privacy.c.a.a(context).a("bd_setting_i", true);
                if (TextUtils.isEmpty(strA)) {
                    strA = f(context);
                }
                String strF = f(context);
                if (TextUtils.isEmpty(strF)) {
                    strF = "0";
                }
                String string = new StringBuffer(strF).reverse().toString();
                String strA2 = a(context, strA);
                if (TextUtils.isEmpty(strA2)) {
                    return "";
                }
                return strA2 + "|" + string;
            } catch (Throwable th) {
                com.baidu.mshield.b.c.a.a(th);
                return "";
            }
        } catch (Exception unused) {
            return "";
        }
    }

    public static String i(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            if (displayMetrics.widthPixels < displayMetrics.heightPixels) {
                return displayMetrics.widthPixels + WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD + displayMetrics.heightPixels;
            }
            return displayMetrics.heightPixels + WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD + displayMetrics.widthPixels;
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
            return "";
        }
    }

    public static String j(Context context) {
        String strK = k(context);
        if (TextUtils.isEmpty(strK)) {
            return "";
        }
        if (strK.startsWith("46000") || strK.startsWith("46002")) {
            return "1";
        }
        if (strK.startsWith("46001")) {
            return "2";
        }
        return strK.startsWith("46003") ? "3" : "";
    }

    @SuppressLint({"MissingPermission"})
    public static String k(Context context) {
        return "";
    }

    @SuppressLint({"MissingPermission"})
    public static String l(Context context) {
        return "";
    }

    public static String m(Context context) {
        Throwable th;
        String simOperatorName;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            simOperatorName = telephonyManager.getSimOperatorName();
            try {
                return TextUtils.isEmpty(simOperatorName) ? "" : simOperatorName;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            simOperatorName = "";
        }
        com.baidu.mshield.b.c.a.a(th);
        return simOperatorName;
    }

    public static String n(Context context) {
        Throwable th;
        String networkOperator;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            networkOperator = telephonyManager.getNetworkOperator();
            try {
                return TextUtils.isEmpty(networkOperator) ? "" : networkOperator;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            networkOperator = "";
        }
        com.baidu.mshield.b.c.a.a(th);
        return networkOperator;
    }

    public static String o(Context context) {
        return "";
    }

    public static String a(String str) {
        try {
            String str2 = new String(com.baidu.mshield.b.f.a.b(Base64.decode(str, 10), "30212102dicudiab".getBytes()), "UTF-8");
            return !TextUtils.isEmpty(str2) ? str2 : "";
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
            return "";
        }
    }

    public static String a(byte[] bArr, boolean z10) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.reset();
            messageDigest.update(bArr);
            return a(messageDigest.digest(), "", z10);
        } catch (NoSuchAlgorithmException e10) {
            com.baidu.mshield.b.c.a.a(e10);
            return null;
        }
    }

    public static String a(byte[] bArr, String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (z10) {
                hexString = hexString.toUpperCase();
            }
            if (hexString.length() == 1) {
                sb2.append("0");
            }
            sb2.append(hexString);
            sb2.append(str);
        }
        return sb2.toString();
    }

    public static String a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Environment.getExternalStorageDirectory());
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(com.baidu.sec.privacy.c.a.a(context).a(d1.p(File.separator, "baidu/.cuid", sb2))));
            StringBuilder sb3 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb3.append(line);
                sb3.append("\r\n");
            }
            bufferedReader.close();
            String[] strArrSplit = new String(com.baidu.mshield.b.f.a.a("30212102dicudiab", "30212102dicudiab", Base64.decode(sb3.toString().getBytes(), 0), "AES/CBC/PKCS5Padding")).split("=");
            if (strArrSplit != null && strArrSplit.length == 2 && str.equals(strArrSplit[0])) {
                return strArrSplit[1];
            }
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
        }
        return "";
    }

    public static String a() {
        return Build.DISPLAY;
    }

    public static String a(Context context, boolean z10) {
        try {
            Bundle bundleA = g.a(context, "getRemoteZid", null, z10, null, false);
            if (bundleA == null) {
                return "";
            }
            String string = bundleA.getString("_zid");
            return !TextUtils.isEmpty(string) ? string : "";
        } catch (Throwable th) {
            a.a(th);
            return "";
        }
    }
}
