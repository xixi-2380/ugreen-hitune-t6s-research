package com.quick.qt.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.statistics.common.DataHelper;
import com.quick.qt.commonsdk.utils.UMUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f24626a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f24627b = "umeng+";
    private static final String c = "ek__id";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f24628d = "ek_key";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f24629e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f24630f = ak.b().b(ak.f23987o);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f24631g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f24632h;

    private a() {
    }

    public static a a() {
        if (f24632h == null) {
            synchronized (a.class) {
                try {
                    if (f24632h == null) {
                        f24632h = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f24632h;
    }

    private String c(String str) {
        String string = "";
        try {
            String strSubstring = str.substring(1, 9);
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = 0; i3 < strSubstring.length(); i3++) {
                char cCharAt = strSubstring.charAt(i3);
                if (!Character.isDigit(cCharAt)) {
                    sb2.append(cCharAt);
                } else if (Integer.parseInt(Character.toString(cCharAt)) == 0) {
                    sb2.append(0);
                } else {
                    sb2.append(10 - Integer.parseInt(Character.toString(cCharAt)));
                }
            }
            string = sb2.toString();
            return string + new StringBuilder(string).reverse().toString();
        } catch (Throwable unused) {
            return string;
        }
    }

    public String b(String str) {
        try {
            return TextUtils.isEmpty(f24626a) ? str : new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f24626a.getBytes()));
        } catch (Exception unused) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败!");
            String str2 = null;
            if (TextUtils.isEmpty(f24629e)) {
                return null;
            }
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试");
            try {
                String str3 = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f24629e.getBytes()));
                try {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试成功。");
                    return str3;
                } catch (Exception unused2) {
                    str2 = str3;
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试失败。换子进程备份key重试。");
                    try {
                        String str4 = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f24631g.getBytes()));
                        try {
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，子进程备份key重试成功。");
                            return str4;
                        } catch (Throwable unused3) {
                            str2 = str4;
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，子进程备份key重试失败。");
                            return str2;
                        }
                    } catch (Throwable unused4) {
                    }
                }
            } catch (Exception unused5) {
            }
        }
    }

    public void a(Context context) {
        try {
            if (TextUtils.isEmpty(f24626a)) {
                String multiProcessSP = UMUtils.getMultiProcessSP(context, c);
                if (!TextUtils.isEmpty(multiProcessSP)) {
                    f24629e = c(multiProcessSP);
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>> primaryKey: " + f24629e);
                }
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f24630f, 0);
                if (sharedPreferences != null) {
                    f24631g = sharedPreferences.getString(c, null);
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程备份秘钥：主进程key: " + f24631g);
                }
                f24626a = c(UMUtils.genId());
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>> 正式秘钥：key: " + f24626a);
            }
        } catch (Throwable unused) {
        }
    }

    public String a(String str) {
        try {
            return TextUtils.isEmpty(f24626a) ? str : Base64.encodeToString(DataHelper.encrypt(str.getBytes(), f24626a.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }
}
