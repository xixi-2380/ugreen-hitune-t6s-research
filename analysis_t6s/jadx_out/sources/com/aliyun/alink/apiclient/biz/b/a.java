package com.aliyun.alink.apiclient.biz.b;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ALog;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static String a() {
        String str = "64" + (Build.BOARD.length() % 10) + (Build.BRAND.length() % 10) + (Build.CPU_ABI.length() % 10) + (Build.DEVICE.length() % 10) + (Build.DISPLAY.length() % 10) + (Build.ID.length() % 10) + (Build.MANUFACTURER.length() % 10) + (Build.MODEL.length() % 10) + (Build.PRODUCT.length() % 10) + (Build.TAGS.length() % 10) + (Build.TYPE.length() % 10) + (Build.USER.length() % 10);
        String str2 = Build.SERIAL;
        if (TextUtils.isEmpty(str2)) {
            str2 = "serial";
        }
        return new UUID(str.hashCode(), str2.hashCode()).toString();
    }

    public static String b() {
        String str = Build.VERSION.RELEASE;
        d.y("getSystemVersion=", str, "ApiClient-PhoneUtils");
        return str;
    }

    public static String b(Context context) {
        if (context == null) {
            return null;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return (String) telephonyManager.getClass().getMethod("getImei", null).invoke(telephonyManager, null);
        } catch (SecurityException e10) {
            ALog.w("ApiClient-PhoneUtils", "SecurityException " + e10);
            return null;
        } catch (Exception e11) {
            ALog.w("ApiClient-PhoneUtils", "Exception " + e11);
            return null;
        }
    }

    public static String a(Context context) {
        String strA;
        String strB = b(context);
        if (TextUtils.isEmpty(strB)) {
            ALog.d("ApiClient-PhoneUtils", "to get getPseudoUniqueID");
            strB = a();
        }
        if (TextUtils.isEmpty(strB)) {
            ALog.d("ApiClient-PhoneUtils", "to get default, should not be here.");
            strB = "default_" + Build.MODEL + Build.BRAND + Build.MANUFACTURER + Build.BOARD;
        }
        try {
            strA = b.a(strB, TmpConstant.VALUE_SHA256);
        } catch (UnsupportedEncodingException e10) {
            ALog.w("ApiClient-PhoneUtils", "UnsupportedEncodingException " + e10);
            strA = null;
        } catch (NoSuchAlgorithmException e11) {
            ALog.w("ApiClient-PhoneUtils", "NoSuchAlgorithmException " + e11);
            strA = null;
        } catch (Exception e12) {
            ALog.w("ApiClient-PhoneUtils", "exception " + e12);
            strA = null;
        }
        if (TextUtils.isEmpty(strA)) {
            strA = strB;
        }
        d.z("origin=", strB, ", sha=", strA, "ApiClient-PhoneUtils");
        return strA;
    }
}
